package com.amazonaws.services.p092s3.internal.crypto;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.AesCtr */
/* loaded from: classes2.dex */
class AesCtr extends ContentCryptoScheme {

    /* renamed from: h */
    private static final int f8452h = 16;

    /* renamed from: i */
    private static final int f8453i = 12;

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: b */
    String mo63162b() {
        return "AES/CTR/NoPadding";
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: e */
    int mo63158e() {
        return 16;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: f */
    long mo63157f() {
        return -1L;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: a */
    String mo63170a() {
        return f8494f.mo63170a();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: c */
    int mo63160c() {
        return f8494f.mo63160c();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: d */
    int mo63159d() {
        return f8494f.mo63159d();
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: a */
    byte[] mo63163a(byte[] bArr, long j) {
        if (bArr.length == 12) {
            int d = mo63159d();
            long j2 = d;
            long j3 = j / j2;
            if (j2 * j3 == j) {
                return m63161b(m63225a(bArr), j3);
            }
            throw new IllegalArgumentException("Expecting byteOffset to be multiple of 16, but got blockOffset=" + j3 + ", blockSize=" + d + ", byteOffset=" + j);
        }
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    private byte[] m63225a(byte[] bArr) {
        int d = mo63159d();
        byte[] bArr2 = new byte[d];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        bArr2[d - 1] = 1;
        return m63161b(bArr2, 1L);
    }
}
