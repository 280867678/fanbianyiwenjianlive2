package p448h.p449i0.p458k.p459i;

import java.lang.reflect.Method;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.i0.k.i.h */
/* loaded from: classes2.dex */
public final class C7477h {

    /* renamed from: a */
    public static final C7478a f27251a = new C7478a(null);

    /* renamed from: b */
    private final Method f27252b;

    /* renamed from: c */
    private final Method f27253c;

    /* renamed from: d */
    private final Method f27254d;

    /* renamed from: h.i0.k.i.h$a */
    /* loaded from: classes2.dex */
    public static final class C7478a {
        private C7478a() {
        }

        public /* synthetic */ C7478a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7477h mo25790a() {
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
            return new C7477h(method3, method2, method);
        }
    }

    public C7477h(Method method, Method method2, Method method3) {
        this.f27252b = method;
        this.f27253c = method2;
        this.f27254d = method3;
    }

    /* renamed from: a */
    public final Object mo25788a(String str) {
        C7234l.m30617e(str, "closer");
        Method method = this.f27252b;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, new Object[0]);
                Method method2 = this.f27253c;
                C7234l.m30615c(method2);
                method2.invoke(invoke, str);
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public final boolean mo25789b(Object obj) {
        if (obj != null) {
            try {
                Method method = this.f27254d;
                C7234l.m30615c(method);
                method.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }
}
