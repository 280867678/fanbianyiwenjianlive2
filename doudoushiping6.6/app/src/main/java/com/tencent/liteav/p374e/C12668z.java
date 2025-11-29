package com.tencent.liteav.p374e;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12567c;
import com.tencent.liteav.p372c.C12569e;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p374e.C12621b;
import com.tencent.liteav.p375f.C12680b;
import com.tencent.liteav.p375f.C12686g;
import com.tencent.liteav.p375f.C12690k;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12769b;
import com.tencent.liteav.p379j.C12780b;
import java.io.IOException;
import java.util.List;

/* renamed from: com.tencent.liteav.e.z */
/* loaded from: classes5.dex */
public class C12668z {

    /* renamed from: b */
    private Context f43767b;

    /* renamed from: c */
    private C12662x f43768c;

    /* renamed from: d */
    private C12603ab f43769d;

    /* renamed from: g */
    private C12573i f43772g;

    /* renamed from: h */
    private C12690k f43773h;

    /* renamed from: i */
    private C12680b f43774i;

    /* renamed from: j */
    private Surface f43775j;

    /* renamed from: k */
    private boolean f43776k;

    /* renamed from: l */
    private C12769b.AbstractC12773d f43777l;

    /* renamed from: m */
    private C12769b.AbstractC12771b f43778m;

    /* renamed from: n */
    private C12651p f43779n;

    /* renamed from: o */
    private C12640f f43780o;

    /* renamed from: a */
    private final String f43766a = "VideoEditerPreview";

    /* renamed from: p */
    private AbstractC12648m f43781p = new AbstractC12648m() { // from class: com.tencent.liteav.e.z.1
        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28944a(Surface surface) {
            TXCLog.m29915i("VideoEditerPreview", "onSurfaceTextureAvailable surface:" + surface + ", mStartPlay = " + C12668z.this.f43776k);
            synchronized (this) {
                C12668z.this.f43775j = surface;
            }
            if (C12668z.this.f43773h != null) {
                C12668z.this.f43773h.m28810a();
                C12668z.this.f43773h.m28801b();
                C12668z.this.f43773h.m28805a(C12668z.this.f43782q);
            }
            if (C12668z.this.f43776k) {
                C12668z.this.m28956g();
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28946a(int i, int i2) {
            if (C12668z.this.f43773h != null) {
                C12588g gVar = new C12588g();
                gVar.f43455a = i;
                gVar.f43456b = i2;
                C12668z.this.f43773h.m28806a(gVar);
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: b */
        public void mo28942b(Surface surface) {
            TXCLog.m29915i("VideoEditerPreview", "onSurfaceTextureDestroy surface:" + surface);
            synchronized (this) {
                if (C12668z.this.f43775j == surface) {
                    C12668z.this.f43775j = null;
                }
            }
            if (C12668z.this.f43773h != null) {
                C12668z.this.f43773h.m28797c();
                C12668z.this.f43773h.m28794d();
                C12668z.this.f43773h.m28805a((AbstractC12647l) null);
            }
            if (C12668z.this.f43780o != null) {
                C12668z.this.f43780o.m29107a();
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public int mo28945a(int i, float[] fArr, C12586e eVar) {
            if (eVar.m29311p()) {
                C12668z.this.m28952i();
                return 0;
            }
            if (C12668z.this.f43780o != null) {
                i = C12668z.this.f43780o.m29103a(eVar, C12569e.m29487a().m29485b(), false);
                eVar.m29316l(i);
                eVar.m29314m(0);
            }
            if (C12668z.this.f43773h != null) {
                C12668z.this.f43773h.m28802a(fArr);
                C12668z.this.f43773h.m28809a(i, eVar);
                C12668z.this.m28965c(eVar.m29331e());
            }
            return 0;
        }

        @Override // com.tencent.liteav.p374e.AbstractC12648m
        /* renamed from: a */
        public void mo28943a(boolean z) {
            if (C12668z.this.f43773h != null) {
                C12668z.this.f43773h.m28803a(z);
            }
        }
    };

    /* renamed from: q */
    private AbstractC12647l f43782q = new AbstractC12647l() { // from class: com.tencent.liteav.e.z.2
        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: a */
        public void mo28490a(int i, C12586e eVar) {
            C12780b.m28439c();
            if (C12668z.this.f43769d != null) {
                C12668z.this.f43769d.m29246a(i, C12668z.this.f43769d.m29247a(), C12668z.this.f43769d.m29233b());
            }
        }

        @Override // com.tencent.liteav.p374e.AbstractC12647l
        /* renamed from: b */
        public int mo28489b(int i, C12586e eVar) {
            return C12668z.this.m28985a(i, eVar.m29315m(), eVar.m29313n(), eVar.m29331e());
        }
    };

    /* renamed from: r */
    private AbstractC12644i f43783r = new AbstractC12644i() { // from class: com.tencent.liteav.e.z.3
        @Override // com.tencent.liteav.p374e.AbstractC12644i
        /* renamed from: a */
        public void mo28488a(C12586e eVar) {
            if (eVar != null && eVar.m29340b() != null) {
                C12780b.m28438d();
                if (!eVar.m29311p() || ((C12575k.m29418a().m29413d() != 2 || !C12668z.this.f43779n.m29079c()) && (C12575k.m29418a().m29413d() != 1 || !C12668z.this.f43768c.m29007q()))) {
                    if (C12668z.this.f43770e != null) {
                        C12668z.this.f43770e.m29192a(eVar);
                    }
                    if (C12668z.this.f43774i != null) {
                        C12668z.this.f43774i.m28892i();
                        return;
                    }
                    return;
                }
                C12668z.this.m28952i();
            }
        }
    };

    /* renamed from: s */
    private AbstractC12646k f43784s = new AbstractC12646k() { // from class: com.tencent.liteav.e.z.4
        @Override // com.tencent.liteav.p374e.AbstractC12646k
        /* renamed from: a */
        public void mo28941a(C12586e eVar) {
            C12780b.m28441a();
            if (C12668z.this.f43769d != null) {
                C12668z.this.f43769d.m29244a(eVar);
            }
        }
    };

    /* renamed from: t */
    private AbstractC12643h f43785t = new AbstractC12643h() { // from class: com.tencent.liteav.e.z.5
        @Override // com.tencent.liteav.p374e.AbstractC12643h
        /* renamed from: a */
        public void mo28940a(C12586e eVar) {
            C12780b.m28440b();
            if (C12668z.this.f43774i != null) {
                C12668z.this.f43774i.m28923a(eVar);
            }
        }
    };

    /* renamed from: u */
    private AbstractC12645j f43786u = new AbstractC12645j() { // from class: com.tencent.liteav.e.z.6
        @Override // com.tencent.liteav.p374e.AbstractC12645j
        /* renamed from: a */
        public void mo28939a(C12586e eVar) {
            if (C12668z.this.f43769d != null) {
                C12668z.this.f43769d.m29232b(eVar);
            }
        }
    };

    /* renamed from: v */
    private Handler f43787v = new Handler(Looper.getMainLooper());

    /* renamed from: w */
    private C12621b.AbstractC12622a f43788w = new C12621b.AbstractC12622a() { // from class: com.tencent.liteav.e.z.9
        @Override // com.tencent.liteav.p374e.C12621b.AbstractC12622a
        /* renamed from: a */
        public void mo28487a(int i) {
            boolean z = false;
            if (C12575k.m29418a().m29413d() == 1 && C12668z.this.f43768c.m29166h()) {
                C12662x xVar = C12668z.this.f43768c;
                if (i <= 5) {
                    z = true;
                }
                xVar.m29038a(z);
            } else if (C12668z.this.f43774i != null) {
                C12680b bVar = C12668z.this.f43774i;
                if (i <= 5) {
                    z = true;
                }
                bVar.m28902c(z);
            }
        }
    };

    /* renamed from: e */
    private C12621b f43770e = new C12621b();

    /* renamed from: f */
    private C12575k f43771f = C12575k.m29418a();

    public C12668z(Context context) {
        this.f43767b = context;
        this.f43769d = new C12603ab(context);
        this.f43769d.m29236a(this.f43781p);
        this.f43772g = C12573i.m29459a();
        this.f43773h = new C12690k(context);
        this.f43772g = C12573i.m29459a();
    }

    /* renamed from: a */
    public void m28975a(String str) {
        TXCLog.m29915i("VideoEditerPreview", "setVideoPath videoPath:" + str);
        if (this.f43768c == null) {
            this.f43768c = new C12662x();
        }
        try {
            this.f43768c.m29173a(str);
            if (this.f43768c.m29166h()) {
                this.f43772g.m29457a(this.f43768c.m29168f());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m28974a(List<Bitmap> list, int i) {
        this.f43779n = new C12651p();
        this.f43779n.m29085a(true);
        this.f43779n.m29086a(list, i);
        this.f43780o = new C12640f(this.f43767b, this.f43779n.m29096a(), this.f43779n.m29084b());
    }

    /* renamed from: a */
    public long m28986a(int i) {
        C12569e.m29487a().m29486a(i);
        C12651p pVar = this.f43779n;
        if (pVar != null) {
            return pVar.m29095a(i);
        }
        return 0L;
    }

    /* renamed from: b */
    public void m28967b(String str) {
        if (this.f43774i == null) {
            this.f43774i = new C12680b();
            this.f43774i.m28929a();
        }
        this.f43774i.m28917a(str);
        this.f43772g.m29451c(this.f43774i.m28893h());
        this.f43774i.m28924a(this.f43772g.m29433n());
        boolean z = false;
        if (C12575k.m29418a().m29413d() == 1) {
            z = this.f43768c.m29166h();
        }
        if (!z) {
            this.f43774i.m28906b(z);
            this.f43774i.m28905c();
        }
    }

    /* renamed from: a */
    public void m28983a(long j, long j2) {
        TXCLog.m29915i("VideoEditerPreview", "setBGMStartTime startTime:" + j + ",endTime:" + j2);
        C12680b bVar = this.f43774i;
        if (bVar != null) {
            bVar.m28925a(j, j2);
        }
    }

    /* renamed from: a */
    public void m28987a(float f) {
        TXCLog.m29915i("VideoEditerPreview", "setVideoVolume volume:" + f);
        C12680b bVar = this.f43774i;
        if (bVar != null) {
            bVar.m28928a(f);
        }
    }

    /* renamed from: b */
    public void m28971b(float f) {
        TXCLog.m29915i("VideoEditerPreview", "setBGMVolume volume:" + f);
        C12680b bVar = this.f43774i;
        if (bVar != null) {
            bVar.m28912b(f);
        }
    }

    /* renamed from: a */
    public void m28973a(boolean z) {
        TXCLog.m29915i("VideoEditerPreview", "setBGMLoop looping:" + z);
        C12680b bVar = this.f43774i;
        if (bVar != null) {
            bVar.m28914a(z);
        }
    }

    /* renamed from: a */
    public void m28984a(long j) {
        TXCLog.m29915i("VideoEditerPreview", "setBGMAtVideoTime videoStartTime:" + j);
        C12680b bVar = this.f43774i;
        if (bVar != null) {
            bVar.m28926a(j);
        }
    }

    /* renamed from: a */
    public void m28988a() {
        C12603ab abVar = this.f43769d;
        if (abVar != null) {
            abVar.m29234a(true);
        }
    }

    /* renamed from: b */
    public void m28969b(long j, long j2) {
        C12651p pVar;
        C12662x xVar;
        if (this.f43771f.m29413d() == 1 && (xVar = this.f43768c) != null) {
            xVar.m29042a(j * 1000, j2 * 1000);
        } else if (this.f43771f.m29413d() == 2 && (pVar = this.f43779n) != null) {
            pVar.m29093a(j, j2);
        }
    }

    /* renamed from: c */
    public void m28964c(long j, long j2) {
        if (this.f43771f.m29413d() == 2) {
            TXCLog.m29916e("VideoEditerPreview", "setRepeateFromTimeToTime, source is picture, not support yet!");
        } else {
            this.f43768c.m29036b(j, j2);
        }
    }

    /* renamed from: a */
    public void m28976a(C12769b.AbstractC12773d dVar) {
        this.f43777l = dVar;
    }

    /* renamed from: a */
    public void m28977a(C12769b.AbstractC12771b bVar) {
        this.f43778m = bVar;
    }

    /* renamed from: a */
    public void m28978a(C12757a.C12763f fVar) {
        synchronized (this) {
            this.f43775j = null;
        }
        if (this.f43771f.m29413d() == 1) {
            m28975a(this.f43771f.f43382a);
            if (C12575k.m29418a().m29412e() != 0) {
                TXCLog.m29916e("VideoEditerPreview", "initWithPreview Video Source illegal : " + this.f43771f.f43382a);
                return;
            }
        }
        C12603ab abVar = this.f43769d;
        if (abVar != null) {
            abVar.m29235a(fVar);
        }
    }

    /* renamed from: b */
    public void m28970b(long j) {
        C12651p pVar;
        C12662x xVar;
        if (this.f43771f.m29413d() == 1 && (xVar = this.f43768c) != null) {
            xVar.m29043a(j);
        } else if (this.f43771f.m29413d() == 2 && (pVar = this.f43779n) != null) {
            pVar.m29094a(j);
        }
    }

    /* renamed from: b */
    public void m28972b() {
        this.f43776k = true;
        TXCLog.m29915i("VideoEditerPreview", "startPlay mStartPlay true,mSurface:" + this.f43775j);
        if (this.f43775j != null) {
            m28956g();
        }
    }

    /* renamed from: c */
    public void m28966c() {
        C12651p pVar;
        C12662x xVar;
        this.f43776k = false;
        TXCLog.m29915i("VideoEditerPreview", "stopPlay mStartPlay false");
        if (this.f43771f.m29413d() == 1 && (xVar = this.f43768c) != null) {
            xVar.m29174a((AbstractC12646k) null);
            this.f43768c.m29175a((AbstractC12643h) null);
            this.f43768c.m29015m();
        } else if (this.f43771f.m29413d() == 2 && (pVar = this.f43779n) != null) {
            pVar.m29074e();
            this.f43779n.m29090a((AbstractC12645j) null);
        }
        C12621b bVar = this.f43770e;
        if (bVar != null) {
            bVar.m29191a((C12621b.AbstractC12622a) null);
            this.f43770e.m29185d();
        }
        C12680b bVar2 = this.f43774i;
        if (bVar2 != null) {
            bVar2.m28901d();
            this.f43774i.m28922a((AbstractC12644i) null);
            this.f43774i.m28913b();
            this.f43774i = null;
        }
        C12603ab abVar = this.f43769d;
        if (abVar != null) {
            abVar.m29223d();
        }
    }

    /* renamed from: d */
    public void m28962d() {
        C12680b bVar;
        C12651p pVar;
        C12662x xVar;
        this.f43776k = true;
        C12603ab abVar = this.f43769d;
        if (abVar != null) {
            abVar.m29234a(false);
        }
        synchronized (this) {
            if (this.f43775j == null) {
                TXCLog.m29915i("VideoEditerPreview", "resumePlay, mSurface is null, ignore!");
                return;
            }
            if (this.f43771f.m29413d() == 1 && (xVar = this.f43768c) != null) {
                xVar.m29011o();
            } else if (this.f43771f.m29413d() == 2 && (pVar = this.f43779n) != null) {
                pVar.m29070g();
            }
            C12621b bVar2 = this.f43770e;
            if (bVar2 != null) {
                bVar2.m29188b();
            }
            C12662x xVar2 = this.f43768c;
            if (xVar2 != null && !xVar2.m29166h() && (bVar = this.f43774i) != null) {
                bVar.m28895g();
            }
        }
    }

    /* renamed from: e */
    public void m28960e() {
        C12680b bVar;
        C12651p pVar;
        C12662x xVar;
        this.f43776k = false;
        if (this.f43771f.m29413d() == 1 && (xVar = this.f43768c) != null) {
            xVar.m29013n();
        } else if (this.f43771f.m29413d() == 2 && (pVar = this.f43779n) != null) {
            pVar.m29072f();
        }
        C12621b bVar2 = this.f43770e;
        if (bVar2 != null) {
            bVar2.m29195a();
        }
        C12662x xVar2 = this.f43768c;
        if (xVar2 != null && !xVar2.m29166h() && (bVar = this.f43774i) != null) {
            bVar.m28897f();
        }
    }

    /* renamed from: f */
    public void m28958f() {
        TXCLog.m29915i("VideoEditerPreview", "release");
        C12662x xVar = this.f43768c;
        if (xVar != null) {
            xVar.mo29019k();
        }
        C12651p pVar = this.f43779n;
        if (pVar != null) {
            pVar.m29067i();
        }
        C12603ab abVar = this.f43769d;
        if (abVar != null) {
            abVar.m29236a((AbstractC12648m) null);
            this.f43769d.m29221e();
        }
        this.f43769d = null;
        this.f43773h = null;
        this.f43781p = null;
        this.f43782q = null;
        this.f43783r = null;
        this.f43784s = null;
        this.f43785t = null;
        this.f43788w = null;
        this.f43775j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m28956g() {
        C12651p pVar;
        TXCLog.m29915i("VideoEditerPreview", "startPlayInternal");
        if (this.f43774i == null) {
            this.f43774i = new C12680b();
            this.f43774i.m28929a();
        }
        this.f43774i.m28922a(this.f43783r);
        this.f43774i.m28910b(m28954h());
        if (this.f43772g.m29435l()) {
            MediaFormat n = this.f43772g.m29433n();
            this.f43774i.m28924a(n);
            if (this.f43771f.m29413d() == 1) {
                this.f43774i.m28906b(this.f43768c.m29166h());
            } else {
                this.f43774i.m28906b(false);
            }
            this.f43774i.m28905c();
            this.f43774i.m28899e();
            this.f43770e.m29193a(n);
        }
        C12588g gVar = new C12588g();
        C12603ab abVar = this.f43769d;
        if (abVar != null) {
            gVar.f43455a = abVar.m29247a();
            gVar.f43456b = this.f43769d.m29233b();
        }
        this.f43773h.m28806a(gVar);
        if (this.f43771f.m29413d() == 1 && this.f43768c != null) {
            synchronized (this) {
                this.f43768c.m29177a(this.f43775j);
            }
            this.f43768c.m29174a(this.f43784s);
            this.f43768c.m29175a(this.f43785t);
            this.f43768c.m29017l();
        } else if (this.f43771f.m29413d() == 2 && (pVar = this.f43779n) != null) {
            pVar.m29090a(this.f43786u);
            this.f43779n.m29076d();
        }
        this.f43770e.m29191a(this.f43788w);
        this.f43770e.m29186c();
        C12603ab abVar2 = this.f43769d;
        if (abVar2 != null) {
            abVar2.m29234a(false);
            this.f43769d.m29226c();
        }
        C12780b.m28434h();
    }

    /* renamed from: h */
    private long m28954h() {
        C12567c a = C12567c.m29503a();
        long e = a.m29497e() - a.m29498d();
        TXCLog.m29917d("VideoEditerPreview", "calculatePlayDuration playDurationUs : " + e);
        if (!C12686g.m28851a().m28845c()) {
            return e;
        }
        long b = C12686g.m28851a().m28846b(e);
        TXCLog.m29917d("VideoEditerPreview", "calculatePlayDuration after Speed playDurationUs : " + b);
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m28985a(int i, int i2, int i3, long j) {
        C12769b.AbstractC12771b bVar = this.f43778m;
        return bVar != null ? bVar.mo26413a(i, i2, i3, j) : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m28952i() {
        this.f43787v.post(new Runnable() { // from class: com.tencent.liteav.e.z.7
            @Override // java.lang.Runnable
            public void run() {
                if (C12668z.this.f43777l != null) {
                    C12668z.this.f43777l.mo26409a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m28965c(final long j) {
        this.f43787v.post(new Runnable() { // from class: com.tencent.liteav.e.z.8
            @Override // java.lang.Runnable
            public void run() {
                if (C12668z.this.f43777l != null) {
                    C12668z.this.f43777l.mo26408a((int) j);
                }
            }
        });
    }
}
