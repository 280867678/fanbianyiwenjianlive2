package com.google.zxing;

/* loaded from: classes2.dex */
public class ResultPoint {

    /* renamed from: a */
    public final float f28030a;

    /* renamed from: b */
    public final float f28031b;

    public final boolean equals(Object obj) {
        if (!(obj instanceof ResultPoint)) {
            return false;
        }
        ResultPoint resultPoint = (ResultPoint) obj;
        return this.f28030a == resultPoint.f28030a && this.f28031b == resultPoint.f28031b;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f28030a) * 31) + Float.floatToIntBits(this.f28031b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(25);
        sb.append('(');
        sb.append(this.f28030a);
        sb.append(',');
        sb.append(this.f28031b);
        sb.append(')');
        return sb.toString();
    }
}
