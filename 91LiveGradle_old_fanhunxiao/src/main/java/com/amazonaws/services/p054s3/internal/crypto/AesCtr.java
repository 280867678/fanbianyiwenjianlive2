package com.amazonaws.services.p054s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.AesCtr */
class AesCtr extends ContentCryptoScheme {
    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public String getCipherAlgorithm() {
        return "AES/CTR/NoPadding";
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getIVLengthInBytes() {
        return 16;
    }

    AesCtr() {
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public String getKeyGeneratorAlgorithm() {
        return ContentCryptoScheme.AES_GCM.getKeyGeneratorAlgorithm();
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getKeyLengthInBits() {
        return ContentCryptoScheme.AES_GCM.getKeyLengthInBits();
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getBlockSizeInBytes() {
        return ContentCryptoScheme.AES_GCM.getBlockSizeInBytes();
    }
}
