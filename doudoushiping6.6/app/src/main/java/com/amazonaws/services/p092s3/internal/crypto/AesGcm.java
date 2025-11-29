package com.amazonaws.services.p092s3.internal.crypto;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.AesGcm */
/* loaded from: classes2.dex */
class AesGcm extends ContentCryptoScheme {

    /* renamed from: h */
    private static final int f8454h = 256;

    /* renamed from: i */
    private static final int f8455i = 16;

    /* renamed from: j */
    private static final int f8456j = 12;

    /* renamed from: k */
    private static final int f8457k = 128;

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: a */
    String mo63170a() {
        return JceEncryptionConstants.f8529a;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: b */
    String mo63162b() {
        return "AES/GCM/NoPadding";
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
        return 12;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: f */
    long mo63157f() {
        return 68719476704L;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: g */
    int mo63156g() {
        return 128;
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: h */
    String mo63155h() {
        return "BC";
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: a */
    CipherLite mo63164a(SecretKey secretKey, byte[] bArr, int i, Provider provider, long j) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        return f8495g.m63165a(secretKey, f8495g.mo63163a(bArr, j), i, provider);
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.ContentCryptoScheme
    /* renamed from: a */
    protected CipherLite mo63167a(Cipher cipher, SecretKey secretKey, int i) {
        return new GCMCipherLite(cipher, secretKey, i);
    }
}
