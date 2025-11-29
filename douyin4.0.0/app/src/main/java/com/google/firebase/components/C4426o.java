package com.google.firebase.components;

import com.alipay.sdk.util.C1705g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* renamed from: com.google.firebase.components.o */
/* loaded from: classes2.dex */
public final class C4426o {

    /* renamed from: a */
    private final Class<?> f25061a;

    /* renamed from: b */
    private final int f25062b;

    /* renamed from: c */
    private final int f25063c;

    private C4426o(Class<?> cls, int i, int i2) {
        this.f25061a = (Class) C3156aa.m21634a(cls, "Null dependency anInterface.");
        this.f25062b = i;
        this.f25063c = i2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static C4426o m16720a(Class<?> cls) {
        return new C4426o(cls, 0, 0);
    }

    @KeepForSdk
    /* renamed from: b */
    public static C4426o m16718b(Class<?> cls) {
        return new C4426o(cls, 1, 0);
    }

    @KeepForSdk
    /* renamed from: c */
    public static C4426o m16716c(Class<?> cls) {
        return new C4426o(cls, 2, 0);
    }

    @KeepForSdk
    /* renamed from: d */
    public static C4426o m16714d(Class<?> cls) {
        return new C4426o(cls, 0, 1);
    }

    @KeepForSdk
    /* renamed from: e */
    public static C4426o m16713e(Class<?> cls) {
        return new C4426o(cls, 1, 1);
    }

    @KeepForSdk
    /* renamed from: f */
    public static C4426o m16712f(Class<?> cls) {
        return new C4426o(cls, 2, 1);
    }

    /* renamed from: a */
    public Class<?> m16721a() {
        return this.f25061a;
    }

    /* renamed from: b */
    public boolean m16719b() {
        return this.f25062b == 1;
    }

    /* renamed from: c */
    public boolean m16717c() {
        return this.f25062b == 2;
    }

    /* renamed from: d */
    public boolean m16715d() {
        return this.f25063c == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4426o)) {
            return false;
        }
        C4426o oVar = (C4426o) obj;
        return this.f25061a == oVar.f25061a && this.f25062b == oVar.f25062b && this.f25063c == oVar.f25063c;
    }

    public int hashCode() {
        return ((((this.f25061a.hashCode() ^ 1000003) * 1000003) ^ this.f25062b) * 1000003) ^ this.f25063c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f25061a);
        sb.append(", type=");
        int i = this.f25062b;
        boolean z = true;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", direct=");
        if (this.f25063c != 0) {
            z = false;
        }
        sb.append(z);
        sb.append(C1705g.f11538d);
        return sb.toString();
    }
}
