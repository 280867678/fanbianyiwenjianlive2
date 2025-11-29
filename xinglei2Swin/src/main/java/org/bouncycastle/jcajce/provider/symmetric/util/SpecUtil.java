package org.bouncycastle.jcajce.provider.symmetric.util;

class SpecUtil {
    SpecUtil() {
    }

    static java.security.spec.AlgorithmParameterSpec extractSpec(java.security.AlgorithmParameters r2, java.lang.Class[] r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.security.spec.AlgorithmParameterSpec.class;	 Catch:{ Exception -> 0x0007 }
        r2 = r2.getParameterSpec(r0);	 Catch:{ Exception -> 0x0007 }
        return r2;
    L_0x0007:
        r0 = 0;
    L_0x0008:
        r1 = r3.length;
        if (r0 == r1) goto L_0x001a;
    L_0x000b:
        r1 = r3[r0];
        if (r1 != 0) goto L_0x0010;
    L_0x000f:
        goto L_0x0017;
    L_0x0010:
        r1 = r3[r0];	 Catch:{ Exception -> 0x0017 }
        r2 = r2.getParameterSpec(r1);	 Catch:{ Exception -> 0x0017 }
        return r2;
    L_0x0017:
        r0 = r0 + 1;
        goto L_0x0008;
    L_0x001a:
        r2 = 0;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.SpecUtil.extractSpec(java.security.AlgorithmParameters, java.lang.Class[]):java.security.spec.AlgorithmParameterSpec");
    }
}
