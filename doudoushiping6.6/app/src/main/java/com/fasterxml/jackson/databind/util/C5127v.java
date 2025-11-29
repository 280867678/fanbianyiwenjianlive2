package com.fasterxml.jackson.databind.util;

import com.alipay.sdk.util.C2794j;
import com.fasterxml.jackson.databind.JavaType;

/* renamed from: com.fasterxml.jackson.databind.util.v */
/* loaded from: classes3.dex */
public class C5127v {

    /* renamed from: a */
    protected int f15140a;

    /* renamed from: b */
    protected Class<?> f15141b;

    /* renamed from: c */
    protected JavaType f15142c;

    /* renamed from: d */
    protected boolean f15143d;

    public C5127v() {
    }

    public C5127v(C5127v vVar) {
        this.f15140a = vVar.f15140a;
        this.f15141b = vVar.f15141b;
        this.f15142c = vVar.f15142c;
        this.f15143d = vVar.f15143d;
    }

    public C5127v(Class<?> cls, boolean z) {
        this.f15141b = cls;
        this.f15142c = null;
        this.f15143d = z;
        this.f15140a = z ? m52511b(cls) : m52514a(cls);
    }

    public C5127v(JavaType javaType, boolean z) {
        this.f15142c = javaType;
        this.f15141b = null;
        this.f15143d = z;
        this.f15140a = z ? m52512b(javaType) : m52515a(javaType);
    }

    /* renamed from: a */
    public static final int m52514a(Class<?> cls) {
        return cls.getName().hashCode();
    }

    /* renamed from: b */
    public static final int m52511b(Class<?> cls) {
        return cls.getName().hashCode() + 1;
    }

    /* renamed from: a */
    public static final int m52515a(JavaType javaType) {
        return javaType.hashCode() - 1;
    }

    /* renamed from: b */
    public static final int m52512b(JavaType javaType) {
        return javaType.hashCode() - 2;
    }

    /* renamed from: c */
    public final void m52508c(Class<?> cls) {
        this.f15142c = null;
        this.f15141b = cls;
        this.f15143d = true;
        this.f15140a = m52511b(cls);
    }

    /* renamed from: d */
    public final void m52506d(Class<?> cls) {
        this.f15142c = null;
        this.f15141b = cls;
        this.f15143d = false;
        this.f15140a = m52514a(cls);
    }

    /* renamed from: c */
    public final void m52509c(JavaType javaType) {
        this.f15142c = javaType;
        this.f15141b = null;
        this.f15143d = true;
        this.f15140a = m52512b(javaType);
    }

    /* renamed from: d */
    public final void m52507d(JavaType javaType) {
        this.f15142c = javaType;
        this.f15141b = null;
        this.f15143d = false;
        this.f15140a = m52515a(javaType);
    }

    /* renamed from: a */
    public boolean m52516a() {
        return this.f15143d;
    }

    /* renamed from: b */
    public Class<?> m52513b() {
        return this.f15141b;
    }

    /* renamed from: c */
    public JavaType m52510c() {
        return this.f15142c;
    }

    public final int hashCode() {
        return this.f15140a;
    }

    public final String toString() {
        if (this.f15141b != null) {
            return "{class: " + this.f15141b.getName() + ", typed? " + this.f15143d + C2794j.f5766d;
        }
        return "{type: " + this.f15142c + ", typed? " + this.f15143d + C2794j.f5766d;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        C5127v vVar = (C5127v) obj;
        if (vVar.f15143d != this.f15143d) {
            return false;
        }
        Class<?> cls = this.f15141b;
        if (cls != null) {
            return vVar.f15141b == cls;
        }
        return this.f15142c.equals(vVar.f15142c);
    }
}
