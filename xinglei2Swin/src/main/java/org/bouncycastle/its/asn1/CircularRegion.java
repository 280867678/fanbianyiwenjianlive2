package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CircularRegion extends ASN1Object {
    private CircularRegion(ASN1Sequence aSN1Sequence) {
    }

    public static CircularRegion getInstance(Object obj) {
        return obj instanceof CircularRegion ? (CircularRegion) obj : obj != null ? new CircularRegion(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
