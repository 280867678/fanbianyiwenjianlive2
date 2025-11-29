package com.google.android.exoplayer2.upstream.x;

import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: AesFlushingCipher.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Cipher f5616a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5617b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f5618c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f5619d;
    private int e;

    public c(int i, byte[] bArr, long j, long j2) {
        try {
            this.f5616a = Cipher.getInstance("AES/CTR/NoPadding");
            this.f5617b = this.f5616a.getBlockSize();
            this.f5618c = new byte[this.f5617b];
            this.f5619d = new byte[this.f5617b];
            long j3 = j2 / this.f5617b;
            int i2 = (int) (j2 % this.f5617b);
            this.f5616a.init(i, new SecretKeySpec(bArr, b0.b(this.f5616a.getAlgorithm(), "/")[0]), new IvParameterSpec(a(j, j3)));
            if (i2 != 0) {
                a(new byte[i2], 0, i2);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    private int b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        try {
            return this.f5616a.update(bArr, i, i2, bArr2, i3);
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    public void a(byte[] bArr, int i, int i2) {
        a(bArr, i, i2, bArr, i);
    }

    public void a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        do {
            int i5 = this.e;
            if (i5 > 0) {
                bArr2[i3] = (byte) (bArr[i4] ^ this.f5619d[this.f5617b - i5]);
                i3++;
                i4++;
                this.e = i5 - 1;
                i2--;
            } else {
                int b2 = b(bArr, i4, i2, bArr2, i3);
                if (i2 != b2) {
                    int i6 = i2 - b2;
                    boolean z = true;
                    a.b(i6 < this.f5617b);
                    int i7 = i3 + b2;
                    this.e = this.f5617b - i6;
                    if (b(this.f5618c, 0, this.e, this.f5619d, 0) != this.f5617b) {
                        z = false;
                    }
                    a.b(z);
                    for (int i8 = 0; i8 < i6; i8++) {
                        i7++;
                        bArr2[i7] = this.f5619d[i8];
                    }
                    return;
                }
                return;
            }
        } while (i2 != 0);
    }

    private byte[] a(long j, long j2) {
        return ByteBuffer.allocate(16).putLong(j).putLong(j2).array();
    }
}
