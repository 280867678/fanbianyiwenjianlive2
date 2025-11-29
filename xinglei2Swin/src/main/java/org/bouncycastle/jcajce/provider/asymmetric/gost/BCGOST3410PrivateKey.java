package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.GOST3410PrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.GOST3410Params;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.spec.GOST3410ParameterSpec;
import org.bouncycastle.jce.spec.GOST3410PrivateKeySpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;

public class BCGOST3410PrivateKey implements GOST3410PrivateKey, PKCS12BagAttributeCarrier {
    static final long serialVersionUID = 8581661527592305464L;
    private transient PKCS12BagAttributeCarrier attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient GOST3410Params gost3410Spec;
    private BigInteger x;

    protected BCGOST3410PrivateKey() {
    }

    BCGOST3410PrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        BigInteger positiveValue;
        GOST3410PublicKeyAlgParameters instance = GOST3410PublicKeyAlgParameters.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
        ASN1Encodable parsePrivateKey = privateKeyInfo.parsePrivateKey();
        if (parsePrivateKey instanceof ASN1Integer) {
            positiveValue = ASN1Integer.getInstance(parsePrivateKey).getPositiveValue();
        } else {
            byte[] octets = ASN1OctetString.getInstance(privateKeyInfo.parsePrivateKey()).getOctets();
            byte[] bArr = new byte[octets.length];
            for (int i = 0; i != octets.length; i++) {
                bArr[i] = octets[(octets.length - 1) - i];
            }
            positiveValue = new BigInteger(1, bArr);
        }
        this.x = positiveValue;
        this.gost3410Spec = GOST3410ParameterSpec.fromPublicKeyAlg(instance);
    }

    BCGOST3410PrivateKey(GOST3410PrivateKeyParameters gOST3410PrivateKeyParameters, GOST3410ParameterSpec gOST3410ParameterSpec) {
        this.x = gOST3410PrivateKeyParameters.getX();
        this.gost3410Spec = gOST3410ParameterSpec;
        if (gOST3410ParameterSpec == null) {
            throw new IllegalArgumentException("spec is null");
        }
    }

    BCGOST3410PrivateKey(GOST3410PrivateKey gOST3410PrivateKey) {
        this.x = gOST3410PrivateKey.getX();
        this.gost3410Spec = gOST3410PrivateKey.getParameters();
    }

    BCGOST3410PrivateKey(GOST3410PrivateKeySpec gOST3410PrivateKeySpec) {
        this.x = gOST3410PrivateKeySpec.getX();
        this.gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec(gOST3410PrivateKeySpec.getP(), gOST3410PrivateKeySpec.getQ(), gOST3410PrivateKeySpec.getA()));
    }

    private boolean compareObj(Object obj, Object obj2) {
        return obj == obj2 ? true : obj == null ? false : obj.equals(obj2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new GOST3410ParameterSpec(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
        } else {
            this.gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
            objectInputStream.readObject();
            objectInputStream.readObject();
        }
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object publicKeyParamSetOID;
        objectOutputStream.defaultWriteObject();
        if (this.gost3410Spec.getPublicKeyParamSetOID() != null) {
            publicKeyParamSetOID = this.gost3410Spec.getPublicKeyParamSetOID();
        } else {
            objectOutputStream.writeObject(null);
            objectOutputStream.writeObject(this.gost3410Spec.getPublicKeyParameters().getP());
            objectOutputStream.writeObject(this.gost3410Spec.getPublicKeyParameters().getQ());
            publicKeyParamSetOID = this.gost3410Spec.getPublicKeyParameters().getA();
        }
        objectOutputStream.writeObject(publicKeyParamSetOID);
        objectOutputStream.writeObject(this.gost3410Spec.getDigestParamSetOID());
        objectOutputStream.writeObject(this.gost3410Spec.getEncryptionParamSetOID());
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof GOST3410PrivateKey)) {
            return false;
        }
        GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) obj;
        if (getX().equals(gOST3410PrivateKey.getX()) && getParameters().getPublicKeyParameters().equals(gOST3410PrivateKey.getParameters().getPublicKeyParameters()) && getParameters().getDigestParamSetOID().equals(gOST3410PrivateKey.getParameters().getDigestParamSetOID()) && compareObj(getParameters().getEncryptionParamSetOID(), gOST3410PrivateKey.getParameters().getEncryptionParamSetOID())) {
            z = true;
        }
        return z;
    }

    public String getAlgorithm() {
        return "GOST3410";
    }

    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return this.attrCarrier.getBagAttribute(aSN1ObjectIdentifier);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.getX();
        r0 = r0.toByteArray();
        r1 = 0;
        r2 = r0[r1];
        if (r2 != 0) goto L_0x0011;
    L_0x000d:
        r2 = r0.length;
        r2 = r2 + -1;
        goto L_0x0012;
    L_0x0011:
        r2 = r0.length;
    L_0x0012:
        r2 = new byte[r2];
    L_0x0014:
        r3 = r2.length;
        if (r1 == r3) goto L_0x0022;
    L_0x0017:
        r3 = r0.length;
        r3 = r3 + -1;
        r3 = r3 - r1;
        r3 = r0[r3];
        r2[r1] = r3;
        r1 = r1 + 1;
        goto L_0x0014;
    L_0x0022:
        r0 = r8.gost3410Spec;	 Catch:{ IOException -> 0x006d }
        r0 = r0 instanceof org.bouncycastle.jce.spec.GOST3410ParameterSpec;	 Catch:{ IOException -> 0x006d }
        if (r0 == 0) goto L_0x0055;	 Catch:{ IOException -> 0x006d }
    L_0x0028:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x006d }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x006d }
        r3 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_94;	 Catch:{ IOException -> 0x006d }
        r4 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;	 Catch:{ IOException -> 0x006d }
        r5 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x006d }
        r6 = r8.gost3410Spec;	 Catch:{ IOException -> 0x006d }
        r6 = r6.getPublicKeyParamSetOID();	 Catch:{ IOException -> 0x006d }
        r5.<init>(r6);	 Catch:{ IOException -> 0x006d }
        r6 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x006d }
        r7 = r8.gost3410Spec;	 Catch:{ IOException -> 0x006d }
        r7 = r7.getDigestParamSetOID();	 Catch:{ IOException -> 0x006d }
        r6.<init>(r7);	 Catch:{ IOException -> 0x006d }
        r4.<init>(r5, r6);	 Catch:{ IOException -> 0x006d }
        r1.<init>(r3, r4);	 Catch:{ IOException -> 0x006d }
        r3 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x006d }
        r3.<init>(r2);	 Catch:{ IOException -> 0x006d }
        r0.<init>(r1, r3);	 Catch:{ IOException -> 0x006d }
        goto L_0x0066;	 Catch:{ IOException -> 0x006d }
    L_0x0055:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x006d }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x006d }
        r3 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_94;	 Catch:{ IOException -> 0x006d }
        r1.<init>(r3);	 Catch:{ IOException -> 0x006d }
        r3 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x006d }
        r3.<init>(r2);	 Catch:{ IOException -> 0x006d }
        r0.<init>(r1, r3);	 Catch:{ IOException -> 0x006d }
    L_0x0066:
        r1 = "DER";	 Catch:{ IOException -> 0x006d }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x006d }
        return r0;
    L_0x006d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.BCGOST3410PrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public GOST3410Params getParameters() {
        return this.gost3410Spec;
    }

    public BigInteger getX() {
        return this.x;
    }

    public int hashCode() {
        return getX().hashCode() ^ this.gost3410Spec.hashCode();
    }

    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
    }

    public String toString() {
        try {
            return GOSTUtil.privateKeyToString("GOST3410", this.x, ((GOST3410PrivateKeyParameters) GOST3410Util.generatePrivateKeyParameter(this)).getParameters());
        } catch (InvalidKeyException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
