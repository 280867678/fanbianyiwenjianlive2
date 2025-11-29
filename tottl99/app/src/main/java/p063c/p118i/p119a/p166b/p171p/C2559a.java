package p063c.p118i.p119a.p166b.p171p;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import p006b.p028g.p029d.C0999a;
import p063c.p118i.p119a.p166b.p177v.C2568b;

/* renamed from: c.i.a.b.p.a */
/* loaded from: classes.dex */
public class C2559a {
    /* renamed from: a */
    public static int m12738a(int i, int i2) {
        return C0999a.m5763e(i, (Color.alpha(i) * i2) / 255);
    }

    /* renamed from: b */
    public static int m12739b(Context context, int i, int i2) {
        TypedValue m12769a = C2568b.m12769a(context, i);
        return m12769a != null ? m12769a.data : i2;
    }

    /* renamed from: c */
    public static int m12740c(Context context, int i, String str) {
        return C2568b.m12771c(context, i, str);
    }

    /* renamed from: d */
    public static int m12741d(View view, int i) {
        return C2568b.m12772d(view, i);
    }

    /* renamed from: e */
    public static int m12742e(View view, int i, int i2) {
        return m12739b(view.getContext(), i, i2);
    }

    /* renamed from: f */
    public static int m12743f(int i, int i2) {
        return C0999a.m5761c(i2, i);
    }

    /* renamed from: g */
    public static int m12744g(int i, int i2, float f) {
        return m12743f(i, C0999a.m5763e(i2, Math.round(Color.alpha(i2) * f)));
    }

    /* renamed from: h */
    public static int m12745h(View view, int i, int i2, float f) {
        return m12744g(m12741d(view, i), m12741d(view, i2), f);
    }
}
