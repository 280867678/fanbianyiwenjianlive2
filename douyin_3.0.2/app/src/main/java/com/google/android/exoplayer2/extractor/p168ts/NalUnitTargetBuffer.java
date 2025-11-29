package com.google.android.exoplayer2.extractor.p168ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.ts.n */
/* loaded from: classes.dex */
final class NalUnitTargetBuffer {

    /* renamed from: a */
    public byte[] f15073a;

    /* renamed from: b */
    public int f15074b;

    /* renamed from: c */
    private final int f15075c;

    /* renamed from: d */
    private boolean f15076d;

    /* renamed from: e */
    private boolean f15077e;

    public NalUnitTargetBuffer(int i, int i2) {
        this.f15075c = i;
        this.f15073a = new byte[i2 + 3];
        this.f15073a[2] = 1;
    }

    /* renamed from: a */
    public void m22812a() {
        this.f15076d = false;
        this.f15077e = false;
    }

    /* renamed from: b */
    public boolean m22809b() {
        return this.f15077e;
    }

    /* renamed from: a */
    public void m22811a(int i) {
        boolean z = true;
        Assertions.m20400b(!this.f15076d);
        if (i != this.f15075c) {
            z = false;
        }
        this.f15076d = z;
        if (this.f15076d) {
            this.f15074b = 3;
            this.f15077e = false;
        }
    }

    /* renamed from: a */
    public void m22810a(byte[] bArr, int i, int i2) {
        if (this.f15076d) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f15073a;
            int length = bArr2.length;
            int i4 = this.f15074b;
            if (length < i4 + i3) {
                this.f15073a = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f15073a, this.f15074b, i3);
            this.f15074b += i3;
        }
    }

    /* renamed from: b */
    public boolean m22808b(int i) {
        if (!this.f15076d) {
            return false;
        }
        this.f15074b -= i;
        this.f15076d = false;
        this.f15077e = true;
        return true;
    }
}
