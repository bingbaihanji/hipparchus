package org.hipparchus.geometry;

import org.hipparchus.geometry.euclidean.threed.Vector3D;

public class Demo3D {
    public static void main(String[] args) {
        Vector3D a = new Vector3D(1, 0, 0);
        Vector3D b = new Vector3D(0, 1, 0);

        // 点积
        double dot = Vector3D.dotProduct(a, b);
        System.out.println(dot); // 0

        // 叉积
        Vector3D cross = Vector3D.crossProduct(a, b);
        System.out.println(cross); // (0, 0, 1)

        // 向量长度
        System.out.println(cross.getNorm()); // 1
    }
}
