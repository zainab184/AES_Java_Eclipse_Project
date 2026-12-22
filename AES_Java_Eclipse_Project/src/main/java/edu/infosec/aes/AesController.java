package edu.infosec.aes;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api")
public class AesController {
 private final AesService aes;
 public AesController(AesService aes){this.aes=aes;}
 public record EncRequest(@NotBlank @Size(max=10000) String message,
   @NotBlank @Size(min=12,max=200) String passphrase, Integer keyBits){}
 public record DecRequest(@NotBlank @Size(max=100000) String encryptedPackage,
   @NotBlank @Size(max=200) String passphrase){}
 public record EncResponse(String encryptedPackage,String algorithm,int keyBits){}
 public record DecResponse(String message){}
 @PostMapping("/encrypt")
 public EncResponse encrypt(@Valid @RequestBody EncRequest r) throws Exception {
  int bits=r.keyBits()==null?256:r.keyBits();
  try{return new EncResponse(aes.encrypt(r.message(),r.passphrase(),bits),"AES-GCM",bits);}
  catch(IllegalArgumentException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,e.getMessage());}
 }
 @PostMapping("/decrypt")
 public DecResponse decrypt(@Valid @RequestBody DecRequest r) {
  try{return new DecResponse(aes.decrypt(r.encryptedPackage(),r.passphrase()));}
  catch(IllegalArgumentException e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,e.getMessage());}
  catch(Exception e){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Unable to decrypt package.");}
 }
 @GetMapping("/health") public Map<String,String> health(){return Map.of("status","AES Security Project is running");}
}
