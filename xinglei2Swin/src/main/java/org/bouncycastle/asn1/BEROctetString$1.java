package org.bouncycastle.asn1;

import java.util.Enumeration;
import java.util.NoSuchElementException;

class BEROctetString$1 implements Enumeration {
    int pos = 0;
    final /* synthetic */ BEROctetString this$0;

    BEROctetString$1(BEROctetString bEROctetString) {
        this.this$0 = bEROctetString;
    }

    public boolean hasMoreElements() {
        return this.pos < this.this$0.string.length;
    }

    public Object nextElement() {
        int i = this.pos;
        ASN1OctetString aSN1OctetString = this.this$0;
        byte[] bArr = aSN1OctetString.string;
        if (i < bArr.length) {
            i = Math.min(bArr.length - i, BEROctetString.access$000(aSN1OctetString));
            Object obj = new byte[i];
            System.arraycopy(this.this$0.string, this.pos, obj, 0, i);
            this.pos += i;
            return new DEROctetString(obj);
        }
        throw new NoSuchElementException();
    }
}
