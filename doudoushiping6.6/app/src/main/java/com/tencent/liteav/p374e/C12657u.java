package com.tencent.liteav.p374e;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12572h;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12769b;

/* renamed from: com.tencent.liteav.e.u */
/* loaded from: classes5.dex */
public class C12657u extends AbstractC12628e {

    /* renamed from: n */
    private C12769b.AbstractC12774e f43715n;

    /* renamed from: o */
    private C12769b.AbstractC12770a f43716o;

    /* renamed from: p */
    private Handler f43717p = new Handler(Looper.getMainLooper());

    /* renamed from: q */
    private AbstractC12655s f43718q = new AbstractC12655s() { // from class: com.tencent.liteav.e.u.1
        @Override // com.tencent.liteav.p374e.AbstractC12655s
        /* renamed from: a */
        public void mo29048a(int i, long j, Bitmap bitmap) {
            C12657u.this.f43637c.mo29044p();
            if (C12657u.this.f43716o != null) {
                C12657u.this.f43716o.mo26410a(i, j / 1000, bitmap);
            }
            int c = C12572h.m29476a().m29468c();
            if (c == 0) {
                C12657u.this.mo28991b();
                if (C12657u.this.f43715n != null) {
                    C12657u.this.m29049g();
                    return;
                }
                return;
            }
            final float f = ((i + 1) * 1.0f) / c;
            TXCLog.m29915i("VideoAverageThumbnailGenerate", "index:" + i + ",count= " + c + ",progress:" + f);
            C12657u.this.f43717p.post(new Runnable() { // from class: com.tencent.liteav.e.u.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (f >= 1.0f) {
                        C12657u.this.mo28991b();
                    }
                    if (C12657u.this.f43715n != null) {
                        C12657u.this.f43715n.mo26412a(f);
                        if (f >= 1.0f) {
                            C12657u.this.m29049g();
                            TXCLog.m29915i("VideoAverageThumbnailGenerate", "===onProcessComplete===");
                        }
                    }
                }
            });
        }
    };

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected int mo28996a(int i, int i2, int i3, long j) {
        return i;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected void mo28995a(long j) {
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: d */
    protected void mo28990d() {
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: e */
    protected void mo28989e() {
    }

    public C12657u(Context context) {
        super(context);
        this.f43637c = new C12618af();
        this.f43640f.m28804a(this.f43718q);
    }

    /* renamed from: a */
    public void m29056a(C12769b.AbstractC12774e eVar) {
        this.f43715n = eVar;
    }

    /* renamed from: a */
    public void m29057a(C12769b.AbstractC12770a aVar) {
        this.f43716o = aVar;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    public void mo28997a() {
        m29126a(C12575k.m29418a().f43382a);
        m29050f();
        super.mo28997a();
    }

    /* renamed from: f */
    protected void m29050f() {
        C12572h.m29476a().m29474a(this.f43637c.m29171c());
        this.f43637c.m29158a(C12572h.m29476a().m29470b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m29049g() {
        C12573i.m29459a().f43364n = true;
        C12757a.C12760c cVar = new C12757a.C12760c();
        cVar.f44358a = 0;
        cVar.f44359b = "Generate Complete";
        this.f43715n.mo26411a(cVar);
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: c */
    public void mo29053c() {
        if (this.f43640f != null) {
            this.f43640f.m28804a((AbstractC12655s) null);
        }
        this.f43718q = null;
        super.mo29053c();
    }

    /* renamed from: b */
    public void m29054b(boolean z) {
        if (this.f43637c != null) {
            this.f43637c.mo29047a(z);
        }
    }
}
