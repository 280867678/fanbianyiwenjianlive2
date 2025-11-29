package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class WavSeekMap implements SeekMap {

    /* renamed from: a */
    public final WavHeader f16036a;

    /* renamed from: b */
    public final int f16037b;

    /* renamed from: c */
    public final long f16038c;

    /* renamed from: d */
    public final long f16039d;

    /* renamed from: e */
    public final long f16040e;

    public WavSeekMap(WavHeader wavHeader, int i, long j, long j2) {
        this.f16036a = wavHeader;
        this.f16037b = i;
        this.f16038c = j;
        this.f16039d = (j2 - j) / wavHeader.f16031e;
        this.f16040e = m28721c(this.f16039d);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        long b = Util.m25302b((this.f16036a.f16029c * j) / (this.f16037b * 1000000), 0L, this.f16039d - 1);
        long j2 = this.f16038c + (this.f16036a.f16031e * b);
        long c = m28721c(b);
        SeekPoint seekPoint = new SeekPoint(c, j2);
        if (c >= j || b == this.f16039d - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j3 = b + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m28721c(j3), this.f16038c + (this.f16036a.f16031e * j3)));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f16040e;
    }

    /* renamed from: c */
    public final long m28721c(long j) {
        return Util.m25282c(j * this.f16037b, 1000000L, this.f16036a.f16029c);
    }
}
