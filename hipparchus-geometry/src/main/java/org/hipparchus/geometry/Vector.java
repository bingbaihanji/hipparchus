package org.hipparchus.geometry;

import org.hipparchus.analysis.polynomials.SmoothStepFactory;
import org.hipparchus.exception.MathIllegalArgumentException;
import org.hipparchus.exception.MathRuntimeException;
import org.hipparchus.util.Blendable;

import java.text.NumberFormat;

/**
 * 该接口表示向量空间中的通用向量，或仿射空间中的点。
 *
 * @param <S> 空间的类型。
 * @param <V> 实现此接口的向量类型。
 * @see Space 空间
 * @see Point 点
 */
public interface Vector<S extends Space, V extends Vector<S, V>> extends Point<S, V>, Blendable<V> {

    /**
     * 获取向量空间的零向量，或仿射空间的原点。
     *
     * @return 向量空间的零向量，或仿射空间的原点
     */
    V getZero();

    /**
     * 获取该向量的 L<sub>1</sub> 范数（曼哈顿范数）。
     *
     * @return 该向量的 L<sub>1</sub> 范数
     */
    double getNorm1();

    /**
     * 获取该向量的 L<sub>2</sub> 范数（欧几里得范数）。
     *
     * @return 该向量的欧几里得范数
     * @since 4.1
     */
    default double getNorm2() {
        return getNorm();
    }

    /**
     * 获取该向量 2-范数的平方。
     *
     * @return 该向量欧几里得范数的平方
     * @since 4.1
     */
    default double getNorm2Sq() {
        return getNorm2() * getNorm2();
    }

    /**
     * 获取该向量最常用的范数（默认是欧几里得范数）。
     *
     * @return 该向量的范数
     */
    double getNorm();

    /**
     * 获取该向量范数的平方。
     *
     * @return 该向量欧几里得范数的平方
     * @deprecated 从 4.1 版本开始弃用，请使用 getNorm2Sq 方法
     */
    @Deprecated
    double getNormSq();

    /**
     * 获取该向量的 L<sub>&infin;</sub> 范数（无穷范数/切比雪夫范数）。
     *
     * @return 该向量的 L<sub>&infin;</sub> 范数
     */
    double getNormInf();

    /**
     * 将另一个向量与当前向量相加。
     *
     * @param v 要相加的向量
     * @return 相加后的新向量
     */
    V add(V v);

    /**
     * 将一个缩放后的向量与当前向量相加。
     *
     * @param factor 相加前应用到向量 v 上的缩放因子
     * @param v      要相加的向量
     * @return 相加后的新向量
     */
    V add(double factor, V v);

    /**
     * 从当前向量中减去另一个向量。
     *
     * @param v 要减去的向量
     * @return 相减后的新向量
     */
    V subtract(V v);

    /**
     * 从当前向量中减去一个缩放后的向量。
     *
     * @param factor 相减前应用到向量 v 上的缩放因子
     * @param v      要减去的向量
     * @return 相减后的新向量
     */
    V subtract(double factor, V v);

    /**
     * 获取当前向量的相反向量。
     *
     * @return 与当前向量方向相反的新向量
     */
    V negate();

    /**
     * 获取与当前向量同向的归一化向量（单位向量）。
     *
     * @return 归一化后的新向量
     * @throws MathRuntimeException 当向量范数为 0 时抛出此异常（零向量无法归一化）
     */
    default V normalize() throws MathRuntimeException {
        double s = getNorm();
        if (s == 0) {
            throw new MathRuntimeException(LocalizedGeometryFormats.CANNOT_NORMALIZE_A_ZERO_NORM_VECTOR);
        }
        return scalarMultiply(1 / s);
    }

    /**
     * 将当前向量与标量相乘。
     *
     * @param a 标量值
     * @return 标量乘法后的新向量
     */
    V scalarMultiply(double a);

    /**
     * 判断该向量是否存在任意坐标为无穷大，且无坐标为 NaN（非数字）；否则返回 false。
     *
     * @return 若任意坐标为无穷大且无 NaN 返回 true；否则返回 false
     */
    boolean isInfinite();

    /**
     * 根据 L<sub>1</sub> 范数计算当前向量与另一个向量之间的距离。
     * <p>调用此方法等价于执行：
     * <code>q.subtract(p).getNorm1()</code>，区别是不会创建中间向量</p>
     *
     * @param v 第二个向量
     * @return 当前向量与向量 v 之间的 L<sub>1</sub> 范数距离
     */
    double distance1(V v);

    /**
     * 根据 L<sub>&infin;</sub> 范数计算当前向量与另一个向量之间的距离。
     * <p>调用此方法等价于执行：
     * <code>q.subtract(p).getNormInf()</code>，区别是不会创建中间向量</p>
     *
     * @param v 第二个向量
     * @return 当前向量与向量 v 之间的 L<sub>&infin;</sub> 范数距离
     */
    double distanceInf(V v);

    /**
     * 计算当前向量与另一个向量之间距离的平方。
     * <p>调用此方法等价于执行：
     * <code>q.subtract(p).getNorm2Sq()</code>，区别是不会创建中间向量</p>
     *
     * @param v 第二个向量
     * @return 当前向量与向量 v 之间距离的平方
     */
    double distanceSq(V v);

    /**
     * 计算当前向量与另一个向量的点积（内积）。
     *
     * @param v 第二个向量
     * @return 当前向量与向量 v 的点积
     */
    double dotProduct(V v);

    /**
     * 获取该向量的字符串表示形式。
     *
     * @param format 用于格式化向量分量的自定义数字格式
     * @return 该向量的字符串表示
     */
    String toString(NumberFormat format);

    /**
     * {@inheritDoc}
     */
    @Override
    default V blendArithmeticallyWith(V other, double blendingValue)
            throws MathIllegalArgumentException {
        SmoothStepFactory.checkBetweenZeroAndOneIncluded(blendingValue);
        return this.scalarMultiply(1 - blendingValue).add(other.scalarMultiply(blendingValue));
    }
}