package org.bouncycastle.jce;

import java.util.Enumeration;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;

public class ECGOST3410NamedCurveTable {
    public static Enumeration getNames() {
        return ECGOST3410NamedCurves.getNames();
    }

    public static org.bouncycastle.jce.spec.ECNamedCurveParameterSpec getParameterSpec(java.lang.String r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getByNameX9(r9);
        r1 = 0;
        if (r0 != 0) goto L_0x0012;
    L_0x0007:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IllegalArgumentException -> 0x0011 }
        r0.<init>(r9);	 Catch:{ IllegalArgumentException -> 0x0011 }
        r0 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getByOIDX9(r0);	 Catch:{ IllegalArgumentException -> 0x0011 }
        goto L_0x0012;
    L_0x0011:
        return r1;
    L_0x0012:
        if (r0 != 0) goto L_0x0015;
    L_0x0014:
        return r1;
    L_0x0015:
        r1 = new org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
        r4 = r0.getCurve();
        r5 = r0.getG();
        r6 = r0.getN();
        r7 = r0.getH();
        r8 = r0.getSeed();
        r2 = r1;
        r3 = r9;
        r2.<init>(r3, r4, r5, r6, r7, r8);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.ECGOST3410NamedCurveTable.getParameterSpec(java.lang.String):org.bouncycastle.jce.spec.ECNamedCurveParameterSpec");
    }
}
