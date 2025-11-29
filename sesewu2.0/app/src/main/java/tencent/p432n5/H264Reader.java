package tencent.p432n5;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.ParsableNalUnitBitArray;

/* renamed from: tencent.n5.r */
/* loaded from: classes.dex */
public final class H264Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final SeiReader f14517a;

    /* renamed from: b */
    public final boolean f14518b;

    /* renamed from: c */
    public final boolean f14519c;

    /* renamed from: g */
    public long f14523g;

    /* renamed from: i */
    public String f14525i;

    /* renamed from: j */
    public TrackOutput f14526j;

    /* renamed from: k */
    public C3405b f14527k;

    /* renamed from: l */
    public boolean f14528l;

    /* renamed from: m */
    public long f14529m;

    /* renamed from: n */
    public boolean f14530n;

    /* renamed from: h */
    public final boolean[] f14524h = new boolean[3];

    /* renamed from: d */
    public final NalUnitTargetBuffer f14520d = new NalUnitTargetBuffer(7, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: e */
    public final NalUnitTargetBuffer f14521e = new NalUnitTargetBuffer(8, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: f */
    public final NalUnitTargetBuffer f14522f = new NalUnitTargetBuffer(6, RecyclerView.AbstractC0155d0.FLAG_IGNORE);

    /* renamed from: o */
    public final ParsableByteArray f14531o = new ParsableByteArray();

    /* compiled from: H264Reader.java */
    /* renamed from: tencent.n5.r$b */
    /* loaded from: classes.dex */
    public static final class C3405b {

        /* renamed from: a */
        public final TrackOutput f14532a;

        /* renamed from: b */
        public final boolean f14533b;

        /* renamed from: c */
        public final boolean f14534c;

        /* renamed from: f */
        public final ParsableNalUnitBitArray f14537f;

        /* renamed from: g */
        public byte[] f14538g;

        /* renamed from: h */
        public int f14539h;

        /* renamed from: i */
        public int f14540i;

        /* renamed from: j */
        public long f14541j;

        /* renamed from: l */
        public long f14543l;

        /* renamed from: p */
        public long f14547p;

        /* renamed from: q */
        public long f14548q;

        /* renamed from: r */
        public boolean f14549r;

        /* renamed from: d */
        public final SparseArray<NalUnitUtil.C6970b> f14535d = new SparseArray<>();

        /* renamed from: e */
        public final SparseArray<NalUnitUtil.C6969a> f14536e = new SparseArray<>();

        /* renamed from: m */
        public C3406a f14544m = new C3406a(null);

        /* renamed from: n */
        public C3406a f14545n = new C3406a(null);

        /* renamed from: k */
        public boolean f14542k = false;

        /* renamed from: o */
        public boolean f14546o = false;

        /* compiled from: H264Reader.java */
        /* renamed from: tencent.n5.r$b$a */
        /* loaded from: classes.dex */
        public static final class C3406a {

            /* renamed from: a */
            public boolean f14550a;

            /* renamed from: b */
            public boolean f14551b;

            /* renamed from: c */
            public NalUnitUtil.C6970b f14552c;

            /* renamed from: d */
            public int f14553d;

            /* renamed from: e */
            public int f14554e;

            /* renamed from: f */
            public int f14555f;

            /* renamed from: g */
            public int f14556g;

            /* renamed from: h */
            public boolean f14557h;

            /* renamed from: i */
            public boolean f14558i;

            /* renamed from: j */
            public boolean f14559j;

            /* renamed from: k */
            public boolean f14560k;

            /* renamed from: l */
            public int f14561l;

            /* renamed from: m */
            public int f14562m;

            /* renamed from: n */
            public int f14563n;

            /* renamed from: o */
            public int f14564o;

            /* renamed from: p */
            public int f14565p;

            public C3406a(C3404a aVar) {
            }
        }

        public C3405b(TrackOutput tVar, boolean z, boolean z2) {
            this.f14532a = tVar;
            this.f14533b = z;
            this.f14534c = z2;
            byte[] bArr = new byte[RecyclerView.AbstractC0155d0.FLAG_IGNORE];
            this.f14538g = bArr;
            this.f14537f = new ParsableNalUnitBitArray(bArr, 0, 0);
            C3406a aVar = this.f14545n;
            aVar.f14551b = false;
            aVar.f14550a = false;
        }
    }

    public H264Reader(SeiReader e0Var, boolean z, boolean z2) {
        this.f14517a = e0Var;
        this.f14518b = z;
        this.f14519c = z2;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14523g = 0L;
        this.f14530n = false;
        NalUnitUtil.m564a(this.f14524h);
        this.f14520d.m6839c();
        this.f14521e.m6839c();
        this.f14522f.m6839c();
        C3405b bVar = this.f14527k;
        if (bVar != null) {
            bVar.f14542k = false;
            bVar.f14546o = false;
            C3405b.C3406a aVar = bVar.f14545n;
            aVar.f14551b = false;
            aVar.f14550a = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull({"sampleReader"})
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6851b(byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.H264Reader.m6851b(byte[], int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x027a, code lost:
        if (r6 != 1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01ac, code lost:
        if (r7.f14559j == r10.f14559j) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b6, code lost:
        if (r14 != 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ca, code lost:
        if (r7.f14563n == r10.f14563n) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01dd, code lost:
        if (r7.f14565p == r10.f14565p) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01eb, code lost:
        if (r7.f14561l == r10.f14561l) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01f1, code lost:
        if (r7 == false) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x029a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0241 A[ADDED_TO_REGION] */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r26) {
        /*
            Method dump skipped, instructions count: 673
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.H264Reader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14529m = j;
        this.f14530n |= (i & 2) != 0;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14525i = dVar.m6869b();
        TrackOutput q = iVar.mo328q(dVar.m6868c(), 2);
        this.f14526j = q;
        this.f14527k = new C3405b(q, this.f14518b, this.f14519c);
        this.f14517a.m6872a(iVar, dVar);
    }
}
