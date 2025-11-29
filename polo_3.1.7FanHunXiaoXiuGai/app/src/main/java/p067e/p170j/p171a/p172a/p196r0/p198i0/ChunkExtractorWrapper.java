package p067e.p170j.p171a.p172a.p196r0.p198i0;

import android.support.annotation.Nullable;
import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.DummyTrackOutput;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.r0.i0.e */
/* loaded from: classes.dex */
public final class ChunkExtractorWrapper implements ExtractorOutput {

    /* renamed from: b */
    public final Extractor f14988b;

    /* renamed from: c */
    public final int f14989c;

    /* renamed from: d */
    public final Format f14990d;

    /* renamed from: e */
    public final SparseArray<C4501a> f14991e = new SparseArray<>();

    /* renamed from: f */
    public boolean f14992f;

    /* renamed from: g */
    public AbstractC4502b f14993g;

    /* renamed from: h */
    public long f14994h;

    /* renamed from: i */
    public SeekMap f14995i;

    /* renamed from: j */
    public Format[] f14996j;

    /* compiled from: ChunkExtractorWrapper.java */
    /* renamed from: e.j.a.a.r0.i0.e$b */
    /* loaded from: classes.dex */
    public interface AbstractC4502b {
        /* renamed from: a */
        TrackOutput mo7557a(int i, int i2);
    }

    public ChunkExtractorWrapper(Extractor gVar, int i, Format format) {
        this.f14988b = gVar;
        this.f14989c = i;
        this.f14990d = format;
    }

    /* renamed from: a */
    public void m7561a(@Nullable AbstractC4502b bVar, long j, long j2) {
        this.f14993g = bVar;
        this.f14994h = j2;
        if (!this.f14992f) {
            this.f14988b.mo7233a(this);
            if (j != -9223372036854775807L) {
                this.f14988b.mo7236a(0L, j);
            }
            this.f14992f = true;
            return;
        }
        Extractor gVar = this.f14988b;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        gVar.mo7236a(0L, j);
        for (int i = 0; i < this.f14991e.size(); i++) {
            this.f14991e.valueAt(i).m7558a(bVar, j2);
        }
    }

    /* renamed from: b */
    public Format[] m7560b() {
        return this.f14996j;
    }

    /* renamed from: c */
    public SeekMap m7559c() {
        return this.f14995i;
    }

    /* compiled from: ChunkExtractorWrapper.java */
    /* renamed from: e.j.a.a.r0.i0.e$a */
    /* loaded from: classes.dex */
    public static final class C4501a implements TrackOutput {

        /* renamed from: a */
        public final int f14997a;

        /* renamed from: b */
        public final int f14998b;

        /* renamed from: c */
        public final Format f14999c;

        /* renamed from: d */
        public final DummyTrackOutput f15000d = new DummyTrackOutput();

        /* renamed from: e */
        public Format f15001e;

        /* renamed from: f */
        public TrackOutput f15002f;

        /* renamed from: g */
        public long f15003g;

        public C4501a(int i, int i2, Format format) {
            this.f14997a = i;
            this.f14998b = i2;
            this.f14999c = format;
        }

        /* renamed from: a */
        public void m7558a(AbstractC4502b bVar, long j) {
            if (bVar == null) {
                this.f15002f = this.f15000d;
                return;
            }
            this.f15003g = j;
            this.f15002f = bVar.mo7557a(this.f14997a, this.f14998b);
            Format format = this.f15001e;
            if (format != null) {
                this.f15002f.mo7242a(format);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7242a(Format format) {
            Format format2 = this.f14999c;
            if (format2 != null) {
                format = format.m19271a(format2);
            }
            this.f15001e = format;
            this.f15002f.mo7242a(this.f15001e);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public int mo7423a(ExtractorInput hVar, int i, boolean z) throws IOException, InterruptedException {
            return this.f15002f.mo7423a(hVar, i, z);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7421a(ParsableByteArray vVar, int i) {
            this.f15002f.mo7421a(vVar, i);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.TrackOutput
        /* renamed from: a */
        public void mo7426a(long j, int i, int i2, int i3, TrackOutput.C4411a aVar) {
            long j2 = this.f15003g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f15002f = this.f15000d;
            }
            this.f15002f.mo7426a(j, i, i2, i3, aVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public TrackOutput mo7098a(int i, int i2) {
        C4501a aVar = this.f14991e.get(i);
        if (aVar == null) {
            Assertions.m6341b(this.f14996j == null);
            aVar = new C4501a(i, i2, i2 == this.f14989c ? this.f14990d : null);
            aVar.m7558a(this.f14993g, this.f14994h);
            this.f14991e.put(i, aVar);
        }
        return aVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public void mo7100a() {
        Format[] formatArr = new Format[this.f14991e.size()];
        for (int i = 0; i < this.f14991e.size(); i++) {
            formatArr[i] = this.f14991e.valueAt(i).f15001e;
        }
        this.f14996j = formatArr;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.ExtractorOutput
    /* renamed from: a */
    public void mo7091a(SeekMap oVar) {
        this.f14995i = oVar;
    }
}
