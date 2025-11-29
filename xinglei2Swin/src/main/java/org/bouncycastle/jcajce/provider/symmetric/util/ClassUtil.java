package org.bouncycastle.jcajce.provider.symmetric.util;

public class ClassUtil {
    public static java.lang.Class loadClass(java.lang.Class r0, final java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r0.getClassLoader();	 Catch:{ ClassNotFoundException -> 0x0017 }
        if (r0 == 0) goto L_0x000b;	 Catch:{ ClassNotFoundException -> 0x0017 }
    L_0x0006:
        r0 = r0.loadClass(r1);	 Catch:{ ClassNotFoundException -> 0x0017 }
        return r0;	 Catch:{ ClassNotFoundException -> 0x0017 }
    L_0x000b:
        r0 = new org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil$1;	 Catch:{ ClassNotFoundException -> 0x0017 }
        r0.<init>(r1);	 Catch:{ ClassNotFoundException -> 0x0017 }
        r0 = java.security.AccessController.doPrivileged(r0);	 Catch:{ ClassNotFoundException -> 0x0017 }
        r0 = (java.lang.Class) r0;	 Catch:{ ClassNotFoundException -> 0x0017 }
        return r0;
    L_0x0017:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil.loadClass(java.lang.Class, java.lang.String):java.lang.Class");
    }
}
