// src/com/ptmoc/core/CryptoModule.java
package com.ptmoc.core;

import com.ptmoc.model.Entity;
import com.ptmoc.model.KeyPair;
import com.ptmoc.model.PublicParameters;
import com.ptmoc.util.MathUtil;
import java.math.BigInteger;
import java.security.*;
import java.util.*;
import com.ptmoc.model.Polynomial;

public class CryptoModule {
    private BaseModule baseModule;
    
    public CryptoModule(BaseModule baseModule) {
        this.baseModule = baseModule;
    }
    
    // PTMOC.Enc - 加密数据
    public Map<String, Object> encrypt(String identifier, int k, Map<Integer, BigInteger> messages) {
        try {
            PublicParameters ppr = baseModule.getPublicParameters();
            KeyPair senderKeyPair = baseModule.getKeyPair(identifier);
            
            if (senderKeyPair == null || !senderKeyPair.getEntity().equals(Entity.SENDER)) {
                throw new RuntimeException("Invalid sender identifier: " + identifier);
            }
            
            // 随机选择三个大素数
            BigInteger p_i_l = BigInteger.probablePrime(ppr.getEta(), new SecureRandom());
            BigInteger q_i_l = BigInteger.probablePrime(ppr.getEta(), new SecureRandom());
            BigInteger h_i_l = BigInteger.probablePrime(ppr.getEta(), new SecureRandom());
            
            // 计算N_i_l和T_i_l
            BigInteger N_i_l = p_i_l.multiply(q_i_l);
            BigInteger T_i_l = N_i_l.multiply(h_i_l);
            
            // 选择公开的素数p_{0,i}
            BigInteger p_0_i = BigInteger.probablePrime(ppr.getLambda(), new SecureRandom());
            
            // 生成随机值
            SecureRandom random = new SecureRandom();
            byte[] r_i_l_bytes = new byte[ppr.getEta() / 4];
            random.nextBytes(r_i_l_bytes);
            BigInteger r_i_l = new BigInteger(1, r_i_l_bytes);
            
            // 准备结果集合
            Map<String, Object> result = new HashMap<>();
            result.put("N_i_l", N_i_l);
            result.put("T_i_l", T_i_l);
            result.put("p_0_i", p_0_i);
            
            // 对每个消息进行加密
            Map<Integer, Map<String, BigInteger>> encryptedMessages = new HashMap<>();
            
            for (Map.Entry<Integer, BigInteger> entry : messages.entrySet()) {
                int i_prime = entry.getKey();
                BigInteger m_i_i_prime = entry.getValue();
                
                Polynomial polynomial = MathUtil.generatePolynomial(m_i_i_prime, k-1, p_0_i);
                
                // 生成分享集合
                Map<Integer, BigInteger> shares = new HashMap<>();
                for (int l = 1; l <= k; l++) {
                    shares.put(l, polynomial.evaluate(BigInteger.valueOf(l)));
                }
                
                // 加密每个分享
                Map<String, BigInteger> encryptedShares = new HashMap<>();
                
                for (int l = 1; l <= k; l++) {
                    // 生成随机值
                    byte[] r_i_i_prime_l_bytes = new byte[ppr.getEta() / 4];
                    random.nextBytes(r_i_i_prime_l_bytes);
                    BigInteger r_i_i_prime_l = new BigInteger(1, r_i_i_prime_l_bytes);
                    
                    byte[] k_i_i_prime_l_bytes = new byte[ppr.getLambda() / 8];
                    random.nextBytes(k_i_i_prime_l_bytes);
                    BigInteger k_i_i_prime_l = new BigInteger(1, k_i_i_prime_l_bytes);
                    
                    // 计算f(i,i',l) + k_i_i_prime_l * p_0,i
                    BigInteger shareValue = shares.get(l);
                    BigInteger value = shareValue.add(k_i_i_prime_l.multiply(p_0_i));
                    
                    // 计算模p_i_l和模q_i_l的值
                    BigInteger mod_p = value.mod(p_i_l);
                    BigInteger mod_q = value.mod(q_i_l);
                    
                    // 计算C_{i,i',l}
                    BigInteger term1 = r_i_l.multiply(mod_p.multiply(MathUtil.modInverse(q_i_l, p_i_l))).mod(p_i_l);
                    BigInteger term2 = p_i_l.multiply(mod_q.multiply(MathUtil.modInverse(p_i_l, q_i_l))).mod(q_i_l);
                    BigInteger C_i_i_prime_l = term1.add(term2).add(r_i_i_prime_l.multiply(N_i_l)).mod(T_i_l);
                    
                    encryptedShares.put("C_i_i_prime_l_" + l, C_i_i_prime_l);
                }
                
                encryptedMessages.put(i_prime, encryptedShares);
            }
            
            result.put("encryptedMessages", encryptedMessages);
            return result;
            
        } catch (Exception e) {
            throw new RuntimeException("Encryption failed for sender: " + identifier, e);
        }
    }
    
    // PTMOC.Dec - 解密数据
    public BigInteger decrypt(String identifier, Map<String, BigInteger> ciphertexts) {
        try {
            baseModule.getPublicParameters();
            KeyPair receiverKeyPair = baseModule.getKeyPair(identifier);
            
            if (receiverKeyPair == null || !receiverKeyPair.getEntity().equals(Entity.RECEIVER)) {
                throw new RuntimeException("Invalid receiver identifier: " + identifier);
            }
            
            // 这里实现解密逻辑
            // 根据PTMOC.Dec公式实现
            
            return BigInteger.ZERO;
            
        } catch (Exception e) {
            throw new RuntimeException("Decryption failed for receiver: " + identifier, e);
        }
    }
}