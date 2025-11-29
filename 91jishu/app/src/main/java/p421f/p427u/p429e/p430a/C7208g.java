package p421f.p427u.p429e.p430a;

import java.lang.reflect.Method;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.u.e.a.g */
/* loaded from: classes2.dex */
public final class C7208g {

    /* renamed from: b */
    private static C7209a f29168b;

    /* renamed from: c */
    public static final C7208g f29169c = new C7208g();

    /* renamed from: a */
    private static final C7209a f29167a = new C7209a(null, null, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f.u.e.a.g$a */
    /* loaded from: classes2.dex */
    public static final class C7209a {

        /* renamed from: a */
        public final Method f29170a;

        /* renamed from: b */
        public final Method f29171b;

        /* renamed from: c */
        public final Method f29172c;

        public C7209a(Method method, Method method2, Method method3) {
            this.f29170a = method;
            this.f29171b = method2;
            this.f29172c = method3;
        }
    }

    private C7208g() {
    }

    /* renamed from: a */
    private final C7209a m1897a(AbstractC7202a abstractC7202a) {
        try {
            C7209a c7209a = new C7209a(Class.class.getDeclaredMethod("getModule", new Class[0]), abstractC7202a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), abstractC7202a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f29168b = c7209a;
            return c7209a;
        } catch (Exception unused) {
            C7209a c7209a2 = f29167a;
            f29168b = c7209a2;
            return c7209a2;
        }
    }

    /* renamed from: b */
    public final String m1896b(AbstractC7202a abstractC7202a) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        C7261l.m1863e(abstractC7202a, "continuation");
        C7209a c7209a = f29168b;
        if (c7209a == null) {
            c7209a = m1897a(abstractC7202a);
        }
        String str = null;
        if (c7209a == f29167a || (method = c7209a.f29170a) == null || (invoke = method.invoke(abstractC7202a.getClass(), new Object[0])) == null || (method2 = c7209a.f29171b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = c7209a.f29172c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            str = invoke3;
        }
        return str;
    }
}
