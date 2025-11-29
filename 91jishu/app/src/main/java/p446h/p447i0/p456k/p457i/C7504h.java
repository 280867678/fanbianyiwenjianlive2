package p446h.p447i0.p456k.p457i;

import java.lang.reflect.Method;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.i0.k.i.h */
/* loaded from: classes2.dex */
public final class C7504h {

    /* renamed from: a */
    public static final C7505a f30100a = new C7505a(null);

    /* renamed from: b */
    private final Method f30101b;

    /* renamed from: c */
    private final Method f30102c;

    /* renamed from: d */
    private final Method f30103d;

    /* renamed from: h.i0.k.i.h$a */
    /* loaded from: classes2.dex */
    public static final class C7505a {
        private C7505a() {
        }

        public /* synthetic */ C7505a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7504h m885a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", new Class[0]);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new C7504h(method3, method2, method);
        }
    }

    public C7504h(Method method, Method method2, Method method3) {
        this.f30101b = method;
        this.f30102c = method2;
        this.f30103d = method3;
    }

    /* renamed from: a */
    public final Object m887a(String str) {
        C7261l.m1863e(str, "closer");
        Method method = this.f30101b;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, new Object[0]);
                Method method2 = this.f30102c;
                C7261l.m1865c(method2);
                method2.invoke(invoke, str);
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m886b(Object obj) {
        if (obj != null) {
            try {
                Method method = this.f30103d;
                C7261l.m1865c(method);
                method.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }
}
