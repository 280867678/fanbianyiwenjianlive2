package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ua.DSTU4145Params;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.math.ec.ECPoint;

public class BCDSTU4145PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, ECPointEncoder {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm = "DSTU4145";
    private transient DSTU4145Params dstuParams;
    private transient ECPublicKeyParameters ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCDSTU4145PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters) {
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        this.ecSpec = null;
    }

    public BCDSTU4145PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCDSTU4145PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.ecSpec = eCParameterSpec == null ? createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters) : EC5Util.convertSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), eCParameterSpec);
        this.ecPublicKey = eCPublicKeyParameters;
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.ecSpec = eCPublicKeySpec.getParams();
        this.ecPublicKey = new ECPublicKeyParameters(EC5Util.convertPoint(this.ecSpec, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(null, this.ecSpec));
    }

    BCDSTU4145PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        populateFromPubKeyInfo(subjectPublicKeyInfo);
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        this.ecPublicKey = bCDSTU4145PublicKey.ecPublicKey;
        this.ecSpec = bCDSTU4145PublicKey.ecSpec;
        this.withCompression = bCDSTU4145PublicKey.withCompression;
        this.dstuParams = bCDSTU4145PublicKey.dstuParams;
    }

    public BCDSTU4145PublicKey(org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec, ProviderConfiguration providerConfiguration) {
        if (eCPublicKeySpec.getParams() != null) {
            EllipticCurve convertCurve = EC5Util.convertCurve(eCPublicKeySpec.getParams().getCurve(), eCPublicKeySpec.getParams().getSeed());
            this.ecPublicKey = new ECPublicKeyParameters(eCPublicKeySpec.getQ(), ECUtil.getDomainParameters(providerConfiguration, eCPublicKeySpec.getParams()));
            this.ecSpec = EC5Util.convertSpec(convertCurve, eCPublicKeySpec.getParams());
            return;
        }
        this.ecPublicKey = new ECPublicKeyParameters(providerConfiguration.getEcImplicitlyCa().getCurve().createPoint(eCPublicKeySpec.getQ().getAffineXCoord().toBigInteger(), eCPublicKeySpec.getQ().getAffineYCoord().toBigInteger()), EC5Util.getDomainParameters(providerConfiguration, null));
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, ECDomainParameters eCDomainParameters) {
        return new ECParameterSpec(ellipticCurve, EC5Util.convertPoint(eCDomainParameters.getG()), eCDomainParameters.getN(), eCDomainParameters.getH().intValue());
    }

    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r15) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r14 = this;
        r0 = r15.getPublicKeyData();
        r1 = "DSTU4145";
        r14.algorithm = r1;
        r0 = r0.getBytes();	 Catch:{ IOException -> 0x0166 }
        r0 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0);	 Catch:{ IOException -> 0x0166 }
        r0 = (org.bouncycastle.asn1.ASN1OctetString) r0;	 Catch:{ IOException -> 0x0166 }
        r0 = r0.getOctets();
        r1 = r15.getAlgorithm();
        r1 = r1.getAlgorithm();
        r2 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145le;
        r1 = r1.equals(r2);
        if (r1 == 0) goto L_0x0029;
    L_0x0026:
        r14.reverseBytes(r0);
    L_0x0029:
        r1 = r15.getAlgorithm();
        r1 = r1.getParameters();
        r1 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r1);
        r2 = 0;
        r2 = r1.getObjectAt(r2);
        r2 = r2 instanceof org.bouncycastle.asn1.ASN1Integer;
        r3 = 0;
        if (r2 == 0) goto L_0x0062;
    L_0x003f:
        r15 = org.bouncycastle.asn1.x9.X9ECParameters.getInstance(r1);
        r1 = new org.bouncycastle.jce.spec.ECParameterSpec;
        r5 = r15.getCurve();
        r6 = r15.getG();
        r7 = r15.getN();
        r8 = r15.getH();
        r9 = r15.getSeed();
        r4 = r1;
        r4.<init>(r5, r6, r7, r8, r9);
        r13 = r1;
        r1 = r15;
        r15 = r13;
        goto L_0x0101;
    L_0x0062:
        r1 = org.bouncycastle.asn1.ua.DSTU4145Params.getInstance(r1);
        r14.dstuParams = r1;
        r1 = r14.dstuParams;
        r1 = r1.isNamedCurve();
        if (r1 == 0) goto L_0x009b;
    L_0x0070:
        r15 = r14.dstuParams;
        r15 = r15.getNamedCurve();
        r1 = org.bouncycastle.asn1.ua.DSTU4145NamedCurves.getByOID(r15);
        r2 = new org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
        r5 = r15.getId();
        r6 = r1.getCurve();
        r7 = r1.getG();
        r8 = r1.getN();
        r9 = r1.getH();
        r10 = r1.getSeed();
        r4 = r2;
        r4.<init>(r5, r6, r7, r8, r9, r10);
        r15 = r2;
    L_0x0099:
        r1 = r3;
        goto L_0x0101;
    L_0x009b:
        r1 = r14.dstuParams;
        r1 = r1.getECBinary();
        r2 = r1.getB();
        r4 = r15.getAlgorithm();
        r4 = r4.getAlgorithm();
        r5 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145le;
        r4 = r4.equals(r5);
        if (r4 == 0) goto L_0x00b8;
    L_0x00b5:
        r14.reverseBytes(r2);
    L_0x00b8:
        r4 = r1.getField();
        r12 = new org.bouncycastle.math.ec.ECCurve$F2m;
        r6 = r4.getM();
        r7 = r4.getK1();
        r8 = r4.getK2();
        r9 = r4.getK3();
        r10 = r1.getA();
        r11 = new java.math.BigInteger;
        r4 = 1;
        r11.<init>(r4, r2);
        r5 = r12;
        r5.<init>(r6, r7, r8, r9, r10, r11);
        r2 = r1.getG();
        r15 = r15.getAlgorithm();
        r15 = r15.getAlgorithm();
        r4 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145le;
        r15 = r15.equals(r4);
        if (r15 == 0) goto L_0x00f3;
    L_0x00f0:
        r14.reverseBytes(r2);
    L_0x00f3:
        r15 = new org.bouncycastle.jce.spec.ECParameterSpec;
        r2 = org.bouncycastle.asn1.ua.DSTU4145PointEncoder.decodePoint(r12, r2);
        r1 = r1.getN();
        r15.<init>(r12, r2, r1);
        goto L_0x0099;
    L_0x0101:
        r2 = r15.getCurve();
        r4 = r15.getSeed();
        r7 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r2, r4);
        r4 = r14.dstuParams;
        if (r4 == 0) goto L_0x014e;
    L_0x0111:
        r1 = r15.getG();
        r8 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r1);
        r1 = r14.dstuParams;
        r1 = r1.isNamedCurve();
        if (r1 == 0) goto L_0x013a;
    L_0x0121:
        r1 = r14.dstuParams;
        r1 = r1.getNamedCurve();
        r6 = r1.getId();
        r1 = new org.bouncycastle.jce.spec.ECNamedCurveSpec;
        r9 = r15.getN();
        r10 = r15.getH();
        r5 = r1;
        r5.<init>(r6, r7, r8, r9, r10);
        goto L_0x014b;
    L_0x013a:
        r1 = new java.security.spec.ECParameterSpec;
        r4 = r15.getN();
        r15 = r15.getH();
        r15 = r15.intValue();
        r1.<init>(r7, r8, r4, r15);
    L_0x014b:
        r14.ecSpec = r1;
        goto L_0x0154;
    L_0x014e:
        r15 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertToSpec(r1);
        r14.ecSpec = r15;
    L_0x0154:
        r15 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
        r0 = org.bouncycastle.asn1.ua.DSTU4145PointEncoder.decodePoint(r2, r0);
        r1 = r14.ecSpec;
        r1 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.getDomainParameters(r3, r1);
        r15.<init>(r0, r1);
        r14.ecPublicKey = r15;
        return;
    L_0x0166:
        r15 = new java.lang.IllegalArgumentException;
        r0 = "error recovering public key";
        r15.<init>(r0);
        goto L_0x016f;
    L_0x016e:
        throw r15;
    L_0x016f:
        goto L_0x016e;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray((byte[]) objectInputStream.readObject())));
    }

    private void reverseBytes(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b = bArr[i];
            bArr[i] = bArr[(bArr.length - 1) - i];
            bArr[(bArr.length - 1) - i] = b;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    ECPublicKeyParameters engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        if (this.ecPublicKey.getQ().equals(bCDSTU4145PublicKey.ecPublicKey.getQ()) && engineGetSpec().equals(bCDSTU4145PublicKey.engineGetSpec())) {
            z = true;
        }
        return z;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = r7.dstuParams;
        if (r0 == 0) goto L_0x0006;
    L_0x0004:
        r1 = r0;
        goto L_0x005c;
    L_0x0006:
        r0 = r7.ecSpec;
        r1 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r1 == 0) goto L_0x001d;
    L_0x000c:
        r1 = new org.bouncycastle.asn1.ua.DSTU4145Params;
        r2 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r2.<init>(r0);
        r1.<init>(r2);
        goto L_0x005c;
    L_0x001d:
        r0 = r0.getCurve();
        r2 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0);
        r0 = new org.bouncycastle.asn1.x9.X9ECParameters;
        r3 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r1 = r7.ecSpec;
        r1 = r1.getGenerator();
        r1 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r2, r1);
        r4 = r7.withCompression;
        r3.<init>(r1, r4);
        r1 = r7.ecSpec;
        r4 = r1.getOrder();
        r1 = r7.ecSpec;
        r1 = r1.getCofactor();
        r5 = (long) r1;
        r5 = java.math.BigInteger.valueOf(r5);
        r1 = r7.ecSpec;
        r1 = r1.getCurve();
        r6 = r1.getSeed();
        r1 = r0;
        r1.<init>(r2, r3, r4, r5, r6);
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1.<init>(r0);
    L_0x005c:
        r0 = r7.ecPublicKey;
        r0 = r0.getQ();
        r0 = org.bouncycastle.asn1.ua.DSTU4145PointEncoder.encodePoint(r0);
        r2 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x007c }
        r3 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x007c }
        r4 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145be;	 Catch:{ IOException -> 0x007c }
        r3.<init>(r4, r1);	 Catch:{ IOException -> 0x007c }
        r1 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x007c }
        r1.<init>(r0);	 Catch:{ IOException -> 0x007c }
        r2.<init>(r3, r1);	 Catch:{ IOException -> 0x007c }
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(r2);
        return r0;
    L_0x007c:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PublicKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "X.509";
    }

    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec == null ? null : EC5Util.convertSpec(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public ECPoint getQ() {
        ECPoint q = this.ecPublicKey.getQ();
        return this.ecSpec == null ? q.getDetachedPoint() : q;
    }

    public byte[] getSbox() {
        DSTU4145Params dSTU4145Params = this.dstuParams;
        return dSTU4145Params != null ? dSTU4145Params.getDKE() : DSTU4145Params.getDefaultDKE();
    }

    public java.security.spec.ECPoint getW() {
        return EC5Util.convertPoint(this.ecPublicKey.getQ());
    }

    public int hashCode() {
        return this.ecPublicKey.getQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = "UNCOMPRESSED".equalsIgnoreCase(str) ^ 1;
    }

    public String toString() {
        return ECUtil.publicKeyToString(this.algorithm, this.ecPublicKey.getQ(), engineGetSpec());
    }
}
