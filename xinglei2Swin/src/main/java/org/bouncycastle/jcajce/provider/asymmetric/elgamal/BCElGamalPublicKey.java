package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;
import org.bouncycastle.jce.spec.ElGamalPublicKeySpec;

public class BCElGamalPublicKey implements ElGamalPublicKey, DHPublicKey {
    static final long serialVersionUID = 8712728417091216948L;
    private transient ElGamalParameterSpec elSpec;
    private BigInteger y;

    BCElGamalPublicKey(BigInteger bigInteger, ElGamalParameterSpec elGamalParameterSpec) {
        this.y = bigInteger;
        this.elSpec = elGamalParameterSpec;
    }

    BCElGamalPublicKey(DHPublicKey dHPublicKey) {
        this.y = dHPublicKey.getY();
        this.elSpec = new ElGamalParameterSpec(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    BCElGamalPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.y = dHPublicKeySpec.getY();
        this.elSpec = new ElGamalParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    BCElGamalPublicKey(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r2.<init>();
        r0 = r3.getAlgorithm();
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.oiw.ElGamalParameter.getInstance(r0);
        r3 = r3.parsePublicKey();	 Catch:{ IOException -> 0x002b }
        r3 = (org.bouncycastle.asn1.ASN1Integer) r3;	 Catch:{ IOException -> 0x002b }
        r3 = r3.getValue();
        r2.y = r3;
        r3 = new org.bouncycastle.jce.spec.ElGamalParameterSpec;
        r1 = r0.getP();
        r0 = r0.getG();
        r3.<init>(r1, r0);
        r2.elSpec = r3;
        return;
    L_0x002b:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "invalid info structure in DSA public key";
        r3.<init>(r0);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.elgamal.BCElGamalPublicKey.<init>(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    BCElGamalPublicKey(ElGamalPublicKeyParameters elGamalPublicKeyParameters) {
        this.y = elGamalPublicKeyParameters.getY();
        this.elSpec = new ElGamalParameterSpec(elGamalPublicKeyParameters.getParameters().getP(), elGamalPublicKeyParameters.getParameters().getG());
    }

    BCElGamalPublicKey(ElGamalPublicKey elGamalPublicKey) {
        this.y = elGamalPublicKey.getY();
        this.elSpec = elGamalPublicKey.getParameters();
    }

    BCElGamalPublicKey(ElGamalPublicKeySpec elGamalPublicKeySpec) {
        this.y = elGamalPublicKeySpec.getY();
        this.elSpec = new ElGamalParameterSpec(elGamalPublicKeySpec.getParams().getP(), elGamalPublicKeySpec.getParams().getG());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.elSpec = new ElGamalParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.elSpec.getP());
        objectOutputStream.writeObject(this.elSpec.getG());
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        if (getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL()) {
            z = true;
        }
        return z;
    }

    public String getAlgorithm() {
        return "ElGamal";
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x002b }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x002b }
        r2 = org.bouncycastle.asn1.oiw.OIWObjectIdentifiers.elGamalAlgorithm;	 Catch:{ IOException -> 0x002b }
        r3 = new org.bouncycastle.asn1.oiw.ElGamalParameter;	 Catch:{ IOException -> 0x002b }
        r4 = r6.elSpec;	 Catch:{ IOException -> 0x002b }
        r4 = r4.getP();	 Catch:{ IOException -> 0x002b }
        r5 = r6.elSpec;	 Catch:{ IOException -> 0x002b }
        r5 = r5.getG();	 Catch:{ IOException -> 0x002b }
        r3.<init>(r4, r5);	 Catch:{ IOException -> 0x002b }
        r1.<init>(r2, r3);	 Catch:{ IOException -> 0x002b }
        r2 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x002b }
        r3 = r6.y;	 Catch:{ IOException -> 0x002b }
        r2.<init>(r3);	 Catch:{ IOException -> 0x002b }
        r0.<init>(r1, r2);	 Catch:{ IOException -> 0x002b }
        r1 = "DER";	 Catch:{ IOException -> 0x002b }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x002b }
        return r0;
    L_0x002b:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.elgamal.BCElGamalPublicKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "X.509";
    }

    public ElGamalParameterSpec getParameters() {
        return this.elSpec;
    }

    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.getP(), this.elSpec.getG());
    }

    public BigInteger getY() {
        return this.y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }
}
