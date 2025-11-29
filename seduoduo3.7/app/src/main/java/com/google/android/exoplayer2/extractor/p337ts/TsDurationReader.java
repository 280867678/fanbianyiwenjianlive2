package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.TsDurationReader */
/* loaded from: classes.dex */
public final class TsDurationReader {

    /* renamed from: a */
    public final int f15951a;

    /* renamed from: d */
    public boolean f15954d;

    /* renamed from: e */
    public boolean f15955e;

    /* renamed from: f */
    public boolean f15956f;

    /* renamed from: b */
    public final TimestampAdjuster f15952b = new TimestampAdjuster(0);

    /* renamed from: g */
    public long f15957g = -9223372036854775807L;

    /* renamed from: h */
    public long f15958h = -9223372036854775807L;

    /* renamed from: i */
    public long f15959i = -9223372036854775807L;

    /* renamed from: c */
    public final ParsableByteArray f15953c = new ParsableByteArray();

    public TsDurationReader(int i) {
        this.f15951a = i;
    }

    /* renamed from: a */
    public int m28781a(ExtractorInput extractorInput, PositionHolder positionHolder, int i) throws IOException {
        if (i <= 0) {
            return m28782a(extractorInput);
        }
        if (!this.f15956f) {
            return m28775c(extractorInput, positionHolder, i);
        }
        if (this.f15958h == -9223372036854775807L) {
            return m28782a(extractorInput);
        }
        if (!this.f15955e) {
            return m28778b(extractorInput, positionHolder, i);
        }
        long j = this.f15957g;
        if (j == -9223372036854775807L) {
            return m28782a(extractorInput);
        }
        this.f15959i = this.f15952b.m25379b(this.f15958h) - this.f15952b.m25379b(j);
        return m28782a(extractorInput);
    }

    /* renamed from: b */
    public TimestampAdjuster m28779b() {
        return this.f15952b;
    }

    /* renamed from: c */
    public boolean m28776c() {
        return this.f15954d;
    }

    /* renamed from: b */
    public final int m28778b(ExtractorInput extractorInput, PositionHolder positionHolder, int i) throws IOException {
        int min = (int) Math.min(this.f15951a, extractorInput.getLength());
        long j = 0;
        if (extractorInput.getPosition() != j) {
            positionHolder.f15088a = j;
            return 1;
        }
        this.f15953c.m25503d(min);
        extractorInput.mo29319e();
        extractorInput.mo29322b(this.f15953c.m25506c(), 0, min);
        this.f15957g = m28780a(this.f15953c, i);
        this.f15955e = true;
        return 0;
    }

    /* renamed from: c */
    public final int m28775c(ExtractorInput extractorInput, PositionHolder positionHolder, int i) throws IOException {
        long length = extractorInput.getLength();
        int min = (int) Math.min(this.f15951a, length);
        long j = length - min;
        if (extractorInput.getPosition() != j) {
            positionHolder.f15088a = j;
            return 1;
        }
        this.f15953c.m25503d(min);
        extractorInput.mo29319e();
        extractorInput.mo29322b(this.f15953c.m25506c(), 0, min);
        this.f15958h = m28777b(this.f15953c, i);
        this.f15956f = true;
        return 0;
    }

    /* renamed from: b */
    public final long m28777b(ParsableByteArray parsableByteArray, int i) {
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        for (int i2 = e - 188; i2 >= d; i2--) {
            if (TsUtil.m28738a(parsableByteArray.m25506c(), d, e, i2)) {
                long a = TsUtil.m28741a(parsableByteArray, i2, i);
                if (a != -9223372036854775807L) {
                    return a;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public long m28783a() {
        return this.f15959i;
    }

    /* renamed from: a */
    public final int m28782a(ExtractorInput extractorInput) {
        this.f15953c.m25511a(Util.f19582f);
        this.f15954d = true;
        extractorInput.mo29319e();
        return 0;
    }

    /* renamed from: a */
    public final long m28780a(ParsableByteArray parsableByteArray, int i) {
        int e = parsableByteArray.m25502e();
        for (int d = parsableByteArray.m25504d(); d < e; d++) {
            if (parsableByteArray.m25506c()[d] == 71) {
                long a = TsUtil.m28741a(parsableByteArray, d, i);
                if (a != -9223372036854775807L) {
                    return a;
                }
            }
        }
        return -9223372036854775807L;
    }
}
