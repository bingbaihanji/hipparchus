package org.hipparchus.geometry;

import org.hipparchus.geometry.euclidean.twod.Vector2D;

public class Demo2D {
    public static void main(String[] args) {
        Vector2D p1 = new Vector2D(1, 2);
        Vector2D p2 = new Vector2D(4, 6);

        // 距离
        double distance = Vector2D.distance(p1, p2);
        System.out.println(distance); // 5.0

        // 向量运算
        Vector2D v = p2.subtract(p1);
        System.out.println(v); // (3, 4)

        // 单位向量
        Vector2D unit = v.normalize();
        System.out.println(unit);
    }
}
