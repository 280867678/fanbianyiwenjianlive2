package com.tencent.liteav.p375f;

import android.graphics.Bitmap;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12571g;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12590i;
import com.tencent.liteav.p374e.AbstractC12656t;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p379j.C12779a;
import com.tencent.liteav.p379j.C12783e;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.f.j */
/* loaded from: classes5.dex */
public class C12689j {

    /* renamed from: c */
    private static C12689j f43954c;

    /* renamed from: a */
    public C12586e f43955a;

    /* renamed from: b */
    public C12586e f43956b;

    /* renamed from: d */
    private C12590i f43957d;

    /* renamed from: e */
    private float f43958e;

    /* renamed from: f */
    private List<C12757a.C12767j> f43959f;

    /* renamed from: g */
    private AbstractC12656t f43960g;

    /* renamed from: h */
    private int f43961h;

    /* renamed from: i */
    private int f43962i;

    /* renamed from: j */
    private int f43963j;

    /* renamed from: k */
    private int f43964k;

    /* renamed from: l */
    private int f43965l;

    /* renamed from: m */
    private boolean f43966m;

    /* renamed from: n */
    private boolean f43967n;

    /* renamed from: o */
    private boolean f43968o;

    /* renamed from: a */
    public static C12689j m28824a() {
        if (f43954c == null) {
            f43954c = new C12689j();
        }
        return f43954c;
    }

    private C12689j() {
        m28814i();
    }

    /* renamed from: a */
    public void m28823a(C12590i iVar) {
        this.f43957d = iVar;
    }

    /* renamed from: b */
    public boolean m28821b() {
        return this.f43957d != null;
    }

    /* renamed from: a */
    public void m28822a(AbstractC12656t tVar) {
        this.f43960g = tVar;
    }

    /* renamed from: c */
    public long m28820c() {
        return this.f43957d.m29300a() * 1000 * 1000;
    }

    /* renamed from: d */
    public void m28819d() {
        int a;
        this.f43968o = C12573i.m29459a().m29435l();
        C12590i iVar = this.f43957d;
        if (!(iVar == null || this.f43955a == null || (a = iVar.m29300a()) == 0)) {
            this.f43964k = this.f43955a.m29323i() * a;
            this.f43965l = 0;
            this.f43958e = 0.0f;
            m28818e();
            if (this.f43968o) {
                C12586e eVar = this.f43956b;
                if (eVar != null) {
                    this.f43962i = (eVar.m29327g() * 1000) / ((this.f43956b.m29319k() * 2) * this.f43956b.m29321j());
                    this.f43961h = (a * 1000) / this.f43962i;
                    this.f43963j = 0;
                    for (int i = 0; i < this.f43961h; i++) {
                        m28816g();
                    }
                } else {
                    return;
                }
            }
            m28817f();
        }
    }

    /* renamed from: e */
    public void m28818e() {
        Bitmap c = this.f43957d.m29298c();
        C12757a.C12764g d = this.f43957d.m29297d();
        int a = this.f43957d.m29300a();
        if (!(c == null || c.isRecycled() || d == null || a == 0)) {
            ArrayList arrayList = new ArrayList();
            int i = a * this.f43955a.m29323i();
            long a2 = C12783e.m28429a(this.f43955a) / 1000;
            int i2 = 255 / i;
            int i3 = 100;
            for (int i4 = 0; i4 < i; i4++) {
                i3 += i2;
                if (i3 >= 255) {
                    i3 = 255;
                }
                Bitmap a3 = C12779a.m28446a(c, i3);
                C12757a.C12767j jVar = new C12757a.C12767j();
                jVar.f44378b = d;
                jVar.f44377a = a3;
                jVar.f44379c = a2;
                jVar.f44380d = a2 + (1000 / this.f43955a.m29323i());
                arrayList.add(jVar);
                a2 = jVar.f44380d;
            }
            this.f43959f = arrayList;
        }
    }

    /* renamed from: f */
    public void m28817f() {
        long j;
        int i;
        if (!this.f43967n) {
            if (this.f43965l >= this.f43964k - 1) {
                this.f43967n = true;
                TXCLog.m29917d("TailWaterMarkChain", "===insertTailVideoFrame===mEndAudio:" + this.f43966m + ",mHasAudioTrack:" + this.f43968o);
                if (!this.f43968o) {
                    m28811l();
                } else if (this.f43966m) {
                    m28812k();
                }
            } else {
                C12586e eVar = new C12586e(this.f43955a.m29348a(), this.f43955a.m29340b(), this.f43955a.m29312o());
                eVar.m29346a(this.f43955a.m29337c());
                eVar.m29339b(this.f43955a.m29334d());
                eVar.m29330e(this.f43955a.m29325h());
                eVar.m29328f(this.f43955a.m29323i());
                eVar.m29326g(this.f43955a.m29321j());
                if (eVar.m29325h() == 90 || eVar.m29325h() == 270) {
                    eVar.m29320j(this.f43955a.m29313n());
                    eVar.m29318k(this.f43955a.m29315m());
                } else {
                    eVar.m29320j(this.f43955a.m29315m());
                    eVar.m29318k(this.f43955a.m29313n());
                }
                if (C12571g.m29480a().m29478b()) {
                    j = this.f43955a.m29306u();
                    i = ((this.f43965l + 1) * 1000) / this.f43955a.m29323i();
                } else {
                    j = this.f43955a.m29307t();
                    i = ((this.f43965l + 1) * 1000) / this.f43955a.m29323i();
                }
                long j2 = j + (i * 1000);
                eVar.m29345a(j2);
                eVar.m29338b(j2);
                eVar.m29335c(j2);
                eVar.m29341a(true);
                this.f43958e += 10.0f / this.f43964k;
                eVar.m29347a(this.f43958e);
                eVar.m29336c(this.f43955a.m29329f());
                eVar.m29314m(this.f43955a.m29302y());
                eVar.m29342a(this.f43955a.m29304w());
                this.f43965l++;
                TXCLog.m29917d("TailWaterMarkChain", "===insertTailVideoFrame===mVideoIndex:" + this.f43965l + ",time:" + eVar.m29307t());
                AbstractC12656t tVar = this.f43960g;
                if (tVar != null) {
                    tVar.mo29059b(eVar);
                }
            }
        }
    }

    /* renamed from: g */
    public void m28816g() {
        if (!this.f43966m) {
            if (this.f43963j >= this.f43961h - 1) {
                this.f43966m = true;
                if (this.f43967n) {
                    m28812k();
                    return;
                }
                return;
            }
            this.f43956b.m29343a(ByteBuffer.allocate(this.f43956b.m29327g()));
            C12586e eVar = new C12586e(this.f43956b.m29348a(), this.f43956b.m29340b(), this.f43956b.m29312o());
            eVar.m29346a(this.f43956b.m29337c());
            eVar.m29339b(this.f43956b.m29334d());
            eVar.m29326g(this.f43956b.m29321j());
            eVar.m29324h(this.f43956b.m29319k());
            long e = this.f43956b.m29331e() + (this.f43962i * (this.f43963j + 1) * 1000);
            eVar.m29345a(e);
            eVar.m29338b(e);
            eVar.m29335c(e);
            eVar.m29341a(true);
            eVar.m29336c(this.f43956b.m29329f());
            this.f43963j++;
            TXCLog.m29917d("TailWaterMarkChain", "===insertTailAudioFrame===mAudioIndex:" + this.f43963j + ",time:" + eVar.m29331e());
            AbstractC12656t tVar = this.f43960g;
            if (tVar != null) {
                tVar.mo29060a(eVar);
            }
        }
    }

    /* renamed from: k */
    private void m28812k() {
        TXCLog.m29917d("TailWaterMarkChain", "===insertAudioTailFrame===");
        this.f43956b.m29343a(ByteBuffer.allocate(this.f43956b.m29327g()));
        C12586e eVar = new C12586e(this.f43956b.m29348a(), this.f43956b.m29340b(), this.f43956b.m29312o());
        eVar.m29346a(this.f43956b.m29337c());
        eVar.m29339b(this.f43956b.m29334d());
        eVar.m29326g(this.f43956b.m29321j());
        eVar.m29324h(this.f43956b.m29319k());
        long e = this.f43956b.m29331e() + (this.f43962i * (this.f43963j + 1) * 1000);
        eVar.m29345a(e);
        eVar.m29338b(e);
        eVar.m29335c(e);
        eVar.m29341a(true);
        eVar.m29336c(4);
        this.f43963j++;
        AbstractC12656t tVar = this.f43960g;
        if (tVar != null) {
            tVar.mo29060a(eVar);
        }
    }

    /* renamed from: l */
    private void m28811l() {
        long j;
        int i;
        TXCLog.m29917d("TailWaterMarkChain", "===insertVideoTailVFrame===, lastVideoFrame = " + this.f43955a);
        C12586e eVar = this.f43955a;
        if (eVar != null) {
            C12586e eVar2 = new C12586e(eVar.m29348a(), this.f43955a.m29340b(), this.f43955a.m29312o());
            eVar2.m29346a(this.f43955a.m29337c());
            eVar2.m29339b(this.f43955a.m29334d());
            eVar2.m29330e(this.f43955a.m29325h());
            eVar2.m29328f(this.f43955a.m29323i());
            eVar2.m29326g(this.f43955a.m29321j());
            if (eVar2.m29325h() == 90 || eVar2.m29325h() == 270) {
                eVar2.m29320j(this.f43955a.m29313n());
                eVar2.m29318k(this.f43955a.m29315m());
            } else {
                eVar2.m29320j(this.f43955a.m29315m());
                eVar2.m29318k(this.f43955a.m29313n());
            }
            if (C12571g.m29480a().m29478b()) {
                j = this.f43955a.m29306u();
                i = ((this.f43965l + 1) * 1000) / this.f43955a.m29323i();
            } else {
                j = this.f43955a.m29307t();
                i = ((this.f43965l + 1) * 1000) / this.f43955a.m29323i();
            }
            long j2 = j + (i * 1000);
            eVar2.m29345a(j2);
            eVar2.m29338b(j2);
            eVar2.m29335c(j2);
            eVar2.m29341a(true);
            eVar2.m29336c(4);
            eVar2.m29314m(this.f43955a.m29302y());
            this.f43958e += 10.0f / this.f43964k;
            eVar2.m29347a(this.f43958e);
            this.f43965l++;
            TXCLog.m29917d("TailWaterMarkChain", "===insertVideoTailVFrame===mVideoIndex:" + this.f43965l + ",time:" + eVar2.m29307t() + ",flag:" + eVar2.m29329f());
            AbstractC12656t tVar = this.f43960g;
            if (tVar != null) {
                tVar.mo29059b(eVar2);
            }
        }
    }

    /* renamed from: h */
    public List<C12757a.C12767j> m28815h() {
        return this.f43959f;
    }

    /* renamed from: i */
    public void m28814i() {
        List<C12757a.C12767j> list = this.f43959f;
        if (list != null) {
            for (C12757a.C12767j jVar : list) {
                if (!(jVar == null || jVar.f44377a == null || jVar.f44377a.isRecycled())) {
                    jVar.f44377a.recycle();
                    jVar.f44377a = null;
                }
            }
            this.f43959f.clear();
        }
        this.f43959f = null;
        C12590i iVar = this.f43957d;
        if (iVar != null) {
            iVar.mo29299b();
        }
        this.f43957d = null;
        this.f43955a = null;
        this.f43956b = null;
        this.f43958e = 0.0f;
        this.f43963j = 0;
        this.f43965l = 0;
        this.f43961h = 0;
        this.f43964k = 0;
        this.f43966m = false;
        this.f43967n = false;
    }

    /* renamed from: j */
    public boolean m28813j() {
        if (this.f43968o) {
            return this.f43967n && this.f43966m;
        }
        return this.f43967n;
    }
}
