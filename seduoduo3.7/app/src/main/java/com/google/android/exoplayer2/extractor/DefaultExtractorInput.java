package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {

    /* renamed from: b */
    public final DataReader f15039b;

    /* renamed from: c */
    public final long f15040c;

    /* renamed from: d */
    public long f15041d;

    /* renamed from: f */
    public int f15043f;

    /* renamed from: g */
    public int f15044g;

    /* renamed from: e */
    public byte[] f15042e = new byte[65536];

    /* renamed from: a */
    public final byte[] f15038a = new byte[4096];

    public DefaultExtractorInput(DataReader dataReader, long j, long j2) {
        this.f15039b = dataReader;
        this.f15041d = j;
        this.f15040c = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public int mo29325a(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        m29370e(i2);
        int i4 = this.f15044g;
        int i5 = this.f15043f;
        int i6 = i4 - i5;
        if (i6 == 0) {
            i3 = m29374a(this.f15042e, i5, i2, 0, true);
            if (i3 == -1) {
                return -1;
            }
            this.f15044g += i3;
        } else {
            i3 = Math.min(i2, i6);
        }
        System.arraycopy(this.f15042e, this.f15043f, bArr, i, i3);
        this.f15043f += i3;
        return i3;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public boolean mo29321b(byte[] bArr, int i, int i2, boolean z) throws IOException {
        int c = m29372c(bArr, i, i2);
        while (c < i2 && c != -1) {
            c = m29374a(bArr, i, i2, c, z);
        }
        m29371d(c);
        return c != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: c */
    public void mo29320c(int i) throws IOException {
        m29373b(i, false);
    }

    /* renamed from: d */
    public final void m29371d(int i) {
        if (i != -1) {
            this.f15041d += i;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: e */
    public void mo29319e() {
        this.f15043f = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: f */
    public long mo29237f() {
        return this.f15041d + this.f15043f;
    }

    /* renamed from: g */
    public final void m29368g(int i) {
        this.f15044g -= i;
        this.f15043f = 0;
        byte[] bArr = this.f15042e;
        int i2 = this.f15044g;
        if (i2 < bArr.length - SKWinNTUtils.MEM_RESET) {
            bArr = new byte[i2 + 65536];
        }
        System.arraycopy(this.f15042e, i, bArr, 0, this.f15044g);
        this.f15042e = bArr;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getLength() {
        return this.f15040c;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
        return this.f15041d;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput, com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int c = m29372c(bArr, i, i2);
        if (c == 0) {
            c = m29374a(bArr, i, i2, 0, true);
        }
        m29371d(c);
        return c;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        mo29321b(bArr, i, i2, false);
    }

    /* renamed from: c */
    public final int m29372c(byte[] bArr, int i, int i2) {
        int i3 = this.f15044g;
        if (i3 == 0) {
            return 0;
        }
        int min = Math.min(i3, i2);
        System.arraycopy(this.f15042e, 0, bArr, i, min);
        m29368g(min);
        return min;
    }

    /* renamed from: e */
    public final void m29370e(int i) {
        int i2 = this.f15043f + i;
        byte[] bArr = this.f15042e;
        if (i2 > bArr.length) {
            this.f15042e = Arrays.copyOf(this.f15042e, Util.m25361a(bArr.length * 2, 65536 + i2, i2 + SKWinNTUtils.MEM_RESET));
        }
    }

    /* renamed from: f */
    public final int m29369f(int i) {
        int min = Math.min(this.f15044g, i);
        m29368g(min);
        return min;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public int mo29323b(int i) throws IOException {
        int f = m29369f(i);
        if (f == 0) {
            byte[] bArr = this.f15038a;
            f = m29374a(bArr, 0, Math.min(i, bArr.length), 0, true);
        }
        m29371d(f);
        return f;
    }

    /* renamed from: b */
    public boolean m29373b(int i, boolean z) throws IOException {
        int f = m29369f(i);
        while (f < i && f != -1) {
            f = m29374a(this.f15038a, -f, Math.min(i, this.f15038a.length + f), f, z);
        }
        m29371d(f);
        return f != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo29324a(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (!mo29326a(i2, z)) {
            return false;
        }
        System.arraycopy(this.f15042e, this.f15043f - i2, bArr, i, i2);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public boolean mo29326a(int i, boolean z) throws IOException {
        m29370e(i);
        int i2 = this.f15044g - this.f15043f;
        while (i2 < i) {
            i2 = m29374a(this.f15042e, this.f15043f, i, i2, z);
            if (i2 == -1) {
                return false;
            }
            this.f15044g = this.f15043f + i2;
        }
        this.f15043f += i;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: b */
    public void mo29322b(byte[] bArr, int i, int i2) throws IOException {
        mo29324a(bArr, i, i2, false);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    /* renamed from: a */
    public void mo29327a(int i) throws IOException {
        mo29326a(i, false);
    }

    /* renamed from: a */
    public final int m29374a(byte[] bArr, int i, int i2, int i3, boolean z) throws IOException {
        if (!Thread.interrupted()) {
            int read = this.f15039b.read(bArr, i + i3, i2 - i3);
            if (read != -1) {
                return i3 + read;
            }
            if (i3 == 0 && z) {
                return -1;
            }
            throw new EOFException();
        }
        throw new InterruptedIOException();
    }
}
