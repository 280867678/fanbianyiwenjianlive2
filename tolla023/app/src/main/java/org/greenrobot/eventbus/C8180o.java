package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* renamed from: org.greenrobot.eventbus.o */
/* loaded from: classes2.dex */
public class C8180o {

    /* renamed from: a */
    final Method f31688a;

    /* renamed from: b */
    final ThreadMode f31689b;

    /* renamed from: c */
    final Class<?> f31690c;

    /* renamed from: d */
    final int f31691d;

    /* renamed from: e */
    final boolean f31692e;

    /* renamed from: f */
    String f31693f;

    public C8180o(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f31688a = method;
        this.f31689b = threadMode;
        this.f31690c = cls;
        this.f31691d = i;
        this.f31692e = z;
    }

    /* renamed from: a */
    private synchronized void m146a() {
        if (this.f31693f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f31688a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f31688a.getName());
            sb.append('(');
            sb.append(this.f31690c.getName());
            this.f31693f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8180o)) {
            return false;
        }
        m146a();
        C8180o c8180o = (C8180o) obj;
        c8180o.m146a();
        return this.f31693f.equals(c8180o.f31693f);
    }

    public int hashCode() {
        return this.f31688a.hashCode();
    }
}
