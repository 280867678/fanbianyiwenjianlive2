package com.google.firebase.components;

import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* renamed from: com.google.firebase.components.o */
/* loaded from: classes.dex */
public final class C4063o {

    /* renamed from: a */
    private final Class<?> f23035a;

    /* renamed from: b */
    private final int f23036b;

    /* renamed from: c */
    private final int f23037c;

    private C4063o(Class<?> cls, int i, int i2) {
        this.f23035a = (Class) C2793aa.m19049a(cls, "Null dependency anInterface.");
        this.f23036b = i;
        this.f23037c = i2;
    }

    @KeepForSdk
    /* renamed from: a */
    public static C4063o m14135a(Class<?> cls) {
        return new C4063o(cls, 0, 0);
    }

    @KeepForSdk
    /* renamed from: b */
    public static C4063o m14133b(Class<?> cls) {
        return new C4063o(cls, 1, 0);
    }

    @KeepForSdk
    /* renamed from: c */
    public static C4063o m14131c(Class<?> cls) {
        return new C4063o(cls, 2, 0);
    }

    @KeepForSdk
    /* renamed from: d */
    public static C4063o m14129d(Class<?> cls) {
        return new C4063o(cls, 0, 1);
    }

    @KeepForSdk
    /* renamed from: e */
    public static C4063o m14128e(Class<?> cls) {
        return new C4063o(cls, 1, 1);
    }

    @KeepForSdk
    /* renamed from: f */
    public static C4063o m14127f(Class<?> cls) {
        return new C4063o(cls, 2, 1);
    }

    /* renamed from: a */
    public Class<?> m14136a() {
        return this.f23035a;
    }

    /* renamed from: b */
    public boolean m14134b() {
        return this.f23036b == 1;
    }

    /* renamed from: c */
    public boolean m14132c() {
        return this.f23036b == 2;
    }

    /* renamed from: d */
    public boolean m14130d() {
        return this.f23037c == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C4063o)) {
            return false;
        }
        C4063o oVar = (C4063o) obj;
        return this.f23035a == oVar.f23035a && this.f23036b == oVar.f23036b && this.f23037c == oVar.f23037c;
    }

    public int hashCode() {
        return ((((this.f23035a.hashCode() ^ 1000003) * 1000003) ^ this.f23036b) * 1000003) ^ this.f23037c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f23035a);
        sb.append(", type=");
        int i = this.f23036b;
        boolean z = true;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", direct=");
        if (this.f23037c != 0) {
            z = false;
        }
        sb.append(z);
        sb.append(C1493g.f10008d);
        return sb.toString();
    }
}
