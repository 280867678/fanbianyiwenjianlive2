package com.amap.api.p213a.p214a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps.AMapException;
import java.util.Map;

/* renamed from: com.amap.api.a.a.iz */
/* loaded from: classes.dex */
public class NetManger extends BaseNetManager {

    /* renamed from: c */
    private static NetManger f10305c;

    /* renamed from: d */
    private ThreadPool f10306d;

    /* renamed from: e */
    private Handler f10307e;

    /* renamed from: b */
    public static NetManger m14390b() {
        return m14391a(true, 5);
    }

    /* renamed from: a */
    public static NetManger m14392a(boolean z) {
        return m14391a(z, 5);
    }

    /* renamed from: a */
    private static synchronized NetManger m14391a(boolean z, int i) {
        NetManger izVar;
        synchronized (NetManger.class) {
            if (f10305c == null) {
                f10305c = new NetManger(z, i);
            } else if (z && f10305c.f10306d == null) {
                f10305c.f10306d = ThreadPool.m14312b(i);
            }
            izVar = f10305c;
        }
        return izVar;
    }

    private NetManger(boolean z, int i) {
        if (z) {
            try {
                this.f10306d = ThreadPool.m14312b(i);
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "NetManger", "NetManger1");
                th.printStackTrace();
                return;
            }
        }
        if (Looper.myLooper() == null) {
            this.f10307e = new HandlerC2157a(Looper.getMainLooper(), null);
        } else {
            this.f10307e = new HandlerC2157a();
        }
    }

    /* compiled from: NetManger.java */
    /* renamed from: com.amap.api.a.a.iz$1 */
    /* loaded from: classes.dex */
    class C21561 extends ThreadTask {

        /* renamed from: a */
        final /* synthetic */ AbstractC2158ja f10308a;

        /* renamed from: b */
        final /* synthetic */ AbstractC2159jb f10309b;

        /* renamed from: c */
        final /* synthetic */ NetManger f10310c;

        @Override // com.amap.api.p213a.p214a.ThreadTask
        public void runTask() {
            try {
                this.f10310c.m14393a(this.f10310c.m14387c(this.f10308a, false), this.f10309b);
            } catch (AMapCoreException e) {
                this.f10310c.m14396a(e, this.f10309b);
            }
        }
    }

    @Override // com.amap.api.p213a.p214a.BaseNetManager
    /* renamed from: b */
    public byte[] mo14389b(AbstractC2158ja jaVar) throws AMapCoreException {
        try {
            ResponseEntity a = m14426a(jaVar, false);
            if (a != null) {
                return a.f10314a;
            }
            return null;
        } catch (AMapCoreException e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            SDKLogHandler.m14805e().m14809b(th, "NetManager", "makeSyncPostRequest");
            throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
        }
    }

    /* renamed from: d */
    public byte[] m14386d(AbstractC2158ja jaVar) throws AMapCoreException {
        try {
            ResponseEntity c = m14387c(jaVar, false);
            if (c != null) {
                return c.f10314a;
            }
            return null;
        } catch (AMapCoreException e) {
            throw e;
        }
    }

    /* renamed from: e */
    public byte[] m14385e(AbstractC2158ja jaVar) throws AMapCoreException {
        try {
            ResponseEntity c = m14387c(jaVar, true);
            if (c != null) {
                return c.f10314a;
            }
            return null;
        } catch (AMapCoreException e) {
            throw e;
        }
    }

    /* renamed from: b */
    public Map<String, String> m14388b(AbstractC2158ja jaVar, boolean z) throws AMapCoreException {
        try {
            m14425c(jaVar);
            return new HttpUrlUtil(jaVar.f10311a, jaVar.f10312b, jaVar.f10313c == null ? null : jaVar.f10313c, z).m14412a(jaVar.getURL(), jaVar.isIPRequest(), jaVar.getIPDNSName(), jaVar.getRequestHead(), jaVar.getParams(), jaVar.isIgnoreGZip());
        } catch (AMapCoreException e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
        }
    }

    /* renamed from: c */
    public ResponseEntity m14387c(AbstractC2158ja jaVar, boolean z) throws AMapCoreException {
        try {
            m14425c(jaVar);
            return new HttpUrlUtil(jaVar.f10311a, jaVar.f10312b, jaVar.f10313c == null ? null : jaVar.f10313c, z).m14403b(jaVar.getURL(), jaVar.isIPRequest(), jaVar.getIPDNSName(), jaVar.getRequestHead(), jaVar.getParams(), jaVar.isIgnoreGZip());
        } catch (AMapCoreException e) {
            throw e;
        } catch (Throwable th) {
            th.printStackTrace();
            throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14396a(AMapCoreException fyVar, AbstractC2159jb jbVar) {
        ResponseMessageEntity jeVar = new ResponseMessageEntity();
        jeVar.f10318a = fyVar;
        jeVar.f10319b = jbVar;
        Message obtain = Message.obtain();
        obtain.obj = jeVar;
        obtain.what = 1;
        this.f10307e.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14393a(ResponseEntity jcVar, AbstractC2159jb jbVar) {
        jbVar.m14380a(jcVar.f10315b, jcVar.f10314a);
        ResponseMessageEntity jeVar = new ResponseMessageEntity();
        jeVar.f10319b = jbVar;
        Message obtain = Message.obtain();
        obtain.obj = jeVar;
        obtain.what = 0;
        this.f10307e.sendMessage(obtain);
    }

    /* compiled from: NetManger.java */
    /* renamed from: com.amap.api.a.a.iz$a */
    /* loaded from: classes.dex */
    static class HandlerC2157a extends Handler {
        /* synthetic */ HandlerC2157a(Looper looper, C21561 r2) {
            this(looper);
        }

        private HandlerC2157a(Looper looper) {
            super(looper);
        }

        public HandlerC2157a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        ((ResponseMessageEntity) message.obj).f10319b.m14382a();
                        break;
                    case 1:
                        ResponseMessageEntity jeVar = (ResponseMessageEntity) message.obj;
                        jeVar.f10319b.m14381a(jeVar.f10318a);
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
