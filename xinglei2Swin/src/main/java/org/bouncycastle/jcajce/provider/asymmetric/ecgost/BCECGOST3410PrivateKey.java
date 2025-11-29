package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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

public class BCECGOST3410PrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier, ECPointEncoder {
    static final long serialVersionUID = 7245981689601667138L;
    private String algorithm = "ECGOST3410";
    private transient PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient ASN1Encodable gostParams;
    private transient DERBitString publicKey;
    private boolean withCompression;

    protected BCECGOST3410PrivateKey() {
    }

    public BCECGOST3410PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters) {
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        this.ecSpec = null;
    }

    public BCECGOST3410PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, BCECGOST3410PublicKey bCECGOST3410PublicKey, ECParameterSpec eCParameterSpec) {
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        if (eCParameterSpec == null) {
            ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
            eCParameterSpec = new ECParameterSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), EC5Util.convertPoint(parameters.getG()), parameters.getN(), parameters.getH().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.gostParams = bCECGOST3410PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410PublicKey);
    }

    public BCECGOST3410PrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, BCECGOST3410PublicKey bCECGOST3410PublicKey, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        this.algorithm = str;
        this.d = eCPrivateKeyParameters.getD();
        if (eCParameterSpec == null) {
            ECDomainParameters parameters = eCPrivateKeyParameters.getParameters();
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), EC5Util.convertPoint(parameters.getG()), parameters.getN(), parameters.getH().intValue());
        } else {
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), EC5Util.convertPoint(eCParameterSpec.getG()), eCParameterSpec.getN(), eCParameterSpec.getH().intValue());
        }
        this.gostParams = bCECGOST3410PublicKey.getGostParams();
        this.publicKey = getPublicKeyDetails(bCECGOST3410PublicKey);
    }

    public BCECGOST3410PrivateKey(ECPrivateKey eCPrivateKey) {
        this.d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
    }

    public BCECGOST3410PrivateKey(ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
    }

    BCECGOST3410PrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        populateFromPrivKeyInfo(privateKeyInfo);
    }

    public BCECGOST3410PrivateKey(BCECGOST3410PrivateKey bCECGOST3410PrivateKey) {
        this.d = bCECGOST3410PrivateKey.d;
        this.ecSpec = bCECGOST3410PrivateKey.ecSpec;
        this.withCompression = bCECGOST3410PrivateKey.withCompression;
        this.attrCarrier = bCECGOST3410PrivateKey.attrCarrier;
        this.publicKey = bCECGOST3410PrivateKey.publicKey;
        this.gostParams = bCECGOST3410PrivateKey.gostParams;
    }

    public BCECGOST3410PrivateKey(org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec) {
        this.d = eCPrivateKeySpec.getD();
        this.ecSpec = eCPrivateKeySpec.getParams() != null ? EC5Util.convertSpec(EC5Util.convertCurve(eCPrivateKeySpec.getParams().getCurve(), eCPrivateKeySpec.getParams().getSeed()), eCPrivateKeySpec.getParams()) : null;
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

    private org.bouncycastle.asn1.DERBitString getPublicKeyDetails(org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PublicKey r1) {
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PrivateKey.getPublicKeyDetails(org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PublicKey):org.bouncycastle.asn1.DERBitString");
    }

    private void populateFromPrivKeyInfo(PrivateKeyInfo privateKeyInfo) throws IOException {
        BigInteger positiveValue;
        ASN1Encodable parameters = privateKeyInfo.getPrivateKeyAlgorithm().getParameters();
        ASN1Primitive toASN1Primitive = parameters.toASN1Primitive();
        ASN1Encodable parsePrivateKey;
        if ((toASN1Primitive instanceof ASN1Sequence) && (ASN1Sequence.getInstance(toASN1Primitive).size() == 2 || ASN1Sequence.getInstance(toASN1Primitive).size() == 3)) {
            GOST3410PublicKeyAlgParameters instance = GOST3410PublicKeyAlgParameters.getInstance(parameters);
            this.gostParams = instance;
            org.bouncycastle.jce.spec.ECParameterSpec parameterSpec = ECGOST3410NamedCurveTable.getParameterSpec(ECGOST3410NamedCurves.getName(instance.getPublicKeyParamSet()));
            this.ecSpec = new ECNamedCurveSpec(ECGOST3410NamedCurves.getName(instance.getPublicKeyParamSet()), EC5Util.convertCurve(parameterSpec.getCurve(), parameterSpec.getSeed()), EC5Util.convertPoint(parameterSpec.getG()), parameterSpec.getN(), parameterSpec.getH());
            parsePrivateKey = privateKeyInfo.parsePrivateKey();
            if (parsePrivateKey instanceof ASN1Integer) {
                positiveValue = ASN1Integer.getInstance(parsePrivateKey).getPositiveValue();
            } else {
                byte[] octets = ASN1OctetString.getInstance(parsePrivateKey).getOctets();
                byte[] bArr = new byte[octets.length];
                for (int i = 0; i != octets.length; i++) {
                    bArr[i] = octets[(octets.length - 1) - i];
                }
                positiveValue = new BigInteger(1, bArr);
            }
        } else {
            ECParameterSpec eCParameterSpec;
            org.bouncycastle.asn1.sec.ECPrivateKey instance2;
            X962Parameters instance3 = X962Parameters.getInstance(parameters);
            if (instance3.isNamedCurve()) {
                ASN1ObjectIdentifier instance4 = ASN1ObjectIdentifier.getInstance(instance3.getParameters());
                X9ECParameters namedCurveByOid = ECUtil.getNamedCurveByOid(instance4);
                if (namedCurveByOid != null) {
                    ECParameterSpec eCNamedCurveSpec = new ECNamedCurveSpec(ECUtil.getCurveName(instance4), EC5Util.convertCurve(namedCurveByOid.getCurve(), namedCurveByOid.getSeed()), EC5Util.convertPoint(namedCurveByOid.getG()), namedCurveByOid.getN(), namedCurveByOid.getH());
                } else {
                    throw new IllegalStateException();
                }
            } else if (instance3.isImplicitlyCA()) {
                eCParameterSpec = null;
            } else {
                X9ECParameters instance5 = X9ECParameters.getInstance(instance3.getParameters());
                this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(instance5.getCurve(), instance5.getSeed()), EC5Util.convertPoint(instance5.getG()), instance5.getN(), instance5.getH().intValue());
                parsePrivateKey = privateKeyInfo.parsePrivateKey();
                if (parsePrivateKey instanceof ASN1Integer) {
                    instance2 = org.bouncycastle.asn1.sec.ECPrivateKey.getInstance(parsePrivateKey);
                    this.d = instance2.getKey();
                    this.publicKey = instance2.getPublicKey();
                    return;
                }
                positiveValue = ASN1Integer.getInstance(parsePrivateKey).getValue();
            }
            this.ecSpec = eCParameterSpec;
            parsePrivateKey = privateKeyInfo.parsePrivateKey();
            if (parsePrivateKey instanceof ASN1Integer) {
                instance2 = org.bouncycastle.asn1.sec.ECPrivateKey.getInstance(parsePrivateKey);
                this.d = instance2.getKey();
                this.publicKey = instance2.getPublicKey();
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
        if (!(obj instanceof BCECGOST3410PrivateKey)) {
            return false;
        }
        BCECGOST3410PrivateKey bCECGOST3410PrivateKey = (BCECGOST3410PrivateKey) obj;
        if (getD().equals(bCECGOST3410PrivateKey.getD()) && engineGetSpec().equals(bCECGOST3410PrivateKey.engineGetSpec())) {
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
        r0 = r9.gostParams;
        r1 = "DER";
        r2 = 0;
        if (r0 == 0) goto L_0x002c;
    L_0x0007:
        r0 = 32;
        r0 = new byte[r0];
        r3 = 0;
        r4 = r9.getS();
        r9.extractBytes(r0, r3, r4);
        r3 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x002b }
        r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x002b }
        r5 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_2001;	 Catch:{ IOException -> 0x002b }
        r6 = r9.gostParams;	 Catch:{ IOException -> 0x002b }
        r4.<init>(r5, r6);	 Catch:{ IOException -> 0x002b }
        r5 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x002b }
        r5.<init>(r0);	 Catch:{ IOException -> 0x002b }
        r3.<init>(r4, r5);	 Catch:{ IOException -> 0x002b }
        r0 = r3.getEncoded(r1);	 Catch:{ IOException -> 0x002b }
        return r0;
    L_0x002b:
        return r2;
    L_0x002c:
        r0 = r9.ecSpec;
        r3 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r3 == 0) goto L_0x0051;
    L_0x0032:
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0);
        if (r0 != 0) goto L_0x004b;
    L_0x003e:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r3 = r9.ecSpec;
        r3 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r3;
        r3 = r3.getName();
        r0.<init>(r3);
    L_0x004b:
        r3 = new org.bouncycastle.asn1.x9.X962Parameters;
        r3.<init>(r0);
        goto L_0x00a4;
    L_0x0051:
        if (r0 != 0) goto L_0x0065;
    L_0x0053:
        r3 = new org.bouncycastle.asn1.x9.X962Parameters;
        r0 = org.bouncycastle.asn1.DERNull.INSTANCE;
        r3.<init>(r0);
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r4 = r9.getS();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r2, r4);
        goto L_0x00b4;
    L_0x0065:
        r0 = r0.getCurve();
        r4 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0);
        r0 = new org.bouncycastle.asn1.x9.X9ECParameters;
        r5 = new org.bouncycastle.asn1.x9.X9ECPoint;
        r3 = r9.ecSpec;
        r3 = r3.getGenerator();
        r3 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r4, r3);
        r6 = r9.withCompression;
        r5.<init>(r3, r6);
        r3 = r9.ecSpec;
        r6 = r3.getOrder();
        r3 = r9.ecSpec;
        r3 = r3.getCofactor();
        r7 = (long) r3;
        r7 = java.math.BigInteger.valueOf(r7);
        r3 = r9.ecSpec;
        r3 = r3.getCurve();
        r8 = r3.getSeed();
        r3 = r0;
        r3.<init>(r4, r5, r6, r7, r8);
        r3 = new org.bouncycastle.asn1.x9.X962Parameters;
        r3.<init>(r0);
    L_0x00a4:
        r0 = org.bouncycastle.jce.provider.BouncyCastleProvider.CONFIGURATION;
        r4 = r9.ecSpec;
        r4 = r4.getOrder();
        r5 = r9.getS();
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r4, r5);
    L_0x00b4:
        r4 = r9.publicKey;
        if (r4 == 0) goto L_0x00c4;
    L_0x00b8:
        r4 = new org.bouncycastle.asn1.sec.ECPrivateKey;
        r5 = r9.getS();
        r6 = r9.publicKey;
        r4.<init>(r0, r5, r6, r3);
        goto L_0x00cd;
    L_0x00c4:
        r4 = new org.bouncycastle.asn1.sec.ECPrivateKey;
        r5 = r9.getS();
        r4.<init>(r0, r5, r3);
    L_0x00cd:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x00e6 }
        r5 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00e6 }
        r6 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_2001;	 Catch:{ IOException -> 0x00e6 }
        r3 = r3.toASN1Primitive();	 Catch:{ IOException -> 0x00e6 }
        r5.<init>(r6, r3);	 Catch:{ IOException -> 0x00e6 }
        r3 = r4.toASN1Primitive();	 Catch:{ IOException -> 0x00e6 }
        r0.<init>(r5, r3);	 Catch:{ IOException -> 0x00e6 }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x00e6 }
        return r0;
    L_0x00e6:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PrivateKey.getEncoded():byte[]");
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
