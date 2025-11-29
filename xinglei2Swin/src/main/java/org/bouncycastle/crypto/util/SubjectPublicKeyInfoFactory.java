package org.bouncycastle.crypto.util;

import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;

public class SubjectPublicKeyInfoFactory {
    private static Set cryptoProOids = new HashSet(5);

    static {
        cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_A);
        cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_B);
        cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_C);
        cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_XchA);
        cryptoProOids.add(CryptoProObjectIdentifiers.gostR3410_2001_CryptoPro_XchB);
    }

    private SubjectPublicKeyInfoFactory() {
    }

    public static org.bouncycastle.asn1.x509.SubjectPublicKeyInfo createSubjectPublicKeyInfo(org.bouncycastle.crypto.params.AsymmetricKeyParameter r9) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r9 instanceof org.bouncycastle.crypto.params.RSAKeyParameters;
        if (r0 == 0) goto L_0x0022;
    L_0x0004:
        r9 = (org.bouncycastle.crypto.params.RSAKeyParameters) r9;
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r2 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.rsaEncryption;
        r3 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r1.<init>(r2, r3);
        r2 = new org.bouncycastle.asn1.pkcs.RSAPublicKey;
        r3 = r9.getModulus();
        r9 = r9.getExponent();
        r2.<init>(r3, r9);
        r0.<init>(r1, r2);
        return r0;
    L_0x0022:
        r0 = r9 instanceof org.bouncycastle.crypto.params.DSAPublicKeyParameters;
        r1 = 0;
        if (r0 == 0) goto L_0x0056;
    L_0x0027:
        r9 = (org.bouncycastle.crypto.params.DSAPublicKeyParameters) r9;
        r0 = r9.getParameters();
        if (r0 == 0) goto L_0x0040;
    L_0x002f:
        r1 = new org.bouncycastle.asn1.x509.DSAParameter;
        r2 = r0.getP();
        r3 = r0.getQ();
        r0 = r0.getG();
        r1.<init>(r2, r3, r0);
    L_0x0040:
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r3 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.id_dsa;
        r2.<init>(r3, r1);
        r1 = new org.bouncycastle.asn1.ASN1Integer;
        r9 = r9.getY();
        r1.<init>(r9);
        r0.<init>(r2, r1);
        return r0;
    L_0x0056:
        r0 = r9 instanceof org.bouncycastle.crypto.params.ECPublicKeyParameters;
        if (r0 == 0) goto L_0x0128;
    L_0x005a:
        r9 = (org.bouncycastle.crypto.params.ECPublicKeyParameters) r9;
        r0 = r9.getParameters();
        r2 = 0;
        if (r0 != 0) goto L_0x006c;
    L_0x0063:
        r0 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r0.<init>(r1);
        goto L_0x0113;
    L_0x006c:
        r3 = r0 instanceof org.bouncycastle.crypto.params.ECGOST3410Parameters;
        if (r3 == 0) goto L_0x00de;
    L_0x0070:
        r0 = (org.bouncycastle.crypto.params.ECGOST3410Parameters) r0;
        r3 = r9.getQ();
        r3 = r3.getAffineXCoord();
        r3 = r3.toBigInteger();
        r9 = r9.getQ();
        r9 = r9.getAffineYCoord();
        r9 = r9.toBigInteger();
        r4 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
        r5 = r0.getPublicKeyParamSet();
        r6 = r0.getDigestParamSet();
        r4.<init>(r5, r6);
        r5 = cryptoProOids;
        r0 = r0.getPublicKeyParamSet();
        r0 = r5.contains(r0);
        r5 = 32;
        r6 = 64;
        if (r0 == 0) goto L_0x00aa;
    L_0x00a7:
        r0 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_2001;
        goto L_0x00c3;
    L_0x00aa:
        r0 = r3.bitLength();
        r7 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r0 <= r7) goto L_0x00b4;
    L_0x00b2:
        r0 = 1;
        goto L_0x00b5;
    L_0x00b4:
        r0 = 0;
    L_0x00b5:
        if (r0 == 0) goto L_0x00c1;
    L_0x00b7:
        r0 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r5 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512;
        r0 = r5;
        r5 = 64;
        r6 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        goto L_0x00c3;
    L_0x00c1:
        r0 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256;
    L_0x00c3:
        r7 = new byte[r6];
        r6 = r6 / 2;
        extractBytes(r7, r6, r2, r3);
        extractBytes(r7, r6, r5, r9);
        r9 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x00dd }
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00dd }
        r2.<init>(r0, r4);	 Catch:{ IOException -> 0x00dd }
        r0 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x00dd }
        r0.<init>(r7);	 Catch:{ IOException -> 0x00dd }
        r9.<init>(r2, r0);	 Catch:{ IOException -> 0x00dd }
        return r9;
    L_0x00dd:
        return r1;
    L_0x00de:
        r1 = r0 instanceof org.bouncycastle.crypto.params.ECNamedDomainParameters;
        if (r1 == 0) goto L_0x00ef;
    L_0x00e2:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r0 = (org.bouncycastle.crypto.params.ECNamedDomainParameters) r0;
        r0 = r0.getName();
        r1.<init>(r0);
        r0 = r1;
        goto L_0x0113;
    L_0x00ef:
        r1 = new org.bouncycastle.asn1.x9.X9ECParameters;
        r4 = r0.getCurve();
        r5 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r3 = r0.getG();
        r5.<init>(r3, r2);
        r6 = r0.getN();
        r7 = r0.getH();
        r8 = r0.getSeed();
        r3 = r1;
        r3.<init>(r4, r5, r6, r7, r8);
        r0 = new org.bouncycastle.asn1.x9.X962Parameters;
        r0.<init>(r1);
    L_0x0113:
        r9 = r9.getQ();
        r9 = r9.getEncoded(r2);
        r1 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r3 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.id_ecPublicKey;
        r2.<init>(r3, r0);
        r1.<init>(r2, r9);
        return r1;
    L_0x0128:
        r0 = r9 instanceof org.bouncycastle.crypto.params.X448PublicKeyParameters;
        if (r0 == 0) goto L_0x013f;
    L_0x012c:
        r9 = (org.bouncycastle.crypto.params.X448PublicKeyParameters) r9;
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r2 = org.bouncycastle.asn1.edec.EdECObjectIdentifiers.id_X448;
        r1.<init>(r2);
        r9 = r9.getEncoded();
        r0.<init>(r1, r9);
        return r0;
    L_0x013f:
        r0 = r9 instanceof org.bouncycastle.crypto.params.X25519PublicKeyParameters;
        if (r0 == 0) goto L_0x0156;
    L_0x0143:
        r9 = (org.bouncycastle.crypto.params.X25519PublicKeyParameters) r9;
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r2 = org.bouncycastle.asn1.edec.EdECObjectIdentifiers.id_X25519;
        r1.<init>(r2);
        r9 = r9.getEncoded();
        r0.<init>(r1, r9);
        return r0;
    L_0x0156:
        r0 = r9 instanceof org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
        if (r0 == 0) goto L_0x016d;
    L_0x015a:
        r9 = (org.bouncycastle.crypto.params.Ed448PublicKeyParameters) r9;
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r2 = org.bouncycastle.asn1.edec.EdECObjectIdentifiers.id_Ed448;
        r1.<init>(r2);
        r9 = r9.getEncoded();
        r0.<init>(r1, r9);
        return r0;
    L_0x016d:
        r0 = r9 instanceof org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
        if (r0 == 0) goto L_0x0184;
    L_0x0171:
        r9 = (org.bouncycastle.crypto.params.Ed25519PublicKeyParameters) r9;
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r2 = org.bouncycastle.asn1.edec.EdECObjectIdentifiers.id_Ed25519;
        r1.<init>(r2);
        r9 = r9.getEncoded();
        r0.<init>(r1, r9);
        return r0;
    L_0x0184:
        r9 = new java.io.IOException;
        r0 = "key parameters not recognized";
        r9.<init>(r0);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.SubjectPublicKeyInfoFactory.createSubjectPublicKeyInfo(org.bouncycastle.crypto.params.AsymmetricKeyParameter):org.bouncycastle.asn1.x509.SubjectPublicKeyInfo");
    }

    private static void extractBytes(byte[] bArr, int i, int i2, BigInteger bigInteger) {
        Object toByteArray = bigInteger.toByteArray();
        int i3 = 0;
        if (toByteArray.length < i) {
            Object obj = new byte[i];
            System.arraycopy(toByteArray, 0, obj, obj.length - toByteArray.length, toByteArray.length);
            toByteArray = obj;
        }
        while (i3 != i) {
            bArr[i2 + i3] = toByteArray[(toByteArray.length - 1) - i3];
            i3++;
        }
    }
}
