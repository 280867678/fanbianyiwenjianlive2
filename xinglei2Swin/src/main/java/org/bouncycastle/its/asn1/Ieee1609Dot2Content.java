package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class Ieee1609Dot2Content extends ASN1Object implements ASN1Choice {
    public static Ieee1609Dot2Content getInstance(Object obj) {
        return obj instanceof Ieee1609Dot2Content ? (Ieee1609Dot2Content) obj : obj != null ? getInstance(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1EncodableVector());
    }
}
