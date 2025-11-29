package org.bouncycastle.asn1;

import java.util.Enumeration;
import java.util.NoSuchElementException;

class ASN1Sequence$1 implements Enumeration {
    private int pos = 0;
    final /* synthetic */ ASN1Sequence this$0;

    ASN1Sequence$1(ASN1Sequence aSN1Sequence) {
        this.this$0 = aSN1Sequence;
    }

    public boolean hasMoreElements() {
        return this.pos < this.this$0.elements.length;
    }

    public Object nextElement() {
        int i = this.pos;
        ASN1Encodable[] aSN1EncodableArr = this.this$0.elements;
        if (i < aSN1EncodableArr.length) {
            this.pos = i + 1;
            return aSN1EncodableArr[i];
        }
        throw new NoSuchElementException();
    }
}
