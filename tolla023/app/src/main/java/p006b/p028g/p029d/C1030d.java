package p006b.p028g.p029d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.p005d.C0469c;
import androidx.core.content.p005d.C0477f;
import p006b.p020d.C0940e;
import p006b.p028g.p035i.C1052b;

@SuppressLint({"NewApi"})
/* renamed from: b.g.d.d */
/* loaded from: classes.dex */
public class C1030d {

    /* renamed from: a */
    private static final C1036j f5500a;

    /* renamed from: b */
    private static final C0940e<String, Typeface> f5501b;

    static {
        int i = Build.VERSION.SDK_INT;
        f5500a = i >= 29 ? new C1035i() : i >= 28 ? new C1034h() : i >= 26 ? new C1033g() : (i < 24 || !C1032f.m23034m()) ? i >= 21 ? new C1031e() : new C1036j() : new C1032f();
        f5501b = new C0940e<>(16);
    }

    /* renamed from: a */
    public static Typeface m23048a(Context context, Typeface typeface, int i) {
        Typeface m23042g;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (m23042g = m23042g(context, typeface, i)) == null) ? Typeface.create(typeface, i) : m23042g;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* renamed from: b */
    public static Typeface m23047b(Context context, CancellationSignal cancellationSignal, C1052b.C1058f[] c1058fArr, int i) {
        return f5500a.mo23016c(context, cancellationSignal, c1058fArr, i);
    }

    /* renamed from: c */
    public static Typeface m23046c(Context context, C0469c.AbstractC0470a abstractC0470a, Resources resources, int i, int i2, C0477f.AbstractC0478a abstractC0478a, Handler handler, boolean z) {
        Typeface mo23017b;
        if (abstractC0470a instanceof C0469c.C0473d) {
            C0469c.C0473d c0473d = (C0469c.C0473d) abstractC0470a;
            boolean z2 = false;
            if (!z ? abstractC0478a == null : c0473d.m25638a() == 0) {
                z2 = true;
            }
            mo23017b = C1052b.m22968g(context, c0473d.m25637b(), abstractC0478a, handler, z2, z ? c0473d.m25636c() : -1, i2);
        } else {
            mo23017b = f5500a.mo23017b(context, (C0469c.C0471b) abstractC0470a, resources, i2);
            if (abstractC0478a != null) {
                if (mo23017b != null) {
                    abstractC0478a.m25621b(mo23017b, handler);
                } else {
                    abstractC0478a.m25622a(-3, handler);
                }
            }
        }
        if (mo23017b != null) {
            f5501b.m23605d(m23044e(resources, i, i2), mo23017b);
        }
        return mo23017b;
    }

    /* renamed from: d */
    public static Typeface m23045d(Context context, Resources resources, int i, String str, int i2) {
        Typeface mo23014e = f5500a.mo23014e(context, resources, i, str, i2);
        if (mo23014e != null) {
            f5501b.m23605d(m23044e(resources, i, i2), mo23014e);
        }
        return mo23014e;
    }

    /* renamed from: e */
    private static String m23044e(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    /* renamed from: f */
    public static Typeface m23043f(Resources resources, int i, int i2) {
        return f5501b.m23606c(m23044e(resources, i, i2));
    }

    /* renamed from: g */
    private static Typeface m23042g(Context context, Typeface typeface, int i) {
        C1036j c1036j = f5500a;
        C0469c.C0471b m23010i = c1036j.m23010i(typeface);
        if (m23010i == null) {
            return null;
        }
        return c1036j.mo23017b(context, m23010i, context.getResources(), i);
    }
}
