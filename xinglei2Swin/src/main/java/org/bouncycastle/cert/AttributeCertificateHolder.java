package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.Holder;
import org.bouncycastle.asn1.x509.IssuerSerial;
import org.bouncycastle.asn1.x509.ObjectDigestInfo;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Selector;

public class AttributeCertificateHolder implements Selector {
    private static DigestCalculatorProvider digestCalculatorProvider;
    final Holder holder;

    public AttributeCertificateHolder(int i, ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1ObjectIdentifier aSN1ObjectIdentifier2, byte[] bArr) {
        this.holder = new Holder(new ObjectDigestInfo(i, aSN1ObjectIdentifier2, new AlgorithmIdentifier(aSN1ObjectIdentifier), Arrays.clone(bArr)));
    }

    AttributeCertificateHolder(ASN1Sequence aSN1Sequence) {
        this.holder = Holder.getInstance(aSN1Sequence);
    }

    public AttributeCertificateHolder(X500Name x500Name) {
        this.holder = new Holder(generateGeneralNames(x500Name));
    }

    public AttributeCertificateHolder(X500Name x500Name, BigInteger bigInteger) {
        this.holder = new Holder(new IssuerSerial(generateGeneralNames(x500Name), new ASN1Integer(bigInteger)));
    }

    public AttributeCertificateHolder(X509CertificateHolder x509CertificateHolder) {
        this.holder = new Holder(new IssuerSerial(generateGeneralNames(x509CertificateHolder.getIssuer()), new ASN1Integer(x509CertificateHolder.getSerialNumber())));
    }

    private GeneralNames generateGeneralNames(X500Name x500Name) {
        return new GeneralNames(new GeneralName(x500Name));
    }

    private X500Name[] getPrincipals(GeneralName[] generalNameArr) {
        List arrayList = new ArrayList(generalNameArr.length);
        for (int i = 0; i != generalNameArr.length; i++) {
            if (generalNameArr[i].getTagNo() == 4) {
                arrayList.add(X500Name.getInstance(generalNameArr[i].getName()));
            }
        }
        return (X500Name[]) arrayList.toArray(new X500Name[arrayList.size()]);
    }

    private boolean matchesDN(X500Name x500Name, GeneralNames generalNames) {
        GeneralName[] names = generalNames.getNames();
        for (int i = 0; i != names.length; i++) {
            GeneralName generalName = names[i];
            if (generalName.getTagNo() == 4 && X500Name.getInstance(generalName.getName()).equals(x500Name)) {
                return true;
            }
        }
        return false;
    }

    public static void setDigestCalculatorProvider(DigestCalculatorProvider digestCalculatorProvider) {
        digestCalculatorProvider = digestCalculatorProvider;
    }

    public Object clone() {
        return new AttributeCertificateHolder((ASN1Sequence) this.holder.toASN1Primitive());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AttributeCertificateHolder)) {
            return false;
        }
        return this.holder.equals(((AttributeCertificateHolder) obj).holder);
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
        return this.holder.getObjectDigestInfo() != null ? this.holder.getObjectDigestInfo().getDigestAlgorithm() : null;
    }

    public int getDigestedObjectType() {
        return this.holder.getObjectDigestInfo() != null ? this.holder.getObjectDigestInfo().getDigestedObjectType().intValueExact() : -1;
    }

    public X500Name[] getEntityNames() {
        return this.holder.getEntityName() != null ? getPrincipals(this.holder.getEntityName().getNames()) : null;
    }

    public X500Name[] getIssuer() {
        return this.holder.getBaseCertificateID() != null ? getPrincipals(this.holder.getBaseCertificateID().getIssuer().getNames()) : null;
    }

    public byte[] getObjectDigest() {
        return this.holder.getObjectDigestInfo() != null ? this.holder.getObjectDigestInfo().getObjectDigest().getBytes() : null;
    }

    public ASN1ObjectIdentifier getOtherObjectTypeID() {
        if (this.holder.getObjectDigestInfo() != null) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier = new ASN1ObjectIdentifier(this.holder.getObjectDigestInfo().getOtherObjectTypeID().getId());
        }
        return null;
    }

    public BigInteger getSerialNumber() {
        return this.holder.getBaseCertificateID() != null ? this.holder.getBaseCertificateID().getSerial().getValue() : null;
    }

    public int hashCode() {
        return this.holder.hashCode();
    }

    public boolean match(java.lang.Object r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = r6 instanceof org.bouncycastle.cert.X509CertificateHolder;
        r1 = 0;
        if (r0 != 0) goto L_0x0006;
    L_0x0005:
        return r1;
    L_0x0006:
        r6 = (org.bouncycastle.cert.X509CertificateHolder) r6;
        r0 = r5.holder;
        r0 = r0.getBaseCertificateID();
        r2 = 1;
        if (r0 == 0) goto L_0x003b;
    L_0x0011:
        r0 = r5.holder;
        r0 = r0.getBaseCertificateID();
        r0 = r0.getSerial();
        r3 = r6.getSerialNumber();
        r0 = r0.hasValue(r3);
        if (r0 == 0) goto L_0x003a;
    L_0x0025:
        r6 = r6.getIssuer();
        r0 = r5.holder;
        r0 = r0.getBaseCertificateID();
        r0 = r0.getIssuer();
        r6 = r5.matchesDN(r6, r0);
        if (r6 == 0) goto L_0x003a;
    L_0x0039:
        r1 = 1;
    L_0x003a:
        return r1;
    L_0x003b:
        r0 = r5.holder;
        r0 = r0.getEntityName();
        if (r0 == 0) goto L_0x0054;
    L_0x0043:
        r0 = r6.getSubject();
        r3 = r5.holder;
        r3 = r3.getEntityName();
        r0 = r5.matchesDN(r0, r3);
        if (r0 == 0) goto L_0x0054;
    L_0x0053:
        return r2;
    L_0x0054:
        r0 = r5.holder;
        r0 = r0.getObjectDigestInfo();
        if (r0 == 0) goto L_0x009d;
    L_0x005c:
        r0 = digestCalculatorProvider;	 Catch:{ Exception -> 0x009d }
        r3 = r5.holder;	 Catch:{ Exception -> 0x009d }
        r3 = r3.getObjectDigestInfo();	 Catch:{ Exception -> 0x009d }
        r3 = r3.getDigestAlgorithm();	 Catch:{ Exception -> 0x009d }
        r0 = r0.get(r3);	 Catch:{ Exception -> 0x009d }
        r3 = r0.getOutputStream();	 Catch:{ Exception -> 0x009d }
        r4 = r5.getDigestedObjectType();	 Catch:{ Exception -> 0x009d }
        if (r4 == 0) goto L_0x0081;	 Catch:{ Exception -> 0x009d }
    L_0x0076:
        if (r4 == r2) goto L_0x0079;	 Catch:{ Exception -> 0x009d }
    L_0x0078:
        goto L_0x008c;	 Catch:{ Exception -> 0x009d }
    L_0x0079:
        r6 = r6.getEncoded();	 Catch:{ Exception -> 0x009d }
        r3.write(r6);	 Catch:{ Exception -> 0x009d }
        goto L_0x008c;	 Catch:{ Exception -> 0x009d }
    L_0x0081:
        r6 = r6.getSubjectPublicKeyInfo();	 Catch:{ Exception -> 0x009d }
        r6 = r6.getEncoded();	 Catch:{ Exception -> 0x009d }
        r3.write(r6);	 Catch:{ Exception -> 0x009d }
    L_0x008c:
        r3.close();	 Catch:{ Exception -> 0x009d }
        r6 = r0.getDigest();	 Catch:{ Exception -> 0x009d }
        r0 = r5.getObjectDigest();	 Catch:{ Exception -> 0x009d }
        r6 = org.bouncycastle.util.Arrays.areEqual(r6, r0);	 Catch:{ Exception -> 0x009d }
        if (r6 != 0) goto L_0x009d;
    L_0x009d:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.AttributeCertificateHolder.match(java.lang.Object):boolean");
    }
}
