package org.hipparchus.geometry.enclosing;

import org.hipparchus.geometry.Point;
import org.hipparchus.geometry.Space;

/**
 * 包围球计算算法的通用接口。
 *
 * @param <S> 空间类型。
 * @param <P> 点类型。
 * @see EnclosingBall 包围球
 */
public interface Encloser<S extends Space, P extends Point<S, P>> {

    /**
     * 寻找能够包围指定点集合的最小包围球（或符合算法规则的包围球）。
     *
     * @param points 需要被包围的点集合
     * @return 包围指定点集合的包围球
     */
    EnclosingBall<S, P> enclose(Iterable<P> points);

}