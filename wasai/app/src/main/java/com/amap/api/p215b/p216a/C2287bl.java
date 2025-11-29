package com.amap.api.p215b.p216a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.AMapException;

/* compiled from: NetManger.java */
/* renamed from: com.amap.api.b.a.bl */
/* loaded from: classes.dex */
public class C2287bl extends C2278bh {

    /* renamed from: c */
    private static C2287bl f11160c;

    /* renamed from: d */
    private C2320cl f11161d;

    /* renamed from: e */
    private Handler f11162e;

    /* renamed from: a */
    public static C2287bl m13391a(boolean z) {
        return m13390a(z, 5);
    }

    /* renamed from: a */
    private static synchronized C2287bl m13390a(boolean z, int i) {
        C2287bl blVar;
        synchronized (C2287bl.class) {
            if (f11160c == null) {
                f11160c = new C2287bl(z, i);
            } else if (z && f11160c.f11161d == null) {
                f11160c.f11161d = C2320cl.m13329a(i);
            }
            blVar = f11160c;
        }
        return blVar;
    }

    private C2287bl(boolean z, int i) {
        if (z) {
            try {
                this.f11161d = C2320cl.m13329a(i);
            } catch (Throwable th) {
                C2226ae.m13664c(th, "NetManger", "NetManger1");
                th.printStackTrace();
                return;
            }
        }
        if (Looper.myLooper() == null) {
            this.f11162e = new HandlerC2289a(Looper.getMainLooper(), null);
        } else {
            this.f11162e = new HandlerC2289a();
        }
    }

    /* compiled from: NetManger.java */
    /* renamed from: com.amap.api.b.a.bl$1 */
    /* loaded from: classes.dex */
    class C22881 extends AbstractRunnableC2322cm {

        /* renamed from: a */
        final /* synthetic */ AbstractC2290bm f11163a;

        /* renamed from: b */
        final /* synthetic */ AbstractC2291bn f11164b;

        /* renamed from: c */
        final /* synthetic */ C2287bl f11165c;

        @Override // com.amap.api.p215b.p216a.AbstractRunnableC2322cm
        /* renamed from: a */
        public void mo13326a() {
            try {
                this.f11165c.m13393a(this.f11165c.m13388b(this.f11163a, false), this.f11164b);
            } catch (C2343i e) {
                this.f11165c.m13392a(e, this.f11164b);
            }
        }
    }

    @Override // com.amap.api.p215b.p216a.C2278bh
    /* renamed from: b */
    public byte[] mo13389b(AbstractC2290bm bmVar) throws C2343i {
        try {
            C2292bo a = m13428a(bmVar, false);
            if (a != null) {
                return a.f11169a;
            }
            return null;
        } catch (C2343i e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            C2226ae.m13663d().m13666b(th, "NetManager", "makeSyncPostRequest");
            throw new C2343i(AMapException.ERROR_UNKNOWN);
        }
    }

    /* renamed from: b */
    public C2292bo m13388b(AbstractC2290bm bmVar, boolean z) throws C2343i {
        try {
            m13427c(bmVar);
            return new C2283bk(bmVar.f11166f, bmVar.f11167g, bmVar.f11168h == null ? null : bmVar.f11168h, z).m13409a(bmVar.mo13213d_(), bmVar.m13382o(), bmVar.m13383n(), bmVar.mo13212e(), bmVar.mo13249d(), bmVar.m13381p());
        } catch (C2343i e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new C2343i(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13392a(C2343i iVar, AbstractC2291bn bnVar) {
        C2293bp bpVar = new C2293bp();
        bpVar.f11173a = iVar;
        bpVar.f11174b = bnVar;
        Message obtain = Message.obtain();
        obtain.obj = bpVar;
        obtain.what = 1;
        this.f11162e.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13393a(C2292bo boVar, AbstractC2291bn bnVar) {
        bnVar.m13377a(boVar.f11170b, boVar.f11169a);
        C2293bp bpVar = new C2293bp();
        bpVar.f11174b = bnVar;
        Message obtain = Message.obtain();
        obtain.obj = bpVar;
        obtain.what = 0;
        this.f11162e.sendMessage(obtain);
    }

    /* compiled from: NetManger.java */
    /* renamed from: com.amap.api.b.a.bl$a */
    /* loaded from: classes.dex */
    static class HandlerC2289a extends Handler {
        /* synthetic */ HandlerC2289a(Looper looper, C22881 r2) {
            this(looper);
        }

        private HandlerC2289a(Looper looper) {
            super(looper);
        }

        public HandlerC2289a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        ((C2293bp) message.obj).f11174b.m13379a();
                        break;
                    case 1:
                        C2293bp bpVar = (C2293bp) message.obj;
                        bpVar.f11174b.m13378a(bpVar.f11173a);
                        break;
                    default:
                        return;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
