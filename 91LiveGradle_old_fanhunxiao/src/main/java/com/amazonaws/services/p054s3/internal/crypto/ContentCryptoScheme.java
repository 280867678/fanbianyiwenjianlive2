package com.amazonaws.services.p054s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.ContentCryptoScheme */
abstract class ContentCryptoScheme {
    static final ContentCryptoScheme AES_GCM = new AesGcm();

    /* access modifiers changed from: package-private */
    public abstract int getBlockSizeInBytes();

    /* access modifiers changed from: package-private */
    public abstract String getCipherAlgorithm();

    /* access modifiers changed from: package-private */
    public abstract int getIVLengthInBytes();

    /* access modifiers changed from: package-private */
    public abstract String getKeyGeneratorAlgorithm();

    /* access modifiers changed from: package-private */
    public abstract int getKeyLengthInBits();

    /* access modifiers changed from: package-private */
    public String getSpecificCipherProvider() {
        return null;
    }

    /* access modifiers changed from: package-private */
    public int getTagLengthInBits() {
        return 0;
    }

    ContentCryptoScheme() {
    }

    static {
        new AesCbc();
        new AesCtr();
    }

    public String toString() {
        return "cipherAlgo=" + getCipherAlgorithm() + ", blockSizeInBytes=" + getBlockSizeInBytes() + ", ivLengthInBytes=" + getIVLengthInBytes() + ", keyGenAlgo=" + getKeyGeneratorAlgorithm() + ", keyLengthInBits=" + getKeyLengthInBits() + ", specificProvider=" + getSpecificCipherProvider() + ", tagLengthInBits=" + getTagLengthInBits();
    }
}
