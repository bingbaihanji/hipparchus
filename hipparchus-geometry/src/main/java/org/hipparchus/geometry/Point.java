
package org.hipparchus.geometry;

import java.io.Serializable;

/**
 * 该接口表示一个通用的几何点。
 *
 * @param <S> 空间的类型。
 * @param <P> 空间中点的类型。
 * @see Space 空间
 * @see Vector 向量
 */
public interface Point<S extends Space, P extends Point<S, P>> extends Serializable {

    /**
     * 获取该点所属的空间。
     *
     * @return 包含当前点的空间
     */
    Space getSpace();

    /**
     * 判断该点的任意坐标是否为 NaN（非数字）；若都不是则返回 false。
     *
     * @return 若该点的任意坐标为 NaN 返回 true；否则返回 false
     */
    boolean isNaN();

    /**
     * 计算当前点实例与另一个点之间的距离。
     *
     * @param p 第二个点
     * @return 当前点实例与点 p 之间的距离
     */
    double distance(P p);

    /**
     * 朝另一个点移动。
     * <p>
     * 移动路径是线性的（沿空间曲率），移动距离由比例值控制：
     * 0.0 表示完全不移动，0.5 表示移动到目标点的一半位置，1.0 表示完全移动到目标点。
     * </p>
     *
     * @param other 目标点
     * @param ratio 移动比例
     * @return 移动后的新点
     * @since 4.0
     */
    P moveTowards(P other, double ratio);

}