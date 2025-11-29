package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.FloatRange;
import com.airbnb.lottie.model.content.h;
import java.util.List;

/* compiled from: MiscUtils.java */
/* renamed from: c3  reason: default package */
/* loaded from: classes.dex */
public class c3 {
    public static double a(double d, double d2, @FloatRange(from = 0.0d, to = 1.0d) double d3) {
        return d + (d3 * (d2 - d));
    }

    public static int a(int i, int i2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    private static int b(int i, int i2) {
        return i - (i2 * a(i, i2));
    }

    public static boolean b(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    public static float c(float f, float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    public static void a(h hVar, Path path) {
        path.reset();
        PointF b = hVar.b();
        path.moveTo(b.x, b.y);
        PointF pointF = new PointF(b.x, b.y);
        for (int i = 0; i < hVar.a().size(); i++) {
            s0 s0Var = hVar.a().get(i);
            PointF a = s0Var.a();
            PointF b2 = s0Var.b();
            PointF c = s0Var.c();
            if (!a.equals(pointF) || !b2.equals(c)) {
                path.cubicTo(a.x, a.y, b2.x, b2.y, c.x, c.y);
            } else {
                path.lineTo(c.x, c.y);
            }
            pointF.set(c.x, c.y);
        }
        if (hVar.c()) {
            path.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(float f, float f2) {
        return b((int) f, (int) f2);
    }

    private static int a(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    public static int a(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    public static float a(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    public static void a(w0 w0Var, int i, List<w0> list, w0 w0Var2, q qVar) {
        if (w0Var.a(qVar.getName(), i)) {
            list.add(w0Var2.a(qVar.getName()).a(qVar));
        }
    }
}
