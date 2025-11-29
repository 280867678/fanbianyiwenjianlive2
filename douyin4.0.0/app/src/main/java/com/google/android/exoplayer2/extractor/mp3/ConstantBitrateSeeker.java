package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.C2855ab;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.mp3.a */
/* loaded from: classes.dex */
public final class ConstantBitrateSeeker implements Mp3Extractor.AbstractC2529a {

    /* renamed from: a */
    private static final int f16437a = 8;

    /* renamed from: b */
    private final long f16438b;

    /* renamed from: c */
    private final int f16439c;

    /* renamed from: d */
    private final long f16440d;

    /* renamed from: e */
    private final int f16441e;

    /* renamed from: f */
    private final long f16442f;

    public ConstantBitrateSeeker(long j, long j2, MpegAudioHeader kVar) {
        this.f16438b = j2;
        this.f16439c = kVar.f16122d;
        this.f16441e = kVar.f16125g;
        if (j == -1) {
            this.f16440d = -1L;
            this.f16442f = C2423C.f15137b;
            return;
        }
        this.f16440d = j - j2;
        this.f16442f = mo25615a(j);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo25540a() {
        return this.f16440d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2520a mo25529b(long j) {
        long j2 = this.f16440d;
        if (j2 == -1) {
            return new SeekMap.C2520a(new SeekPoint(0L, this.f16438b));
        }
        int i = this.f16439c;
        long a = C2855ab.m22971a((((this.f16441e * j) / 8000000) / i) * i, 0L, j2 - i);
        long j3 = this.f16438b + a;
        long a2 = mo25615a(j3);
        SeekPoint nVar = new SeekPoint(a2, j3);
        if (a2 < j) {
            long j4 = this.f16440d;
            int i2 = this.f16439c;
            if (a != j4 - i2) {
                long j5 = j3 + i2;
                return new SeekMap.C2520a(nVar, new SeekPoint(mo25615a(j5), j5));
            }
        }
        return new SeekMap.C2520a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.AbstractC2529a
    /* renamed from: a */
    public long mo25615a(long j) {
        return ((Math.max(0L, j - this.f16438b) * 1000000) * 8) / this.f16441e;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo25531b() {
        return this.f16442f;
    }
}
