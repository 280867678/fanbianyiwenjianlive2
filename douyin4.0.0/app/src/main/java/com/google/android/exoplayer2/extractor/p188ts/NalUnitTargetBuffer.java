package com.google.android.exoplayer2.extractor.p188ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.ts.n */
/* loaded from: classes.dex */
final class NalUnitTargetBuffer {

    /* renamed from: a */
    public byte[] f17099a;

    /* renamed from: b */
    public int f17100b;

    /* renamed from: c */
    private final int f17101c;

    /* renamed from: d */
    private boolean f17102d;

    /* renamed from: e */
    private boolean f17103e;

    public NalUnitTargetBuffer(int i, int i2) {
        this.f17101c = i;
        this.f17099a = new byte[i2 + 3];
        this.f17099a[2] = 1;
    }

    /* renamed from: a */
    public void m25397a() {
        this.f17102d = false;
        this.f17103e = false;
    }

    /* renamed from: b */
    public boolean m25394b() {
        return this.f17103e;
    }

    /* renamed from: a */
    public void m25396a(int i) {
        boolean z = true;
        Assertions.m22985b(!this.f17102d);
        if (i != this.f17101c) {
            z = false;
        }
        this.f17102d = z;
        if (this.f17102d) {
            this.f17100b = 3;
            this.f17103e = false;
        }
    }

    /* renamed from: a */
    public void m25395a(byte[] bArr, int i, int i2) {
        if (this.f17102d) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f17099a;
            int length = bArr2.length;
            int i4 = this.f17100b;
            if (length < i4 + i3) {
                this.f17099a = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f17099a, this.f17100b, i3);
            this.f17100b += i3;
        }
    }

    /* renamed from: b */
    public boolean m25393b(int i) {
        if (!this.f17102d) {
            return false;
        }
        this.f17100b -= i;
        this.f17102d = false;
        this.f17103e = true;
        return true;
    }
}
