package defpackage;

import com.google.android.exoplayer2.upstream.e;
import com.google.android.exoplayer2.util.a0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: DefaultExtractorInput.java */
/* renamed from: hb  reason: default package */
/* loaded from: classes.dex */
public final class hb implements lb {
    private final e b;
    private final long c;
    private long d;
    private int f;
    private int g;
    private byte[] e = new byte[65536];
    private final byte[] a = new byte[4096];

    public hb(e eVar, long j, long j2) {
        this.b = eVar;
        this.d = j;
        this.c = j2;
    }

    private void d(int i) {
        if (i != -1) {
            this.d += i;
        }
    }

    private void e(int i) {
        int i2 = this.f + i;
        byte[] bArr = this.e;
        if (i2 > bArr.length) {
            this.e = Arrays.copyOf(this.e, a0.a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    private int f(int i) {
        int min = Math.min(this.g, i);
        g(min);
        return min;
    }

    private void g(int i) {
        this.g -= i;
        this.f = 0;
        byte[] bArr = this.e;
        int i2 = this.g;
        if (i2 < bArr.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.e, i, bArr, 0, this.g);
        this.e = bArr;
    }

    @Override // defpackage.lb
    public boolean a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        int b = b(bArr, i, i2);
        while (b < i2 && b != -1) {
            b = a(bArr, i, i2, b, z);
        }
        d(b);
        return b != -1;
    }

    @Override // defpackage.lb
    public int b(int i) throws IOException, InterruptedException {
        int f = f(i);
        if (f == 0) {
            byte[] bArr = this.a;
            f = a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        d(f);
        return f;
    }

    @Override // defpackage.lb
    public void c(int i) throws IOException, InterruptedException {
        b(i, false);
    }

    @Override // defpackage.lb
    public long getPosition() {
        return this.d;
    }

    @Override // defpackage.lb
    public int read(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int b = b(bArr, i, i2);
        if (b == 0) {
            b = a(bArr, i, i2, 0, true);
        }
        d(b);
        return b;
    }

    @Override // defpackage.lb
    public void readFully(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        a(bArr, i, i2, false);
    }

    @Override // defpackage.lb
    public void c() {
        this.f = 0;
    }

    @Override // defpackage.lb
    public void a(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        b(bArr, i, i2, false);
    }

    public boolean a(int i, boolean z) throws IOException, InterruptedException {
        e(i);
        int min = Math.min(this.g - this.f, i);
        while (min < i) {
            min = a(this.e, this.f, i, min, z);
            if (min == -1) {
                return false;
            }
        }
        this.f += i;
        this.g = Math.max(this.g, this.f);
        return true;
    }

    public boolean b(int i, boolean z) throws IOException, InterruptedException {
        int f = f(i);
        while (f < i && f != -1) {
            f = a(this.a, -f, Math.min(i, this.a.length + f), f, z);
        }
        d(f);
        return f != -1;
    }

    @Override // defpackage.lb
    public void a(int i) throws IOException, InterruptedException {
        a(i, false);
    }

    @Override // defpackage.lb
    public boolean b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.e, this.f - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.lb
    public long a() {
        return this.d + this.f;
    }

    private int a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int read = this.b.read(bArr, i + i3, i2 - i3);
            if (read != -1) {
                return i3 + read;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedException();
    }

    @Override // defpackage.lb
    public long b() {
        return this.c;
    }

    private int b(byte[] bArr, int i, int i2) {
        int i3 = this.g;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.e, 0, bArr, i, min);
        g(min);
        return min;
    }
}
