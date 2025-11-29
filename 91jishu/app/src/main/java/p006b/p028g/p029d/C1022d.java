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
import p006b.p020d.C0932e;
import p006b.p028g.p035i.C1044b;

@SuppressLint({"NewApi"})
/* renamed from: b.g.d.d */
/* loaded from: classes.dex */
public class C1022d {

    /* renamed from: a */
    private static final C1028j f5515a;

    /* renamed from: b */
    private static final C0932e<String, Typeface> f5516b;

    static {
        int i = Build.VERSION.SDK_INT;
        f5515a = i >= 29 ? new C1027i() : i >= 28 ? new C1026h() : i >= 26 ? new C1025g() : (i < 24 || !C1024f.m21989m()) ? i >= 21 ? new C1023e() : new C1028j() : new C1024f();
        f5516b = new C0932e<>(16);
    }

    /* renamed from: a */
    public static Typeface m22003a(Context context, Typeface typeface, int i) {
        Typeface m21997g;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (m21997g = m21997g(context, typeface, i)) == null) ? Typeface.create(typeface, i) : m21997g;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* renamed from: b */
    public static Typeface m22002b(Context context, CancellationSignal cancellationSignal, C1044b.C1050f[] c1050fArr, int i) {
        return f5515a.mo21971c(context, cancellationSignal, c1050fArr, i);
    }

    /* renamed from: c */
    public static Typeface m22001c(Context context, C0469c.AbstractC0470a abstractC0470a, Resources resources, int i, int i2, C0477f.AbstractC0478a abstractC0478a, Handler handler, boolean z) {
        Typeface mo21972b;
        if (abstractC0470a instanceof C0469c.C0473d) {
            C0469c.C0473d c0473d = (C0469c.C0473d) abstractC0470a;
            boolean z2 = false;
            if (!z ? abstractC0478a == null : c0473d.m24603a() == 0) {
                z2 = true;
            }
            mo21972b = C1044b.m21923g(context, c0473d.m24602b(), abstractC0478a, handler, z2, z ? c0473d.m24601c() : -1, i2);
        } else {
            mo21972b = f5515a.mo21972b(context, (C0469c.C0471b) abstractC0470a, resources, i2);
            if (abstractC0478a != null) {
                if (mo21972b != null) {
                    abstractC0478a.m24586b(mo21972b, handler);
                } else {
                    abstractC0478a.m24587a(-3, handler);
                }
            }
        }
        if (mo21972b != null) {
            f5516b.m22560d(m21999e(resources, i, i2), mo21972b);
        }
        return mo21972b;
    }

    /* renamed from: d */
    public static Typeface m22000d(Context context, Resources resources, int i, String str, int i2) {
        Typeface mo21969e = f5515a.mo21969e(context, resources, i, str, i2);
        if (mo21969e != null) {
            f5516b.m22560d(m21999e(resources, i, i2), mo21969e);
        }
        return mo21969e;
    }

    /* renamed from: e */
    private static String m21999e(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }

    /* renamed from: f */
    public static Typeface m21998f(Resources resources, int i, int i2) {
        return f5516b.m22561c(m21999e(resources, i, i2));
    }

    /* renamed from: g */
    private static Typeface m21997g(Context context, Typeface typeface, int i) {
        C1028j c1028j = f5515a;
        C0469c.C0471b m21965i = c1028j.m21965i(typeface);
        if (m21965i == null) {
            return null;
        }
        return c1028j.mo21972b(context, m21965i, context.getResources(), i);
    }
}
