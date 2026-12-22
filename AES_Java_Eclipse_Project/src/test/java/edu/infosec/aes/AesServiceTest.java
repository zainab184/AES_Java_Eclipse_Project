package edu.infosec.aes;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AesServiceTest {
 private final AesService service=new AesService(new ObjectMapper());
 @Test void roundTripForBothKeySizes() throws Exception {
  for(int bits:new int[]{128,256}){String msg="InfoSec AES test";String pass="Strong-Test-Passphrase-2026";
   String packed=service.encrypt(msg,pass,bits);assertEquals(msg,service.decrypt(packed,pass));}
 }
 @Test void wrongPassphraseIsRejected() throws Exception {
  String packed=service.encrypt("secret","Correct-Strong-Passphrase",128);
  assertThrows(IllegalArgumentException.class,()->service.decrypt(packed,"Wrong-Strong-Passphrase"));
 }
}
