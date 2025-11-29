package org.bouncycastle.asn1;

import java.io.IOException;

class ASN1Sequence$2 implements ASN1SequenceParser {
    private int pos = 0;
    final /* synthetic */ ASN1Sequence this$0;
    final /* synthetic */ int val$count;

    ASN1Sequence$2(ASN1Sequence aSN1Sequence, int i) {
        this.this$0 = aSN1Sequence;
        this.val$count = i;
    }

    public ASN1Primitive getLoadedObject() {
        return this.this$0;
    }

    public ASN1Encodable readObject() throws IOException {
        int i = this.val$count;
        int i2 = this.pos;
        if (i == i2) {
            return null;
        }
        ASN1Encodable[] aSN1EncodableArr = this.this$0.elements;
        this.pos = i2 + 1;
        ASN1Encodable aSN1Encodable = aSN1EncodableArr[i2];
        if (aSN1Encodable instanceof ASN1Sequence) {
            return ((ASN1Sequence) aSN1Encodable).parser();
        }
        if (aSN1Encodable instanceof ASN1Set) {
            aSN1Encodable = ((ASN1Set) aSN1Encodable).parser();
        }
        return aSN1Encodable;
    }

    public ASN1Primitive toASN1Primitive() {
        return this.this$0;
    }
}
