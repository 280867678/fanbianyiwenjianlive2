package p006b.p028g.p029d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.p005d.C0458c;
import androidx.core.content.p005d.C0466f;
import p006b.p020d.C0914e;
import p006b.p028g.p035i.C1026b;

@SuppressLint({"NewApi"})
/* renamed from: b.g.d.d */
/* loaded from: classes.dex */
public class C1004d {

    /* renamed from: a */
    private static final C1010j f5509a;

    /* renamed from: b */
    private static final C0914e<String, Typeface> f5510b;

    static {
        int i = Build.VERSION.SDK_INT;
        f5509a = i >= 29 ? new C1009i() : i >= 28 ? new C1008h() : i >= 26 ? new C1007g() : (i < 24 || !C1006f.m5798m()) ? i >= 21 ? new C1005e() : new C1010j() : new C1006f();
        f5510b = new C0914e<>(16);
    }

    /* renamed from: a */
    public static Typeface m5782a(Context context, Typeface typeface, int i) {
        Typeface m5788g;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (m5788g = m5788g(context, typeface, i)) == null) ? Typeface.create(typeface, i) : m5788g;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* renamed from: b */
    public static Typeface m5783b(Context context, CancellationSignal cancellationSignal, C1026b.C1032f[] c1032fArr, int i) {
        return f5509a.mo5817c(context, cancellationSignal, c1032fArr, i);
    }

    /* renamed from: c */
    public static Typeface m5784c(Context context, C0458c.AbstractC0459a abstractC0459a, Resources resources, int i, int i2, C0466f.AbstractC0467a abstractC0467a, Handler handler, boolean z) {
        Typeface mo5816b;
        if (abstractC0459a instanceof C0458c.C0462d) {
            C0458c.C0462d c0462d = (C0458c.C0462d) abstractC0459a;
            boolean z2 = false;
            if (!z ? abstractC0467a == null : c0462d.mo2693a() == 0) {
                z2 = true;
            }
            mo5816b = C1026b.m5880g(context, c0462d.mo2694b(), abstractC0467a, handler, z2, z ? c0462d.mo2695c() : -1, i2);
        } else {
            mo5816b = f5509a.mo5816b(context, (C0458c.C0460b) abstractC0459a, resources, i2);
            if (abstractC0467a != null) {
                if (mo5816b != null) {
                    abstractC0467a.mo2697b(mo5816b, handler);
                } else {
                    abstractC0467a.mo2696a(-3, handler);
                }
            }
        }
        if (mo5816b != null) {
            f5510b.mo5306d(m5786e(resources, i, i2), mo5816b);
        }
        return mo5816b;
    }

    /* renamed from: d */
    public static Typeface m5785d(Context context, Resources resources, int i, String str, int i2) {
        Typeface mo5819e = f5509a.mo5819e(context, resources, i, str, i2);
        if (mo5819e != null) {
            f5510b.mo5306d(m5786e(resources, i, i2), mo5819e);
        }
        return mo5819e;
    }

    /* renamed from: e */
    private static String m5786e(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    /* renamed from: f */
    public static Typeface m5787f(Resources resources, int i, int i2) {
        return f5510b.mo5305c(m5786e(resources, i, i2));
    }

    /* renamed from: g */
    private static Typeface m5788g(Context context, Typeface typeface, int i) {
        C1010j c1010j = f5509a;
        C0458c.C0460b mo5829i = c1010j.mo5829i(typeface);
        if (mo5829i == null) {
            return null;
        }
        return c1010j.mo5816b(context, mo5829i, context.getResources(), i);
    }
}
