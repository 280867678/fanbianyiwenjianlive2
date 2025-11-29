package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;

/* loaded from: classes.dex */
public final class StartOffsetExtractorOutput implements ExtractorOutput {

    /* renamed from: a */
    public final long f15213a;

    /* renamed from: b */
    public final ExtractorOutput f15214b;

    public StartOffsetExtractorOutput(long j, ExtractorOutput extractorOutput) {
        this.f15213a = j;
        this.f15214b = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo27185a(int i, int i2) {
        return this.f15214b.mo27185a(i, i2);
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27186a() {
        this.f15214b.mo27186a();
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo27182a(final SeekMap seekMap) {
        this.f15214b.mo27182a(new SeekMap() { // from class: com.google.android.exoplayer2.extractor.jpeg.StartOffsetExtractorOutput.1
            @Override // com.google.android.exoplayer2.extractor.SeekMap
            /* renamed from: b */
            public boolean mo27345b() {
                return seekMap.mo27345b();
            }

            @Override // com.google.android.exoplayer2.extractor.SeekMap
            /* renamed from: c */
            public long mo27343c() {
                return seekMap.mo27343c();
            }

            @Override // com.google.android.exoplayer2.extractor.SeekMap
            /* renamed from: b */
            public SeekMap.SeekPoints mo27344b(long j) {
                SeekMap.SeekPoints b = seekMap.mo27344b(j);
                SeekPoint seekPoint = b.f15089a;
                SeekPoint seekPoint2 = new SeekPoint(seekPoint.f15094b, seekPoint.f15095c + StartOffsetExtractorOutput.this.f15213a);
                SeekPoint seekPoint3 = b.f15090b;
                return new SeekMap.SeekPoints(seekPoint2, new SeekPoint(seekPoint3.f15094b, seekPoint3.f15095c + StartOffsetExtractorOutput.this.f15213a));
            }
        });
    }
}
