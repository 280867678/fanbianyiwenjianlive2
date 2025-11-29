package com.amazonaws.services.p092s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.AesCbc */
/* loaded from: classes2.dex */
class AesCbc extends ContentCryptoScheme {

    /* renamed from: h */
    private static final int f8449h = 256;

    /* renamed from: i */
    private static final int f8450i = 16;

    /* renamed from: j */
    private static final int f8451j = 16;

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: a */
    String mo63170a() {
        return JceEncryptionConstants.f8529a;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: b */
    String mo63162b() {
        return JceEncryptionConstants.f8530b;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: c */
    int mo63160c() {
        return 256;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: d */
    int mo63159d() {
        return 16;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: e */
    int mo63158e() {
        return 16;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: f */
    long mo63157f() {
        return 4503599627370496L;
    }
}
