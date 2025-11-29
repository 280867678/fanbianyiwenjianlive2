package com.google.android.exoplayer2.e0;

import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.a;
import com.google.android.exoplayer2.util.b0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: DefaultExtractorInput.java */
/* loaded from: classes.dex */
public final class b implements f {
    private static final int h = 65536;
    private static final int i = 524288;
    private static final int j = 4096;

    /* renamed from: b  reason: collision with root package name */
    private final h f4621b;

    /* renamed from: c  reason: collision with root package name */
    private final long f4622c;

    /* renamed from: d  reason: collision with root package name */
    private long f4623d;
    private int f;
    private int g;
    private byte[] e = new byte[65536];

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f4620a = new byte[4096];

    public b(h hVar, long j2, long j3) {
        this.f4621b = hVar;
        this.f4623d = j2;
        this.f4622c = j3;
    }

    private void d(int i2) {
        if (i2 != -1) {
            this.f4623d += i2;
        }
    }

    private void e(int i2) {
        int i3 = this.f + i2;
        byte[] bArr = this.e;
        if (i3 > bArr.length) {
            this.e = Arrays.copyOf(this.e, b0.a(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    private int f(int i2) {
        int min = Math.min(this.g, i2);
        g(min);
        return min;
    }

    private void g(int i2) {
        this.g -= i2;
        this.f = 0;
        byte[] bArr = this.e;
        int i3 = this.g;
        if (i3 < bArr.length - 524288) {
            bArr = new byte[i3 + 65536];
        }
        System.arraycopy(this.e, i2, bArr, 0, this.g);
        this.e = bArr;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public boolean a(byte[] bArr, int i2, int i3, boolean z) throws IOException, InterruptedException {
        int b2 = b(bArr, i2, i3);
        while (b2 < i3 && b2 != -1) {
            b2 = a(bArr, i2, i3, b2, z);
        }
        d(b2);
        return b2 != -1;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public int b(int i2) throws IOException, InterruptedException {
        int f = f(i2);
        if (f == 0) {
            byte[] bArr = this.f4620a;
            f = a(bArr, 0, Math.min(i2, bArr.length), 0, true);
        }
        d(f);
        return f;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public void c(int i2) throws IOException, InterruptedException {
        a(i2, false);
    }

    @Override // com.google.android.exoplayer2.e0.f
    public long getPosition() {
        return this.f4623d;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public int read(byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        int b2 = b(bArr, i2, i3);
        if (b2 == 0) {
            b2 = a(bArr, i2, i3, 0, true);
        }
        d(b2);
        return b2;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public void readFully(byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        a(bArr, i2, i3, false);
    }

    @Override // com.google.android.exoplayer2.e0.f
    public void c() {
        this.f = 0;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public boolean a(int i2, boolean z) throws IOException, InterruptedException {
        int f = f(i2);
        while (f < i2 && f != -1) {
            f = a(this.f4620a, -f, Math.min(i2, this.f4620a.length + f), f, z);
        }
        d(f);
        return f != -1;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public boolean b(byte[] bArr, int i2, int i3, boolean z) throws IOException, InterruptedException {
        if (!b(i3, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i3, bArr, i2, i3);
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public boolean b(int i2, boolean z) throws IOException, InterruptedException {
        e(i2);
        int min = Math.min(this.g - this.f, i2);
        while (min < i2) {
            min = a(this.e, this.f, i2, min, z);
            if (min == -1) {
                return false;
            }
        }
        this.f += i2;
        this.g = Math.max(this.g, this.f);
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public void a(byte[] bArr, int i2, int i3) throws IOException, InterruptedException {
        b(bArr, i2, i3, false);
    }

    @Override // com.google.android.exoplayer2.e0.f
    public void a(int i2) throws IOException, InterruptedException {
        b(i2, false);
    }

    @Override // com.google.android.exoplayer2.e0.f
    public long a() {
        return this.f4622c;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public <E extends Throwable> void a(long j2, E e) throws Throwable {
        a.a(j2 >= 0);
        this.f4623d = j2;
        throw e;
    }

    @Override // com.google.android.exoplayer2.e0.f
    public long b() {
        return this.f4623d + this.f;
    }

    private int b(byte[] bArr, int i2, int i3) {
        int i4 = this.g;
        if (i4 == 0) {
            return 0;
        }
        int min = Math.min(i4, i3);
        System.arraycopy(this.e, 0, bArr, i2, min);
        g(min);
        return min;
    }

    private int a(byte[] bArr, int i2, int i3, int i4, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int read = this.f4621b.read(bArr, i2 + i4, i3 - i4);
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
}
