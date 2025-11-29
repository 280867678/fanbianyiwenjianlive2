package com.fasterxml.jackson.databind.introspect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: com.fasterxml.jackson.databind.introspect.m */
/* loaded from: classes4.dex */
public final class C4953m {

    /* renamed from: a */
    static final Class<?>[] f14774a = new Class[0];

    /* renamed from: b */
    final String f14775b;

    /* renamed from: c */
    final Class<?>[] f14776c;

    public C4953m(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public C4953m(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public C4953m(String str, Class<?>[] clsArr) {
        this.f14775b = str;
        this.f14776c = clsArr == null ? f14774a : clsArr;
    }

    /* renamed from: a */
    public String m53415a() {
        return this.f14775b;
    }

    /* renamed from: b */
    public int m53414b() {
        return this.f14776c.length;
    }

    public String toString() {
        return this.f14775b + "(" + this.f14776c.length + "-args)";
    }

    public int hashCode() {
        return this.f14775b.hashCode() + this.f14776c.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        C4953m mVar = (C4953m) obj;
        if (!this.f14775b.equals(mVar.f14775b)) {
            return false;
        }
        Class<?>[] clsArr = mVar.f14776c;
        int length = this.f14776c.length;
        if (clsArr.length != length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (clsArr[i] != this.f14776c[i]) {
                return false;
            }
        }
        return true;
    }
}
