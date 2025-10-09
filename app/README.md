# Android界面布局实验报告

## 一、实验目的
1. 掌握Android四大基础布局（LinearLayout/ConstraintLayout/TableLayout）的使用方法
2. 理解不同布局的特性及适用场景
3. 实践XML布局文件的编写与效果预览
4. 学习Android UI组件的组合应用

## 二、实验环境
- 开发工具：Android Studio 2025.1.3 (Narwhal)
- 系统环境：Windows 11 / macOS (建议配置见官方文档)
- 参考资料：
    - [Android官方布局文档](https://developer.android.google.cn/guide/topics/ui/declaring-layout.html)
    - [CSDN课程博客](http://blog.csdn.net/fjnu_se/article/details/53734874)

## 三、实验内容与实现

### 1. 基础文本布局（ConstraintLayout）
**文件**：`activity_helloworld.xml`  
**功能**：
- 使用ConstraintLayout实现居中显示"Hello !!!"文本
- 四向约束确保在不同屏幕尺寸下保持居中

### 2. 网格文本布局（LinearLayout嵌套）
**文件**：`activity_linear.xml`  
**功能**：
- 通过垂直LinearLayout嵌套4行水平LinearLayout
- 实现4×4网格文本展示（16个TextView）
- 特色：深色背景(#333333)配白色文字，单元格间距控制


### 3. 表格菜单布局（TableLayout）
**文件**：`activity_table.xml`  
**功能**：
- 模拟软件菜单的表格布局
- 关键特性：`stretchColumns="*"`实现列宽自适应
- 包含操作指令（Open/Save等）与快捷键对照表
- 灰色分隔线(View)增强可读性

### 4. 计算器界面（ConstraintLayout）
**文件**：`activity_constraint.xml`  
**功能**：
- 完整计算器UI实现：
    - 顶部标题栏（绿色背景#247266）
    - 大字体输入/结果显示区
    - 4×4数字按键矩阵（带运算符）
- 特色：使用`layout_constraintHorizontal_weight`实现等宽分布

### 5. 航天旅行应用（ConstraintLayout）
**文件**：`activity_constraint2.xml`  
**功能**：
- 火星旅行主题界面：
    - 顶部三栏导航（空间站/航班/火星车图标）
    - DCA↔MARS双城火箭运输可视化
    - 单程旅行选择器和出发按钮
- 设计亮点：行星图标+火箭元素的组合布局

## 四、布局技术要点

### 1. 线性布局(LinearLayout)
- **垂直/水平排列**：通过`orientation`属性控制
- **权重分配**：使用`layout_weight`实现等比例分配
- **嵌套结构**：适合规整的网格类布局（如文档2）

### 2. 约束布局(ConstraintLayout)
- **相对定位**：通过`app:layout_constraintXXX_toYYYOf`实现精准约束
- **弹性布局**：使用权重(`horizontal_weight`)和屏障(Barrier)特性
- **优势**：减少视图嵌套层级，提升渲染性能（如文档5/6）

### 3. 表格布局(TableLayout)
- **列宽规则**：默认由最宽单元格决定，`stretchColumns`控制拉伸列
- **特殊属性**：`layout_span`实现单元格合并
- **注意事项**：`match_parent`在表格中无效（文档4说明）

## 五、实验步骤
1. 创建新Android项目
2. 按实验要求分别创建对应布局XML文件
3. 使用Android Studio的**Layout Inspector**预览效果