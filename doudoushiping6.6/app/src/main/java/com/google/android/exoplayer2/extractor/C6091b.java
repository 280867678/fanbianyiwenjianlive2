package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b */
/* loaded from: classes4.dex */
public final class C6091b implements AbstractC6140f {

    /* renamed from: a */
    private static final int f17988a = 65536;

    /* renamed from: b */
    private static final int f17989b = 524288;

    /* renamed from: c */
    private static final int f17990c = 4096;

    /* renamed from: e */
    private final AbstractC6782h f17992e;

    /* renamed from: f */
    private final long f17993f;

    /* renamed from: g */
    private long f17994g;

    /* renamed from: i */
    private int f17996i;

    /* renamed from: j */
    private int f17997j;

    /* renamed from: h */
    private byte[] f17995h = new byte[65536];

    /* renamed from: d */
    private final byte[] f17991d = new byte[4096];

    public C6091b(AbstractC6782h hVar, long j, long j2) {
        this.f17992e = hVar;
        this.f17994g = j;
        this.f17993f = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: a */
    public int mo50443a(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int d = m50598d(bArr, i, i2);
        if (d == 0) {
            d = m50600a(bArr, i, i2, 0, true);
        }
        m50595g(d);
        return d;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: a */
    public boolean mo50442a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        int d = m50598d(bArr, i, i2);
        while (d < i2 && d != -1) {
            d = m50600a(bArr, i, i2, d, z);
        }
        m50595g(d);
        return d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: b */
    public void mo50438b(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo50442a(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: a */
    public int mo50446a(int i) throws IOException, InterruptedException {
        int e = m50597e(i);
        if (e == 0) {
            byte[] bArr = this.f17991d;
            e = m50600a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m50595g(e);
        return e;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: a */
    public boolean mo50445a(int i, boolean z) throws IOException, InterruptedException {
        int e = m50597e(i);
        while (e < i && e != -1) {
            e = m50600a(this.f17991d, -e, Math.min(i, this.f17991d.length + e), e, z);
        }
        m50595g(e);
        return e != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: b */
    public void mo50440b(int i) throws IOException, InterruptedException {
        mo50445a(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: b */
    public boolean mo50437b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        if (!mo50439b(i2, z)) {
            return false;
        }
        System.arraycopy(this.f17995h, this.f17996i - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: c */
    public void mo50434c(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo50437b(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: b */
    public boolean mo50439b(int i, boolean z) throws IOException, InterruptedException {
        m50599d(i);
        int min = Math.min(this.f17997j - this.f17996i, i);
        while (min < i) {
            min = m50600a(this.f17995h, this.f17996i, i, min, z);
            if (min == -1) {
                return false;
            }
        }
        this.f17996i += i;
        this.f17997j = Math.max(this.f17997j, this.f17996i);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: c */
    public void mo50435c(int i) throws IOException, InterruptedException {
        mo50439b(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: a */
    public void mo50447a() {
        this.f17996i = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: b */
    public long mo50441b() {
        return this.f17994g + this.f17996i;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: c */
    public long mo50436c() {
        return this.f17994g;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: d */
    public long mo50433d() {
        return this.f17993f;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6140f
    /* renamed from: a */
    public <E extends Throwable> void mo50444a(long j, E e) throws Throwable {
        C6808a.m47824a(j >= 0);
        this.f17994g = j;
        throw e;
    }

    /* renamed from: d */
    private void m50599d(int i) {
        int i2 = this.f17996i + i;
        byte[] bArr = this.f17995h;
        if (i2 > bArr.length) {
            this.f17995h = Arrays.copyOf(this.f17995h, C6812ad.m47797a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* renamed from: e */
    private int m50597e(int i) {
        int min = Math.min(this.f17997j, i);
        m50596f(min);
        return min;
    }

    /* renamed from: d */
    private int m50598d(byte[] bArr, int i, int i2) {
        int i3 = this.f17997j;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f17995h, 0, bArr, i, min);
        m50596f(min);
        return min;
    }

    /* renamed from: f */
    private void m50596f(int i) {
        this.f17997j -= i;
        this.f17996i = 0;
        byte[] bArr = this.f17995h;
        int i2 = this.f17997j;
        if (i2 < bArr.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.f17995h, i, bArr, 0, this.f17997j);
        this.f17995h = bArr;
    }

    /* renamed from: a */
    private int m50600a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int a = this.f17992e.mo47848a(bArr, i + i3, i2 - i3);
            if (a != -1) {
                return i3 + a;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedException();
    }

    /* renamed from: g */
    private void m50595g(int i) {
        if (i != -1) {
            this.f17994g += i;
        }
    }
}
