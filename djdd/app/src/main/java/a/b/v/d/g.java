package a.b.v.d;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.o0;
import a.b.v.j.d;
import a.b.v.l.k;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.support.v4.content.m.d;
import android.support.v4.content.m.g;

/* compiled from: TypefaceCompat.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f352a = "TypefaceCompat";

    /* renamed from: b  reason: collision with root package name */
    private static final l f353b;

    /* renamed from: c  reason: collision with root package name */
    private static final k<String, Typeface> f354c;

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            f353b = new k();
        } else if (i2 >= 26) {
            f353b = new j();
        } else if (i2 >= 24 && i.a()) {
            f353b = new i();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f353b = new h();
        } else {
            f353b = new l();
        }
        f354c = new k<>(16);
    }

    private g() {
    }

    private static String a(Resources resources, int i2, int i3) {
        return resources.getResourcePackageName(i2) + "-" + i2 + "-" + i3;
    }

    @h0
    public static Typeface b(@g0 Resources resources, int i2, int i3) {
        return f354c.b((k<String, Typeface>) a(resources, i2, i3));
    }

    @h0
    public static Typeface a(@g0 Context context, @g0 d.a aVar, @g0 Resources resources, int i2, int i3, @h0 g.a aVar2, @h0 Handler handler, boolean z) {
        Typeface typeface;
        if (aVar instanceof d.e) {
            d.e eVar = (d.e) aVar;
            boolean z2 = false;
            if (!z ? aVar2 == null : eVar.a() == 0) {
                z2 = true;
            }
            typeface = a.b.v.j.d.a(context, eVar.b(), aVar2, handler, z2, z ? eVar.c() : -1, i3);
        } else {
            typeface = f353b.a(context, (d.c) aVar, resources, i3);
            if (aVar2 != null) {
                if (typeface != null) {
                    aVar2.a(typeface, handler);
                } else {
                    aVar2.a(-3, handler);
                }
            }
        }
        if (typeface != null) {
            f354c.a(a(resources, i2, i3), typeface);
        }
        return typeface;
    }

    @h0
    public static Typeface a(@g0 Context context, @g0 Resources resources, int i2, String str, int i3) {
        Typeface a2 = f353b.a(context, resources, i2, str, i3);
        if (a2 != null) {
            f354c.a(a(resources, i2, i3), a2);
        }
        return a2;
    }

    @h0
    public static Typeface a(@g0 Context context, @h0 CancellationSignal cancellationSignal, @g0 d.h[] hVarArr, int i2) {
        return f353b.a(context, cancellationSignal, hVarArr, i2);
    }
}
