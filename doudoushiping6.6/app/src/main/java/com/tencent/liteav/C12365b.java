package com.tencent.liteav;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import com.tencent.liteav.audio.C12333b;
import com.tencent.liteav.basic.p362d.AbstractC12414a;
import com.tencent.liteav.basic.p363e.AbstractC12447l;
import com.tencent.liteav.basic.p363e.AbstractC12448m;
import com.tencent.liteav.basic.p365g.C12456c;
import com.tencent.liteav.basic.util.C12462b;
import com.tencent.liteav.capturer.C12576a;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: com.tencent.liteav.b */
/* loaded from: classes5.dex */
public class C12365b implements AbstractC12414a, AbstractC12448m, AbstractC12892p {

    /* renamed from: a */
    WeakReference<AbstractC12414a> f42148a;

    /* renamed from: b */
    private Context f42149b;

    /* renamed from: c */
    private C12576a f42150c;

    /* renamed from: d */
    private AbstractC12893q f42151d;

    /* renamed from: e */
    private boolean f42152e;

    /* renamed from: f */
    private C12751h f42153f;

    /* renamed from: k */
    private AbstractC12447l f42158k;

    /* renamed from: g */
    private int f42154g = 0;

    /* renamed from: h */
    private boolean f42155h = false;

    /* renamed from: i */
    private int f42156i = -1;

    /* renamed from: j */
    private int f42157j = -1;

    /* renamed from: l */
    private boolean f42159l = false;

    public C12365b(Context context, C12751h hVar, AbstractC12447l lVar) {
        this.f42150c = null;
        this.f42158k = null;
        this.f42150c = new C12576a();
        try {
            this.f42153f = (C12751h) hVar.clone();
        } catch (CloneNotSupportedException e) {
            this.f42153f = new C12751h();
            e.printStackTrace();
        }
        this.f42149b = context;
        this.f42158k = lVar;
        this.f42158k.setSurfaceTextureListener(this);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28053a() {
        this.f42158k.mo28027a(this.f42153f.f44288h);
        m30337a(this.f42158k.getSurfaceTexture());
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28044a(boolean z) {
        mo28040c();
        this.f42158k.mo28028a();
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: b */
    public void mo28043b() {
        m30337a(this.f42158k.getSurfaceTexture());
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: c */
    public void mo28040c() {
        this.f42150c.m29402b();
        this.f42152e = false;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: b */
    public void mo28041b(boolean z) {
        if (this.f42152e && this.f42150c != null) {
            C12751h hVar = this.f42153f;
            hVar.f44293m = z ? !hVar.f44293m : hVar.f44293m;
            this.f42150c.m29402b();
            this.f42158k.mo28017a(false);
            this.f42150c.m29405a(m30329g());
            this.f42150c.m29404a(this.f42158k.getSurfaceTexture());
            if (this.f42150c.m29397c(this.f42153f.f44293m) == 0) {
                this.f42152e = true;
                m30338a(1003, "打开摄像头成功");
            } else {
                this.f42152e = false;
                m30338a(TXLiveConstants.PUSH_ERR_OPEN_CAMERA_FAIL, "打开摄像头失败，请确认摄像头权限是否打开");
            }
            this.f42159l = false;
        }
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: d */
    public boolean mo28037d() {
        return this.f42152e;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: e */
    public int mo28034e() {
        return this.f42150c.m29409a();
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public boolean mo28050a(int i) {
        return this.f42150c.m29398c(i);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28052a(float f) {
        this.f42150c.m29408a(f);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: b */
    public void mo28042b(int i) {
        this.f42156i = i;
        m30328h();
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28046a(AbstractC12893q qVar) {
        this.f42151d = qVar;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: c */
    public void mo28038c(final boolean z) {
        mo28045a(new Runnable() { // from class: com.tencent.liteav.b.1
            @Override // java.lang.Runnable
            public void run() {
                C12365b.this.f42153f.f44278L = z;
            }
        });
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: d */
    public boolean mo28035d(boolean z) {
        return this.f42150c.m29403a(z);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28047a(C12456c cVar) {
        AbstractC12447l lVar = this.f42158k;
        if (lVar != null) {
            lVar.mo28025a(cVar.f42702a, cVar.f42709h, this.f42154g, cVar.f42705d, cVar.f42706e);
        }
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: e */
    public void mo28033e(boolean z) {
        this.f42155h = z;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28045a(Runnable runnable) {
        this.f42158k.mo28019a(runnable);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: f */
    public EGLContext mo28032f() {
        return this.f42158k.getGLContext();
    }

    @Override // com.tencent.liteav.basic.p362d.AbstractC12414a
    public void onNotifyEvent(int i, Bundle bundle) {
        C12462b.m29888a(this.f42148a, i, bundle);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28048a(AbstractC12414a aVar) {
        this.f42148a = new WeakReference<>(aVar);
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: c */
    public void mo28039c(int i) {
        this.f42157j = i;
        m30328h();
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28049a(int i, int i2) {
        C12751h hVar = this.f42153f;
        hVar.f44281a = i;
        hVar.f44282b = i2;
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: d */
    public void mo28036d(int i) {
        C12751h hVar = this.f42153f;
        hVar.f44291k = i;
        hVar.m28467a();
    }

    @Override // com.tencent.liteav.AbstractC12892p
    /* renamed from: a */
    public void mo28051a(float f, float f2) {
        if (this.f42150c != null && this.f42153f.f44270D) {
            this.f42150c.m29407a(f, f2);
        }
    }

    /* renamed from: a */
    private void m30337a(SurfaceTexture surfaceTexture) {
        C12576a aVar;
        if (surfaceTexture != null && !this.f42152e && (aVar = this.f42150c) != null) {
            aVar.m29404a(surfaceTexture);
            this.f42150c.m29401b(this.f42153f.f44288h);
            this.f42150c.m29395d(this.f42153f.f44292l);
            this.f42150c.m29400b(this.f42153f.f44270D);
            this.f42150c.m29405a(m30329g());
            if (this.f42150c.m29397c(this.f42153f.f44293m) == 0) {
                this.f42152e = true;
                m30338a(1003, "打开摄像头成功");
                this.f42159l = false;
                if (this.f42155h && !C12333b.m30458a().m30446c()) {
                    C12333b.m30458a().m30453a(this.f42149b);
                    this.f42155h = false;
                    return;
                }
                return;
            }
            this.f42152e = false;
            m30338a(TXLiveConstants.PUSH_ERR_OPEN_CAMERA_FAIL, "打开摄像头失败，请确认摄像头权限是否打开");
        }
    }

    /* renamed from: a */
    private void m30338a(int i, String str) {
        C12462b.m29887a(this.f42148a, i, str);
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12448m
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture) {
        m30337a(surfaceTexture);
        AbstractC12893q qVar = this.f42151d;
        if (qVar != null) {
            qVar.mo28031a(surfaceTexture);
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12448m
    public void onSurfaceTextureDestroy(SurfaceTexture surfaceTexture) {
        AbstractC12893q qVar = this.f42151d;
        if (qVar != null) {
            qVar.mo28029r();
        }
    }

    @Override // com.tencent.liteav.basic.p363e.AbstractC12448m
    public int onTextureProcess(int i, float[] fArr) {
        if (!this.f42152e) {
            return 0;
        }
        boolean z = true;
        if (!this.f42159l) {
            C12462b.m29887a(this.f42148a, 1007, "首帧画面采集完成");
            this.f42159l = true;
        }
        if (this.f42151d != null) {
            C12456c cVar = new C12456c();
            cVar.f42705d = this.f42150c.m29394e();
            cVar.f42706e = this.f42150c.m29392f();
            cVar.f42707f = this.f42153f.f44281a;
            cVar.f42708g = this.f42153f.f44282b;
            cVar.f42710i = this.f42150c.m29399c();
            if (!this.f42150c.m29396d()) {
                z = this.f42153f.f44278L;
            } else if (this.f42153f.f44278L) {
                z = false;
            }
            cVar.f42709h = z;
            cVar.f42702a = i;
            cVar.f42704c = fArr;
            cVar.f42711j = this.f42154g;
            cVar.f42703b = 4;
            if (cVar.f42710i == 0 || cVar.f42710i == 180) {
                cVar.f42707f = this.f42153f.f44282b;
                cVar.f42708g = this.f42153f.f44281a;
            } else {
                cVar.f42707f = this.f42153f.f44281a;
                cVar.f42708g = this.f42153f.f44282b;
            }
            cVar.f42712k = C12462b.m29893a(cVar.f42705d, cVar.f42706e, this.f42153f.f44282b, this.f42153f.f44281a);
            this.f42151d.mo28030b(cVar);
        }
        return 0;
    }

    /* renamed from: g */
    private int m30329g() {
        if (!this.f42153f.f44279M) {
            int i = this.f42153f.f44291k;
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

    /* renamed from: h */
    private void m30328h() {
        mo28045a(new Runnable() { // from class: com.tencent.liteav.b.2
            @Override // java.lang.Runnable
            public void run() {
                if (C12365b.this.f42156i != -1) {
                    C12365b bVar = C12365b.this;
                    bVar.f42154g = bVar.f42156i;
                    C12365b.this.f42156i = -1;
                }
                if (C12365b.this.f42157j != -1) {
                    C12365b.this.f42153f.f44292l = C12365b.this.f42157j;
                    C12365b.this.f42150c.m29395d(C12365b.this.f42153f.f44292l);
                    C12365b.this.f42157j = -1;
                }
            }
        });
    }
}
