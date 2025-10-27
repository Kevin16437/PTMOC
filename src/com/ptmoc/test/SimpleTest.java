package com.ptmoc.test;

import com.ptmoc.core.BaseModule;
import com.ptmoc.core.CryptoModule;
import com.ptmoc.model.Entity;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class SimpleTest {
    public static void main(String[] args) {
        System.out.println("=== PTMOC 简单测试 ===");

        try {
            // 1. 创建基础模块
            BaseModule baseModule = new BaseModule();
            System.out.println("✓ BaseModule 创建成功");
            
            // 2. 设置系统参数
            baseModule.setup(256);
            System.out.println("✓ 系统参数设置成功");
            
            // 3. 生成密钥
            baseModule.keyGen(Entity.SENDER, "TestSender");
            baseModule.keyGen(Entity.RECEIVER, "TestReceiver");
            System.out.println("✓ 密钥生成成功");
            
            // 4. 创建加密模块
            CryptoModule cryptoModule = new CryptoModule(baseModule);
            System.out.println("✓ CryptoModule 创建成功");
            
            // 5. 测试加密
            Map<Integer, BigInteger> messages = new HashMap<>();
            messages.put(1, new BigInteger("123456789"));
            
            Map<String, Object> encryptionResult = cryptoModule.encrypt("TestSender", 3, messages);
            System.out.println("✓ 加密测试成功");
            
            // 6. 显示加密结果摘要
            System.out.println("\n加密结果摘要:");
            System.out.println("N_i_l: " + encryptionResult.get("N_i_l"));
            System.out.println("T_i_l: " + encryptionResult.get("T_i_l"));
            System.out.println("p_0_i: " + encryptionResult.get("p_0_i"));
            
            System.out.println("\n=== 所有测试通过！===");
            
        } catch (Exception e) {
            System.out.println("✗ 测试失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}








