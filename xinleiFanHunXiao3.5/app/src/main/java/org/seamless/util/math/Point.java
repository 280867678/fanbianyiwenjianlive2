package org.seamless.util.math;

/* loaded from: classes14.dex */
public class Point {

    /* renamed from: x */
    private int f4915x;

    /* renamed from: y */
    private int f4916y;

    public Point(int i, int i2) {
        this.f4915x = i;
        this.f4916y = i2;
    }

    public int getX() {
        return this.f4915x;
    }

    public int getY() {
        return this.f4916y;
    }

    public Point multiply(double d) {
        int i;
        int i2 = this.f4915x;
        int i3 = 0;
        if (i2 != 0) {
            double d2 = i2;
            Double.isNaN(d2);
            i = (int) (d2 * d);
        } else {
            i = 0;
        }
        int i4 = this.f4916y;
        if (i4 != 0) {
            double d3 = i4;
            Double.isNaN(d3);
            i3 = (int) (d3 * d);
        }
        return new Point(i, i3);
    }

    public Point divide(double d) {
        int i;
        int i2 = this.f4915x;
        int i3 = 0;
        if (i2 != 0) {
            double d2 = i2;
            Double.isNaN(d2);
            i = (int) (d2 / d);
        } else {
            i = 0;
        }
        int i4 = this.f4916y;
        if (i4 != 0) {
            double d3 = i4;
            Double.isNaN(d3);
            i3 = (int) (d3 / d);
        }
        return new Point(i, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Point.class != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        return this.f4915x == point.f4915x && this.f4916y == point.f4916y;
    }

    public int hashCode() {
        return (this.f4915x * 31) + this.f4916y;
    }

    public String toString() {
        return "Point(" + this.f4915x + "/" + this.f4916y + ")";
    }
}
