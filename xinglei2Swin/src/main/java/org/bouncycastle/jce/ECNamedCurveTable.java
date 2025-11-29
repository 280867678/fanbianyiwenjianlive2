package org.bouncycastle.jce;

import java.util.Enumeration;

public class ECNamedCurveTable {
    public static Enumeration getNames() {
        return org.bouncycastle.asn1.x9.ECNamedCurveTable.getNames();
    }

    public static org.bouncycastle.jce.spec.ECNamedCurveParameterSpec getParameterSpec(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.bouncycastle.jce.ECNamedCurveTable.getParameterSpec(java.lang.String):org.bouncycastle.jce.spec.ECNamedCurveParameterSpec
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = org.bouncycastle.crypto.ec.CustomNamedCurves.getByName(r8);
        if (r0 != 0) goto L_0x0024;
        r1 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r1.<init>(r8);
        r0 = org.bouncycastle.crypto.ec.CustomNamedCurves.getByOID(r1);
        goto L_0x0011;
        if (r0 != 0) goto L_0x0024;
        r0 = org.bouncycastle.asn1.x9.ECNamedCurveTable.getByName(r8);
        if (r0 != 0) goto L_0x0024;
        r1 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r1.<init>(r8);
        r0 = org.bouncycastle.asn1.x9.ECNamedCurveTable.getByOID(r1);
        goto L_0x0024;
        if (r0 != 0) goto L_0x0028;
        r8 = 0;
        return r8;
        r7 = new org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
        r2 = r0.getCurve();
        r3 = r0.getG();
        r4 = r0.getN();
        r5 = r0.getH();
        r6 = r0.getSeed();
        r0 = r7;
        r1 = r8;
        r0.<init>(r1, r2, r3, r4, r5, r6);
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.ECNamedCurveTable.getParameterSpec(java.lang.String):org.bouncycastle.jce.spec.ECNamedCurveParameterSpec");
    }
}
