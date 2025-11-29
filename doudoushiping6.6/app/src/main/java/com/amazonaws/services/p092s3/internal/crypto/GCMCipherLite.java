package com.amazonaws.services.p092s3.internal.crypto;

import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;

@Deprecated
/* renamed from: com.amazonaws.services.s3.internal.crypto.GCMCipherLite */
/* loaded from: classes2.dex */
final class GCMCipherLite extends CipherLite {

    /* renamed from: b */
    private static final int f8518b = 8;

    /* renamed from: c */
    private static final int f8519c = ContentCryptoScheme.f8494f.mo63156g() / 8;

    /* renamed from: d */
    private final int f8520d;

    /* renamed from: e */
    private long f8521e;

    /* renamed from: f */
    private boolean f8522f;

    /* renamed from: g */
    private long f8523g;

    /* renamed from: h */
    private long f8524h;

    /* renamed from: i */
    private CipherLite f8525i;

    /* renamed from: j */
    private byte[] f8526j;

    /* renamed from: k */
    private boolean f8527k;

    /* renamed from: l */
    private boolean f8528l;

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: l */
    public boolean mo63089l() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GCMCipherLite(Cipher cipher, SecretKey secretKey, int i) {
        super(cipher, ContentCryptoScheme.f8494f, secretKey, i);
        this.f8520d = i == 1 ? f8519c : 0;
        if (i != 1 && i != 2) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: c */
    public byte[] mo63091c() throws IllegalBlockSizeException, BadPaddingException {
        byte[] bArr;
        if (!this.f8527k) {
            this.f8527k = true;
            this.f8526j = super.mo63091c();
            if (this.f8526j == null) {
                return null;
            }
            this.f8521e += m63094b(bArr.length - this.f8520d);
            return (byte[]) this.f8526j.clone();
        } else if (!this.f8528l) {
            byte[] bArr2 = this.f8526j;
            if (bArr2 == null) {
                return null;
            }
            return (byte[]) bArr2.clone();
        } else {
            throw new SecurityException();
        }
    }

    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: b */
    final byte[] mo63093b(byte[] bArr) throws IllegalBlockSizeException, BadPaddingException {
        return m63090c(bArr, 0, bArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: a */
    public final byte[] mo63095a(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        return m63090c(bArr, i, i2);
    }

    /* renamed from: c */
    private final byte[] m63090c(byte[] bArr, int i, int i2) throws IllegalBlockSizeException, BadPaddingException {
        byte[] bArr2;
        if (!this.f8527k) {
            this.f8527k = true;
            this.f8526j = super.mo63095a(bArr, i, i2);
            if (this.f8526j == null) {
                return null;
            }
            this.f8521e += m63094b(bArr2.length - this.f8520d);
            return (byte[]) this.f8526j.clone();
        } else if (this.f8528l) {
            throw new SecurityException();
        } else if (2 == m63209k()) {
            byte[] bArr3 = this.f8526j;
            if (bArr3 == null) {
                return null;
            }
            return (byte[]) bArr3.clone();
        } else {
            byte[] bArr4 = this.f8526j;
            int length = bArr4.length;
            int i3 = this.f8520d;
            int i4 = length - i3;
            if (i2 == i4) {
                return (byte[]) bArr4.clone();
            }
            if (i2 < i4 && i2 + this.f8523g == this.f8521e) {
                return Arrays.copyOfRange(bArr4, (bArr4.length - i3) - i2, bArr4.length);
            }
            throw new IllegalStateException("Inconsistent re-rencryption");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: b */
    public byte[] mo63092b(byte[] bArr, int i, int i2) {
        byte[] bArr2;
        CipherLite cipherLite = this.f8525i;
        boolean z = true;
        int i3 = 0;
        if (cipherLite == null) {
            bArr2 = super.mo63092b(bArr, i, i2);
            if (bArr2 == null) {
                if (bArr.length <= 0) {
                    z = false;
                }
                this.f8522f = z;
                return null;
            }
            this.f8521e += m63094b(bArr2.length);
            if (bArr2.length != 0 || i2 <= 0) {
                z = false;
            }
            this.f8522f = z;
        } else {
            bArr2 = cipherLite.mo63092b(bArr, i, i2);
            if (bArr2 == null) {
                return null;
            }
            this.f8523g += bArr2.length;
            long j = this.f8523g;
            long j2 = this.f8521e;
            if (j == j2) {
                this.f8525i = null;
            } else if (j > j2) {
                if (1 != m63209k()) {
                    byte[] bArr3 = this.f8526j;
                    if (bArr3 != null) {
                        i3 = bArr3.length;
                    }
                    long j3 = this.f8521e;
                    long j4 = i3;
                    this.f8523g = j3 - j4;
                    this.f8525i = null;
                    return Arrays.copyOf(bArr2, (int) ((j3 - (this.f8523g - bArr2.length)) - j4));
                }
                throw new IllegalStateException("currentCount=" + this.f8523g + " > outputByteCount=" + this.f8521e);
            }
        }
        return bArr2;
    }

    /* renamed from: b */
    private int m63094b(int i) {
        if (this.f8521e + i <= 68719476704L) {
            return i;
        }
        this.f8528l = true;
        throw new SecurityException("Number of bytes processed has exceeded the maximum allowed by AES/GCM; [outputByteCount=" + this.f8521e + ", delta=" + i + "]");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: m */
    public long mo63088m() {
        this.f8524h = this.f8525i == null ? this.f8521e : this.f8523g;
        return this.f8524h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.amazonaws.services.p092s3.internal.crypto.CipherLite
    /* renamed from: n */
    public void mo63087n() {
        if (this.f8524h < this.f8521e || this.f8522f) {
            try {
                this.f8525i = mo63208a(this.f8524h);
                this.f8523g = this.f8524h;
            } catch (Exception e) {
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException(e);
                }
            }
        }
    }

    /* renamed from: o */
    byte[] m63086o() {
        byte[] bArr = this.f8526j;
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    /* renamed from: p */
    byte[] m63085p() {
        byte[] bArr;
        if (m63209k() != 1 || (bArr = this.f8526j) == null) {
            return null;
        }
        return Arrays.copyOfRange(bArr, bArr.length - this.f8520d, bArr.length);
    }

    /* renamed from: q */
    long m63084q() {
        return this.f8521e;
    }

    /* renamed from: r */
    long m63083r() {
        return this.f8523g;
    }

    /* renamed from: s */
    long m63082s() {
        return this.f8524h;
    }
}
