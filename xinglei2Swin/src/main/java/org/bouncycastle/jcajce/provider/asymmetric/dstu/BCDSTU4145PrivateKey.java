package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.ua.DSTU4145BinaryField;
import org.bouncycastle.asn1.ua.DSTU4145ECBinary;
import org.bouncycastle.asn1.ua.DSTU4145NamedCurves;
import org.bouncycastle.asn1.ua.DSTU4145Params;
import org.bouncycastle.asn1.ua.DSTU4145PointEncoder;
import org.bouncycastle.asn1.ua.UAObjectIdentifiers;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECCurve$F2m;

public class BCDSTU4145PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier, ECPointEncoder {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "DSTU4145";
    private transient PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient DERBitString publicKey;
    private boolean withCompression;

    protected BCDSTU4145PrivateKey() {
    }

    public BCDSTU4145PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters) {
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        this.ecSpec = null;
    }

    public BCDSTU4145PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, BCDSTU4145PublicKey bCDSTU4145PublicKey, ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        if (eCParameterSpec == null) {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), EC5Util.convertPoint(parameters.getG()), parameters.getN(), parameters.getH().intValue());
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.publicKey = getPublicKeyDetails(bCDSTU4145PublicKey);
    }

    public BCDSTU4145PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, BCDSTU4145PublicKey bCDSTU4145PublicKey, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        this.ecSpec = eCParameterSpec == null ? new ECParameterSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), EC5Util.convertPoint(parameters.getG()), parameters.getN(), parameters.getH().intValue()) : new ECParameterSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), EC5Util.convertPoint(eCParameterSpec.getG()), eCParameterSpec.getN(), eCParameterSpec.getH().intValue());
        this.publicKey = getPublicKeyDetails(bCDSTU4145PublicKey);
    }

    public BCDSTU4145PrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCDSTU4145PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    BCDSTU4145PrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        populateFromPrivKeyInfo(privateKeyInfo);
    }

    public BCDSTU4145PrivateKey(BCDSTU4145PrivateKey bCDSTU4145PrivateKey) {
        this.d = bCDSTU4145PrivateKey.d;
        this.ecSpec = bCDSTU4145PrivateKey.ecSpec;
        this.withCompression = bCDSTU4145PrivateKey.withCompression;
        this.attrCarrier = bCDSTU4145PrivateKey.attrCarrier;
        this.publicKey = bCDSTU4145PrivateKey.publicKey;
    }

    public BCDSTU4145PrivateKey(org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getD();
        this.ecSpec = eCPrivateKeySpec.getParams() != null ? EC5Util.convertSpec(EC5Util.convertCurve(eCPrivateKeySpec.getParams().getCurve(), eCPrivateKeySpec.getParams().getSeed()), eCPrivateKeySpec.getParams()) : null;
    }

    private org.bouncycastle.asn1.DERBitString getPublicKeyDetails(org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PublicKey r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r1.getEncoded();	 Catch:{ IOException -> 0x0011 }
        r1 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r1);	 Catch:{ IOException -> 0x0011 }
        r1 = org.bouncycastle.asn1.x509.SubjectPublicKeyInfo.getInstance(r1);	 Catch:{ IOException -> 0x0011 }
        r1 = r1.getPublicKeyData();	 Catch:{ IOException -> 0x0011 }
        return r1;
    L_0x0011:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey.getPublicKeyDetails(org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PublicKey):org.bouncycastle.asn1.DERBitString");
    }

    private void populateFromPrivKeyInfo(PrivateKeyInfo privateKeyInfo) throws IOException {
        ECParameterSpec eCParameterSpec;
        ASN1Encodable parsePrivateKey;
        X962Parameters instance = X962Parameters.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
        ASN1ObjectIdentifier instance2;
        ECDomainParameters byOID;
        if (instance.isNamedCurve()) {
            instance2 = ASN1ObjectIdentifier.getInstance(instance.getParameters());
            X9ECParameters namedCurveByOid = ECUtil.getNamedCurveByOid(instance2);
            ECParameterSpec eCNamedCurveSpec;
            if (namedCurveByOid == null) {
                byOID = DSTU4145NamedCurves.getByOID(instance2);
                eCNamedCurveSpec = new ECNamedCurveSpec(instance2.getId(), EC5Util.convertCurve(byOID.getCurve(), byOID.getSeed()), EC5Util.convertPoint(byOID.getG()), byOID.getN(), byOID.getH());
            } else {
                eCNamedCurveSpec = new ECNamedCurveSpec(ECUtil.getCurveName(instance2), EC5Util.convertCurve(namedCurveByOid.getCurve(), namedCurveByOid.getSeed()), EC5Util.convertPoint(namedCurveByOid.getG()), namedCurveByOid.getN(), namedCurveByOid.getH());
            }
        } else {
            if (instance.isImplicitlyCA()) {
                this.ecSpec = null;
            } else {
                ASN1Sequence instance3 = ASN1Sequence.getInstance(instance.getParameters());
                if (instance3.getObjectAt(0) instanceof ASN1Integer) {
                    X9ECParameters instance4 = X9ECParameters.getInstance(instance.getParameters());
                    eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(instance4.getCurve(), instance4.getSeed()), EC5Util.convertPoint(instance4.getG()), instance4.getN(), instance4.getH().intValue());
                } else {
                    org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec2;
                    DSTU4145Params instance5 = DSTU4145Params.getInstance(instance3);
                    if (instance5.isNamedCurve()) {
                        instance2 = instance5.getNamedCurve();
                        byOID = DSTU4145NamedCurves.getByOID(instance2);
                        org.bouncycastle.jce.spec.ECParameterSpec eCNamedCurveParameterSpec = new ECNamedCurveParameterSpec(instance2.getId(), byOID.getCurve(), byOID.getG(), byOID.getN(), byOID.getH(), byOID.getSeed());
                    } else {
                        DSTU4145ECBinary eCBinary = instance5.getECBinary();
                        byte[] b = eCBinary.getB();
                        if (privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm().equals(UAObjectIdentifiers.dstu4145le)) {
                            reverseBytes(b);
                        }
                        DSTU4145BinaryField field = eCBinary.getField();
                        ECCurve eCCurve$F2m = new ECCurve$F2m(field.getM(), field.getK1(), field.getK2(), field.getK3(), eCBinary.getA(), new BigInteger(1, b));
                        b = eCBinary.getG();
                        if (privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm().equals(UAObjectIdentifiers.dstu4145le)) {
                            reverseBytes(b);
                        }
                        eCParameterSpec2 = new org.bouncycastle.jce.spec.ECParameterSpec(eCCurve$F2m, DSTU4145PointEncoder.decodePoint(eCCurve$F2m, b), eCBinary.getN());
                    }
                    this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(eCParameterSpec2.getCurve(), eCParameterSpec2.getSeed()), EC5Util.convertPoint(eCParameterSpec2.getG()), eCParameterSpec2.getN(), eCParameterSpec2.getH().intValue());
                }
            }
            parsePrivateKey = privateKeyInfo.parsePrivateKey();
            if (parsePrivateKey instanceof ASN1Integer) {
                org.bouncycastle.asn1.sec.ECPrivateKey instance6 = org.bouncycastle.asn1.sec.ECPrivateKey.getInstance(parsePrivateKey);
                this.d = instance6.getKey();
                this.publicKey = instance6.getPublicKey();
                return;
            }
            this.d = ASN1Integer.getInstance(parsePrivateKey).getValue();
        }
        this.ecSpec = eCParameterSpec;
        parsePrivateKey = privateKeyInfo.parsePrivateKey();
        if (parsePrivateKey instanceof ASN1Integer) {
            org.bouncycastle.asn1.sec.ECPrivateKey instance62 = org.bouncycastle.asn1.sec.ECPrivateKey.getInstance(parsePrivateKey);
            this.d = instance62.getKey();
            this.publicKey = instance62.getPublicKey();
            return;
        }
        this.d = ASN1Integer.getInstance(parsePrivateKey).getValue();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(PrivateKeyInfo.getInstance(ASN1Primitive.fromByteArray((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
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

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec) : BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof BCDSTU4145PrivateKey)) {
            return false;
        }
        BCDSTU4145PrivateKey bCDSTU4145PrivateKey = (BCDSTU4145PrivateKey) obj;
        if (getD().equals(bCDSTU4145PrivateKey.getD()) && engineGetSpec().equals(bCDSTU4145PrivateKey.engineGetSpec())) {
            z = true;
        }
        return z;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return this.attrCarrier.getBagAttribute(aSN1ObjectIdentifier);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public BigInteger getD() {
        return this.d;
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.ecSpec;
        r1 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        r2 = 0;
        if (r1 == 0) goto L_0x0026;
    L_0x0007:
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0);
        if (r0 != 0) goto L_0x0020;
    L_0x0013:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r1 = r9.ecSpec;
        r1 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r1;
        r1 = r1.getName();
        r0.<init>(r1);
    L_0x0020:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1.<init>(r0);
        goto L_0x0079;
    L_0x0026:
        if (r0 != 0) goto L_0x003a;
    L_0x0028:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r0 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r1.<init>(r0);
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r3 = r9.getS();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r2, r3);
        goto L_0x0089;
    L_0x003a:
        r0 = r0.getCurve();
        r4 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0);
        r0 = new org.bouncycastle.asn1.x9.X9ECParameters;
        r5 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r1 = r9.ecSpec;
        r1 = r1.getGenerator();
        r1 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r4, r1);
        r3 = r9.withCompression;
        r5.<init>(r1, r3);
        r1 = r9.ecSpec;
        r6 = r1.getOrder();
        r1 = r9.ecSpec;
        r1 = r1.getCofactor();
        r7 = (long) r1;
        r7 = java.math.BigInteger.valueOf(r7);
        r1 = r9.ecSpec;
        r1 = r1.getCurve();
        r8 = r1.getSeed();
        r3 = r0;
        r3.<init>(r4, r5, r6, r7, r8);
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1.<init>(r0);
    L_0x0079:
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r3 = r9.ecSpec;
        r3 = r3.getOrder();
        r4 = r9.getS();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r3, r4);
    L_0x0089:
        r3 = r9.publicKey;
        if (r3 == 0) goto L_0x0099;
    L_0x008d:
        r3 = new org.bouncycastle.asn1.sec.ECPrivateKey;
        r4 = r9.getS();
        r5 = r9.publicKey;
        r3.<init>(r0, r4, r5, r1);
        goto L_0x00a2;
    L_0x0099:
        r3 = new org.bouncycastle.asn1.sec.ECPrivateKey;
        r4 = r9.getS();
        r3.<init>(r0, r4, r1);
    L_0x00a2:
        r0 = r9.algorithm;	 Catch:{ IOException -> 0x00dc }
        r4 = "DSTU4145";	 Catch:{ IOException -> 0x00dc }
        r0 = r0.equals(r4);	 Catch:{ IOException -> 0x00dc }
        if (r0 == 0) goto L_0x00c1;	 Catch:{ IOException -> 0x00dc }
    L_0x00ac:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x00dc }
        r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00dc }
        r5 = org.bouncycastle.asn1.ua.UAObjectIdentifiers.dstu4145be;	 Catch:{ IOException -> 0x00dc }
        r1 = r1.toASN1Primitive();	 Catch:{ IOException -> 0x00dc }
        r4.<init>(r5, r1);	 Catch:{ IOException -> 0x00dc }
        r1 = r3.toASN1Primitive();	 Catch:{ IOException -> 0x00dc }
        r0.<init>(r4, r1);	 Catch:{ IOException -> 0x00dc }
        goto L_0x00d5;	 Catch:{ IOException -> 0x00dc }
    L_0x00c1:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x00dc }
        r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00dc }
        r5 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.id_ecPublicKey;	 Catch:{ IOException -> 0x00dc }
        r1 = r1.toASN1Primitive();	 Catch:{ IOException -> 0x00dc }
        r4.<init>(r5, r1);	 Catch:{ IOException -> 0x00dc }
        r1 = r3.toASN1Primitive();	 Catch:{ IOException -> 0x00dc }
        r0.<init>(r4, r1);	 Catch:{ IOException -> 0x00dc }
    L_0x00d5:
        r1 = "DER";	 Catch:{ IOException -> 0x00dc }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x00dc }
        return r0;
    L_0x00dc:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dstu.BCDSTU4145PrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec == null ? null : EC5Util.convertSpec(eCParameterSpec);
    }

    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    public BigInteger getS() {
        return this.d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
    }

    public void setPointFormat(String str) {
        this.withCompression = "UNCOMPRESSED".equalsIgnoreCase(str) ^ 1;
    }

    public String toString() {
        return ECUtil.privateKeyToString(this.algorithm, this.d, engineGetSpec());
    }
}
