package com.google.android.exoplayer2.upstream.p218a;

import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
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
/* loaded from: classes4.dex */
public final class C6748c {

    /* renamed from: a */
    private final Cipher f22212a;

    /* renamed from: b */
    private final int f22213b;

    /* renamed from: c */
    private final byte[] f22214c;

    /* renamed from: d */
    private final byte[] f22215d;

    /* renamed from: e */
    private int f22216e;

    public C6748c(int i, byte[] bArr, long j, long j2) {
        try {
            this.f22212a = Cipher.getInstance("AES/CTR/NoPadding");
            this.f22213b = this.f22212a.getBlockSize();
            this.f22214c = new byte[this.f22213b];
            this.f22215d = new byte[this.f22213b];
            long j3 = j2 / this.f22213b;
            int i2 = (int) (j2 % this.f22213b);
            this.f22212a.init(i, new SecretKeySpec(bArr, C6812ad.m47749b(this.f22212a.getAlgorithm(), "/")[0]), new IvParameterSpec(m48058a(j, j3)));
            if (i2 != 0) {
                m48057a(new byte[i2], 0, i2);
            }
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchPaddingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public void m48057a(byte[] bArr, int i, int i2) {
        m48056a(bArr, i, i2, bArr, i);
    }

    /* renamed from: a */
    public void m48056a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i;
        do {
            int i5 = this.f22216e;
            if (i5 > 0) {
                bArr2[i3] = (byte) (bArr[i4] ^ this.f22215d[this.f22213b - i5]);
                i3++;
                i4++;
                this.f22216e = i5 - 1;
                i2--;
            } else {
                int b = m48055b(bArr, i4, i2, bArr2, i3);
                if (i2 != b) {
                    int i6 = i2 - b;
                    boolean z = true;
                    C6808a.m47822b(i6 < this.f22213b);
                    int i7 = i3 + b;
                    this.f22216e = this.f22213b - i6;
                    if (m48055b(this.f22214c, 0, this.f22216e, this.f22215d, 0) != this.f22213b) {
                        z = false;
                    }
                    C6808a.m47822b(z);
                    for (int i8 = 0; i8 < i6; i8++) {
                        i7++;
                        bArr2[i7] = this.f22215d[i8];
                    }
                    return;
                }
                return;
            }
        } while (i2 != 0);
    }

    /* renamed from: b */
    private int m48055b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        try {
            return this.f22212a.update(bArr, i, i2, bArr2, i3);
        } catch (ShortBufferException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private byte[] m48058a(long j, long j2) {
        return ByteBuffer.allocate(16).putLong(j).putLong(j2).array();
    }
}
