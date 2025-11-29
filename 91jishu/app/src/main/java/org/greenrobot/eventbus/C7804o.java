package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* renamed from: org.greenrobot.eventbus.o */
/* loaded from: classes2.dex */
public class C7804o {

    /* renamed from: a */
    final Method f30790a;

    /* renamed from: b */
    final ThreadMode f30791b;

    /* renamed from: c */
    final Class<?> f30792c;

    /* renamed from: d */
    final int f30793d;

    /* renamed from: e */
    final boolean f30794e;

    /* renamed from: f */
    String f30795f;

    public C7804o(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f30790a = method;
        this.f30791b = threadMode;
        this.f30792c = cls;
        this.f30793d = i;
        this.f30794e = z;
    }

    /* renamed from: a */
    private synchronized void m146a() {
        if (this.f30795f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f30790a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f30790a.getName());
            sb.append('(');
            sb.append(this.f30792c.getName());
            this.f30795f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7804o)) {
            return false;
        }
        m146a();
        C7804o c7804o = (C7804o) obj;
        c7804o.m146a();
        return this.f30795f.equals(c7804o.f30795f);
    }

    public int hashCode() {
        return this.f30790a.hashCode();
    }
}
