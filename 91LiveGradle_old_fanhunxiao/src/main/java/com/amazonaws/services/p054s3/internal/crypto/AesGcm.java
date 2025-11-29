package com.amazonaws.services.p054s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.AesGcm */
class AesGcm extends ContentCryptoScheme {
    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getBlockSizeInBytes() {
        return 16;
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public String getCipherAlgorithm() {
        return "AES/GCM/NoPadding";
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getIVLengthInBytes() {
        return 12;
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

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public String getSpecificCipherProvider() {
        return "BC";
    }

    /* access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p054s3.internal.crypto.ContentCryptoScheme
    public int getTagLengthInBits() {
        return 128;
    }

    AesGcm() {
    }
}
