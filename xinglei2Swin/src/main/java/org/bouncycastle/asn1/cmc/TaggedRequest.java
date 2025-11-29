package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.crmf.CertReqMsg;

public class TaggedRequest extends ASN1Object implements ASN1Choice {
    public static final int CRM = 1;
    public static final int ORM = 2;
    public static final int TCR = 0;
    private final int tagNo = 2;
    private final ASN1Encodable value;

    private TaggedRequest(ASN1Sequence aSN1Sequence) {
        this.value = aSN1Sequence;
    }

    public TaggedRequest(TaggedCertificationRequest taggedCertificationRequest) {
        this.value = taggedCertificationRequest;
    }

    public TaggedRequest(CertReqMsg certReqMsg) {
        this.value = certReqMsg;
    }

    public static org.bouncycastle.asn1.cmc.TaggedRequest getInstance(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r3 instanceof org.bouncycastle.asn1.cmc.TaggedRequest;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r3 = (org.bouncycastle.asn1.cmc.TaggedRequest) r3;
        return r3;
    L_0x0007:
        if (r3 == 0) goto L_0x0093;
    L_0x0009:
        r0 = r3 instanceof org.bouncycastle.asn1.ASN1Encodable;
        if (r0 == 0) goto L_0x005d;
    L_0x000d:
        r3 = (org.bouncycastle.asn1.ASN1Encodable) r3;
        r3 = r3.toASN1Primitive();
        r3 = org.bouncycastle.asn1.ASN1TaggedObject.getInstance(r3);
        r0 = r3.getTagNo();
        r1 = 0;
        if (r0 == 0) goto L_0x0053;
    L_0x001e:
        r2 = 1;
        if (r0 == r2) goto L_0x0049;
    L_0x0021:
        r2 = 2;
        if (r0 != r2) goto L_0x002e;
    L_0x0024:
        r0 = new org.bouncycastle.asn1.cmc.TaggedRequest;
        r3 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r3, r1);
        r0.<init>(r3);
        return r0;
    L_0x002e:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown tag in getInstance(): ";
        r1.append(r2);
        r3 = r3.getTagNo();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
    L_0x0049:
        r0 = new org.bouncycastle.asn1.cmc.TaggedRequest;
        r3 = org.bouncycastle.asn1.crmf.CertReqMsg.getInstance(r3, r1);
        r0.<init>(r3);
        return r0;
    L_0x0053:
        r0 = new org.bouncycastle.asn1.cmc.TaggedRequest;
        r3 = org.bouncycastle.asn1.cmc.TaggedCertificationRequest.getInstance(r3, r1);
        r0.<init>(r3);
        return r0;
    L_0x005d:
        r0 = r3 instanceof byte[];
        if (r0 == 0) goto L_0x0074;
    L_0x0061:
        r3 = (byte[]) r3;	 Catch:{ IOException -> 0x006c }
        r3 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r3);	 Catch:{ IOException -> 0x006c }
        r3 = getInstance(r3);	 Catch:{ IOException -> 0x006c }
        return r3;
    L_0x006c:
        r3 = new java.lang.IllegalArgumentException;
        r0 = "unknown encoding in getInstance()";
        r3.<init>(r0);
        throw r3;
    L_0x0074:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "unknown object in getInstance(): ";
        r1.append(r2);
        r3 = r3.getClass();
        r3 = r3.getName();
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
    L_0x0093:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.cmc.TaggedRequest.getInstance(java.lang.Object):org.bouncycastle.asn1.cmc.TaggedRequest");
    }

    public int getTagNo() {
        return this.tagNo;
    }

    public ASN1Encodable getValue() {
        return this.value;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERTaggedObject(false, this.tagNo, this.value);
    }
}
