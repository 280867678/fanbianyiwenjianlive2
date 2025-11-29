package com.tencent.liteav.p374e;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.p372c.C12567c;
import com.tencent.liteav.p372c.C12572h;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p372c.C12574j;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12769b;
import com.tencent.liteav.videoencoder.C13025b;

/* renamed from: com.tencent.liteav.e.ad */
/* loaded from: classes5.dex */
public class C12612ad extends AbstractC12628e {

    /* renamed from: n */
    private C12769b.AbstractC12774e f43549n;

    /* renamed from: o */
    private C12769b.AbstractC12770a f43550o;

    /* renamed from: p */
    private Handler f43551p = new Handler(Looper.getMainLooper());

    /* renamed from: q */
    private AbstractC12655s f43552q = new AbstractC12655s() { // from class: com.tencent.liteav.e.ad.3
        @Override // com.tencent.liteav.p374e.AbstractC12655s
        /* renamed from: a */
        public void mo29048a(int i, long j, Bitmap bitmap) {
            if (C12612ad.this.f43550o != null) {
                C12612ad.this.f43550o.mo26410a(i, j / 1000, bitmap);
            }
            if (C12573i.m29459a().f43368r) {
                int c = C12572h.m29476a().m29468c();
                if (c == 0) {
                    C12612ad.this.mo28991b();
                    if (C12612ad.this.f43549n != null) {
                        C12612ad.this.m29203g();
                        return;
                    }
                    return;
                }
                final float f = ((i + 1) * 1.0f) / c;
                TXCLog.m29915i("VideoProcessGenerate", "index:" + i + ",count= " + c + ",progress:" + f);
                C12612ad.this.f43551p.post(new Runnable() { // from class: com.tencent.liteav.e.ad.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C12612ad.this.f43549n != null) {
                            C12612ad.this.f43549n.mo26412a(f);
                            if (f >= 1.0f) {
                                C12612ad.this.m29203g();
                                C12612ad.this.mo28991b();
                            }
                        }
                    }
                });
            }
        }
    };

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected int mo28996a(int i, int i2, int i3, long j) {
        return i;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: e */
    protected void mo28989e() {
    }

    public C12612ad(Context context) {
        super(context);
        this.f43637c = new C12660v();
        this.f43640f.m28804a(this.f43552q);
    }

    /* renamed from: a */
    public void m29208a(C12769b.AbstractC12774e eVar) {
        this.f43549n = eVar;
    }

    /* renamed from: a */
    public void m29209a(C12769b.AbstractC12770a aVar) {
        this.f43550o = aVar;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    public void mo28997a() {
        m29126a(C12575k.m29418a().f43382a);
        m29204f();
        super.mo28997a();
        int i = 1;
        int i2 = 0;
        this.f43636b = this.f43646l.f43358h.f43455a < 1280 && this.f43646l.f43358h.f43456b < 1280;
        if (this.f43636b) {
            i = 2;
        }
        this.f43642h = new C13025b(i);
        Context context = this.f43635a;
        if (!this.f43636b) {
            i2 = 2;
        }
        this.f43643i = new C12833c(context, i2);
        if (!this.f43646l.f43368r) {
            this.f43646l.m29445f();
            this.f43643i.mo28233a(this.f43646l.f43365o);
        }
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: d */
    protected void mo28990d() {
        C12575k.m29418a().f43382a = C12573i.m29459a().f43365o;
        C12574j.m29429a().m29428a(0);
        this.f43551p.post(new Runnable() { // from class: com.tencent.liteav.e.ad.1
            @Override // java.lang.Runnable
            public void run() {
                if (C12612ad.this.f43549n != null) {
                    C12757a.C12760c cVar = new C12757a.C12760c();
                    cVar.f44358a = 0;
                    cVar.f44359b = "Generate Complete";
                    C12612ad.this.f43549n.mo26411a(cVar);
                }
            }
        });
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected void mo28995a(final long j) {
        this.f43551p.post(new Runnable() { // from class: com.tencent.liteav.e.ad.2
            @Override // java.lang.Runnable
            public void run() {
                if (C12612ad.this.f43549n != null) {
                    long j2 = C12612ad.this.f43646l.f43361k;
                    if (j2 > 0) {
                        C12612ad.this.f43549n.mo26412a((((float) (j - C12567c.m29503a().m29496f())) * 1.0f) / ((float) j2));
                    }
                }
            }
        });
    }

    /* renamed from: f */
    protected void m29204f() {
        long g = C12567c.m29503a().m29495g() - C12567c.m29503a().m29496f();
        if (g <= 0) {
            g = this.f43637c.m29171c();
        }
        C12572h.m29476a().m29474a(g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m29203g() {
        C12757a.C12760c cVar = new C12757a.C12760c();
        cVar.f44358a = 0;
        cVar.f44359b = "Generate Complete";
        this.f43549n.mo26411a(cVar);
        TXCLog.m29915i("VideoProcessGenerate", "===onProcessComplete===");
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: c */
    public void mo29053c() {
        super.mo29053c();
        this.f43552q = null;
    }
}
