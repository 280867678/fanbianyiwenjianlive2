package p451h.p452k0.p461k.p462i;

import java.lang.reflect.Method;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.k0.k.i.h */
/* loaded from: classes2.dex */
public final class C7852h {

    /* renamed from: a */
    public static final C7853a f30863a = new C7853a(null);

    /* renamed from: b */
    private final Method f30864b;

    /* renamed from: c */
    private final Method f30865c;

    /* renamed from: d */
    private final Method f30866d;

    /* renamed from: h.k0.k.i.h$a */
    /* loaded from: classes2.dex */
    public static final class C7853a {
        private C7853a() {
        }

        public /* synthetic */ C7853a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7852h m985a() {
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
            return new C7852h(method3, method2, method);
        }
    }

    public C7852h(Method method, Method method2, Method method3) {
        this.f30864b = method;
        this.f30865c = method2;
        this.f30866d = method3;
    }

    /* renamed from: a */
    public final Object m987a(String str) {
        C7603l.m1980e(str, "closer");
        Method method = this.f30864b;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, new Object[0]);
                Method method2 = this.f30865c;
                C7603l.m1982c(method2);
                method2.invoke(invoke, str);
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m986b(Object obj) {
        if (obj != null) {
            try {
                Method method = this.f30866d;
                C7603l.m1982c(method);
                method.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }
}
