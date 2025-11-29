package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.a;
import java.util.Arrays;

/* compiled from: NalUnitTargetBuffer.java */
/* loaded from: classes.dex */
final class n {

    /* renamed from: a  reason: collision with root package name */
    private final int f4888a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4889b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4890c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f4891d;
    public int e;

    public n(int i, int i2) {
        this.f4888a = i;
        this.f4891d = new byte[i2 + 3];
        this.f4891d[2] = 1;
    }

    public boolean a() {
        return this.f4890c;
    }

    public void b() {
        this.f4889b = false;
        this.f4890c = false;
    }

    public void a(byte[] bArr, int i, int i2) {
        if (this.f4889b) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f4891d;
            int length = bArr2.length;
            int i4 = this.e;
            if (length < i4 + i3) {
                this.f4891d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f4891d, this.e, i3);
            this.e += i3;
        }
    }

    public void b(int i) {
        boolean z = true;
        a.b(!this.f4889b);
        if (i != this.f4888a) {
            z = false;
        }
        this.f4889b = z;
        if (this.f4889b) {
            this.e = 3;
            this.f4890c = false;
        }
    }

    public boolean a(int i) {
        if (!this.f4889b) {
            return false;
        }
        this.e -= i;
        this.f4889b = false;
        this.f4890c = true;
        return true;
    }
}
