package com;

import android.os.Build;
import android.view.WindowInsets;

/* compiled from: ۢۖۢۖۖۖۖۢۢۖۖۢۢۖۖۖۢۢۖۢۖۖۖۢۢۖۢۢۖۖ */
/* renamed from: com.it */
/* loaded from: classes6.dex */
public class C7700it {

    /* renamed from: a */
    public final Object f25634a;

    public C7700it(Object obj) {
        this.f25634a = obj;
    }

    /* renamed from: a */
    public static C7700it m44058a(Object obj) {
        if (obj == null) {
            return null;
        }
        return new C7700it(obj);
    }

    /* renamed from: a */
    public static Object m44059a(C7700it itVar) {
        if (itVar == null) {
            return null;
        }
        return itVar.f25634a;
    }

    /* renamed from: a */
    public int m44060a() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f25634a).getSystemWindowInsetBottom();
        }
        return 0;
    }

    /* renamed from: b */
    public int m44057b() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f25634a).getSystemWindowInsetLeft();
        }
        return 0;
    }

    /* renamed from: c */
    public int m44056c() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f25634a).getSystemWindowInsetRight();
        }
        return 0;
    }

    /* renamed from: d */
    public int m44055d() {
        if (Build.VERSION.SDK_INT >= 20) {
            return ((WindowInsets) this.f25634a).getSystemWindowInsetTop();
        }
        return 0;
    }

    /* renamed from: e */
    public boolean m44054e() {
        if (Build.VERSION.SDK_INT >= 21) {
            return ((WindowInsets) this.f25634a).isConsumed();
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7700it.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.f25634a;
        Object obj3 = ((C7700it) obj).f25634a;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f25634a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
