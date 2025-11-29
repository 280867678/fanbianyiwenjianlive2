package com.amazonaws.services.p092s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.MultipartUploadCbcContext */
/* loaded from: classes2.dex */
final class MultipartUploadCbcContext extends MultipartUploadCryptoContext {

    /* renamed from: a */
    private byte[] f8534a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultipartUploadCbcContext(String str, String str2, ContentCryptoMaterial contentCryptoMaterial) {
        super(str, str2, contentCryptoMaterial);
    }

    /* renamed from: a */
    public void m63079a(byte[] bArr) {
        this.f8534a = bArr;
    }

    /* renamed from: a */
    public byte[] m63080a() {
        return this.f8534a;
    }
}
