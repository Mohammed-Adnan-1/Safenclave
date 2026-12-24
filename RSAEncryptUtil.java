import java.io.*;

import java.security.*;

import java.util.Base64;

import javax.crypto.*;

import javax.crypto.spec.*;

public class RSAEncryptUtil {

private static final String KEY_FILE = "rsa_keypair.dat";

// ✅ Load existing RSA key pair, or create new one

public static KeyPair loadOrCreateKeyPair() throws Exception {

File f = new File(KEY_FILE);

if (f.exists()) {

try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {

return (KeyPair) ois.readObject();

}

} else {

KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");

gen.initialize(2048);

KeyPair kp = gen.generateKeyPair();

try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f))) {

oos.writeObject(kp);

}

return kp;

}

}

// ✅ Encrypt file → .enc2 (all Base64 text)

public static void encryptFile(String inputFile, String outputFile, PublicKey pubKey) throws Exception {

// Generate AES key + IV

KeyGenerator keyGen = KeyGenerator.getInstance("AES");

keyGen.init(128);

SecretKey aesKey = keyGen.generateKey();

byte[] iv = new byte[12];

SecureRandom rand = new SecureRandom();

rand.nextBytes(iv);

// Wrap AES key with RSA

Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");

rsaCipher.init(Cipher.ENCRYPT_MODE, pubKey);

byte[] wrappedKey = rsaCipher.doFinal(aesKey.getEncoded());

// Encrypt file data with AES-GCM

Cipher aesCipher = Cipher.getInstance("AES/GCM/NoPadding");

GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);

aesCipher.init(Cipher.ENCRYPT_MODE, aesKey, gcmSpec);

byte[] fileData = java.nio.file.Files.readAllBytes(new File(inputFile).toPath());

byte[] encryptedData = aesCipher.doFinal(fileData);

// Save as Base64 text (ENC2 format)

try (PrintWriter out = new PrintWriter(new FileWriter(outputFile))) {

out.println("ENC2");

out.println(Base64.getEncoder().encodeToString(wrappedKey));

out.println(Base64.getEncoder().encodeToString(iv));

out.println(Base64.getEncoder().encodeToString(encryptedData));

}

}

// ✅ Decrypt file ← .enc2 (Base64 text)

public static void decryptFile(String inputFile, String outputFile, PrivateKey privKey) throws Exception {

BufferedReader br = new BufferedReader(new FileReader(inputFile));

String header = br.readLine();

if (!"ENC2".equals(header)) {

br.close();

throw new IllegalArgumentException("Invalid file format (expected ENC2)");

}

String wrappedKeyB64 = br.readLine();

String ivB64 = br.readLine();

String encDataB64 = br.readLine();

br.close();

byte[] wrappedKey = Base64.getDecoder().decode(wrappedKeyB64);

byte[] iv = Base64.getDecoder().decode(ivB64);

byte[] encryptedData = Base64.getDecoder().decode(encDataB64);

// Unwrap AES key with RSA

Cipher rsaCipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");

rsaCipher.init(Cipher.DECRYPT_MODE, privKey);

byte[] aesKeyBytes = rsaCipher.doFinal(wrappedKey);

SecretKey aesKey = new SecretKeySpec(aesKeyBytes, "AES");

// Decrypt with AES-GCM

Cipher aesCipher = Cipher.getInstance("AES/GCM/NoPadding");

GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);

aesCipher.init(Cipher.DECRYPT_MODE, aesKey, gcmSpec);

byte[] decryptedData = aesCipher.doFinal(encryptedData);

try (FileOutputStream fos = new FileOutputStream(outputFile)) {

fos.write(decryptedData);

}

}

} 