package com.google.android.exoplayer2.extractor.p337ts;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.p032h.C0886b;

/* renamed from: com.google.android.exoplayer2.extractor.ts.Ac4Extractor */
/* loaded from: classes.dex */
public final class Ac4Extractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15655a = C0886b.f6769a;

    /* renamed from: b */
    public final Ac4Reader f15656b = new Ac4Reader();

    /* renamed from: c */
    public final ParsableByteArray f15657c = new ParsableByteArray((int) SKWinNTUtils.MEM_DECOMMIT);

    /* renamed from: d */
    public boolean f15658d;

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m28917a() {
        return new Extractor[]{new Ac4Extractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        r9.mo29319e();
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
        if ((r4 - r3) < 8192) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
        return false;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo27316a(com.google.android.exoplayer2.extractor.ExtractorInput r9) throws java.io.IOException {
        /*
            r8 = this;
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.m25506c()
            r9.mo29322b(r4, r2, r1)
            r0.m25499f(r2)
            int r4 = r0.m25478z()
            r5 = 4801587(0x494433, float:6.728456E-39)
            if (r4 == r5) goto L65
            r9.mo29319e()
            r9.mo29327a(r3)
            r4 = r3
        L23:
            r1 = 0
        L24:
            byte[] r5 = r0.m25506c()
            r6 = 7
            r9.mo29322b(r5, r2, r6)
            r0.m25499f(r2)
            int r5 = r0.m25518C()
            r6 = 44096(0xac40, float:6.1792E-41)
            if (r5 == r6) goto L4d
            r6 = 44097(0xac41, float:6.1793E-41)
            if (r5 == r6) goto L4d
            r9.mo29319e()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L49
            return r2
        L49:
            r9.mo29327a(r4)
            goto L23
        L4d:
            r6 = 1
            int r1 = r1 + r6
            r7 = 4
            if (r1 < r7) goto L53
            return r6
        L53:
            byte[] r6 = r0.m25506c()
            int r5 = com.google.android.exoplayer2.audio.Ac4Util.m29890a(r6, r5)
            r6 = -1
            if (r5 != r6) goto L5f
            return r2
        L5f:
            int r5 = r5 + (-7)
            r9.mo29327a(r5)
            goto L24
        L65:
            r4 = 3
            r0.m25497g(r4)
            int r4 = r0.m25482v()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r9.mo29327a(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p337ts.Ac4Extractor.mo27316a(com.google.android.exoplayer2.extractor.ExtractorInput):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15656b.mo28827a(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.mo27186a();
        extractorOutput.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15658d = false;
        this.f15656b.mo28829a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int read = extractorInput.read(this.f15657c.m25506c(), 0, SKWinNTUtils.MEM_DECOMMIT);
        if (read == -1) {
            return -1;
        }
        this.f15657c.m25499f(0);
        this.f15657c.m25501e(read);
        if (!this.f15658d) {
            this.f15656b.mo28828a(0L, 4);
            this.f15658d = true;
        }
        this.f15656b.mo28826a(this.f15657c);
        return 0;
    }
}
