package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class RectangularRegion extends ASN1Object {
    private RectangularRegion(ASN1Sequence aSN1Sequence) {
    }

    public static RectangularRegion getInstance(Object obj) {
        return obj instanceof RectangularRegion ? (RectangularRegion) obj : obj != null ? new RectangularRegion(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1Primitive toASN1Primitive() {
        return null;
    }
}
