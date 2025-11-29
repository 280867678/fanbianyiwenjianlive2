package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;

/* renamed from: com.google.android.exoplayer2.extractor.ts.PassthroughSectionPayloadReader */
/* loaded from: classes.dex */
public final class PassthroughSectionPayloadReader implements SectionPayloadReader {

    /* renamed from: a */
    public Format f15894a;

    /* renamed from: b */
    public TimestampAdjuster f15895b;

    /* renamed from: c */
    public TrackOutput f15896c;

    public PassthroughSectionPayloadReader(String str) {
        this.f15894a = new Format.Builder().m30504f(str).m30531a();
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.SectionPayloadReader
    /* renamed from: a */
    public void mo28751a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f15895b = timestampAdjuster;
        trackIdGenerator.m28745a();
        this.f15896c = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 5);
        this.f15896c.mo27492a(this.f15894a);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.SectionPayloadReader
    /* renamed from: a */
    public void mo28753a(ParsableByteArray parsableByteArray) {
        m28816a();
        long c = this.f15895b.m25378c();
        if (c != -9223372036854775807L) {
            Format format = this.f15894a;
            if (c != format.f13936p) {
                this.f15894a = format.m30541a().m30528a(c).m30531a();
                this.f15896c.mo27492a(this.f15894a);
            }
            int a = parsableByteArray.m25516a();
            this.f15896c.mo27488a(parsableByteArray, a);
            this.f15896c.mo27486a(this.f15895b.m25380b(), 1, a, 0, null);
        }
    }

    /* renamed from: a */
    public final void m28816a() {
        Assertions.m25712b(this.f15895b);
        Util.m25335a(this.f15896c);
    }
}
