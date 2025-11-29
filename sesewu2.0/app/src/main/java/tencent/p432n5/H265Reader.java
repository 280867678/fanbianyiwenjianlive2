package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.s */
/* loaded from: classes.dex */
public final class H265Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final SeiReader f14566a;

    /* renamed from: b */
    public String f14567b;

    /* renamed from: c */
    public TrackOutput f14568c;

    /* renamed from: d */
    public C3407a f14569d;

    /* renamed from: e */
    public boolean f14570e;

    /* renamed from: l */
    public long f14577l;

    /* renamed from: m */
    public long f14578m;

    /* renamed from: f */
    public final boolean[] f14571f = new boolean[3];

    /* renamed from: g */
    public final NalUnitTargetBuffer f14572g = new NalUnitTargetBuffer(32, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: h */
    public final NalUnitTargetBuffer f14573h = new NalUnitTargetBuffer(33, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: i */
    public final NalUnitTargetBuffer f14574i = new NalUnitTargetBuffer(34, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: j */
    public final NalUnitTargetBuffer f14575j = new NalUnitTargetBuffer(39, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: k */
    public final NalUnitTargetBuffer f14576k = new NalUnitTargetBuffer(40, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: n */
    public final ParsableByteArray f14579n = new ParsableByteArray();

    /* compiled from: H265Reader.java */
    /* renamed from: tencent.n5.s$a */
    /* loaded from: classes.dex */
    public static final class C3407a {

        /* renamed from: a */
        public final TrackOutput f14580a;

        /* renamed from: b */
        public long f14581b;

        /* renamed from: c */
        public boolean f14582c;

        /* renamed from: d */
        public int f14583d;

        /* renamed from: e */
        public long f14584e;

        /* renamed from: f */
        public boolean f14585f;

        /* renamed from: g */
        public boolean f14586g;

        /* renamed from: h */
        public boolean f14587h;

        /* renamed from: i */
        public boolean f14588i;

        /* renamed from: j */
        public boolean f14589j;

        /* renamed from: k */
        public long f14590k;

        /* renamed from: l */
        public long f14591l;

        /* renamed from: m */
        public boolean f14592m;

        public C3407a(TrackOutput tVar) {
            this.f14580a = tVar;
        }

        /* renamed from: a */
        public final void m6849a(int i) {
            boolean z = this.f14592m;
            this.f14580a.mo298c(this.f14591l, z ? 1 : 0, (int) (this.f14581b - this.f14590k), i, null);
        }
    }

    public H265Reader(SeiReader e0Var) {
        this.f14566a = e0Var;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14577l = 0L;
        NalUnitUtil.m564a(this.f14571f);
        this.f14572g.m6839c();
        this.f14573h.m6839c();
        this.f14574i.m6839c();
        this.f14575j.m6839c();
        this.f14576k.m6839c();
        C3407a aVar = this.f14569d;
        if (aVar != null) {
            aVar.f14585f = false;
            aVar.f14586g = false;
            aVar.f14587h = false;
            aVar.f14588i = false;
            aVar.f14589j = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: b */
    public final void m6850b(byte[] bArr, int i, int i2) {
        C3407a aVar = this.f14569d;
        if (aVar.f14585f) {
            int i3 = aVar.f14583d;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                aVar.f14586g = (bArr[i4] & 128) != 0;
                aVar.f14585f = false;
            } else {
                aVar.f14583d = (i2 - i) + i3;
            }
        }
        if (!this.f14570e) {
            this.f14572g.m6841a(bArr, i, i2);
            this.f14573h.m6841a(bArr, i, i2);
            this.f14574i.m6841a(bArr, i, i2);
        }
        this.f14575j.m6841a(bArr, i, i2);
        this.f14576k.m6841a(bArr, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0400 A[SYNTHETIC] */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r28) {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.H265Reader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14578m = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14567b = dVar.m6869b();
        TrackOutput q = iVar.mo328q(dVar.m6868c(), 2);
        this.f14568c = q;
        this.f14569d = new C3407a(q);
        this.f14566a.m6872a(iVar, dVar);
    }
}
