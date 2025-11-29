package p426f.p432u.p434e.p435a;

import java.lang.reflect.Method;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.u.e.a.g */
/* loaded from: classes2.dex */
public final class C7550g {

    /* renamed from: b */
    private static C7551a f29926b;

    /* renamed from: c */
    public static final C7550g f29927c = new C7550g();

    /* renamed from: a */
    private static final C7551a f29925a = new C7551a(null, null, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f.u.e.a.g$a */
    /* loaded from: classes2.dex */
    public static final class C7551a {

        /* renamed from: a */
        public final Method f29928a;

        /* renamed from: b */
        public final Method f29929b;

        /* renamed from: c */
        public final Method f29930c;

        public C7551a(Method method, Method method2, Method method3) {
            this.f29928a = method;
            this.f29929b = method2;
            this.f29930c = method3;
        }
    }

    private C7550g() {
    }

    /* renamed from: a */
    private final C7551a m2014a(AbstractC7544a abstractC7544a) {
        try {
            C7551a c7551a = new C7551a(Class.class.getDeclaredMethod("getModule", new Class[0]), abstractC7544a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), abstractC7544a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f29926b = c7551a;
            return c7551a;
        } catch (Exception unused) {
            C7551a c7551a2 = f29925a;
            f29926b = c7551a2;
            return c7551a2;
        }
    }

    /* renamed from: b */
    public final String m2013b(AbstractC7544a abstractC7544a) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        C7603l.m1980e(abstractC7544a, "continuation");
        C7551a c7551a = f29926b;
        if (c7551a == null) {
            c7551a = m2014a(abstractC7544a);
        }
        String str = null;
        if (c7551a == f29925a || (method = c7551a.f29928a) == null || (invoke = method.invoke(abstractC7544a.getClass(), new Object[0])) == null || (method2 = c7551a.f29929b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = c7551a.f29930c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            str = invoke3;
        }
        return str;
    }
}
