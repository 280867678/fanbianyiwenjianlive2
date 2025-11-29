package org.bouncycastle.jcajce.util;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;

public class JcaJceUtils {
    private JcaJceUtils() {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.util.JcaJceUtils.extractParameters(java.security.AlgorithmParameters):org.bouncycastle.asn1.ASN1Encodable");
    }

    public static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return PKCSObjectIdentifiers.md5.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "MD5" : OIWObjectIdentifiers.idSHA1.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "SHA1" : NISTObjectIdentifiers.id_sha224.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "SHA224" : NISTObjectIdentifiers.id_sha256.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "SHA256" : NISTObjectIdentifiers.id_sha384.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "SHA384" : NISTObjectIdentifiers.id_sha512.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "SHA512" : TeleTrusTObjectIdentifiers.ripemd128.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "RIPEMD128" : TeleTrusTObjectIdentifiers.ripemd160.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "RIPEMD160" : TeleTrusTObjectIdentifiers.ripemd256.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "RIPEMD256" : CryptoProObjectIdentifiers.gostR3411.equals((ASN1Primitive) aSN1ObjectIdentifier) ? "GOST3411" : aSN1ObjectIdentifier.getId();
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.util.JcaJceUtils.loadParameters(java.security.AlgorithmParameters, org.bouncycastle.asn1.ASN1Encodable):void");
    }
}
