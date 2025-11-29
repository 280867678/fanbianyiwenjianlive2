package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.util.C6808a;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.f.o */
/* loaded from: classes4.dex */
final class C6163o {

    /* renamed from: a */
    public byte[] f18728a;

    /* renamed from: b */
    public int f18729b;

    /* renamed from: c */
    private final int f18730c;

    /* renamed from: d */
    private boolean f18731d;

    /* renamed from: e */
    private boolean f18732e;

    public C6163o(int i, int i2) {
        this.f18730c = i;
        this.f18728a = new byte[i2 + 3];
        this.f18728a[2] = 1;
    }

    /* renamed from: a */
    public void m50366a() {
        this.f18731d = false;
        this.f18732e = false;
    }

    /* renamed from: b */
    public boolean m50363b() {
        return this.f18732e;
    }

    /* renamed from: a */
    public void m50365a(int i) {
        boolean z = true;
        C6808a.m47822b(!this.f18731d);
        if (i != this.f18730c) {
            z = false;
        }
        this.f18731d = z;
        if (this.f18731d) {
            this.f18729b = 3;
            this.f18732e = false;
        }
    }

    /* renamed from: a */
    public void m50364a(byte[] bArr, int i, int i2) {
        if (this.f18731d) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f18728a;
            int length = bArr2.length;
            int i4 = this.f18729b;
            if (length < i4 + i3) {
                this.f18728a = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f18728a, this.f18729b, i3);
            this.f18729b += i3;
        }
    }

    /* renamed from: b */
    public boolean m50362b(int i) {
        if (!this.f18731d) {
            return false;
        }
        this.f18729b -= i;
        this.f18731d = false;
        this.f18732e = true;
        return true;
    }
}
