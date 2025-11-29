package org.slf4j.helpers;

import java.io.PrintStream;

/* renamed from: org.slf4j.helpers.i */
/* loaded from: classes.dex */
public final class C21548i {

    /* renamed from: a */
    private static C21550a f66746a;

    /* renamed from: b */
    private static boolean f66747b;

    private C21548i() {
    }

    /* renamed from: a */
    public static String m1023a(String str) {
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

    /* renamed from: b */
    public static boolean m1020b(String str) {
        String a = m1023a(str);
        if (a == null) {
            return false;
        }
        return a.equalsIgnoreCase("true");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.slf4j.helpers.i$a */
    /* loaded from: classes.dex */
    public static final class C21550a extends SecurityManager {
        private C21550a() {
        }

        @Override // java.lang.SecurityManager
        protected Class<?>[] getClassContext() {
            return super.getClassContext();
        }
    }

    /* renamed from: b */
    private static C21550a m1021b() {
        C21550a aVar = f66746a;
        if (aVar != null) {
            return aVar;
        }
        if (f66747b) {
            return null;
        }
        f66746a = m1019c();
        f66747b = true;
        return f66746a;
    }

    /* renamed from: c */
    private static C21550a m1019c() {
        try {
            return new C21550a();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Class<?> m1024a() {
        int i;
        C21550a b = m1021b();
        if (b == null) {
            return null;
        }
        Class<?>[] classContext = b.getClassContext();
        String name = C21548i.class.getName();
        int i2 = 0;
        while (i2 < classContext.length && !name.equals(classContext[i2].getName())) {
            i2++;
        }
        if (i2 < classContext.length && (i = i2 + 2) < classContext.length) {
            return classContext[i];
        }
        throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
    }

    /* renamed from: a */
    public static final void m1022a(String str, Throwable th) {
        System.err.println(str);
        System.err.println("Reported exception:");
        th.printStackTrace();
    }

    /* renamed from: c */
    public static final void m1018c(String str) {
        PrintStream printStream = System.err;
        printStream.println("SLF4J: " + str);
    }
}
