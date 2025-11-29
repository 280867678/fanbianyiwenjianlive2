package i.b.a;

import java.lang.reflect.Method;

/* compiled from: SubscriberMethod.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    final Method f12642a;

    /* renamed from: b  reason: collision with root package name */
    final o f12643b;

    /* renamed from: c  reason: collision with root package name */
    final Class<?> f12644c;

    /* renamed from: d  reason: collision with root package name */
    final int f12645d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f12646e;

    /* renamed from: f  reason: collision with root package name */
    String f12647f;

    public l(Method method, Class<?> cls, o oVar, int i2, boolean z) {
        this.f12642a = method;
        this.f12643b = oVar;
        this.f12644c = cls;
        this.f12645d = i2;
        this.f12646e = z;
    }

    private synchronized void a() {
        if (this.f12647f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f12642a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f12642a.getName());
            sb.append('(');
            sb.append(this.f12644c.getName());
            this.f12647f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        a();
        l lVar = (l) obj;
        lVar.a();
        return this.f12647f.equals(lVar.f12647f);
    }

    public int hashCode() {
        return this.f12642a.hashCode();
    }
}
