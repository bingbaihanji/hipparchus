package org.hipparchus.geometry.enclosing;

import org.hipparchus.geometry.Point;
import org.hipparchus.geometry.Space;

import java.io.Serializable;

/**
 * 表示包围若干点的几何包围球类。
 *
 * @param <S> 空间类型。
 * @param <P> 点类型。
 * @see Space 空间
 * @see Point 点
 * @see Encloser 包围球计算算法
 */
public class EnclosingBall<S extends Space, P extends Point<S, P>> implements Serializable {

    /**
     * 序列化唯一标识（UID）。
     */
    private static final long serialVersionUID = 20140126L;

    /**
     * 球心。
     */
    private final P center;

    /**
     * 球的半径。
     */
    private final double radius;

    /**
     * 用于定义该包围球的支撑点。
     */
    private final P[] support;

    /**
     * 简易构造方法。
     *
     * @param center  包围球的球心
     * @param radius  包围球的半径
     * @param support 用于定义该包围球的支撑点（可变参数）
     */
    @SafeVarargs
    public EnclosingBall(final P center, final double radius, final P... support) {
        this.center = center;
        this.radius = radius;
        this.support = support.clone();
    }

    /**
     * 获取包围球的球心。
     *
     * @return 包围球的球心
     */
    public P getCenter() {
        return center;
    }

    /**
     * 获取包围球的半径。
     *
     * @return 包围球的半径（空球时半径可为负数）
     */
    public double getRadius() {
        return radius;
    }

    /**
     * 获取用于定义该包围球的支撑点。
     * <p>返回支撑点数组的克隆副本，避免外部修改内部数据。</p>
     *
     * @return 用于定义该包围球的支撑点数组
     */
    public P[] getSupport() {
        return support.clone();
    }

    /**
     * 获取用于定义该包围球的支撑点数量。
     *
     * @return 支撑点的数量
     */
    public int getSupportSize() {
        return support.length;
    }

    /**
     * 判断指定点是否在包围球内或边界上。
     *
     * @param point 待检测的点
     * @return 若点在球内或边界上返回 true，否则返回 false
     */
    public boolean contains(final P point) {
        return point.distance(center) <= radius;
    }

    /**
     * 判断指定点是否在扩大指定余量后的包围球内或边界上。
     *
     * @param point  待检测的点
     * @param margin 扩大的余量值
     * @return 若点在扩大余量后的球内或边界上返回 true，否则返回 false
     */
    public boolean contains(final P point, final double margin) {
        return point.distance(center) <= radius + margin;
    }

}