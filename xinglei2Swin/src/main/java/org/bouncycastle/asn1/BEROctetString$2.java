package org.bouncycastle.asn1;

import java.util.Enumeration;
import java.util.NoSuchElementException;

class BEROctetString$2 implements Enumeration {
    int counter = 0;
    final /* synthetic */ BEROctetString this$0;

    BEROctetString$2(BEROctetString bEROctetString) {
        this.this$0 = bEROctetString;
    }

    public boolean hasMoreElements() {
        return this.counter < BEROctetString.access$100(this.this$0).length;
    }

    public Object nextElement() {
        if (this.counter < BEROctetString.access$100(this.this$0).length) {
            ASN1OctetString[] access$100 = BEROctetString.access$100(this.this$0);
            int i = this.counter;
            this.counter = i + 1;
            return access$100[i];
        }
        throw new NoSuchElementException();
    }
}
