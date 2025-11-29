package p063c.p118i.p119a.p166b.p171p;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p006b.p028g.p029d.C1017a;
import p063c.p118i.p119a.p166b.p177v.C2586b;

/* renamed from: c.i.a.b.p.a */
/* loaded from: classes.dex */
public class C2577a {
    /* renamed from: a */
    public static int m16678a(int i, int i2) {
        return C1017a.m22022e(i, (Color.alpha(i) * i2) / 255);
    }

    /* renamed from: b */
    public static int m16677b(Context context, int i, int i2) {
        TypedValue m16650a = C2586b.m16650a(context, i);
        return m16650a != null ? m16650a.data : i2;
    }

    /* renamed from: c */
    public static int m16676c(Context context, int i, String str) {
        return C2586b.m16648c(context, i, str);
    }

    /* renamed from: d */
    public static int m16675d(View view, int i) {
        return C2586b.m16647d(view, i);
    }

    /* renamed from: e */
    public static int m16674e(View view, int i, int i2) {
        return m16677b(view.getContext(), i, i2);
    }

    /* renamed from: f */
    public static int m16673f(int i, int i2) {
        return C1017a.m22024c(i2, i);
    }

    /* renamed from: g */
    public static int m16672g(int i, int i2, float f) {
        return m16673f(i, C1017a.m22022e(i2, Math.round(Color.alpha(i2) * f)));
    }

    /* renamed from: h */
    public static int m16671h(View view, int i, int i2, float f) {
        return m16672g(m16675d(view, i), m16675d(view, i2), f);
    }
}
