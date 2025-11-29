package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x9.DHDomainParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class JCEDHPrivateKey implements DHPrivateKey, PKCS12BagAttributeCarrier {
    static final long serialVersionUID = 311058815616901812L;
    private PKCS12BagAttributeCarrier attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private DHParameterSpec dhSpec;
    private PrivateKeyInfo info;
    BigInteger x;

    protected JCEDHPrivateKey() {
    }

    JCEDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    JCEDHPrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        DHParameterSpec dHParameterSpec;
        ASN1Sequence instance = ASN1Sequence.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
        ASN1Integer instance2 = ASN1Integer.getInstance(privateKeyInfo.parsePrivateKey());
        ASN1Primitive algorithm = privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm();
        this.info = privateKeyInfo;
        this.x = instance2.getValue();
        if (algorithm.equals(PKCSObjectIdentifiers.dhKeyAgreement)) {
            DHParameter instance3 = DHParameter.getInstance(instance);
            dHParameterSpec = instance3.getL() != null ? new DHParameterSpec(instance3.getP(), instance3.getG(), instance3.getL().intValue()) : new DHParameterSpec(instance3.getP(), instance3.getG());
        } else if (algorithm.equals(X9ObjectIdentifiers.dhpublicnumber)) {
            DHDomainParameters instance4 = DHDomainParameters.getInstance(instance);
            dHParameterSpec = new DHParameterSpec(instance4.getP().getValue(), instance4.getG().getValue());
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown algorithm type: ");
            stringBuilder.append(algorithm);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.dhSpec = dHParameterSpec;
    }

    JCEDHPrivateKey(DHPrivateKeyParameters dHPrivateKeyParameters) {
        this.x = dHPrivateKeyParameters.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeyParameters.getParameters().getP(), dHPrivateKeyParameters.getParameters().getG(), dHPrivateKeyParameters.getParameters().getL());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.x = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public String getAlgorithm() {
        return "DH";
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
        r0 = r8.info;	 Catch:{ IOException -> 0x003e }
        r1 = "DER";
        if (r0 == 0) goto L_0x000d;
    L_0x0006:
        r0 = r8.info;	 Catch:{ IOException -> 0x003e }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x003e }
        return r0;	 Catch:{ IOException -> 0x003e }
    L_0x000d:
        r0 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ IOException -> 0x003e }
        r2 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ IOException -> 0x003e }
        r3 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.dhKeyAgreement;	 Catch:{ IOException -> 0x003e }
        r4 = new org.bouncycastle.asn1.pkcs.DHParameter;	 Catch:{ IOException -> 0x003e }
        r5 = r8.dhSpec;	 Catch:{ IOException -> 0x003e }
        r5 = r5.getP();	 Catch:{ IOException -> 0x003e }
        r6 = r8.dhSpec;	 Catch:{ IOException -> 0x003e }
        r6 = r6.getG();	 Catch:{ IOException -> 0x003e }
        r7 = r8.dhSpec;	 Catch:{ IOException -> 0x003e }
        r7 = r7.getL();	 Catch:{ IOException -> 0x003e }
        r4.<init>(r5, r6, r7);	 Catch:{ IOException -> 0x003e }
        r2.<init>(r3, r4);	 Catch:{ IOException -> 0x003e }
        r3 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ IOException -> 0x003e }
        r4 = r8.getX();	 Catch:{ IOException -> 0x003e }
        r3.<init>(r4);	 Catch:{ IOException -> 0x003e }
        r0.<init>(r2, r3);	 Catch:{ IOException -> 0x003e }
        r0 = r0.getEncoded(r1);	 Catch:{ IOException -> 0x003e }
        return r0;
    L_0x003e:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jce.provider.JCEDHPrivateKey.getEncoded():byte[]");
    }

    public String getFormat() {
        return "PKCS#8";
    }

    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    public BigInteger getX() {
        return this.x;
    }

    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
    }
}
