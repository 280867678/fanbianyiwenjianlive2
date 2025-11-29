package com.amazonaws.services.p092s3.internal.crypto;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.NullCipher;
import javax.crypto.SecretKey;

/* JADX INFO: Access modifiers changed from: package-private */
@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.CipherLite */
/* loaded from: classes2.dex */
public class CipherLite {

    /* renamed from: a */
    static final CipherLite f8469a = new CipherLite() { // from class: com.amazonaws.services.s3.internal.crypto.CipherLite.1
        @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
        /* renamed from: a */
        CipherLite mo63208a(long j) {
            return this;
        }

        @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
        /* renamed from: b */
        CipherLite mo63207b() {
            return this;
        }
    };

    /* renamed from: b */
    private final Cipher f8470b;

    /* renamed from: c */
    private final ContentCryptoScheme f8471c;

    /* renamed from: d */
    private final SecretKey f8472d;

    /* renamed from: e */
    private final int f8473e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean mo63089l() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public long mo63088m() {
        return -1L;
    }

    private CipherLite() {
        this.f8470b = new NullCipher();
        this.f8471c = null;
        this.f8472d = null;
        this.f8473e = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CipherLite(Cipher cipher, ContentCryptoScheme contentCryptoScheme, SecretKey secretKey, int i) {
        this.f8470b = cipher;
        this.f8471c = contentCryptoScheme;
        this.f8472d = secretKey;
        this.f8473e = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CipherLite m63219a() {
        return this.f8471c.m63165a(this.f8472d, this.f8470b.getIV(), this.f8473e, this.f8470b.getProvider());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CipherLite m63217a(byte[] bArr) {
        return this.f8471c.m63165a(this.f8472d, bArr, this.f8473e, this.f8470b.getProvider());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public CipherLite mo63208a(long j) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        return this.f8471c.mo63164a(this.f8472d, this.f8470b.getIV(), this.f8473e, this.f8470b.getProvider(), j);
    }

    /* renamed from: b */
    CipherLite mo63207b() throws InvalidKeyException, NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidAlgorithmParameterException {
        int i = this.f8473e;
        int i2 = 1;
        if (i != 2) {
            if (i == 1) {
                i2 = 2;
            } else {
                throw new UnsupportedOperationException();
            }
        }
        return this.f8471c.m63165a(this.f8472d, this.f8470b.getIV(), i2, this.f8470b.getProvider());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public byte[] mo63091c() throws IllegalBlockSizeException, BadPaddingException {
        return this.f8470b.doFinal();
    }

    /* renamed from: b */
    byte[] mo63093b(byte[] bArr) throws IllegalBlockSizeException, BadPaddingException {
        return this.f8470b.doFinal(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] mo63095a(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        return this.f8470b.doFinal(bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public byte[] mo63092b(byte[] bArr, int i, int i2) {
        return this.f8470b.update(bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final String m63216d() {
        return this.f8470b.getAlgorithm();
    }

    /* renamed from: e */
    final Provider m63215e() {
        return this.f8470b.getProvider();
    }

    /* renamed from: f */
    final String m63214f() {
        return this.f8472d.getAlgorithm();
    }

    /* renamed from: g */
    final Cipher m63213g() {
        return this.f8470b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public final ContentCryptoScheme m63212h() {
        return this.f8471c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public final byte[] m63211i() {
        return this.f8470b.getIV();
    }

    /* renamed from: j */
    final int m63210j() {
        return this.f8470b.getBlockSize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public final int m63209k() {
        return this.f8473e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void mo63087n() {
        throw new IllegalStateException("mark/reset not supported");
    }

    /* renamed from: a */
    int m63218a(int i) {
        return this.f8470b.getOutputSize(i);
    }
}
