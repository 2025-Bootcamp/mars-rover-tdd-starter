# Task
## 一、汇报位置状态
### Task1
Given 火星车在坐标 (0, 0) 面向北方

When 创建火星车实例获取当前状态

Then 报告状态应为 "(0, 0) N"

## 二、前后移动
### Task2
Given 火星车在 (0, 0) 面向北方

When 执行命令 "M"

Then 报告状态应为 "(0, 1) N"

### Task3
Given 火星车在 (0, 0) 面向北方

When 执行命令 "B"

Then 报告状态应为 "(0, -1) N"


## 三、方向转动
### Task4
Given 火星车在 (0, 0) 面向北方

When 执行命令 "L"

Then 报告状态应为 "(0, 0) W"

### Task5
Given 火星车在 (0, 0) 面向北方

When 执行命令 "R"

Then 报告状态应为 "(0, 0) E"

## 四、批量执行命令
### Task6
Given 火星车在 (0, 0) 面向北方

When 执行命令 "MRMLM"

Then 报告状态应为 "(1, 2) N"

## 五、处理无效指令
### Task6
Given 火星车接收到无效命令（如 "X"）

When 执行包含无效命令的指令串

Then 提示指令异常，拒绝执行