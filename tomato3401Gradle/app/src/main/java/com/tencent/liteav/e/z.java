package com.tencent.liteav.e;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.c.c;
import com.tencent.liteav.c.i;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.e.b;
import com.tencent.liteav.f.b;
import com.tencent.liteav.f.k;
import com.tencent.liteav.i.a;
import com.tencent.liteav.i.b;
import java.io.IOException;
import java.util.List;

/* compiled from: VideoEditerPreview.java */
/* loaded from: classes3.dex */
public class z {

    /* renamed from: b  reason: collision with root package name */
    private Context f1084b;
    private x c;
    private ab d;
    private i g;
    private k h;
    private b i;
    private Surface j;
    private boolean k;
    private b.d l;
    private b.AbstractC0084b m;
    private p n;
    private f o;

    /* renamed from: a  reason: collision with root package name */
    private final String f1083a = "VideoEditerPreview";
    private m p = new m() { // from class: com.tencent.liteav.e.z.1
        @Override // com.tencent.liteav.e.m
        public void a(Surface surface) {
            TXCLog.i("VideoEditerPreview", "onSurfaceTextureAvailable surface:" + surface + ", mStartPlay = " + z.this.k);
            synchronized (this) {
                z.this.j = surface;
            }
            if (z.this.h != null) {
                z.this.h.a();
                z.this.h.b();
                z.this.h.a(z.this.q);
            }
            if (z.this.k) {
                z.this.g();
            }
        }

        @Override // com.tencent.liteav.e.m
        public void a(int i, int i2) {
            if (z.this.h != null) {
                g gVar = new g();
                gVar.f1001a = i;
                gVar.f1002b = i2;
                z.this.h.a(gVar);
            }
        }

        @Override // com.tencent.liteav.e.m
        public void b(Surface surface) {
            TXCLog.i("VideoEditerPreview", "onSurfaceTextureDestroy surface:" + surface);
            synchronized (this) {
                if (z.this.j == surface) {
                    z.this.j = null;
                }
            }
            if (z.this.h != null) {
                z.this.h.c();
                z.this.h.d();
                z.this.h.a((l) null);
            }
            if (z.this.o != null) {
                z.this.o.a();
            }
        }

        @Override // com.tencent.liteav.e.m
        public int a(int i, float[] fArr, e eVar) {
            if (eVar.p()) {
                z.this.i();
                return 0;
            }
            if (z.this.o != null) {
                i = z.this.o.a(eVar, com.tencent.liteav.c.e.a().b(), false);
                eVar.l(i);
                eVar.m(0);
            }
            if (z.this.h != null) {
                z.this.h.a(fArr);
                z.this.h.a(i, eVar);
                z.this.c(eVar.e());
            }
            return 0;
        }

        @Override // com.tencent.liteav.e.m
        public void a(boolean z) {
            if (z.this.h != null) {
                z.this.h.a(z);
            }
        }
    };
    private l q = new l() { // from class: com.tencent.liteav.e.z.2
        @Override // com.tencent.liteav.e.l
        public void a(int i, e eVar) {
            com.tencent.liteav.j.b.c();
            if (z.this.d != null) {
                z.this.d.a(i, z.this.d.a(), z.this.d.b());
            }
        }

        @Override // com.tencent.liteav.e.l
        public int b(int i, e eVar) {
            return z.this.a(i, eVar.m(), eVar.n(), eVar.e());
        }
    };
    private i r = new i() { // from class: com.tencent.liteav.e.z.3
        @Override // com.tencent.liteav.e.i
        public void a(e eVar) {
            if (eVar != null && eVar.b() != null) {
                com.tencent.liteav.j.b.d();
                if (!eVar.p() || ((com.tencent.liteav.c.k.a().d() != 2 || !z.this.n.c()) && (com.tencent.liteav.c.k.a().d() != 1 || !z.this.c.q()))) {
                    if (z.this.e != null) {
                        z.this.e.a(eVar);
                    }
                    if (z.this.i != null) {
                        z.this.i.i();
                        return;
                    }
                    return;
                }
                z.this.i();
            }
        }
    };
    private k s = new k() { // from class: com.tencent.liteav.e.z.4
        @Override // com.tencent.liteav.e.k
        public void a(e eVar) {
            com.tencent.liteav.j.b.a();
            if (z.this.d != null) {
                z.this.d.a(eVar);
            }
        }
    };
    private h t = new h() { // from class: com.tencent.liteav.e.z.5
        @Override // com.tencent.liteav.e.h
        public void a(e eVar) {
            com.tencent.liteav.j.b.b();
            if (z.this.i != null) {
                z.this.i.a(eVar);
            }
        }
    };
    private j u = new j() { // from class: com.tencent.liteav.e.z.6
        @Override // com.tencent.liteav.e.j
        public void a(e eVar) {
            if (z.this.d != null) {
                z.this.d.b(eVar);
            }
        }
    };
    private Handler v = new Handler(Looper.getMainLooper());
    private b.a w = new b.a() { // from class: com.tencent.liteav.e.z.9
        @Override // com.tencent.liteav.e.b.a
        public void a(int i) {
            boolean z = false;
            if (com.tencent.liteav.c.k.a().d() == 1 && z.this.c.h()) {
                x xVar = z.this.c;
                if (i <= 5) {
                    z = true;
                }
                xVar.a(z);
            } else if (z.this.i != null) {
                com.tencent.liteav.f.b bVar = z.this.i;
                if (i <= 5) {
                    z = true;
                }
                bVar.c(z);
            }
        }
    };
    private b e = new b();
    private com.tencent.liteav.c.k f = com.tencent.liteav.c.k.a();

    public z(Context context) {
        this.f1084b = context;
        this.d = new ab(context);
        this.d.a(this.p);
        this.g = i.a();
        this.h = new k(context);
        this.g = i.a();
    }

    public void a(String str) {
        TXCLog.i("VideoEditerPreview", "setVideoPath videoPath:" + str);
        if (this.c == null) {
            this.c = new x();
        }
        try {
            this.c.a(str);
            if (this.c.h()) {
                this.g.a(this.c.f());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(List<Bitmap> list, int i) {
        this.n = new p();
        this.n.a(true);
        this.n.a(list, i);
        this.o = new f(this.f1084b, this.n.a(), this.n.b());
    }

    public long a(int i) {
        com.tencent.liteav.c.e.a().a(i);
        p pVar = this.n;
        if (pVar != null) {
            return pVar.a(i);
        }
        return 0L;
    }

    public void b(String str) {
        if (this.i == null) {
            this.i = new com.tencent.liteav.f.b();
            this.i.a();
        }
        this.i.a(str);
        this.g.c(this.i.h());
        this.i.a(this.g.n());
        boolean z = false;
        if (com.tencent.liteav.c.k.a().d() == 1) {
            z = this.c.h();
        }
        if (!z) {
            this.i.b(z);
            this.i.c();
        }
    }

    public void a(long j, long j2) {
        TXCLog.i("VideoEditerPreview", "setBGMStartTime startTime:" + j + ",endTime:" + j2);
        com.tencent.liteav.f.b bVar = this.i;
        if (bVar != null) {
            bVar.a(j, j2);
        }
    }

    public void a(float f) {
        TXCLog.i("VideoEditerPreview", "setVideoVolume volume:" + f);
        com.tencent.liteav.f.b bVar = this.i;
        if (bVar != null) {
            bVar.a(f);
        }
    }

    public void b(float f) {
        TXCLog.i("VideoEditerPreview", "setBGMVolume volume:" + f);
        com.tencent.liteav.f.b bVar = this.i;
        if (bVar != null) {
            bVar.b(f);
        }
    }

    public void a(boolean z) {
        TXCLog.i("VideoEditerPreview", "setBGMLoop looping:" + z);
        com.tencent.liteav.f.b bVar = this.i;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    public void a(long j) {
        TXCLog.i("VideoEditerPreview", "setBGMAtVideoTime videoStartTime:" + j);
        com.tencent.liteav.f.b bVar = this.i;
        if (bVar != null) {
            bVar.a(j);
        }
    }

    public void a() {
        ab abVar = this.d;
        if (abVar != null) {
            abVar.a(true);
        }
    }

    public void b(long j, long j2) {
        p pVar;
        x xVar;
        if (this.f.d() == 1 && (xVar = this.c) != null) {
            xVar.a(j * 1000, j2 * 1000);
        } else if (this.f.d() == 2 && (pVar = this.n) != null) {
            pVar.a(j, j2);
        }
    }

    public void c(long j, long j2) {
        if (this.f.d() == 2) {
            TXCLog.e("VideoEditerPreview", "setRepeateFromTimeToTime, source is picture, not support yet!");
        } else {
            this.c.b(j, j2);
        }
    }

    public void a(b.d dVar) {
        this.l = dVar;
    }

    public void a(b.AbstractC0084b bVar) {
        this.m = bVar;
    }

    public void a(a.f fVar) {
        synchronized (this) {
            this.j = null;
        }
        if (this.f.d() == 1) {
            a(this.f.f979a);
            if (com.tencent.liteav.c.k.a().e() != 0) {
                TXCLog.e("VideoEditerPreview", "initWithPreview Video Source illegal : " + this.f.f979a);
                return;
            }
        }
        ab abVar = this.d;
        if (abVar != null) {
            abVar.a(fVar);
        }
    }

    public void b(long j) {
        p pVar;
        x xVar;
        if (this.f.d() == 1 && (xVar = this.c) != null) {
            xVar.a(j);
        } else if (this.f.d() == 2 && (pVar = this.n) != null) {
            pVar.a(j);
        }
    }

    public void b() {
        this.k = true;
        TXCLog.i("VideoEditerPreview", "startPlay mStartPlay true,mSurface:" + this.j);
        if (this.j != null) {
            g();
        }
    }

    public void c() {
        p pVar;
        x xVar;
        this.k = false;
        TXCLog.i("VideoEditerPreview", "stopPlay mStartPlay false");
        if (this.f.d() == 1 && (xVar = this.c) != null) {
            xVar.a((k) null);
            this.c.a((h) null);
            this.c.m();
        } else if (this.f.d() == 2 && (pVar = this.n) != null) {
            pVar.e();
            this.n.a((j) null);
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.a((b.a) null);
            this.e.d();
        }
        com.tencent.liteav.f.b bVar2 = this.i;
        if (bVar2 != null) {
            bVar2.d();
            this.i.a((i) null);
            this.i.b();
            this.i = null;
        }
        ab abVar = this.d;
        if (abVar != null) {
            abVar.d();
        }
    }

    public void d() {
        com.tencent.liteav.f.b bVar;
        p pVar;
        x xVar;
        this.k = true;
        ab abVar = this.d;
        if (abVar != null) {
            abVar.a(false);
        }
        synchronized (this) {
            if (this.j == null) {
                TXCLog.i("VideoEditerPreview", "resumePlay, mSurface is null, ignore!");
                return;
            }
            if (this.f.d() == 1 && (xVar = this.c) != null) {
                xVar.o();
            } else if (this.f.d() == 2 && (pVar = this.n) != null) {
                pVar.g();
            }
            b bVar2 = this.e;
            if (bVar2 != null) {
                bVar2.b();
            }
            x xVar2 = this.c;
            if (xVar2 != null && !xVar2.h() && (bVar = this.i) != null) {
                bVar.g();
            }
        }
    }

    public void e() {
        com.tencent.liteav.f.b bVar;
        p pVar;
        x xVar;
        this.k = false;
        if (this.f.d() == 1 && (xVar = this.c) != null) {
            xVar.n();
        } else if (this.f.d() == 2 && (pVar = this.n) != null) {
            pVar.f();
        }
        b bVar2 = this.e;
        if (bVar2 != null) {
            bVar2.a();
        }
        x xVar2 = this.c;
        if (xVar2 != null && !xVar2.h() && (bVar = this.i) != null) {
            bVar.f();
        }
    }

    public void f() {
        TXCLog.i("VideoEditerPreview", "release");
        x xVar = this.c;
        if (xVar != null) {
            xVar.k();
        }
        p pVar = this.n;
        if (pVar != null) {
            pVar.i();
        }
        ab abVar = this.d;
        if (abVar != null) {
            abVar.a((m) null);
            this.d.e();
        }
        this.d = null;
        this.h = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.w = null;
        this.j = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        p pVar;
        TXCLog.i("VideoEditerPreview", "startPlayInternal");
        if (this.i == null) {
            this.i = new com.tencent.liteav.f.b();
            this.i.a();
        }
        this.i.a(this.r);
        this.i.b(h());
        if (this.g.l()) {
            MediaFormat n = this.g.n();
            this.i.a(n);
            if (this.f.d() == 1) {
                this.i.b(this.c.h());
            } else {
                this.i.b(false);
            }
            this.i.c();
            this.i.e();
            this.e.a(n);
        }
        g gVar = new g();
        ab abVar = this.d;
        if (abVar != null) {
            gVar.f1001a = abVar.a();
            gVar.f1002b = this.d.b();
        }
        this.h.a(gVar);
        if (this.f.d() == 1 && this.c != null) {
            synchronized (this) {
                this.c.a(this.j);
            }
            this.c.a(this.s);
            this.c.a(this.t);
            this.c.l();
        } else if (this.f.d() == 2 && (pVar = this.n) != null) {
            pVar.a(this.u);
            this.n.d();
        }
        this.e.a(this.w);
        this.e.c();
        ab abVar2 = this.d;
        if (abVar2 != null) {
            abVar2.a(false);
            this.d.c();
        }
        com.tencent.liteav.j.b.h();
    }

    private long h() {
        c a2 = c.a();
        long e = a2.e() - a2.d();
        TXCLog.d("VideoEditerPreview", "calculatePlayDuration playDurationUs : " + e);
        if (!com.tencent.liteav.f.g.a().c()) {
            return e;
        }
        long b2 = com.tencent.liteav.f.g.a().b(e);
        TXCLog.d("VideoEditerPreview", "calculatePlayDuration after Speed playDurationUs : " + b2);
        return b2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(int i, int i2, int i3, long j) {
        b.AbstractC0084b bVar = this.m;
        return bVar != null ? bVar.a(i, i2, i3, j) : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.v.post(new Runnable() { // from class: com.tencent.liteav.e.z.7
            @Override // java.lang.Runnable
            public void run() {
                if (z.this.l != null) {
                    z.this.l.a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final long j) {
        this.v.post(new Runnable() { // from class: com.tencent.liteav.e.z.8
            @Override // java.lang.Runnable
            public void run() {
                if (z.this.l != null) {
                    z.this.l.a((int) j);
                }
            }
        });
    }
}
