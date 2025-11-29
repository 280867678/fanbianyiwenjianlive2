package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.edec.EdECObjectIdentifiers;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RSAPublicKey;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.ua.UAObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.asn1.x9.DHPublicKey;
import org.bouncycastle.asn1.x9.DomainParameters;
import org.bouncycastle.asn1.x9.ValidationParams;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;
import org.bouncycastle.crypto.params.DHValidationParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.params.Ed448PublicKeyParameters;
import org.bouncycastle.crypto.params.ElGamalParameters;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.X25519PublicKeyParameters;
import org.bouncycastle.crypto.params.X448PublicKeyParameters;

public class PublicKeyFactory {
    private static Map converters = new HashMap();

    private static abstract class SubjectPublicKeyInfoConverter {
        private SubjectPublicKeyInfoConverter() {
        }

        abstract AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException;
    }

    private static class DHAgreementConverter extends SubjectPublicKeyInfoConverter {
        private DHAgreementConverter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException {
            DHParameter instance = DHParameter.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            ASN1Integer aSN1Integer = (ASN1Integer) subjectPublicKeyInfo.parsePublicKey();
            BigInteger l = instance.getL();
            return new DHPublicKeyParameters(aSN1Integer.getValue(), new DHParameters(instance.getP(), instance.getG(), null, l == null ? 0 : l.intValue()));
        }
    }

    private static class DHPublicNumberConverter extends SubjectPublicKeyInfoConverter {
        private DHPublicNumberConverter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException {
            BigInteger y = DHPublicKey.getInstance(subjectPublicKeyInfo.parsePublicKey()).getY();
            DomainParameters instance = DomainParameters.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            BigInteger p = instance.getP();
            BigInteger g = instance.getG();
            BigInteger q = instance.getQ();
            DHValidationParameters dHValidationParameters = null;
            BigInteger j = instance.getJ() != null ? instance.getJ() : null;
            ValidationParams validationParams = instance.getValidationParams();
            if (validationParams != null) {
                dHValidationParameters = new DHValidationParameters(validationParams.getSeed(), validationParams.getPgenCounter().intValue());
            }
            return new DHPublicKeyParameters(y, new DHParameters(p, g, q, j, dHValidationParameters));
        }
    }

    private static class DSAConverter extends SubjectPublicKeyInfoConverter {
        private DSAConverter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException {
            DSAParameters dSAParameters;
            ASN1Integer aSN1Integer = (ASN1Integer) subjectPublicKeyInfo.parsePublicKey();
            ASN1Encodable parameters = subjectPublicKeyInfo.getAlgorithm().getParameters();
            if (parameters != null) {
                DSAParameter instance = DSAParameter.getInstance(parameters.toASN1Primitive());
                dSAParameters = new DSAParameters(instance.getP(), instance.getQ(), instance.getG());
            } else {
                dSAParameters = null;
            }
            return new DSAPublicKeyParameters(aSN1Integer.getValue(), dSAParameters);
        }
    }

    private static class DSTUConverter extends SubjectPublicKeyInfoConverter {
        private DSTUConverter() {
            super();
        }

        private void reverseBytes(byte[] bArr) {
            for (int i = 0; i < bArr.length / 2; i++) {
                byte b = bArr[i];
                bArr[i] = bArr[(bArr.length - 1) - i];
                bArr[(bArr.length - 1) - i] = b;
            }
        }

        org.bouncycastle.crypto.params.AsymmetricKeyParameter getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r11, java.lang.Object r12) throws java.io.IOException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r10 = this;
            r12 = r11.getAlgorithm();
            r0 = r12.getAlgorithm();
            r12 = r12.getParameters();
            r12 = org.bouncycastle.asn1.ua.DSTU4145Params.getInstance(r12);
            r11 = r11.parsePublicKey();	 Catch:{ IOException -> 0x009a }
            r11 = (org.bouncycastle.asn1.ASN1OctetString) r11;	 Catch:{ IOException -> 0x009a }
            r11 = r11.getOctets();
            r11 = org.bouncycastle.util.Arrays.clone(r11);
            r1 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145le;
            r1 = r0.equals(r1);
            if (r1 == 0) goto L_0x0029;
        L_0x0026:
            r10.reverseBytes(r11);
        L_0x0029:
            r1 = r12.isNamedCurve();
            if (r1 == 0) goto L_0x0038;
        L_0x002f:
            r12 = r12.getNamedCurve();
            r12 = org.bouncycastle.asn1.ua.DSTU4145NamedCurves.getByOID(r12);
            goto L_0x008c;
        L_0x0038:
            r12 = r12.getECBinary();
            r1 = r12.getB();
            r2 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145le;
            r2 = r0.equals(r2);
            if (r2 == 0) goto L_0x004b;
        L_0x0048:
            r10.reverseBytes(r1);
        L_0x004b:
            r9 = new java.math.BigInteger;
            r2 = 1;
            r9.<init>(r2, r1);
            r1 = r12.getField();
            r2 = new org.bouncycastle.math.ec.ECCurve$F2m;
            r4 = r1.getM();
            r5 = r1.getK1();
            r6 = r1.getK2();
            r7 = r1.getK3();
            r8 = r12.getA();
            r3 = r2;
            r3.<init>(r4, r5, r6, r7, r8, r9);
            r1 = r12.getG();
            r3 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145le;
            r0 = r0.equals(r3);
            if (r0 == 0) goto L_0x007e;
        L_0x007b:
            r10.reverseBytes(r1);
        L_0x007e:
            r0 = org.bouncycastle.asn1.ua.DSTU4145PointEncoder.decodePoint(r2, r1);
            r1 = new org.bouncycastle.crypto.params.ECDomainParameters;
            r12 = r12.getN();
            r1.<init>(r2, r0, r12);
            r12 = r1;
        L_0x008c:
            r0 = r12.getCurve();
            r11 = org.bouncycastle.asn1.ua.DSTU4145PointEncoder.decodePoint(r0, r11);
            r0 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
            r0.<init>(r11, r12);
            return r0;
        L_0x009a:
            r11 = new java.lang.IllegalArgumentException;
            r12 = "error recovering DSTU public key";
            r11.<init>(r12);
            throw r11;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.PublicKeyFactory.DSTUConverter.getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo, java.lang.Object):org.bouncycastle.crypto.params.AsymmetricKeyParameter");
        }
    }

    private static class ECConverter extends SubjectPublicKeyInfoConverter {
        private ECConverter() {
            super();
        }

        org.bouncycastle.crypto.params.AsymmetricKeyParameter getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r5, java.lang.Object r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = r5.getAlgorithm();
            r0 = r0.getParameters();
            r0 = org.bouncycastle.asn1.x9.X962Parameters.getInstance(r0);
            r1 = r0.isNamedCurve();
            if (r1 == 0) goto L_0x0028;
        L_0x0012:
            r6 = r0.getParameters();
            r6 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r6;
            r0 = org.bouncycastle.crypto.ec.CustomNamedCurves.getByOID(r6);
            if (r0 != 0) goto L_0x0022;
        L_0x001e:
            r0 = org.bouncycastle.asn1.x9.ECNamedCurveTable.getByOID(r6);
        L_0x0022:
            r1 = new org.bouncycastle.crypto.params.ECNamedDomainParameters;
            r1.<init>(r6, r0);
            goto L_0x003f;
        L_0x0028:
            r1 = r0.isImplicitlyCA();
            if (r1 == 0) goto L_0x0032;
        L_0x002e:
            r1 = r6;
            r1 = (org.bouncycastle.crypto.params.ECDomainParameters) r1;
            goto L_0x003f;
        L_0x0032:
            r6 = r0.getParameters();
            r6 = org.bouncycastle.asn1.x9.X9ECParameters.getInstance(r6);
            r1 = new org.bouncycastle.crypto.params.ECDomainParameters;
            r1.<init>(r6);
        L_0x003f:
            r5 = r5.getPublicKeyData();
            r5 = r5.getBytes();
            r6 = new org.bouncycastle.asn1.DEROctetString;
            r6.<init>(r5);
            r0 = 0;
            r0 = r5[r0];
            r2 = 4;
            if (r0 != r2) goto L_0x0084;
        L_0x0052:
            r0 = 1;
            r0 = r5[r0];
            r2 = r5.length;
            r3 = 2;
            r2 = r2 - r3;
            if (r0 != r2) goto L_0x0084;
        L_0x005a:
            r0 = r5[r3];
            r2 = 3;
            if (r0 == r3) goto L_0x0063;
        L_0x005f:
            r0 = r5[r3];
            if (r0 != r2) goto L_0x0084;
        L_0x0063:
            r0 = new org.bouncycastle.asn1.x9.X9IntegerConverter;
            r0.<init>();
            r3 = r1.getCurve();
            r0 = r0.getByteLength(r3);
            r3 = r5.length;
            r3 = r3 - r2;
            if (r0 < r3) goto L_0x0084;
        L_0x0074:
            r5 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r5);	 Catch:{ IOException -> 0x007c }
            r6 = r5;	 Catch:{ IOException -> 0x007c }
            r6 = (org.bouncycastle.asn1.ASN1OctetString) r6;	 Catch:{ IOException -> 0x007c }
            goto L_0x0084;
        L_0x007c:
            r5 = new java.lang.IllegalArgumentException;
            r6 = "error recovering public key";
            r5.<init>(r6);
            throw r5;
        L_0x0084:
            r5 = new org.bouncycastle.asn1.x9.X9ECPoint;
            r0 = r1.getCurve();
            r5.<init>(r0, r6);
            r6 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
            r5 = r5.getPoint();
            r6.<init>(r5, r1);
            return r6;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.PublicKeyFactory.ECConverter.getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo, java.lang.Object):org.bouncycastle.crypto.params.AsymmetricKeyParameter");
        }
    }

    private static class Ed25519Converter extends SubjectPublicKeyInfoConverter {
        private Ed25519Converter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) {
            return new Ed25519PublicKeyParameters(PublicKeyFactory.getRawKey(subjectPublicKeyInfo, obj, 32), 0);
        }
    }

    private static class Ed448Converter extends SubjectPublicKeyInfoConverter {
        private Ed448Converter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) {
            return new Ed448PublicKeyParameters(PublicKeyFactory.getRawKey(subjectPublicKeyInfo, obj, 57), 0);
        }
    }

    private static class ElGamalConverter extends SubjectPublicKeyInfoConverter {
        private ElGamalConverter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException {
            ElGamalParameter instance = ElGamalParameter.getInstance(subjectPublicKeyInfo.getAlgorithm().getParameters());
            return new ElGamalPublicKeyParameters(((ASN1Integer) subjectPublicKeyInfo.parsePublicKey()).getValue(), new ElGamalParameters(instance.getP(), instance.getG()));
        }
    }

    private static class GOST3410_2001Converter extends SubjectPublicKeyInfoConverter {
        private GOST3410_2001Converter() {
            super();
        }

        org.bouncycastle.crypto.params.AsymmetricKeyParameter getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r7, java.lang.Object r8) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r8 = r7.getAlgorithm();
            r8 = r8.getParameters();
            r8 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r8);
            r0 = r8.getPublicKeyParamSet();
            r1 = new org.bouncycastle.crypto.params.ECGOST3410Parameters;
            r2 = new org.bouncycastle.crypto.params.ECNamedDomainParameters;
            r3 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getByOIDX9(r0);
            r2.<init>(r0, r3);
            r3 = r8.getDigestParamSet();
            r8 = r8.getEncryptionParamSet();
            r1.<init>(r2, r0, r3, r8);
            r7 = r7.parsePublicKey();	 Catch:{ IOException -> 0x0069 }
            r7 = (org.bouncycastle.asn1.ASN1OctetString) r7;	 Catch:{ IOException -> 0x0069 }
            r8 = 32;
            r0 = 64;
            r7 = r7.getOctets();
            r2 = r7.length;
            if (r2 != r0) goto L_0x0061;
        L_0x0037:
            r2 = 65;
            r2 = new byte[r2];
            r3 = 0;
            r4 = 4;
            r2[r3] = r4;
            r3 = 1;
        L_0x0040:
            if (r3 > r8) goto L_0x0053;
        L_0x0042:
            r4 = 32 - r3;
            r4 = r7[r4];
            r2[r3] = r4;
            r4 = r3 + 32;
            r5 = 64 - r3;
            r5 = r7[r5];
            r2[r4] = r5;
            r3 = r3 + 1;
            goto L_0x0040;
        L_0x0053:
            r7 = r1.getCurve();
            r7 = r7.decodePoint(r2);
            r8 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
            r8.<init>(r7, r1);
            return r8;
        L_0x0061:
            r7 = new java.lang.IllegalArgumentException;
            r8 = "invalid length for GOST3410_2001 public key";
            r7.<init>(r8);
            throw r7;
        L_0x0069:
            r7 = new java.lang.IllegalArgumentException;
            r8 = "error recovering GOST3410_2001 public key";
            r7.<init>(r8);
            goto L_0x0072;
        L_0x0071:
            throw r7;
        L_0x0072:
            goto L_0x0071;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.PublicKeyFactory.GOST3410_2001Converter.getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo, java.lang.Object):org.bouncycastle.crypto.params.AsymmetricKeyParameter");
        }
    }

    private static class GOST3410_2012Converter extends SubjectPublicKeyInfoConverter {
        private GOST3410_2012Converter() {
            super();
        }

        org.bouncycastle.crypto.params.AsymmetricKeyParameter getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r7, java.lang.Object r8) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r6 = this;
            r8 = r7.getAlgorithm();
            r0 = r8.getAlgorithm();
            r8 = r8.getParameters();
            r8 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r8);
            r1 = r8.getPublicKeyParamSet();
            r2 = new org.bouncycastle.crypto.params.ECGOST3410Parameters;
            r3 = new org.bouncycastle.crypto.params.ECNamedDomainParameters;
            r4 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getByOIDX9(r1);
            r3.<init>(r1, r4);
            r4 = r8.getDigestParamSet();
            r8 = r8.getEncryptionParamSet();
            r2.<init>(r3, r1, r4, r8);
            r7 = r7.parsePublicKey();	 Catch:{ IOException -> 0x0077 }
            r7 = (org.bouncycastle.asn1.ASN1OctetString) r7;	 Catch:{ IOException -> 0x0077 }
            r8 = 32;
            r1 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512;
            r0 = r0.equals(r1);
            if (r0 == 0) goto L_0x003c;
        L_0x003a:
            r8 = 64;
        L_0x003c:
            r0 = r8 * 2;
            r7 = r7.getOctets();
            r1 = r7.length;
            if (r1 != r0) goto L_0x006f;
        L_0x0045:
            r1 = r0 + 1;
            r1 = new byte[r1];
            r3 = 0;
            r4 = 4;
            r1[r3] = r4;
            r3 = 1;
        L_0x004e:
            if (r3 > r8) goto L_0x0061;
        L_0x0050:
            r4 = r8 - r3;
            r4 = r7[r4];
            r1[r3] = r4;
            r4 = r3 + r8;
            r5 = r0 - r3;
            r5 = r7[r5];
            r1[r4] = r5;
            r3 = r3 + 1;
            goto L_0x004e;
        L_0x0061:
            r7 = r2.getCurve();
            r7 = r7.decodePoint(r1);
            r8 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
            r8.<init>(r7, r2);
            return r8;
        L_0x006f:
            r7 = new java.lang.IllegalArgumentException;
            r8 = "invalid length for GOST3410_2012 public key";
            r7.<init>(r8);
            throw r7;
        L_0x0077:
            r7 = new java.lang.IllegalArgumentException;
            r8 = "error recovering GOST3410_2012 public key";
            r7.<init>(r8);
            goto L_0x0080;
        L_0x007f:
            throw r7;
        L_0x0080:
            goto L_0x007f;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.crypto.util.PublicKeyFactory.GOST3410_2012Converter.getPublicKeyParameters(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo, java.lang.Object):org.bouncycastle.crypto.params.AsymmetricKeyParameter");
        }
    }

    private static class RSAConverter extends SubjectPublicKeyInfoConverter {
        private RSAConverter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException {
            RSAPublicKey instance = RSAPublicKey.getInstance(subjectPublicKeyInfo.parsePublicKey());
            return new RSAKeyParameters(false, instance.getModulus(), instance.getPublicExponent());
        }
    }

    private static class X25519Converter extends SubjectPublicKeyInfoConverter {
        private X25519Converter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) {
            return new X25519PublicKeyParameters(PublicKeyFactory.getRawKey(subjectPublicKeyInfo, obj, 32), 0);
        }
    }

    private static class X448Converter extends SubjectPublicKeyInfoConverter {
        private X448Converter() {
            super();
        }

        AsymmetricKeyParameter getPublicKeyParameters(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) {
            return new X448PublicKeyParameters(PublicKeyFactory.getRawKey(subjectPublicKeyInfo, obj, 56), 0);
        }
    }

    static {
        converters.put(PKCSObjectIdentifiers.rsaEncryption, new RSAConverter());
        converters.put(PKCSObjectIdentifiers.id_RSASSA_PSS, new RSAConverter());
        converters.put(X509ObjectIdentifiers.id_ea_rsa, new RSAConverter());
        converters.put(X9ObjectIdentifiers.dhpublicnumber, new DHPublicNumberConverter());
        converters.put(PKCSObjectIdentifiers.dhKeyAgreement, new DHAgreementConverter());
        converters.put(X9ObjectIdentifiers.id_dsa, new DSAConverter());
        converters.put(OIWObjectIdentifiers.dsaWithSHA1, new DSAConverter());
        converters.put(OIWObjectIdentifiers.elGamalAlgorithm, new ElGamalConverter());
        converters.put(X9ObjectIdentifiers.id_ecPublicKey, new ECConverter());
        converters.put(CryptoProObjectIdentifiers.gostR3410_2001, new GOST3410_2001Converter());
        converters.put(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256, new GOST3410_2012Converter());
        converters.put(RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512, new GOST3410_2012Converter());
        converters.put(UAObjectIdentifiers.dstu4145be, new DSTUConverter());
        converters.put(UAObjectIdentifiers.dstu4145le, new DSTUConverter());
        converters.put(EdECObjectIdentifiers.id_X25519, new X25519Converter());
        converters.put(EdECObjectIdentifiers.id_X448, new X448Converter());
        converters.put(EdECObjectIdentifiers.id_Ed25519, new Ed25519Converter());
        converters.put(EdECObjectIdentifiers.id_Ed448, new Ed448Converter());
    }

    public static AsymmetricKeyParameter createKey(InputStream inputStream) throws IOException {
        return createKey(SubjectPublicKeyInfo.getInstance(new ASN1InputStream(inputStream).readObject()));
    }

    public static AsymmetricKeyParameter createKey(SubjectPublicKeyInfo subjectPublicKeyInfo) throws IOException {
        return createKey(subjectPublicKeyInfo, null);
    }

    public static AsymmetricKeyParameter createKey(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj) throws IOException {
        AlgorithmIdentifier algorithm = subjectPublicKeyInfo.getAlgorithm();
        SubjectPublicKeyInfoConverter subjectPublicKeyInfoConverter = (SubjectPublicKeyInfoConverter) converters.get(algorithm.getAlgorithm());
        if (subjectPublicKeyInfoConverter != null) {
            return subjectPublicKeyInfoConverter.getPublicKeyParameters(subjectPublicKeyInfo, obj);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("algorithm identifier in public key not recognised: ");
        stringBuilder.append(algorithm.getAlgorithm());
        throw new IOException(stringBuilder.toString());
    }

    public static AsymmetricKeyParameter createKey(byte[] bArr) throws IOException {
        return createKey(SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(bArr)));
    }

    private static byte[] getRawKey(SubjectPublicKeyInfo subjectPublicKeyInfo, Object obj, int i) {
        byte[] octets = subjectPublicKeyInfo.getPublicKeyData().getOctets();
        if (i == octets.length) {
            return octets;
        }
        throw new RuntimeException("public key encoding has incorrect length");
    }
}
