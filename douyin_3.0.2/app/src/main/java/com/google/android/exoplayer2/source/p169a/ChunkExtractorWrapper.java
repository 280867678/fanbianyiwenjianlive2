package com.google.android.exoplayer2.source.p169a;

import android.util.SparseArray;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.a.d */
/* loaded from: classes.dex */
public final class ChunkExtractorWrapper implements ExtractorOutput {

    /* renamed from: a */
    public final Extractor f15775a;

    /* renamed from: b */
    private final int f15776b;

    /* renamed from: c */
    private final Format f15777c;

    /* renamed from: d */
    private final SparseArray<C2272a> f15778d = new SparseArray<>();

    /* renamed from: e */
    private boolean f15779e;

    /* renamed from: f */
    private AbstractC2273b f15780f;

    /* renamed from: g */
    private SeekMap f15781g;

    /* renamed from: h */
    private Format[] f15782h;

    /* compiled from: ChunkExtractorWrapper.java */
    /* renamed from: com.google.android.exoplayer2.source.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC2273b {
        /* renamed from: a */
        TrackOutput mo22194a(int i, int i2);
    }

    public ChunkExtractorWrapper(Extractor eVar, int i, Format format) {
        this.f15775a = eVar;
        this.f15776b = i;
        this.f15777c = format;
    }

    /* renamed from: b */
    public SeekMap m22197b() {
        return this.f15781g;
    }

    /* renamed from: c */
    public Format[] m22196c() {
        return this.f15782h;
    }

    /* renamed from: a */
    public void m22198a(AbstractC2273b bVar, long j) {
        this.f15780f = bVar;
        if (!this.f15779e) {
            this.f15775a.mo21705a(this);
            if (j != C2061C.f13111b) {
                this.f15775a.mo21708a(0L, j);
            }
            this.f15779e = true;
            return;
        }
        Extractor eVar = this.f15775a;
        if (j == C2061C.f13111b) {
            j = 0;
        }
        eVar.mo21708a(0L, j);
        for (int i = 0; i < this.f15778d.size(); i++) {
            this.f15778d.valueAt(i).m22195a(bVar);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo21615a(int i, int i2) {
        C2272a aVar = this.f15778d.get(i);
        if (aVar == null) {
            Assertions.m20400b(this.f15782h == null);
            aVar = new C2272a(i, i2, i2 == this.f15776b ? this.f15777c : null);
            aVar.m22195a(this.f15780f);
            this.f15778d.put(i, aVar);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo21617a() {
        Format[] formatArr = new Format[this.f15778d.size()];
        for (int i = 0; i < this.f15778d.size(); i++) {
            formatArr[i] = this.f15778d.valueAt(i).f15783a;
        }
        this.f15782h = formatArr;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo21612a(SeekMap mVar) {
        this.f15781g = mVar;
    }

    /* compiled from: ChunkExtractorWrapper.java */
    /* renamed from: com.google.android.exoplayer2.source.a.d$a */
    /* loaded from: classes.dex */
    private static final class C2272a implements TrackOutput {

        /* renamed from: a */
        public Format f15783a;

        /* renamed from: b */
        private final int f15784b;

        /* renamed from: c */
        private final int f15785c;

        /* renamed from: d */
        private final Format f15786d;

        /* renamed from: e */
        private TrackOutput f15787e;

        public C2272a(int i, int i2, Format format) {
            this.f15784b = i;
            this.f15785c = i2;
            this.f15786d = format;
        }

        /* renamed from: a */
        public void m22195a(AbstractC2273b bVar) {
            if (bVar == null) {
                this.f15787e = new DummyTrackOutput();
                return;
            }
            this.f15787e = bVar.mo22194a(this.f15784b, this.f15785c);
            Format format = this.f15783a;
            if (format != null) {
                this.f15787e.mo21383a(format);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo21383a(Format format) {
            Format format2 = this.f15786d;
            if (format2 != null) {
                format = format.m23792a(format2);
            }
            this.f15783a = format;
            this.f15787e.mo21383a(this.f15783a);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo21380a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f15787e.mo21380a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo21376a(ParsableByteArray qVar, int i) {
            this.f15787e.mo21376a(qVar, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo21387a(long j, int i, int i2, int i3, TrackOutput.C2185a aVar) {
            this.f15787e.mo21387a(j, i, i2, i3, aVar);
        }
    }
}
