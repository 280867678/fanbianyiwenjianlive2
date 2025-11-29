package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.C6256m;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.AbstractC6402c;
import com.google.android.exoplayer2.source.AbstractC6466g;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.C6373aa;
import com.google.android.exoplayer2.source.C6517i;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC6552d;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6563a;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.C6566b;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6798s;
import com.google.android.exoplayer2.upstream.C6800t;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.f */
/* loaded from: classes4.dex */
public final class C6555f extends AbstractC6402c implements Loader.AbstractC6739a<C6800t<C6563a>> {

    /* renamed from: a */
    public static final int f20851a = 3;

    /* renamed from: b */
    public static final long f20852b = 30000;

    /* renamed from: c */
    private static final int f20853c = 5000;

    /* renamed from: d */
    private static final long f20854d = 5000000;

    /* renamed from: e */
    private final boolean f20855e;

    /* renamed from: f */
    private final Uri f20856f;

    /* renamed from: g */
    private final AbstractC6782h.AbstractC6783a f20857g;

    /* renamed from: h */
    private final AbstractC6552d.AbstractC6553a f20858h;

    /* renamed from: i */
    private final AbstractC6466g f20859i;

    /* renamed from: j */
    private final int f20860j;

    /* renamed from: k */
    private final long f20861k;

    /* renamed from: l */
    private final AbstractC6568t.C6569a f20862l;

    /* renamed from: m */
    private final C6800t.AbstractC6801a<? extends C6563a> f20863m;

    /* renamed from: n */
    private final ArrayList<C6554e> f20864n;
    @AbstractC0209ag

    /* renamed from: o */
    private final Object f20865o;

    /* renamed from: p */
    private AbstractC6782h f20866p;

    /* renamed from: q */
    private Loader f20867q;

    /* renamed from: r */
    private AbstractC6798s f20868r;

    /* renamed from: s */
    private long f20869s;

    /* renamed from: t */
    private C6563a f20870t;

    /* renamed from: u */
    private Handler f20871u;

    static {
        C6256m.m50023a("goog.exo.smoothstreaming");
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.f$a */
    /* loaded from: classes4.dex */
    public static final class C6557a implements AdsMediaSource.AbstractC6394d {

        /* renamed from: a */
        private final AbstractC6552d.AbstractC6553a f20873a;
        @AbstractC0209ag

        /* renamed from: b */
        private final AbstractC6782h.AbstractC6783a f20874b;
        @AbstractC0209ag

        /* renamed from: c */
        private C6800t.AbstractC6801a<? extends C6563a> f20875c;

        /* renamed from: g */
        private boolean f20879g;
        @AbstractC0209ag

        /* renamed from: h */
        private Object f20880h;

        /* renamed from: e */
        private int f20877e = 3;

        /* renamed from: f */
        private long f20878f = 30000;

        /* renamed from: d */
        private AbstractC6466g f20876d = new C6517i();

        public C6557a(AbstractC6552d.AbstractC6553a aVar, @AbstractC0209ag AbstractC6782h.AbstractC6783a aVar2) {
            this.f20873a = (AbstractC6552d.AbstractC6553a) C6808a.m47828a(aVar);
            this.f20874b = aVar2;
        }

        /* renamed from: a */
        public C6557a m48910a(Object obj) {
            C6808a.m47822b(!this.f20879g);
            this.f20880h = obj;
            return this;
        }

        /* renamed from: a */
        public C6557a m48918a(int i) {
            C6808a.m47822b(!this.f20879g);
            this.f20877e = i;
            return this;
        }

        /* renamed from: a */
        public C6557a m48917a(long j) {
            C6808a.m47822b(!this.f20879g);
            this.f20878f = j;
            return this;
        }

        /* renamed from: a */
        public C6557a m48911a(C6800t.AbstractC6801a<? extends C6563a> aVar) {
            C6808a.m47822b(!this.f20879g);
            this.f20875c = (C6800t.AbstractC6801a) C6808a.m47828a(aVar);
            return this;
        }

        /* renamed from: a */
        public C6557a m48914a(AbstractC6466g gVar) {
            C6808a.m47822b(!this.f20879g);
            this.f20876d = (AbstractC6466g) C6808a.m47828a(gVar);
            return this;
        }

        /* renamed from: a */
        public C6555f m48913a(C6563a aVar) {
            C6808a.m47824a(!aVar.f20957e);
            this.f20879g = true;
            return new C6555f(aVar, null, null, null, this.f20873a, this.f20876d, this.f20877e, this.f20878f, this.f20880h);
        }

        @Deprecated
        /* renamed from: a */
        public C6555f m48912a(C6563a aVar, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6555f a = m48913a(aVar);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }

        /* renamed from: a */
        public C6555f mo48909b(Uri uri) {
            this.f20879g = true;
            if (this.f20875c == null) {
                this.f20875c = new SsManifestParser();
            }
            return new C6555f(null, (Uri) C6808a.m47828a(uri), this.f20874b, this.f20875c, this.f20873a, this.f20876d, this.f20877e, this.f20878f, this.f20880h);
        }

        @Deprecated
        /* renamed from: a */
        public C6555f m48915a(Uri uri, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6555f a = mo48909b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC6394d
        /* renamed from: a */
        public int[] mo48919a() {
            return new int[]{1};
        }
    }

    @Deprecated
    public C6555f(C6563a aVar, AbstractC6552d.AbstractC6553a aVar2, Handler handler, AbstractC6568t tVar) {
        this(aVar, aVar2, 3, handler, tVar);
    }

    @Deprecated
    public C6555f(C6563a aVar, AbstractC6552d.AbstractC6553a aVar2, int i, Handler handler, AbstractC6568t tVar) {
        this(aVar, null, null, null, aVar2, new C6517i(), i, 30000L, null);
        if (handler != null && tVar != null) {
            mo48976a(handler, tVar);
        }
    }

    @Deprecated
    public C6555f(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6552d.AbstractC6553a aVar2, Handler handler, AbstractC6568t tVar) {
        this(uri, aVar, aVar2, 3, 30000L, handler, tVar);
    }

    @Deprecated
    public C6555f(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6552d.AbstractC6553a aVar2, int i, long j, Handler handler, AbstractC6568t tVar) {
        this(uri, aVar, new SsManifestParser(), aVar2, i, j, handler, tVar);
    }

    @Deprecated
    public C6555f(Uri uri, AbstractC6782h.AbstractC6783a aVar, C6800t.AbstractC6801a<? extends C6563a> aVar2, AbstractC6552d.AbstractC6553a aVar3, int i, long j, Handler handler, AbstractC6568t tVar) {
        this(null, uri, aVar, aVar2, aVar3, new C6517i(), i, j, null);
        if (handler != null && tVar != null) {
            mo48976a(handler, tVar);
        }
    }

    private C6555f(C6563a aVar, Uri uri, AbstractC6782h.AbstractC6783a aVar2, C6800t.AbstractC6801a<? extends C6563a> aVar3, AbstractC6552d.AbstractC6553a aVar4, AbstractC6466g gVar, int i, long j, @AbstractC0209ag Object obj) {
        boolean z = false;
        C6808a.m47822b(aVar == null || !aVar.f20957e);
        this.f20870t = aVar;
        this.f20856f = uri == null ? null : C6566b.m48878a(uri);
        this.f20857g = aVar2;
        this.f20863m = aVar3;
        this.f20858h = aVar4;
        this.f20859i = gVar;
        this.f20860j = i;
        this.f20861k = j;
        this.f20862l = m49515a((AbstractC6541s.C6542a) null);
        this.f20865o = obj;
        this.f20855e = aVar != null ? true : z;
        this.f20864n = new ArrayList<>();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        if (this.f20855e) {
            this.f20868r = new AbstractC6798s.C6799a();
            m48922c();
            return;
        }
        this.f20866p = this.f20857g.mo47852a();
        this.f20867q = new Loader("Loader:Manifest");
        this.f20868r = this.f20867q;
        this.f20871u = new Handler();
        m48920e();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
        this.f20868r.mo47860a();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        C6808a.m47824a(aVar.f20812a == 0);
        C6554e eVar = new C6554e(this.f20870t, this.f20858h, this.f20859i, this.f20860j, m49515a(aVar), this.f20868r, bVar);
        this.f20864n.add(eVar);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        ((C6554e) rVar).m48932f();
        this.f20864n.remove(rVar);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        this.f20870t = this.f20855e ? this.f20870t : null;
        this.f20866p = null;
        this.f20869s = 0L;
        Loader loader = this.f20867q;
        if (loader != null) {
            loader.m48070d();
            this.f20867q = null;
        }
        Handler handler = this.f20871u;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f20871u = null;
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48069a(C6800t<C6563a> tVar, long j, long j2) {
        this.f20862l.m48861a(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d());
        this.f20870t = tVar.m47855c();
        this.f20869s = j - j2;
        m48922c();
        m48921d();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48067a(C6800t<C6563a> tVar, long j, long j2, boolean z) {
        this.f20862l.m48855b(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public int mo48068a(C6800t<C6563a> tVar, long j, long j2, IOException iOException) {
        boolean z = iOException instanceof ParserException;
        this.f20862l.m48860a(tVar.f22439a, tVar.f22440b, j, j2, tVar.m47854d(), iOException, z);
        return z ? 3 : 0;
    }

    /* renamed from: c */
    private void m48922c() {
        C6563a.C6565b[] bVarArr;
        C6373aa aaVar;
        for (int i = 0; i < this.f20864n.size(); i++) {
            this.f20864n.get(i).m48937a(this.f20870t);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (C6563a.C6565b bVar : this.f20870t.f20959g) {
            if (bVar.f20978k > 0) {
                j2 = Math.min(j2, bVar.m48883a(0));
                j = Math.max(j, bVar.m48883a(bVar.f20978k - 1) + bVar.m48879b(bVar.f20978k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            aaVar = new C6373aa(this.f20870t.f20957e ? -9223372036854775807L : 0L, 0L, 0L, 0L, true, this.f20870t.f20957e, this.f20865o);
        } else if (this.f20870t.f20957e) {
            if (this.f20870t.f20961i != C6011c.f17743b && this.f20870t.f20961i > 0) {
                j2 = Math.max(j2, j - this.f20870t.f20961i);
            }
            long j3 = j2;
            long j4 = j - j3;
            long b = j4 - C6011c.m50781b(this.f20861k);
            if (b < f20854d) {
                b = Math.min((long) f20854d, j4 / 2);
            }
            aaVar = new C6373aa(C6011c.f17743b, j4, j3, b, true, true, this.f20865o);
        } else {
            long j5 = this.f20870t.f20960h != C6011c.f17743b ? this.f20870t.f20960h : j - j2;
            aaVar = new C6373aa(j2 + j5, j5, j2, 0L, true, false, this.f20865o);
        }
        m49516a(aaVar, this.f20870t);
    }

    /* renamed from: d */
    private void m48921d() {
        if (this.f20870t.f20957e) {
            this.f20871u.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.f.1
                @Override // java.lang.Runnable
                public void run() {
                    C6555f.this.m48920e();
                }
            }, Math.max(0L, (this.f20869s + C6240h.f19327a) - SystemClock.elapsedRealtime()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m48920e() {
        C6800t tVar = new C6800t(this.f20866p, this.f20856f, 4, this.f20863m);
        this.f20862l.m48862a(tVar.f22439a, tVar.f22440b, this.f20867q.m48078a(tVar, this, this.f20860j));
    }
}
