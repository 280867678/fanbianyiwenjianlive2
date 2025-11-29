package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class OtherRevVals extends ASN1Object {
    private ASN1ObjectIdentifier otherRevValType;
    private ASN1Encodable otherRevVals;

    public OtherRevVals(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.otherRevValType = aSN1ObjectIdentifier;
        this.otherRevVals = aSN1Encodable;
    }

    private OtherRevVals(org.bouncycastle.asn1.ASN1Sequence r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r3.<init>();
        r0 = r4.size();
        r1 = 2;
        if (r0 != r1) goto L_0x002f;
    L_0x000a:
        r0 = 0;
        r0 = r4.getObjectAt(r0);
        r0 = (org.bouncycastle.asn1.ASN1ObjectIdentifier) r0;
        r3.otherRevValType = r0;
        r0 = 1;
        r4 = r4.getObjectAt(r0);	 Catch:{ IOException -> 0x0029 }
        r4 = r4.toASN1Primitive();	 Catch:{ IOException -> 0x0029 }
        r0 = "DER";	 Catch:{ IOException -> 0x0029 }
        r4 = r4.getEncoded(r0);	 Catch:{ IOException -> 0x0029 }
        r4 = org.bouncycastle.asn1.ASN1Primitive.fromByteArray(r4);	 Catch:{ IOException -> 0x0029 }
        r3.otherRevVals = r4;	 Catch:{ IOException -> 0x0029 }
        return;
    L_0x0029:
        r4 = new java.lang.IllegalStateException;
        r4.<init>();
        throw r4;
    L_0x002f:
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
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.esf.OtherRevVals.<init>(org.bouncycastle.asn1.ASN1Sequence):void");
    }

    public static OtherRevVals getInstance(Object obj) {
        return obj instanceof OtherRevVals ? (OtherRevVals) obj : obj != null ? new OtherRevVals(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1ObjectIdentifier getOtherRevValType() {
        return this.otherRevValType;
    }

    public ASN1Encodable getOtherRevVals() {
        return this.otherRevVals;
    }

    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(2);
        aSN1EncodableVector.add(this.otherRevValType);
        aSN1EncodableVector.add(this.otherRevVals);
        return new DERSequence(aSN1EncodableVector);
    }
}
