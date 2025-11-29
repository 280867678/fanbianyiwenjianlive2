package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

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
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.ECGOST3410NamedCurveTable;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.util.Arrays;

public class BCECGOST3410_2012PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier, ECPointEncoder {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "ECGOST3410-2012";
    private transient PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient GOST3410PublicKeyAlgParameters gostParams;
    private transient DERBitString publicKey;
    private boolean withCompression;

    protected BCECGOST3410_2012PrivateKey() {
    }

    public BCECGOST3410_2012PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters) {
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        if (eCParameterSpec == null) {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), EC5Util.convertPoint(parameters.getG()), parameters.getN(), parameters.getH().intValue());
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.gostParams = bCECGOST3410_2012PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410_2012PublicKey);
    }

    public BCECGOST3410_2012PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        this.ecSpec = eCParameterSpec == null ? new ECParameterSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), EC5Util.convertPoint(parameters.getG()), parameters.getN(), parameters.getH().intValue()) : new ECParameterSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), EC5Util.convertPoint(eCParameterSpec.getG()), eCParameterSpec.getN(), eCParameterSpec.getH().intValue());
        this.gostParams = bCECGOST3410_2012PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410_2012PublicKey);
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410_2012PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    BCECGOST3410_2012PrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        populateFromPrivKeyInfo(privateKeyInfo);
    }

    public BCECGOST3410_2012PrivateKey(BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey) {
        this.d = bCECGOST3410_2012PrivateKey.d;
        this.ecSpec = bCECGOST3410_2012PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410_2012PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410_2012PrivateKey.publicKey;
        this.gostParams = bCECGOST3410_2012PrivateKey.gostParams;
    }

    public BCECGOST3410_2012PrivateKey(org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getD();
        this.ecSpec = eCPrivateKeySpec.getParams() != null ? EC5Util.convertSpec(EC5Util.convertCurve(eCPrivateKeySpec.getParams().getCurve(), eCPrivateKeySpec.getParams().getSeed()), eCPrivateKeySpec.getParams()) : null;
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

    private DERBitString getPublicKeyDetails(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        return SubjectPublicKeyInfo.getInstance(bCECGOST3410_2012PublicKey.getEncoded()).getPublicKeyData();
    }

    private void populateFromPrivKeyInfo(PrivateKeyInfo privateKeyInfo) throws IOException {
        BigInteger positiveValue;
        ASN1Primitive toASN1Primitive = privateKeyInfo.getPrivateKeyAlgorithm().getParameters().toASN1Primitive();
        ASN1Encodable parsePrivateKey;
        if ((toASN1Primitive instanceof ASN1Sequence) && (ASN1Sequence.getInstance(toASN1Primitive).size() == 2 || ASN1Sequence.getInstance(toASN1Primitive).size() == 3)) {
            this.gostParams = GOST3410PublicKeyAlgParameters.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
            org.bouncycastle.jce.spec.ECParameterSpec parameterSpec = ECGOST3410NamedCurveTable.getParameterSpec(ECGOST3410NamedCurves.getName(this.gostParams.getPublicKeyParamSet()));
            this.ecSpec = new ECNamedCurveSpec(ECGOST3410NamedCurves.getName(this.gostParams.getPublicKeyParamSet()), EC5Util.convertCurve(parameterSpec.getCurve(), parameterSpec.getSeed()), EC5Util.convertPoint(parameterSpec.getG()), parameterSpec.getN(), parameterSpec.getH());
            ASN1OctetString privateKey = privateKeyInfo.getPrivateKey();
            if (privateKey.getOctets().length != 32) {
                if (privateKey.getOctets().length != 64) {
                    parsePrivateKey = privateKeyInfo.parsePrivateKey();
                    if (parsePrivateKey instanceof ASN1Integer) {
                        positiveValue = ASN1Integer.getInstance(parsePrivateKey).getPositiveValue();
                    } else {
                        this.d = new BigInteger(1, Arrays.reverse(ASN1OctetString.getInstance(parsePrivateKey).getOctets()));
                        return;
                    }
                }
            }
            positiveValue = new BigInteger(1, Arrays.reverse(privateKey.getOctets()));
        } else {
            org.bouncycastle.asn1.sec.ECPrivateKey instance;
            ECParameterSpec eCParameterSpec;
            X962Parameters instance2 = X962Parameters.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
            if (instance2.isNamedCurve()) {
                ASN1ObjectIdentifier instance3 = ASN1ObjectIdentifier.getInstance(instance2.getParameters());
                X9ECParameters namedCurveByOid = ECUtil.getNamedCurveByOid(instance3);
                ECParameterSpec eCNamedCurveSpec;
                if (namedCurveByOid == null) {
                    namedCurveByOid = ECGOST3410NamedCurves.getByOIDX9(instance3);
                    eCNamedCurveSpec = new ECNamedCurveSpec(ECGOST3410NamedCurves.getName(instance3), EC5Util.convertCurve(namedCurveByOid.getCurve(), namedCurveByOid.getSeed()), EC5Util.convertPoint(namedCurveByOid.getG()), namedCurveByOid.getN(), namedCurveByOid.getH());
                } else {
                    eCNamedCurveSpec = new ECNamedCurveSpec(ECUtil.getCurveName(instance3), EC5Util.convertCurve(namedCurveByOid.getCurve(), namedCurveByOid.getSeed()), EC5Util.convertPoint(namedCurveByOid.getG()), namedCurveByOid.getN(), namedCurveByOid.getH());
                }
            } else if (instance2.isImplicitlyCA()) {
                this.ecSpec = null;
                parsePrivateKey = privateKeyInfo.parsePrivateKey();
                if (parsePrivateKey instanceof ASN1Integer) {
                    instance = org.bouncycastle.asn1.sec.ECPrivateKey.getInstance(parsePrivateKey);
                    this.d = instance.getKey();
                    this.publicKey = instance.getPublicKey();
                    return;
                }
                positiveValue = ASN1Integer.getInstance(parsePrivateKey).getValue();
            } else {
                X9ECParameters instance4 = X9ECParameters.getInstance(instance2.getParameters());
                eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(instance4.getCurve(), instance4.getSeed()), EC5Util.convertPoint(instance4.getG()), instance4.getN(), instance4.getH().intValue());
            }
            this.ecSpec = eCParameterSpec;
            parsePrivateKey = privateKeyInfo.parsePrivateKey();
            if (parsePrivateKey instanceof ASN1Integer) {
                instance = org.bouncycastle.asn1.sec.ECPrivateKey.getInstance(parsePrivateKey);
                this.d = instance.getKey();
                this.publicKey = instance.getPublicKey();
                return;
            }
            positiveValue = ASN1Integer.getInstance(parsePrivateKey).getValue();
        }
        this.d = positiveValue;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        populateFromPrivKeyInfo(PrivateKeyInfo.getInstance(ASN1Primitive.fromByteArray((byte[]) objectInputStream.readObject())));
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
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
        if (!(obj instanceof BCECGOST3410_2012PrivateKey)) {
            return false;
        }
        BCECGOST3410_2012PrivateKey bCECGOST3410_2012PrivateKey = (BCECGOST3410_2012PrivateKey) obj;
        if (getD().equals(bCECGOST3410_2012PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410_2012PrivateKey.engineGetSpec())) {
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
        r12 = this;
        r0 = r12.d;
        r0 = r0.bitLength();
        r1 = 0;
        r2 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r0 <= r2) goto L_0x000d;
    L_0x000b:
        r0 = 1;
        goto L_0x000e;
    L_0x000d:
        r0 = 0;
    L_0x000e:
        if (r0 == 0) goto L_0x0013;
    L_0x0010:
        r2 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_512;
        goto L_0x0015;
    L_0x0013:
        r2 = org.bouncycastle.asn1.rosstandart.RosstandartObjectIdentifiers.id_tc26_gost_3410_12_256;
    L_0x0015:
        if (r0 == 0) goto L_0x001a;
    L_0x0017:
        r0 = 64;
        goto L_0x001c;
    L_0x001a:
        r0 = 32;
    L_0x001c:
        r3 = r12.gostParams;
        r4 = "DER";
        r5 = 0;
        if (r3 == 0) goto L_0x0043;
    L_0x0023:
        r3 = new byte[r0];
        r6 = r12.getS();
        r12.extractBytes(r3, r0, r1, r6);
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x0042 }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x0042 }
        r6 = r12.gostParams;	 Catch:{ IOException -> 0x0042 }
        r1.<init>(r2, r6);	 Catch:{ IOException -> 0x0042 }
        r2 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x0042 }
        r2.<init>(r3);	 Catch:{ IOException -> 0x0042 }
        r0.<init>(r1, r2);	 Catch:{ IOException -> 0x0042 }
        r0 = r0.getEncoded(r4);	 Catch:{ IOException -> 0x0042 }
        return r0;
    L_0x0042:
        return r5;
    L_0x0043:
        r0 = r12.ecSpec;
        r1 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r1 == 0) goto L_0x0068;
    L_0x0049:
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0);
        if (r0 != 0) goto L_0x0062;
    L_0x0055:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r1 = r12.ecSpec;
        r1 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r1;
        r1 = r1.getName();
        r0.<init>(r1);
    L_0x0062:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1.<init>(r0);
        goto L_0x00bb;
    L_0x0068:
        if (r0 != 0) goto L_0x007c;
    L_0x006a:
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r0 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r1.<init>(r0);
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r3 = r12.getS();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r5, r3);
        goto L_0x00cb;
    L_0x007c:
        r0 = r0.getCurve();
        r7 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0);
        r0 = new org.bouncycastle.asn1.x9.X9ECParameters;
        r8 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r1 = r12.ecSpec;
        r1 = r1.getGenerator();
        r1 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r7, r1);
        r3 = r12.withCompression;
        r8.<init>(r1, r3);
        r1 = r12.ecSpec;
        r9 = r1.getOrder();
        r1 = r12.ecSpec;
        r1 = r1.getCofactor();
        r10 = (long) r1;
        r10 = java.math.BigInteger.valueOf(r10);
        r1 = r12.ecSpec;
        r1 = r1.getCurve();
        r11 = r1.getSeed();
        r6 = r0;
        r6.<init>(r7, r8, r9, r10, r11);
        r1 = new org.bouncycastle.asn1.x9.X962Parameters;
        r1.<init>(r0);
    L_0x00bb:
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r3 = r12.ecSpec;
        r3 = r3.getOrder();
        r6 = r12.getS();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r3, r6);
    L_0x00cb:
        r3 = r12.publicKey;
        if (r3 == 0) goto L_0x00db;
    L_0x00cf:
        r3 = new org.bouncycastle.asn1.sec.ECPrivateKey;
        r6 = r12.getS();
        r7 = r12.publicKey;
        r3.<init>(r0, r6, r7, r1);
        goto L_0x00e4;
    L_0x00db:
        r3 = new org.bouncycastle.asn1.sec.ECPrivateKey;
        r6 = r12.getS();
        r3.<init>(r0, r6, r1);
    L_0x00e4:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x00fb }
        r6 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00fb }
        r1 = r1.toASN1Primitive();	 Catch:{ IOException -> 0x00fb }
        r6.<init>(r2, r1);	 Catch:{ IOException -> 0x00fb }
        r1 = r3.toASN1Primitive();	 Catch:{ IOException -> 0x00fb }
        r0.<init>(r6, r1);	 Catch:{ IOException -> 0x00fb }
        r0 = r0.getEncoded(r4);	 Catch:{ IOException -> 0x00fb }
        return r0;
    L_0x00fb:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost12.BCECGOST3410_2012PrivateKey.getEncoded():byte[]");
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
