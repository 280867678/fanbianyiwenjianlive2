package com.amazonaws.services.p054s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.AesCbc */
class AesCbc extends ContentCryptoScheme {
    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getBlockSizeInBytes() {
        return 16;
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public String getCipherAlgorithm() {
        return "AES/CBC/PKCS5Padding";
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getIVLengthInBytes() {
        return 16;
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public String getKeyGeneratorAlgorithm() {
        return "AES";
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getKeyLengthInBits() {
        return 256;
    }

    AesCbc() {
    }
}
