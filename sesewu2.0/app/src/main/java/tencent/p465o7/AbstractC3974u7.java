package tencent.p465o7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import tencent.p465o7.AbstractC3974u7;
import tencent.p465o7.C3914q7;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.u7 */
/* loaded from: classes.dex */
public abstract class AbstractC3974u7<MessageType extends AbstractC3974u7<MessageType, BuilderType>, BuilderType extends C3914q7<MessageType, BuilderType>> extends AbstractC3838l6<MessageType, BuilderType> {
    private static final Map zza = new ConcurrentHashMap();
    public C3991v9 zzc = C3991v9.f16109f;
    public int zzd = -1;

    /* renamed from: l */
    public static AbstractC3974u7 m5666l(Class cls) {
        Map map = zza;
        AbstractC3974u7 u7Var = (AbstractC3974u7) map.get(cls);
        if (u7Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                u7Var = (AbstractC3974u7) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (u7Var == null) {
            u7Var = (AbstractC3974u7) ((AbstractC3974u7) C3737ea.m6260i(cls)).mo5488r(6, null, null);
            if (u7Var != null) {
                map.put(cls, u7Var);
            } else {
                throw new IllegalStateException();
            }
        }
        return u7Var;
    }

    /* renamed from: m */
    public static AbstractC4033y7 m5665m(AbstractC4033y7 y7Var) {
        C3825k8 k8Var = (C3825k8) y7Var;
        int i = k8Var.f15750c;
        return k8Var.mo5463c(i == 0 ? 10 : i + i);
    }

    /* renamed from: n */
    public static AbstractC4047z7 m5664n(AbstractC4047z7 z7Var) {
        int size = z7Var.size();
        return z7Var.mo5463c(size == 0 ? 10 : size + size);
    }

    /* renamed from: o */
    public static Object m5663o(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else if (cause instanceof Error) {
                throw ((Error) cause);
            } else {
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
        }
    }

    /* renamed from: p */
    public static void m5662p(Class cls, AbstractC3974u7 u7Var) {
        zza.put(cls, u7Var);
    }

    @Override // tencent.p465o7.AbstractC4020x8
    /* renamed from: a */
    public final /* synthetic */ AbstractC4005w8 mo5554a() {
        return (AbstractC3974u7) mo5488r(6, null, null);
    }

    @Override // tencent.p465o7.AbstractC4005w8
    /* renamed from: b */
    public final /* synthetic */ AbstractC3990v8 mo5605b() {
        return (C3914q7) mo5488r(5, null, null);
    }

    @Override // tencent.p465o7.AbstractC4005w8
    /* renamed from: c */
    public final /* synthetic */ AbstractC3990v8 mo5604c() {
        C3914q7 q7Var = (C3914q7) mo5488r(5, null, null);
        q7Var.m5791g(this);
        return q7Var;
    }

    @Override // tencent.p465o7.AbstractC4005w8
    /* renamed from: e */
    public final int mo5602e() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int c = C3721d9.f15614c.m6298a(getClass()).mo5458c(this);
        this.zzd = c;
        return c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C3721d9.f15614c.m6298a(getClass()).mo5454g(this, (AbstractC3974u7) obj);
        }
        return false;
    }

    @Override // tencent.p465o7.AbstractC3838l6
    /* renamed from: f */
    public final int mo5670f() {
        return this.zzd;
    }

    @Override // tencent.p465o7.AbstractC3838l6
    /* renamed from: h */
    public final void mo5669h(int i) {
        this.zzd = i;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int i2 = C3721d9.f15614c.m6298a(getClass()).mo5452i(this);
        this.zzb = i2;
        return i2;
    }

    /* renamed from: j */
    public final C3914q7 m5668j() {
        return (C3914q7) mo5488r(5, null, null);
    }

    /* renamed from: k */
    public final C3914q7 m5667k() {
        C3914q7 q7Var = (C3914q7) mo5488r(5, null, null);
        q7Var.m5791g(this);
        return q7Var;
    }

    /* renamed from: q */
    public final void m5661q(AbstractC3704c7 c7Var) {
        AbstractC3766g9 a = C3721d9.f15614c.m6298a(getClass());
        C3719d7 d7Var = c7Var.f15584a;
        if (d7Var == null) {
            d7Var = new C3719d7(c7Var);
        }
        a.mo5455f(this, d7Var);
    }

    /* renamed from: r */
    public abstract Object mo5488r(int i, Object obj, Object obj2);

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        C5817h0.m2486U0(this, sb, 0);
        return sb.toString();
    }
}
