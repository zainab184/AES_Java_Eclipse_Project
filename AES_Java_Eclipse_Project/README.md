# AES SecureLab — Java Eclipse Project

Java 17 + Spring Boot web application demonstrating AES-128-GCM and AES-256-GCM encryption/decryption.

## Import into Eclipse
1. Extract this ZIP.
2. Eclipse → File → Import → Maven → Existing Maven Projects.
3. Browse to the extracted project folder and select `pom.xml`.
4. Finish and wait for Maven dependencies to download.
5. Ensure Eclipse uses JDK 17 (Window → Preferences → Java → Installed JREs).
6. Open `AesSecurityProjectApplication.java` → Run As → Java Application.
7. Open `http://localhost:8080`.

## Test
Enter a message and a passphrase of at least 12 characters. Choose AES-128 or AES-256, click Encrypt, then use the generated package and same passphrase in Decrypt. Test a wrong passphrase; decryption should fail. Run the JUnit tests using Run As → JUnit Test.

## Live deployment
Upload all files to a GitHub repository. On Render, choose New → Blueprint and connect that repository. Render reads `render.yaml` and builds using the included Dockerfile. After deployment, open the URL shown by Render and test the live site. Free-tier availability and limits may change.

## Cryptographic design
AES-GCM with 128-bit authentication tag; PBKDF2-HMAC-SHA-256 with 310,000 iterations; random 16-byte salt; fresh random 12-byte nonce for each encryption. GCM nonce reuse with the same key must be avoided.

## Security notice
Educational project only, not production-audited. Passphrases are sent to the backend. On public deployment use HTTPS; never enter real confidential information. Weak/reused passphrases, stolen credentials, compromised devices and poor key management remain risks.

## Viva points
- AES: Advanced Encryption Standard, a symmetric block cipher.
- Block size: 128 bits.
- Key sizes: 128, 192, 256 bits.
- Rounds: 10, 12, 14 respectively.
- GCM: authenticated encryption mode; detects tampering.
- Salt: random input used during password-based key derivation.
- Nonce: must be unique for every encryption under a given GCM key.
- PBKDF2: derives a cryptographic key from a password and makes guessing more costly.
- Brute force: repeated attempts to guess keys or passphrases.
- AES cannot protect a passphrase after it has been stolen.

## References
NIST FIPS 197: https://csrc.nist.gov/pubs/fips/197/final
NIST SP 800-38D: https://csrc.nist.gov/pubs/sp/800/38/d/final
Java Cipher API: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/javax/crypto/Cipher.html
Spring Boot: https://docs.spring.io/spring-boot/index.html
