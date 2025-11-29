package org.bouncycastle.jcajce.provider.asymmetric.util;

public class KeyUtil {
    public static byte[] getEncodedPrivateKeyInfo(org.bouncycastle.asn1.pkcs.PrivateKeyInfo r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "DER";	 Catch:{ Exception -> 0x0007 }
        r1 = r1.getEncoded(r0);	 Catch:{ Exception -> 0x0007 }
        return r1;
    L_0x0007:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedPrivateKeyInfo(org.bouncycastle.asn1.pkcs.PrivateKeyInfo):byte[]");
    }

    public static byte[] getEncodedPrivateKeyInfo(org.bouncycastle.asn1.x509.AlgorithmIdentifier r1, org.bouncycastle.asn1.ASN1Encodable r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ Exception -> 0x000e }
        r2 = r2.toASN1Primitive();	 Catch:{ Exception -> 0x000e }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x000e }
        r1 = getEncodedPrivateKeyInfo(r0);	 Catch:{ Exception -> 0x000e }
        return r1;
    L_0x000e:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedPrivateKeyInfo(org.bouncycastle.asn1.x509.AlgorithmIdentifier, org.bouncycastle.asn1.ASN1Encodable):byte[]");
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(org.bouncycastle.asn1.x509.AlgorithmIdentifier r1, org.bouncycastle.asn1.ASN1Encodable r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ Exception -> 0x000a }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x000a }
        r1 = getEncodedSubjectPublicKeyInfo(r0);	 Catch:{ Exception -> 0x000a }
        return r1;
    L_0x000a:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(org.bouncycastle.asn1.x509.AlgorithmIdentifier, org.bouncycastle.asn1.ASN1Encodable):byte[]");
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(org.bouncycastle.asn1.x509.AlgorithmIdentifier r1, byte[] r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ Exception -> 0x000a }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x000a }
        r1 = getEncodedSubjectPublicKeyInfo(r0);	 Catch:{ Exception -> 0x000a }
        return r1;
    L_0x000a:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(org.bouncycastle.asn1.x509.AlgorithmIdentifier, byte[]):byte[]");
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "DER";	 Catch:{ Exception -> 0x0007 }
        r1 = r1.getEncoded(r0);	 Catch:{ Exception -> 0x0007 }
        return r1;
    L_0x0007:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):byte[]");
    }
}
