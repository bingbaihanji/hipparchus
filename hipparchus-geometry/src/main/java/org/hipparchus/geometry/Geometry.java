
package org.hipparchus.geometry;

import org.hipparchus.exception.LocalizedCoreFormats;
import org.hipparchus.exception.MathIllegalArgumentException;

import java.util.List;

/**
 * 几何运算通用工具类。
 *
 * @since 4.0
 */
public class Geometry {

    /**
     * 工具类的私有构造方法（防止实例化）。
     */
    private Geometry() {
        // 无需实现
    }

    /**
     * 计算 n 个点的几何重心。
     *
     * @param <S>    空间的类型。
     * @param <P>    空间中点的类型。
     * @param points 用于计算重心的点集合
     * @return 这些点的几何重心
     */
    public static <S extends Space, P extends Point<S, P>> P barycenter(final List<P> points) {

        // 安全性校验
        if (points.isEmpty()) {
            throw new MathIllegalArgumentException(LocalizedCoreFormats.NUMBER_OF_ELEMENTS_SHOULD_BE_POSITIVE, 0);
        }

        // 逐点迭代计算重心
        P current = points.get(0);
        for (int i = 1; i < points.size(); i++) {
            current = points.get(i).moveTowards(current, ((double) i) / (i + 1));
        }

        return current;

    }

}