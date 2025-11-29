package master.flame.danmaku.danmaku.p517b.p518a;

import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19901k;
import master.flame.danmaku.danmaku.model.AbstractC19903m;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.AbstractC19911o;
import master.flame.danmaku.danmaku.model.C19896f;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;
import master.flame.danmaku.danmaku.p517b.AbstractC19845a;
import master.flame.danmaku.danmaku.p517b.AbstractC19862b;
import master.flame.danmaku.danmaku.p517b.p518a.C19852b;

/* renamed from: master.flame.danmaku.danmaku.b.a.a */
/* loaded from: classes.dex */
public class C19849a extends AbstractC19862b {

    /* renamed from: d */
    private C19896f f60651d;

    /* renamed from: e */
    private final DanmakuContext f60652e;

    /* renamed from: f */
    private C19852b.AbstractC19861f f60653f;

    /* renamed from: h */
    private final C19852b f60655h;

    /* renamed from: i */
    private AbstractC19901k f60656i;

    /* renamed from: j */
    private AbstractC19845a.AbstractC19847b f60657j;

    /* renamed from: g */
    private final C19852b.AbstractC19861f f60654g = new C19852b.AbstractC19861f() { // from class: master.flame.danmaku.danmaku.b.a.a.1
        @Override // master.flame.danmaku.danmaku.p517b.p518a.C19852b.AbstractC19861f
        /* renamed from: a */
        public boolean mo9118a(AbstractC19894d dVar, float f, int i, boolean z) {
            if (dVar.f60898y != 0 || !C19849a.this.f60652e.f60739s.m9293b(dVar, i, 0, C19849a.this.f60651d, z, C19849a.this.f60652e)) {
                return false;
            }
            dVar.m8917a(false);
            return true;
        }
    };

    /* renamed from: k */
    private C19851a f60658k = new C19851a();

    /* renamed from: master.flame.danmaku.danmaku.b.a.a$a */
    /* loaded from: classes.dex */
    private class C19851a extends AbstractC19903m.AbstractC19906c<AbstractC19894d> {

        /* renamed from: a */
        public AbstractC19910n f60660a;

        /* renamed from: b */
        public AbstractC19845a.C19848c f60661b;

        /* renamed from: c */
        public long f60662c;

        /* renamed from: e */
        private AbstractC19894d f60664e;

        private C19851a() {
        }

        /* renamed from: a */
        public int mo8721a(AbstractC19894d dVar) {
            this.f60664e = dVar;
            if (dVar.m8908f()) {
                this.f60660a.mo8850b(dVar);
                return this.f60661b.f60630b ? 2 : 0;
            } else if (!this.f60661b.f60630b && dVar.m8899t()) {
                return 0;
            } else {
                if (!dVar.m8905i()) {
                    C19849a.this.f60652e.f60739s.m9298a(dVar, this.f60661b.f60632d, this.f60661b.f60633e, this.f60661b.f60631c, false, C19849a.this.f60652e);
                }
                if (dVar.m8900s() >= this.f60662c && (dVar.f60898y != 0 || !dVar.m8904j())) {
                    if (dVar.m8906h()) {
                        AbstractC19911o<?> d = dVar.m8910d();
                        if (C19849a.this.f60656i != null && (d == null || d.mo8833b() == null)) {
                            C19849a.this.f60656i.mo8883a(dVar);
                        }
                        return 1;
                    }
                    if (dVar.mo8812o() == 1) {
                        this.f60661b.f60632d++;
                    }
                    if (!dVar.m8916b()) {
                        dVar.mo8819a(this.f60660a, false);
                    }
                    if (!dVar.m8912c()) {
                        dVar.m8913b(this.f60660a, false);
                    }
                    C19849a.this.f60655h.m9128a(dVar, this.f60660a, C19849a.this.f60653f);
                    if (!dVar.mo8898e() || (dVar.f60887n == null && dVar.mo8813n() > this.f60660a.mo8845f())) {
                        return 0;
                    }
                    int a = dVar.m8918a(this.f60660a);
                    if (a == 1) {
                        this.f60661b.f60647s++;
                    } else if (a == 2) {
                        this.f60661b.f60648t++;
                        if (C19849a.this.f60656i != null) {
                            C19849a.this.f60656i.mo8883a(dVar);
                        }
                    }
                    this.f60661b.m9115a(dVar.mo8812o(), 1);
                    this.f60661b.m9116a(1);
                    this.f60661b.m9113a(dVar);
                    if (!(C19849a.this.f60657j == null || dVar.f60881T == C19849a.this.f60652e.f60738r.f60914d)) {
                        dVar.f60881T = C19849a.this.f60652e.f60738r.f60914d;
                        C19849a.this.f60657j.mo9129a(dVar);
                    }
                }
                return 0;
            }
        }

        @Override // master.flame.danmaku.danmaku.model.AbstractC19903m.AbstractC19905b
        /* renamed from: d */
        public void mo8860d() {
            this.f60661b.f60634f = this.f60664e;
            super.mo8860d();
        }
    }

    public C19849a(DanmakuContext danmakuContext) {
        this.f60652e = danmakuContext;
        this.f60655h = new C19852b(danmakuContext.m9027m());
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: a */
    public void mo9149a() {
        mo9148b();
        this.f60652e.f60739s.m9302a();
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: b */
    public void mo9148b() {
        this.f60655h.m9130a();
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: c */
    public void mo9137c() {
        this.f60655h.m9126b();
        this.f60652e.f60739s.m9302a();
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: a */
    public void mo9141a(boolean z) {
        this.f60653f = z ? this.f60654g : null;
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: a */
    public void mo9142a(AbstractC19910n nVar, AbstractC19903m mVar, long j, AbstractC19845a.C19848c cVar) {
        this.f60651d = cVar.f60631c;
        C19851a aVar = this.f60658k;
        aVar.f60660a = nVar;
        aVar.f60661b = cVar;
        aVar.f60662c = j;
        mVar.mo8875a(aVar);
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: a */
    public void mo9143a(AbstractC19901k kVar) {
        this.f60656i = kVar;
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    public void setOnDanmakuShownListener(AbstractC19845a.AbstractC19847b bVar) {
        this.f60657j = bVar;
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: d */
    public void mo9135d() {
        this.f60657j = null;
    }

    @Override // master.flame.danmaku.danmaku.p517b.AbstractC19845a
    /* renamed from: b */
    public void mo9138b(boolean z) {
        C19852b bVar = this.f60655h;
        if (bVar != null) {
            bVar.m9127a(z);
        }
    }
}
