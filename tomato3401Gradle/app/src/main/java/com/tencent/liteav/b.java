package com.tencent.liteav;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.liteav.basic.d.a;
import com.tencent.liteav.basic.e.l;
import com.tencent.liteav.basic.e.m;
import com.tencent.liteav.basic.g.c;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLContext;

/* compiled from: TXCCameraCaptureSource.java */
/* loaded from: classes3.dex */
public class b implements a, m, p {

    /* renamed from: a  reason: collision with root package name */
    WeakReference<a> f737a;

    /* renamed from: b  reason: collision with root package name */
    private Context f738b;
    private com.tencent.liteav.capturer.a c;
    private q d;
    private boolean e;
    private h f;
    private l k;
    private int g = 0;
    private boolean h = false;
    private int i = -1;
    private int j = -1;
    private boolean l = false;

    public b(Context context, h hVar, l lVar) {
        this.c = null;
        this.k = null;
        this.c = new com.tencent.liteav.capturer.a();
        try {
            this.f = (h) hVar.clone();
        } catch (CloneNotSupportedException e) {
            this.f = new h();
            e.printStackTrace();
        }
        this.f738b = context;
        this.k = lVar;
        this.k.setSurfaceTextureListener(this);
    }

    @Override // com.tencent.liteav.p
    public void a() {
        this.k.a(this.f.h);
        a(this.k.getSurfaceTexture());
    }

    @Override // com.tencent.liteav.p
    public void a(boolean z) {
        c();
        this.k.a();
    }

    @Override // com.tencent.liteav.p
    public void b() {
        a(this.k.getSurfaceTexture());
    }

    @Override // com.tencent.liteav.p
    public void c() {
        this.c.b();
        this.e = false;
    }

    @Override // com.tencent.liteav.p
    public void b(boolean z) {
        if (this.e && this.c != null) {
            h hVar = this.f;
            hVar.m = z ? !hVar.m : hVar.m;
            this.c.b();
            this.k.a(false);
            this.c.a(g());
            this.c.a(this.k.getSurfaceTexture());
            if (this.c.c(this.f.m) == 0) {
                this.e = true;
                a(1003, "打开摄像头成功");
            } else {
                this.e = false;
                a(TXLiveConstants.PUSH_ERR_OPEN_CAMERA_FAIL, "打开摄像头失败，请确认摄像头权限是否打开");
            }
            this.l = false;
        }
    }

    @Override // com.tencent.liteav.p
    public boolean d() {
        return this.e;
    }

    @Override // com.tencent.liteav.p
    public int e() {
        return this.c.a();
    }

    @Override // com.tencent.liteav.p
    public boolean a(int i) {
        return this.c.c(i);
    }

    @Override // com.tencent.liteav.p
    public void a(float f) {
        this.c.a(f);
    }

    @Override // com.tencent.liteav.p
    public void b(int i) {
        this.i = i;
        h();
    }

    @Override // com.tencent.liteav.p
    public void a(q qVar) {
        this.d = qVar;
    }

    @Override // com.tencent.liteav.p
    public void c(final boolean z) {
        a(new Runnable() { // from class: com.tencent.liteav.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.f.L = z;
            }
        });
    }

    @Override // com.tencent.liteav.p
    public boolean d(boolean z) {
        return this.c.a(z);
    }

    @Override // com.tencent.liteav.p
    public void a(c cVar) {
        l lVar = this.k;
        if (lVar != null) {
            lVar.a(cVar.f854a, cVar.h, this.g, cVar.d, cVar.e);
        }
    }

    @Override // com.tencent.liteav.p
    public void e(boolean z) {
        this.h = z;
    }

    @Override // com.tencent.liteav.p
    public void a(Runnable runnable) {
        this.k.a(runnable);
    }

    @Override // com.tencent.liteav.p
    public EGLContext f() {
        return this.k.getGLContext();
    }

    @Override // com.tencent.liteav.basic.d.a
    public void onNotifyEvent(int i, Bundle bundle) {
        com.tencent.liteav.basic.util.b.a(this.f737a, i, bundle);
    }

    @Override // com.tencent.liteav.p
    public void a(a aVar) {
        this.f737a = new WeakReference<>(aVar);
    }

    @Override // com.tencent.liteav.p
    public void c(int i) {
        this.j = i;
        h();
    }

    @Override // com.tencent.liteav.p
    public void a(int i, int i2) {
        h hVar = this.f;
        hVar.f1192a = i;
        hVar.f1193b = i2;
    }

    @Override // com.tencent.liteav.p
    public void d(int i) {
        h hVar = this.f;
        hVar.k = i;
        hVar.a();
    }

    @Override // com.tencent.liteav.p
    public void a(float f, float f2) {
        com.tencent.liteav.capturer.a aVar = this.c;
        if (aVar != null && this.f.D) {
            aVar.a(f, f2);
        }
    }

    private void a(SurfaceTexture surfaceTexture) {
        com.tencent.liteav.capturer.a aVar;
        if (surfaceTexture != null && !this.e && (aVar = this.c) != null) {
            aVar.a(surfaceTexture);
            this.c.b(this.f.h);
            this.c.d(this.f.l);
            this.c.b(this.f.D);
            this.c.a(g());
            if (this.c.c(this.f.m) == 0) {
                this.e = true;
                a(1003, "打开摄像头成功");
                this.l = false;
                if (this.h && !com.tencent.liteav.audio.b.a().c()) {
                    com.tencent.liteav.audio.b.a().a(this.f738b);
                    this.h = false;
                    return;
                }
                return;
            }
            this.e = false;
            a(TXLiveConstants.PUSH_ERR_OPEN_CAMERA_FAIL, "打开摄像头失败，请确认摄像头权限是否打开");
        }
    }

    private void a(int i, String str) {
        com.tencent.liteav.basic.util.b.a(this.f737a, i, str);
    }

    @Override // com.tencent.liteav.basic.e.m
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture) {
        a(surfaceTexture);
        q qVar = this.d;
        if (qVar != null) {
            qVar.a(surfaceTexture);
        }
    }

    @Override // com.tencent.liteav.basic.e.m
    public void onSurfaceTextureDestroy(SurfaceTexture surfaceTexture) {
        q qVar = this.d;
        if (qVar != null) {
            qVar.r();
        }
    }

    @Override // com.tencent.liteav.basic.e.m
    public int onTextureProcess(int i, float[] fArr) {
        if (!this.e) {
            return 0;
        }
        boolean z = true;
        if (!this.l) {
            com.tencent.liteav.basic.util.b.a(this.f737a, 1007, "首帧画面采集完成");
            this.l = true;
        }
        if (this.d != null) {
            c cVar = new c();
            cVar.d = this.c.e();
            cVar.e = this.c.f();
            h hVar = this.f;
            cVar.f = hVar.f1192a;
            cVar.g = hVar.f1193b;
            cVar.i = this.c.c();
            if (!this.c.d()) {
                z = this.f.L;
            } else if (this.f.L) {
                z = false;
            }
            cVar.h = z;
            cVar.f854a = i;
            cVar.c = fArr;
            cVar.j = this.g;
            cVar.f855b = 4;
            int i2 = cVar.i;
            if (i2 == 0 || i2 == 180) {
                h hVar2 = this.f;
                cVar.f = hVar2.f1193b;
                cVar.g = hVar2.f1192a;
            } else {
                h hVar3 = this.f;
                cVar.f = hVar3.f1192a;
                cVar.g = hVar3.f1193b;
            }
            int i3 = cVar.d;
            int i4 = cVar.e;
            h hVar4 = this.f;
            cVar.k = com.tencent.liteav.basic.util.b.a(i3, i4, hVar4.f1193b, hVar4.f1192a);
            this.d.b(cVar);
        }
        return 0;
    }

    private int g() {
        h hVar = this.f;
        if (!hVar.M) {
            int i = hVar.k;
            if (i == 0) {
                return 4;
            }
            if (i == 1) {
                return 5;
            }
            if (i == 2) {
                return 6;
            }
            if (i == 6) {
                return 3;
            }
        }
        return 7;
    }

    private void h() {
        a(new Runnable() { // from class: com.tencent.liteav.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.i != -1) {
                    b bVar = b.this;
                    bVar.g = bVar.i;
                    b.this.i = -1;
                }
                if (b.this.j != -1) {
                    b.this.f.l = b.this.j;
                    b.this.c.d(b.this.f.l);
                    b.this.j = -1;
                }
            }
        });
    }
}
