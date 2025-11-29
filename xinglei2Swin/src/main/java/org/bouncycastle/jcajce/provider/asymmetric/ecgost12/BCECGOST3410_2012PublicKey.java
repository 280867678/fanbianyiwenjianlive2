package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECGOST3410Parameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.math.ec.ECPoint;

public class BCECGOST3410_2012PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, ECPointEncoder {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm = "ECGOST3410-2012";
    private transient ECPublicKeyParameters ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient GOST3410PublicKeyAlgParameters gostParams;
    private boolean withCompression;

    public BCECGOST3410_2012PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters) {
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        if (parameters instanceof ECGOST3410Parameters) {
            ECGOST3410Parameters eCGOST3410Parameters = (ECGOST3410Parameters) parameters;
            this.gostParams = new GOST3410PublicKeyAlgParameters(eCGOST3410Parameters.getPublicKeyParamSet(), eCGOST3410Parameters.getDigestParamSet(), eCGOST3410Parameters.getEncryptionParamSet());
        }
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCECGOST3410_2012PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        this.ecSpec = eCParameterSpec == null ? createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters) : EC5Util.convertSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), eCParameterSpec);
    }

    public BCECGOST3410_2012PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = eCPublicKey.getAlgorithm();
        this.ecSpec = eCPublicKey.getParams();
        this.ecPublicKey = new ECPublicKeyParameters(EC5Util.convertPoint(this.ecSpec, eCPublicKey.getW()), EC5Util.getDomainParameters(null, eCPublicKey.getParams()));
    }

    public BCECGOST3410_2012PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.ecSpec = eCPublicKeySpec.getParams();
        this.ecPublicKey = new ECPublicKeyParameters(EC5Util.convertPoint(this.ecSpec, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(null, eCPublicKeySpec.getParams()));
    }

    BCECGOST3410_2012PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        populateFromPubKeyInfo(subjectPublicKeyInfo);
    }

    public BCECGOST3410_2012PublicKey(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        this.ecPublicKey = bCECGOST3410_2012PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410_2012PublicKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PublicKey.withCompression;
        this.gostParams = bCECGOST3410_2012PublicKey.gostParams;
    }

    public BCECGOST3410_2012PublicKey(org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec, ProviderConfiguration providerConfiguration) {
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

    private void extractBytes(byte[] bArr, int i, int i2, BigInteger bigInteger) {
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

    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r11.getAlgorithm();
        r0 = r0.getAlgorithm();
        r1 = r11.getPublicKeyData();
        r2 = "ECGOST3410-2012";
        r10.algorithm = r2;
        r1 = r1.getBytes();	 Catch:{ IOException -> 0x00a3 }
        r1 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r1);	 Catch:{ IOException -> 0x00a3 }
        r1 = (org.bouncycastle.asn1.ASN1OctetString) r1;	 Catch:{ IOException -> 0x00a3 }
        r1 = r1.getOctets();
        r2 = 32;
        r3 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512;
        r0 = r0.equals(r3);
        if (r0 == 0) goto L_0x002a;
    L_0x0028:
        r2 = 64;
    L_0x002a:
        r0 = r2 * 2;
        r3 = r0 + 1;
        r3 = new byte[r3];
        r4 = 0;
        r5 = 4;
        r3[r4] = r5;
        r4 = 1;
    L_0x0035:
        if (r4 > r2) goto L_0x0048;
    L_0x0037:
        r5 = r2 - r4;
        r5 = r1[r5];
        r3[r4] = r5;
        r5 = r4 + r2;
        r6 = r0 - r4;
        r6 = r1[r6];
        r3[r5] = r6;
        r4 = r4 + 1;
        goto L_0x0035;
    L_0x0048:
        r11 = r11.getAlgorithm();
        r11 = r11.getParameters();
        r11 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r11);
        r10.gostParams = r11;
        r11 = r10.gostParams;
        r11 = r11.getPublicKeyParamSet();
        r11 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getName(r11);
        r11 = org.bouncycastle.jce.ECGOST3410NamedCurveTable.getParameterSpec(r11);
        r0 = r11.getCurve();
        r1 = r11.getSeed();
        r6 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0, r1);
        r1 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
        r0 = r0.decodePoint(r3);
        r2 = 0;
        r2 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getDomainParameters(r2, r11);
        r1.<init>(r0, r2);
        r10.ecPublicKey = r1;
        r0 = new org.bouncycastle.jce.spec.ECNamedCurveSpec;
        r1 = r10.gostParams;
        r1 = r1.getPublicKeyParamSet();
        r5 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getName(r1);
        r1 = r11.getG();
        r7 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r1);
        r8 = r11.getN();
        r9 = r11.getH();
        r4 = r0;
        r4.<init>(r5, r6, r7, r8, r9);
        r10.ecSpec = r0;
        return;
    L_0x00a3:
        r11 = new java.lang.IllegalArgumentException;
        r0 = "error recovering public key";
        r11.<init>(r0);
        goto L_0x00ac;
    L_0x00ab:
        throw r11;
    L_0x00ac:
        goto L_0x00ab;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray((byte[]) objectInputStream.readObject())));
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
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        if (this.ecPublicKey.getQ().equals(bCECGOST3410_2012PublicKey.ecPublicKey.getQ()) && engineGetSpec().equals(bCECGOST3410_2012PublicKey.engineGetSpec())) {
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
        r11 = this;
        r0 = r11.ecPublicKey;
        r0 = r0.getQ();
        r0 = r0.getAffineXCoord();
        r0 = r0.toBigInteger();
        r1 = r11.ecPublicKey;
        r1 = r1.getQ();
        r1 = r1.getAffineYCoord();
        r1 = r1.toBigInteger();
        r2 = r0.bitLength();
        r3 = 0;
        r4 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r2 <= r4) goto L_0x0027;
    L_0x0025:
        r2 = 1;
        goto L_0x0028;
    L_0x0027:
        r2 = 0;
    L_0x0028:
        r4 = r11.getGostParams();
        if (r4 != 0) goto L_0x008e;
    L_0x002e:
        r4 = r11.ecSpec;
        r5 = r4 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r5 == 0) goto L_0x004e;
    L_0x0034:
        r5 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
        r4 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r4;
        r4 = r4.getName();
        r4 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getOID(r4);
        if (r2 == 0) goto L_0x0048;
    L_0x0042:
        r6 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3411_12_512;
        r5.<init>(r4, r6);
        goto L_0x008f;
    L_0x0048:
        r6 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3411_12_256;
        r5.<init>(r4, r6);
        goto L_0x008f;
    L_0x004e:
        r4 = r4.getCurve();
        r6 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r4);
        r4 = new org.bouncycastle.asn1.x9.X9ECParameters;
        r7 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r5 = r11.ecSpec;
        r5 = r5.getGenerator();
        r5 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r6, r5);
        r8 = r11.withCompression;
        r7.<init>(r5, r8);
        r5 = r11.ecSpec;
        r8 = r5.getOrder();
        r5 = r11.ecSpec;
        r5 = r5.getCofactor();
        r9 = (long) r5;
        r9 = java.math.BigInteger.valueOf(r9);
        r5 = r11.ecSpec;
        r5 = r5.getCurve();
        r10 = r5.getSeed();
        r5 = r4;
        r5.<init>(r6, r7, r8, r9, r10);
        r5 = new org.bouncycastle.asn1.x9.X962Parameters;
        r5.<init>(r4);
        goto L_0x008f;
    L_0x008e:
        r5 = r4;
    L_0x008f:
        r4 = 64;
        if (r2 == 0) goto L_0x0098;
    L_0x0093:
        r2 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r6 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512;
        goto L_0x00a0;
    L_0x0098:
        r2 = 32;
        r6 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256;
        r2 = 64;
        r4 = 32;
    L_0x00a0:
        r7 = new byte[r2];
        r2 = r2 / 2;
        r11.extractBytes(r7, r2, r3, r0);
        r11.extractBytes(r7, r2, r4, r1);
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x00be }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00be }
        r1.<init>(r6, r5);	 Catch:{ IOException -> 0x00be }
        r2 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x00be }
        r2.<init>(r7);	 Catch:{ IOException -> 0x00be }
        r0.<init>(r1, r2);	 Catch:{ IOException -> 0x00be }
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(r0);
        return r0;
    L_0x00be:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PublicKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "X.509";
    }

    public GOST3410PublicKeyAlgParameters getGostParams() {
        if (this.gostParams == null && (this.ecSpec instanceof ECNamedCurveSpec)) {
            this.gostParams = (this.ecPublicKey.getQ().getAffineXCoord().toBigInteger().bitLength() > 256 ? 1 : null) != null ? new GOST3410PublicKeyAlgParameters(ECGOST3410NamedCurves.getOID(((ECNamedCurveSpec) this.ecSpec).getName()), RosstandartObjectIdentifiers.id_tc26_gost_3411_12_512) : new GOST3410PublicKeyAlgParameters(ECGOST3410NamedCurves.getOID(((ECNamedCurveSpec) this.ecSpec).getName()), RosstandartObjectIdentifiers.id_tc26_gost_3411_12_256);
        }
        return this.gostParams;
    }

    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec == null ? null : EC5Util.convertSpec(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public ECPoint getQ() {
        return this.ecSpec == null ? this.ecPublicKey.getQ().getDetachedPoint() : this.ecPublicKey.getQ();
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
