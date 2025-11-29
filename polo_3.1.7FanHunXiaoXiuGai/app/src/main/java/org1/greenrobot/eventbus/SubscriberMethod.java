package org1.greenrobot.eventbus;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: h.a.a.n */
/* loaded from: classes2.dex */
public class SubscriberMethod {

    /* renamed from: a */
    public final Method f20980a;

    /* renamed from: b */
    public final ThreadMode f20981b;

    /* renamed from: c */
    public final Class<?> f20982c;

    /* renamed from: d */
    public final int f20983d;

    /* renamed from: e */
    public final boolean f20984e;

    /* renamed from: f */
    public String f20985f;

    public SubscriberMethod(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f20980a = method;
        this.f20981b = threadMode;
        this.f20982c = cls;
        this.f20983d = i;
        this.f20984e = z;
    }

    /* renamed from: a */
    public final synchronized void m294a() {
        if (this.f20985f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f20980a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f20980a.getName());
            sb.append('(');
            sb.append(this.f20982c.getName());
            this.f20985f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        m294a();
        SubscriberMethod nVar = (SubscriberMethod) obj;
        nVar.m294a();
        return this.f20985f.equals(nVar.f20985f);
    }

    public int hashCode() {
        return this.f20980a.hashCode();
    }
}
