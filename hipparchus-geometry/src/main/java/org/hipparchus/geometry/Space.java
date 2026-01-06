package org.hipparchus.geometry;

import org.hipparchus.exception.MathRuntimeException;

import java.io.Serializable;

/**
 * 该接口表示一个通用的空间，包含仿射空间和向量空间的对应特性。
 *
 * @see Vector 向量
 */
public interface Space extends Serializable {

    /**
     * 获取空间的维度。
     *
     * @return 空间的维度
     */
    int getDimension();

    /**
     * 获取当前空间的 n-1 维子空间。
     *
     * @return 当前空间的 n-1 维子空间
     * @throws MathRuntimeException 当空间维度为 1 时抛出此异常（1 维空间没有子空间）
     * @see #getDimension() 获取空间维度
     */
    Space getSubSpace() throws MathRuntimeException;

}