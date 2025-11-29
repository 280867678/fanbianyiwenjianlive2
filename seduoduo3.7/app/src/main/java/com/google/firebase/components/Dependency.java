package com.google.firebase.components;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public final class Dependency {

    /* renamed from: a */
    public final Class<?> f26794a;

    /* renamed from: b */
    public final int f26795b;

    /* renamed from: c */
    public final int f26796c;

    public Dependency(Class<?> cls, int i, int i2) {
        Preconditions.m16567a(cls, "Null dependency anInterface.");
        this.f26794a = cls;
        this.f26795b = i;
        this.f26796c = i2;
    }

    /* renamed from: a */
    public static Dependency m16579a(Class<?> cls) {
        return new Dependency(cls, 0, 0);
    }

    /* renamed from: b */
    public static Dependency m16577b(Class<?> cls) {
        return new Dependency(cls, 1, 0);
    }

    /* renamed from: c */
    public static Dependency m16575c(Class<?> cls) {
        return new Dependency(cls, 2, 0);
    }

    /* renamed from: d */
    public boolean m16574d() {
        return this.f26795b == 2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Dependency)) {
            return false;
        }
        Dependency dependency = (Dependency) obj;
        return this.f26794a == dependency.f26794a && this.f26795b == dependency.f26795b && this.f26796c == dependency.f26796c;
    }

    public int hashCode() {
        return ((((this.f26794a.hashCode() ^ 1000003) * 1000003) ^ this.f26795b) * 1000003) ^ this.f26796c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f26794a);
        sb.append(", type=");
        int i = this.f26795b;
        boolean z = true;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", direct=");
        if (this.f26796c != 0) {
            z = false;
        }
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    /* renamed from: a */
    public Class<?> m16580a() {
        return this.f26794a;
    }

    /* renamed from: b */
    public boolean m16578b() {
        return this.f26796c == 0;
    }

    /* renamed from: c */
    public boolean m16576c() {
        return this.f26795b == 1;
    }
}
