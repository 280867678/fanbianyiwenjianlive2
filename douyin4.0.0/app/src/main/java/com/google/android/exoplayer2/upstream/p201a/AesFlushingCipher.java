package com.google.android.exoplayer2.upstream.p201a;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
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
    private final Cipher f20098a;

    /* renamed from: b */
    private final int f20099b;

    /* renamed from: c */
    private final byte[] f20100c;

    /* renamed from: d */
    private final byte[] f20101d;

    /* renamed from: e */
    private int f20102e;

    public AesFlushingCipher(int i, byte[] bArr, long j, long j2) {
        try {
            this.f20098a = Cipher.getInstance("AES/CTR/NoPadding");
            this.f20099b = this.f20098a.getBlockSize();
            this.f20100c = new byte[this.f20099b];
            this.f20101d = new byte[this.f20099b];
            long j3 = j2 / this.f20099b;
            int i2 = (int) (j2 % this.f20099b);
            this.f20098a.init(i, new SecretKeySpec(bArr, C2855ab.m22926b(this.f20098a.getAlgorithm(), "/")[0]), new IvParameterSpec(m23212a(j, j3)));
            if (i2 != 0) {
                m23211a(new byte[i2], 0, i2);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m23211a(byte[] bArr, int i, int i2) {
        m23210a(bArr, i, i2, bArr, i);
    }

    /* renamed from: a */
    public void m23210a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        do {
            int i5 = this.f20102e;
            if (i5 > 0) {
                bArr2[i3] = (byte) (bArr[i4] ^ this.f20101d[this.f20099b - i5]);
                i3++;
                i4++;
                this.f20102e = i5 - 1;
                i2--;
            } else {
                int b = m23209b(bArr, i4, i2, bArr2, i3);
                if (i2 != b) {
                    int i6 = i2 - b;
                    boolean z = true;
                    Assertions.m22985b(i6 < this.f20099b);
                    int i7 = i3 + b;
                    this.f20102e = this.f20099b - i6;
                    if (m23209b(this.f20100c, 0, this.f20102e, this.f20101d, 0) != this.f20099b) {
                        z = false;
                    }
                    Assertions.m22985b(z);
                    for (int i8 = 0; i8 < i6; i8++) {
                        i7++;
                        bArr2[i7] = this.f20101d[i8];
                    }
                    return;
                }
                return;
            }
        } while (i2 != 0);
    }

    /* renamed from: b */
    private int m23209b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        try {
            return this.f20098a.update(bArr, i, i2, bArr2, i3);
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private byte[] m23212a(long j, long j2) {
        return ByteBuffer.allocate(16).putLong(j).putLong(j2).array();
    }
}
