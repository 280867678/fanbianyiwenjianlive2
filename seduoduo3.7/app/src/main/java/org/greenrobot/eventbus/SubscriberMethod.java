package org.greenrobot.eventbus;

import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class SubscriberMethod {

    /* renamed from: a */
    public final Method f44292a;

    /* renamed from: b */
    public final ThreadMode f44293b;

    /* renamed from: c */
    public final Class<?> f44294c;

    /* renamed from: d */
    public final int f44295d;

    /* renamed from: e */
    public final boolean f44296e;

    /* renamed from: f */
    public String f44297f;

    public SubscriberMethod(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f44292a = method;
        this.f44293b = threadMode;
        this.f44294c = cls;
        this.f44295d = i;
        this.f44296e = z;
    }

    /* renamed from: a */
    public final synchronized void m387a() {
        if (this.f44297f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f44292a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f44292a.getName());
            sb.append('(');
            sb.append(this.f44294c.getName());
            this.f44297f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        m387a();
        SubscriberMethod subscriberMethod = (SubscriberMethod) obj;
        subscriberMethod.m387a();
        return this.f44297f.equals(subscriberMethod.f44297f);
    }

    public int hashCode() {
        return this.f44292a.hashCode();
    }
}
