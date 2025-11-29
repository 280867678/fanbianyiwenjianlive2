package h.a.a;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* compiled from: SubscriberMethod.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public final Method f14684a;

    /* renamed from: b  reason: collision with root package name */
    public final ThreadMode f14685b;

    /* renamed from: c  reason: collision with root package name */
    public final Class<?> f14686c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14687d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f14688e;

    /* renamed from: f  reason: collision with root package name */
    public String f14689f;

    public n(Method method, Class<?> cls, ThreadMode threadMode, int i2, boolean z) {
        this.f14684a = method;
        this.f14685b = threadMode;
        this.f14686c = cls;
        this.f14687d = i2;
        this.f14688e = z;
    }

    public final synchronized void a() {
        if (this.f14689f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f14684a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f14684a.getName());
            sb.append('(');
            sb.append(this.f14686c.getName());
            this.f14689f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        a();
        n nVar = (n) obj;
        nVar.a();
        return this.f14689f.equals(nVar.f14689f);
    }

    public int hashCode() {
        return this.f14684a.hashCode();
    }
}
