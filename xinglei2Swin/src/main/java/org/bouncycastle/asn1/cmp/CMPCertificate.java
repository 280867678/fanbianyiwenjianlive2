package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.AttributeCertificate;
import org.bouncycastle.asn1.x509.Certificate;

public class CMPCertificate extends ASN1Object implements ASN1Choice {
    private ASN1Object otherCert;
    private int otherTagValue;
    private Certificate x509v3PKCert;

    public CMPCertificate(int i, ASN1Object aSN1Object) {
        this.otherTagValue = i;
        this.otherCert = aSN1Object;
    }

    public CMPCertificate(AttributeCertificate attributeCertificate) {
        this(1, attributeCertificate);
    }

    public CMPCertificate(Certificate certificate) {
        if (certificate.getVersionNumber() == 3) {
            this.x509v3PKCert = certificate;
            return;
        }
        throw new IllegalArgumentException("only version 3 certificates allowed");
    }

    public static org.bouncycastle.asn1.cmp.CMPCertificate getInstance(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r3 == 0) goto L_0x005b;
    L_0x0002:
        r0 = r3 instanceof org.bouncycastle.asn1.cmp.CMPCertificate;
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        goto L_0x005b;
    L_0x0007:
        r0 = r3 instanceof byte[];
        if (r0 == 0) goto L_0x001a;
    L_0x000b:
        r3 = (byte[]) r3;	 Catch:{ IOException -> 0x0012 }
        r3 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r3);	 Catch:{ IOException -> 0x0012 }
        goto L_0x001a;
    L_0x0012:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "Invalid encoding in CMPCertificate";
        r3.<init>(r0);
        throw r3;
    L_0x001a:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1Sequence;
        if (r0 == 0) goto L_0x0028;
    L_0x001e:
        r0 = new org.bouncycastle.asn1.cmp.CMPCertificate;
        r3 = org.bouncycastle.asn1.x509.Certificate.getInstance(r3);
        r0.<init>(r3);
        return r0;
    L_0x0028:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1TaggedObject;
        if (r0 == 0) goto L_0x003c;
    L_0x002c:
        r3 = (org.bouncycastle.asn1.ASN1TaggedObject) r3;
        r0 = new org.bouncycastle.asn1.cmp.CMPCertificate;
        r1 = r3.getTagNo();
        r3 = r3.getObject();
        r0.<init>(r1, r3);
        return r0;
    L_0x003c:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid object: ";
        r1.append(r2);
        r3 = r3.getClass();
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
    L_0x005b:
        r3 = (org.bouncycastle.asn1.cmp.CMPCertificate) r3;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.cmp.CMPCertificate.getInstance(java.lang.Object):org.bouncycastle.asn1.cmp.CMPCertificate");
    }

    public ASN1Object getOtherCert() {
        return this.otherCert;
    }

    public int getOtherCertTag() {
        return this.otherTagValue;
    }

    public AttributeCertificate getX509v2AttrCert() {
        return AttributeCertificate.getInstance(this.otherCert);
    }

    public Certificate getX509v3PKCert() {
        return this.x509v3PKCert;
    }

    public boolean isX509v3PKCert() {
        return this.x509v3PKCert != null;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1Encodable aSN1Encodable = this.otherCert;
        return aSN1Encodable != null ? new DERTaggedObject(true, this.otherTagValue, aSN1Encodable) : this.x509v3PKCert.toASN1Primitive();
    }
}
