package defpackage;

import java.lang.reflect.Method;
import kotlin.collections.c;
import kotlin.jvm.internal.h;

/* compiled from: PlatformImplementations.kt */
/* renamed from: qt  reason: default package */
/* loaded from: classes2.dex */
public class qt {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PlatformImplementations.kt */
    /* renamed from: qt$a */
    /* loaded from: classes2.dex */
    public static final class a {
        public static final Method a;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[LOOP:0: B:3:0x0013->B:11:0x0043, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[EDGE_INSN: B:15:0x0047->B:13:0x0047 ?: BREAK  , SYNTHETIC] */
        static {
            Method method;
            boolean z;
            new a();
            Method[] methods = Throwable.class.getMethods();
            h.a((Object) methods, "throwableClass.methods");
            int length = methods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methods[i];
                h.a((Object) method, "it");
                if (h.a((Object) method.getName(), (Object) "addSuppressed")) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    h.a((Object) parameterTypes, "it.parameterTypes");
                    if (h.a((Class) c.b(parameterTypes), Throwable.class)) {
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
            a = method;
        }

        private a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        h.b(th, "cause");
        h.b(th2, "exception");
        Method method = a.a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public bu a() {
        return new au();
    }
}
