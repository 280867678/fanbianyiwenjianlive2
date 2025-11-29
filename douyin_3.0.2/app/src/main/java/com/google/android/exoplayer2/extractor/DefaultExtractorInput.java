package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b */
/* loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {

    /* renamed from: a */
    private static final int f13844a = 65536;

    /* renamed from: b */
    private static final int f13845b = 524288;

    /* renamed from: c */
    private static final int f13846c = 4096;

    /* renamed from: e */
    private final DataSource f13848e;

    /* renamed from: f */
    private final long f13849f;

    /* renamed from: g */
    private long f13850g;

    /* renamed from: i */
    private int f13852i;

    /* renamed from: j */
    private int f13853j;

    /* renamed from: h */
    private byte[] f13851h = new byte[65536];

    /* renamed from: d */
    private final byte[] f13847d = new byte[4096];

    public DefaultExtractorInput(DataSource hVar, long j, long j2) {
        this.f13848e = hVar;
        this.f13850g = j;
        this.f13849f = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public int mo23135a(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int d = m23233d(bArr, i, i2);
        if (d == 0) {
            d = m23235a(bArr, i, i2, 0, true);
        }
        m23230g(d);
        return d;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo23134a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        int d = m23233d(bArr, i, i2);
        while (d < i2 && d != -1) {
            d = m23235a(bArr, i, i2, d, z);
        }
        m23230g(d);
        return d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public void mo23130b(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo23134a(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public int mo23138a(int i) throws IOException, InterruptedException {
        int e = m23232e(i);
        if (e == 0) {
            byte[] bArr = this.f13847d;
            e = m23235a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m23230g(e);
        return e;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo23137a(int i, boolean z) throws IOException, InterruptedException {
        int e = m23232e(i);
        while (e < i && e != -1) {
            e = m23235a(this.f13847d, -e, Math.min(i, this.f13847d.length + e), e, z);
        }
        m23230g(e);
        return e != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public void mo23132b(int i) throws IOException, InterruptedException {
        mo23137a(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public boolean mo23129b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        if (!mo23131b(i2, z)) {
            return false;
        }
        System.arraycopy(this.f13851h, this.f13852i - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public void mo23126c(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo23129b(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public boolean mo23131b(int i, boolean z) throws IOException, InterruptedException {
        m23234d(i);
        int min = Math.min(this.f13853j - this.f13852i, i);
        while (min < i) {
            min = m23235a(this.f13851h, this.f13852i, i, min, z);
            if (min == -1) {
                return false;
            }
        }
        this.f13852i += i;
        this.f13853j = Math.max(this.f13853j, this.f13852i);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public void mo23127c(int i) throws IOException, InterruptedException {
        mo23131b(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public void mo23139a() {
        this.f13852i = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public long mo23133b() {
        return this.f13850g + this.f13852i;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public long mo23128c() {
        return this.f13850g;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: d */
    public long mo23125d() {
        return this.f13849f;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public <E extends Throwable> void mo23136a(long j, E e) throws Throwable {
        Assertions.m20402a(j >= 0);
        this.f13850g = j;
        throw e;
    }

    /* renamed from: d */
    private void m23234d(int i) {
        int i2 = this.f13852i + i;
        byte[] bArr = this.f13851h;
        if (i2 > bArr.length) {
            this.f13851h = Arrays.copyOf(this.f13851h, C2493ab.m20389a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* renamed from: e */
    private int m23232e(int i) {
        int min = Math.min(this.f13853j, i);
        m23231f(min);
        return min;
    }

    /* renamed from: d */
    private int m23233d(byte[] bArr, int i, int i2) {
        int i3 = this.f13853j;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f13851h, 0, bArr, i, min);
        m23231f(min);
        return min;
    }

    /* renamed from: f */
    private void m23231f(int i) {
        this.f13853j -= i;
        this.f13852i = 0;
        byte[] bArr = this.f13851h;
        int i2 = this.f13853j;
        if (i2 < bArr.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.f13851h, i, bArr, 0, this.f13853j);
        this.f13851h = bArr;
    }

    /* renamed from: a */
    private int m23235a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int a = this.f13848e.mo9034a(bArr, i + i3, i2 - i3);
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
    private void m23230g(int i) {
        if (i != -1) {
            this.f13850g += i;
        }
    }
}
