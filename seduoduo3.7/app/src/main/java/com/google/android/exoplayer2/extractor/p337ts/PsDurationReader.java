package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.PsDurationReader */
/* loaded from: classes.dex */
public final class PsDurationReader {

    /* renamed from: c */
    public boolean f15913c;

    /* renamed from: d */
    public boolean f15914d;

    /* renamed from: e */
    public boolean f15915e;

    /* renamed from: a */
    public final TimestampAdjuster f15911a = new TimestampAdjuster(0);

    /* renamed from: f */
    public long f15916f = -9223372036854775807L;

    /* renamed from: g */
    public long f15917g = -9223372036854775807L;

    /* renamed from: h */
    public long f15918h = -9223372036854775807L;

    /* renamed from: b */
    public final ParsableByteArray f15912b = new ParsableByteArray();

    /* renamed from: a */
    public int m28805a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        if (!this.f15915e) {
            return m28796c(extractorInput, positionHolder);
        }
        if (this.f15917g == -9223372036854775807L) {
            return m28806a(extractorInput);
        }
        if (!this.f15914d) {
            return m28800b(extractorInput, positionHolder);
        }
        long j = this.f15916f;
        if (j == -9223372036854775807L) {
            return m28806a(extractorInput);
        }
        this.f15918h = this.f15911a.m25379b(this.f15917g) - this.f15911a.m25379b(j);
        return m28806a(extractorInput);
    }

    /* renamed from: b */
    public TimestampAdjuster m28801b() {
        return this.f15911a;
    }

    /* renamed from: c */
    public boolean m28797c() {
        return this.f15913c;
    }

    /* renamed from: c */
    public static long m28795c(ParsableByteArray parsableByteArray) {
        int d = parsableByteArray.m25504d();
        if (parsableByteArray.m25516a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        parsableByteArray.m25509a(bArr, 0, bArr.length);
        parsableByteArray.m25499f(d);
        if (!m28803a(bArr)) {
            return -9223372036854775807L;
        }
        return m28798b(bArr);
    }

    /* renamed from: b */
    public final int m28800b(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int min = (int) Math.min(20000L, extractorInput.getLength());
        long j = 0;
        if (extractorInput.getPosition() != j) {
            positionHolder.f15088a = j;
            return 1;
        }
        this.f15912b.m25503d(min);
        extractorInput.mo29319e();
        extractorInput.mo29322b(this.f15912b.m25506c(), 0, min);
        this.f15916f = m28804a(this.f15912b);
        this.f15914d = true;
        return 0;
    }

    /* renamed from: c */
    public final int m28796c(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long length = extractorInput.getLength();
        int min = (int) Math.min(20000L, length);
        long j = length - min;
        if (extractorInput.getPosition() != j) {
            positionHolder.f15088a = j;
            return 1;
        }
        this.f15912b.m25503d(min);
        extractorInput.mo29319e();
        extractorInput.mo29322b(this.f15912b.m25506c(), 0, min);
        this.f15917g = m28799b(this.f15912b);
        this.f15915e = true;
        return 0;
    }

    /* renamed from: b */
    public final long m28799b(ParsableByteArray parsableByteArray) {
        int d = parsableByteArray.m25504d();
        for (int e = parsableByteArray.m25502e() - 4; e >= d; e--) {
            if (m28802a(parsableByteArray.m25506c(), e) == 442) {
                parsableByteArray.m25499f(e + 4);
                long c = m28795c(parsableByteArray);
                if (c != -9223372036854775807L) {
                    return c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public long m28807a() {
        return this.f15918h;
    }

    /* renamed from: a */
    public final int m28806a(ExtractorInput extractorInput) {
        this.f15912b.m25511a(Util.f19582f);
        this.f15913c = true;
        extractorInput.mo29319e();
        return 0;
    }

    /* renamed from: b */
    public static long m28798b(byte[] bArr) {
        return (((bArr[0] & 56) >> 3) << 30) | ((bArr[0] & 3) << 28) | ((bArr[1] & 255) << 20) | (((bArr[2] & 248) >> 3) << 15) | ((bArr[2] & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    /* renamed from: a */
    public final long m28804a(ParsableByteArray parsableByteArray) {
        int e = parsableByteArray.m25502e();
        for (int d = parsableByteArray.m25504d(); d < e - 3; d++) {
            if (m28802a(parsableByteArray.m25506c(), d) == 442) {
                parsableByteArray.m25499f(d + 4);
                long c = m28795c(parsableByteArray);
                if (c != -9223372036854775807L) {
                    return c;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final int m28802a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* renamed from: a */
    public static boolean m28803a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }
}
