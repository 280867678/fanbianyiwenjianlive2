package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* renamed from: org.greenrobot.eventbus.o */
/* loaded from: classes2.dex */
public class C7777o {

    /* renamed from: a */
    final Method f27941a;

    /* renamed from: b */
    final ThreadMode f27942b;

    /* renamed from: c */
    final Class<?> f27943c;

    /* renamed from: d */
    final int f27944d;

    /* renamed from: e */
    final boolean f27945e;

    /* renamed from: f */
    String f27946f;

    public C7777o(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f27941a = method;
        this.f27942b = threadMode;
        this.f27943c = cls;
        this.f27944d = i;
        this.f27945e = z;
    }

    /* renamed from: a */
    private synchronized void m32721a() {
        if (this.f27946f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f27941a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f27941a.getName());
            sb.append('(');
            sb.append(this.f27943c.getName());
            this.f27946f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7777o)) {
            return false;
        }
        m32721a();
        C7777o c7777o = (C7777o) obj;
        c7777o.m32721a();
        return this.f27946f.equals(c7777o.f27946f);
    }

    public int hashCode() {
        return this.f27941a.hashCode();
    }
}
