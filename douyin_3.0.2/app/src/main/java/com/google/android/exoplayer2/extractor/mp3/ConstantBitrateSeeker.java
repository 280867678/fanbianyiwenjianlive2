package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.util.C2493ab;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.mp3.a */
/* loaded from: classes.dex */
public final class ConstantBitrateSeeker implements Mp3Extractor.AbstractC2167a {

    /* renamed from: a */
    private static final int f14411a = 8;

    /* renamed from: b */
    private final long f14412b;

    /* renamed from: c */
    private final int f14413c;

    /* renamed from: d */
    private final long f14414d;

    /* renamed from: e */
    private final int f14415e;

    /* renamed from: f */
    private final long f14416f;

    public ConstantBitrateSeeker(long j, long j2, MpegAudioHeader kVar) {
        this.f14412b = j2;
        this.f14413c = kVar.f14096d;
        this.f14415e = kVar.f14099g;
        if (j == -1) {
            this.f14414d = -1L;
            this.f14416f = C2061C.f13111b;
            return;
        }
        this.f14414d = j - j2;
        this.f14416f = mo23030a(j);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo22955a() {
        return this.f14414d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2158a mo22944b(long j) {
        long j2 = this.f14414d;
        if (j2 == -1) {
            return new SeekMap.C2158a(new SeekPoint(0L, this.f14412b));
        }
        int i = this.f14413c;
        long a = C2493ab.m20386a((((this.f14415e * j) / 8000000) / i) * i, 0L, j2 - i);
        long j3 = this.f14412b + a;
        long a2 = mo23030a(j3);
        SeekPoint nVar = new SeekPoint(a2, j3);
        if (a2 < j) {
            long j4 = this.f14414d;
            int i2 = this.f14413c;
            if (a != j4 - i2) {
                long j5 = j3 + i2;
                return new SeekMap.C2158a(nVar, new SeekPoint(mo23030a(j5), j5));
            }
        }
        return new SeekMap.C2158a(nVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.AbstractC2167a
    /* renamed from: a */
    public long mo23030a(long j) {
        return ((Math.max(0L, j - this.f14412b) * 1000000) * 8) / this.f14415e;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo22946b() {
        return this.f14416f;
    }
}
