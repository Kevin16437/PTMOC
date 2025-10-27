# PTMOC 项目使用指南

## 项目概述
PTMOC (Privacy-Preserving Threshold Multi-owner Cryptography) 是一个隐私保护的阈值多所有者密码学系统。

## 项目结构
```
PTMOC/
├── src/                    # 源代码目录
│   └── com/ptmoc/
│       ├── core/          # 核心模块
│       │   ├── BaseModule.java      # 基础模块（系统初始化、密钥管理）
│       │   ├── CryptoModule.java    # 加密模块（加密/解密功能）
│       │   └── EvalModule.java      # 评估模块（同态计算）
│       ├── model/         # 数据模型
│       │   ├── Entity.java         # 实体类型枚举
│       │   ├── KeyPair.java         # 密钥对
│       │   ├── Polynomial.java     # 多项式
│       │   └── PublicParameters.java # 公共参数
│       ├── util/          # 工具类
│       │   ├── CryptoUtil.java     # 加密工具
│       │   └── MathUtil.java       # 数学工具
│       └── test/          # 测试代码
│           └── SimpleTest.java      # 简单测试
├── bin/                   # 编译后的字节码文件
└── build.bat             # 构建脚本
```

## 如何查看项目

### 1. 使用VS Code查看
1. 打开VS Code
2. File → Open Folder → 选择PTMOC文件夹
3. 在左侧文件浏览器中浏览代码
4. 点击文件即可查看和编辑

### 2. 使用Windows资源管理器
1. 打开文件资源管理器
2. 导航到 `F:\F Download\PTMOC`
3. 双击文件即可查看

### 3. 使用命令行查看
```powershell
# 查看项目结构
tree /f

# 查看源代码
type src\com\ptmoc\core\BaseModule.java

# 查看编译后的文件
dir bin\com\ptmoc /s
```

## 如何运行项目

### 方法1：使用构建脚本（推荐）
```cmd
# 双击运行
build.bat

# 或在命令行中运行
.\build.bat
```

### 方法2：手动编译运行
```powershell
# 设置Java环境
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-25.0.0.36-hotspot"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# 编译
javac -cp src -d bin src/com/ptmoc/core/BaseModule.java src/com/ptmoc/core/CryptoModule.java src/com/ptmoc/core/EvalModule.java src/com/ptmoc/model/Entity.java src/com/ptmoc/model/KeyPair.java src/com/ptmoc/model/Polynomial.java src/com/ptmoc/model/PublicParameters.java src/com/ptmoc/util/CryptoUtil.java src/com/ptmoc/util/MathUtil.java src/com/ptmoc/test/SimpleTest.java

# 运行测试
java -cp bin com.ptmoc.test.SimpleTest
```

## 主要功能说明

### BaseModule（基础模块）
- **setup()**: 初始化系统参数
- **keyGen()**: 为实体生成密钥对
- **getKeyPair()**: 获取密钥对
- **saveKeyPair()**: 保存密钥到文件
- **loadKeyPair()**: 从文件加载密钥

### CryptoModule（加密模块）
- **encrypt()**: 加密数据
- **decrypt()**: 解密数据

### EvalModule（评估模块）
- **evaluate()**: 在加密数据上进行计算

## 测试输出说明

运行测试后，你会看到类似这样的输出：
```
=== PTMOC 简单测试 ===
✓ BaseModule 创建成功
✓ 系统参数设置成功
✓ 密钥生成成功
✓ CryptoModule 创建成功
✓ 加密测试成功

加密结果摘要:
N_i_l: [大整数] - 加密参数N
T_i_l: [大整数] - 加密参数T
p_0_i: [大整数] - 公开素数

=== 所有测试通过！===
```

## 开发建议

### 1. 安装VS Code Java扩展
- Extension Pack for Java
- 提供语法高亮、调试、智能提示等功能

### 2. 配置Java环境
- 确保Java路径正确设置
- 使用 `java -version` 验证

### 3. 添加新功能
- 在相应的包中添加新类
- 更新构建脚本
- 添加测试用例

## 常见问题

### Q: 编译失败怎么办？
A: 检查Java环境变量是否正确设置，确保所有依赖文件都存在。

### Q: 如何添加新的测试？
A: 在 `src/com/ptmoc/test/` 目录下创建新的测试类，参考 `SimpleTest.java`。

### Q: 如何修改加密参数？
A: 修改 `BaseModule.setup()` 方法中的参数，如安全参数λ、多项式倍数η等。

## 下一步开发

1. **完善功能**: 实现完整的解密和评估功能
2. **添加依赖管理**: 使用Maven或Gradle
3. **完善测试**: 添加更多测试用例
4. **文档**: 添加JavaDoc注释
5. **性能优化**: 优化大数运算和内存使用




# PTMOC
# PTMOC


# PTMOC


