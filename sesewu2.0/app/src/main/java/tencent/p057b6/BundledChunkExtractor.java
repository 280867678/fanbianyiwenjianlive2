package tencent.p057b6;

import android.util.SparseArray;
import tencent.p057b6.ChunkExtractor;
import tencent.p120d5.DummyTrackOutput;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p120d5.TrackOutput;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DataReader;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.b6.e */
/* loaded from: classes.dex */
public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {

    /* renamed from: j */
    public static final PositionHolder f5867j = new PositionHolder();

    /* renamed from: a */
    public final Extractor f5868a;

    /* renamed from: b */
    public final int f5869b;

    /* renamed from: c */
    public final Format f5870c;

    /* renamed from: d */
    public final SparseArray<C1035a> f5871d = new SparseArray<>();

    /* renamed from: e */
    public boolean f5872e;

    /* renamed from: f */
    public ChunkExtractor.AbstractC1037b f5873f;

    /* renamed from: g */
    public long f5874g;

    /* renamed from: h */
    public SeekMap f5875h;

    /* renamed from: i */
    public Format[] f5876i;

    /* compiled from: BundledChunkExtractor.java */
    /* renamed from: tencent.b6.e$a */
    /* loaded from: classes.dex */
    public static final class C1035a implements TrackOutput {

        /* renamed from: a */
        public final int f5877a;

        /* renamed from: b */
        public final int f5878b;

        /* renamed from: c */
        public final Format f5879c;

        /* renamed from: d */
        public final DummyTrackOutput f5880d = new DummyTrackOutput();

        /* renamed from: e */
        public Format f5881e;

        /* renamed from: f */
        public TrackOutput f5882f;

        /* renamed from: g */
        public long f5883g;

        public C1035a(int i, int i2, Format y0Var) {
            this.f5877a = i;
            this.f5878b = i2;
            this.f5879c = y0Var;
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: b */
        public int mo299b(DataReader hVar, int i, boolean z, int i2) {
            TrackOutput tVar = this.f5882f;
            int i3 = C6958m0.f26345a;
            return tVar.m9211f(hVar, i, z);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: c */
        public void mo298c(long j, int i, int i2, int i3, TrackOutput.C1492a aVar) {
            long j2 = this.f5883g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f5882f = this.f5880d;
            }
            TrackOutput tVar = this.f5882f;
            int i4 = C6958m0.f26345a;
            tVar.mo298c(j, i, i2, i3, aVar);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: d */
        public void mo297d(Format y0Var) {
            Format y0Var2 = this.f5879c;
            if (y0Var2 != null) {
                y0Var = y0Var.m2580e(y0Var2);
            }
            this.f5881e = y0Var;
            TrackOutput tVar = this.f5882f;
            int i = C6958m0.f26345a;
            tVar.mo297d(y0Var);
        }

        @Override // tencent.p120d5.TrackOutput
        /* renamed from: e */
        public void mo296e(ParsableByteArray b0Var, int i, int i2) {
            TrackOutput tVar = this.f5882f;
            int i3 = C6958m0.f26345a;
            tVar.m9212a(b0Var, i);
        }

        /* renamed from: g */
        public void m9730g(ChunkExtractor.AbstractC1037b bVar, long j) {
            if (bVar == null) {
                this.f5882f = this.f5880d;
                return;
            }
            this.f5883g = j;
            TrackOutput b = ((BaseMediaChunkOutput) bVar).m9733b(this.f5877a, this.f5878b);
            this.f5882f = b;
            Format y0Var = this.f5881e;
            if (y0Var != null) {
                b.mo297d(y0Var);
            }
        }
    }

    public BundledChunkExtractor(Extractor gVar, int i, Format y0Var) {
        this.f5868a = gVar;
        this.f5869b = i;
        this.f5870c = y0Var;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: a */
    public void mo333a(SeekMap rVar) {
        this.f5875h = rVar;
    }

    /* renamed from: b */
    public void m9732b(ChunkExtractor.AbstractC1037b bVar, long j, long j2) {
        this.f5873f = bVar;
        this.f5874g = j2;
        if (!this.f5872e) {
            this.f5868a.mo6424c(this);
            if (j != -9223372036854775807L) {
                this.f5868a.mo6425a(0L, j);
            }
            this.f5872e = true;
            return;
        }
        Extractor gVar = this.f5868a;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        gVar.mo6425a(0L, j);
        for (int i = 0; i < this.f5871d.size(); i++) {
            this.f5871d.valueAt(i).m9730g(bVar, j2);
        }
    }

    /* renamed from: c */
    public boolean m9731c(ExtractorInput hVar) {
        int h = this.f5868a.mo6422h(hVar, f5867j);
        C5817h0.m2426r(h != 1);
        return h == 0;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: g */
    public void mo332g() {
        Format[] y0VarArr = new Format[this.f5871d.size()];
        for (int i = 0; i < this.f5871d.size(); i++) {
            Format y0Var = this.f5871d.valueAt(i).f5881e;
            C5817h0.m2418v(y0Var);
            y0VarArr[i] = y0Var;
        }
        this.f5876i = y0VarArr;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: q */
    public TrackOutput mo328q(int i, int i2) {
        C1035a aVar = this.f5871d.get(i);
        if (aVar == null) {
            C5817h0.m2426r(this.f5876i == null);
            aVar = new C1035a(i, i2, i2 == this.f5869b ? this.f5870c : null);
            aVar.m9730g(this.f5873f, this.f5874g);
            this.f5871d.put(i, aVar);
        }
        return aVar;
    }
}
