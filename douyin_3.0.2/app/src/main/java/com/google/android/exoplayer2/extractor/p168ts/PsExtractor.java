package com.google.android.exoplayer2.extractor.p168ts;

import android.util.SparseArray;
import androidx.core.view.InputDeviceCompat;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.ts.p */
/* loaded from: classes.dex */
public final class PsExtractor implements Extractor {

    /* renamed from: d */
    public static final ExtractorsFactory f15098d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.ts.p.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new PsExtractor()};
        }
    };

    /* renamed from: e */
    public static final int f15099e = 189;

    /* renamed from: f */
    public static final int f15100f = 192;

    /* renamed from: g */
    public static final int f15101g = 224;

    /* renamed from: h */
    public static final int f15102h = 224;

    /* renamed from: i */
    public static final int f15103i = 240;

    /* renamed from: j */
    private static final int f15104j = 442;

    /* renamed from: k */
    private static final int f15105k = 443;

    /* renamed from: l */
    private static final int f15106l = 1;

    /* renamed from: m */
    private static final int f15107m = 441;

    /* renamed from: n */
    private static final int f15108n = 256;

    /* renamed from: o */
    private static final long f15109o = 1048576;

    /* renamed from: p */
    private static final long f15110p = 8192;

    /* renamed from: q */
    private final TimestampAdjuster f15111q;

    /* renamed from: r */
    private final SparseArray<C2197a> f15112r;

    /* renamed from: s */
    private final ParsableByteArray f15113s;

    /* renamed from: t */
    private boolean f15114t;

    /* renamed from: u */
    private boolean f15115u;

    /* renamed from: v */
    private boolean f15116v;

    /* renamed from: w */
    private long f15117w;

    /* renamed from: x */
    private ExtractorOutput f15118x;

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public PsExtractor() {
        this(new TimestampAdjuster(0L));
    }

    public PsExtractor(TimestampAdjuster yVar) {
        this.f15111q = yVar;
        this.f15113s = new ParsableByteArray(4096);
        this.f15112r = new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        fVar.mo23126c(bArr, 0, 14);
        if (f15104j != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        fVar.mo23127c(bArr[13] & 7);
        fVar.mo23126c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f15118x = gVar;
        gVar.mo21612a(new SeekMap.C2159b(C2061C.f13111b));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f15111q.m20116d();
        for (int i = 0; i < this.f15112r.size(); i++) {
            this.f15112r.valueAt(i).m22802a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (!fVar.mo23129b(this.f15113s.f18482a, 0, 4, true)) {
            return -1;
        }
        this.f15113s.m20190c(0);
        int s = this.f15113s.m20171s();
        if (s == f15107m) {
            return -1;
        }
        if (s == f15104j) {
            fVar.mo23126c(this.f15113s.f18482a, 0, 10);
            this.f15113s.m20190c(9);
            fVar.mo23132b((this.f15113s.m20182h() & 7) + 14);
            return 0;
        } else if (s == f15105k) {
            fVar.mo23126c(this.f15113s.f18482a, 0, 2);
            this.f15113s.m20190c(0);
            fVar.mo23132b(this.f15113s.m20181i() + 6);
            return 0;
        } else if (((s & InputDeviceCompat.f4092u) >> 8) != 1) {
            fVar.mo23132b(1);
            return 0;
        } else {
            int i = s & 255;
            C2197a aVar = this.f15112r.get(i);
            if (!this.f15114t) {
                if (aVar == null) {
                    ElementaryStreamReader gVar = null;
                    if (i == 189) {
                        gVar = new Ac3Reader();
                        this.f15115u = true;
                        this.f15117w = fVar.mo23128c();
                    } else if ((i & 224) == 192) {
                        gVar = new MpegAudioReader();
                        this.f15115u = true;
                        this.f15117w = fVar.mo23128c();
                    } else if ((i & f15103i) == 224) {
                        gVar = new H262Reader();
                        this.f15116v = true;
                        this.f15117w = fVar.mo23128c();
                    }
                    if (gVar != null) {
                        gVar.mo22818a(this.f15118x, new TsPayloadReader.C2201d(i, 256));
                        aVar = new C2197a(gVar, this.f15111q);
                        this.f15112r.put(i, aVar);
                    }
                }
                if (fVar.mo23128c() > ((!this.f15115u || !this.f15116v) ? 1048576L : this.f15117w + 8192)) {
                    this.f15114t = true;
                    this.f15118x.mo21617a();
                }
            }
            fVar.mo23126c(this.f15113s.f18482a, 0, 2);
            this.f15113s.m20190c(0);
            int i2 = this.f15113s.m20181i() + 6;
            if (aVar == null) {
                fVar.mo23132b(i2);
            } else {
                this.f15113s.m20199a(i2);
                fVar.mo23130b(this.f15113s.f18482a, 0, i2);
                this.f15113s.m20190c(6);
                aVar.m22801a(this.f15113s);
                ParsableByteArray qVar = this.f15113s;
                qVar.m20192b(qVar.m20187e());
            }
            return 0;
        }
    }

    /* compiled from: PsExtractor.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.p$a */
    /* loaded from: classes.dex */
    private static final class C2197a {

        /* renamed from: a */
        private static final int f15119a = 64;

        /* renamed from: b */
        private final ElementaryStreamReader f15120b;

        /* renamed from: c */
        private final TimestampAdjuster f15121c;

        /* renamed from: d */
        private final ParsableBitArray f15122d = new ParsableBitArray(new byte[64]);

        /* renamed from: e */
        private boolean f15123e;

        /* renamed from: f */
        private boolean f15124f;

        /* renamed from: g */
        private boolean f15125g;

        /* renamed from: h */
        private int f15126h;

        /* renamed from: i */
        private long f15127i;

        public C2197a(ElementaryStreamReader gVar, TimestampAdjuster yVar) {
            this.f15120b = gVar;
            this.f15121c = yVar;
        }

        /* renamed from: a */
        public void m22802a() {
            this.f15125g = false;
            this.f15120b.mo22820a();
        }

        /* renamed from: a */
        public void m22801a(ParsableByteArray qVar) throws ParserException {
            qVar.m20194a(this.f15122d.f18478a, 0, 3);
            this.f15122d.m20222a(0);
            m22800b();
            qVar.m20194a(this.f15122d.f18478a, 0, this.f15126h);
            this.f15122d.m20222a(0);
            m22799c();
            this.f15120b.mo22819a(this.f15127i, true);
            this.f15120b.mo22817a(qVar);
            this.f15120b.mo22816b();
        }

        /* renamed from: b */
        private void m22800b() {
            this.f15122d.m20215b(8);
            this.f15123e = this.f15122d.m20209e();
            this.f15124f = this.f15122d.m20209e();
            this.f15122d.m20215b(6);
            this.f15126h = this.f15122d.m20212c(8);
        }

        /* renamed from: c */
        private void m22799c() {
            this.f15127i = 0L;
            if (this.f15123e) {
                this.f15122d.m20215b(4);
                this.f15122d.m20215b(1);
                this.f15122d.m20215b(1);
                long c = (this.f15122d.m20212c(3) << 30) | (this.f15122d.m20212c(15) << 15) | this.f15122d.m20212c(15);
                this.f15122d.m20215b(1);
                if (!this.f15125g && this.f15124f) {
                    this.f15122d.m20215b(4);
                    this.f15122d.m20215b(1);
                    this.f15122d.m20215b(1);
                    this.f15122d.m20215b(1);
                    this.f15121c.m20119b((this.f15122d.m20212c(3) << 30) | (this.f15122d.m20212c(15) << 15) | this.f15122d.m20212c(15));
                    this.f15125g = true;
                }
                this.f15127i = this.f15121c.m20119b(c);
            }
        }
    }
}
