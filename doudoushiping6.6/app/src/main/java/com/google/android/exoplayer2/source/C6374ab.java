package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C5954ad;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.ab */
/* loaded from: classes4.dex */
public final class C6374ab implements AbstractC6539r, Loader.AbstractC6739a<C6377b> {

    /* renamed from: i */
    private static final int f19996i = 1024;

    /* renamed from: b */
    final Format f19998b;

    /* renamed from: c */
    final boolean f19999c;

    /* renamed from: d */
    boolean f20000d;

    /* renamed from: e */
    boolean f20001e;

    /* renamed from: f */
    boolean f20002f;

    /* renamed from: g */
    byte[] f20003g;

    /* renamed from: h */
    int f20004h;

    /* renamed from: j */
    private final C6785j f20005j;

    /* renamed from: k */
    private final AbstractC6782h.AbstractC6783a f20006k;

    /* renamed from: l */
    private final int f20007l;

    /* renamed from: m */
    private final AbstractC6568t.C6569a f20008m;

    /* renamed from: n */
    private final TrackGroupArray f20009n;

    /* renamed from: p */
    private final long f20011p;

    /* renamed from: q */
    private int f20012q;

    /* renamed from: o */
    private final ArrayList<C6376a> f20010o = new ArrayList<>();

    /* renamed from: a */
    final Loader f19997a = new Loader("Loader:SingleSampleMediaPeriod");

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48852a(long j, C5954ad adVar) {
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: a */
    public void mo48771a(long j) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48851a(long j, boolean z) {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: w_ */
    public void mo48843w_() throws IOException {
    }

    public C6374ab(C6785j jVar, AbstractC6782h.AbstractC6783a aVar, Format format, long j, int i, AbstractC6568t.C6569a aVar2, boolean z) {
        this.f20005j = jVar;
        this.f20006k = aVar;
        this.f19998b = format;
        this.f20011p = j;
        this.f20007l = i;
        this.f20008m = aVar2;
        this.f19999c = z;
        this.f20009n = new TrackGroupArray(new TrackGroup(format));
        aVar2.m48876a();
    }

    /* renamed from: f */
    public void m49580f() {
        this.f19997a.m48070d();
        this.f20008m.m48859b();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public void mo48850a(AbstractC6539r.AbstractC6540a aVar, long j) {
        aVar.mo48849a((AbstractC6539r) this);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public TrackGroupArray mo48847b() {
        return this.f20009n;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: a */
    public long mo48848a(AbstractC6687f[] fVarArr, boolean[] zArr, AbstractC6588x[] xVarArr, boolean[] zArr2, long j) {
        for (int i = 0; i < fVarArr.length; i++) {
            if (xVarArr[i] != null && (fVarArr[i] == null || !zArr[i])) {
                this.f20010o.remove(xVarArr[i]);
                xVarArr[i] = null;
            }
            if (xVarArr[i] == null && fVarArr[i] != null) {
                C6376a aVar = new C6376a();
                this.f20010o.add(aVar);
                xVarArr[i] = aVar;
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: c */
    public boolean mo48770c(long j) {
        if (this.f20001e || this.f19997a.m48073b()) {
            return false;
        }
        this.f20008m.m48865a(this.f20005j, 1, -1, this.f19998b, 0, null, 0L, this.f20011p, this.f19997a.m48078a(new C6377b(this.f20005j, this.f20006k.mo47852a()), this, this.f20007l));
        return true;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: c */
    public long mo48844c() {
        if (this.f20000d) {
            return C6011c.f17743b;
        }
        this.f20008m.m48854c();
        this.f20000d = true;
        return C6011c.f17743b;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: e */
    public long mo48768e() {
        return (this.f20001e || this.f19997a.m48073b()) ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r, com.google.android.exoplayer2.source.AbstractC6589y
    /* renamed from: d */
    public long mo48769d() {
        return this.f20001e ? Long.MIN_VALUE : 0L;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6539r
    /* renamed from: b */
    public long mo48846b(long j) {
        for (int i = 0; i < this.f20010o.size(); i++) {
            this.f20010o.get(i).m49579a();
        }
        return j;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48069a(C6377b bVar, long j, long j2) {
        this.f20008m.m48864a(bVar.f20019a, 1, -1, this.f19998b, 0, null, 0L, this.f20011p, j, j2, bVar.f20021c);
        this.f20004h = bVar.f20021c;
        this.f20003g = bVar.f20022d;
        this.f20001e = true;
        this.f20002f = true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48067a(C6377b bVar, long j, long j2, boolean z) {
        this.f20008m.m48856b(bVar.f20019a, 1, -1, null, 0, null, 0L, this.f20011p, j, j2, bVar.f20021c);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo48068a(C6377b bVar, long j, long j2, IOException iOException) {
        this.f20012q++;
        boolean z = this.f19999c && this.f20012q >= this.f20007l;
        this.f20008m.m48863a(bVar.f20019a, 1, -1, this.f19998b, 0, null, 0L, this.f20011p, j, j2, bVar.f20021c, iOException, z);
        if (!z) {
            return 0;
        }
        this.f20001e = true;
        return 2;
    }

    /* renamed from: com.google.android.exoplayer2.source.ab$a */
    /* loaded from: classes4.dex */
    private final class C6376a implements AbstractC6588x {

        /* renamed from: b */
        private static final int f20013b = 0;

        /* renamed from: c */
        private static final int f20014c = 1;

        /* renamed from: d */
        private static final int f20015d = 2;

        /* renamed from: e */
        private int f20017e;

        /* renamed from: f */
        private boolean f20018f;

        private C6376a() {
        }

        /* renamed from: a */
        public void m49579a() {
            if (this.f20017e == 2) {
                this.f20017e = 1;
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: b */
        public boolean mo48773b() {
            return C6374ab.this.f20001e;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: c */
        public void mo48772c() throws IOException {
            if (!C6374ab.this.f19999c) {
                C6374ab.this.f19997a.mo47860a();
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a */
        public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
            int i = this.f20017e;
            if (i == 2) {
                eVar.m50780b(4);
                return -4;
            } else if (z || i == 0) {
                nVar.f19675a = C6374ab.this.f19998b;
                this.f20017e = 1;
                return -5;
            } else if (!C6374ab.this.f20001e) {
                return -3;
            } else {
                if (C6374ab.this.f20002f) {
                    eVar.f17826f = 0L;
                    eVar.m50780b(1);
                    eVar.m50764e(C6374ab.this.f20004h);
                    eVar.f17825e.put(C6374ab.this.f20003g, 0, C6374ab.this.f20004h);
                    m49578d();
                } else {
                    eVar.m50780b(4);
                }
                this.f20017e = 2;
                return -4;
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6588x
        /* renamed from: a_ */
        public int mo48774a_(long j) {
            if (j <= 0 || this.f20017e == 2) {
                return 0;
            }
            this.f20017e = 2;
            m49578d();
            return 1;
        }

        /* renamed from: d */
        private void m49578d() {
            if (!this.f20018f) {
                C6374ab.this.f20008m.m48874a(C6828n.m47648h(C6374ab.this.f19998b.f17199h), C6374ab.this.f19998b, 0, (Object) null, 0L);
                this.f20018f = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.source.ab$b */
    /* loaded from: classes4.dex */
    public static final class C6377b implements Loader.AbstractC6741c {

        /* renamed from: a */
        public final C6785j f20019a;

        /* renamed from: b */
        private final AbstractC6782h f20020b;

        /* renamed from: c */
        private int f20021c;

        /* renamed from: d */
        private byte[] f20022d;

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
        /* renamed from: a */
        public void mo47858a() {
        }

        public C6377b(C6785j jVar, AbstractC6782h hVar) {
            this.f20019a = jVar;
            this.f20020b = hVar;
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
        /* renamed from: b */
        public void mo47856b() throws IOException, InterruptedException {
            int i = 0;
            this.f20021c = 0;
            try {
                this.f20020b.mo47849a(this.f20019a);
                while (i != -1) {
                    this.f20021c += i;
                    if (this.f20022d == null) {
                        this.f20022d = new byte[1024];
                    } else if (this.f20021c == this.f20022d.length) {
                        this.f20022d = Arrays.copyOf(this.f20022d, this.f20022d.length * 2);
                    }
                    i = this.f20020b.mo47848a(this.f20022d, this.f20021c, this.f20022d.length - this.f20021c);
                }
            } finally {
                C6812ad.m47782a(this.f20020b);
            }
        }
    }
}
