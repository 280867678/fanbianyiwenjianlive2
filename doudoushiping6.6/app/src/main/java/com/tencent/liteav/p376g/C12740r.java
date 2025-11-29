package com.tencent.liteav.p376g;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p374e.AbstractC12644i;
import com.tencent.liteav.p374e.AbstractC12647l;
import com.tencent.liteav.p374e.C12621b;
import com.tencent.liteav.p375f.C12680b;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12775c;
import java.util.List;

/* renamed from: com.tencent.liteav.g.r */
/* loaded from: classes5.dex */
public class C12740r {

    /* renamed from: b */
    private C12721o f44235b;

    /* renamed from: d */
    private C12739q f44237d;

    /* renamed from: f */
    private C12680b f44239f;

    /* renamed from: g */
    private boolean f44240g;

    /* renamed from: h */
    private List<Surface> f44241h;

    /* renamed from: i */
    private C12775c.AbstractC12777b f44242i;

    /* renamed from: a */
    private final String f44234a = "VideoJoinPreview";

    /* renamed from: j */
    private AbstractC12701c f44243j = new AbstractC12701c() { // from class: com.tencent.liteav.g.r.1
        @Override // com.tencent.liteav.p376g.AbstractC12701c
        /* renamed from: a */
        public void mo28496a(C12586e eVar, C12707i iVar) {
            if (C12740r.this.f44235b != null) {
                C12740r.this.f44235b.m28589a(eVar, iVar);
            }
        }
    };

    /* renamed from: k */
    private AbstractC12699a f44244k = new AbstractC12699a() { // from class: com.tencent.liteav.g.r.2
        @Override // com.tencent.liteav.p376g.AbstractC12699a
        /* renamed from: a */
        public void mo28495a(C12586e eVar, C12707i iVar) {
            if (C12740r.this.f44239f != null) {
                C12740r.this.f44239f.m28923a(eVar);
            }
        }
    };

    /* renamed from: l */
    private AbstractC12702d f44245l = new AbstractC12702d() { // from class: com.tencent.liteav.g.r.3
        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: a */
        public void mo28492a(List<Surface> list) {
            TXCLog.m29915i("VideoJoinPreview", "onSurfaceTextureAvailable, mStartPlay = " + C12740r.this.f44240g);
            C12740r.this.f44241h = list;
            if (C12740r.this.f44237d != null) {
                C12740r.this.f44237d.m28528a();
                C12740r.this.f44237d.m28522b();
                C12740r.this.f44237d.m28524a(C12740r.this.f44246m);
            }
            if (C12740r.this.f44240g) {
                C12740r.this.m28504e();
            }
        }

        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: a */
        public void mo28494a(int i, int i2) {
            if (C12740r.this.f44237d != null) {
                C12588g gVar = new C12588g();
                gVar.f43455a = i;
                gVar.f43456b = i2;
                C12740r.this.f44237d.m28525a(gVar);
            }
        }

        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: b */
        public void mo28491b(List<Surface> list) {
            TXCLog.m29915i("VideoJoinPreview", "onSurfaceTextureDestroy");
            C12740r.this.f44241h = null;
            if (C12740r.this.f44237d != null) {
                C12740r.this.f44237d.m28520c();
                C12740r.this.f44237d.m28518d();
                C12740r.this.f44237d.m28524a((AbstractC12647l) null);
            }
        }

        @Override // com.tencent.liteav.p376g.AbstractC12702d
        /* renamed from: a */
        public int mo28493a(int i, float[] fArr, C12586e eVar) {
            if (eVar.m29311p()) {
                C12740r.this.m28502f();
                return 0;
            }
            if (C12740r.this.f44237d != null) {
                C12740r.this.f44237d.m28523a(fArr);
                C12740r.this.f44237d.m28527a(i, eVar);
                C12740r.this.m28516a(eVar.m29331e());
            }
            return 0;
        }
    };

    /* renamed from: m */
    private AbstractC12647l f44246m = new AbstractC12647l() { // from class: com.tencent.liteav.g.r.4
        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: b */
        public int mo28489b(int i, C12586e eVar) {
            return i;
        }

        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: a */
        public void mo28490a(int i, C12586e eVar) {
            if (C12740r.this.f44235b != null) {
                C12740r.this.f44235b.m28591a(i, C12740r.this.f44235b.m28592a(), C12740r.this.f44235b.m28578b());
            }
        }
    };

    /* renamed from: n */
    private AbstractC12644i f44247n = new AbstractC12644i() { // from class: com.tencent.liteav.g.r.5
        @Override // com.tencent.liteav.p374e.AbstractC12644i
        /* renamed from: a */
        public void mo28488a(C12586e eVar) {
            if (eVar != null && eVar.m29340b() != null) {
                if (eVar.m29311p()) {
                    C12740r.this.m28502f();
                    return;
                }
                if (C12740r.this.f44238e != null) {
                    C12740r.this.f44238e.m29192a(eVar);
                }
                if (C12740r.this.f44239f != null) {
                    C12740r.this.f44239f.m28892i();
                }
            }
        }
    };

    /* renamed from: o */
    private C12621b.AbstractC12622a f44248o = new C12621b.AbstractC12622a() { // from class: com.tencent.liteav.g.r.6
        @Override // com.tencent.liteav.p374e.C12621b.AbstractC12622a
        /* renamed from: a */
        public void mo28487a(int i) {
            C12740r.this.f44236c.m28637a(i <= 5);
        }
    };

    /* renamed from: p */
    private Handler f44249p = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private C12713m f44236c = new C12713m();

    /* renamed from: e */
    private C12621b f44238e = new C12621b();

    public C12740r(Context context) {
        this.f44235b = new C12721o(context);
        this.f44235b.m28588a(this.f44245l);
        this.f44237d = new C12739q(context);
    }

    /* renamed from: a */
    public void m28511a(C12775c.AbstractC12777b bVar) {
        this.f44242i = bVar;
    }

    /* renamed from: a */
    public void m28512a(C12757a.C12763f fVar) {
        this.f44235b.m28580a(fVar);
    }

    /* renamed from: a */
    public void m28517a() {
        this.f44240g = true;
        TXCLog.m29915i("VideoJoinPreview", "startPlay mStartPlay:" + this.f44240g);
        if (this.f44241h != null) {
            m28504e();
        }
    }

    /* renamed from: b */
    public void m28510b() {
        this.f44240g = false;
        TXCLog.m29915i("VideoJoinPreview", "stopPlay mStartPlay false");
        C12713m mVar = this.f44236c;
        if (mVar != null) {
            mVar.m28636b();
            this.f44236c.m28642a((AbstractC12701c) null);
            this.f44236c.m28643a((AbstractC12699a) null);
        }
        C12680b bVar = this.f44239f;
        if (bVar != null) {
            bVar.m28901d();
            this.f44239f.m28922a((AbstractC12644i) null);
            this.f44239f.m28913b();
            this.f44239f = null;
        }
        C12621b bVar2 = this.f44238e;
        if (bVar2 != null) {
            bVar2.m29191a((C12621b.AbstractC12622a) null);
            this.f44238e.m29185d();
        }
        C12721o oVar = this.f44235b;
        if (oVar != null) {
            oVar.m28571d();
        }
    }

    /* renamed from: c */
    public void m28508c() {
        this.f44240g = false;
        C12713m mVar = this.f44236c;
        if (mVar != null) {
            mVar.m28631c();
        }
        C12621b bVar = this.f44238e;
        if (bVar != null) {
            bVar.m29195a();
        }
    }

    /* renamed from: d */
    public void m28506d() {
        this.f44240g = true;
        C12713m mVar = this.f44236c;
        if (mVar != null) {
            mVar.m28628d();
        }
        C12621b bVar = this.f44238e;
        if (bVar != null) {
            bVar.m29188b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m28504e() {
        TXCLog.m29915i("VideoJoinPreview", "startPlayInternal");
        C12588g gVar = new C12588g();
        gVar.f43455a = this.f44235b.m28592a();
        gVar.f43456b = this.f44235b.m28578b();
        this.f44237d.m28525a(gVar);
        this.f44239f = new C12680b();
        this.f44239f.m28929a();
        this.f44239f.m28922a(this.f44247n);
        MediaFormat g = C12750t.m28482a().m28475g();
        this.f44239f.m28924a(g);
        this.f44238e.m29193a(g);
        this.f44238e.m29191a(this.f44248o);
        this.f44238e.m29186c();
        this.f44236c.m28638a(C12750t.m28482a().m28479c());
        this.f44236c.m28642a(this.f44243j);
        this.f44236c.m28643a(this.f44244k);
        this.f44236c.m28646a();
        this.f44235b.m28573c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m28502f() {
        this.f44249p.post(new Runnable() { // from class: com.tencent.liteav.g.r.7
            @Override // java.lang.Runnable
            public void run() {
                if (C12740r.this.f44242i != null) {
                    C12740r.this.f44242i.mo26403a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m28516a(final long j) {
        this.f44249p.post(new Runnable() { // from class: com.tencent.liteav.g.r.8
            @Override // java.lang.Runnable
            public void run() {
                if (C12740r.this.f44242i != null) {
                    C12740r.this.f44242i.mo26402a((int) j);
                }
            }
        });
    }
}
