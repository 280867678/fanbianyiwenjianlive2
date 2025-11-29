package e.j.a.a.m0;

import e.j.a.a.v0.j;
import e.j.a.a.w0.i0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: DefaultExtractorInput.java */
/* loaded from: classes.dex */
public final class d implements h {

    /* renamed from: b  reason: collision with root package name */
    public final j f9211b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9212c;

    /* renamed from: d  reason: collision with root package name */
    public long f9213d;

    /* renamed from: f  reason: collision with root package name */
    public int f9215f;

    /* renamed from: g  reason: collision with root package name */
    public int f9216g;

    /* renamed from: e  reason: collision with root package name */
    public byte[] f9214e = new byte[65536];

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f9210a = new byte[4096];

    public d(j jVar, long j, long j2) {
        this.f9211b = jVar;
        this.f9213d = j;
        this.f9212c = j2;
    }

    @Override // e.j.a.a.m0.h
    public boolean a(byte[] bArr, int i2, int i3, boolean z) throws IOException, InterruptedException {
        int b2 = b(bArr, i2, i3);
        while (b2 < i3 && b2 != -1) {
            b2 = a(bArr, i2, i3, b2, z);
        }
        d(b2);
        return b2 != -1;
    }

    @Override // e.j.a.a.m0.h
    public int b(int i2) throws IOException, InterruptedException {
        int f2 = f(i2);
        if (f2 == 0) {
            byte[] bArr = this.f9210a;
            f2 = a(bArr, 0, Math.min(i2, bArr.length), 0, true);
        }
        d(f2);
        return f2;
    }

    @Override // e.j.a.a.m0.h
    public void c(int i2) throws IOException, InterruptedException {
        b(i2, false);
    }

    public final void d(int i2) {
        if (i2 != -1) {
            this.f9213d += i2;
        }
    }

    public final void e(int i2) {
        int i3 = this.f9215f + i2;
        byte[] bArr = this.f9214e;
        if (i3 > bArr.length) {
            this.f9214e = Arrays.copyOf(this.f9214e, i0.a(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    public final int f(int i2) {
        int min = Math.min(this.f9216g, i2);
        g(min);
        return min;
    }

    public final void g(int i2) {
        this.f9216g -= i2;
        this.f9215f = 0;
        byte[] bArr = this.f9214e;
        int i3 = this.f9216g;
        if (i3 < bArr.length - 524288) {
            bArr = new byte[i3 + 65536];
        }
        System.arraycopy(this.f9214e, i2, bArr, 0, this.f9216g);
        this.f9214e = bArr;
    }

    @Override // e.j.a.a.m0.h
    public long getPosition() {
        return this.f9213d;
    }

    @Override // e.j.a.a.m0.h
    public int read(byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        int b2 = b(bArr, i2, i3);
        if (b2 == 0) {
            b2 = a(bArr, i2, i3, 0, true);
        }
        d(b2);
        return b2;
    }

    @Override // e.j.a.a.m0.h
    public void readFully(byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        a(bArr, i2, i3, false);
    }

    @Override // e.j.a.a.m0.h
    public void c() {
        this.f9215f = 0;
    }

    @Override // e.j.a.a.m0.h
    public void a(byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        b(bArr, i2, i3, false);
    }

    @Override // e.j.a.a.m0.h
    public boolean a(int i2, boolean z) throws IOException, InterruptedException {
        e(i2);
        int i3 = this.f9216g - this.f9215f;
        while (i3 < i2) {
            i3 = a(this.f9214e, this.f9215f, i2, i3, z);
            if (i3 == -1) {
                return false;
            }
            this.f9216g = this.f9215f + i3;
        }
        this.f9215f += i2;
        return true;
    }

    public boolean b(int i2, boolean z) throws IOException, InterruptedException {
        int f2 = f(i2);
        while (f2 < i2 && f2 != -1) {
            f2 = a(this.f9210a, -f2, Math.min(i2, this.f9210a.length + f2), f2, z);
        }
        d(f2);
        return f2 != -1;
    }

    @Override // e.j.a.a.m0.h
    public void a(int i2) throws IOException, InterruptedException {
        a(i2, false);
    }

    @Override // e.j.a.a.m0.h
    public boolean b(byte[] bArr, int i2, int i3, boolean z) throws IOException, InterruptedException {
        if (!a(i3, z)) {
            return false;
        }
        System.arraycopy(this.f9214e, this.f9215f - i3, bArr, i2, i3);
        return true;
    }

    @Override // e.j.a.a.m0.h
    public long a() {
        return this.f9212c;
    }

    public final int a(byte[] bArr, int i2, int i3, int i4, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int read = this.f9211b.read(bArr, i2 + i4, i3 - i4);
            if (read != -1) {
                return i4 + read;
            }
            if (i4 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedException();
    }

    @Override // e.j.a.a.m0.h
    public long b() {
        return this.f9213d + this.f9215f;
    }

    public final int b(byte[] bArr, int i2, int i3) {
        int i4 = this.f9216g;
        if (i4 == 0) {
            return 0;
        }
        int min = Math.min(i4, i3);
        System.arraycopy(this.f9214e, 0, bArr, i2, min);
        g(min);
        return min;
    }
}
