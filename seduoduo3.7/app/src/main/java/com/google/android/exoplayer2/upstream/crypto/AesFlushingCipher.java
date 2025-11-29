package com.google.android.exoplayer2.upstream.crypto;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class AesFlushingCipher {

    /* renamed from: a */
    public final Cipher f19427a;

    /* renamed from: b */
    public final int f19428b;

    /* renamed from: c */
    public final byte[] f19429c;

    /* renamed from: d */
    public final byte[] f19430d;

    /* renamed from: e */
    public int f19431e;

    public AesFlushingCipher(int i, byte[] bArr, long j, long j2) {
        try {
            this.f19427a = Cipher.getInstance("AES/CTR/NoPadding");
            this.f19428b = this.f19427a.getBlockSize();
            this.f19429c = new byte[this.f19428b];
            this.f19430d = new byte[this.f19428b];
            long j3 = j2 / this.f19428b;
            int i2 = (int) (j2 % this.f19428b);
            this.f19427a.init(i, new SecretKeySpec(bArr, Util.m25294b(this.f19427a.getAlgorithm(), "/")[0]), new IvParameterSpec(m25723a(j, j3)));
            if (i2 != 0) {
                m25722a(new byte[i2], 0, i2);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m25722a(byte[] bArr, int i, int i2) {
        m25720b(bArr, i, i2, bArr, i);
    }

    /* renamed from: b */
    public void m25720b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        do {
            int i5 = this.f19431e;
            if (i5 > 0) {
                bArr2[i3] = (byte) (bArr[i4] ^ this.f19430d[this.f19428b - i5]);
                i3++;
                i4++;
                this.f19431e = i5 - 1;
                i2--;
            } else {
                int a = m25721a(bArr, i4, i2, bArr2, i3);
                if (i2 != a) {
                    int i6 = i2 - a;
                    boolean z = true;
                    Assertions.m25710b(i6 < this.f19428b);
                    int i7 = i3 + a;
                    this.f19431e = this.f19428b - i6;
                    if (m25721a(this.f19429c, 0, this.f19431e, this.f19430d, 0) != this.f19428b) {
                        z = false;
                    }
                    Assertions.m25710b(z);
                    for (int i8 = 0; i8 < i6; i8++) {
                        i7++;
                        bArr2[i7] = this.f19430d[i8];
                    }
                    return;
                }
                return;
            }
        } while (i2 != 0);
    }

    /* renamed from: a */
    public final int m25721a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        try {
            return this.f19427a.update(bArr, i, i2, bArr2, i3);
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public final byte[] m25723a(long j, long j2) {
        return ByteBuffer.allocate(16).putLong(j).putLong(j2).array();
    }
}
