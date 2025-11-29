package com.google.android.exoplayer2.extractor.p188ts;

import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.p */
/* loaded from: classes.dex */
public final class PsExtractor implements Extractor {

    /* renamed from: d */
    public static final ExtractorsFactory f17124d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.p.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new PsExtractor()};
        }
    };

    /* renamed from: e */
    public static final int f17125e = 189;

    /* renamed from: f */
    public static final int f17126f = 192;

    /* renamed from: g */
    public static final int f17127g = 224;

    /* renamed from: h */
    public static final int f17128h = 224;

    /* renamed from: i */
    public static final int f17129i = 240;

    /* renamed from: j */
    private static final int f17130j = 442;

    /* renamed from: k */
    private static final int f17131k = 443;

    /* renamed from: l */
    private static final int f17132l = 1;

    /* renamed from: m */
    private static final int f17133m = 441;

    /* renamed from: n */
    private static final int f17134n = 256;

    /* renamed from: o */
    private static final long f17135o = 1048576;

    /* renamed from: p */
    private static final long f17136p = 8192;

    /* renamed from: q */
    private final TimestampAdjuster f17137q;

    /* renamed from: r */
    private final SparseArray<C2559a> f17138r;

    /* renamed from: s */
    private final ParsableByteArray f17139s;

    /* renamed from: t */
    private boolean f17140t;

    /* renamed from: u */
    private boolean f17141u;

    /* renamed from: v */
    private boolean f17142v;

    /* renamed from: w */
    private long f17143w;

    /* renamed from: x */
    private ExtractorOutput f17144x;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    public PsExtractor(TimestampAdjuster yVar) {
        this.f17137q = yVar;
        this.f17139s = new ParsableByteArray(4096);
        this.f17138r = new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        fVar.mo25711c(bArr, 0, 14);
        if (f17130j != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        fVar.mo25712c(bArr[13] & 7);
        fVar.mo25711c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f17144x = gVar;
        gVar.mo24197a(new SeekMap.C2521b(C2423C.f15137b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f17137q.m22701d();
        for (int i = 0; i < this.f17138r.size(); i++) {
            this.f17138r.valueAt(i).m25387a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (!fVar.mo25714b(this.f17139s.f20508a, 0, 4, true)) {
            return -1;
        }
        this.f17139s.m22775c(0);
        int s = this.f17139s.m22756s();
        if (s == f17133m) {
            return -1;
        }
        if (s == f17130j) {
            fVar.mo25711c(this.f17139s.f20508a, 0, 10);
            this.f17139s.m22775c(9);
            fVar.mo25717b((this.f17139s.m22767h() & 7) + 14);
            return 0;
        } else if (s == f17131k) {
            fVar.mo25711c(this.f17139s.f20508a, 0, 2);
            this.f17139s.m22775c(0);
            fVar.mo25717b(this.f17139s.m22766i() + 6);
            return 0;
        } else if (((s & InputDeviceCompat.f5520u) >> 8) != 1) {
            fVar.mo25717b(1);
            return 0;
        } else {
            int i = s & 255;
            C2559a aVar = this.f17138r.get(i);
            if (!this.f17140t) {
                if (aVar == null) {
                    ElementaryStreamReader gVar = null;
                    if (i == 189) {
                        gVar = new Ac3Reader();
                        this.f17141u = true;
                        this.f17143w = fVar.mo25713c();
                    } else if ((i & 224) == 192) {
                        gVar = new MpegAudioReader();
                        this.f17141u = true;
                        this.f17143w = fVar.mo25713c();
                    } else if ((i & f17129i) == 224) {
                        gVar = new H262Reader();
                        this.f17142v = true;
                        this.f17143w = fVar.mo25713c();
                    }
                    if (gVar != null) {
                        gVar.mo25403a(this.f17144x, new TsPayloadReader.C2563d(i, 256));
                        aVar = new C2559a(gVar, this.f17137q);
                        this.f17138r.put(i, aVar);
                    }
                }
                if (fVar.mo25713c() > ((!this.f17141u || !this.f17142v) ? 1048576L : this.f17143w + 8192)) {
                    this.f17140t = true;
                    this.f17144x.mo24202a();
                }
            }
            fVar.mo25711c(this.f17139s.f20508a, 0, 2);
            this.f17139s.m22775c(0);
            int i2 = this.f17139s.m22766i() + 6;
            if (aVar == null) {
                fVar.mo25717b(i2);
            } else {
                this.f17139s.m22784a(i2);
                fVar.mo25715b(this.f17139s.f20508a, 0, i2);
                this.f17139s.m22775c(6);
                aVar.m25386a(this.f17139s);
                ParsableByteArray qVar = this.f17139s;
                qVar.m22777b(qVar.m22772e());
            }
            return 0;
        }
    }

    /* compiled from: PsExtractor.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.p$a */
    /* loaded from: classes.dex */
    private static final class C2559a {

        /* renamed from: a */
        private static final int f17145a = 64;

        /* renamed from: b */
        private final ElementaryStreamReader f17146b;

        /* renamed from: c */
        private final TimestampAdjuster f17147c;

        /* renamed from: d */
        private final ParsableBitArray f17148d = new ParsableBitArray(new byte[64]);

        /* renamed from: e */
        private boolean f17149e;

        /* renamed from: f */
        private boolean f17150f;

        /* renamed from: g */
        private boolean f17151g;

        /* renamed from: h */
        private int f17152h;

        /* renamed from: i */
        private long f17153i;

        public C2559a(ElementaryStreamReader gVar, TimestampAdjuster yVar) {
            this.f17146b = gVar;
            this.f17147c = yVar;
        }

        /* renamed from: a */
        public void m25387a() {
            this.f17151g = false;
            this.f17146b.mo25405a();
        }

        /* renamed from: a */
        public void m25386a(ParsableByteArray qVar) throws ParserException {
            qVar.m22779a(this.f17148d.f20504a, 0, 3);
            this.f17148d.m22807a(0);
            m25385b();
            qVar.m22779a(this.f17148d.f20504a, 0, this.f17152h);
            this.f17148d.m22807a(0);
            m25384c();
            this.f17146b.mo25404a(this.f17153i, true);
            this.f17146b.mo25402a(qVar);
            this.f17146b.mo25401b();
        }

        /* renamed from: b */
        private void m25385b() {
            this.f17148d.m22800b(8);
            this.f17149e = this.f17148d.m22794e();
            this.f17150f = this.f17148d.m22794e();
            this.f17148d.m22800b(6);
            this.f17152h = this.f17148d.m22797c(8);
        }

        /* renamed from: c */
        private void m25384c() {
            this.f17153i = 0L;
            if (this.f17149e) {
                this.f17148d.m22800b(4);
                this.f17148d.m22800b(1);
                this.f17148d.m22800b(1);
                long c = (this.f17148d.m22797c(3) << 30) | (this.f17148d.m22797c(15) << 15) | this.f17148d.m22797c(15);
                this.f17148d.m22800b(1);
                if (!this.f17151g && this.f17150f) {
                    this.f17148d.m22800b(4);
                    this.f17148d.m22800b(1);
                    this.f17148d.m22800b(1);
                    this.f17148d.m22800b(1);
                    this.f17147c.m22704b((this.f17148d.m22797c(3) << 30) | (this.f17148d.m22797c(15) << 15) | this.f17148d.m22797c(15));
                    this.f17151g = true;
                }
                this.f17153i = this.f17147c.m22704b(c);
            }
        }
    }
}
