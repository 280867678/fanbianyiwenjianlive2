package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class HeaderInfo extends ASN1Object {
    private HeaderInfo(ASN1Sequence aSN1Sequence) {
    }

    public static HeaderInfo getInstance(Object obj) {
        return obj instanceof HeaderInfo ? (HeaderInfo) obj : obj != null ? new HeaderInfo(ASN1Sequence.getInstance(obj)) : null;
    }

    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(new ASN1EncodableVector());
    }
}
