package com.google.firebase.components;

import com.alipay.sdk.util.g;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f7052a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7053b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7054c;

    private o(Class<?> cls, int i, int i2) {
        this.f7052a = (Class) a0.a(cls, "Null dependency anInterface.");
        this.f7053b = i;
        this.f7054c = i2;
    }

    @KeepForSdk
    public static o a(Class<?> cls) {
        return new o(cls, 0, 0);
    }

    @KeepForSdk
    public static o b(Class<?> cls) {
        return new o(cls, 0, 1);
    }

    @KeepForSdk
    public static o c(Class<?> cls) {
        return new o(cls, 1, 0);
    }

    @KeepForSdk
    public static o d(Class<?> cls) {
        return new o(cls, 1, 1);
    }

    @KeepForSdk
    public static o e(Class<?> cls) {
        return new o(cls, 2, 0);
    }

    @KeepForSdk
    public static o f(Class<?> cls) {
        return new o(cls, 2, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f7052a == oVar.f7052a && this.f7053b == oVar.f7053b && this.f7054c == oVar.f7054c;
    }

    public int hashCode() {
        return ((((this.f7052a.hashCode() ^ 1000003) * 1000003) ^ this.f7053b) * 1000003) ^ this.f7054c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f7052a);
        sb.append(", type=");
        int i = this.f7053b;
        boolean z = true;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", direct=");
        if (this.f7054c != 0) {
            z = false;
        }
        sb.append(z);
        sb.append(g.f3195d);
        return sb.toString();
    }

    public Class<?> a() {
        return this.f7052a;
    }

    public boolean b() {
        return this.f7054c == 0;
    }

    public boolean c() {
        return this.f7053b == 1;
    }

    public boolean d() {
        return this.f7053b == 2;
    }
}
