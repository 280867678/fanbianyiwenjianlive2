package p426f.p436v;

import java.lang.reflect.Method;
import p426f.p430s.C7499d;
import p426f.p440x.p442c.C7603l;
import p426f.p444y.AbstractC7619c;
import p426f.p444y.C7617b;

/* renamed from: f.v.a */
/* loaded from: classes2.dex */
public class C7552a {

    /* renamed from: f.v.a$a */
    /* loaded from: classes2.dex */
    public static final class C7553a {

        /* renamed from: a */
        public static final Method f29931a;

        /* renamed from: b */
        public static final Method f29932b;

        /* renamed from: c */
        public static final C7553a f29933c = new C7553a();

        /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[LOOP:0: B:2:0x0015->B:10:0x0046, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004a A[EDGE_INSN: B:11:0x004a->B:12:0x004a ?: BREAK  , SYNTHETIC] */
        static {
            Method method;
            Method method2;
            boolean z;
            Method[] methods = Throwable.class.getMethods();
            C7603l.m1981d(methods, "throwableMethods");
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
                C7603l.m1981d(method2, "it");
                if (C7603l.m1984a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C7603l.m1981d(parameterTypes, "it.parameterTypes");
                    if (C7603l.m1984a((Class) C7499d.m2164p(parameterTypes), Throwable.class)) {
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
            f29931a = method2;
            int length2 = methods.length;
            while (true) {
                if (i >= length2) {
                    break;
                }
                Method method3 = methods[i];
                C7603l.m1981d(method3, "it");
                if (C7603l.m1984a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i++;
            }
            f29932b = method;
        }

        private C7553a() {
        }
    }

    /* renamed from: a */
    public void mo2008a(Throwable th, Throwable th2) {
        C7603l.m1980e(th, "cause");
        C7603l.m1980e(th2, "exception");
        Method method = C7553a.f29931a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    /* renamed from: b */
    public AbstractC7619c mo2007b() {
        return new C7617b();
    }
}
