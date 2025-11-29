package p067e.p170j.p171a.p172a.p179m0.p187y;

import java.util.Arrays;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.m0.y.s */
/* loaded from: classes.dex */
public final class NalUnitTargetBuffer {

    /* renamed from: a */
    public final int f14736a;

    /* renamed from: b */
    public boolean f14737b;

    /* renamed from: c */
    public boolean f14738c;

    /* renamed from: d */
    public byte[] f14739d;

    /* renamed from: e */
    public int f14740e;

    public NalUnitTargetBuffer(int i, int i2) {
        this.f14736a = i;
        this.f14739d = new byte[i2 + 3];
        this.f14739d[2] = 1;
    }

    /* renamed from: a */
    public boolean m7847a() {
        return this.f14738c;
    }

    /* renamed from: b */
    public void m7844b() {
        this.f14737b = false;
        this.f14738c = false;
    }

    /* renamed from: a */
    public void m7845a(byte[] bArr, int i, int i2) {
        if (this.f14737b) {
            int i3 = i2 - i;
            byte[] bArr2 = this.f14739d;
            int length = bArr2.length;
            int i4 = this.f14740e;
            if (length < i4 + i3) {
                this.f14739d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
            }
            System.arraycopy(bArr, i, this.f14739d, this.f14740e, i3);
            this.f14740e += i3;
        }
    }

    /* renamed from: b */
    public void m7843b(int i) {
        boolean z = true;
        Assertions.m6341b(!this.f14737b);
        if (i != this.f14736a) {
            z = false;
        }
        this.f14737b = z;
        if (this.f14737b) {
            this.f14740e = 3;
            this.f14738c = false;
        }
    }

    /* renamed from: a */
    public boolean m7846a(int i) {
        if (!this.f14737b) {
            return false;
        }
        this.f14740e -= i;
        this.f14737b = false;
        this.f14738c = true;
        return true;
    }
}
