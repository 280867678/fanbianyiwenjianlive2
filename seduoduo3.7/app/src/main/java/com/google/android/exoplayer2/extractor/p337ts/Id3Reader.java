package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* renamed from: com.google.android.exoplayer2.extractor.ts.Id3Reader */
/* loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableByteArray f15850a = new ParsableByteArray(10);

    /* renamed from: b */
    public TrackOutput f15851b;

    /* renamed from: c */
    public boolean f15852c;

    /* renamed from: d */
    public long f15853d;

    /* renamed from: e */
    public int f15854e;

    /* renamed from: f */
    public int f15855f;

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15852c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
        int i;
        Assertions.m25712b(this.f15851b);
        if (this.f15852c && (i = this.f15854e) != 0 && this.f15855f == i) {
            this.f15851b.mo27486a(this.f15853d, 1, i, 0, null);
            this.f15852c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15851b = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 5);
        this.f15851b.mo27492a(new Format.Builder().m30513c(trackIdGenerator.m28744b()).m30504f("application/id3").m30531a());
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        if ((i & 4) != 0) {
            this.f15852c = true;
            this.f15853d = j;
            this.f15854e = 0;
            this.f15855f = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        Assertions.m25712b(this.f15851b);
        if (this.f15852c) {
            int a = parsableByteArray.m25516a();
            int i = this.f15855f;
            if (i < 10) {
                int min = Math.min(a, 10 - i);
                System.arraycopy(parsableByteArray.m25506c(), parsableByteArray.m25504d(), this.f15850a.m25506c(), this.f15855f, min);
                if (this.f15855f + min == 10) {
                    this.f15850a.m25499f(0);
                    if (73 == this.f15850a.m25481w() && 68 == this.f15850a.m25481w() && 51 == this.f15850a.m25481w()) {
                        this.f15850a.m25497g(3);
                        this.f15854e = this.f15850a.m25482v() + 10;
                    } else {
                        Log.m25592d("Id3Reader", "Discarding invalid ID3 tag");
                        this.f15852c = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(a, this.f15854e - this.f15855f);
            this.f15851b.mo27488a(parsableByteArray, min2);
            this.f15855f += min2;
        }
    }
}
