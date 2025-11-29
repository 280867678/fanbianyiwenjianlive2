package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b */
/* loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {

    /* renamed from: a */
    private static final int f15870a = 65536;

    /* renamed from: b */
    private static final int f15871b = 524288;

    /* renamed from: c */
    private static final int f15872c = 4096;

    /* renamed from: e */
    private final DataSource f15874e;

    /* renamed from: f */
    private final long f15875f;

    /* renamed from: g */
    private long f15876g;

    /* renamed from: i */
    private int f15878i;

    /* renamed from: j */
    private int f15879j;

    /* renamed from: h */
    private byte[] f15877h = new byte[65536];

    /* renamed from: d */
    private final byte[] f15873d = new byte[4096];

    public DefaultExtractorInput(DataSource hVar, long j, long j2) {
        this.f15874e = hVar;
        this.f15876g = j;
        this.f15875f = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public int mo25720a(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        int d = m25818d(bArr, i, i2);
        if (d == 0) {
            d = m25820a(bArr, i, i2, 0, true);
        }
        m25815g(d);
        return d;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo25719a(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        int d = m25818d(bArr, i, i2);
        while (d < i2 && d != -1) {
            d = m25820a(bArr, i, i2, d, z);
        }
        m25815g(d);
        return d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public void mo25715b(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo25719a(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public int mo25723a(int i) throws IOException, InterruptedException {
        int e = m25817e(i);
        if (e == 0) {
            byte[] bArr = this.f15873d;
            e = m25820a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m25815g(e);
        return e;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo25722a(int i, boolean z) throws IOException, InterruptedException {
        int e = m25817e(i);
        while (e < i && e != -1) {
            e = m25820a(this.f15873d, -e, Math.min(i, this.f15873d.length + e), e, z);
        }
        m25815g(e);
        return e != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public void mo25717b(int i) throws IOException, InterruptedException {
        mo25722a(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public boolean mo25714b(byte[] bArr, int i, int i2, boolean z) throws IOException, InterruptedException {
        if (!mo25716b(i2, z)) {
            return false;
        }
        System.arraycopy(this.f15877h, this.f15878i - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public void mo25711c(byte[] bArr, int i, int i2) throws IOException, InterruptedException {
        mo25714b(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public boolean mo25716b(int i, boolean z) throws IOException, InterruptedException {
        m25819d(i);
        int min = Math.min(this.f15879j - this.f15878i, i);
        while (min < i) {
            min = m25820a(this.f15877h, this.f15878i, i, min, z);
            if (min == -1) {
                return false;
            }
        }
        this.f15878i += i;
        this.f15879j = Math.max(this.f15879j, this.f15878i);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public void mo25712c(int i) throws IOException, InterruptedException {
        mo25716b(i, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public void mo25724a() {
        this.f15878i = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public long mo25718b() {
        return this.f15876g + this.f15878i;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public long mo25713c() {
        return this.f15876g;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: d */
    public long mo25710d() {
        return this.f15875f;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public <E extends Throwable> void mo25721a(long j, E e) throws Throwable {
        Assertions.m22987a(j >= 0);
        this.f15876g = j;
        throw e;
    }

    /* renamed from: d */
    private void m25819d(int i) {
        int i2 = this.f15878i + i;
        byte[] bArr = this.f15877h;
        if (i2 > bArr.length) {
            this.f15877h = Arrays.copyOf(this.f15877h, C2855ab.m22974a(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    /* renamed from: e */
    private int m25817e(int i) {
        int min = Math.min(this.f15879j, i);
        m25816f(min);
        return min;
    }

    /* renamed from: d */
    private int m25818d(byte[] bArr, int i, int i2) {
        int i3 = this.f15879j;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f15877h, 0, bArr, i, min);
        m25816f(min);
        return min;
    }

    /* renamed from: f */
    private void m25816f(int i) {
        this.f15879j -= i;
        this.f15878i = 0;
        byte[] bArr = this.f15877h;
        int i2 = this.f15879j;
        if (i2 < bArr.length - 524288) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.f15877h, i, bArr, 0, this.f15879j);
        this.f15877h = bArr;
    }

    /* renamed from: a */
    private int m25820a(byte[] bArr, int i, int i2, int i3, boolean z) throws InterruptedException, IOException {
        if (!Thread.interrupted()) {
            int a = this.f15874e.mo11331a(bArr, i + i3, i2 - i3);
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
    private void m25815g(int i) {
        if (i != -1) {
            this.f15876g += i;
        }
    }
}
