package org.bouncycastle.jcajce.util;

public class AlgorithmParametersUtils {
    private AlgorithmParametersUtils() {
    }

    public static org.bouncycastle.asn1.ASN1Encodable extractParameters(java.security.AlgorithmParameters r1) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "ASN.1";	 Catch:{ Exception -> 0x000b }
        r0 = r1.getEncoded(r0);	 Catch:{ Exception -> 0x000b }
        r1 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0);	 Catch:{ Exception -> 0x000b }
        goto L_0x0013;
    L_0x000b:
        r1 = r1.getEncoded();
        r1 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r1);
    L_0x0013:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.util.AlgorithmParametersUtils.extractParameters(java.security.AlgorithmParameters):org.bouncycastle.asn1.ASN1Encodable");
    }

    public static void loadParameters(java.security.AlgorithmParameters r2, org.bouncycastle.asn1.ASN1Encodable r3) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3.toASN1Primitive();	 Catch:{ Exception -> 0x000e }
        r0 = r0.getEncoded();	 Catch:{ Exception -> 0x000e }
        r1 = "ASN.1";	 Catch:{ Exception -> 0x000e }
        r2.init(r0, r1);	 Catch:{ Exception -> 0x000e }
        goto L_0x0019;
    L_0x000e:
        r3 = r3.toASN1Primitive();
        r3 = r3.getEncoded();
        r2.init(r3);
    L_0x0019:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.util.AlgorithmParametersUtils.loadParameters(java.security.AlgorithmParameters, org.bouncycastle.asn1.ASN1Encodable):void");
    }
}
