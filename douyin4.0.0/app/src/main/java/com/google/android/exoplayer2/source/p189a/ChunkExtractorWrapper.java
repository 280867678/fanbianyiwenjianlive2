package com.google.android.exoplayer2.source.p189a;

import android.util.SparseArray;
import com.google.android.exoplayer2.C2423C;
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
    public final Extractor f17801a;

    /* renamed from: b */
    private final int f17802b;

    /* renamed from: c */
    private final Format f17803c;

    /* renamed from: d */
    private final SparseArray<C2634a> f17804d = new SparseArray<>();

    /* renamed from: e */
    private boolean f17805e;

    /* renamed from: f */
    private AbstractC2635b f17806f;

    /* renamed from: g */
    private SeekMap f17807g;

    /* renamed from: h */
    private Format[] f17808h;

    /* compiled from: ChunkExtractorWrapper.java */
    /* renamed from: com.google.android.exoplayer2.source.a.d$b */
    /* loaded from: classes.dex */
    public interface AbstractC2635b {
        /* renamed from: a */
        TrackOutput mo24779a(int i, int i2);
    }

    public ChunkExtractorWrapper(Extractor eVar, int i, Format format) {
        this.f17801a = eVar;
        this.f17802b = i;
        this.f17803c = format;
    }

    /* renamed from: b */
    public SeekMap m24782b() {
        return this.f17807g;
    }

    /* renamed from: c */
    public Format[] m24781c() {
        return this.f17808h;
    }

    /* renamed from: a */
    public void m24783a(AbstractC2635b bVar, long j) {
        this.f17806f = bVar;
        if (!this.f17805e) {
            this.f17801a.mo24290a(this);
            if (j != C2423C.f15137b) {
                this.f17801a.mo24293a(0L, j);
            }
            this.f17805e = true;
            return;
        }
        Extractor eVar = this.f17801a;
        if (j == C2423C.f15137b) {
            j = 0;
        }
        eVar.mo24293a(0L, j);
        for (int i = 0; i < this.f17804d.size(); i++) {
            this.f17804d.valueAt(i).m24780a(bVar);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo24200a(int i, int i2) {
        C2634a aVar = this.f17804d.get(i);
        if (aVar == null) {
            Assertions.m22985b(this.f17808h == null);
            aVar = new C2634a(i, i2, i2 == this.f17802b ? this.f17803c : null);
            aVar.m24780a(this.f17806f);
            this.f17804d.put(i, aVar);
        }
        return aVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo24202a() {
        Format[] formatArr = new Format[this.f17804d.size()];
        for (int i = 0; i < this.f17804d.size(); i++) {
            formatArr[i] = this.f17804d.valueAt(i).f17809a;
        }
        this.f17808h = formatArr;
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorOutput
    /* renamed from: a */
    public void mo24197a(SeekMap mVar) {
        this.f17807g = mVar;
    }

    /* compiled from: ChunkExtractorWrapper.java */
    /* renamed from: com.google.android.exoplayer2.source.a.d$a */
    /* loaded from: classes.dex */
    private static final class C2634a implements TrackOutput {

        /* renamed from: a */
        public Format f17809a;

        /* renamed from: b */
        private final int f17810b;

        /* renamed from: c */
        private final int f17811c;

        /* renamed from: d */
        private final Format f17812d;

        /* renamed from: e */
        private TrackOutput f17813e;

        public C2634a(int i, int i2, Format format) {
            this.f17810b = i;
            this.f17811c = i2;
            this.f17812d = format;
        }

        /* renamed from: a */
        public void m24780a(AbstractC2635b bVar) {
            if (bVar == null) {
                this.f17813e = new DummyTrackOutput();
                return;
            }
            this.f17813e = bVar.mo24779a(this.f17810b, this.f17811c);
            Format format = this.f17809a;
            if (format != null) {
                this.f17813e.mo23968a(format);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo23968a(Format format) {
            Format format2 = this.f17812d;
            if (format2 != null) {
                format = format.m26377a(format2);
            }
            this.f17809a = format;
            this.f17813e.mo23968a(this.f17809a);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public int mo23965a(ExtractorInput fVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f17813e.mo23965a(fVar, i, z);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo23961a(ParsableByteArray qVar, int i) {
            this.f17813e.mo23961a(qVar, i);
        }

        @Override // com.google.android.exoplayer2.extractor.TrackOutput
        /* renamed from: a */
        public void mo23972a(long j, int i, int i2, int i3, TrackOutput.C2547a aVar) {
            this.f17813e.mo23972a(j, i, i2, i3, aVar);
        }
    }
}
