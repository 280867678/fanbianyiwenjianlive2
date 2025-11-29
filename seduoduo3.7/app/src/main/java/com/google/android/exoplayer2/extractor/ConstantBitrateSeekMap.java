package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public class ConstantBitrateSeekMap implements SeekMap {

    /* renamed from: a */
    public final long f15032a;

    /* renamed from: b */
    public final long f15033b;

    /* renamed from: c */
    public final int f15034c;

    /* renamed from: d */
    public final long f15035d;

    /* renamed from: e */
    public final int f15036e;

    /* renamed from: f */
    public final long f15037f;

    public ConstantBitrateSeekMap(long j, long j2, int i, int i2) {
        this.f15032a = j;
        this.f15033b = j2;
        this.f15034c = i2 == -1 ? 1 : i2;
        this.f15036e = i;
        if (j == -1) {
            this.f15035d = -1L;
            this.f15037f = -9223372036854775807L;
            return;
        }
        this.f15035d = j - j2;
        this.f15037f = m29377a(j, j2, i);
    }

    /* renamed from: a */
    public static long m29377a(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return this.f15035d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15037f;
    }

    /* renamed from: d */
    public long m29375d(long j) {
        return m29377a(j, this.f15033b, this.f15036e);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        if (this.f15035d == -1) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f15033b));
        }
        long c = m29376c(j);
        long d = m29375d(c);
        SeekPoint seekPoint = new SeekPoint(d, c);
        if (d < j) {
            int i = this.f15034c;
            if (i + c < this.f15032a) {
                long j2 = c + i;
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m29375d(j2), j2));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    /* renamed from: c */
    public final long m29376c(long j) {
        int i = this.f15034c;
        return this.f15033b + Util.m25302b((((j * this.f15036e) / 8000000) / i) * i, 0L, this.f15035d - i);
    }
}
