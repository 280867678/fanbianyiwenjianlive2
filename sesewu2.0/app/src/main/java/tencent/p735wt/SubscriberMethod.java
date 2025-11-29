package tencent.p735wt;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: tencent.wt.o */
/* loaded from: classes.dex */
public class SubscriberMethod {

    /* renamed from: a */
    public final Method f23993a;

    /* renamed from: b */
    public final ThreadMode f23994b;

    /* renamed from: c */
    public final Class<?> f23995c;

    /* renamed from: d */
    public final int f23996d;

    /* renamed from: e */
    public final boolean f23997e;

    /* renamed from: f */
    public String f23998f;

    public SubscriberMethod(Method method, Class<?> cls, ThreadMode threadMode, int i, boolean z) {
        this.f23993a = method;
        this.f23994b = threadMode;
        this.f23995c = cls;
        this.f23996d = i;
        this.f23997e = z;
    }

    /* renamed from: a */
    public final synchronized void m1707a() {
        if (this.f23998f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f23993a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f23993a.getName());
            sb.append('(');
            sb.append(this.f23995c.getName());
            this.f23998f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        m1707a();
        SubscriberMethod oVar = (SubscriberMethod) obj;
        oVar.m1707a();
        return this.f23998f.equals(oVar.f23998f);
    }

    public int hashCode() {
        return this.f23993a.hashCode();
    }
}
