package com.airbnb.lottie.p053d;

import android.graphics.Path;
import android.graphics.PointF;
import android.support.annotation.AbstractC0243q;
import com.airbnb.lottie.model.C2559a;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.content.C2585h;
import com.airbnb.lottie.p048a.p049a.AbstractC2439j;
import java.util.List;

/* renamed from: com.airbnb.lottie.d.e */
/* loaded from: classes2.dex */
public class C2519e {
    /* renamed from: a */
    public static double m67545a(double d, double d2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) double d3) {
        return d + (d3 * (d2 - d));
    }

    /* renamed from: a */
    public static float m67543a(float f, float f2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f3) {
        return f + (f3 * (f2 - f));
    }

    /* renamed from: a */
    public static int m67541a(int i, int i2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (int) (i + (f * (i2 - i)));
    }

    /* renamed from: c */
    public static boolean m67534c(float f, float f2, float f3) {
        return f >= f2 && f <= f3;
    }

    /* renamed from: a */
    public static PointF m67539a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* renamed from: a */
    public static void m67538a(C2585h hVar, Path path) {
        path.reset();
        PointF a = hVar.m67290a();
        path.moveTo(a.x, a.y);
        PointF pointF = new PointF(a.x, a.y);
        for (int i = 0; i < hVar.m67286c().size(); i++) {
            C2559a aVar = hVar.m67286c().get(i);
            PointF a2 = aVar.m67373a();
            PointF b = aVar.m67371b();
            PointF c = aVar.m67369c();
            if (!a2.equals(pointF) || !b.equals(c)) {
                path.cubicTo(a2.x, a2.y, b.x, b.y, c.x, c.y);
            } else {
                path.lineTo(c.x, c.y);
            }
            pointF.set(c.x, c.y);
        }
        if (hVar.m67287b()) {
            path.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m67544a(float f, float f2) {
        return m67542a((int) f, (int) f2);
    }

    /* renamed from: a */
    private static int m67542a(int i, int i2) {
        return i - (i2 * m67535b(i, i2));
    }

    /* renamed from: b */
    private static int m67535b(int i, int i2) {
        int i3 = i / i2;
        return (((i ^ i2) >= 0) || i % i2 == 0) ? i3 : i3 - 1;
    }

    /* renamed from: a */
    public static int m67540a(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i3, i));
    }

    /* renamed from: b */
    public static float m67536b(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    /* renamed from: a */
    public static void m67537a(C2591e eVar, int i, List<C2591e> list, C2591e eVar2, AbstractC2439j jVar) {
        if (eVar.m67263c(jVar.mo67226b(), i)) {
            list.add(eVar2.m67269a(jVar.mo67226b()).m67270a(jVar));
        }
    }
}
