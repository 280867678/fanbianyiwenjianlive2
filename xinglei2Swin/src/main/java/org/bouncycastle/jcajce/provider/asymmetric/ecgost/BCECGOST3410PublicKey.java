package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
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

public class BCECGOST3410PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey, ECPointEncoder {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm = "ECGOST3410";
    private transient ECPublicKeyParameters ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient ASN1Encodable gostParams;
    private boolean withCompression;

    public BCECGOST3410PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters) {
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        this.ecSpec = null;
    }

    public BCECGOST3410PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        if (parameters instanceof ECGOST3410Parameters) {
            ECGOST3410Parameters eCGOST3410Parameters = (ECGOST3410Parameters) parameters;
            this.gostParams = new GOST3410PublicKeyAlgParameters(eCGOST3410Parameters.getPublicKeyParamSet(), eCGOST3410Parameters.getDigestParamSet(), eCGOST3410Parameters.getEncryptionParamSet());
        }
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCECGOST3410PublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec) {
        ECDomainParameters parameters = eCPublicKeyParameters.getParameters();
        this.algorithm = str;
        this.ecPublicKey = eCPublicKeyParameters;
        this.ecSpec = eCParameterSpec == null ? createSpec(EC5Util.convertCurve(parameters.getCurve(), parameters.getSeed()), parameters) : EC5Util.convertSpec(EC5Util.convertCurve(eCParameterSpec.getCurve(), eCParameterSpec.getSeed()), eCParameterSpec);
    }

    public BCECGOST3410PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = eCPublicKey.getAlgorithm();
        this.ecSpec = eCPublicKey.getParams();
        this.ecPublicKey = new ECPublicKeyParameters(EC5Util.convertPoint(this.ecSpec, eCPublicKey.getW()), EC5Util.getDomainParameters(null, eCPublicKey.getParams()));
    }

    public BCECGOST3410PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.ecSpec = eCPublicKeySpec.getParams();
        this.ecPublicKey = new ECPublicKeyParameters(EC5Util.convertPoint(this.ecSpec, eCPublicKeySpec.getW()), EC5Util.getDomainParameters(null, eCPublicKeySpec.getParams()));
    }

    BCECGOST3410PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        populateFromPubKeyInfo(subjectPublicKeyInfo);
    }

    public BCECGOST3410PublicKey(BCECGOST3410PublicKey bCECGOST3410PublicKey) {
        this.ecPublicKey = bCECGOST3410PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410PublicKey.ecSpec;
        this.withCompression = bCECGOST3410PublicKey.withCompression;
        this.gostParams = bCECGOST3410PublicKey.gostParams;
    }

    public BCECGOST3410PublicKey(org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec, ProviderConfiguration providerConfiguration) {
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

    private void populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r11.getPublicKeyData();
        r1 = "ECGOST3410";
        r10.algorithm = r1;
        r0 = r0.getBytes();	 Catch:{ IOException -> 0x0099 }
        r0 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r0);	 Catch:{ IOException -> 0x0099 }
        r0 = (org.bouncycastle.asn1.ASN1OctetString) r0;	 Catch:{ IOException -> 0x0099 }
        r0 = r0.getOctets();
        r1 = 65;
        r1 = new byte[r1];
        r2 = 0;
        r3 = 4;
        r1[r2] = r3;
        r2 = 1;
    L_0x001f:
        r3 = 32;
        if (r2 > r3) goto L_0x0033;
    L_0x0023:
        r3 = r3 - r2;
        r3 = r0[r3];
        r1[r2] = r3;
        r3 = r2 + 32;
        r4 = 64 - r2;
        r4 = r0[r4];
        r1[r3] = r4;
        r2 = r2 + 1;
        goto L_0x001f;
    L_0x0033:
        r0 = r11.getAlgorithm();
        r0 = r0.getParameters();
        r0 = r0 instanceof org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r11 = r11.getAlgorithm();
        r11 = r11.getParameters();
        if (r0 == 0) goto L_0x004e;
    L_0x0047:
        r11 = org.bouncycastle.asn1.ASN1ObjectIdentifier.getInstance(r11);
        r10.gostParams = r11;
        goto L_0x0058;
    L_0x004e:
        r11 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r11);
        r10.gostParams = r11;
        r11 = r11.getPublicKeyParamSet();
    L_0x0058:
        r0 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getName(r11);
        r0 = org.bouncycastle.jce.ECGOST3410NamedCurveTable.getParameterSpec(r0);
        r2 = r0.getCurve();
        r3 = r0.getSeed();
        r6 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r2, r3);
        r3 = new org.bouncycastle.crypto.params.ECPublicKeyParameters;
        r1 = r2.decodePoint(r1);
        r2 = 0;
        r2 = org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil.getDomainParameters(r2, r0);
        r3.<init>(r1, r2);
        r10.ecPublicKey = r3;
        r1 = new org.bouncycastle.jce.spec.ECNamedCurveSpec;
        r5 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getName(r11);
        r11 = r0.getG();
        r7 = org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r11);
        r8 = r0.getN();
        r9 = r0.getH();
        r4 = r1;
        r4.<init>(r5, r6, r7, r8, r9);
        r10.ecSpec = r1;
        return;
    L_0x0099:
        r11 = new java.lang.IllegalArgumentException;
        r0 = "error recovering public key";
        r11.<init>(r0);
        goto L_0x00a2;
    L_0x00a1:
        throw r11;
    L_0x00a2:
        goto L_0x00a1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PublicKey.populateFromPubKeyInfo(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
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
        if (!(obj instanceof BCECGOST3410PublicKey)) {
            return false;
        }
        BCECGOST3410PublicKey bCECGOST3410PublicKey = (BCECGOST3410PublicKey) obj;
        if (this.ecPublicKey.getQ().equals(bCECGOST3410PublicKey.ecPublicKey.getQ()) && engineGetSpec().equals(bCECGOST3410PublicKey.engineGetSpec())) {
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
        r0 = r7.getGostParams();
        if (r0 != 0) goto L_0x005e;
    L_0x0006:
        r0 = r7.ecSpec;
        r1 = r0 instanceof org.bouncycastle.jce.spec.ECNamedCurveSpec;
        if (r1 == 0) goto L_0x001e;
    L_0x000c:
        r1 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
        r0 = (org.bouncycastle.jce.spec.ECNamedCurveSpec) r0;
        r0 = r0.getName();
        r0 = org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves.getOID(r0);
        r2 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3411_94_CryptoProParamSet;
        r1.<init>(r0, r2);
        goto L_0x005f;
    L_0x001e:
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
        goto L_0x005f;
    L_0x005e:
        r1 = r0;
    L_0x005f:
        r0 = r7.ecPublicKey;
        r0 = r0.getQ();
        r0 = r0.getAffineXCoord();
        r0 = r0.toBigInteger();
        r2 = r7.ecPublicKey;
        r2 = r2.getQ();
        r2 = r2.getAffineYCoord();
        r2 = r2.toBigInteger();
        r3 = 64;
        r3 = new byte[r3];
        r4 = 0;
        r7.extractBytes(r3, r4, r0);
        r0 = 32;
        r7.extractBytes(r3, r0, r2);
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x009e }
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x009e }
        r4 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_2001;	 Catch:{ IOException -> 0x009e }
        r2.<init>(r4, r1);	 Catch:{ IOException -> 0x009e }
        r1 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x009e }
        r1.<init>(r3);	 Catch:{ IOException -> 0x009e }
        r0.<init>(r2, r1);	 Catch:{ IOException -> 0x009e }
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(r0);
        return r0;
    L_0x009e:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.ecgost.BCECGOST3410PublicKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "X.509";
    }

    ASN1Encodable getGostParams() {
        if (this.gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof ECNamedCurveSpec) {
                this.gostParams = new GOST3410PublicKeyAlgParameters(ECGOST3410NamedCurves.getOID(((ECNamedCurveSpec) eCParameterSpec).getName()), CryptoProObjectIdentifiers.gostR3411_94_CryptoProParamSet);
            }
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
