package org.hipparchus.geometry;

import org.hipparchus.exception.Localizable;

import java.util.Locale;

/**
 * 几何模块异常消息中使用的本地化消息格式枚举。
 * <p>
 * 此枚举中的常量表示可用的本地化字符串格式。这些格式旨在通过简单的属性文件实现本地化，
 * 以常量名称作为键，属性值作为消息格式。常量本身提供了英文源格式，既可以提醒开发人员
 * 了解每种格式所需的参数，也可作为翻译人员创建本地化属性文件的基础，同时还能在部分翻译
 * 缺失时作为默认格式使用。
 * </p>
 */
public enum LocalizedGeometryFormats implements Localizable {

    /**
     * 无法归一化零范数向量。
     */
    CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR("无法归一化零范数向量"),

    /**
     * 顶点过近。
     */
    CLOSE_VERTICES("点 ({0}, {1}, {2}) 附近的顶点过近"),

    /**
     * 最近的正交矩阵行列式为负。
     */
    CLOSEST_ORTHOGONAL_MATRIX_HAS_NEGATIVE_DETERMINANT("最近的正交矩阵的行列式为负数 {0}"),

    /**
     * 边界环相交。
     */
    CROSSING_BOUNDARY_LOOPS("部分轮廓边界环相互交叉"),

    /**
     * 边仅连接到单个面。
     */
    EDGE_CONNECTED_TO_ONE_FACET("连接点 ({0}, {1}, {2}) 和 ({3}, {4}, {5}) 的边仅连接到单个面"),

    /**
     * 面方向不匹配。
     */
    FACET_ORIENTATION_MISMATCH("连接点 ({0}, {1}, {2}) 和 ({3}, {4}, {5}) 的边周围的面方向不匹配"),

    /**
     * 2π环绕时状态不一致。
     */
    INCONSISTENT_STATE_AT_2_PI_WRAPPING("2π 环绕处的状态不一致"),

    /**
     * 非可逆变换。
     */
    NON_INVERTIBLE_TRANSFORM("非可逆仿射变换将部分直线收缩为单个点"),

    /**
     * 非凸（顶点未形成凸包）。
     */
    NOT_CONVEX("顶点按逆时针（CCW）环绕未形成凸包"),

    /**
     * 超平面未定义凸区域。
     */
    NOT_CONVEX_HYPERPLANES("超平面未定义凸区域"),

    /**
     * 不支持指定维度。
     */
    NOT_SUPPORTED_IN_DIMENSION_N("该方法不支持 {0} 维空间"),

    /**
     * 轮廓边界环未闭合。
     */
    OUTLINE_BOUNDARY_LOOP_OPEN("某个轮廓边界环未闭合"),

    /**
     * 面包含多个边界环。
     */
    FACET_WITH_SEVERAL_BOUNDARY_LOOPS("某个面包含多个边界环"),

    /**
     * 点不在平面内。
     */
    OUT_OF_PLANE("点 ({0}, {1}, {2}) 不在平面内"),

    /**
     * 旋转矩阵维度无效。
     */
    ROTATION_MATRIX_DIMENSIONS("{0}x{1} 矩阵无法作为旋转矩阵"),

    /**
     * 无法正交化矩阵。
     */
    UNABLE_TO_ORTHOGONOLIZE_MATRIX("经过 {0} 次迭代仍无法将矩阵正交化"),

    /**
     * 旋转轴范数为零。
     */
    ZERO_NORM_FOR_ROTATION_AXIS("旋转轴的范数为零"),

    /**
     * 旋转定义向量范数为零。
     */
    ZERO_NORM_FOR_ROTATION_DEFINING_VECTOR("旋转定义向量的范数为零"),

    /**
     * 容差过小。
     */
    TOO_SMALL_TOLERANCE("容差 {0,number,0.00000E00} 在计算上不可行，其值小于 {1}（{2,number,0.00000E00}）"),

    /**
     * 旋转顺序名称无效。
     */
    INVALID_ROTATION_ORDER_NAME("值 {0} 不对应任何有效的旋转顺序"),

    /**
     * 无法找到内部点。
     *
     * @since 4.0
     */
    CANNOT_FIND_INSIDE_POINT("经过 {0} 次迭代仍无法找到内部点");

    /**
     * 英文源格式。
     */
    private final String sourceFormat;

    /**
     * 简易构造方法。
     *
     * @param sourceFormat 当无可用的本地化版本时使用的英文源格式
     */
    LocalizedGeometryFormats(final String sourceFormat) {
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
        return getLocalizedString("assets/" + LocalizedGeometryFormats.class.getName().replaceAll("\\.", "/"),
                name(), locale);
    }

}