package tencent.p241h0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import tencent.p210g0.ResourcesCompat;
import tencent.p365l0.C3012m;
import tencent.p643u.C5538f;

@SuppressLint({"NewApi"})
/* renamed from: tencent.h0.c */
/* loaded from: classes.dex */
public class TypefaceCompat {

    /* renamed from: a */
    public static final C2220i f10034a;

    /* renamed from: b */
    public static final C5538f<String, Typeface> f10035b;

    /* compiled from: TypefaceCompat.java */
    /* renamed from: tencent.h0.c$a */
    /* loaded from: classes.dex */
    public static class C2219a extends C3012m {

        /* renamed from: a */
        public ResourcesCompat f10036a;

        public C2219a(ResourcesCompat eVar) {
            this.f10036a = eVar;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f10034a = new TypefaceCompatApi29Impl();
        } else if (i >= 28) {
            f10034a = new TypefaceCompatApi28Impl();
        } else {
            f10034a = new TypefaceCompatApi26Impl();
        }
        f10035b = new C5538f<>(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        if (r0.equals(r4) == false) goto L13;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface m8379a(android.content.Context r5, tencent.p210g0.FontResourcesParserCompat r6, android.content.res.Resources r7, int r8, int r9, tencent.p210g0.ResourcesCompat r10, android.os.Handler r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p241h0.TypefaceCompat.m8379a(android.content.Context, tencent.g0.a, android.content.res.Resources, int, int, tencent.g0.e, android.os.Handler, boolean):android.graphics.Typeface");
    }

    /* renamed from: b */
    public static Typeface m8378b(Context context, Resources resources, int i, String str, int i2) {
        Typeface c = f10034a.mo8363c(context, resources, i, str, i2);
        if (c != null) {
            f10035b.m3252c(m8377c(resources, i, i2), c);
        }
        return c;
    }

    /* renamed from: c */
    public static String m8377c(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + "-" + i + "-" + i2;
    }
}
