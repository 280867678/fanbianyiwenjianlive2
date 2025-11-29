package p423f.p433v;

import java.lang.reflect.Method;
import p423f.p427s.C7130d;
import p423f.p437x.p439c.C7234l;
import p423f.p441y.AbstractC7249c;
import p423f.p441y.C7247b;

/* renamed from: f.v.a */
/* loaded from: classes2.dex */
public class C7183a {

    /* renamed from: f.v.a$a */
    /* loaded from: classes2.dex */
    public static final class C7184a {

        /* renamed from: a */
        public static final Method f26324a;

        /* renamed from: b */
        public static final Method f26325b;

        /* renamed from: c */
        public static final C7184a f26326c = new C7184a();

        /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[LOOP:0: B:2:0x0015->B:10:0x0046, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004a A[EDGE_INSN: B:11:0x004a->B:12:0x004a ?: BREAK  , SYNTHETIC] */
        static {
            Method method;
            Method method2;
            boolean z;
            Method[] methods = Throwable.class.getMethods();
            C7234l.m30616d(methods, "throwableMethods");
            int length = methods.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                method = null;
                if (i2 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i2];
                C7234l.m30616d(method2, "it");
                if (C7234l.m30613a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C7234l.m30616d(parameterTypes, "it.parameterTypes");
                    if (C7234l.m30613a((Class) C7130d.m30426o(parameterTypes), Throwable.class)) {
                        z = true;
                        if (!z) {
                            break;
                        }
                        i2++;
                    }
                }
                z = false;
                if (!z) {
                }
            }
            f26324a = method2;
            int length2 = methods.length;
            while (true) {
                if (i >= length2) {
                    break;
                }
                Method method3 = methods[i];
                C7234l.m30616d(method3, "it");
                if (C7234l.m30613a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i++;
            }
            f26325b = method;
        }

        private C7184a() {
        }
    }

    /* renamed from: a */
    public void mo25006a(Throwable th, Throwable th2) {
        C7234l.m30617e(th, "cause");
        C7234l.m30617e(th2, "exception");
        Method method = C7184a.f26324a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    /* renamed from: b */
    public AbstractC7249c mo25007b() {
        return new C7247b();
    }
}
