package org.bouncycastle.its.asn1;

import org.bouncycastle.asn1.ASN1Sequence;

public class EncryptedData {
    private EncryptedData(ASN1Sequence aSN1Sequence) {
    }

    public static EncryptedData getInstance(Object obj) {
        return obj instanceof EncryptedData ? (EncryptedData) obj : obj != null ? new EncryptedData(ASN1Sequence.getInstance(obj)) : null;
    }
}
