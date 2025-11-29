package org.apache.commons.logging;

import java.lang.reflect.Constructor;
import java.util.Hashtable;

/* loaded from: classes3.dex */
public class LogSource {

    /* renamed from: b */
    public static boolean f42492b;

    /* renamed from: c */
    public static boolean f42493c;

    /* renamed from: a */
    public static Hashtable f42491a = new Hashtable();

    /* renamed from: d */
    public static Constructor f42494d = null;

    static {
        f42492b = false;
        f42493c = false;
        String str = null;
        boolean z = true;
        try {
            f42492b = Class.forName("org.apache.log4j.Logger") != null;
        } catch (Throwable unused) {
            f42492b = false;
        }
        try {
            if (Class.forName("java.util.logging.Logger") == null || Class.forName("org.apache.commons.logging.impl.Jdk14Logger") == null) {
                z = false;
            }
            f42493c = z;
        } catch (Throwable unused2) {
            f42493c = false;
        }
        try {
            str = System.getProperty("org.apache.commons.logging.log");
            if (str == null) {
                str = System.getProperty("org.apache.commons.logging.Log");
            }
        } catch (Throwable unused3) {
        }
        try {
            if (str != null) {
                m2180a(str);
            } else if (f42492b) {
                m2180a("org.apache.commons.logging.impl.Log4JLogger");
            } else if (f42493c) {
                m2180a("org.apache.commons.logging.impl.Jdk14Logger");
            } else {
                m2180a("org.apache.commons.logging.impl.NoOpLog");
            }
        } catch (Throwable unused4) {
        }
    }

    /* renamed from: a */
    public static void m2180a(String str) throws LinkageError, NoSuchMethodException, SecurityException, ClassNotFoundException {
        try {
            f42494d = Class.forName(str).getConstructor("".getClass());
        } catch (Throwable unused) {
            f42494d = null;
        }
    }
}
