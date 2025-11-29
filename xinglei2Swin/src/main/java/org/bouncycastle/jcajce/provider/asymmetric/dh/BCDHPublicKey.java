package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.DomainParameters;
import org.bouncycastle.asn1.x9.ValidationParams;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;
import org.bouncycastle.crypto.params.DHValidationParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.spec.DHDomainParameterSpec;
import org.bouncycastle.jcajce.spec.DHExtendedPublicKeySpec;

public class BCDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private transient DHPublicKeyParameters dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient SubjectPublicKeyInfo info;
    private BigInteger y;

    BCDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.y = bigInteger;
        this.dhSpec = dHParameterSpec;
        this.dhPublicKey = dHParameterSpec instanceof DHDomainParameterSpec ? new DHPublicKeyParameters(bigInteger, ((DHDomainParameterSpec) dHParameterSpec).getDomainParameters()) : new DHPublicKeyParameters(bigInteger, new DHParameters(dHParameterSpec.getP(), dHParameterSpec.getG()));
    }

    BCDHPublicKey(DHPublicKey dHPublicKey) {
        DHPublicKeyParameters dHPublicKeyParameters;
        this.y = dHPublicKey.getY();
        this.dhSpec = dHPublicKey.getParams();
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (dHParameterSpec instanceof DHDomainParameterSpec) {
            dHPublicKeyParameters = new DHPublicKeyParameters(this.y, ((DHDomainParameterSpec) dHParameterSpec).getDomainParameters());
        } else {
            dHPublicKeyParameters = new DHPublicKeyParameters(this.y, new DHParameters(dHParameterSpec.getP(), this.dhSpec.getG()));
        }
        this.dhPublicKey = dHPublicKeyParameters;
    }

    BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.y = dHPublicKeySpec.getY();
        this.dhSpec = dHPublicKeySpec instanceof DHExtendedPublicKeySpec ? ((DHExtendedPublicKeySpec) dHPublicKeySpec).getParams() : new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (dHParameterSpec instanceof DHDomainParameterSpec) {
            this.dhPublicKey = new DHPublicKeyParameters(this.y, ((DHDomainParameterSpec) dHParameterSpec).getDomainParameters());
        } else {
            this.dhPublicKey = new DHPublicKeyParameters(this.y, new DHParameters(dHPublicKeySpec.getP(), dHPublicKeySpec.getG()));
        }
    }

    public BCDHPublicKey(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r10.<init>();
        r10.info = r11;
        r0 = r11.parsePublicKey();	 Catch:{ IOException -> 0x0129 }
        r0 = (org.bouncycastle.asn1.ASN1Integer) r0;	 Catch:{ IOException -> 0x0129 }
        r0 = r0.getValue();
        r10.y = r0;
        r0 = r11.getAlgorithm();
        r0 = r0.getParameters();
        r0 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r0);
        r11 = r11.getAlgorithm();
        r11 = r11.getAlgorithm();
        r1 = org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers.dhKeyAgreement;
        r1 = r11.equals(r1);
        if (r1 != 0) goto L_0x00be;
    L_0x002d:
        r1 = r10.isPKCSParam(r0);
        if (r1 == 0) goto L_0x0035;
    L_0x0033:
        goto L_0x00be;
    L_0x0035:
        r1 = org.bouncycastle.asn1.x9.X9ObjectIdentifiers.dhpublicnumber;
        r1 = r11.equals(r1);
        if (r1 == 0) goto L_0x00a7;
    L_0x003d:
        r11 = org.bouncycastle.asn1.x9.DomainParameters.getInstance(r0);
        r0 = r11.getValidationParams();
        if (r0 == 0) goto L_0x0078;
    L_0x0047:
        r1 = new org.bouncycastle.crypto.params.DHPublicKeyParameters;
        r2 = r10.y;
        r9 = new org.bouncycastle.crypto.params.DHParameters;
        r4 = r11.getP();
        r5 = r11.getG();
        r6 = r11.getQ();
        r7 = r11.getJ();
        r8 = new org.bouncycastle.crypto.params.DHValidationParameters;
        r11 = r0.getSeed();
        r0 = r0.getPgenCounter();
        r0 = r0.intValue();
        r8.<init>(r11, r0);
        r3 = r9;
        r3.<init>(r4, r5, r6, r7, r8);
        r1.<init>(r2, r9);
        r10.dhPublicKey = r1;
        goto L_0x0098;
    L_0x0078:
        r0 = new org.bouncycastle.crypto.params.DHPublicKeyParameters;
        r1 = r10.y;
        r8 = new org.bouncycastle.crypto.params.DHParameters;
        r3 = r11.getP();
        r4 = r11.getG();
        r5 = r11.getQ();
        r6 = r11.getJ();
        r7 = 0;
        r2 = r8;
        r2.<init>(r3, r4, r5, r6, r7);
        r0.<init>(r1, r8);
        r10.dhPublicKey = r0;
    L_0x0098:
        r11 = new org.bouncycastle.jcajce.spec.DHDomainParameterSpec;
        r0 = r10.dhPublicKey;
        r0 = r0.getParameters();
        r11.<init>(r0);
        r10.dhSpec = r11;
        goto L_0x0128;
    L_0x00a7:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown algorithm type: ";
        r1.append(r2);
        r1.append(r11);
        r11 = r1.toString();
        r0.<init>(r11);
        throw r0;
    L_0x00be:
        r11 = org.bouncycastle.asn1.pkcs.DHParameter.getInstance(r0);
        r0 = r11.getL();
        if (r0 == 0) goto L_0x00ff;
    L_0x00c8:
        r0 = new javax.crypto.spec.DHParameterSpec;
        r1 = r11.getP();
        r2 = r11.getG();
        r11 = r11.getL();
        r11 = r11.intValue();
        r0.<init>(r1, r2, r11);
        r10.dhSpec = r0;
        r11 = new org.bouncycastle.crypto.params.DHPublicKeyParameters;
        r0 = r10.y;
        r1 = new org.bouncycastle.crypto.params.DHParameters;
        r2 = r10.dhSpec;
        r2 = r2.getP();
        r3 = r10.dhSpec;
        r3 = r3.getG();
        r4 = 0;
        r5 = r10.dhSpec;
        r5 = r5.getL();
        r1.<init>(r2, r3, r4, r5);
        r11.<init>(r0, r1);
        goto L_0x0126;
    L_0x00ff:
        r0 = new javax.crypto.spec.DHParameterSpec;
        r1 = r11.getP();
        r11 = r11.getG();
        r0.<init>(r1, r11);
        r10.dhSpec = r0;
        r11 = new org.bouncycastle.crypto.params.DHPublicKeyParameters;
        r0 = r10.y;
        r1 = new org.bouncycastle.crypto.params.DHParameters;
        r2 = r10.dhSpec;
        r2 = r2.getP();
        r3 = r10.dhSpec;
        r3 = r3.getG();
        r1.<init>(r2, r3);
        r11.<init>(r0, r1);
    L_0x0126:
        r10.dhPublicKey = r11;
    L_0x0128:
        return;
    L_0x0129:
        r11 = new java.lang.IllegalArgumentException;
        r0 = "invalid info structure in DH public key";
        r11.<init>(r0);
        throw r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.dh.BCDHPublicKey.<init>(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):void");
    }

    BCDHPublicKey(DHPublicKeyParameters dHPublicKeyParameters) {
        this.y = dHPublicKeyParameters.getY();
        this.dhSpec = new DHDomainParameterSpec(dHPublicKeyParameters.getParameters());
        this.dhPublicKey = dHPublicKeyParameters;
    }

    private boolean isPKCSParam(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() == 2) {
            return true;
        }
        if (aSN1Sequence.size() > 3) {
            return false;
        }
        return ASN1Integer.getInstance(aSN1Sequence.getObjectAt(2)).getValue().compareTo(BigInteger.valueOf((long) ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).getValue().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public DHPublicKeyParameters engineGetKeyParameters() {
        return this.dhPublicKey;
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
        return "DH";
    }

    public byte[] getEncoded() {
        SubjectPublicKeyInfo subjectPublicKeyInfo = this.info;
        if (subjectPublicKeyInfo != null) {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(subjectPublicKeyInfo);
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (!(dHParameterSpec instanceof DHDomainParameterSpec) || ((DHDomainParameterSpec) dHParameterSpec).getQ() == null) {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.dhKeyAgreement, new DHParameter(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).toASN1Primitive()), new ASN1Integer(this.y));
        }
        DHParameters domainParameters = ((DHDomainParameterSpec) this.dhSpec).getDomainParameters();
        DHValidationParameters validationParameters = domainParameters.getValidationParameters();
        ValidationParams validationParams = null;
        if (validationParameters != null) {
            validationParams = new ValidationParams(validationParameters.getSeed(), validationParameters.getCounter());
        }
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.dhpublicnumber, new DomainParameters(domainParameters.getP(), domainParameters.getG(), domainParameters.getQ(), domainParameters.getJ(), validationParams).toASN1Primitive()), new ASN1Integer(this.y));
    }

    public String getFormat() {
        return "X.509";
    }

    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    public BigInteger getY() {
        return this.y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public String toString() {
        return DHUtil.publicKeyToString("DH", this.y, new DHParameters(this.dhSpec.getP(), this.dhSpec.getG()));
    }
}
