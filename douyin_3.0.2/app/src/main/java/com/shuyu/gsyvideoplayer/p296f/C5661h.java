package com.shuyu.gsyvideoplayer.p296f;

import androidx.core.app.FrameMetricsAggregator;
import java.io.IOException;
import java.io.OutputStream;
import kotlinx.coroutines.scheduling.C6359n;

/* compiled from: AnimatedGifEncoder.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.h */
/* loaded from: classes2.dex */
class C5661h {

    /* renamed from: a */
    static final int f30188a = 12;

    /* renamed from: b */
    static final int f30189b = 5003;

    /* renamed from: t */
    private static final int f30190t = -1;

    /* renamed from: c */
    int f30191c;

    /* renamed from: e */
    int f30193e;

    /* renamed from: l */
    int f30200l;

    /* renamed from: m */
    int f30201m;

    /* renamed from: n */
    int f30202n;

    /* renamed from: r */
    int f30206r;

    /* renamed from: u */
    private int f30208u;

    /* renamed from: v */
    private int f30209v;

    /* renamed from: w */
    private byte[] f30210w;

    /* renamed from: x */
    private int f30211x;

    /* renamed from: y */
    private int f30212y;

    /* renamed from: z */
    private int f30213z;

    /* renamed from: d */
    int f30192d = 12;

    /* renamed from: f */
    int f30194f = 4096;

    /* renamed from: g */
    int[] f30195g = new int[f30189b];

    /* renamed from: h */
    int[] f30196h = new int[f30189b];

    /* renamed from: i */
    int f30197i = f30189b;

    /* renamed from: j */
    int f30198j = 0;

    /* renamed from: k */
    boolean f30199k = false;

    /* renamed from: o */
    int f30203o = 0;

    /* renamed from: p */
    int f30204p = 0;

    /* renamed from: q */
    int[] f30205q = {0, 1, 3, 7, 15, 31, 63, C6359n.f32699c, 255, FrameMetricsAggregator.f2757s, 1023, 2047, 4095, 8191, 16383, 32767, 65535};

    /* renamed from: s */
    byte[] f30207s = new byte[256];

    /* renamed from: b */
    final int m5447b(int i) {
        return (1 << i) - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C5661h(int i, int i2, byte[] bArr, int i3) {
        this.f30208u = i;
        this.f30209v = i2;
        this.f30210w = bArr;
        this.f30211x = Math.max(2, i3);
    }

    /* renamed from: a */
    void m5451a(byte b, OutputStream outputStream) throws IOException {
        byte[] bArr = this.f30207s;
        int i = this.f30206r;
        this.f30206r = i + 1;
        bArr[i] = b;
        if (this.f30206r >= 254) {
            m5444c(outputStream);
        }
    }

    /* renamed from: a */
    void m5448a(OutputStream outputStream) throws IOException {
        m5450a(this.f30197i);
        int i = this.f30201m;
        this.f30198j = i + 2;
        this.f30199k = true;
        m5446b(i, outputStream);
    }

    /* renamed from: a */
    void m5450a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.f30195g[i2] = -1;
        }
    }

    /* renamed from: a */
    void m5449a(int i, OutputStream outputStream) throws IOException {
        int[] iArr;
        this.f30200l = i;
        int i2 = 0;
        this.f30199k = false;
        this.f30191c = this.f30200l;
        this.f30193e = m5447b(this.f30191c);
        this.f30201m = 1 << (i - 1);
        int i3 = this.f30201m;
        this.f30202n = i3 + 1;
        this.f30198j = i3 + 2;
        this.f30206r = 0;
        int a = m5452a();
        for (int i4 = this.f30197i; i4 < 65536; i4 *= 2) {
            i2++;
        }
        int i5 = 8 - i2;
        int i6 = this.f30197i;
        m5450a(i6);
        m5446b(this.f30201m, outputStream);
        while (true) {
            int a2 = m5452a();
            if (a2 != -1) {
                int i7 = (a2 << this.f30192d) + a;
                int i8 = (a2 << i5) ^ a;
                int[] iArr2 = this.f30195g;
                if (iArr2[i8] == i7) {
                    a = this.f30196h[i8];
                } else {
                    if (iArr2[i8] >= 0) {
                        int i9 = i6 - i8;
                        if (i8 == 0) {
                            i9 = 1;
                        }
                        do {
                            i8 -= i9;
                            if (i8 < 0) {
                                i8 += i6;
                            }
                            iArr = this.f30195g;
                            if (iArr[i8] == i7) {
                                a = this.f30196h[i8];
                                break;
                            }
                        } while (iArr[i8] >= 0);
                    }
                    m5446b(a, outputStream);
                    int i10 = this.f30198j;
                    if (i10 < this.f30194f) {
                        int[] iArr3 = this.f30196h;
                        this.f30198j = i10 + 1;
                        iArr3[i8] = i10;
                        this.f30195g[i8] = i7;
                    } else {
                        m5448a(outputStream);
                    }
                    a = a2;
                }
            } else {
                m5446b(a, outputStream);
                m5446b(this.f30202n, outputStream);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m5445b(OutputStream outputStream) throws IOException {
        outputStream.write(this.f30211x);
        this.f30212y = this.f30208u * this.f30209v;
        this.f30213z = 0;
        m5449a(this.f30211x + 1, outputStream);
        outputStream.write(0);
    }

    /* renamed from: c */
    void m5444c(OutputStream outputStream) throws IOException {
        int i = this.f30206r;
        if (i > 0) {
            outputStream.write(i);
            outputStream.write(this.f30207s, 0, this.f30206r);
            this.f30206r = 0;
        }
    }

    /* renamed from: a */
    private int m5452a() {
        int i = this.f30212y;
        if (i == 0) {
            return -1;
        }
        this.f30212y = i - 1;
        byte[] bArr = this.f30210w;
        int i2 = this.f30213z;
        this.f30213z = i2 + 1;
        return bArr[i2] & 255;
    }

    /* renamed from: b */
    void m5446b(int i, OutputStream outputStream) throws IOException {
        int i2 = this.f30203o;
        int[] iArr = this.f30205q;
        int i3 = this.f30204p;
        this.f30203o = i2 & iArr[i3];
        if (i3 > 0) {
            this.f30203o |= i << i3;
        } else {
            this.f30203o = i;
        }
        this.f30204p += this.f30191c;
        while (this.f30204p >= 8) {
            m5451a((byte) (this.f30203o & 255), outputStream);
            this.f30203o >>= 8;
            this.f30204p -= 8;
        }
        if (this.f30198j > this.f30193e || this.f30199k) {
            if (this.f30199k) {
                int i4 = this.f30200l;
                this.f30191c = i4;
                this.f30193e = m5447b(i4);
                this.f30199k = false;
            } else {
                this.f30191c++;
                int i5 = this.f30191c;
                if (i5 == this.f30192d) {
                    this.f30193e = this.f30194f;
                } else {
                    this.f30193e = m5447b(i5);
                }
            }
        }
        if (i == this.f30202n) {
            while (this.f30204p > 0) {
                m5451a((byte) (this.f30203o & 255), outputStream);
                this.f30203o >>= 8;
                this.f30204p -= 8;
            }
            m5444c(outputStream);
        }
    }
}
