package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import org.bouncycastle.crypto.params.GOST3410PublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jce.interfaces.GOST3410Params;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import org.bouncycastle.jce.spec.GOST3410ParameterSpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeySpec;

public class BCGOST3410PublicKey implements GOST3410PublicKey {
    static final long serialVersionUID = -6251023343619275990L;
    private transient GOST3410Params gost3410Spec;
    private BigInteger y;

    BCGOST3410PublicKey(BigInteger bigInteger, GOST3410ParameterSpec gOST3410ParameterSpec) {
        this.y = bigInteger;
        this.gost3410Spec = gOST3410ParameterSpec;
    }

    BCGOST3410PublicKey(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r5.<init>();
        r0 = r6.getAlgorithm();
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters.getInstance(r0);
        r6 = r6.parsePublicKey();	 Catch:{ IOException -> 0x0039 }
        r6 = (org.bouncycastle.asn1.DEROctetString) r6;	 Catch:{ IOException -> 0x0039 }
        r6 = r6.getOctets();	 Catch:{ IOException -> 0x0039 }
        r1 = r6.length;	 Catch:{ IOException -> 0x0039 }
        r1 = new byte[r1];	 Catch:{ IOException -> 0x0039 }
        r2 = 0;	 Catch:{ IOException -> 0x0039 }
    L_0x001d:
        r3 = r6.length;	 Catch:{ IOException -> 0x0039 }
        r4 = 1;	 Catch:{ IOException -> 0x0039 }
        if (r2 == r3) goto L_0x002b;	 Catch:{ IOException -> 0x0039 }
    L_0x0021:
        r3 = r6.length;	 Catch:{ IOException -> 0x0039 }
        r3 = r3 - r4;	 Catch:{ IOException -> 0x0039 }
        r3 = r3 - r2;	 Catch:{ IOException -> 0x0039 }
        r3 = r6[r3];	 Catch:{ IOException -> 0x0039 }
        r1[r2] = r3;	 Catch:{ IOException -> 0x0039 }
        r2 = r2 + 1;	 Catch:{ IOException -> 0x0039 }
        goto L_0x001d;	 Catch:{ IOException -> 0x0039 }
    L_0x002b:
        r6 = new java.math.BigInteger;	 Catch:{ IOException -> 0x0039 }
        r6.<init>(r4, r1);	 Catch:{ IOException -> 0x0039 }
        r5.y = r6;	 Catch:{ IOException -> 0x0039 }
        r6 = org.bouncycastle.jce.spec.GOST3410ParameterSpec.fromPublicKeyAlg(r0);
        r5.gost3410Spec = r6;
        return;
    L_0x0039:
        r6 = new java.lang.IllegalArgumentException;
        r0 = "invalid info structure in GOST3410 public key";
        r6.<init>(r0);
        goto L_0x0042;
    L_0x0041:
        throw r6;
    L_0x0042:
        goto L_0x0041;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.BCGOST3410PublicKey.<init>(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    BCGOST3410PublicKey(GOST3410PublicKeyParameters gOST3410PublicKeyParameters, GOST3410ParameterSpec gOST3410ParameterSpec) {
        this.y = gOST3410PublicKeyParameters.getY();
        this.gost3410Spec = gOST3410ParameterSpec;
    }

    BCGOST3410PublicKey(GOST3410PublicKey gOST3410PublicKey) {
        this.y = gOST3410PublicKey.getY();
        this.gost3410Spec = gOST3410PublicKey.getParameters();
    }

    BCGOST3410PublicKey(GOST3410PublicKeySpec gOST3410PublicKeySpec) {
        this.y = gOST3410PublicKeySpec.getY();
        this.gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec(gOST3410PublicKeySpec.getP(), gOST3410PublicKeySpec.getQ(), gOST3410PublicKeySpec.getA()));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new GOST3410ParameterSpec(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
            return;
        }
        this.gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
        objectInputStream.readObject();
        objectInputStream.readObject();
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
        if (!(obj instanceof BCGOST3410PublicKey)) {
            return false;
        }
        BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
        return this.y.equals(bCGOST3410PublicKey.y) && this.gost3410Spec.equals(bCGOST3410PublicKey.gost3410Spec);
    }

    public String getAlgorithm() {
        return "GOST3410";
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = r9.getY();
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
        r0 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r0 = r0 instanceof org.bouncycastle.jce.spec.GOST3410ParameterSpec;	 Catch:{ IOException -> 0x00ab }
        if (r0 == 0) goto L_0x0095;	 Catch:{ IOException -> 0x00ab }
    L_0x0028:
        r0 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r0 = r0.getEncryptionParamSetOID();	 Catch:{ IOException -> 0x00ab }
        if (r0 == 0) goto L_0x0068;	 Catch:{ IOException -> 0x00ab }
    L_0x0030:
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x00ab }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00ab }
        r3 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_94;	 Catch:{ IOException -> 0x00ab }
        r4 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;	 Catch:{ IOException -> 0x00ab }
        r5 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x00ab }
        r6 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r6 = r6.getPublicKeyParamSetOID();	 Catch:{ IOException -> 0x00ab }
        r5.<init>(r6);	 Catch:{ IOException -> 0x00ab }
        r6 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x00ab }
        r7 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r7 = r7.getDigestParamSetOID();	 Catch:{ IOException -> 0x00ab }
        r6.<init>(r7);	 Catch:{ IOException -> 0x00ab }
        r7 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x00ab }
        r8 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r8 = r8.getEncryptionParamSetOID();	 Catch:{ IOException -> 0x00ab }
        r7.<init>(r8);	 Catch:{ IOException -> 0x00ab }
        r4.<init>(r5, r6, r7);	 Catch:{ IOException -> 0x00ab }
        r1.<init>(r3, r4);	 Catch:{ IOException -> 0x00ab }
        r3 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x00ab }
        r3.<init>(r2);	 Catch:{ IOException -> 0x00ab }
        r0.<init>(r1, r3);	 Catch:{ IOException -> 0x00ab }
        goto L_0x00a6;	 Catch:{ IOException -> 0x00ab }
    L_0x0068:
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x00ab }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00ab }
        r3 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_94;	 Catch:{ IOException -> 0x00ab }
        r4 = new org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;	 Catch:{ IOException -> 0x00ab }
        r5 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x00ab }
        r6 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r6 = r6.getPublicKeyParamSetOID();	 Catch:{ IOException -> 0x00ab }
        r5.<init>(r6);	 Catch:{ IOException -> 0x00ab }
        r6 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;	 Catch:{ IOException -> 0x00ab }
        r7 = r9.gost3410Spec;	 Catch:{ IOException -> 0x00ab }
        r7 = r7.getDigestParamSetOID();	 Catch:{ IOException -> 0x00ab }
        r6.<init>(r7);	 Catch:{ IOException -> 0x00ab }
        r4.<init>(r5, r6);	 Catch:{ IOException -> 0x00ab }
        r1.<init>(r3, r4);	 Catch:{ IOException -> 0x00ab }
        r3 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x00ab }
        r3.<init>(r2);	 Catch:{ IOException -> 0x00ab }
        r0.<init>(r1, r3);	 Catch:{ IOException -> 0x00ab }
        goto L_0x00a6;	 Catch:{ IOException -> 0x00ab }
    L_0x0095:
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x00ab }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x00ab }
        r3 = org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers.gostR3410_94;	 Catch:{ IOException -> 0x00ab }
        r1.<init>(r3);	 Catch:{ IOException -> 0x00ab }
        r3 = new org.bouncycastle.asn1.DEROctetString;	 Catch:{ IOException -> 0x00ab }
        r3.<init>(r2);	 Catch:{ IOException -> 0x00ab }
        r0.<init>(r1, r3);	 Catch:{ IOException -> 0x00ab }
    L_0x00a6:
        r0 = org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil.getEncodedSubjectPublicKeyInfo(r0);	 Catch:{ IOException -> 0x00ab }
        return r0;
    L_0x00ab:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.gost.BCGOST3410PublicKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "X.509";
    }

    public GOST3410Params getParameters() {
        return this.gost3410Spec;
    }

    public BigInteger getY() {
        return this.y;
    }

    public int hashCode() {
        return this.y.hashCode() ^ this.gost3410Spec.hashCode();
    }

    public String toString() {
        try {
            return GOSTUtil.publicKeyToString("GOST3410", this.y, ((GOST3410PublicKeyParameters) GOST3410Util.generatePublicKeyParameter(this)).getParameters());
        } catch (InvalidKeyException e) {
            throw new IllegalStateException(e.getMessage());
        }
    }
}
