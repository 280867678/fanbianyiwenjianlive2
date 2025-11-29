package com.shuyu.gsyvideoplayer.p325f;

import androidx.core.app.FrameMetricsAggregator;
import java.io.IOException;
import java.io.OutputStream;
import kotlinx.coroutines.scheduling.C7427n;

/* compiled from: AnimatedGifEncoder.java */
/* renamed from: com.shuyu.gsyvideoplayer.f.h */
/* loaded from: classes2.dex */
class C6733h {

    /* renamed from: a */
    static final int f33821a = 12;

    /* renamed from: b */
    static final int f33822b = 5003;

    /* renamed from: t */
    private static final int f33823t = -1;

    /* renamed from: c */
    int f33824c;

    /* renamed from: e */
    int f33826e;

    /* renamed from: l */
    int f33833l;

    /* renamed from: m */
    int f33834m;

    /* renamed from: n */
    int f33835n;

    /* renamed from: r */
    int f33839r;

    /* renamed from: u */
    private int f33841u;

    /* renamed from: v */
    private int f33842v;

    /* renamed from: w */
    private byte[] f33843w;

    /* renamed from: x */
    private int f33844x;

    /* renamed from: y */
    private int f33845y;

    /* renamed from: z */
    private int f33846z;

    /* renamed from: d */
    int f33825d = 12;

    /* renamed from: f */
    int f33827f = 4096;

    /* renamed from: g */
    int[] f33828g = new int[f33822b];

    /* renamed from: h */
    int[] f33829h = new int[f33822b];

    /* renamed from: i */
    int f33830i = f33822b;

    /* renamed from: j */
    int f33831j = 0;

    /* renamed from: k */
    boolean f33832k = false;

    /* renamed from: o */
    int f33836o = 0;

    /* renamed from: p */
    int f33837p = 0;

    /* renamed from: q */
    int[] f33838q = {0, 1, 3, 7, 15, 31, 63, C7427n.f36217c, 255, FrameMetricsAggregator.f4085s, 1023, 2047, 4095, 8191, 16383, 32767, 65535};

    /* renamed from: s */
    byte[] f33840s = new byte[256];

    /* renamed from: b */
    final int m5368b(int i) {
        return (1 << i) - 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6733h(int i, int i2, byte[] bArr, int i3) {
        this.f33841u = i;
        this.f33842v = i2;
        this.f33843w = bArr;
        this.f33844x = Math.max(2, i3);
    }

    /* renamed from: a */
    void m5372a(byte b, OutputStream outputStream) throws IOException {
        byte[] bArr = this.f33840s;
        int i = this.f33839r;
        this.f33839r = i + 1;
        bArr[i] = b;
        if (this.f33839r >= 254) {
            m5365c(outputStream);
        }
    }

    /* renamed from: a */
    void m5369a(OutputStream outputStream) throws IOException {
        m5371a(this.f33830i);
        int i = this.f33834m;
        this.f33831j = i + 2;
        this.f33832k = true;
        m5367b(i, outputStream);
    }

    /* renamed from: a */
    void m5371a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.f33828g[i2] = -1;
        }
    }

    /* renamed from: a */
    void m5370a(int i, OutputStream outputStream) throws IOException {
        int[] iArr;
        this.f33833l = i;
        int i2 = 0;
        this.f33832k = false;
        this.f33824c = this.f33833l;
        this.f33826e = m5368b(this.f33824c);
        this.f33834m = 1 << (i - 1);
        int i3 = this.f33834m;
        this.f33835n = i3 + 1;
        this.f33831j = i3 + 2;
        this.f33839r = 0;
        int a = m5373a();
        for (int i4 = this.f33830i; i4 < 65536; i4 *= 2) {
            i2++;
        }
        int i5 = 8 - i2;
        int i6 = this.f33830i;
        m5371a(i6);
        m5367b(this.f33834m, outputStream);
        while (true) {
            int a2 = m5373a();
            if (a2 != -1) {
                int i7 = (a2 << this.f33825d) + a;
                int i8 = (a2 << i5) ^ a;
                int[] iArr2 = this.f33828g;
                if (iArr2[i8] == i7) {
                    a = this.f33829h[i8];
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
                            iArr = this.f33828g;
                            if (iArr[i8] == i7) {
                                a = this.f33829h[i8];
                                break;
                            }
                        } while (iArr[i8] >= 0);
                    }
                    m5367b(a, outputStream);
                    int i10 = this.f33831j;
                    if (i10 < this.f33827f) {
                        int[] iArr3 = this.f33829h;
                        this.f33831j = i10 + 1;
                        iArr3[i8] = i10;
                        this.f33828g[i8] = i7;
                    } else {
                        m5369a(outputStream);
                    }
                    a = a2;
                }
            } else {
                m5367b(a, outputStream);
                m5367b(this.f33835n, outputStream);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m5366b(OutputStream outputStream) throws IOException {
        outputStream.write(this.f33844x);
        this.f33845y = this.f33841u * this.f33842v;
        this.f33846z = 0;
        m5370a(this.f33844x + 1, outputStream);
        outputStream.write(0);
    }

    /* renamed from: c */
    void m5365c(OutputStream outputStream) throws IOException {
        int i = this.f33839r;
        if (i > 0) {
            outputStream.write(i);
            outputStream.write(this.f33840s, 0, this.f33839r);
            this.f33839r = 0;
        }
    }

    /* renamed from: a */
    private int m5373a() {
        int i = this.f33845y;
        if (i == 0) {
            return -1;
        }
        this.f33845y = i - 1;
        byte[] bArr = this.f33843w;
        int i2 = this.f33846z;
        this.f33846z = i2 + 1;
        return bArr[i2] & 255;
    }

    /* renamed from: b */
    void m5367b(int i, OutputStream outputStream) throws IOException {
        int i2 = this.f33836o;
        int[] iArr = this.f33838q;
        int i3 = this.f33837p;
        this.f33836o = i2 & iArr[i3];
        if (i3 > 0) {
            this.f33836o |= i << i3;
        } else {
            this.f33836o = i;
        }
        this.f33837p += this.f33824c;
        while (this.f33837p >= 8) {
            m5372a((byte) (this.f33836o & 255), outputStream);
            this.f33836o >>= 8;
            this.f33837p -= 8;
        }
        if (this.f33831j > this.f33826e || this.f33832k) {
            if (this.f33832k) {
                int i4 = this.f33833l;
                this.f33824c = i4;
                this.f33826e = m5368b(i4);
                this.f33832k = false;
            } else {
                this.f33824c++;
                int i5 = this.f33824c;
                if (i5 == this.f33825d) {
                    this.f33826e = this.f33827f;
                } else {
                    this.f33826e = m5368b(i5);
                }
            }
        }
        if (i == this.f33835n) {
            while (this.f33837p > 0) {
                m5372a((byte) (this.f33836o & 255), outputStream);
                this.f33836o >>= 8;
                this.f33837p -= 8;
            }
            m5365c(outputStream);
        }
    }
}
