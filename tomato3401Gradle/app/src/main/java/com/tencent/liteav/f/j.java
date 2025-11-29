package com.tencent.liteav.f;

import android.graphics.Bitmap;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.g;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.i;
import com.tencent.liteav.e.t;
import com.tencent.liteav.i.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TailWaterMarkChain.java */
/* loaded from: classes3.dex */
public class j {
    private static j c;

    /* renamed from: a  reason: collision with root package name */
    public e f1108a;

    /* renamed from: b  reason: collision with root package name */
    public e f1109b;
    private i d;
    private float e;
    private List<a.j> f;
    private t g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;
    private boolean o;

    public static j a() {
        if (c == null) {
            c = new j();
        }
        return c;
    }

    private j() {
        i();
    }

    public void a(i iVar) {
        this.d = iVar;
    }

    public boolean b() {
        return this.d != null;
    }

    public void a(t tVar) {
        this.g = tVar;
    }

    public long c() {
        return this.d.a() * 1000 * 1000;
    }

    public void d() {
        int a2;
        this.o = com.tencent.liteav.c.i.a().l();
        i iVar = this.d;
        if (!(iVar == null || this.f1108a == null || (a2 = iVar.a()) == 0)) {
            this.k = this.f1108a.i() * a2;
            this.l = 0;
            this.e = 0.0f;
            e();
            if (this.o) {
                e eVar = this.f1109b;
                if (eVar != null) {
                    this.i = (eVar.g() * 1000) / ((this.f1109b.k() * 2) * this.f1109b.j());
                    this.h = (a2 * 1000) / this.i;
                    this.j = 0;
                    for (int i = 0; i < this.h; i++) {
                        g();
                    }
                } else {
                    return;
                }
            }
            f();
        }
    }

    public void e() {
        Bitmap c2 = this.d.c();
        a.g d = this.d.d();
        int a2 = this.d.a();
        if (!(c2 == null || c2.isRecycled() || d == null || a2 == 0)) {
            ArrayList arrayList = new ArrayList();
            int i = a2 * this.f1108a.i();
            long a3 = com.tencent.liteav.j.e.a(this.f1108a) / 1000;
            int i2 = 255 / i;
            int i3 = 100;
            for (int i4 = 0; i4 < i; i4++) {
                i3 += i2;
                if (i3 >= 255) {
                    i3 = 255;
                }
                Bitmap a4 = com.tencent.liteav.j.a.a(c2, i3);
                a.j jVar = new a.j();
                jVar.f1220b = d;
                jVar.f1219a = a4;
                jVar.c = a3;
                jVar.d = a3 + (1000 / this.f1108a.i());
                arrayList.add(jVar);
                a3 = jVar.d;
            }
            this.f = arrayList;
        }
    }

    public void f() {
        long j;
        int i;
        if (!this.n) {
            if (this.l >= this.k - 1) {
                this.n = true;
                TXCLog.d("TailWaterMarkChain", "===insertTailVideoFrame===mEndAudio:" + this.m + ",mHasAudioTrack:" + this.o);
                if (!this.o) {
                    l();
                } else if (this.m) {
                    k();
                }
            } else {
                e eVar = new e(this.f1108a.a(), this.f1108a.b(), this.f1108a.o());
                eVar.a(this.f1108a.c());
                eVar.b(this.f1108a.d());
                eVar.e(this.f1108a.h());
                eVar.f(this.f1108a.i());
                eVar.g(this.f1108a.j());
                if (eVar.h() == 90 || eVar.h() == 270) {
                    eVar.j(this.f1108a.n());
                    eVar.k(this.f1108a.m());
                } else {
                    eVar.j(this.f1108a.m());
                    eVar.k(this.f1108a.n());
                }
                if (g.a().b()) {
                    j = this.f1108a.u();
                    i = ((this.l + 1) * 1000) / this.f1108a.i();
                } else {
                    j = this.f1108a.t();
                    i = ((this.l + 1) * 1000) / this.f1108a.i();
                }
                long j2 = j + (i * 1000);
                eVar.a(j2);
                eVar.b(j2);
                eVar.c(j2);
                eVar.a(true);
                this.e += 10.0f / this.k;
                eVar.a(this.e);
                eVar.c(this.f1108a.f());
                eVar.m(this.f1108a.y());
                eVar.a(this.f1108a.w());
                this.l++;
                TXCLog.d("TailWaterMarkChain", "===insertTailVideoFrame===mVideoIndex:" + this.l + ",time:" + eVar.t());
                t tVar = this.g;
                if (tVar != null) {
                    tVar.b(eVar);
                }
            }
        }
    }

    public void g() {
        if (!this.m) {
            if (this.j >= this.h - 1) {
                this.m = true;
                if (this.n) {
                    k();
                    return;
                }
                return;
            }
            this.f1109b.a(ByteBuffer.allocate(this.f1109b.g()));
            e eVar = new e(this.f1109b.a(), this.f1109b.b(), this.f1109b.o());
            eVar.a(this.f1109b.c());
            eVar.b(this.f1109b.d());
            eVar.g(this.f1109b.j());
            eVar.h(this.f1109b.k());
            long e = this.f1109b.e() + (this.i * (this.j + 1) * 1000);
            eVar.a(e);
            eVar.b(e);
            eVar.c(e);
            eVar.a(true);
            eVar.c(this.f1109b.f());
            this.j++;
            TXCLog.d("TailWaterMarkChain", "===insertTailAudioFrame===mAudioIndex:" + this.j + ",time:" + eVar.e());
            t tVar = this.g;
            if (tVar != null) {
                tVar.a(eVar);
            }
        }
    }

    private void k() {
        TXCLog.d("TailWaterMarkChain", "===insertAudioTailFrame===");
        this.f1109b.a(ByteBuffer.allocate(this.f1109b.g()));
        e eVar = new e(this.f1109b.a(), this.f1109b.b(), this.f1109b.o());
        eVar.a(this.f1109b.c());
        eVar.b(this.f1109b.d());
        eVar.g(this.f1109b.j());
        eVar.h(this.f1109b.k());
        long e = this.f1109b.e() + (this.i * (this.j + 1) * 1000);
        eVar.a(e);
        eVar.b(e);
        eVar.c(e);
        eVar.a(true);
        eVar.c(4);
        this.j++;
        t tVar = this.g;
        if (tVar != null) {
            tVar.a(eVar);
        }
    }

    private void l() {
        long j;
        int i;
        TXCLog.d("TailWaterMarkChain", "===insertVideoTailVFrame===, lastVideoFrame = " + this.f1108a);
        e eVar = this.f1108a;
        if (eVar != null) {
            e eVar2 = new e(eVar.a(), this.f1108a.b(), this.f1108a.o());
            eVar2.a(this.f1108a.c());
            eVar2.b(this.f1108a.d());
            eVar2.e(this.f1108a.h());
            eVar2.f(this.f1108a.i());
            eVar2.g(this.f1108a.j());
            if (eVar2.h() == 90 || eVar2.h() == 270) {
                eVar2.j(this.f1108a.n());
                eVar2.k(this.f1108a.m());
            } else {
                eVar2.j(this.f1108a.m());
                eVar2.k(this.f1108a.n());
            }
            if (g.a().b()) {
                j = this.f1108a.u();
                i = ((this.l + 1) * 1000) / this.f1108a.i();
            } else {
                j = this.f1108a.t();
                i = ((this.l + 1) * 1000) / this.f1108a.i();
            }
            long j2 = j + (i * 1000);
            eVar2.a(j2);
            eVar2.b(j2);
            eVar2.c(j2);
            eVar2.a(true);
            eVar2.c(4);
            eVar2.m(this.f1108a.y());
            this.e += 10.0f / this.k;
            eVar2.a(this.e);
            this.l++;
            TXCLog.d("TailWaterMarkChain", "===insertVideoTailVFrame===mVideoIndex:" + this.l + ",time:" + eVar2.t() + ",flag:" + eVar2.f());
            t tVar = this.g;
            if (tVar != null) {
                tVar.b(eVar2);
            }
        }
    }

    public List<a.j> h() {
        return this.f;
    }

    public void i() {
        Bitmap bitmap;
        List<a.j> list = this.f;
        if (list != null) {
            for (a.j jVar : list) {
                if (!(jVar == null || (bitmap = jVar.f1219a) == null || bitmap.isRecycled())) {
                    jVar.f1219a.recycle();
                    jVar.f1219a = null;
                }
            }
            this.f.clear();
        }
        this.f = null;
        i iVar = this.d;
        if (iVar != null) {
            iVar.b();
        }
        this.d = null;
        this.f1108a = null;
        this.f1109b = null;
        this.e = 0.0f;
        this.j = 0;
        this.l = 0;
        this.h = 0;
        this.k = 0;
        this.m = false;
        this.n = false;
    }

    public boolean j() {
        if (this.o) {
            return this.n && this.m;
        }
        return this.n;
    }
}
