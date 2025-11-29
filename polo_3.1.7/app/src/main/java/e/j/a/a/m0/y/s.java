package e.j.a.a.m0.y;

import e.j.a.a.w0.e;
import java.util.Arrays;

/* compiled from: NalUnitTargetBuffer.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final int f9721a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f9722b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9723c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f9724d;

    /* renamed from: e  reason: collision with root package name */
    public int f9725e;

    public s(int i2, int i3) {
        this.f9721a = i2;
        this.f9724d = new byte[i3 + 3];
        this.f9724d[2] = 1;
    }

    public boolean a() {
        return this.f9723c;
    }

    public void b() {
        this.f9722b = false;
        this.f9723c = false;
    }

    public void a(byte[] bArr, int i2, int i3) {
        if (this.f9722b) {
            int i4 = i3 - i2;
            byte[] bArr2 = this.f9724d;
            int length = bArr2.length;
            int i5 = this.f9725e;
            if (length < i5 + i4) {
                this.f9724d = Arrays.copyOf(bArr2, (i5 + i4) * 2);
            }
            System.arraycopy(bArr, i2, this.f9724d, this.f9725e, i4);
            this.f9725e += i4;
        }
    }

    public void b(int i2) {
        boolean z = true;
        e.b(!this.f9722b);
        if (i2 != this.f9721a) {
            z = false;
        }
        this.f9722b = z;
        if (this.f9722b) {
            this.f9725e = 3;
            this.f9723c = false;
        }
    }

    public boolean a(int i2) {
        if (!this.f9722b) {
            return false;
        }
        this.f9725e -= i2;
        this.f9722b = false;
        this.f9723c = true;
        return true;
    }
}
