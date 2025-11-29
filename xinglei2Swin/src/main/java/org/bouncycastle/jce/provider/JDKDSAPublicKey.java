package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;
import org.bouncycastle.util.Strings;

public class JDKDSAPublicKey implements DSAPublicKey {
    private static final long serialVersionUID = 1752452449903495175L;
    private DSAParams dsaSpec;
    private BigInteger y;

    JDKDSAPublicKey(BigInteger bigInteger, DSAParameterSpec dSAParameterSpec) {
        this.y = bigInteger;
        this.dsaSpec = dSAParameterSpec;
    }

    JDKDSAPublicKey(DSAPublicKey dSAPublicKey) {
        this.y = dSAPublicKey.getY();
        this.dsaSpec = dSAPublicKey.getParams();
    }

    JDKDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec) {
        this.y = dSAPublicKeySpec.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
    }

    JDKDSAPublicKey(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = r4.parsePublicKey();	 Catch:{ IOException -> 0x003d }
        r0 = (org.bouncycastle.asn1.ASN1Integer) r0;	 Catch:{ IOException -> 0x003d }
        r0 = r0.getValue();
        r3.y = r0;
        r0 = r4.getAlgorithm();
        r0 = r0.getParameters();
        r0 = r3.isNotNull(r0);
        if (r0 == 0) goto L_0x003c;
    L_0x001d:
        r4 = r4.getAlgorithm();
        r4 = r4.getParameters();
        r4 = org.bouncycastle.asn1.x509.DSAParameter.getInstance(r4);
        r0 = new java.security.spec.DSAParameterSpec;
        r1 = r4.getP();
        r2 = r4.getQ();
        r4 = r4.getG();
        r0.<init>(r1, r2, r4);
        r3.dsaSpec = r0;
    L_0x003c:
        return;
    L_0x003d:
        r4 = new java.lang.IllegalArgumentException;
        r0 = "invalid info structure in DSA public key";
        r4.<init>(r0);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JDKDSAPublicKey.<init>(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    JDKDSAPublicKey(DSAPublicKeyParameters dSAPublicKeyParameters) {
        this.y = dSAPublicKeyParameters.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeyParameters.getParameters().getP(), dSAPublicKeyParameters.getParameters().getQ(), dSAPublicKeyParameters.getParameters().getG());
    }

    private boolean isNotNull(ASN1Encodable aSN1Encodable) {
        return (aSN1Encodable == null || DERNull.INSTANCE.equals(aSN1Encodable)) ? false : true;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.y = (BigInteger) objectInputStream.readObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.y);
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        if (getY().equals(dSAPublicKey.getY()) && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ())) {
            z = true;
        }
        return z;
    }

    public String getAlgorithm() {
        return "DSA";
    }

    public byte[] getEncoded() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r8.dsaSpec;	 Catch:{ IOException -> 0x004d }
        r1 = "DER";
        if (r0 != 0) goto L_0x001e;
    L_0x0006:
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x004d }
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x004d }
        r3 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.id_dsa;	 Catch:{ IOException -> 0x004d }
        r2.<init>(r3);	 Catch:{ IOException -> 0x004d }
        r3 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x004d }
        r4 = r8.y;	 Catch:{ IOException -> 0x004d }
        r3.<init>(r4);	 Catch:{ IOException -> 0x004d }
        r0.<init>(r2, r3);	 Catch:{ IOException -> 0x004d }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x004d }
        return r0;	 Catch:{ IOException -> 0x004d }
    L_0x001e:
        r0 = new org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;	 Catch:{ IOException -> 0x004d }
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x004d }
        r3 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.id_dsa;	 Catch:{ IOException -> 0x004d }
        r4 = new org.bouncycastle.asn1.x509.DSAParameter;	 Catch:{ IOException -> 0x004d }
        r5 = r8.dsaSpec;	 Catch:{ IOException -> 0x004d }
        r5 = r5.getP();	 Catch:{ IOException -> 0x004d }
        r6 = r8.dsaSpec;	 Catch:{ IOException -> 0x004d }
        r6 = r6.getQ();	 Catch:{ IOException -> 0x004d }
        r7 = r8.dsaSpec;	 Catch:{ IOException -> 0x004d }
        r7 = r7.getG();	 Catch:{ IOException -> 0x004d }
        r4.<init>(r5, r6, r7);	 Catch:{ IOException -> 0x004d }
        r2.<init>(r3, r4);	 Catch:{ IOException -> 0x004d }
        r3 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x004d }
        r4 = r8.y;	 Catch:{ IOException -> 0x004d }
        r3.<init>(r4);	 Catch:{ IOException -> 0x004d }
        r0.<init>(r2, r3);	 Catch:{ IOException -> 0x004d }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x004d }
        return r0;
    L_0x004d:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JDKDSAPublicKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "X.509";
    }

    public DSAParams getParams() {
        return this.dsaSpec;
    }

    public BigInteger getY() {
        return this.y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String lineSeparator = Strings.lineSeparator();
        stringBuffer.append("DSA Public Key");
        stringBuffer.append(lineSeparator);
        stringBuffer.append("            y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(lineSeparator);
        return stringBuffer.toString();
    }
}
