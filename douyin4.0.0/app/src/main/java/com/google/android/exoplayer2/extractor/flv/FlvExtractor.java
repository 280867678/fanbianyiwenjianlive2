package com.google.android.exoplayer2.extractor.flv;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.flv.b */
/* loaded from: classes.dex */
public final class FlvExtractor implements Extractor {

    /* renamed from: e */
    private static final int f16059e = 1;

    /* renamed from: f */
    private static final int f16060f = 2;

    /* renamed from: g */
    private static final int f16061g = 3;

    /* renamed from: h */
    private static final int f16062h = 4;

    /* renamed from: i */
    private static final int f16063i = 9;

    /* renamed from: j */
    private static final int f16064j = 11;

    /* renamed from: k */
    private static final int f16065k = 8;

    /* renamed from: l */
    private static final int f16066l = 9;

    /* renamed from: m */
    private static final int f16067m = 18;

    /* renamed from: A */
    private boolean f16069A;

    /* renamed from: B */
    private AudioTagPayloadReader f16070B;

    /* renamed from: C */
    private VideoTagPayloadReader f16071C;

    /* renamed from: t */
    private ExtractorOutput f16077t;

    /* renamed from: w */
    private int f16080w;

    /* renamed from: x */
    private int f16081x;

    /* renamed from: y */
    private int f16082y;

    /* renamed from: z */
    private long f16083z;

    /* renamed from: d */
    public static final ExtractorsFactory f16058d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.flv.b.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new FlvExtractor()};
        }
    };

    /* renamed from: n */
    private static final int f16068n = C2855ab.m22906h("FLV");

    /* renamed from: o */
    private final ParsableByteArray f16072o = new ParsableByteArray(4);

    /* renamed from: p */
    private final ParsableByteArray f16073p = new ParsableByteArray(9);

    /* renamed from: q */
    private final ParsableByteArray f16074q = new ParsableByteArray(11);

    /* renamed from: r */
    private final ParsableByteArray f16075r = new ParsableByteArray();

    /* renamed from: s */
    private final ScriptTagPayloadReader f16076s = new ScriptTagPayloadReader();

    /* renamed from: u */
    private int f16078u = 1;

    /* renamed from: v */
    private long f16079v = C2423C.f15137b;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo25711c(this.f16072o.f20508a, 0, 3);
        this.f16072o.m22775c(0);
        if (this.f16072o.m22762m() != f16068n) {
            return false;
        }
        fVar.mo25711c(this.f16072o.f20508a, 0, 2);
        this.f16072o.m22775c(0);
        if ((this.f16072o.m22766i() & ItemTouchHelper.AbstractC1034a.f7994b) != 0) {
            return false;
        }
        fVar.mo25711c(this.f16072o.f20508a, 0, 4);
        this.f16072o.m22775c(0);
        int s = this.f16072o.m22756s();
        fVar.mo25724a();
        fVar.mo25712c(s);
        fVar.mo25711c(this.f16072o.f20508a, 0, 4);
        this.f16072o.m22775c(0);
        return this.f16072o.m22756s() == 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16077t = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16078u = 1;
        this.f16079v = C2423C.f15137b;
        this.f16080w = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        while (true) {
            switch (this.f16078u) {
                case 1:
                    if (m25707b(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 2:
                    m25706c(fVar);
                    break;
                case 3:
                    if (m25705d(fVar)) {
                        break;
                    } else {
                        return -1;
                    }
                case 4:
                    if (!m25704e(fVar)) {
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
    private boolean m25707b(ExtractorInput fVar) throws IOException, InterruptedException {
        boolean z = false;
        if (!fVar.mo25719a(this.f16073p.f20508a, 0, 9, true)) {
            return false;
        }
        this.f16073p.m22775c(0);
        this.f16073p.m22773d(4);
        int h = this.f16073p.m22767h();
        boolean z2 = (h & 4) != 0;
        if ((h & 1) != 0) {
            z = true;
        }
        if (z2 && this.f16070B == null) {
            this.f16070B = new AudioTagPayloadReader(this.f16077t.mo24200a(8, 1));
        }
        if (z && this.f16071C == null) {
            this.f16071C = new VideoTagPayloadReader(this.f16077t.mo24200a(9, 2));
        }
        this.f16077t.mo24202a();
        this.f16080w = (this.f16073p.m22756s() - 9) + 4;
        this.f16078u = 2;
        return true;
    }

    /* renamed from: c */
    private void m25706c(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo25717b(this.f16080w);
        this.f16080w = 0;
        this.f16078u = 3;
    }

    /* renamed from: d */
    private boolean m25705d(ExtractorInput fVar) throws IOException, InterruptedException {
        if (!fVar.mo25719a(this.f16074q.f20508a, 0, 11, true)) {
            return false;
        }
        this.f16074q.m22775c(0);
        this.f16081x = this.f16074q.m22767h();
        this.f16082y = this.f16074q.m22762m();
        this.f16083z = this.f16074q.m22762m();
        this.f16083z = ((this.f16074q.m22767h() << 24) | this.f16083z) * 1000;
        this.f16074q.m22773d(3);
        this.f16078u = 4;
        return true;
    }

    /* renamed from: e */
    private boolean m25704e(ExtractorInput fVar) throws IOException, InterruptedException {
        boolean z = true;
        if (this.f16081x == 8 && this.f16070B != null) {
            m25708a();
            this.f16070B.m25709b(m25703f(fVar), this.f16079v + this.f16083z);
        } else if (this.f16081x == 9 && this.f16071C != null) {
            m25708a();
            this.f16071C.m25709b(m25703f(fVar), this.f16079v + this.f16083z);
        } else if (this.f16081x != 18 || this.f16069A) {
            fVar.mo25717b(this.f16082y);
            z = false;
        } else {
            this.f16076s.m25709b(m25703f(fVar), this.f16083z);
            long b = this.f16076s.m25701b();
            if (b != C2423C.f15137b) {
                this.f16077t.mo24197a(new SeekMap.C2521b(b));
                this.f16069A = true;
            }
        }
        this.f16080w = 4;
        this.f16078u = 2;
        return z;
    }

    /* renamed from: f */
    private ParsableByteArray m25703f(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f16082y > this.f16075r.m22772e()) {
            ParsableByteArray qVar = this.f16075r;
            qVar.m22780a(new byte[Math.max(qVar.m22772e() * 2, this.f16082y)], 0);
        } else {
            this.f16075r.m22775c(0);
        }
        this.f16075r.m22777b(this.f16082y);
        fVar.mo25715b(this.f16075r.f20508a, 0, this.f16082y);
        return this.f16075r;
    }

    /* renamed from: a */
    private void m25708a() {
        if (!this.f16069A) {
            this.f16077t.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
            this.f16069A = true;
        }
        if (this.f16079v == C2423C.f15137b) {
            this.f16079v = this.f16076s.m25701b() == C2423C.f15137b ? -this.f16083z : 0L;
        }
    }
}
