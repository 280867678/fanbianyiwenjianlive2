package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* renamed from: org.greenrobot.eventbus.n */
/* loaded from: classes3.dex */
public class C21113n {

    /* renamed from: a */
    final Method f65549a;

    /* renamed from: b */
    final ThreadMode f65550b;

    /* renamed from: c */
    final Class<?> f65551c;

    /* renamed from: d */
    final int f65552d;

    /* renamed from: e */
    final boolean f65553e;

    /* renamed from: f */
    String f65554f;

    public C21113n(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f65549a = method;
        this.f65550b = threadMode;
        this.f65551c = cls;
        this.f65552d = i;
        this.f65553e = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C21113n)) {
            return false;
        }
        m2845a();
        C21113n nVar = (C21113n) obj;
        nVar.m2845a();
        return this.f65554f.equals(nVar.f65554f);
    }

    /* renamed from: a */
    private synchronized void m2845a() {
        if (this.f65554f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f65549a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f65549a.getName());
            sb.append('(');
            sb.append(this.f65551c.getName());
            this.f65554f = sb.toString();
        }
    }

    public int hashCode() {
        return this.f65549a.hashCode();
    }
}
