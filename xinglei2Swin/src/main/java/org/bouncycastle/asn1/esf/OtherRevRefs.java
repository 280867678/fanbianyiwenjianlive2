package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class OtherRevRefs extends ASN1Object {
    private ASN1ObjectIdentifier otherRevRefType;
    private ASN1Encodable otherRevRefs;

    public OtherRevRefs(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.otherRevRefType = aSN1ObjectIdentifier;
        this.otherRevRefs = aSN1Encodable;
    }

    private OtherRevRefs(org.bouncycastle.asn1.ASN1Sequence r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = r4.size();
        r1 = 2;
        if (r0 != r1) goto L_0x0038;
    L_0x000a:
        r0 = new org.bouncycastle.asn1.ASN1ObjectIdentifier;
        r1 = 0;
        r1 = r4.getObjectAt(r1);
        r1 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r1;
        r1 = r1.getId();
        r0.<init>(r1);
        r3.otherRevRefType = r0;
        r0 = 1;
        r4 = r4.getObjectAt(r0);	 Catch:{ IOException -> 0x0032 }
        r4 = r4.toASN1Primitive();	 Catch:{ IOException -> 0x0032 }
        r0 = "DER";	 Catch:{ IOException -> 0x0032 }
        r4 = r4.getEncoded(r0);	 Catch:{ IOException -> 0x0032 }
        r4 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r4);	 Catch:{ IOException -> 0x0032 }
        r3.otherRevRefs = r4;	 Catch:{ IOException -> 0x0032 }
        return;
    L_0x0032:
        r4 = new java.lang.IllegalStateException;
        r4.<init>();
        throw r4;
    L_0x0038:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Bad sequence size: ";
        r1.append(r2);
        r4 = r4.size();
        r1.append(r4);
        r4 = r1.toString();
        r0.<init>(r4);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.esf.OtherRevRefs.<init>(org.bouncycastle.asn1.ASN1Sequence):void");
    }

    public static OtherRevRefs getInstance(Object obj) {
        return obj instanceof OtherRevRefs ? (OtherRevRefs) obj : obj != null ? new OtherRevRefs(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1ObjectIdentifier getOtherRevRefType() {
        return this.otherRevRefType;
    }

    public ASN1Encodable getOtherRevRefs() {
        return this.otherRevRefs;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(this.otherRevRefType);
        aSN1EncodableVector.add(this.otherRevRefs);
        return new DERSequence(aSN1EncodableVector);
    }
}
