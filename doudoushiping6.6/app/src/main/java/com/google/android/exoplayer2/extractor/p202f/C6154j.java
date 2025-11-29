package com.google.android.exoplayer2.extractor.p202f;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import com.google.android.exoplayer2.util.C6837s;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.f.j */
/* loaded from: classes4.dex */
public final class C6154j implements AbstractC6151h {

    /* renamed from: a */
    private static final int f18582a = 6;

    /* renamed from: b */
    private static final int f18583b = 7;

    /* renamed from: c */
    private static final int f18584c = 8;

    /* renamed from: d */
    private final C6170t f18585d;

    /* renamed from: e */
    private final boolean f18586e;

    /* renamed from: f */
    private final boolean f18587f;

    /* renamed from: j */
    private long f18591j;

    /* renamed from: l */
    private String f18593l;

    /* renamed from: m */
    private AbstractC6234o f18594m;

    /* renamed from: n */
    private C6156a f18595n;

    /* renamed from: o */
    private boolean f18596o;

    /* renamed from: p */
    private long f18597p;

    /* renamed from: k */
    private final boolean[] f18592k = new boolean[3];

    /* renamed from: g */
    private final C6163o f18588g = new C6163o(7, 128);

    /* renamed from: h */
    private final C6163o f18589h = new C6163o(8, 128);

    /* renamed from: i */
    private final C6163o f18590i = new C6163o(6, 128);

    /* renamed from: q */
    private final C6836r f18598q = new C6836r();

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6154j(C6170t tVar, boolean z, boolean z2) {
        this.f18585d = tVar;
        this.f18586e = z;
        this.f18587f = z2;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        C6830o.m47636a(this.f18592k);
        this.f18588g.m50366a();
        this.f18589h.m50366a();
        this.f18590i.m50366a();
        this.f18595n.m50400b();
        this.f18591j = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18593l = dVar.m50324c();
        this.f18594m = gVar.mo49039a(dVar.m50325b(), 2);
        this.f18595n = new C6156a(this.f18594m, this.f18586e, this.f18587f);
        this.f18585d.m50352a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18597p = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        int d = rVar.m47595d();
        int c = rVar.m47597c();
        byte[] bArr = rVar.f22633a;
        this.f18591j += rVar.m47599b();
        this.f18594m.mo48801a(rVar, rVar.m47599b());
        while (true) {
            int a = C6830o.m47637a(bArr, d, c, this.f18592k);
            if (a == c) {
                m50408a(bArr, d, c);
                return;
            }
            int b = C6830o.m47635b(bArr, a);
            int i = a - d;
            if (i > 0) {
                m50408a(bArr, d, a);
            }
            int i2 = c - a;
            long j = this.f18591j - i2;
            m50410a(j, i2, i < 0 ? -i : 0, this.f18597p);
            m50409a(j, b, this.f18597p);
            d = a + 3;
        }
    }

    /* renamed from: a */
    private void m50409a(long j, int i, long j2) {
        if (!this.f18596o || this.f18595n.m50407a()) {
            this.f18588g.m50365a(i);
            this.f18589h.m50365a(i);
        }
        this.f18590i.m50365a(i);
        this.f18595n.m50404a(j, i, j2);
    }

    /* renamed from: a */
    private void m50408a(byte[] bArr, int i, int i2) {
        if (!this.f18596o || this.f18595n.m50407a()) {
            this.f18588g.m50364a(bArr, i, i2);
            this.f18589h.m50364a(bArr, i, i2);
        }
        this.f18590i.m50364a(bArr, i, i2);
        this.f18595n.m50401a(bArr, i, i2);
    }

    /* renamed from: a */
    private void m50410a(long j, int i, int i2, long j2) {
        if (!this.f18596o || this.f18595n.m50407a()) {
            this.f18588g.m50362b(i2);
            this.f18589h.m50362b(i2);
            if (!this.f18596o) {
                if (this.f18588g.m50363b() && this.f18589h.m50363b()) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Arrays.copyOf(this.f18588g.f18728a, this.f18588g.f18729b));
                    arrayList.add(Arrays.copyOf(this.f18589h.f18728a, this.f18589h.f18729b));
                    C6830o.C6832b a = C6830o.m47638a(this.f18588g.f18728a, 3, this.f18588g.f18729b);
                    C6830o.C6831a b = C6830o.m47634b(this.f18589h.f18728a, 3, this.f18589h.f18729b);
                    this.f18594m.mo48808a(Format.m51136a(this.f18593l, "video/avc", (String) null, -1, -1, a.f22614b, a.f22615c, -1.0f, arrayList, -1, a.f22616d, (DrmInitData) null));
                    this.f18596o = true;
                    this.f18595n.m50402a(a);
                    this.f18595n.m50403a(b);
                    this.f18588g.m50366a();
                    this.f18589h.m50366a();
                }
            } else if (this.f18588g.m50363b()) {
                this.f18595n.m50402a(C6830o.m47638a(this.f18588g.f18728a, 3, this.f18588g.f18729b));
                this.f18588g.m50366a();
            } else if (this.f18589h.m50363b()) {
                this.f18595n.m50403a(C6830o.m47634b(this.f18589h.f18728a, 3, this.f18589h.f18729b));
                this.f18589h.m50366a();
            }
        }
        if (this.f18590i.m50362b(i2)) {
            this.f18598q.m47601a(this.f18590i.f18728a, C6830o.m47639a(this.f18590i.f18728a, this.f18590i.f18729b));
            this.f18598q.m47596c(4);
            this.f18585d.m50353a(j2, this.f18598q);
        }
        this.f18595n.m50405a(j, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.f.j$a */
    /* loaded from: classes4.dex */
    public static final class C6156a {

        /* renamed from: a */
        private static final int f18599a = 128;

        /* renamed from: b */
        private static final int f18600b = 1;

        /* renamed from: c */
        private static final int f18601c = 2;

        /* renamed from: d */
        private static final int f18602d = 5;

        /* renamed from: e */
        private static final int f18603e = 9;

        /* renamed from: f */
        private final AbstractC6234o f18604f;

        /* renamed from: g */
        private final boolean f18605g;

        /* renamed from: h */
        private final boolean f18606h;

        /* renamed from: m */
        private int f18611m;

        /* renamed from: n */
        private int f18612n;

        /* renamed from: o */
        private long f18613o;

        /* renamed from: p */
        private boolean f18614p;

        /* renamed from: q */
        private long f18615q;

        /* renamed from: t */
        private boolean f18618t;

        /* renamed from: u */
        private long f18619u;

        /* renamed from: v */
        private long f18620v;

        /* renamed from: w */
        private boolean f18621w;

        /* renamed from: i */
        private final SparseArray<C6830o.C6832b> f18607i = new SparseArray<>();

        /* renamed from: j */
        private final SparseArray<C6830o.C6831a> f18608j = new SparseArray<>();

        /* renamed from: r */
        private C6157a f18616r = new C6157a();

        /* renamed from: s */
        private C6157a f18617s = new C6157a();

        /* renamed from: l */
        private byte[] f18610l = new byte[128];

        /* renamed from: k */
        private final C6837s f18609k = new C6837s(this.f18610l, 0, 0);

        public C6156a(AbstractC6234o oVar, boolean z, boolean z2) {
            this.f18604f = oVar;
            this.f18605g = z;
            this.f18606h = z2;
            m50400b();
        }

        /* renamed from: a */
        public boolean m50407a() {
            return this.f18606h;
        }

        /* renamed from: a */
        public void m50402a(C6830o.C6832b bVar) {
            this.f18607i.append(bVar.f22613a, bVar);
        }

        /* renamed from: a */
        public void m50403a(C6830o.C6831a aVar) {
            this.f18608j.append(aVar.f22610a, aVar);
        }

        /* renamed from: b */
        public void m50400b() {
            this.f18614p = false;
            this.f18618t = false;
            this.f18617s.m50399a();
        }

        /* renamed from: a */
        public void m50404a(long j, int i, long j2) {
            this.f18612n = i;
            this.f18615q = j2;
            this.f18613o = j;
            if (!this.f18605g || this.f18612n != 1) {
                if (this.f18606h) {
                    int i2 = this.f18612n;
                    if (!(i2 == 5 || i2 == 1 || i2 == 2)) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C6157a aVar = this.f18616r;
            this.f18616r = this.f18617s;
            this.f18617s = aVar;
            this.f18617s.m50399a();
            this.f18611m = 0;
            this.f18614p = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0150  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m50401a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 412
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p202f.C6154j.C6156a.m50401a(byte[], int, int):void");
        }

        /* renamed from: a */
        public void m50405a(long j, int i) {
            boolean z = false;
            if (this.f18612n == 9 || (this.f18606h && this.f18617s.m50397a(this.f18616r))) {
                if (this.f18618t) {
                    m50406a(i + ((int) (j - this.f18613o)));
                }
                this.f18619u = this.f18613o;
                this.f18620v = this.f18615q;
                this.f18621w = false;
                this.f18618t = true;
            }
            boolean z2 = this.f18621w;
            int i2 = this.f18612n;
            if (i2 == 5 || (this.f18605g && i2 == 1 && this.f18617s.m50394b())) {
                z = true;
            }
            this.f18621w = z2 | z;
        }

        /* renamed from: a */
        private void m50406a(int i) {
            boolean z = this.f18621w;
            this.f18604f.mo48812a(this.f18620v, z ? 1 : 0, (int) (this.f18613o - this.f18619u), i, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.exoplayer2.extractor.f.j$a$a */
        /* loaded from: classes4.dex */
        public static final class C6157a {

            /* renamed from: a */
            private static final int f18622a = 2;

            /* renamed from: b */
            private static final int f18623b = 7;

            /* renamed from: c */
            private boolean f18624c;

            /* renamed from: d */
            private boolean f18625d;

            /* renamed from: e */
            private C6830o.C6832b f18626e;

            /* renamed from: f */
            private int f18627f;

            /* renamed from: g */
            private int f18628g;

            /* renamed from: h */
            private int f18629h;

            /* renamed from: i */
            private int f18630i;

            /* renamed from: j */
            private boolean f18631j;

            /* renamed from: k */
            private boolean f18632k;

            /* renamed from: l */
            private boolean f18633l;

            /* renamed from: m */
            private boolean f18634m;

            /* renamed from: n */
            private int f18635n;

            /* renamed from: o */
            private int f18636o;

            /* renamed from: p */
            private int f18637p;

            /* renamed from: q */
            private int f18638q;

            /* renamed from: r */
            private int f18639r;

            private C6157a() {
            }

            /* renamed from: a */
            public void m50399a() {
                this.f18625d = false;
                this.f18624c = false;
            }

            /* renamed from: a */
            public void m50398a(int i) {
                this.f18628g = i;
                this.f18625d = true;
            }

            /* renamed from: a */
            public void m50395a(C6830o.C6832b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f18626e = bVar;
                this.f18627f = i;
                this.f18628g = i2;
                this.f18629h = i3;
                this.f18630i = i4;
                this.f18631j = z;
                this.f18632k = z2;
                this.f18633l = z3;
                this.f18634m = z4;
                this.f18635n = i5;
                this.f18636o = i6;
                this.f18637p = i7;
                this.f18638q = i8;
                this.f18639r = i9;
                this.f18624c = true;
                this.f18625d = true;
            }

            /* renamed from: b */
            public boolean m50394b() {
                int i;
                return this.f18625d && ((i = this.f18628g) == 7 || i == 2);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public boolean m50397a(C6157a aVar) {
                boolean z;
                boolean z2;
                if (this.f18624c) {
                    if (!aVar.f18624c || this.f18629h != aVar.f18629h || this.f18630i != aVar.f18630i || this.f18631j != aVar.f18631j) {
                        return true;
                    }
                    if (this.f18632k && aVar.f18632k && this.f18633l != aVar.f18633l) {
                        return true;
                    }
                    int i = this.f18627f;
                    int i2 = aVar.f18627f;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    if (this.f18626e.f22620h == 0 && aVar.f18626e.f22620h == 0 && (this.f18636o != aVar.f18636o || this.f18637p != aVar.f18637p)) {
                        return true;
                    }
                    if ((this.f18626e.f22620h == 1 && aVar.f18626e.f22620h == 1 && (this.f18638q != aVar.f18638q || this.f18639r != aVar.f18639r)) || (z = this.f18634m) != (z2 = aVar.f18634m)) {
                        return true;
                    }
                    if (z && z2 && this.f18635n != aVar.f18635n) {
                        return true;
                    }
                }
                return false;
            }
        }
    }
}
