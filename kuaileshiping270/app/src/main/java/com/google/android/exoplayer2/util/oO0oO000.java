package com.google.android.exoplayer2.util;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import java.util.List;

/* loaded from: classes3.dex */
public class oO0oO000 {
    public static final PointF OooO00o = new PointF();

    public static void OooO(o0OO o0oo, Path path) {
        path.reset();
        PointF OooO0O0 = o0oo.OooO0O0();
        path.moveTo(OooO0O0.x, OooO0O0.y);
        OooO00o.set(OooO0O0.x, OooO0O0.y);
        for (int i = 0; i < o0oo.OooO00o().size(); i++) {
            o0OoO00O o0ooo00o = o0oo.OooO00o().get(i);
            PointF OooO00o2 = o0ooo00o.OooO00o();
            PointF OooO0O02 = o0ooo00o.OooO0O0();
            PointF OooO0OO = o0ooo00o.OooO0OO();
            if (!OooO00o2.equals(OooO00o) || !OooO0O02.equals(OooO0OO)) {
                path.cubicTo(OooO00o2.x, OooO00o2.y, OooO0O02.x, OooO0O02.y, OooO0OO.x, OooO0OO.y);
            } else {
                path.lineTo(OooO0OO.x, OooO0OO.y);
            }
            OooO00o.set(OooO0OO.x, OooO0OO.y);
        }
        if (o0oo.OooO0Oo()) {
            path.close();
        }
    }

    public static PointF OooO00o(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static double OooO0O0(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d3, d));
    }

    public static float OooO0OO(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static int OooO0Oo(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static int OooO0o(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static boolean OooO0o0(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static int OooO0oO(float f, float f2) {
        return OooO0oo((int) f, (int) f2);
    }

    public static int OooO0oo(int i, int i2) {
        return i - (i2 * OooO0o(i, i2));
    }

    public static double OooOO0(double d, double d2, @FloatRange(from = 0.0d, m1101to = 1.0d) double d3) {
        return d + (d3 * (d2 - d));
    }

    public static float OooOO0O(float f, float f2, @FloatRange(from = 0.0d, m1101to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static int OooOO0o(int i, int i2, @FloatRange(from = 0.0d, m1101to = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static void OooOOO0(o0O00OOO o0o00ooo, int i, List<o0O00OOO> list, o0O00OOO o0o00ooo2, o00O o00o) {
        if (o0o00ooo.OooO0OO(o00o.getName(), i)) {
            list.add(o0o00ooo2.OooO00o(o00o.getName()).OooO(o00o));
        }
    }
}
