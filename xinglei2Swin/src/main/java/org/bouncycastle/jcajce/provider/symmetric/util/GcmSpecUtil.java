package org.bouncycastle.jcajce.provider.symmetric.util;

import java.lang.reflect.Method;
import java.security.spec.AlgorithmParameterSpec;

public class GcmSpecUtil {
    static final Class gcmSpecClass = ClassUtil.loadClass(GcmSpecUtil.class, "javax.crypto.spec.GCMParameterSpec");
    static final Method iv;
    static final Method tLen;

    static {
        Method extractMethod;
        if (gcmSpecClass != null) {
            tLen = extractMethod("getTLen");
            extractMethod = extractMethod("getIV");
        } else {
            extractMethod = null;
            tLen = null;
        }
        iv = extractMethod;
    }

    static org.bouncycastle.crypto.params.AEADParameters extractAeadParameters(final org.bouncycastle.crypto.params.KeyParameter r1, final java.security.spec.AlgorithmParameterSpec r2) throws java.security.InvalidAlgorithmParameterException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil$2;	 Catch:{ Exception -> 0x000c }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x000c }
        r1 = java.security.AccessController.doPrivileged(r0);	 Catch:{ Exception -> 0x000c }
        r1 = (org.bouncycastle.crypto.params.AEADParameters) r1;	 Catch:{ Exception -> 0x000c }
        return r1;
    L_0x000c:
        r1 = new java.security.InvalidAlgorithmParameterException;
        r2 = "Cannot process GCMParameterSpec.";
        r1.<init>(r2);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.extractAeadParameters(org.bouncycastle.crypto.params.KeyParameter, java.security.spec.AlgorithmParameterSpec):org.bouncycastle.crypto.params.AEADParameters");
    }

    public static org.bouncycastle.asn1.cms.GCMParameters extractGcmParameters(final java.security.spec.AlgorithmParameterSpec r1) throws java.security.spec.InvalidParameterSpecException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil$3;	 Catch:{ Exception -> 0x000c }
        r0.<init>(r1);	 Catch:{ Exception -> 0x000c }
        r1 = java.security.AccessController.doPrivileged(r0);	 Catch:{ Exception -> 0x000c }
        r1 = (org.bouncycastle.asn1.cms.GCMParameters) r1;	 Catch:{ Exception -> 0x000c }
        return r1;
    L_0x000c:
        r1 = new java.security.spec.InvalidParameterSpecException;
        r0 = "Cannot process GCMParameterSpec";
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.extractGcmParameters(java.security.spec.AlgorithmParameterSpec):org.bouncycastle.asn1.cms.GCMParameters");
    }

    public static java.security.spec.AlgorithmParameterSpec extractGcmSpec(org.bouncycastle.asn1.ASN1Primitive r6) throws java.security.spec.InvalidParameterSpecException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = org.bouncycastle.asn1.cms.GCMParameters.getInstance(r6);	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r0 = gcmSpecClass;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r1 = 2;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r2 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r3 = java.lang.Integer.TYPE;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r4 = 0;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r2[r4] = r3;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r3 = byte[].class;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r5 = 1;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r2[r5] = r3;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r0 = r0.getConstructor(r2);	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r1 = new java.lang.Object[r1];	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r2 = r6.getIcvLen();	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r2 = r2 * 8;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r2 = org.bouncycastle.util.Integers.valueOf(r2);	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r1[r4] = r2;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r6 = r6.getNonce();	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r1[r5] = r6;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r6 = r0.newInstance(r1);	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        r6 = (java.security.spec.AlgorithmParameterSpec) r6;	 Catch:{ NoSuchMethodException -> 0x004e, Exception -> 0x0032 }
        return r6;
    L_0x0032:
        r6 = move-exception;
        r0 = new java.security.spec.InvalidParameterSpecException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Construction failed: ";
        r1.append(r2);
        r6 = r6.getMessage();
        r1.append(r6);
        r6 = r1.toString();
        r0.<init>(r6);
        throw r0;
    L_0x004e:
        r6 = new java.security.spec.InvalidParameterSpecException;
        r0 = "No constructor found!";
        r6.<init>(r0);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.extractGcmSpec(org.bouncycastle.asn1.ASN1Primitive):java.security.spec.AlgorithmParameterSpec");
    }

    private static java.lang.reflect.Method extractMethod(final java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil$1;	 Catch:{ PrivilegedActionException -> 0x000c }
        r0.<init>(r1);	 Catch:{ PrivilegedActionException -> 0x000c }
        r1 = java.security.AccessController.doPrivileged(r0);	 Catch:{ PrivilegedActionException -> 0x000c }
        r1 = (java.lang.reflect.Method) r1;	 Catch:{ PrivilegedActionException -> 0x000c }
        return r1;
    L_0x000c:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.symmetric.util.GcmSpecUtil.extractMethod(java.lang.String):java.lang.reflect.Method");
    }

    public static boolean gcmSpecExists() {
        return gcmSpecClass != null;
    }

    public static boolean isGcmSpec(Class cls) {
        return gcmSpecClass == cls;
    }

    public static boolean isGcmSpec(AlgorithmParameterSpec algorithmParameterSpec) {
        Class cls = gcmSpecClass;
        return cls != null && cls.isInstance(algorithmParameterSpec);
    }
}
