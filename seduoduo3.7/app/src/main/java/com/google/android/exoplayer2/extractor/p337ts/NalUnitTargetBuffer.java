package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.ts.NalUnitTargetBuffer */
/* loaded from: classes.dex */
public final class NalUnitTargetBuffer {

    /* renamed from: a */
    public final int f15889a;

    /* renamed from: b */
    public boolean f15890b;

    /* renamed from: c */
    public boolean f15891c;

    /* renamed from: d */
    public byte[] f15892d;

    /* renamed from: e */
    public int f15893e;

    public NalUnitTargetBuffer(int i, int i2) {
        this.f15889a = i;
        this.f15892d = new byte[i2 + 3];
        this.f15892d[2] = 1;
    }

    /* renamed from: a */
    public boolean m28821a() {
        return this.f15891c;
    }

    /* renamed from: b */
    public void m28818b() {
        this.f15890b = false;
        this.f15891c = false;
    }

    /* renamed from: a */
    public void m28819a(byte[] bArr, int i, int i2) {
        if (this.f15890b) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f15892d;
            int length = bArr2.length;
            int i4 = this.f15893e;
            if (length < i4 + i3) {
                this.f15892d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f15892d, this.f15893e, i3);
            this.f15893e += i3;
        }
    }

    /* renamed from: b */
    public void m28817b(int i) {
        boolean z = true;
        Assertions.m25710b(!this.f15890b);
        if (i != this.f15889a) {
            z = false;
        }
        this.f15890b = z;
        if (this.f15890b) {
            this.f15893e = 3;
            this.f15891c = false;
        }
    }

    /* renamed from: a */
    public boolean m28820a(int i) {
        if (!this.f15890b) {
            return false;
        }
        this.f15893e -= i;
        this.f15890b = false;
        this.f15891c = true;
        return true;
    }
}
