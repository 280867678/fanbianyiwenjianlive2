package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.C2061C;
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
    private static final int f13917a = 0;

    /* renamed from: b */
    private static final int f13918b = 1;

    /* renamed from: c */
    private static final int f13919c = 2;

    /* renamed from: d */
    private static final int f13920d = 3;

    /* renamed from: e */
    private final OggPacket f13921e = new OggPacket();

    /* renamed from: f */
    private TrackOutput f13922f;

    /* renamed from: g */
    private ExtractorOutput f13923g;

    /* renamed from: h */
    private OggSeeker f13924h;

    /* renamed from: i */
    private long f13925i;

    /* renamed from: j */
    private long f13926j;

    /* renamed from: k */
    private long f13927k;

    /* renamed from: l */
    private int f13928l;

    /* renamed from: m */
    private int f13929m;

    /* renamed from: n */
    private C2147a f13930n;

    /* renamed from: o */
    private long f13931o;

    /* renamed from: p */
    private boolean f13932p;

    /* renamed from: q */
    private boolean f13933q;

    /* renamed from: a */
    protected abstract boolean mo23176a(ParsableByteArray qVar, long j, C2147a aVar) throws IOException, InterruptedException;

    /* renamed from: b */
    protected abstract long mo23174b(ParsableByteArray qVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.h$a */
    /* loaded from: classes.dex */
    public static class C2147a {

        /* renamed from: a */
        Format f13934a;

        /* renamed from: b */
        OggSeeker f13935b;

        C2147a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m23194a(ExtractorOutput gVar, TrackOutput oVar) {
        this.f13923g = gVar;
        this.f13922f = oVar;
        mo23175a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo23175a(boolean z) {
        if (z) {
            this.f13930n = new C2147a();
            this.f13926j = 0L;
            this.f13928l = 0;
        } else {
            this.f13928l = 1;
        }
        this.f13925i = -1L;
        this.f13927k = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m23197a(long j, long j2) {
        this.f13921e.m23209a();
        if (j == 0) {
            mo23175a(!this.f13932p);
        } else if (this.f13928l != 0) {
            this.f13925i = this.f13924h.mo23191a(j2);
            this.f13928l = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m23195a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        switch (this.f13928l) {
            case 0:
                return m23196a(fVar);
            case 1:
                fVar.mo23132b((int) this.f13926j);
                this.f13928l = 2;
                return 0;
            case 2:
                return m23192b(fVar, lVar);
            default:
                throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private int m23196a(ExtractorInput fVar) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            if (!this.f13921e.m23207a(fVar)) {
                this.f13928l = 3;
                return -1;
            }
            this.f13931o = fVar.mo23128c() - this.f13926j;
            z = mo23176a(this.f13921e.m23205c(), this.f13926j, this.f13930n);
            if (z) {
                this.f13926j = fVar.mo23128c();
            }
        }
        this.f13929m = this.f13930n.f13934a.f13201v;
        if (!this.f13933q) {
            this.f13922f.mo21383a(this.f13930n.f13934a);
            this.f13933q = true;
        }
        if (this.f13930n.f13935b != null) {
            this.f13924h = this.f13930n.f13935b;
        } else if (fVar.mo23125d() == -1) {
            this.f13924h = new C2148b();
        } else {
            OggPageHeader b = this.f13921e.m23206b();
            this.f13924h = new DefaultOggSeeker(this.f13926j, fVar.mo23125d(), this, b.f13908l + b.f13909m, b.f13903g);
        }
        this.f13930n = null;
        this.f13928l = 2;
        this.f13921e.m23204d();
        return 0;
    }

    /* renamed from: b */
    private int m23192b(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        long a = this.f13924h.mo23190a(fVar);
        if (a >= 0) {
            lVar.f14101a = a;
            return 1;
        }
        if (a < -1) {
            mo23173c(-(a + 2));
        }
        if (!this.f13932p) {
            this.f13923g.mo21612a(this.f13924h.mo23189c());
            this.f13932p = true;
        }
        if (this.f13931o > 0 || this.f13921e.m23207a(fVar)) {
            this.f13931o = 0L;
            ParsableByteArray c = this.f13921e.m23205c();
            long b = mo23174b(c);
            if (b >= 0) {
                long j = this.f13927k;
                if (j + b >= this.f13925i) {
                    long a2 = m23198a(j);
                    this.f13922f.mo21376a(c, c.m20191c());
                    this.f13922f.mo21387a(a2, 1, c.m20191c(), 0, null);
                    this.f13925i = -1L;
                }
            }
            this.f13927k += b;
            return 0;
        }
        this.f13928l = 3;
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public long m23198a(long j) {
        return (j * 1000000) / this.f13929m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public long m23193b(long j) {
        return (this.f13929m * j) / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo23173c(long j) {
        this.f13927k = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StreamReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.h$b */
    /* loaded from: classes.dex */
    public static final class C2148b implements OggSeeker {
        @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
        /* renamed from: a */
        public long mo23191a(long j) {
            return 0L;
        }

        @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
        /* renamed from: a */
        public long mo23190a(ExtractorInput fVar) throws IOException, InterruptedException {
            return -1L;
        }

        private C2148b() {
        }

        @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
        /* renamed from: c */
        public SeekMap mo23189c() {
            return new SeekMap.C2159b(C2061C.f13111b);
        }
    }
}
