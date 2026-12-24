# Safenclave

A Java Swing desktop app for encrypting and decrypting files using hybrid cryptography.

## Features
- File data encrypted with AES-128-GCM, which also detects tampering
- Each file gets a new AES key, protected with RSA-2048
- Simple interface to browse, encrypt and decrypt
- Decryption does not overwrite an existing original file

## Requirements
JDK 8 or later

## Run
    javac -encoding UTF-8 *.java
    java frmMain

## How it works
Encrypting `file.txt` creates `file.txt.enc2`, which holds the protected AES key, IV and encrypted data.

## Security notes
This is a learning project. The key pair is saved unencrypted in `rsa_keypair.dat`. Never share or commit that file; if you lose it, encrypted files cannot be recovered.
