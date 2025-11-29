package org.apache.commons.logging.impl;

import javax.servlet.ServletContextListener;

/* loaded from: classes3.dex */
public class ServletContextCleaner implements ServletContextListener {

    /* renamed from: a */
    public static final Class[] f42532a;

    /* renamed from: b */
    public static /* synthetic */ Class f42533b;

    static {
        Class[] clsArr = new Class[1];
        Class cls = f42533b;
        if (cls == null) {
            cls = m2146a("java.lang.ClassLoader");
            f42533b = cls;
        }
        clsArr[0] = cls;
        f42532a = clsArr;
    }

    /* renamed from: a */
    public static /* synthetic */ Class m2146a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }
}
