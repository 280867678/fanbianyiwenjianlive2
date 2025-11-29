package tencent.p432n5;

import java.util.Arrays;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.n5.w */
/* loaded from: classes.dex */
public final class NalUnitTargetBuffer {

    /* renamed from: a */
    public final int f14632a;

    /* renamed from: b */
    public boolean f14633b;

    /* renamed from: c */
    public boolean f14634c;

    /* renamed from: d */
    public byte[] f14635d;

    /* renamed from: e */
    public int f14636e;

    public NalUnitTargetBuffer(int i, int i2) {
        this.f14632a = i;
        byte[] bArr = new byte[i2 + 3];
        this.f14635d = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void m6841a(byte[] bArr, int i, int i2) {
        if (this.f14633b) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f14635d;
            int length = bArr2.length;
            int i4 = this.f14636e;
            if (length < i4 + i3) {
                this.f14635d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f14635d, this.f14636e, i3);
            this.f14636e += i3;
        }
    }

    /* renamed from: b */
    public boolean m6840b(int i) {
        if (!this.f14633b) {
            return false;
        }
        this.f14636e -= i;
        this.f14633b = false;
        this.f14634c = true;
        return true;
    }

    /* renamed from: c */
    public void m6839c() {
        this.f14633b = false;
        this.f14634c = false;
    }

    /* renamed from: d */
    public void m6838d(int i) {
        boolean z = true;
        C5817h0.m2426r(!this.f14633b);
        if (i != this.f14632a) {
            z = false;
        }
        this.f14633b = z;
        if (z) {
            this.f14636e = 3;
            this.f14634c = false;
        }
    }
}
