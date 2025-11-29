package com.google.android.exoplayer2.extractor.flv;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.flv.b */
/* loaded from: classes.dex */
public final class FlvExtractor implements Extractor {

    /* renamed from: e */
    private static final int f14033e = 1;

    /* renamed from: f */
    private static final int f14034f = 2;

    /* renamed from: g */
    private static final int f14035g = 3;

    /* renamed from: h */
    private static final int f14036h = 4;

    /* renamed from: i */
    private static final int f14037i = 9;

    /* renamed from: j */
    private static final int f14038j = 11;

    /* renamed from: k */
    private static final int f14039k = 8;

    /* renamed from: l */
    private static final int f14040l = 9;

    /* renamed from: m */
    private static final int f14041m = 18;

    /* renamed from: A */
    private boolean f14043A;

    /* renamed from: B */
    private AudioTagPayloadReader f14044B;

    /* renamed from: C */
    private VideoTagPayloadReader f14045C;

    /* renamed from: t */
    private ExtractorOutput f14051t;

    /* renamed from: w */
    private int f14054w;

    /* renamed from: x */
    private int f14055x;

    /* renamed from: y */
    private int f14056y;

    /* renamed from: z */
    private long f14057z;

    /* renamed from: d */
    public static final ExtractorsFactory f14032d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.flv.b.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new FlvExtractor()};
        }
    };

    /* renamed from: n */
    private static final int f14042n = C2493ab.m20321h("FLV");

    /* renamed from: o */
    private final ParsableByteArray f14046o = new ParsableByteArray(4);

    /* renamed from: p */
    private final ParsableByteArray f14047p = new ParsableByteArray(9);

    /* renamed from: q */
    private final ParsableByteArray f14048q = new ParsableByteArray(11);

    /* renamed from: r */
    private final ParsableByteArray f14049r = new ParsableByteArray();

    /* renamed from: s */
    private final ScriptTagPayloadReader f14050s = new ScriptTagPayloadReader();

    /* renamed from: u */
    private int f14052u = 1;

    /* renamed from: v */
    private long f14053v = C2061C.f13111b;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo23126c(this.f14046o.f18482a, 0, 3);
        this.f14046o.m20190c(0);
        if (this.f14046o.m20177m() != f14042n) {
            return false;
        }
        fVar.mo23126c(this.f14046o.f18482a, 0, 2);
        this.f14046o.m20190c(0);
        if ((this.f14046o.m20181i() & ItemTouchHelper.AbstractC0891a.f6705b) != 0) {
            return false;
        }
        fVar.mo23126c(this.f14046o.f18482a, 0, 4);
        this.f14046o.m20190c(0);
        int s = this.f14046o.m20171s();
        fVar.mo23139a();
        fVar.mo23127c(s);
        fVar.mo23126c(this.f14046o.f18482a, 0, 4);
        this.f14046o.m20190c(0);
        return this.f14046o.m20171s() == 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14051t = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14052u = 1;
        this.f14053v = C2061C.f13111b;
        this.f14054w = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f14052u) {
                case 1:
                    if (m23122b(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 2:
                    m23121c(fVar);
                    break;
                case 3:
                    if (m23120d(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 4:
                    if (!m23119e(fVar)) {
                        break;
                    } else {
                        return 0;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    /* renamed from: b */
    private boolean m23122b(ExtractorInput fVar) throws IOException, InterruptedException {
        boolean z = false;
        if (!fVar.mo23134a(this.f14047p.f18482a, 0, 9, true)) {
            return false;
        }
        this.f14047p.m20190c(0);
        this.f14047p.m20188d(4);
        int h = this.f14047p.m20182h();
        boolean z2 = (h & 4) != 0;
        if ((h & 1) != 0) {
            z = true;
        }
        if (z2 && this.f14044B == null) {
            this.f14044B = new AudioTagPayloadReader(this.f14051t.mo21615a(8, 1));
        }
        if (z && this.f14045C == null) {
            this.f14045C = new VideoTagPayloadReader(this.f14051t.mo21615a(9, 2));
        }
        this.f14051t.mo21617a();
        this.f14054w = (this.f14047p.m20171s() - 9) + 4;
        this.f14052u = 2;
        return true;
    }

    /* renamed from: c */
    private void m23121c(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo23132b(this.f14054w);
        this.f14054w = 0;
        this.f14052u = 3;
    }

    /* renamed from: d */
    private boolean m23120d(ExtractorInput fVar) throws IOException, InterruptedException {
        if (!fVar.mo23134a(this.f14048q.f18482a, 0, 11, true)) {
            return false;
        }
        this.f14048q.m20190c(0);
        this.f14055x = this.f14048q.m20182h();
        this.f14056y = this.f14048q.m20177m();
        this.f14057z = this.f14048q.m20177m();
        this.f14057z = ((this.f14048q.m20182h() << 24) | this.f14057z) * 1000;
        this.f14048q.m20188d(3);
        this.f14052u = 4;
        return true;
    }

    /* renamed from: e */
    private boolean m23119e(ExtractorInput fVar) throws IOException, InterruptedException {
        boolean z = true;
        if (this.f14055x == 8 && this.f14044B != null) {
            m23123a();
            this.f14044B.m23124b(m23118f(fVar), this.f14053v + this.f14057z);
        } else if (this.f14055x == 9 && this.f14045C != null) {
            m23123a();
            this.f14045C.m23124b(m23118f(fVar), this.f14053v + this.f14057z);
        } else if (this.f14055x != 18 || this.f14043A) {
            fVar.mo23132b(this.f14056y);
            z = false;
        } else {
            this.f14050s.m23124b(m23118f(fVar), this.f14057z);
            long b = this.f14050s.m23116b();
            if (b != C2061C.f13111b) {
                this.f14051t.mo21612a(new SeekMap.C2159b(b));
                this.f14043A = true;
            }
        }
        this.f14054w = 4;
        this.f14052u = 2;
        return z;
    }

    /* renamed from: f */
    private ParsableByteArray m23118f(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f14056y > this.f14049r.m20187e()) {
            ParsableByteArray qVar = this.f14049r;
            qVar.m20195a(new byte[Math.max(qVar.m20187e() * 2, this.f14056y)], 0);
        } else {
            this.f14049r.m20190c(0);
        }
        this.f14049r.m20192b(this.f14056y);
        fVar.mo23130b(this.f14049r.f18482a, 0, this.f14056y);
        return this.f14049r;
    }

    /* renamed from: a */
    private void m23123a() {
        if (!this.f14043A) {
            this.f14051t.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
            this.f14043A = true;
        }
        if (this.f14053v == C2061C.f13111b) {
            this.f14053v = this.f14050s.m23116b() == C2061C.f13111b ? -this.f14057z : 0L;
        }
    }
}
