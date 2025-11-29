package com.tencent.liteav.p374e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.muxer.C12833c;
import com.tencent.liteav.p372c.C12567c;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p378i.C12757a;
import com.tencent.liteav.p378i.C12769b;
import com.tencent.liteav.videoencoder.C13025b;

/* renamed from: com.tencent.liteav.e.y */
/* loaded from: classes5.dex */
public class C12665y extends AbstractC12628e {

    /* renamed from: n */
    private C12769b.AbstractC12772c f43760n;

    /* renamed from: o */
    private C12769b.AbstractC12771b f43761o;

    /* renamed from: p */
    private Handler f43762p = new Handler(Looper.getMainLooper());

    public C12665y(Context context) {
        super(context);
    }

    /* renamed from: a */
    public void m28992a(C12769b.AbstractC12772c cVar) {
        this.f43760n = cVar;
    }

    /* renamed from: a */
    public void m28993a(C12769b.AbstractC12771b bVar) {
        this.f43761o = bVar;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    public void mo28997a() {
        int i = 0;
        int i2 = 1;
        if (C12575k.m29418a().m29413d() == 1) {
            m29126a(C12575k.m29418a().f43382a);
            if (C12575k.m29418a().m29412e() != 0) {
                if (this.f43760n != null) {
                    C12757a.C12760c cVar = new C12757a.C12760c();
                    cVar.f44358a = 0;
                    cVar.f44359b = "Generate Fail,Cause: Video Source Path illegal : " + C12575k.m29418a().f43382a;
                    TXCLog.m29917d("VideoEditGenerate", "onGenerateComplete");
                    this.f43760n.mo26406a(cVar);
                    return;
                }
                return;
            }
        } else if (C12575k.m29418a().m29413d() == 2) {
            m29125a(C12575k.m29418a().m29415b(), C12575k.m29418a().m29414c());
        }
        if (!this.f43646l.m29455b()) {
            this.f43646l.m29443g();
            super.mo28997a();
            this.f43636b = this.f43646l.f43358h.f43455a < 1280 && this.f43646l.f43358h.f43456b < 1280;
            if (this.f43636b) {
                i2 = 2;
            }
            this.f43642h = new C13025b(i2);
            Context context = this.f43635a;
            if (!this.f43636b) {
                i = 2;
            }
            this.f43643i = new C12833c(context, i);
            this.f43643i.mo28233a(this.f43646l.f43359i);
            this.f43645k.m28822a(this.f43647m);
        }
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: b */
    public void mo28991b() {
        super.mo28991b();
        this.f43645k.m28822a((AbstractC12656t) null);
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: d */
    protected void mo28990d() {
        C12649n.m29098a().m29097b();
        this.f43762p.post(new Runnable() { // from class: com.tencent.liteav.e.y.1
            @Override // java.lang.Runnable
            public void run() {
                if (C12665y.this.f43760n != null) {
                    C12757a.C12760c cVar = new C12757a.C12760c();
                    cVar.f44358a = 0;
                    cVar.f44359b = "Generate Complete";
                    TXCLog.m29917d("VideoEditGenerate", "===onGenerateComplete===");
                    C12665y.this.f43760n.mo26406a(cVar);
                }
            }
        });
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected void mo28995a(final long j) {
        this.f43762p.post(new Runnable() { // from class: com.tencent.liteav.e.y.2
            @Override // java.lang.Runnable
            public void run() {
                if (C12665y.this.f43760n != null) {
                    long j2 = C12665y.this.f43646l.f43361k;
                    if (j2 > 0) {
                        float f = (((float) (j - C12567c.m29503a().m29496f())) * 1.0f) / ((float) j2);
                        TXCLog.m29917d("VideoEditGenerate", "onGenerateProgress timestamp:" + j + ",progress:" + f + ",duration:" + j2);
                        C12665y.this.f43760n.mo26407a(f);
                    }
                }
            }
        });
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected int mo28996a(int i, int i2, int i3, long j) {
        C12769b.AbstractC12771b bVar = this.f43761o;
        return bVar != null ? bVar.mo26413a(i, i2, i3, j) : i;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: e */
    protected void mo28989e() {
        C12769b.AbstractC12771b bVar = this.f43761o;
        if (bVar != null) {
            bVar.mo26414a();
        }
    }
}
