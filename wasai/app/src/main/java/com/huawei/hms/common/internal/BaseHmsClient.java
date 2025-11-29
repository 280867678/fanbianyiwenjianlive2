package com.huawei.hms.common.internal;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import com.huawei.hms.p304a.AvailableAdapter;
import com.huawei.hms.p304a.BinderAdapter;
import com.huawei.hms.p313c.ConnectionResult;
import com.huawei.hms.p313c.HuaweiApiAvailability;
import com.huawei.hms.p313c.IPCTransport;
import com.huawei.hms.p318e.p319a.IAIDLInvoke;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.support.api.p337a.AidlApiClient;
import com.huawei.hms.support.api.p337a.SubAppInfo;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.huawei.hms.common.internal.c */
/* loaded from: classes.dex */
public abstract class BaseHmsClient implements AidlApiClient {

    /* renamed from: b */
    private static final Object f15481b = new Object();

    /* renamed from: a */
    protected String f15482a;

    /* renamed from: d */
    private final Context f15484d;

    /* renamed from: e */
    private String f15485e;

    /* renamed from: f */
    private final ClientSettings f15486f;

    /* renamed from: g */
    private volatile IAIDLInvoke f15487g;

    /* renamed from: i */
    private final AbstractC3253a f15489i;

    /* renamed from: j */
    private final AbstractC3254b f15490j;

    /* renamed from: l */
    private BinderAdapter f15492l;

    /* renamed from: c */
    private int f15483c = 0;

    /* renamed from: h */
    private final AtomicInteger f15488h = new AtomicInteger(1);

    /* renamed from: k */
    private Handler f15491k = null;

    /* compiled from: BaseHmsClient.java */
    /* renamed from: com.huawei.hms.common.internal.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC3253a {
        /* renamed from: a */
        void mo9116a();

        /* renamed from: a */
        void mo9115a(int i);
    }

    /* compiled from: BaseHmsClient.java */
    /* renamed from: com.huawei.hms.common.internal.c$b */
    /* loaded from: classes.dex */
    public interface AbstractC3254b {
        /* renamed from: a */
        void mo9114a(ConnectionResult dVar);
    }

    /* renamed from: l */
    public String m9149l() {
        return "com.huawei.hms.core.aidlservice";
    }

    @Deprecated
    /* renamed from: m */
    public int m9148m() {
        return 30000000;
    }

    public BaseHmsClient(Context context, ClientSettings dVar, AbstractC3254b bVar, AbstractC3253a aVar) {
        this.f15484d = context;
        this.f15486f = dVar;
        this.f15485e = this.f15486f.m9134b();
        this.f15490j = bVar;
        this.f15489i = aVar;
    }

    /* renamed from: h */
    public void m9152h() {
        m9150k();
    }

    /* renamed from: k */
    protected final void m9150k() {
        m9157c(3);
        AbstractC3253a aVar = this.f15489i;
        if (aVar != null) {
            aVar.mo9116a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m9146o() {
        HMSLog.m7977b("BaseHmsClient", "enter bindCoreService");
        this.f15492l = new BinderAdapter(this.f15484d, m9149l(), HMSPackageManager.m8279a(this.f15484d).m8277b());
        this.f15492l.m9344a(new BinderAdapter.AbstractC3225a() { // from class: com.huawei.hms.common.internal.c.1
            @Override // com.huawei.hms.p304a.BinderAdapter.AbstractC3225a
            /* renamed from: a */
            public void mo9141a(ComponentName componentName, IBinder iBinder) {
                HMSLog.m7977b("BaseHmsClient", "Enter onServiceConnected.");
                BaseHmsClient.this.f15487g = IAIDLInvoke.AbstractBinderC3270a.m9023a(iBinder);
                if (BaseHmsClient.this.f15487g == null) {
                    HMSLog.m7975d("BaseHmsClient", "Failed to get service as interface, trying to unbind.");
                    BaseHmsClient.this.f15492l.m9345a();
                    BaseHmsClient.this.m9157c(1);
                    BaseHmsClient.this.m9155d(10);
                    return;
                }
                BaseHmsClient.this.m9152h();
            }

            @Override // com.huawei.hms.p304a.BinderAdapter.AbstractC3225a
            /* renamed from: a */
            public void mo9144a(int i) {
                mo9143a(i, (PendingIntent) null);
            }

            @Override // com.huawei.hms.p304a.BinderAdapter.AbstractC3225a
            /* renamed from: a */
            public void mo9143a(int i, PendingIntent pendingIntent) {
                BaseHmsClient.this.m9165a(new ConnectionResult(10, pendingIntent));
                BaseHmsClient.this.f15487g = null;
            }

            @Override // com.huawei.hms.p304a.BinderAdapter.AbstractC3225a
            /* renamed from: a */
            public void mo9142a(ComponentName componentName) {
                HMSLog.m7977b("BaseHmsClient", "Enter onServiceDisconnected.");
                BaseHmsClient.this.m9157c(1);
                if (BaseHmsClient.this.f15489i != null) {
                    BaseHmsClient.this.f15489i.mo9115a(1);
                }
            }
        });
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: d */
    public String mo8051d() {
        return this.f15485e;
    }

    /* renamed from: g_ */
    public boolean m9153g_() {
        return this.f15488h.get() == 3 || this.f15488h.get() == 4;
    }

    /* renamed from: h_ */
    public boolean m9151h_() {
        return this.f15488h.get() == 5;
    }

    /* renamed from: a */
    public void m9168a() {
        int i = this.f15488h.get();
        HMSLog.m7977b("BaseHmsClient", "Enter disconnect, Connection Status: " + i);
        if (i != 1) {
            switch (i) {
                case 3:
                    BinderAdapter cVar = this.f15492l;
                    if (cVar != null) {
                        cVar.m9345a();
                    }
                    m9157c(1);
                    return;
                case 4:
                default:
                    return;
                case 5:
                    m9145p();
                    m9157c(4);
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m9157c(int i) {
        this.f15488h.set(i);
    }

    /* renamed from: p */
    private void m9145p() {
        synchronized (f15481b) {
            if (this.f15491k != null) {
                this.f15491k.removeMessages(2);
                this.f15491k = null;
            }
        }
    }

    /* renamed from: b */
    public void m9160b(int i) {
        HMSLog.m7977b("BaseHmsClient", "====== HMSSDK version: 50000301 ======");
        int i2 = this.f15488h.get();
        HMSLog.m7977b("BaseHmsClient", "Enter connect, Connection Status: " + i2);
        if (i2 != 3 && i2 != 5 && i2 != 4) {
            m9157c(5);
            if (m9148m() > i) {
                i = m9148m();
            }
            HMSLog.m7977b("BaseHmsClient", "connect minVersion:" + i);
            if (C3419n.m8215e(this.f15484d)) {
                AvailableAdapter aVar = new AvailableAdapter(i);
                int a = aVar.m9409a(this.f15484d);
                HMSLog.m7977b("BaseHmsClient", "check available result: " + a);
                if (a == 0) {
                    m9146o();
                } else if (aVar.m9411a(a)) {
                    HMSLog.m7977b("BaseHmsClient", "bindCoreService3.0 fail, start resolution now.");
                    m9166a(aVar);
                } else {
                    HMSLog.m7977b("BaseHmsClient", "bindCoreService3.0 fail: " + a + " is not resolvable.");
                    m9155d(a);
                }
            } else {
                int a2 = HuaweiApiAvailability.m9252b().mo9198a(this.f15484d, i);
                HMSLog.m7977b("BaseHmsClient", "HuaweiApiAvailability check available result: " + a2);
                if (a2 == 0) {
                    m9146o();
                } else {
                    m9155d(a2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m9166a(AvailableAdapter aVar) {
        HMSLog.m7977b("BaseHmsClient", "enter HmsCore resolution");
        if (!m9147n().m9130f()) {
            m9155d(26);
            return;
        }
        Activity a = C3419n.m8226a(m9147n().m9131e(), mo8053b());
        if (a != null) {
            aVar.m9410a(a, new AvailableAdapter.AbstractC3217a() { // from class: com.huawei.hms.common.internal.c.2
                @Override // com.huawei.hms.p304a.AvailableAdapter.AbstractC3217a
                /* renamed from: a */
                public void mo9140a(int i) {
                    if (i == 0) {
                        BaseHmsClient.this.m9146o();
                    } else {
                        BaseHmsClient.this.m9155d(i);
                    }
                }
            });
        } else {
            m9155d(26);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m9155d(int i) {
        HMSLog.m7977b("BaseHmsClient", "notifyFailed result: " + i);
        AbstractC3254b bVar = this.f15490j;
        if (bVar != null) {
            bVar.mo9114a(new ConnectionResult(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9165a(ConnectionResult dVar) {
        HMSLog.m7977b("BaseHmsClient", "notifyFailed result: " + dVar.m9259a());
        AbstractC3254b bVar = this.f15490j;
        if (bVar != null) {
            bVar.mo9114a(dVar);
        }
    }

    /* renamed from: a */
    public void m9167a(int i) {
        m9160b(i);
    }

    @Override // com.huawei.hms.support.api.p337a.AidlApiClient
    /* renamed from: i */
    public IAIDLInvoke mo8054i() {
        return this.f15487g;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: j */
    public String mo8047j() {
        return this.f15482a;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: b */
    public Context mo8053b() {
        return this.f15484d;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: g */
    public SubAppInfo mo8048g() {
        return this.f15486f.m9133c();
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: c */
    public String mo8052c() {
        return this.f15486f.m9139a();
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: e */
    public String mo8050e() {
        return this.f15486f.m9132d();
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: f */
    public String mo8049f() {
        return IPCTransport.class.getName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public ClientSettings m9147n() {
        return this.f15486f;
    }
}
