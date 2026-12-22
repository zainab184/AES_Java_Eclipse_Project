# AES Encryption and Decryption Security System
## Information Security Project Report

Student Name: ____________________  
Roll Number: ____________________  
Submitted To: ____________________  
Course: Information Security

### 1. Introduction
Advanced Encryption Standard (AES) is a symmetric-key block cipher. The same secret key is used to encrypt and decrypt data. This project demonstrates AES-GCM encryption through a Java Spring Boot web application.

### 2. Objectives
- Study AES and symmetric encryption.
- Implement AES-128 and AES-256 encryption/decryption.
- Understand attacks, limitations and countermeasures.
- Explain real-life applications.
- Deploy a working web application.

### 3. Algorithm
AES has a fixed 128-bit block size and supports 128, 192 and 256-bit keys. These use 10, 12 and 14 rounds respectively. AES round transformations include SubBytes, ShiftRows, MixColumns and AddRoundKey; the final round omits MixColumns. This project uses Galois/Counter Mode (GCM), an authenticated encryption mode.

The Java backend derives an AES key from the user's passphrase using PBKDF2-HMAC-SHA-256. A fresh random salt and nonce are generated for each encryption. GCM creates ciphertext and an authentication tag.

### 4. Workflow
1. User enters plaintext and passphrase.
2. User selects AES-128 or AES-256.
3. Application generates a random salt and nonce.
4. PBKDF2 derives the AES key.
5. AES-GCM encrypts the message and authenticates it.
6. App packages settings, salt, nonce and ciphertext.
7. Decryption derives the key again and verifies the authentication tag.
8. Wrong passphrase or modified data causes decryption failure.

### 5. Attacks and Countermeasures
| Risk | Explanation | Countermeasure |
|---|---|---|
| Brute-force guessing | Tries possible passphrases/keys. | Strong unique passphrases; PBKDF2. |
| Nonce reuse | Reusing a GCM nonce with the same key harms security. | Fresh unique nonce for every encryption. |
| Implementation flaws | Poor randomness or key handling undermines encryption. | Established cryptographic APIs and authenticated modes. |
| Side-channel leakage | Implementation behaviour can reveal information. | Vetted implementations. |
| Passphrase theft | Stolen passphrase may expose data. | Protect credentials and devices; use HTTPS. |

### 6. Limitations
AES does not fix weak passphrases, stolen keys, compromised devices or poor key management. This is an educational demonstration, not a production-audited security product.

### 7. Real-life Applications
AES is used in storage encryption, secure network communication, wireless security and protection of application data and backups.

### 8. Testing
Test encryption/decryption with both key sizes, confirm that the original message is recovered, try an incorrect passphrase, and verify that modified packages fail authentication. Test the local application and deployed URL.

### 9. Conclusion
The project demonstrates confidentiality and tamper detection using AES-GCM. Secure encryption also requires strong passphrases, unique nonces, careful key management and correct implementation.

### 10. References
1. NIST FIPS 197: https://csrc.nist.gov/pubs/fips/197/final
2. NIST SP 800-38D: https://csrc.nist.gov/pubs/sp/800/38/d/final
3. Java Cipher API: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/javax/crypto/Cipher.html
4. Spring Boot documentation: https://docs.spring.io/spring-boot/index.html
