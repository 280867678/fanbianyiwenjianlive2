package org.bouncycastle.asn1;

import java.io.IOException;

public class BERSet extends ASN1Set {
    public BERSet(ASN1Encodable aSN1Encodable) {
        super(aSN1Encodable);
    }

    public BERSet(ASN1EncodableVector aSN1EncodableVector) {
        super(aSN1EncodableVector, false);
    }

    BERSet(boolean z, ASN1Encodable[] aSN1EncodableArr) {
        super(z, aSN1EncodableArr);
    }

    public BERSet(ASN1Encodable[] aSN1EncodableArr) {
        super(aSN1EncodableArr, false);
    }

    void encode(ASN1OutputStream aSN1OutputStream, boolean z) throws IOException {
        aSN1OutputStream.writeEncodedIndef(z, 49, this.elements);
    }

    int encodedLength() throws IOException {
        int i = 0;
        for (ASN1Encodable toASN1Primitive : this.elements) {
            i += toASN1Primitive.toASN1Primitive().encodedLength();
        }
        return (i + 2) + 2;
    }
}
