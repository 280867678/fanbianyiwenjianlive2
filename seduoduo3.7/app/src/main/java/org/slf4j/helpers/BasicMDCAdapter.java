package org.slf4j.helpers;

import org.slf4j.spi.MDCAdapter;

/* loaded from: classes3.dex */
public class BasicMDCAdapter implements MDCAdapter {

    /* renamed from: a */
    public static boolean f44427a = m273a();

    /* renamed from: b */
    public InheritableThreadLocal f44428b = new InheritableThreadLocal();

    /* renamed from: a */
    public static boolean m273a() {
        try {
            return System.getProperty("java.version").startsWith("1.4");
        } catch (SecurityException unused) {
            return false;
        }
    }
}
