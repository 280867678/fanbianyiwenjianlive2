package p063c.p120j.p121a.p168b.p173p;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p006b.p028g.p029d.C1025a;
import p063c.p120j.p121a.p168b.p179v.C2610b;

/* renamed from: c.j.a.b.p.a */
/* loaded from: classes.dex */
public class C2601a {
    /* renamed from: a */
    public static int m17685a(int i, int i2) {
        return C1025a.m23067e(i, (Color.alpha(i) * i2) / 255);
    }

    /* renamed from: b */
    public static int m17684b(Context context, int i, int i2) {
        TypedValue m17657a = C2610b.m17657a(context, i);
        return m17657a != null ? m17657a.data : i2;
    }

    /* renamed from: c */
    public static int m17683c(Context context, int i, String str) {
        return C2610b.m17655c(context, i, str);
    }

    /* renamed from: d */
    public static int m17682d(View view, int i) {
        return C2610b.m17654d(view, i);
    }

    /* renamed from: e */
    public static int m17681e(View view, int i, int i2) {
        return m17684b(view.getContext(), i, i2);
    }

    /* renamed from: f */
    public static int m17680f(int i, int i2) {
        return C1025a.m23069c(i2, i);
    }

    /* renamed from: g */
    public static int m17679g(int i, int i2, float f) {
        return m17680f(i, C1025a.m23067e(i2, Math.round(Color.alpha(i2) * f)));
    }

    /* renamed from: h */
    public static int m17678h(View view, int i, int i2, float f) {
        return m17679g(m17682d(view, i), m17682d(view, i2), f);
    }
}
