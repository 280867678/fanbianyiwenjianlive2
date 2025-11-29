package com.huawei.hms.common.internal;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hmf.tasks.C3211f;
import com.huawei.hms.common.HuaweiApi;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.common.internal.BaseHmsClient;
import com.huawei.hms.p313c.Api;
import com.huawei.hms.p313c.ConnectionResult;
import com.huawei.hms.p313c.HuaweiApiAvailability;
import com.huawei.hms.p318e.p319a.IMessageEntity;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.support.p343c.HiAnalyticsInnerClient;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.huawei.hms.common.internal.g */
/* loaded from: classes.dex */
public class HuaweiApiManager implements Handler.Callback {

    /* renamed from: a */
    private static final Object f15512a = new Object();

    /* renamed from: b */
    private static HuaweiApiManager f15513b;

    /* renamed from: c */
    private final Handler f15514c;

    /* renamed from: d */
    private final AtomicInteger f15515d = new AtomicInteger(0);

    /* renamed from: e */
    private final Map<ConnectionManagerKey<?>, C3256a<?>> f15516e = new ConcurrentHashMap(5, 0.75f, 1);

    private HuaweiApiManager(Context context, Looper looper, HuaweiApiAvailability eVar) {
        this.f15514c = new Handler(looper, this);
    }

    /* renamed from: a */
    public static HuaweiApiManager m9121a(Context context) {
        synchronized (f15512a) {
            if (f15513b == null) {
                HandlerThread handlerThread = new HandlerThread("HuaweiApiManager");
                handlerThread.start();
                f15513b = new HuaweiApiManager(context.getApplicationContext(), handlerThread.getLooper(), HuaweiApiAvailability.m9252b());
            }
        }
        return f15513b;
    }

    /* renamed from: a */
    public final <TOption extends Api.AbstractC3231a, TResult> void m9120a(HuaweiApi<TOption> bVar, TaskApiCall<? extends AnyClient, TResult> mVar, C3211f<TResult> fVar) {
        TaskApiCallWrapper nVar = new TaskApiCallWrapper(mVar, fVar);
        Handler handler = this.f15514c;
        handler.sendMessage(handler.obtainMessage(4, new HandlerMessageWrapper(nVar, this.f15515d.getAndIncrement(), bVar)));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 4) {
            HMSLog.m7976c("HuaweiApiManager", "Unknown message id: " + message.what);
            return false;
        }
        m9118a((HandlerMessageWrapper) message.obj);
        return true;
    }

    /* renamed from: a */
    private void m9118a(HandlerMessageWrapper qVar) {
        HuaweiApi<?> bVar = qVar.f15563b;
        C3256a<?> aVar = this.f15516e.get(bVar.m9187b());
        if (aVar == null) {
            aVar = new C3256a<>(bVar);
            this.f15516e.put(bVar.m9187b(), aVar);
        }
        aVar.m9109a((TaskApiCallWrapper) qVar.f15562a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HuaweiApiManager.java */
    /* renamed from: com.huawei.hms.common.internal.g$b */
    /* loaded from: classes.dex */
    public static class C3261b {

        /* renamed from: a */
        private final TaskApiCallWrapper f15530a;

        /* renamed from: b */
        private final AnyClient.AbstractC3250a f15531b;

        C3261b(TaskApiCallWrapper nVar, AnyClient.AbstractC3250a aVar) {
            this.f15530a = nVar;
            this.f15531b = aVar;
        }

        /* renamed from: a */
        TaskApiCallWrapper m9097a() {
            return this.f15530a;
        }

        /* renamed from: b */
        AnyClient.AbstractC3250a m9096b() {
            return this.f15531b;
        }
    }

    /* compiled from: HuaweiApiManager.java */
    /* renamed from: com.huawei.hms.common.internal.g$a */
    /* loaded from: classes.dex */
    public class C3256a<OptionsT extends Api.AbstractC3231a> implements BaseHmsClient.AbstractC3253a, BaseHmsClient.AbstractC3254b {

        /* renamed from: c */
        private final AnyClient f15519c;

        /* renamed from: e */
        private final ConnectionManagerKey f15521e;

        /* renamed from: f */
        private final HuaweiApi<OptionsT> f15522f;

        /* renamed from: b */
        private final Queue<C3261b> f15518b = new LinkedList();

        /* renamed from: d */
        private ConnectionResult f15520d = null;

        C3256a(HuaweiApi<OptionsT> bVar) {
            this.f15522f = bVar;
            this.f15519c = bVar.m9189a(HuaweiApiManager.this.f15514c.getLooper(), this);
            this.f15521e = bVar.m9187b();
        }

        /* renamed from: a */
        void m9109a(TaskApiCallWrapper nVar) {
            HMSLog.m7977b("HuaweiApiManager", "sendRequest");
            Checker.m8320a(HuaweiApiManager.this.f15514c);
            C3261b b = m9103b(nVar);
            int g = nVar.m9045a().mo8988g();
            if (!this.f15519c.m9171g_()) {
                this.f15518b.add(b);
                ConnectionResult dVar = this.f15520d;
                if (dVar == null || dVar.m9259a() == 0) {
                    m9106b(g);
                } else {
                    mo9114a(this.f15520d);
                }
            } else if (HMSPackageManager.m8279a(this.f15522f.m9181g()).m8280a(g)) {
                m9110a(b);
            } else {
                m9107b();
                this.f15518b.add(b);
                m9106b(g);
            }
        }

        /* renamed from: a */
        private String m9108a(String str, String str2) {
            return TextUtils.isEmpty(str) ? TransactionIdCreater.m9043a(this.f15522f.m9183e(), str2) : str;
        }

        /* renamed from: a */
        private void m9110a(C3261b bVar) {
            String b = bVar.m9097a().m9045a().m9051b();
            RequestHeader jVar = new RequestHeader();
            jVar.m9088a(b.split("\\.")[0]);
            jVar.m9085b(b);
            jVar.m9083c(this.f15522f.m9183e() + "|" + this.f15522f.m9182f());
            jVar.m9081d(this.f15522f.m9181g().getPackageName());
            jVar.m9079e(this.f15519c.m9169j());
            TaskApiCall a = bVar.m9097a().m9045a();
            jVar.m9077f(m9108a(a.m9049c(), b));
            jVar.m9089a(a.m9047e());
            jVar.m9090a(this.f15522f.m9180h());
            jVar.m9086b(this.f15522f.m9193a() > a.m9046f() ? this.f15522f.m9193a() : a.m9046f());
            this.f15519c.mo9128a(jVar, a.m9048d(), bVar.m9096b());
        }

        /* renamed from: b */
        private C3261b m9103b(final TaskApiCallWrapper nVar) {
            return new C3261b(nVar, new AnyClient.AbstractC3250a() { // from class: com.huawei.hms.common.internal.g.a.1
                @Override // com.huawei.hms.common.internal.AnyClient.AbstractC3250a
                /* renamed from: a */
                public void mo9098a(IMessageEntity bVar, String str) {
                    if (!(bVar instanceof ResponseHeader)) {
                        HMSLog.m7975d("HuaweiApiManager", "header is not instance of ResponseHeader");
                        return;
                    }
                    ResponseHeader lVar = (ResponseHeader) bVar;
                    if (!TextUtils.isEmpty(lVar.m9054j())) {
                        HMSLog.m7975d("HuaweiApiManager", "Response has resolution: " + lVar.m9054j());
                    }
                    HiAnalyticsInnerClient.m7981a(C3256a.this.f15522f.m9181g(), lVar, String.valueOf(C3256a.this.f15522f.m9180h()));
                    nVar.m9045a().m9050b(C3256a.this.f15519c, lVar, str, nVar.m9044b());
                }
            });
        }

        /* renamed from: b */
        boolean m9107b() {
            Checker.m8320a(HuaweiApiManager.this.f15514c);
            this.f15519c.m9173a();
            return true;
        }

        /* renamed from: b */
        synchronized void m9106b(int i) {
            Checker.m8320a(HuaweiApiManager.this.f15514c);
            if (this.f15519c.m9171g_()) {
                HMSLog.m7979a("HuaweiApiManager", "client is connected");
            } else if (this.f15519c.m9170h_()) {
                HMSLog.m7979a("HuaweiApiManager", "client is isConnecting");
            } else {
                this.f15519c.m9172a(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m9105b(ConnectionResult dVar) {
            Checker.m8320a(HuaweiApiManager.this.f15514c);
            this.f15520d = dVar;
            boolean z = true;
            for (C3261b bVar : this.f15518b) {
                TaskApiCallWrapper a = bVar.m9097a();
                ResponseHeader lVar = new ResponseHeader(1, 907135003, "Connection Failed:" + m9100c(dVar) + "(" + dVar.m9259a() + ")");
                lVar.m9059f(a.m9045a().m9049c());
                HiAnalyticsInnerClient.m7981a(this.f15522f.m9181g(), lVar, String.valueOf(this.f15522f.m9180h()));
                if (this.f15520d.m9257c() != null && z) {
                    lVar.m9071a(this.f15520d.m9257c());
                    z = false;
                }
                a.m9045a().m9050b(this.f15519c, lVar, null, a.m9044b());
            }
            this.f15518b.clear();
            this.f15520d = null;
            this.f15519c.m9173a();
            HuaweiApiManager.this.f15516e.remove(this.f15521e);
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.AbstractC3254b
        /* renamed from: a */
        public void mo9114a(final ConnectionResult dVar) {
            HMSLog.m7977b("HuaweiApiManager", "onConnectionFailed");
            if (Looper.myLooper() == HuaweiApiManager.this.f15514c.getLooper()) {
                m9105b(dVar);
            } else {
                HuaweiApiManager.this.f15514c.post(new Runnable() { // from class: com.huawei.hms.common.internal.g.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C3256a.this.m9105b(dVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m9102c() {
            Checker.m8320a(HuaweiApiManager.this.f15514c);
            this.f15520d = null;
            for (C3261b bVar : this.f15518b) {
                m9110a(bVar);
            }
            this.f15518b.clear();
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.AbstractC3253a
        /* renamed from: a */
        public void mo9116a() {
            HMSLog.m7979a("HuaweiApiManager", "onConnected");
            if (Looper.myLooper() == HuaweiApiManager.this.f15514c.getLooper()) {
                m9102c();
            } else {
                HuaweiApiManager.this.f15514c.post(new Runnable() { // from class: com.huawei.hms.common.internal.g.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        C3256a.this.m9102c();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m9101c(int i) {
            Checker.m8320a(HuaweiApiManager.this.f15514c);
            for (C3261b bVar : this.f15518b) {
                TaskApiCallWrapper a = bVar.m9097a();
                ResponseHeader lVar = new ResponseHeader(1, 907135003, "Connection Suspended");
                lVar.m9059f(a.m9045a().m9049c());
                a.m9045a().m9050b(this.f15519c, lVar, null, a.m9044b());
            }
            this.f15518b.clear();
            this.f15520d = null;
            this.f15519c.m9173a();
            HuaweiApiManager.this.f15516e.remove(this.f15521e);
        }

        @Override // com.huawei.hms.common.internal.BaseHmsClient.AbstractC3253a
        /* renamed from: a */
        public void mo9115a(final int i) {
            HMSLog.m7977b("HuaweiApiManager", "onConnectionSuspended");
            if (Looper.myLooper() == HuaweiApiManager.this.f15514c.getLooper()) {
                m9101c(i);
            } else {
                HuaweiApiManager.this.f15514c.post(new Runnable() { // from class: com.huawei.hms.common.internal.g.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        C3256a.this.m9101c(i);
                    }
                });
            }
        }

        /* renamed from: c */
        private String m9100c(ConnectionResult dVar) {
            if (C3419n.m8215e(this.f15522f.m9181g())) {
                int a = dVar.m9259a();
                if (a == -1) {
                    return "get update result, but has other error codes";
                }
                if (a == 3) {
                    return "HuaWei Mobile Service is disabled";
                }
                if (a == 8) {
                    return "internal error";
                }
                if (a == 10) {
                    return "application configuration error, please developer check configuration";
                }
                if (a == 13) {
                    return "update cancelled";
                }
                if (a == 21) {
                    return "device is too old to be support";
                }
                switch (a) {
                    case 25:
                        return "failed to get update result";
                    case 26:
                        return "update failed, because no activity incoming, can't pop update page";
                    case 27:
                        return "there is already an update popup at the front desk, but it hasn't been clicked or it is not effective for a while";
                    default:
                        return "unknown errorReason";
                }
            } else {
                int a2 = dVar.m9259a();
                return a2 != -1 ? a2 != 8 ? a2 != 10 ? "unknown errorReason" : "application configuration error, please developer check configuration" : "internal error" : "get update result, but has other error codes";
            }
        }
    }
}
