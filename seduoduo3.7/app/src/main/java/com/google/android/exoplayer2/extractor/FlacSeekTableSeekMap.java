package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class FlacSeekTableSeekMap implements SeekMap {

    /* renamed from: a */
    public final FlacStreamMetadata f15063a;

    /* renamed from: b */
    public final long f15064b;

    public FlacSeekTableSeekMap(FlacStreamMetadata flacStreamMetadata, long j) {
        this.f15063a = flacStreamMetadata;
        this.f15064b = j;
    }

    /* renamed from: a */
    public final SeekPoint m29339a(long j, long j2) {
        return new SeekPoint((j * 1000000) / this.f15063a.f15069e, this.f15064b + j2);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        Assertions.m25712b(this.f15063a.f15075k);
        FlacStreamMetadata flacStreamMetadata = this.f15063a;
        FlacStreamMetadata.SeekTable seekTable = flacStreamMetadata.f15075k;
        long[] jArr = seekTable.f15077a;
        long[] jArr2 = seekTable.f15078b;
        int b = Util.m25288b(jArr, flacStreamMetadata.m29336a(j), true, false);
        long j2 = 0;
        long j3 = b == -1 ? 0L : jArr[b];
        if (b != -1) {
            j2 = jArr2[b];
        }
        SeekPoint a = m29339a(j3, j2);
        if (a.f15094b == j || b == jArr.length - 1) {
            return new SeekMap.SeekPoints(a);
        }
        int i = b + 1;
        return new SeekMap.SeekPoints(a, m29339a(jArr[i], jArr2[i]));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15063a.m29330b();
    }
}
