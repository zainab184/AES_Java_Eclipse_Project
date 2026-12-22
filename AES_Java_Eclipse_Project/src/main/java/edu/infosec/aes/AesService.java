package edu.infosec.aes;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;

@Service
public class AesService {
 private static final int ITERATIONS=310000, SALT_LEN=16, NONCE_LEN=12, TAG_BITS=128;
 private static final SecureRandom RNG=new SecureRandom();
 private final ObjectMapper mapper;
 public AesService(ObjectMapper mapper){this.mapper=mapper;}
 public record PackageData(int version,String algorithm,int keyBits,String kdf,int iterations,
   String salt,String nonce,String ciphertext){}
 public String encrypt(String message,String pass,int bits) throws Exception {
  if(bits!=128 && bits!=256) throw new IllegalArgumentException("Choose AES-128 or AES-256.");
  byte[] salt=random(SALT_LEN), nonce=random(NONCE_LEN);
  SecretKey key=derive(pass,salt,bits);
  Cipher c=Cipher.getInstance("AES/GCM/NoPadding");
  c.init(Cipher.ENCRYPT_MODE,key,new GCMParameterSpec(TAG_BITS,nonce));
  byte[] encrypted=c.doFinal(message.getBytes(StandardCharsets.UTF_8));
  PackageData p=new PackageData(1,"AES-GCM",bits,"PBKDF2WithHmacSHA256",ITERATIONS,
    b64(salt),b64(nonce),b64(encrypted));
  return b64(mapper.writeValueAsBytes(p));
 }
 public String decrypt(String packed,String pass) throws Exception {
  try {
   PackageData p=mapper.readValue(unb64(packed),PackageData.class);
   if(p.version()!=1 || !"AES-GCM".equals(p.algorithm()) ||
      !"PBKDF2WithHmacSHA256".equals(p.kdf()) || p.iterations()!=ITERATIONS ||
      (p.keyBits()!=128 && p.keyBits()!=256)) throw new IllegalArgumentException("Unsupported encrypted package.");
   byte[] salt=unb64(p.salt()), nonce=unb64(p.nonce()), ciphertext=unb64(p.ciphertext());
   if(salt.length!=SALT_LEN || nonce.length!=NONCE_LEN || ciphertext.length<16)
      throw new IllegalArgumentException("Malformed encrypted package.");
   Cipher c=Cipher.getInstance("AES/GCM/NoPadding");
   c.init(Cipher.DECRYPT_MODE,derive(pass,salt,p.keyBits()),new GCMParameterSpec(TAG_BITS,nonce));
   return new String(c.doFinal(ciphertext),StandardCharsets.UTF_8);
  } catch(AEADBadTagException e){throw new IllegalArgumentException("Authentication failed: wrong passphrase or modified data.");}
    catch(IllegalArgumentException e){throw e;}
    catch(Exception e){throw new IllegalArgumentException("Invalid package or unable to decrypt.");}
 }
 private SecretKey derive(String pass,byte[] salt,int bits) throws GeneralSecurityException {
  PBEKeySpec spec=new PBEKeySpec(pass.toCharArray(),salt,ITERATIONS,bits);
  try{return new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(),"AES");}
  finally{spec.clearPassword();}
 }
 private byte[] random(int n){byte[] b=new byte[n];RNG.nextBytes(b);return b;}
 private String b64(byte[] b){return Base64.getEncoder().encodeToString(b);}
 private byte[] unb64(String s){return Base64.getDecoder().decode(s);}
}
