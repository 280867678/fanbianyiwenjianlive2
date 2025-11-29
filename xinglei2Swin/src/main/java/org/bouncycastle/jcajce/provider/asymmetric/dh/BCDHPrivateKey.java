package org.bouncycastle.jcajce.provider.asymmetric.dh;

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
import org.bouncycastle.asn1.x9.DomainParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.spec.DHDomainParameterSpec;
import org.bouncycastle.jcajce.spec.DHExtendedPrivateKeySpec;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class BCDHPrivateKey implements DHPrivateKey, PKCS12BagAttributeCarrier {
    static final long serialVersionUID = 311058815616901812L;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier = new PKCS12BagAttributeCarrierImpl();
    private transient DHPrivateKeyParameters dhPrivateKey;
    private transient DHParameterSpec dhSpec;
    private transient PrivateKeyInfo info;
    private BigInteger x;

    protected BCDHPrivateKey() {
    }

    BCDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.x = dHPrivateKeySpec.getX();
        if (dHPrivateKeySpec instanceof DHExtendedPrivateKeySpec) {
            this.dhSpec = ((DHExtendedPrivateKeySpec) dHPrivateKeySpec).getParams();
        } else {
            this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
        }
    }

    public BCDHPrivateKey(PrivateKeyInfo privateKeyInfo) throws IOException {
        DHPrivateKeyParameters dHPrivateKeyParameters;
        ASN1Sequence instance = ASN1Sequence.getInstance(privateKeyInfo.getPrivateKeyAlgorithm().getParameters());
        ASN1Integer aSN1Integer = (ASN1Integer) privateKeyInfo.parsePrivateKey();
        ASN1Primitive algorithm = privateKeyInfo.getPrivateKeyAlgorithm().getAlgorithm();
        this.info = privateKeyInfo;
        this.x = aSN1Integer.getValue();
        if (algorithm.equals(PKCSObjectIdentifiers.dhKeyAgreement)) {
            DHParameter instance2 = DHParameter.getInstance(instance);
            if (instance2.getL() != null) {
                this.dhSpec = new DHParameterSpec(instance2.getP(), instance2.getG(), instance2.getL().intValue());
                dHPrivateKeyParameters = new DHPrivateKeyParameters(this.x, new DHParameters(instance2.getP(), instance2.getG(), null, instance2.getL().intValue()));
            } else {
                this.dhSpec = new DHParameterSpec(instance2.getP(), instance2.getG());
                dHPrivateKeyParameters = new DHPrivateKeyParameters(this.x, new DHParameters(instance2.getP(), instance2.getG()));
            }
        } else if (algorithm.equals(X9ObjectIdentifiers.dhpublicnumber)) {
            DomainParameters instance3 = DomainParameters.getInstance(instance);
            this.dhSpec = new DHDomainParameterSpec(instance3.getP(), instance3.getQ(), instance3.getG(), instance3.getJ(), 0);
            dHPrivateKeyParameters = new DHPrivateKeyParameters(this.x, new DHParameters(instance3.getP(), instance3.getG(), instance3.getQ(), instance3.getJ(), null));
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unknown algorithm type: ");
            stringBuilder.append(algorithm);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.dhPrivateKey = dHPrivateKeyParameters;
    }

    BCDHPrivateKey(DHPrivateKeyParameters dHPrivateKeyParameters) {
        this.x = dHPrivateKeyParameters.getX();
        this.dhSpec = new DHDomainParameterSpec(dHPrivateKeyParameters.getParameters());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    DHPrivateKeyParameters engineGetKeyParameters() {
        DHPrivateKeyParameters dHPrivateKeyParameters = this.dhPrivateKey;
        if (dHPrivateKeyParameters != null) {
            return dHPrivateKeyParameters;
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        return dHParameterSpec instanceof DHDomainParameterSpec ? new DHPrivateKeyParameters(this.x, ((DHDomainParameterSpec) dHParameterSpec).getDomainParameters()) : new DHPrivateKeyParameters(this.x, new DHParameters(dHParameterSpec.getP(), this.dhSpec.getG(), null, this.dhSpec.getL()));
    }

    public boolean equals(Object obj) {
        boolean z = false;
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        if (getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL()) {
            z = true;
        }
        return z;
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
        r13 = this;
        r0 = 0;
        r1 = r13.info;	 Catch:{ Exception -> 0x00a0 }
        r2 = "DER";
        if (r1 == 0) goto L_0x000e;
    L_0x0007:
        r1 = r13.info;	 Catch:{ Exception -> 0x00a0 }
        r0 = r1.getEncoded(r2);	 Catch:{ Exception -> 0x00a0 }
        return r0;	 Catch:{ Exception -> 0x00a0 }
    L_0x000e:
        r1 = r13.dhSpec;	 Catch:{ Exception -> 0x00a0 }
        r1 = r1 instanceof org.bouncycastle.jcajce.spec.DHDomainParameterSpec;	 Catch:{ Exception -> 0x00a0 }
        if (r1 == 0) goto L_0x006c;	 Catch:{ Exception -> 0x00a0 }
    L_0x0014:
        r1 = r13.dhSpec;	 Catch:{ Exception -> 0x00a0 }
        r1 = (org.bouncycastle.jcajce.spec.DHDomainParameterSpec) r1;	 Catch:{ Exception -> 0x00a0 }
        r1 = r1.getQ();	 Catch:{ Exception -> 0x00a0 }
        if (r1 == 0) goto L_0x006c;	 Catch:{ Exception -> 0x00a0 }
    L_0x001e:
        r1 = r13.dhSpec;	 Catch:{ Exception -> 0x00a0 }
        r1 = (org.bouncycastle.jcajce.spec.DHDomainParameterSpec) r1;	 Catch:{ Exception -> 0x00a0 }
        r1 = r1.getDomainParameters();	 Catch:{ Exception -> 0x00a0 }
        r3 = r1.getValidationParameters();	 Catch:{ Exception -> 0x00a0 }
        if (r3 == 0) goto L_0x003b;	 Catch:{ Exception -> 0x00a0 }
    L_0x002c:
        r4 = new org.bouncycastle.asn1.x9.ValidationParams;	 Catch:{ Exception -> 0x00a0 }
        r5 = r3.getSeed();	 Catch:{ Exception -> 0x00a0 }
        r3 = r3.getCounter();	 Catch:{ Exception -> 0x00a0 }
        r4.<init>(r5, r3);	 Catch:{ Exception -> 0x00a0 }
        r11 = r4;	 Catch:{ Exception -> 0x00a0 }
        goto L_0x003c;	 Catch:{ Exception -> 0x00a0 }
    L_0x003b:
        r11 = r0;	 Catch:{ Exception -> 0x00a0 }
    L_0x003c:
        r3 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ Exception -> 0x00a0 }
        r4 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ Exception -> 0x00a0 }
        r5 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.dhpublicnumber;	 Catch:{ Exception -> 0x00a0 }
        r12 = new org.bouncycastle.asn1.x9.DomainParameters;	 Catch:{ Exception -> 0x00a0 }
        r7 = r1.getP();	 Catch:{ Exception -> 0x00a0 }
        r8 = r1.getG();	 Catch:{ Exception -> 0x00a0 }
        r9 = r1.getQ();	 Catch:{ Exception -> 0x00a0 }
        r10 = r1.getJ();	 Catch:{ Exception -> 0x00a0 }
        r6 = r12;	 Catch:{ Exception -> 0x00a0 }
        r6.<init>(r7, r8, r9, r10, r11);	 Catch:{ Exception -> 0x00a0 }
        r1 = r12.toASN1Primitive();	 Catch:{ Exception -> 0x00a0 }
        r4.<init>(r5, r1);	 Catch:{ Exception -> 0x00a0 }
        r1 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ Exception -> 0x00a0 }
        r5 = r13.getX();	 Catch:{ Exception -> 0x00a0 }
        r1.<init>(r5);	 Catch:{ Exception -> 0x00a0 }
        r3.<init>(r4, r1);	 Catch:{ Exception -> 0x00a0 }
        goto L_0x009c;	 Catch:{ Exception -> 0x00a0 }
    L_0x006c:
        r3 = new org.bouncycastle.asn1.pkcs.PrivateKeyInfo;	 Catch:{ Exception -> 0x00a0 }
        r1 = new org.bouncycastle.asn1.x509.AlgorithmIdentifier;	 Catch:{ Exception -> 0x00a0 }
        r4 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.dhKeyAgreement;	 Catch:{ Exception -> 0x00a0 }
        r5 = new org.bouncycastle.asn1.pkcs.DHParameter;	 Catch:{ Exception -> 0x00a0 }
        r6 = r13.dhSpec;	 Catch:{ Exception -> 0x00a0 }
        r6 = r6.getP();	 Catch:{ Exception -> 0x00a0 }
        r7 = r13.dhSpec;	 Catch:{ Exception -> 0x00a0 }
        r7 = r7.getG();	 Catch:{ Exception -> 0x00a0 }
        r8 = r13.dhSpec;	 Catch:{ Exception -> 0x00a0 }
        r8 = r8.getL();	 Catch:{ Exception -> 0x00a0 }
        r5.<init>(r6, r7, r8);	 Catch:{ Exception -> 0x00a0 }
        r5 = r5.toASN1Primitive();	 Catch:{ Exception -> 0x00a0 }
        r1.<init>(r4, r5);	 Catch:{ Exception -> 0x00a0 }
        r4 = new org.bouncycastle.asn1.ASN1Integer;	 Catch:{ Exception -> 0x00a0 }
        r5 = r13.getX();	 Catch:{ Exception -> 0x00a0 }
        r4.<init>(r5);	 Catch:{ Exception -> 0x00a0 }
        r3.<init>(r1, r4);	 Catch:{ Exception -> 0x00a0 }
    L_0x009c:
        r0 = r3.getEncoded(r2);	 Catch:{ Exception -> 0x00a0 }
    L_0x00a0:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dh.BCDHPrivateKey.getEncoded():byte[]");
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

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(aSN1ObjectIdentifier, aSN1Encodable);
    }

    public String toString() {
        return DHUtil.privateKeyToString("DH", this.x, new DHParameters(this.dhSpec.getP(), this.dhSpec.getG()));
    }
}
