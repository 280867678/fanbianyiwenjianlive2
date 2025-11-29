package i.c.i;

import com.ali.auth.third.core.model.Constants;
import java.io.PrintStream;

/* compiled from: Util.java */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static b f12768a;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f12769b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Util.java */
    /* loaded from: classes.dex */
    public static final class b extends SecurityManager {
        private b() {
        }

        @Override // java.lang.SecurityManager
        protected Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    private m() {
    }

    public static Class<?> a() {
        int i2;
        b b2 = b();
        if (b2 == null) {
            return null;
        }
        Class<?>[] classContext = b2.getClassContext();
        String name = m.class.getName();
        int i3 = 0;
        while (i3 < classContext.length && !name.equals(classContext[i3].getName())) {
            i3++;
        }
        if (i3 < classContext.length && (i2 = i3 + 2) < classContext.length) {
            return classContext[i2];
        }
        throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
    }

    public static boolean b(String str) {
        String c2 = c(str);
        if (c2 == null) {
            return false;
        }
        return c2.equalsIgnoreCase(Constants.SERVICE_SCOPE_FLAG_VALUE);
    }

    public static String c(String str) {
        if (str != null) {
            try {
                return System.getProperty(str);
            } catch (SecurityException unused) {
                return null;
            }
        } else {
            throw new IllegalArgumentException("null input");
        }
    }

    private static b b() {
        b bVar = f12768a;
        if (bVar != null) {
            return bVar;
        }
        if (f12769b) {
            return null;
        }
        f12768a = c();
        f12769b = true;
        return f12768a;
    }

    private static b c() {
        try {
            return new b();
        } catch (SecurityException unused) {
            return null;
        }
    }

    public static final void a(String str, Throwable th) {
        System.err.println(str);
        System.err.println("Reported exception:");
        th.printStackTrace();
    }

    public static final void a(String str) {
        PrintStream printStream = System.err;
        printStream.println("SLF4J: " + str);
    }
}
