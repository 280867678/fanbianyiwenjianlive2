package com.google.zxing;

import com.google.zxing.common.detector.MathUtils;

/* loaded from: classes7.dex */
public class ResultPoint {

    /* renamed from: x */
    private final float f1186x;

    /* renamed from: y */
    private final float f1187y;

    public ResultPoint(float f, float f2) {
        this.f1186x = f;
        this.f1187y = f2;
    }

    public final float getX() {
        return this.f1186x;
    }

    public final float getY() {
        return this.f1187y;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint resultPoint = (ResultPoint) obj;
            if (this.f1186x == resultPoint.f1186x && this.f1187y == resultPoint.f1187y) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f1186x) * 31) + Float.floatToIntBits(this.f1187y);
    }

    public final String toString() {
        return "(" + this.f1186x + ',' + this.f1187y + ')';
    }

    public static void orderBestPatterns(ResultPoint[] resultPointArr) {
        ResultPoint resultPoint;
        ResultPoint resultPoint2;
        ResultPoint resultPoint3;
        float distance = distance(resultPointArr[0], resultPointArr[1]);
        float distance2 = distance(resultPointArr[1], resultPointArr[2]);
        float distance3 = distance(resultPointArr[0], resultPointArr[2]);
        if (distance2 >= distance && distance2 >= distance3) {
            resultPoint3 = resultPointArr[0];
            resultPoint2 = resultPointArr[1];
            resultPoint = resultPointArr[2];
        } else if (distance3 < distance2 || distance3 < distance) {
            resultPoint3 = resultPointArr[2];
            resultPoint2 = resultPointArr[0];
            resultPoint = resultPointArr[1];
        } else {
            resultPoint3 = resultPointArr[1];
            resultPoint2 = resultPointArr[0];
            resultPoint = resultPointArr[2];
        }
        if (crossProductZ(resultPoint2, resultPoint3, resultPoint) < 0.0f) {
            resultPoint = resultPoint2;
            resultPoint2 = resultPoint;
        }
        resultPointArr[0] = resultPoint2;
        resultPointArr[1] = resultPoint3;
        resultPointArr[2] = resultPoint;
    }

    public static float distance(ResultPoint resultPoint, ResultPoint resultPoint2) {
        return MathUtils.distance(resultPoint.f1186x, resultPoint.f1187y, resultPoint2.f1186x, resultPoint2.f1187y);
    }

    private static float crossProductZ(ResultPoint resultPoint, ResultPoint resultPoint2, ResultPoint resultPoint3) {
        float f = resultPoint2.f1186x;
        float f2 = resultPoint2.f1187y;
        return ((resultPoint3.f1186x - f) * (resultPoint.f1187y - f2)) - ((resultPoint3.f1187y - f2) * (resultPoint.f1186x - f));
    }
}
