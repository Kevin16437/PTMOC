// src/com/ptmoc/util/CryptoUtil.java
package com.ptmoc.util;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import java.security.*;

public class CryptoUtil {
    
    // 使用陷门置换加密
    public static byte[] trapdoorEncrypt(PublicKey publicKey, byte[] data) {
        try {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            return cipher.doFinal(data);
        } catch (Exception e) {
            throw new RuntimeException("Trapdoor encryption failed", e);
        }
    }
    
    // 使用陷门置换解密
    public static byte[] trapdoorDecrypt(PrivateKey privateKey, byte[] data) {
        try {
            Cipher cipher = Cipher.getInstance("RSA");
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
            return cipher.doFinal(data);
        } catch (Exception e) {
            throw new RuntimeException("Trapdoor decryption failed", e);
        }
    }
    
    // 对称加密
    public static byte[] symmetricEncrypt(SecretKey key, byte[] data) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            return cipher.doFinal(data);
        } catch (Exception e) {
            throw new RuntimeException("Symmetric encryption failed", e);
        }
    }
    
    // 对称解密
    public static byte[] symmetricDecrypt(SecretKey key, byte[] data) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            return cipher.doFinal(data);
        } catch (Exception e) {
            throw new RuntimeException("Symmetric decryption failed", e);
        }
    }
}