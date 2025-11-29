package p421f.p431v;

import java.lang.reflect.Method;
import p421f.p425s.C7157d;
import p421f.p435x.p437c.C7261l;
import p421f.p439y.AbstractC7276c;
import p421f.p439y.C7274b;

/* renamed from: f.v.a */
/* loaded from: classes2.dex */
public class C7210a {

    /* renamed from: f.v.a$a */
    /* loaded from: classes2.dex */
    public static final class C7211a {

        /* renamed from: a */
        public static final Method f29173a;

        /* renamed from: b */
        public static final Method f29174b;

        /* renamed from: c */
        public static final C7211a f29175c = new C7211a();

        /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[LOOP:0: B:2:0x0015->B:10:0x0046, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:11:0x004a A[EDGE_INSN: B:11:0x004a->B:12:0x004a ?: BREAK  , SYNTHETIC] */
        static {
            Method method;
            Method method2;
            boolean z;
            Method[] methods = Throwable.class.getMethods();
            C7261l.m1864d(methods, "throwableMethods");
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
                C7261l.m1864d(method2, "it");
                if (C7261l.m1867a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C7261l.m1864d(parameterTypes, "it.parameterTypes");
                    if (C7261l.m1867a((Class) C7157d.m2040o(parameterTypes), Throwable.class)) {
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
            f29173a = method2;
            int length2 = methods.length;
            while (true) {
                if (i >= length2) {
                    break;
                }
                Method method3 = methods[i];
                C7261l.m1864d(method3, "it");
                if (C7261l.m1867a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i++;
            }
            f29174b = method;
        }

        private C7211a() {
        }
    }

    /* renamed from: a */
    public void mo1891a(Throwable th, Throwable th2) {
        C7261l.m1863e(th, "cause");
        C7261l.m1863e(th2, "exception");
        Method method = C7211a.f29173a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    /* renamed from: b */
    public AbstractC7276c mo1890b() {
        return new C7274b();
    }
}
