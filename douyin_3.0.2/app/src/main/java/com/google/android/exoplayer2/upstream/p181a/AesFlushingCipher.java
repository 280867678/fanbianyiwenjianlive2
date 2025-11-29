package com.google.android.exoplayer2.upstream.p181a;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.exoplayer2.upstream.a.c */
/* loaded from: classes.dex */
public final class AesFlushingCipher {

    /* renamed from: a */
    private final Cipher f18072a;

    /* renamed from: b */
    private final int f18073b;

    /* renamed from: c */
    private final byte[] f18074c;

    /* renamed from: d */
    private final byte[] f18075d;

    /* renamed from: e */
    private int f18076e;

    public AesFlushingCipher(int i, byte[] bArr, long j, long j2) {
        try {
            this.f18072a = Cipher.getInstance("AES/CTR/NoPadding");
            this.f18073b = this.f18072a.getBlockSize();
            this.f18074c = new byte[this.f18073b];
            this.f18075d = new byte[this.f18073b];
            long j3 = j2 / this.f18073b;
            int i2 = (int) (j2 % this.f18073b);
            this.f18072a.init(i, new SecretKeySpec(bArr, C2493ab.m20341b(this.f18072a.getAlgorithm(), "/")[0]), new IvParameterSpec(m20627a(j, j3)));
            if (i2 != 0) {
                m20626a(new byte[i2], 0, i2);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m20626a(byte[] bArr, int i, int i2) {
        m20625a(bArr, i, i2, bArr, i);
    }

    /* renamed from: a */
    public void m20625a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        do {
            int i5 = this.f18076e;
            if (i5 > 0) {
                bArr2[i3] = (byte) (bArr[i4] ^ this.f18075d[this.f18073b - i5]);
                i3++;
                i4++;
                this.f18076e = i5 - 1;
                i2--;
            } else {
                int b = m20624b(bArr, i4, i2, bArr2, i3);
                if (i2 != b) {
                    int i6 = i2 - b;
                    boolean z = true;
                    Assertions.m20400b(i6 < this.f18073b);
                    int i7 = i3 + b;
                    this.f18076e = this.f18073b - i6;
                    if (m20624b(this.f18074c, 0, this.f18076e, this.f18075d, 0) != this.f18073b) {
                        z = false;
                    }
                    Assertions.m20400b(z);
                    for (int i8 = 0; i8 < i6; i8++) {
                        i7++;
                        bArr2[i7] = this.f18075d[i8];
                    }
                    return;
                }
                return;
            }
        } while (i2 != 0);
    }

    /* renamed from: b */
    private int m20624b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        try {
            return this.f18072a.update(bArr, i, i2, bArr2, i3);
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private byte[] m20627a(long j, long j2) {
        return ByteBuffer.allocate(16).putLong(j).putLong(j2).array();
    }
}
