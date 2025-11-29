package org.eclipse.jetty.util;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import org.eclipse.jetty.util.p576e.AbstractC20925e;

/* renamed from: org.eclipse.jetty.util.m */
/* loaded from: classes.dex */
public class C20958m {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002e -> B:11:0x0020). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0030 -> B:11:0x0020). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.net.URL m3063a(java.lang.Class<?> r3, java.lang.String r4, boolean r5) {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r0 = r0.getContextClassLoader()
            r1 = 0
            r2 = r0
            r0 = r1
        Lb:
            if (r0 != 0) goto L1e
            if (r2 == 0) goto L1e
            java.net.URL r0 = r2.getResource(r4)
            if (r0 != 0) goto L1c
            if (r5 == 0) goto L1c
            java.lang.ClassLoader r2 = r2.getParent()
            goto Lb
        L1c:
            r2 = r1
            goto Lb
        L1e:
            if (r3 != 0) goto L22
        L20:
            r3 = r1
            goto L26
        L22:
            java.lang.ClassLoader r3 = r3.getClassLoader()
        L26:
            if (r0 != 0) goto L37
            if (r3 == 0) goto L37
            java.net.URL r0 = r3.getResource(r4)
            if (r0 != 0) goto L20
            if (r5 == 0) goto L20
            java.lang.ClassLoader r3 = r3.getParent()
            goto L26
        L37:
            if (r0 != 0) goto L3d
            java.net.URL r0 = java.lang.ClassLoader.getSystemResource(r4)
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.C20958m.m3063a(java.lang.Class, java.lang.String, boolean):java.net.URL");
    }

    /* renamed from: a */
    public static Class m3064a(Class cls, String str) throws ClassNotFoundException {
        return m3060b(cls, str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0039 -> B:14:0x0026). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003b -> B:14:0x0026). Please submit an issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Class m3060b(java.lang.Class r5, java.lang.String r6, boolean r7) throws java.lang.ClassNotFoundException {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r0 = r0.getContextClassLoader()
            r1 = 0
            r2 = r0
            r0 = r1
            r3 = r0
        Lc:
            if (r0 != 0) goto L24
            if (r2 == 0) goto L24
            java.lang.Class r0 = r2.loadClass(r6)     // Catch: java.lang.ClassNotFoundException -> L15
            goto L19
        L15:
            r4 = move-exception
            if (r3 != 0) goto L19
            r3 = r4
        L19:
            if (r0 != 0) goto L22
            if (r7 == 0) goto L22
            java.lang.ClassLoader r2 = r2.getParent()
            goto Lc
        L22:
            r2 = r1
            goto Lc
        L24:
            if (r5 != 0) goto L28
        L26:
            r5 = r1
            goto L2c
        L28:
            java.lang.ClassLoader r5 = r5.getClassLoader()
        L2c:
            if (r0 != 0) goto L42
            if (r5 == 0) goto L42
            java.lang.Class r0 = r5.loadClass(r6)     // Catch: java.lang.ClassNotFoundException -> L35
            goto L39
        L35:
            r2 = move-exception
            if (r3 != 0) goto L39
            r3 = r2
        L39:
            if (r0 != 0) goto L26
            if (r7 == 0) goto L26
            java.lang.ClassLoader r5 = r5.getParent()
            goto L2c
        L42:
            if (r0 != 0) goto L4d
            java.lang.Class r0 = java.lang.Class.forName(r6)     // Catch: java.lang.ClassNotFoundException -> L49
            goto L4d
        L49:
            r5 = move-exception
            if (r3 != 0) goto L4d
            r3 = r5
        L4d:
            if (r0 == 0) goto L50
            return r0
        L50:
            goto L52
        L51:
            throw r3
        L52:
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.C20958m.m3060b(java.lang.Class, java.lang.String, boolean):java.lang.Class");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0039 -> B:14:0x0026). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003b -> B:14:0x0026). Please submit an issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ResourceBundle m3062a(java.lang.Class<?> r5, java.lang.String r6, boolean r7, java.util.Locale r8) throws java.util.MissingResourceException {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r0 = r0.getContextClassLoader()
            r1 = 0
            r2 = r0
            r0 = r1
            r3 = r0
        Lc:
            if (r0 != 0) goto L24
            if (r2 == 0) goto L24
            java.util.ResourceBundle r0 = java.util.ResourceBundle.getBundle(r6, r8, r2)     // Catch: java.util.MissingResourceException -> L15
            goto L19
        L15:
            r4 = move-exception
            if (r3 != 0) goto L19
            r3 = r4
        L19:
            if (r0 != 0) goto L22
            if (r7 == 0) goto L22
            java.lang.ClassLoader r2 = r2.getParent()
            goto Lc
        L22:
            r2 = r1
            goto Lc
        L24:
            if (r5 != 0) goto L28
        L26:
            r5 = r1
            goto L2c
        L28:
            java.lang.ClassLoader r5 = r5.getClassLoader()
        L2c:
            if (r0 != 0) goto L42
            if (r5 == 0) goto L42
            java.util.ResourceBundle r0 = java.util.ResourceBundle.getBundle(r6, r8, r5)     // Catch: java.util.MissingResourceException -> L35
            goto L39
        L35:
            r2 = move-exception
            if (r3 != 0) goto L39
            r3 = r2
        L39:
            if (r0 != 0) goto L26
            if (r7 == 0) goto L26
            java.lang.ClassLoader r5 = r5.getParent()
            goto L2c
        L42:
            if (r0 != 0) goto L4d
            java.util.ResourceBundle r0 = java.util.ResourceBundle.getBundle(r6, r8)     // Catch: java.util.MissingResourceException -> L49
            goto L4d
        L49:
            r5 = move-exception
            if (r3 != 0) goto L4d
            r3 = r5
        L4d:
            if (r0 == 0) goto L50
            return r0
        L50:
            goto L52
        L51:
            throw r3
        L52:
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.C20958m.m3062a(java.lang.Class, java.lang.String, boolean, java.util.Locale):java.util.ResourceBundle");
    }

    /* renamed from: a */
    public static String m3061a(ClassLoader classLoader) throws Exception {
        StringBuilder sb = new StringBuilder();
        while (classLoader != null && (classLoader instanceof URLClassLoader)) {
            URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
            if (uRLs != null) {
                for (URL url : uRLs) {
                    File e = AbstractC20925e.m3353a(url).mo3323e();
                    if (e != null && e.exists()) {
                        if (sb.length() > 0) {
                            sb.append(File.pathSeparatorChar);
                        }
                        sb.append(e.getAbsolutePath());
                    }
                }
            }
            classLoader = classLoader.getParent();
        }
        return sb.toString();
    }
}
