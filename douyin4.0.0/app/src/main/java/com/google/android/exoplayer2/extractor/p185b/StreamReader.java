package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.b.h */
/* loaded from: classes.dex */
public abstract class StreamReader {

    /* renamed from: a */
    private static final int f15943a = 0;

    /* renamed from: b */
    private static final int f15944b = 1;

    /* renamed from: c */
    private static final int f15945c = 2;

    /* renamed from: d */
    private static final int f15946d = 3;

    /* renamed from: e */
    private final OggPacket f15947e = new OggPacket();

    /* renamed from: f */
    private TrackOutput f15948f;

    /* renamed from: g */
    private ExtractorOutput f15949g;

    /* renamed from: h */
    private OggSeeker f15950h;

    /* renamed from: i */
    private long f15951i;

    /* renamed from: j */
    private long f15952j;

    /* renamed from: k */
    private long f15953k;

    /* renamed from: l */
    private int f15954l;

    /* renamed from: m */
    private int f15955m;

    /* renamed from: n */
    private C2509a f15956n;

    /* renamed from: o */
    private long f15957o;

    /* renamed from: p */
    private boolean f15958p;

    /* renamed from: q */
    private boolean f15959q;

    /* renamed from: a */
    protected abstract boolean mo25761a(ParsableByteArray qVar, long j, C2509a aVar) throws IOException, InterruptedException;

    /* renamed from: b */
    protected abstract long mo25759b(ParsableByteArray qVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.h$a */
    /* loaded from: classes.dex */
    public static class C2509a {

        /* renamed from: a */
        Format f15960a;

        /* renamed from: b */
        OggSeeker f15961b;

        C2509a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25779a(ExtractorOutput gVar, TrackOutput oVar) {
        this.f15949g = gVar;
        this.f15948f = oVar;
        mo25760a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo25760a(boolean z) {
        if (z) {
            this.f15956n = new C2509a();
            this.f15952j = 0L;
            this.f15954l = 0;
        } else {
            this.f15954l = 1;
        }
        this.f15951i = -1L;
        this.f15953k = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m25782a(long j, long j2) {
        this.f15947e.m25794a();
        if (j == 0) {
            mo25760a(!this.f15958p);
        } else if (this.f15954l != 0) {
            this.f15951i = this.f15950h.mo25776a(j2);
            this.f15954l = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m25780a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        switch (this.f15954l) {
            case 0:
                return m25781a(fVar);
            case 1:
                fVar.mo25717b((int) this.f15952j);
                this.f15954l = 2;
                return 0;
            case 2:
                return m25777b(fVar, lVar);
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private int m25781a(ExtractorInput fVar) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            if (!this.f15947e.m25792a(fVar)) {
                this.f15954l = 3;
                return -1;
            }
            this.f15957o = fVar.mo25713c() - this.f15952j;
            z = mo25761a(this.f15947e.m25790c(), this.f15952j, this.f15956n);
            if (z) {
                this.f15952j = fVar.mo25713c();
            }
        }
        this.f15955m = this.f15956n.f15960a.f15227v;
        if (!this.f15959q) {
            this.f15948f.mo23968a(this.f15956n.f15960a);
            this.f15959q = true;
        }
        if (this.f15956n.f15961b != null) {
            this.f15950h = this.f15956n.f15961b;
        } else if (fVar.mo25710d() == -1) {
            this.f15950h = new C2510b();
        } else {
            OggPageHeader b = this.f15947e.m25791b();
            this.f15950h = new DefaultOggSeeker(this.f15952j, fVar.mo25710d(), this, b.f15934l + b.f15935m, b.f15929g);
        }
        this.f15956n = null;
        this.f15954l = 2;
        this.f15947e.m25789d();
        return 0;
    }

    /* renamed from: b */
    private int m25777b(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        long a = this.f15950h.mo25775a(fVar);
        if (a >= 0) {
            lVar.f16127a = a;
            return 1;
        }
        if (a < -1) {
            mo25758c(-(a + 2));
        }
        if (!this.f15958p) {
            this.f15949g.mo24197a(this.f15950h.mo25774c());
            this.f15958p = true;
        }
        if (this.f15957o > 0 || this.f15947e.m25792a(fVar)) {
            this.f15957o = 0L;
            ParsableByteArray c = this.f15947e.m25790c();
            long b = mo25759b(c);
            if (b >= 0) {
                long j = this.f15953k;
                if (j + b >= this.f15951i) {
                    long a2 = m25783a(j);
                    this.f15948f.mo23961a(c, c.m22776c());
                    this.f15948f.mo23972a(a2, 1, c.m22776c(), 0, null);
                    this.f15951i = -1L;
                }
            }
            this.f15953k += b;
            return 0;
        }
        this.f15954l = 3;
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public long m25783a(long j) {
        return (j * 1000000) / this.f15955m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public long m25778b(long j) {
        return (this.f15955m * j) / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo25758c(long j) {
        this.f15953k = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StreamReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.h$b */
    /* loaded from: classes.dex */
    public static final class C2510b implements OggSeeker {
        @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
        /* renamed from: a */
        public long mo25776a(long j) {
            return 0L;
        }

        @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
        /* renamed from: a */
        public long mo25775a(ExtractorInput fVar) throws IOException, InterruptedException {
            return -1L;
        }

        private C2510b() {
        }

        @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
        /* renamed from: c */
        public SeekMap mo25774c() {
            return new SeekMap.C2521b(C2423C.f15137b);
        }
    }
}
