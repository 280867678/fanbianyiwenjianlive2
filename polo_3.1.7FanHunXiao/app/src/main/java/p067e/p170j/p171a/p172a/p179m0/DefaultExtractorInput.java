package p067e.p170j.p171a.p172a.p179m0;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.d */
/* loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {

    /* renamed from: b */
    public final AbstractC4625j f13839b;

    /* renamed from: c */
    public final long f13840c;

    /* renamed from: d */
    public long f13841d;

    /* renamed from: f */
    public int f13843f;

    /* renamed from: g */
    public int f13844g;

    /* renamed from: e */
    public byte[] f13842e = new byte[65536];

    /* renamed from: a */
    public final byte[] f13838a = new byte[4096];

    public DefaultExtractorInput(AbstractC4625j jVar, long j, long j2) {
        this.f13839b = jVar;
        this.f13841d = j;
        this.f13840c = j2;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: a */
    public boolean mo8294a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        int b = m8303b(bArr, i, i2);
        while (b < i2 && b != -1) {
            b = m8305a(bArr, i, i2, b, z);
        }
        m8302d(b);
        return b != -1;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: b */
    public int mo8292b(int i) throws IOException, InterruptedException {
        int f = m8300f(i);
        if (f == 0) {
            byte[] bArr = this.f13838a;
            f = m8305a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m8302d(f);
        return f;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: c */
    public void mo8289c(int i) throws IOException, InterruptedException {
        m8304b(i, false);
    }

    /* renamed from: d */
    public final void m8302d(int i) {
        if (i != -1) {
            this.f13841d += i;
        }
    }

    /* renamed from: e */
    public final void m8301e(int i) {
        int i2 = this.f13843f + i;
        byte[] bArr = this.f13842e;
        if (i2 > bArr.length) {
            this.f13842e = Arrays.copyOf(this.f13842e, C4643i0.m6283a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* renamed from: f */
    public final int m8300f(int i) {
        int min = Math.min(this.f13844g, i);
        m8299g(min);
        return min;
    }

    /* renamed from: g */
    public final void m8299g(int i) {
        this.f13844g -= i;
        this.f13843f = 0;
        byte[] bArr = this.f13842e;
        int i2 = this.f13844g;
        if (i2 < bArr.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.f13842e, i, bArr, 0, this.f13844g);
        this.f13842e = bArr;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    public long getPosition() {
        return this.f13841d;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    public int read(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int b = m8303b(bArr, i, i2);
        if (b == 0) {
            b = m8305a(bArr, i, i2, 0, true);
        }
        m8302d(b);
        return b;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo8294a(bArr, i, i2, false);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: c */
    public void mo8290c() {
        this.f13843f = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: a */
    public void mo8295a(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo8291b(bArr, i, i2, false);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: a */
    public boolean mo8296a(int i, boolean z) throws IOException, InterruptedException {
        m8301e(i);
        int i2 = this.f13844g - this.f13843f;
        while (i2 < i) {
            i2 = m8305a(this.f13842e, this.f13843f, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.f13844g = this.f13843f + i2;
        }
        this.f13843f += i;
        return true;
    }

    /* renamed from: b */
    public boolean m8304b(int i, boolean z) throws IOException, InterruptedException {
        int f = m8300f(i);
        while (f < i && f != -1) {
            f = m8305a(this.f13838a, -f, Math.min(i, this.f13838a.length + f), f, z);
        }
        m8302d(f);
        return f != -1;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: a */
    public void mo8297a(int i) throws IOException, InterruptedException {
        mo8296a(i, false);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: b */
    public boolean mo8291b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        if (!mo8296a(i2, z)) {
            return false;
        }
        System.arraycopy(this.f13842e, this.f13843f - i2, bArr, i, i2);
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: a */
    public long mo8298a() {
        return this.f13840c;
    }

    /* renamed from: a */
    public final int m8305a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int read = this.f13839b.read(bArr, i + i3, i2 - i3);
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

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorInput
    /* renamed from: b */
    public long mo8293b() {
        return this.f13841d + this.f13843f;
    }

    /* renamed from: b */
    public final int m8303b(byte[] bArr, int i, int i2) {
        int i3 = this.f13844g;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f13842e, 0, bArr, i, min);
        m8299g(min);
        return min;
    }
}
