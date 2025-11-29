package com.gg.ssp.video.videoview;

import android.os.Bundle;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.gg.ssp.video.videoview.a.d;
import com.gg.ssp.video.videoview.c.c;
import com.gg.ssp.video.videoview.e.b;
import com.gg.ssp.video.videoview.e.l;
import com.gg.ssp.video.videoview.e.n;

/* compiled from: AVPlayer */
public final class a implements b {
    private final String a;
    private com.gg.ssp.video.videoview.e.a b;
    private com.gg.ssp.video.videoview.b.a c;
    private c d;
    private com.gg.ssp.video.videoview.c.b e;
    private com.gg.ssp.video.videoview.e.c f;
    private l g;
    private int h;
    private float i;
    private float j;
    private n k;
    private c l;
    private com.gg.ssp.video.videoview.c.b m;
    private com.gg.ssp.video.videoview.e.c n;

    private boolean p() {
        return false;
    }

    public a() {
        this(com.gg.ssp.video.videoview.a.b.a());
    }

    public a(int i2) {
        this.a = "AVPlayer";
        this.i = -1.0f;
        this.j = -1.0f;
        this.k = new b(this);
        this.l = new c(this);
        this.m = new d(this);
        this.n = new e(this);
        this.g = new l(250);
        c(i2);
    }

    private void c(int i2) {
        this.h = i2;
        l();
        this.b = d.a(i2);
        if (this.b != null) {
            com.gg.ssp.video.videoview.b.b b2 = com.gg.ssp.video.videoview.a.b.b(this.h);
            if (b2 != null) {
                com.gg.ssp.video.videoview.d.a.a("AVPlayer", "=============================");
                com.gg.ssp.video.videoview.d.a.a("AVPlayer", "DecoderPlanInfo : planId      = " + b2.a());
                com.gg.ssp.video.videoview.d.a.a("AVPlayer", "DecoderPlanInfo : classPath   = " + b2.b());
                com.gg.ssp.video.videoview.d.a.a("AVPlayer", "DecoderPlanInfo : desc        = " + b2.c());
                com.gg.ssp.video.videoview.d.a.a("AVPlayer", "=============================");
                return;
            }
            return;
        }
        throw new RuntimeException("init decoder instance failure, please check your configuration, maybe your config classpath not found.");
    }

    private void m() {
        this.g.setOnCounterUpdateListener(this.k);
        com.gg.ssp.video.videoview.e.a aVar = this.b;
        if (aVar != null) {
            aVar.setOnPlayerEventListener(this.l);
            this.b.setOnErrorEventListener(this.m);
            this.b.setOnBufferingListener(this.n);
        }
    }

    private void n() {
        this.g.setOnCounterUpdateListener(null);
        com.gg.ssp.video.videoview.e.a aVar = this.b;
        if (aVar != null) {
            aVar.setOnPlayerEventListener(null);
            this.b.setOnErrorEventListener(null);
            this.b.setOnBufferingListener(null);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void a(int i2, int i3, int i4) {
        Bundle a2 = com.gg.ssp.video.videoview.c.a.a();
        a2.putInt("int_arg1", i2);
        a2.putInt("int_arg2", i3);
        a2.putInt("int_arg3", i4);
        a(-99019, a2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void a(int i2, Bundle bundle) {
        c cVar = this.d;
        if (cVar != null) {
            cVar.b(i2, bundle);
        }
    }

    /* access modifiers changed from: private */
    public void b(int i2, Bundle bundle) {
        com.gg.ssp.video.videoview.c.b bVar = this.e;
        if (bVar != null) {
            bVar.a(i2, bundle);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void setOnPlayerEventListener(c cVar) {
        this.d = cVar;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void setOnErrorEventListener(com.gg.ssp.video.videoview.c.b bVar) {
        this.e = bVar;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void setOnBufferingListener(com.gg.ssp.video.videoview.e.c cVar) {
        this.f = cVar;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(com.gg.ssp.video.videoview.b.a aVar) {
        this.c = aVar;
        m();
        if (!p()) {
            c(aVar);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean a() {
        com.gg.ssp.video.videoview.b.a aVar = this.c;
        return aVar != null && aVar.g();
    }

    private void c(com.gg.ssp.video.videoview.b.a aVar) {
        if (o()) {
            this.b.a(aVar);
        }
    }

    public void b() {
        int b2 = b(this.c);
        if (p()) {
            this.c.a(b2);
        } else {
            d(b2);
        }
    }

    /* access modifiers changed from: package-private */
    public int b(com.gg.ssp.video.videoview.b.a aVar) {
        com.gg.ssp.video.videoview.b.a aVar2 = this.c;
        if (aVar2 != null) {
            return aVar2.f();
        }
        return 0;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(int i2) {
        if (p()) {
            this.c.a(i2);
        } else {
            d(i2);
        }
    }

    private void d(int i2) {
        if (o()) {
            this.b.a(i2);
        }
    }

    private boolean o() {
        return this.b != null;
    }

    public void b(int i2) {
        com.gg.ssp.video.videoview.b.a aVar;
        com.gg.ssp.video.videoview.b.a aVar2;
        if (!p() && (aVar2 = this.c) != null) {
            c(aVar2);
            d(i2);
        } else if (p() && (aVar = this.c) != null) {
            aVar.a(i2);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(SurfaceHolder surfaceHolder) {
        if (o()) {
            this.b.a(surfaceHolder);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(Surface surface) {
        if (o()) {
            this.b.a(surface);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(float f2, float f3) {
        this.i = f2;
        this.j = f3;
        if (o()) {
            this.b.a(f2, f3);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void a(float f2) {
        if (o()) {
            this.b.a(f2);
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public boolean c() {
        if (o()) {
            return this.b.c();
        }
        return false;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public int d() {
        if (o()) {
            return this.b.d();
        }
        return 0;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public int e() {
        if (o()) {
            return this.b.e();
        }
        return 0;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public int f() {
        if (o()) {
            return this.b.f();
        }
        return 0;
    }

    public int g() {
        if (o()) {
            return this.b.b();
        }
        return 0;
    }

    public int h() {
        if (o()) {
            return this.b.a();
        }
        return 0;
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void i() {
        if (o()) {
            this.b.i();
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void j() {
        if (o()) {
            this.b.j();
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void k() {
        if (o()) {
            this.b.k();
        }
    }

    @Override // com.gg.ssp.video.videoview.e.b
    public void l() {
        if (o()) {
            this.b.l();
        }
        l lVar = this.g;
        if (lVar != null) {
            lVar.b();
        }
        n();
    }
}
