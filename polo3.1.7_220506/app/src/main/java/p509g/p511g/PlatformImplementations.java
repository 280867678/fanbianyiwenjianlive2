package p509g.p511g;

import java.lang.reflect.Method;
import p509g.p510f._Arrays;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.g.a */
/* loaded from: classes2.dex */
public class PlatformImplementations {

    /* compiled from: PlatformImplementations.kt */
    /* renamed from: g.g.a$a */
    /* loaded from: classes2.dex */
    public static final class C6233a {

        /* renamed from: a */
        public static final Method f20873a;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[LOOP:0: B:3:0x0013->B:11:0x0043, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[EDGE_INSN: B:15:0x0047->B:13:0x0047 ?: BREAK  , SYNTHETIC] */
        static {
            Method method;
            boolean z;
            new C6233a();
            Method[] methods = Throwable.class.getMethods();
            Intrinsics.m377a((Object) methods, "throwableClass.methods");
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                Intrinsics.m377a((Object) method, "it");
                if (Intrinsics.m378a((Object) method.getName(), (Object) "addSuppressed")) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    Intrinsics.m377a((Object) parameterTypes, "it.parameterTypes");
                    if (Intrinsics.m378a((Class) _Arrays.m418b(parameterTypes), Throwable.class)) {
                        z = true;
                        if (!z) {
                            break;
                        }
                        i++;
                    }
                }
                z = false;
                if (!z) {
                }
            }
            f20873a = method;
        }
    }

    /* renamed from: a */
    public void mo386a(Throwable th, Throwable th2) {
        Intrinsics.m373b(th, "cause");
        Intrinsics.m373b(th2, "exception");
        Method method = C6233a.f20873a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
