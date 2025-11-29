package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.p032h.C0885a;

/* renamed from: com.google.android.exoplayer2.extractor.ts.Ac3Extractor */
/* loaded from: classes.dex */
public final class Ac3Extractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15639a = C0885a.f6768a;

    /* renamed from: b */
    public final Ac3Reader f15640b = new Ac3Reader();

    /* renamed from: c */
    public final ParsableByteArray f15641c = new ParsableByteArray(2786);

    /* renamed from: d */
    public boolean f15642d;

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m28921a() {
        return new Extractor[]{new Ac3Extractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
        if ((r4 - r3) < 8192) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
        r8.mo29319e();
        r4 = r4 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo27316a(com.google.android.exoplayer2.extractor.ExtractorInput r8) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.m25506c()
            r8.mo29322b(r4, r2, r1)
            r0.m25499f(r2)
            int r4 = r0.m25478z()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L5f
            r8.mo29319e()
            r8.mo29327a(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.m25506c()
            r6 = 6
            r8.mo29322b(r5, r2, r6)
            r0.m25499f(r2)
            int r5 = r0.m25518C()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L47
            r8.mo29319e()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L43
            return r2
        L43:
            r8.mo29327a(r4)
            goto L23
        L47:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L4d
            return r5
        L4d:
            byte[] r5 = r0.m25506c()
            int r5 = com.google.android.exoplayer2.audio.Ac3Util.m29899a(r5)
            r6 = -1
            if (r5 != r6) goto L59
            return r2
        L59:
            int r5 = r5 + (-6)
            r8.mo29327a(r5)
            goto L24
        L5f:
            r4 = 3
            r0.m25497g(r4)
            int r4 = r0.m25482v()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.mo29327a(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p337ts.Ac3Extractor.mo27316a(com.google.android.exoplayer2.extractor.ExtractorInput):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15640b.mo28827a(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.mo27186a();
        extractorOutput.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15642d = false;
        this.f15640b.mo28829a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int read = extractorInput.read(this.f15641c.m25506c(), 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f15641c.m25499f(0);
        this.f15641c.m25501e(read);
        if (!this.f15642d) {
            this.f15640b.mo28828a(0L, 4);
            this.f15642d = true;
        }
        this.f15640b.mo28826a(this.f15641c);
        return 0;
    }
}
