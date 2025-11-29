package org.bouncycastle.asn1;

import org.bouncycastle.util.Arrays;

class ASN1ObjectIdentifier$OidHandle {
    private final byte[] enc;
    private final int key;

    ASN1ObjectIdentifier$OidHandle(byte[] bArr) {
        this.key = Arrays.hashCode(bArr);
        this.enc = bArr;
    }

    public boolean equals(Object obj) {
        return obj instanceof ASN1ObjectIdentifier$OidHandle ? Arrays.areEqual(this.enc, ((ASN1ObjectIdentifier$OidHandle) obj).enc) : false;
    }

    public int hashCode() {
        return this.key;
    }
}
