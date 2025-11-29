package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.Strings;

public class JCEECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, ECPointEncoder {
    private String algorithm = "EC";
    private ECParameterSpec ecSpec;
    private GOST3410PublicKeyAlgParameters gostParams;
    private ECPoint q;
    private boolean withCompression;

    public JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = str;
        this.ecSpec = eCPublicKeySpec.getParams();
        this.q = EC5Util.convertPoint(this.ecSpec, eCPublicKeySpec.getW());
    }

    public JCEECPublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters) {
        this.algorithm = str;
        this.q = eCPublicKeyParameters.getQ();
        this.ecSpec = null;
    }

    public JCEECPublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.q = eCPublicKeyParameters.getQ();
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public JCEECPublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.q = eCPublicKeyParameters.getQ();
        this.ecSpec = eCParameterSpec == null ? createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters) : EC5Util.convertSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), eCParameterSpec);
    }

    public JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
        this.algorithm = str;
        this.q = jCEECPublicKey.q;
        this.ecSpec = jCEECPublicKey.ecSpec;
        this.withCompression = jCEECPublicKey.withCompression;
        this.gostParams = jCEECPublicKey.gostParams;
    }

    public JCEECPublicKey(String str, org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec) {
        ECParameterSpec convertSpec;
        this.algorithm = str;
        this.q = eCPublicKeySpec.getQ();
        if (eCPublicKeySpec.getParams() != null) {
            convertSpec = EC5Util.convertSpec(EC5Util.convertCurve(eCPublicKeySpec.getParams().getCurve(), eCPublicKeySpec.getParams().getSeed()), eCPublicKeySpec.getParams());
        } else {
            if (this.q.getCurve() == null) {
                this.q = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa().getCurve().createPoint(this.q.getAffineXCoord().toBigInteger(), this.q.getAffineYCoord().toBigInteger());
            }
            convertSpec = null;
        }
        this.ecSpec = convertSpec;
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = eCPublicKey.getAlgorithm();
        this.ecSpec = eCPublicKey.getParams();
        this.q = EC5Util.convertPoint(this.ecSpec, eCPublicKey.getW());
    }

    JCEECPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        populateFromPubKeyInfo(subjectPublicKeyInfo);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, ECDomainParameters eCDomainParameters) {
        return new ECParameterSpec(ellipticCurve, EC5Util.convertPoint(eCDomainParameters.getG()), eCDomainParameters.getN(), eCDomainParameters.getH().intValue());
    }

    private void extractBytes(byte[] bArr, int i, BigInteger bigInteger) {
        Object toByteArray = bigInteger.toByteArray();
        int i2 = 0;
        if (toByteArray.length < 32) {
            Object obj = new byte[32];
            System.arraycopy(toByteArray, 0, obj, obj.length - toByteArray.length, toByteArray.length);
            toByteArray = obj;
        }
        while (i2 != 32) {
            bArr[i + i2] = toByteArray[(toByteArray.length - 1) - i2];
            i2++;
        }
    }

    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r15) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r14 = this;
        r0 = r15.getAlgorithm();
        r1 = r0.getAlgorithm();
        r2 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_2001;
        r1 = r1.equals(r2);
        r2 = "error recovering public key";
        r3 = 4;
        r4 = 0;
        r5 = 1;
        if (r1 == 0) goto L_0x0099;
    L_0x0015:
        r15 = r15.getPublicKeyData();
        r1 = "ECGOST3410";
        r14.algorithm = r1;
        r15 = r15.getBytes();	 Catch:{ IOException -> 0x0093 }
        r15 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r15);	 Catch:{ IOException -> 0x0093 }
        r15 = (org.bouncycastle.asn1.ASN1OctetString) r15;	 Catch:{ IOException -> 0x0093 }
        r15 = r15.getOctets();
        r1 = 65;
        r1 = new byte[r1];
        r1[r4] = r3;
    L_0x0031:
        r2 = 32;
        if (r5 > r2) goto L_0x0045;
    L_0x0035:
        r2 = r2 - r5;
        r2 = r15[r2];
        r1[r5] = r2;
        r2 = r5 + 32;
        r3 = 64 - r5;
        r3 = r15[r3];
        r1[r2] = r3;
        r5 = r5 + 1;
        goto L_0x0031;
    L_0x0045:
        r15 = r0.getParameters();
        r15 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r15);
        r14.gostParams = r15;
        r15 = r14.gostParams;
        r15 = r15.getPublicKeyParamSet();
        r15 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getName(r15);
        r15 = org.bouncycastle.jce.ECGOST3410NamedCurveTable.getParameterSpec(r15);
        r0 = r15.getCurve();
        r2 = r15.getSeed();
        r5 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0, r2);
        r0 = r0.decodePoint(r1);
        r14.q = r0;
        r0 = new org.bouncycastle.jce.spec.ECNamedCurveSpec;
        r1 = r14.gostParams;
        r1 = r1.getPublicKeyParamSet();
        r4 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getName(r1);
        r1 = r15.getG();
        r6 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r1);
        r7 = r15.getN();
        r8 = r15.getH();
        r3 = r0;
        r3.<init>(r4, r5, r6, r7, r8);
        r14.ecSpec = r0;
        goto L_0x0163;
    L_0x0093:
        r15 = new java.lang.IllegalArgumentException;
        r15.<init>(r2);
        throw r15;
    L_0x0099:
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.x9.X962Parameters.getInstance(r0);
        r1 = r0.isNamedCurve();
        if (r1 == 0) goto L_0x00da;
    L_0x00a7:
        r0 = r0.getParameters();
        r0 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r0;
        r1 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveByOid(r0);
        r6 = r1.getCurve();
        r7 = r1.getSeed();
        r10 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r6, r7);
        r7 = new org.bouncycastle.jce.spec.ECNamedCurveSpec;
        r9 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getCurveName(r0);
        r0 = r1.getG();
        r11 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r0);
        r12 = r1.getN();
        r13 = r1.getH();
        r8 = r7;
        r8.<init>(r9, r10, r11, r12, r13);
    L_0x00d7:
        r14.ecSpec = r7;
        goto L_0x011c;
    L_0x00da:
        r1 = r0.isImplicitlyCA();
        if (r1 == 0) goto L_0x00ee;
    L_0x00e0:
        r0 = 0;
        r14.ecSpec = r0;
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r0 = r0.getEcImplicitlyCa();
        r6 = r0.getCurve();
        goto L_0x011c;
    L_0x00ee:
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.x9.X9ECParameters.getInstance(r0);
        r6 = r0.getCurve();
        r1 = r0.getSeed();
        r1 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r6, r1);
        r7 = new java.security.spec.ECParameterSpec;
        r8 = r0.getG();
        r8 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r8);
        r9 = r0.getN();
        r0 = r0.getH();
        r0 = r0.intValue();
        r7.<init>(r1, r8, r9, r0);
        goto L_0x00d7;
    L_0x011c:
        r15 = r15.getPublicKeyData();
        r15 = r15.getBytes();
        r0 = new org.bouncycastle.asn1.DEROctetString;
        r0.<init>(r15);
        r1 = r15[r4];
        if (r1 != r3) goto L_0x0158;
    L_0x012d:
        r1 = r15[r5];
        r3 = r15.length;
        r4 = 2;
        r3 = r3 - r4;
        if (r1 != r3) goto L_0x0158;
    L_0x0134:
        r1 = r15[r4];
        r3 = 3;
        if (r1 == r4) goto L_0x013d;
    L_0x0139:
        r1 = r15[r4];
        if (r1 != r3) goto L_0x0158;
    L_0x013d:
        r1 = new org.bouncycastle.asn1.x9.X9IntegerConverter;
        r1.<init>();
        r1 = r1.getByteLength(r6);
        r4 = r15.length;
        r4 = r4 - r3;
        if (r1 < r4) goto L_0x0158;
    L_0x014a:
        r15 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r15);	 Catch:{ IOException -> 0x0152 }
        r0 = r15;	 Catch:{ IOException -> 0x0152 }
        r0 = (org.bouncycastle.asn1.ASN1OctetString) r0;	 Catch:{ IOException -> 0x0152 }
        goto L_0x0158;
    L_0x0152:
        r15 = new java.lang.IllegalArgumentException;
        r15.<init>(r2);
        throw r15;
    L_0x0158:
        r15 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r15.<init>(r6, r0);
        r15 = r15.getPoint();
        r14.q = r15;
    L_0x0163:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEECPublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPubKeyInfo(SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
    }

    public ECPoint engineGetQ() {
        return this.q;
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof JCEECPublicKey)) {
            return false;
        }
        JCEECPublicKey jCEECPublicKey = (JCEECPublicKey) obj;
        if (engineGetQ().equals(jCEECPublicKey.engineGetQ()) && engineGetSpec().equals(jCEECPublicKey.engineGetSpec())) {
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
        r0 = r7.algorithm;
        r1 = "ECGOST3410";
        r0 = r0.equals(r1);
        if (r0 == 0) goto L_0x009d;
    L_0x000a:
        r0 = r7.gostParams;
        if (r0 == 0) goto L_0x0010;
    L_0x000e:
        r1 = r0;
        goto L_0x0067;
    L_0x0010:
        r0 = r7.ecSpec;
        r1 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r1 == 0) goto L_0x0028;
    L_0x0016:
        r1 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r0 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getOID(r0);
        r2 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3411_94_CryptoProParamSet;
        r1.<init>(r0, r2);
        goto L_0x0067;
    L_0x0028:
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
    L_0x0067:
        r0 = r7.q;
        r0 = r0.getAffineXCoord();
        r0 = r0.toBigInteger();
        r2 = r7.q;
        r2 = r2.getAffineYCoord();
        r2 = r2.toBigInteger();
        r3 = 64;
        r3 = new byte[r3];
        r4 = 0;
        r7.extractBytes(r3, r4, r0);
        r0 = 32;
        r7.extractBytes(r3, r0, r2);
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x009b }
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x009b }
        r4 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_2001;	 Catch:{ IOException -> 0x009b }
        r2.<init>(r4, r1);	 Catch:{ IOException -> 0x009b }
        r1 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x009b }
        r1.<init>(r3);	 Catch:{ IOException -> 0x009b }
        r0.<init>(r2, r1);	 Catch:{ IOException -> 0x009b }
        goto L_0x0122;
    L_0x009b:
        r0 = 0;
        return r0;
    L_0x009d:
        r0 = r7.ecSpec;
        r1 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r1 == 0) goto L_0x00c2;
    L_0x00a3:
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0);
        if (r0 != 0) goto L_0x00bc;
    L_0x00af:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r1 = r7.ecSpec;
        r1 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r1;
        r1 = r1.getName();
        r0.<init>(r1);
    L_0x00bc:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1.<init>(r0);
        goto L_0x010b;
    L_0x00c2:
        if (r0 != 0) goto L_0x00cc;
    L_0x00c4:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r0 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r1.<init>(r0);
        goto L_0x010b;
    L_0x00cc:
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
    L_0x010b:
        r0 = r7.getQ();
        r2 = r7.withCompression;
        r0 = r0.getEncoded(r2);
        r2 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
        r3 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;
        r4 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.id_ecPublicKey;
        r3.<init>(r4, r1);
        r2.<init>(r3, r0);
        r0 = r2;
    L_0x0122:
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(r0);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEECPublicKey.getEncoded():byte[]");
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
        return this.ecSpec == null ? this.q.getDetachedPoint() : this.q;
    }

    public java.security.spec.ECPoint getW() {
        return EC5Util.convertPoint(this.q);
    }

    public int hashCode() {
        return engineGetQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = "UNCOMPRESSED".equalsIgnoreCase(str) ^ 1;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String lineSeparator = Strings.lineSeparator();
        stringBuffer.append("EC Public Key");
        stringBuffer.append(lineSeparator);
        stringBuffer.append("            X: ");
        stringBuffer.append(this.q.getAffineXCoord().toBigInteger().toString(16));
        stringBuffer.append(lineSeparator);
        stringBuffer.append("            Y: ");
        stringBuffer.append(this.q.getAffineYCoord().toBigInteger().toString(16));
        stringBuffer.append(lineSeparator);
        return stringBuffer.toString();
    }
}
