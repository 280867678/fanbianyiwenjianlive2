package tencent.p370l5;

import com.umeng.commonsdk.proguard.UMSysLocationCache;
import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.l5.b */
/* loaded from: classes.dex */
public final class DefaultOggSeeker implements OggSeeker {

    /* renamed from: a */
    public final OggPageHeader f13077a;

    /* renamed from: b */
    public final long f13078b;

    /* renamed from: c */
    public final long f13079c;

    /* renamed from: d */
    public final StreamReader f13080d;

    /* renamed from: e */
    public int f13081e;

    /* renamed from: f */
    public long f13082f;

    /* renamed from: g */
    public long f13083g;

    /* renamed from: h */
    public long f13084h;

    /* renamed from: i */
    public long f13085i;

    /* renamed from: j */
    public long f13086j;

    /* renamed from: k */
    public long f13087k;

    /* renamed from: l */
    public long f13088l;

    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: tencent.l5.b$b */
    /* loaded from: classes.dex */
    public final class C3035b implements SeekMap {
        public C3035b(C3034a aVar) {
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: f */
        public boolean mo6414f() {
            return true;
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: g */
        public SeekMap.C1490a mo6413g(long j) {
            DefaultOggSeeker bVar = DefaultOggSeeker.this;
            long j2 = bVar.f13078b;
            long j3 = bVar.f13079c;
            return new SeekMap.C1490a(new SeekPoint(j, C6958m0.m619j(((((j3 - j2) * ((bVar.f13080d.f13121i * j) / 1000000)) / bVar.f13082f) + j2) - UMSysLocationCache.f4302d, j2, j3 - 1)));
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: i */
        public long mo6412i() {
            DefaultOggSeeker bVar = DefaultOggSeeker.this;
            return (bVar.f13082f * 1000000) / bVar.f13080d.f13121i;
        }
    }

    public DefaultOggSeeker(StreamReader iVar, long j, long j2, long j3, long j4, boolean z) {
        C5817h0.m2460f(j >= 0 && j2 > j);
        this.f13080d = iVar;
        this.f13078b = j;
        this.f13079c = j2;
        if (j3 == j2 - j || z) {
            this.f13082f = j4;
            this.f13081e = 4;
        } else {
            this.f13081e = 0;
        }
        this.f13077a = new OggPageHeader();
    }

    @Override // tencent.p370l5.OggSeeker
    /* renamed from: a */
    public SeekMap mo7240a() {
        if (this.f13082f != 0) {
            return new C3035b(null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    @Override // tencent.p370l5.OggSeeker
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo7239b(tencent.p120d5.ExtractorInput r24) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p370l5.DefaultOggSeeker.mo7239b(tencent.d5.h):long");
    }

    @Override // tencent.p370l5.OggSeeker
    /* renamed from: c */
    public void mo7238c(long j) {
        this.f13084h = C6958m0.m619j(j, 0L, this.f13082f - 1);
        this.f13081e = 2;
        this.f13085i = this.f13078b;
        this.f13086j = this.f13079c;
        this.f13087k = 0L;
        this.f13088l = this.f13082f;
    }
}
