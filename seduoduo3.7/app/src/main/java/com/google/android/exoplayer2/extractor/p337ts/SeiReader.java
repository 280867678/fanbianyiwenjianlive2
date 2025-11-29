package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.SeiReader */
/* loaded from: classes.dex */
public final class SeiReader {

    /* renamed from: a */
    public final List<Format> f15945a;

    /* renamed from: b */
    public final TrackOutput[] f15946b;

    public SeiReader(List<Format> list) {
        this.f15945a = list;
        this.f15946b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m28787a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f15946b.length; i++) {
            trackIdGenerator.m28745a();
            TrackOutput a = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 3);
            Format format = this.f15945a.get(i);
            String str = format.f13932l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            Assertions.m25713a(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            String str2 = format.f13921a;
            if (str2 == null) {
                str2 = trackIdGenerator.m28744b();
            }
            a.mo27492a(new Format.Builder().m30513c(str2).m30504f(str).m30489n(format.f13924d).m30507e(format.f13923c).m30529a(format.f13918D).m30521a(format.f13934n).m30531a());
            this.f15946b[i] = a;
        }
    }

    /* renamed from: a */
    public void m28788a(long j, ParsableByteArray parsableByteArray) {
        CeaUtil.m29381a(j, parsableByteArray, this.f15946b);
    }
}
