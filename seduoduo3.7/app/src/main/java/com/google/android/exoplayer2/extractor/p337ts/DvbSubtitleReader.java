package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.DvbSubtitleReader */
/* loaded from: classes.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final List<TsPayloadReader.DvbSubtitleInfo> f15720a;

    /* renamed from: b */
    public final TrackOutput[] f15721b;

    /* renamed from: c */
    public boolean f15722c;

    /* renamed from: d */
    public int f15723d;

    /* renamed from: e */
    public int f15724e;

    /* renamed from: f */
    public long f15725f;

    public DvbSubtitleReader(List<TsPayloadReader.DvbSubtitleInfo> list) {
        this.f15720a = list;
        this.f15721b = new TrackOutput[list.size()];
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        this.f15722c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
        if (this.f15722c) {
            for (TrackOutput trackOutput : this.f15721b) {
                trackOutput.mo27486a(this.f15725f, 1, this.f15724e, 0, null);
            }
            this.f15722c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f15721b.length; i++) {
            TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = this.f15720a.get(i);
            trackIdGenerator.m28745a();
            TrackOutput a = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 3);
            a.mo27492a(new Format.Builder().m30513c(trackIdGenerator.m28744b()).m30504f("application/dvbsubs").m30521a(Collections.singletonList(dvbSubtitleInfo.f15987c)).m30507e(dvbSubtitleInfo.f15985a).m30531a());
            this.f15721b[i] = a;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        if ((i & 4) != 0) {
            this.f15722c = true;
            this.f15725f = j;
            this.f15724e = 0;
            this.f15723d = 2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        TrackOutput[] trackOutputArr;
        if (!this.f15722c) {
            return;
        }
        if (this.f15723d != 2 || m28882a(parsableByteArray, 32)) {
            if (this.f15723d != 1 || m28882a(parsableByteArray, 0)) {
                int d = parsableByteArray.m25504d();
                int a = parsableByteArray.m25516a();
                for (TrackOutput trackOutput : this.f15721b) {
                    parsableByteArray.m25499f(d);
                    trackOutput.mo27488a(parsableByteArray, a);
                }
                this.f15724e += a;
            }
        }
    }

    /* renamed from: a */
    public final boolean m28882a(ParsableByteArray parsableByteArray, int i) {
        if (parsableByteArray.m25516a() == 0) {
            return false;
        }
        if (parsableByteArray.m25481w() != i) {
            this.f15722c = false;
        }
        this.f15723d--;
        return this.f15722c;
    }
}
