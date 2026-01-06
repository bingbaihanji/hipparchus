package org.hipparchus.exception;

import java.util.Locale;

/**
 * 用于异常消息中本地化消息格式的枚举。
 * <p>
 * 此枚举中的常量表示可用的本地化字符串格式。这些格式旨在通过简单的属性文件进行本地化，
 * 使用常量名称作为键，属性值作为消息格式。
 * 常量自身中提供的英文源格式有三个作用：提醒开发人员了解每种格式所需的参数，
 * 作为翻译人员创建本地化属性文件的基础，以及在某些翻译缺失时作为默认格式。
 * </p>
 */
public enum LocalizedCoreFormats implements Localizable {

    /**
     * 数组大小超过最大变量数。
     */
    ARRAY_SIZE_EXCEEDS_MAX_VARIABLES("数组大小不能大于 {0}"),

    /**
     * 数组大小的差值应为1。
     */
    ARRAY_SIZES_SHOULD_HAVE_DIFFERENCE_1("数组大小的差值应为 1（{0} != {1} + 1）"),

    /**
     * 数组求和结果为零。
     */
    ARRAY_SUMS_TO_ZERO("数组求和结果为零"),

    /**
     * 至少需要一列。
     */
    AT_LEAST_ONE_COLUMN("矩阵必须至少有一列"),

    /**
     * 至少需要一行。
     */
    AT_LEAST_ONE_ROW("矩阵必须至少有一行"),

    /**
     * 频宽
     */
    BANDWIDTH("频宽（{0}）"),

    /**
     * 贝塞尔函数参数错误。
     */
    BESSEL_FUNCTION_BAD_ARGUMENT("无法为 x = {1} 计算 {0} 阶贝塞尔函数"),

    /**
     * 贝塞尔函数收敛失败。
     */
    BESSEL_FUNCTION_FAILED_CONVERGENCE("{0} 阶贝塞尔函数在 x = {1} 处计算时收敛失败"),

    /**
     * 二项式系数参数顺序无效。
     */
    BINOMIAL_INVALID_PARAMETERS_ORDER("计算二项式系数 (n, k) 时必须满足 n >= k，实际传入 k = {0}, n = {1}"),

    /**
     * 二项式系数参数为负数。
     */
    BINOMIAL_NEGATIVE_PARAMETER("计算二项式系数 (n, k) 时必须满足 n >= 0，实际传入 n = {0}"),

    /**
     * 无法计算0次单位根。
     */
    CANNOT_COMPUTE_0TH_ROOT_OF_UNITY("无法计算 0 次单位根，结果不确定"),

    /**
     * 当alpha为特定值时无法计算0处的贝塔密度。
     */
    CANNOT_COMPUTE_BETA_DENSITY_AT_0_FOR_SOME_ALPHA("当 alpha = {0,number} 时，无法计算 0 处的贝塔密度"),

    /**
     * 当beta为特定值时无法计算1处的贝塔密度。
     */
    CANNOT_COMPUTE_BETA_DENSITY_AT_1_FOR_SOME_BETA("当 beta = %.3g 时，无法计算 1 处的贝塔密度"),

    /**
     * 无法为负数n计算n次方根。
     */
    CANNOT_COMPUTE_NTH_ROOT_FOR_NEGATIVE_N("无法为 null 或负数 n 计算 n 次方根：{0}"),

    /**
     * 无法丢弃负数个元素。
     */
    CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS("无法丢弃负数个元素（{0}）"),

    /**
     * 无法将实例格式化为复数。
     */
    CANNOT_FORMAT_INSTANCE_AS_COMPLEX("无法将 {0} 类型的实例格式化为复数"),

    /**
     * 无法将对象格式化为分数。
     */
    CANNOT_FORMAT_OBJECT_TO_FRACTION("无法将给定对象格式化为分数形式的数字"),

    /**
     * 无法从空数组中替换元素。
     */
    CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY("无法从空数组中替换元素"),

    /**
     * 列索引。
     */
    COLUMN_INDEX("列索引（{0}）"), /* 保留 */

    /**
     * 复数不能被视为实数。
     */
    COMPLEX_CANNOT_BE_CONSIDERED_A_REAL_NUMBER("复数（{0},{1}）不能被视为实数"),

    /**
     * 约束条件。
     */
    CONSTRAINT("约束条件"), /* 保留 */

    /**
     * 连分数收敛到无穷大（发散）。
     */
    CONTINUED_FRACTION_INFINITY_DIVERGENCE("连分数收敛值在 {0} 处发散到正/负无穷大"),

    /**
     * 连分数收敛到NaN（发散）。
     */
    CONTINUED_FRACTION_NAN_DIVERGENCE("连分数在 {0} 处发散到 NaN"),

    /**
     * 收缩条件小于扩展因子。
     */
    CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR("收缩条件（{0}）小于扩展因子（{1}）。这将导致扩展和收缩的无限循环，因为新扩展的内部存储数组会立即满足收缩条件。"),

    /**
     * 收缩条件小于1。
     */
    CONTRACTION_CRITERIA_SMALLER_THAN_ONE("收缩条件小于 1（{0}）。这将导致扩展和收缩的无限循环，因为长度等于元素数量的内部存储数组会满足收缩条件。"),

    /**
     * 收敛失败。
     */
    CONVERGENCE_FAILED("收敛失败"), /* 保留 */

    /**
     * 累积概率返回NaN。
     */
    CUMULATIVE_PROBABILITY_RETURNED_NAN("累积概率函数在参数 {0} 处返回 NaN，p = {1}"),

    /**
     * 求导阶数不被允许。
     */
    DERIVATION_ORDER_NOT_ALLOWED("此处不允许使用 {0} 阶求导"),

    /**
     * 行长度不一致。
     */
    DIFFERENT_ROWS_LENGTHS("部分行的长度为 {0}，而其他行的长度为 {1}"),

    /**
     * 摘要未初始化。
     */
    DIGEST_NOT_INITIALIZED("摘要未初始化"),

    /**
     * 维度不匹配（2x2）。
     */
    DIMENSIONS_MISMATCH_2x2("预期维度为 {2}x{3}，但实际得到 {0}x{1}"), /* 保留 */

    /**
     * 维度不匹配。
     */
    DIMENSIONS_MISMATCH("维度不一致：{0} != {1}"), /* 保留 */

    /**
     * 离散累积概率返回NaN。
     */
    DISCRETE_CUMULATIVE_PROBABILITY_RETURNED_NAN("离散累积概率函数在参数 {0} 处返回 NaN"),

    /**
     * 分布未加载。
     */
    DISTRIBUTION_NOT_LOADED("分布未加载"),

    /**
     * 重复的横坐标导致除以零。
     */
    DUPLICATED_ABSCISSA_DIVISION_BY_ZERO("重复的横坐标 {0} 导致除以零"),

    /**
     * 插值样本为空。
     */
    EMPTY_INTERPOLATION_SAMPLE("插值用的样本为空"),

    /**
     * 多项式系数数组为空。
     */
    EMPTY_POLYNOMIALS_COEFFICIENTS_ARRAY("多项式系数数组为空"), /* 保留 */

    /**
     * 选中的列索引数组为空。
     */
    EMPTY_SELECTED_COLUMN_INDEX_ARRAY("选中的列索引数组为空"),

    /**
     * 选中的行索引数组为空。
     */
    EMPTY_SELECTED_ROW_INDEX_ARRAY("选中的行索引数组为空"),

    /**
     * 端点未指定有效区间。
     */
    ENDPOINTS_NOT_AN_INTERVAL("端点未指定有效区间：[{0}, {1}]"),

    /**
     * 求值。
     */
    EVALUATION("求值"), /* 保留 */

    /**
     * 扩展因子小于1。
     */
    EXPANSION_FACTOR_SMALLER_THAN_ONE("扩展因子小于 1（{0}）"),

    /**
     * 阶乘参数为负数。
     */
    FACTORIAL_NEGATIVE_PARAMETER("计算 n! 时必须满足 n >= 0，实际传入 n = {0}"),

    /**
     * 区间二分失败。
     */
    FAILED_BRACKETING("迭代次数={4}，最大迭代次数={5}，初始值={6}，下界={7}，上界={8}，最终 a 值={0}，最终 b 值={1}，f(a)={2}，f(b)={3}"),

    /**
     * 矩阵分解失败。
     */
    FAILED_DECOMPOSITION("{0}x{1} 矩阵分解失败"),

    /**
     * 分数转换失败。
     */
    FAILED_FRACTION_CONVERSION("经过 {1} 次迭代后，仍无法将 {0} 转换为分数"),

    /**
     * 前{0}列尚未初始化。
     */
    FIRST_COLUMNS_NOT_INITIALIZED_YET("前 {0} 列尚未初始化"),

    /**
     * 前{0}行尚未初始化。
     */
    FIRST_ROWS_NOT_INITIALIZED_YET("前 {0} 行尚未初始化"),

    /**
     * 分数转换溢出。
     */
    FRACTION_CONVERSION_OVERFLOW("将 {0} 转换为分数时发生溢出（{1}/{2}）"),

    /**
     * 最大公约数（GCD）溢出32位。
     */
    GCD_OVERFLOW_32_BITS("溢出：gcd({0}, {1}) 结果为 2^31"),

    /**
     * 最大公约数（GCD）溢出64位。
     */
    GCD_OVERFLOW_64_BITS("溢出：gcd({0}, {1}) 结果为 2^63"),

    /**
     * 算子条件数过大（病态算子）。
     */
    ILL_CONDITIONED_OPERATOR("条件数 {1} 过大 "),

    /**
     * 索引大于最大值。
     */
    INDEX_LARGER_THAN_MAX("指定的索引：{0} 大于当前最大索引 {1}"),

    /**
     * 索引非正数。
     */
    INDEX_NOT_POSITIVE("索引（{0}）非正数"),

    /**
     * 索引。
     */
    INDEX("索引（{0}）"), /* 保留 */

    /**
     * 非有限数值。
     */
    NOT_FINITE_NUMBER("{0} 不是有限数值"), /* 保留 */

    /**
     * 无限区间边界。
     */
    INFINITE_BOUND("区间边界必须为有限值"),

    /**
     * 数组元素。
     */
    ARRAY_ELEMENT("索引 {1} 处的值为 {0}"), /* 保留 */

    /**
     * 数组包含无限元素。
     */
    INFINITE_ARRAY_ELEMENT("数组包含无限元素，索引 {1} 处的值为 {0}"),

    /**
     * 无限值转换失败。
     */
    INFINITE_VALUE_CONVERSION("无法转换无限值"),

    /**
     * 初始容量非正数。
     */
    INITIAL_CAPACITY_NOT_POSITIVE("初始容量（{0}）非正数"),

    /**
     * 初始列号晚于最终列号。
     */
    INITIAL_COLUMN_AFTER_FINAL_COLUMN("初始列号 {1} 晚于最终列号 {0}"),

    /**
     * 初始行号晚于最终行号。
     */
    INITIAL_ROW_AFTER_FINAL_ROW("初始行号 {1} 晚于最终行号 {0}"),

    /**
     * 数据不足。
     */
    INSUFFICIENT_DATA("数据不足"),

    /**
     * 维度不足。
     */
    INSUFFICIENT_DIMENSION("维度不足 {0}，至少需要 {1} 维"),

    /**
     * 维度。
     */
    DIMENSION("维度（{0}）"), /* 保留 */

    /**
     * 样本中观测点数量不足。
     */
    INSUFFICIENT_OBSERVED_POINTS_IN_SAMPLE("样本中包含 {0} 个观测点，至少需要 {1} 个"),

    /**
     * 行和列数量不足。
     */
    INSUFFICIENT_ROWS_AND_COLUMNS("数据不足：仅包含 {0} 行和 {1} 列。"),

    /**
     * 内部错误。
     */
    INTERNAL_ERROR("内部错误，请前往 {0} 提交 bug 报告"),

    /**
     * 无效的最大迭代次数。
     */
    INVALID_MAX_ITERATIONS("最大迭代次数取值错误：{0}"),

    /**
     * 迭代次数。
     */
    ITERATIONS("迭代次数"), /* 保留 */

    /**
     * 最小公倍数（LCM）溢出32位。
     */
    LCM_OVERFLOW_32_BITS("溢出：lcm({0}, {1}) 结果为 2^31"),

    /**
     * 最小公倍数（LCM）溢出64位。
     */
    LCM_OVERFLOW_64_BITS("溢出：lcm({0}, {1}) 结果为 2^63"),

    /**
     * 下界不小于上界。
     */
    LOWER_BOUND_NOT_BELOW_UPPER_BOUND("下界（{0}）必须严格小于上界（{1}）"), /* 保留 */

    /**
     * 下端点高于上端点。
     */
    LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT("下端点（{0}）必须小于或等于上端点（{1}）"),

    /**
     * 求值次数。
     */
    EVALUATIONS("求值次数"), /* 保留 */

    /**
     * 超出最大计数。
     */
    MAX_COUNT_EXCEEDED("超出最大计数（{0}）"), /* 保留 */

    /**
     * 索引处元素为NaN。
     */
    NAN_ELEMENT_AT_INDEX("索引 {0} 处的元素为 NaN"),

    /**
     * NaN值转换失败。
     */
    NAN_VALUE_CONVERSION("无法转换 NaN 值"),

    /**
     * 负定矩阵。
     */
    NEGATIVE_DEFINITE_MATRIX("负定矩阵"),

    /**
     * 复数模为负数。
     */
    NEGATIVE_COMPLEX_MODULE("复数模为负数 {0}"),

    /**
     * 索引处元素为负数。
     */
    NEGATIVE_ELEMENT_AT_INDEX("索引 {0} 处的元素为负数：{1}"),

    /**
     * 成功次数。
     */
    NUMBER_OF_SUCCESSES("成功次数（{0}）"), /* 保留 */

    /**
     * 插值点数量。
     */
    NUMBER_OF_INTERPOLATION_POINTS("插值点数量（{0}）"), /* 保留 */

    /**
     * 试验次数。
     */
    NUMBER_OF_TRIALS("试验次数（{0}）"),

    /**
     * 鲁棒性迭代次数。
     */
    ROBUSTNESS_ITERATIONS("鲁棒性迭代次数（{0}）"),

    /**
     * 起始位置。
     */
    START_POSITION("起始位置（{0}）"), /* 保留 */

    /**
     * 连分数不收敛。
     */
    NON_CONVERGENT_CONTINUED_FRACTION("连分数收敛值在 {1} 处未收敛（迭代次数少于 {0} 次）"),

    /**
     * 非方阵。
     */
    NON_SQUARE_MATRIX("非方阵（{0}x{1}）"),

    /**
     * 范数。
     */
    NORM("范数（{0}）"), /* 保留 */

    /**
     * 归一化到无限值。
     */
    NORMALIZE_INFINITE("无法归一化到无限值"),

    /**
     * 归一化到NaN。
     */
    NORMALIZE_NAN("无法归一化到 NaN"),

    /**
     * 非递减序列。
     */
    NOT_DECREASING_SEQUENCE("点 {3} 和 {2} 不满足递减条件（{1} < {0}）"), /* 保留 */

    /**
     * 样条分区中点数量不足。
     */
    NOT_ENOUGH_POINTS_IN_SPLINE_PARTITION("样条分区至少需要 {0} 个点，实际只有 {1} 个"),

    /**
     * 非递增序列。
     */
    NOT_INCREASING_SEQUENCE("点 {3} 和 {2} 不满足递增条件（{1} > {0}）"), /* 保留 */

    /**
     * 非正定矩阵。
     */
    NOT_POSITIVE_DEFINITE_MATRIX("非正定矩阵"), /* 保留 */

    /**
     * 非正定线性算子。
     */
    NON_POSITIVE_DEFINITE_OPERATOR("非正定线性算子"), /* 保留 */

    /**
     * 非自伴线性算子。
     */
    NON_SELF_ADJOINT_OPERATOR("非自伴线性算子"), /* 保留 */

    /**
     * 非方阵线性算子。
     */
    NON_SQUARE_OPERATOR("非方阵线性算子（{0}x{1}）"), /* 保留 */

    /**
     * 自由度。
     */
    DEGREES_OF_FREEDOM("自由度（{0}）"), /* 保留 */

    /**
     * 指数非正数。
     */
    NOT_POSITIVE_EXPONENT("无效的指数 {0}（必须为正数）"),

    /**
     * 元素数量应为正数。
     */
    NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE("元素数量应为正数（{0}）"),

    /**
     * 基数。
     */
    BASE("基数（{0}）"), /* 保留 */

    /**
     * 指数。
     */
    EXPONENT("指数（{0}）"), /* 保留 */

    /**
     * 长度。
     */
    LENGTH("长度（{0}）"), /* 保留 */

    /**
     * 均值。
     */
    MEAN("均值（{0}）"), /* 保留 */

    /**
     * 样本数量非正数。
     */
    NOT_POSITIVE_NUMBER_OF_SAMPLES("样本数量非正数：{0}"),

    /**
     * 样本数量。
     */
    NUMBER_OF_SAMPLES("样本数量（{0}）"), /* 保留 */

    /**
     * 置换大小。
     */
    PERMUTATION_SIZE("置换大小（{0}）"), /* 保留 */

    /**
     * 总体大小。
     */
    POPULATION_SIZE("总体大小（{0}）"), /* 保留 */

    /**
     * 缩放因子非正数。
     */
    NOT_POSITIVE_SCALE("缩放因子必须为正数（{0}）"),

    /**
     * 缩放因子。
     */
    SCALE("缩放因子（{0}）"), /* 保留 */

    /**
     * 形状参数。
     */
    SHAPE("形状参数（{0}）"), /* 保留 */

    /**
     * 标准差。
     */
    STANDARD_DEVIATION("标准差（{0}）"), /* 保留 */

    /**
     * 窗口大小非正数。
     */
    NOT_POSITIVE_WINDOW_SIZE("窗口大小必须为正数（{0}）"),

    /**
     * 非严格递减序列。
     */
    NOT_STRICTLY_DECREASING_SEQUENCE("点 {3} 和 {2} 不满足严格递减条件（{1} <= {0}）"), /* 保留 */

    /**
     * 非严格递增序列。
     */
    NOT_STRICTLY_INCREASING_SEQUENCE("点 {3} 和 {2} 不满足严格递增条件（{1} >= {0}）"), /* 保留 */

    /**
     * 非对称矩阵。
     */
    NON_SYMMETRIC_MATRIX("非对称矩阵：({0},{1}) 和 ({1},{0}) 位置的元素差值大于 {2}"), /* 保留 */

    /**
     * 所有起始点均未收敛。
     */
    NO_CONVERGENCE_WITH_ANY_START_POINT("{0} 个起始点均未收敛"), /* 保留 */

    /**
     * 无数据。
     */
    NO_DATA("无数据"), /* 保留 */

    /**
     * 尚未计算出最优解。
     */
    NO_OPTIMUM_COMPUTED_YET("尚未计算出最优解"), /* 保留 */

    /**
     * 不允许NaN值。
     */
    NAN_NOT_ALLOWED("不允许使用 NaN 值"),

    /**
     * 不允许null值。
     */
    NULL_NOT_ALLOWED("不允许使用 null 值"), /* 保留 */

    /**
     * 不允许空数组或长度为0的数组。
     */
    ARRAY_ZERO_LENGTH_OR_NULL_NOT_ALLOWED("不允许使用 null 或长度为 0 的数组"),

    /**
     * 分母。
     */
    DENOMINATOR("分母"), /* 保留 */

    /**
     * 分母格式。
     */
    DENOMINATOR_FORMAT("分母格式"), /* 保留 */

    /**
     * 分数。
     */
    FRACTION("分数"), /* 保留 */

    /**
     * 函数。
     */
    FUNCTION("函数"), /* 保留 */

    /**
     * 虚数格式。
     */
    IMAGINARY_FORMAT("虚数格式"), /* 保留 */

    /**
     * 输入数组。
     */
    INPUT_ARRAY("输入数组"), /* 保留 */

    /**
     * 分子。
     */
    NUMERATOR("分子"), /* 保留 */

    /**
     * 分子格式。
     */
    NUMERATOR_FORMAT("分子格式"), /* 保留 */

    /**
     * 实数格式。
     */
    REAL_FORMAT("实数格式"), /* 保留 */

    /**
     * 整体格式。
     */
    WHOLE_FORMAT("整体格式"), /* 保留 */

    /**
     * 数值过大。
     */
    NUMBER_TOO_LARGE("{0} 大于最大值（{1}）"), /* 保留 */

    /**
     * 数值过小。
     */
    NUMBER_TOO_SMALL("{0} 小于最小值（{1}）"), /* 保留 */

    /**
     * 数值过大（边界不包含）。
     */
    NUMBER_TOO_LARGE_BOUND_EXCLUDED("{0} 大于或等于最大值（{1}）"), /* 保留 */

    /**
     * 数值过小（边界不包含）。
     */
    NUMBER_TOO_SMALL_BOUND_EXCLUDED("{0} 小于或等于最小值（{1}）"), /* 保留 */

    /**
     * 成功次数大于总体大小。
     */
    NUMBER_OF_SUCCESS_LARGER_THAN_POPULATION_SIZE("成功次数（{0}）必须小于或等于总体大小（{1}）"),

    /**
     * 分子相乘后溢出。
     */
    NUMERATOR_OVERFLOW_AFTER_MULTIPLY("溢出，分子相乘后过大：{0}"),

    /**
     * 条目处的观测计数均为零。
     */
    OBSERVED_COUNTS_BOTTH_ZERO_FOR_ENTRY("条目 {0} 处的观测计数均为零"),

    /**
     * 单位根索引超出范围。
     */
    OUT_OF_RANGE_ROOT_OF_UNITY_INDEX("单位根索引 {0} 超出范围（必须在 [{1};{2}] 内）"),

    /**
     * 超出范围。
     */
    OUT_OF_RANGE("超出范围"), /* 保留 */

    /**
     * 超出范围（简易版）。
     */
    OUT_OF_RANGE_SIMPLE("{0} 超出 [{1}, {2}] 范围"), /* 保留 */

    /**
     * 左侧超出范围。
     */
    OUT_OF_RANGE_LEFT("{0} 超出 ({1}, {2}] 范围"),

    /**
     * 溢出。
     */
    OVERFLOW("溢出"), /* 保留 */

    /**
     * 分数溢出。
     */
    OVERFLOW_IN_FRACTION("分数 {0}/{1} 溢出，无法取反"),

    /**
     * 加法溢出。
     */
    OVERFLOW_IN_ADDITION("加法溢出：{0} + {1}"),

    /**
     * 减法溢出。
     */
    OVERFLOW_IN_SUBTRACTION("减法溢出：{0} - {1}"),

    /**
     * 乘法溢出。
     */
    OVERFLOW_IN_MULTIPLICATION("乘法溢出：{0} * {1}"),

    /**
     * 置换大小超过n。
     */
    PERMUTATION_EXCEEDS_N("置换大小（{0}）超出置换域（{1}）"), /* 保留 */

    /**
     * 多项式。
     */
    POLYNOMIAL("多项式"), /* 保留 */

    /**
     * 单位根尚未计算。
     */
    ROOTS_OF_UNITY_NOT_COMPUTED_YET("单位根尚未计算"),

    /**
     * 行索引。
     */
    ROW_INDEX("行索引（{0}）"), /* 保留 */

    /**
     * 非包围根的区间。
     */
    NOT_BRACKETING_INTERVAL("区间未包围根：f({0,number,##0.################E0}) = {2,number,##0.################E0}, f({1,number,##0.################E0}) = {3,number,##0.################E0}"),

    /**
     * 起始点不在区间内。
     */
    START_POINT_NOT_IN_INTERVAL("起始点 {0} 不在区间 [{1}, {2}] 内"),

    /**
     * 样本大小超过集合大小。
     */
    SAMPLE_SIZE_EXCEEDS_COLLECTION_SIZE("样本大小（{0}）超过集合大小（{1}）"), /* 保留 */

    /**
     * 样本大小大于总体大小。
     */
    SAMPLE_SIZE_LARGER_THAN_POPULATION_SIZE("样本大小（{0}）必须小于或等于总体大小（{1}）"),

    /**
     * 简易消息。
     */
    SIMPLE_MESSAGE("{0}"),

    /**
     * 奇异矩阵。
     */
    SINGULAR_MATRIX("矩阵奇异"), /* 保留 */

    /**
     * 奇异算子。
     */
    SINGULAR_OPERATOR("算子奇异"),

    /**
     * 子数组结束位置超出数组末尾。
     */
    SUBARRAY_ENDS_AFTER_ARRAY_END("子数组结束位置超出数组末尾"),

    /**
     * 截断奇异值过大。
     */
    TOO_LARGE_CUTOFF_SINGULAR_VALUE("截断奇异值为 {0}，最大不应超过 {1}"),

    /**
     * 要丢弃的元素数量超过数组长度。
     */
    TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY("无法从包含 {1} 个元素的数组中丢弃 {0} 个元素"),

    /**
     * 未知模式。
     */
    UNKNOWN_MODE("未知模式 {0}，已知模式：{1}（{2}）、{3}（{4}）、{5}（{6}）、{7}（{8}）、{9}（{10}）和 {11}（{12}）"),

    /**
     * 无法解析为指定类型。
     */
    CANNOT_PARSE_AS_TYPE("字符串 \"{0}\" 无法从位置 {1} 解析为 {2} 类型的对象"), /* 保留 */

    /**
     * 无法解析。
     */
    CANNOT_PARSE("字符串 \"{0}\" 无法从位置 {1} 解析"), /* 保留 */

    /**
     * 不支持的操作。
     */
    UNSUPPORTED_OPERATION("不支持的操作"), /* 保留 */

    /**
     * 算术异常。
     */
    ARITHMETIC_EXCEPTION("算术异常"), /* 保留 */

    /**
     * 非法状态。
     */
    ILLEGAL_STATE("非法状态"), /* 保留 */

    /**
     * 用户异常。
     */
    USER_EXCEPTION("用户代码中产生的异常"), /* 保留 */

    /**
     * URL 不包含任何数据。
     */
    URL_CONTAINS_NO_DATA("URL {0} 不包含任何数据"),

    /**
     * 向量必须至少有一个元素。
     */
    VECTOR_MUST_HAVE_AT_LEAST_ONE_ELEMENT("向量必须至少有一个元素"),

    /**
     * 权重数组至少有一个非零值。
     */
    WEIGHT_AT_LEAST_ONE_NON_ZERO("权重数组必须至少包含一个非零值"),

    /**
     * 点数量错误。
     */
    WRONG_NUMBER_OF_POINTS("需要 {0} 个点，但实际只有 {1} 个"),

    /**
     * 点数量。
     */
    NUMBER_OF_POINTS("点数量（{0}）"), /* 保留 */

    /**
     * 分母为零。
     */
    ZERO_DENOMINATOR("分母必须不为 0"), /* 保留 */

    /**
     * 分数中的分母为零。
     */
    ZERO_DENOMINATOR_IN_FRACTION("分数 {0}/{1} 中的分母为零"),

    /**
     * 除数分数为零。
     */
    ZERO_FRACTION_TO_DIVIDE_BY("除数分数不能为零：{0}/{1}"),

    /**
     * 零范数。
     */
    ZERO_NORM("零范数"),

    /**
     * 此处不允许使用零。
     */
    ZERO_NOT_ALLOWED("此处不允许使用零"),

    /**
     * 状态维度为零。
     */
    ZERO_STATE_SIZE("状态维度必须不为 0"),

    /**
     * 右边界大于左边界。
     */
    RIGHT_EDGE_GREATER_THAN_LEFT_EDGE("左边界 {0} 应小于右边界 {1}"),

    /**
     * 输入值应在0到1之间（包含边界）。
     */
    INPUT_EXPECTED_BETWEEN_ZERO_AND_ONE_INCLUDED("输入值 {0} 应在 [0:1] 范围内"),

    /**
     * 不规则网格。
     */
    IRREGULAR_GRID("网格在索引 {1} 处应包含 {0} 个元素，实际包含 {2} 个元素"),

    /**
     * 网格点未对齐。
     */
    MISALIGNED_GRID_POINT("索引 {0} 处的网格点坐标应为 {1}，但偏离了 {2}");

    /**
     * 英文源格式。
     */
    private final String sourceFormat;

    /**
     * 简易构造方法。
     *
     * @param sourceFormat 当没有可用的本地化版本时，使用的英文源格式
     */
    LocalizedCoreFormats(final String sourceFormat) {
        this.sourceFormat = sourceFormat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getSourceString() {
        return sourceFormat;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getLocalizedString(final Locale locale) {
        return getLocalizedString("assets/" + LocalizedCoreFormats.class.getName().replaceAll("\\.", "/"),
                name(), locale);
    }

}