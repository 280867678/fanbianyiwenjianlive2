package p423f.p429u.p431e.p432a;

import java.lang.reflect.Method;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.u.e.a.g */
/* loaded from: classes2.dex */
public final class C7181g {

    /* renamed from: b */
    private static C7182a f26319b;

    /* renamed from: c */
    public static final C7181g f26320c = new C7181g();

    /* renamed from: a */
    private static final C7182a f26318a = new C7182a(null, null, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f.u.e.a.g$a */
    /* loaded from: classes2.dex */
    public static final class C7182a {

        /* renamed from: a */
        public final Method f26321a;

        /* renamed from: b */
        public final Method f26322b;

        /* renamed from: c */
        public final Method f26323c;

        public C7182a(Method method, Method method2, Method method3) {
            this.f26321a = method;
            this.f26322b = method2;
            this.f26323c = method3;
        }
    }

    private C7181g() {
    }

    /* renamed from: a */
    private final C7182a m30576a(AbstractC7175a abstractC7175a) {
        try {
            C7182a c7182a = new C7182a(Class.class.getDeclaredMethod("getModule", new Class[0]), abstractC7175a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), abstractC7175a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f26319b = c7182a;
            return c7182a;
        } catch (Exception unused) {
            C7182a c7182a2 = f26318a;
            f26319b = c7182a2;
            return c7182a2;
        }
    }

    /* renamed from: b */
    public final String mo25005b(AbstractC7175a abstractC7175a) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        C7234l.m30617e(abstractC7175a, "continuation");
        C7182a c7182a = f26319b;
        if (c7182a == null) {
            c7182a = m30576a(abstractC7175a);
        }
        String str = null;
        if (c7182a == f26318a || (method = c7182a.f26321a) == null || (invoke = method.invoke(abstractC7175a.getClass(), new Object[0])) == null || (method2 = c7182a.f26322b) == null || (invoke2 = method2.invoke(invoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = c7182a.f26323c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            str = invoke3;
        }
        return str;
    }
}
