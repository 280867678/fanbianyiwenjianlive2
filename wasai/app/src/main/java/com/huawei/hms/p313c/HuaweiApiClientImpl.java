package com.huawei.hms.p313c;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.common.p314a.ConnectionPostProcessor;
import com.huawei.hms.p313c.Api;
import com.huawei.hms.p313c.HuaweiApiClient;
import com.huawei.hms.p318e.p319a.IAIDLInvoke;
import com.huawei.hms.p331i.C3419n;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.p337a.AbstractC3438c;
import com.huawei.hms.support.api.p337a.ResultCallback;
import com.huawei.hms.support.api.p337a.Status;
import com.huawei.hms.support.api.p337a.SubAppInfo;
import com.huawei.hms.support.api.p338b.ConnectService;
import com.huawei.hms.support.api.p339c.p340a.ConnectInfo;
import com.huawei.hms.support.api.p339c.p340a.ConnectResp;
import com.huawei.hms.support.api.p339c.p340a.DisconnectInfo;
import com.huawei.hms.support.api.p339c.p340a.DisconnectResp;
import com.huawei.hms.support.api.p339c.p340a.JosGetNoticeResp;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p351d.HMSPublishStateHolder;
import com.huawei.updatesdk.C3477a;
import com.huawei.updatesdk.service.otaupdate.AbstractC3579a;
import com.huawei.updatesdk.service.p371b.p372a.C3527a;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.huawei.hms.c.g */
/* loaded from: classes.dex */
public class HuaweiApiClientImpl extends HuaweiApiClient implements ServiceConnection, AbstractC3438c {

    /* renamed from: a */
    private static final Object f15413a = new Object();

    /* renamed from: b */
    private static final Object f15414b = new Object();

    /* renamed from: c */
    private final Context f15415c;

    /* renamed from: d */
    private final String f15416d;

    /* renamed from: e */
    private String f15417e;

    /* renamed from: f */
    private String f15418f;

    /* renamed from: g */
    private volatile IAIDLInvoke f15419g;

    /* renamed from: h */
    private String f15420h;

    /* renamed from: i */
    private WeakReference<Activity> f15421i;

    /* renamed from: j */
    private WeakReference<Activity> f15422j;

    /* renamed from: k */
    private boolean f15423k;

    /* renamed from: l */
    private AtomicInteger f15424l;

    /* renamed from: m */
    private List<Object> f15425m;

    /* renamed from: n */
    private Map<Api<?>, Api.AbstractC3231a> f15426n;

    /* renamed from: o */
    private SubAppInfo f15427o;

    /* renamed from: p */
    private int f15428p;

    /* renamed from: q */
    private final ReentrantLock f15429q;

    /* renamed from: r */
    private final Condition f15430r;

    /* renamed from: s */
    private ConnectionResult f15431s;

    /* renamed from: t */
    private HuaweiApiClient.AbstractC3238a f15432t;

    /* renamed from: u */
    private HuaweiApiClient.AbstractC3239b f15433u;

    /* renamed from: v */
    private Handler f15434v;

    /* renamed from: w */
    private Handler f15435w;

    /* renamed from: x */
    private CheckUpdatelistener f15436x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HuaweiApiClientImpl.java */
    /* renamed from: com.huawei.hms.c.g$1 */
    /* loaded from: classes.dex */
    public class C32401 implements AbstractC3579a {

        /* renamed from: a */
        final /* synthetic */ HuaweiApiClientImpl f15437a;

        @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
        /* renamed from: a */
        public void mo7397a(Intent intent) {
            if (intent != null && this.f15437a.f15436x != null) {
                try {
                    int intExtra = intent.getIntExtra("status", -99);
                    int intExtra2 = intent.getIntExtra("failcause", -99);
                    boolean booleanExtra = intent.getBooleanExtra("compulsoryUpdateCancel", false);
                    HMSLog.m7977b("HuaweiApiClientImpl", "onUpdateInfo status: " + intExtra + ",failcause: " + intExtra2 + ",isExit: " + booleanExtra);
                    if (intExtra == 7) {
                        C3527a aVar = (C3527a) intent.getSerializableExtra("updatesdk_update_info");
                        if (aVar != null) {
                            HMSLog.m7977b("HuaweiApiClientImpl", "onUpdateInfo: " + aVar.toString());
                        }
                        this.f15437a.f15436x.m9260a(1);
                    } else if (intExtra == 3) {
                        this.f15437a.f15436x.m9260a(0);
                    } else {
                        this.f15437a.f15436x.m9260a(-1);
                    }
                    this.f15437a.f15436x = null;
                } catch (Exception e) {
                    HMSLog.m7975d("HuaweiApiClientImpl", "intent has some error" + e.getMessage());
                    this.f15437a.f15436x.m9260a(-1);
                }
            }
        }

        @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
        /* renamed from: b */
        public void mo7395b(Intent intent) {
            if (intent != null) {
                int intExtra = intent.getIntExtra("downloadStatus", -99);
                int intExtra2 = intent.getIntExtra("installState", -99);
                int intExtra3 = intent.getIntExtra("installType", -99);
                HMSLog.m7977b("HuaweiApiClientImpl", "onMarketInstallInfo installState: " + intExtra2 + ",installType: " + intExtra3 + ",downloadCode: " + intExtra);
            }
        }

        @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
        /* renamed from: a */
        public void mo7398a(int i) {
            HMSLog.m7975d("HuaweiApiClientImpl", "onMarketStoreError responseCode: " + i);
        }

        @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
        /* renamed from: b */
        public void mo7396b(int i) {
            HMSLog.m7975d("HuaweiApiClientImpl", "onUpdateStoreError responseCode: " + i);
        }
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: b */
    public Context mo8053b() {
        return this.f15415c;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: c */
    public String mo8052c() {
        return this.f15415c.getPackageName();
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: d */
    public String mo8051d() {
        return this.f15417e;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: e */
    public String mo8050e() {
        return this.f15418f;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: f */
    public String mo8049f() {
        return IPCTransport.class.getName();
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: g */
    public final SubAppInfo mo8048g() {
        return this.f15427o;
    }

    /* renamed from: h */
    public Map<Api<?>, Api.AbstractC3231a> m9229h() {
        return this.f15426n;
    }

    @Override // com.huawei.hms.support.api.p337a.AidlApiClient
    /* renamed from: i */
    public IAIDLInvoke mo8054i() {
        return this.f15419g;
    }

    @Override // com.huawei.hms.support.api.p337a.ApiClient
    /* renamed from: j */
    public String mo8047j() {
        return this.f15420h;
    }

    @Override // com.huawei.hms.p313c.HuaweiApiClient
    /* renamed from: a */
    public void mo9245a(Activity activity) {
        HMSLog.m7977b("HuaweiApiClientImpl", "====== HMSSDK version: 50000301 ======");
        int i = this.f15424l.get();
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter connect, Connection Status: " + i);
        if (i != 3 && i != 5 && i != 2 && i != 4) {
            if (activity != null) {
                this.f15421i = new WeakReference<>(activity);
                this.f15422j = new WeakReference<>(activity);
            }
            this.f15417e = TextUtils.isEmpty(this.f15416d) ? C3419n.m8225a(this.f15415c) : this.f15416d;
            int n = m9225n();
            HMSLog.m7977b("HuaweiApiClientImpl", "connect minVersion:" + n);
            HuaweiApiAvailability.m9253a(n);
            int a = HuaweiMobileServicesUtil.m9210a(this.f15415c, n);
            HMSLog.m7977b("HuaweiApiClientImpl", "In connect, isHuaweiMobileServicesAvailable result: " + a);
            this.f15428p = HMSPackageManager.m8279a(this.f15415c).m8275c();
            if (a == 0) {
                m9233c(5);
                if (this.f15419g == null) {
                    m9222q();
                    return;
                }
                m9233c(2);
                m9217v();
                m9220s();
            } else if (this.f15433u == null) {
            } else {
                if (a == 1 && HMSPublishStateHolder.m7923a() == 0) {
                    m9246a(a);
                } else {
                    m9238b(a);
                }
            }
        }
    }

    /* renamed from: a */
    private void m9246a(final int i) {
        Activity activity = this.f15421i.get();
        if (!C3419n.m8215e(activity.getApplicationContext())) {
            m9238b(i);
        }
        C3477a.m7801a(activity, "com.huawei.hms", new AbstractC3579a() { // from class: com.huawei.hms.c.g.2
            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: a */
            public void mo7397a(Intent intent) {
                if (intent != null) {
                    try {
                        int intExtra = intent.getIntExtra("status", -99);
                        HMSLog.m7977b("HuaweiApiClientImpl", "CheckUpdateCallBack status is " + intExtra);
                        String stringExtra = intent.getStringExtra("failreason");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            HMSLog.m7975d("HuaweiApiClientImpl", "checkTargetAppUpdate reason is " + stringExtra);
                        }
                        if (intExtra == 7) {
                            Serializable serializableExtra = intent.getSerializableExtra("updatesdk_update_info");
                            if ((serializableExtra instanceof C3527a) && ((C3527a) serializableExtra).m7576g().equalsIgnoreCase("com.huawei.hms")) {
                                HMSLog.m7977b("HuaweiApiClientImpl", "com.huawei.hms has already be published");
                                HMSPublishStateHolder.m7922a(1);
                            }
                        }
                    } catch (Exception e) {
                        HMSLog.m7975d("HuaweiApiClientImpl", "intent has some error" + e.getMessage());
                    }
                }
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                HuaweiApiClientImpl.this.m9238b(i);
            }

            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: b */
            public void mo7395b(Intent intent) {
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                HuaweiApiClientImpl.this.m9238b(i);
            }

            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: a */
            public void mo7398a(int i2) {
                HMSLog.m7975d("HuaweiApiClientImpl", "onMarketStoreError responseCode: " + i2);
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                HuaweiApiClientImpl.this.m9238b(i);
            }

            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: b */
            public void mo7396b(int i2) {
                HMSLog.m7975d("HuaweiApiClientImpl", "onUpdateStoreError responseCode: " + i2);
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                HuaweiApiClientImpl.this.m9238b(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9238b(int i) {
        PendingIntent pendingIntent;
        WeakReference<Activity> weakReference = this.f15421i;
        if (weakReference == null || weakReference.get() == null) {
            pendingIntent = null;
        } else {
            pendingIntent = HuaweiApiAvailability.m9252b().mo9201a(this.f15421i.get(), i);
            HMSLog.m7977b("HuaweiApiClientImpl", "connect 2.0 fail: " + i);
        }
        ConnectionResult dVar = new ConnectionResult(i, pendingIntent);
        this.f15433u.m9248a(dVar);
        this.f15431s = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m9226m() {
        if (this.f15433u != null) {
            int i = C3419n.m8216d(this.f15415c) ? 7 : 6;
            PendingIntent pendingIntent = null;
            WeakReference<Activity> weakReference = this.f15421i;
            if (!(weakReference == null || weakReference.get() == null)) {
                pendingIntent = HuaweiApiAvailability.m9252b().mo9201a(this.f15421i.get(), i);
            }
            ConnectionResult dVar = new ConnectionResult(i, pendingIntent);
            this.f15433u.m9248a(dVar);
            this.f15431s = dVar;
        }
    }

    /* renamed from: n */
    private int m9225n() {
        int b = C3419n.m8219b(this.f15415c);
        if (b != 0 && b >= 20503000) {
            return b;
        }
        int o = m9224o();
        if (m9223p()) {
            if (o < 20503000) {
                return 20503000;
            }
            return o;
        } else if (o < 20600000) {
            return 20600000;
        } else {
            return o;
        }
    }

    /* renamed from: o */
    private int m9224o() {
        Integer num;
        int intValue;
        Map<Api<?>, Api.AbstractC3231a> h = m9229h();
        int i = 0;
        if (h == null) {
            return 0;
        }
        for (Api<?> aVar : h.keySet()) {
            String a = aVar.m9276a();
            if (!TextUtils.isEmpty(a) && (num = HuaweiApiAvailability.m9254a().get(a)) != null && (intValue = num.intValue()) > i) {
                i = intValue;
            }
        }
        return i;
    }

    /* renamed from: p */
    private boolean m9223p() {
        Map<Api<?>, Api.AbstractC3231a> map = this.f15426n;
        if (map == null) {
            return false;
        }
        for (Api<?> aVar : map.keySet()) {
            if ("HuaweiGame.API".equals(aVar.m9276a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m9233c(int i) {
        this.f15424l.set(i);
        if (i == 1 || i == 3 || i == 2) {
            this.f15429q.lock();
            try {
                this.f15430r.signalAll();
            } finally {
                this.f15429q.unlock();
            }
        }
    }

    /* renamed from: q */
    private void m9222q() {
        Intent intent = new Intent("com.huawei.hms.core.aidlservice");
        intent.setPackage(HMSPackageManager.m8279a(this.f15415c).m8277b());
        synchronized (f15413a) {
            if (this.f15415c.bindService(intent, this, 1)) {
                m9221r();
                return;
            }
            m9233c(1);
            HMSLog.m7975d("HuaweiApiClientImpl", "In connect, bind core service fail");
            m9226m();
        }
    }

    /* renamed from: r */
    private void m9221r() {
        Handler handler = this.f15434v;
        if (handler != null) {
            handler.removeMessages(2);
        } else {
            this.f15434v = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.c.g.3
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    if (message == null || message.what != 2) {
                        return false;
                    }
                    HMSLog.m7975d("HuaweiApiClientImpl", "In connect, bind core service time out");
                    if (HuaweiApiClientImpl.this.f15424l.get() == 5) {
                        HuaweiApiClientImpl.this.m9233c(1);
                        HuaweiApiClientImpl.this.m9226m();
                    }
                    return true;
                }
            });
        }
        this.f15434v.sendEmptyMessageDelayed(2, 5000L);
    }

    /* renamed from: s */
    private void m9220s() {
        synchronized (f15414b) {
            if (this.f15435w != null) {
                this.f15435w.removeMessages(3);
            } else {
                this.f15435w = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.huawei.hms.c.g.4
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        if (message == null || message.what != 3) {
                            return false;
                        }
                        HMSLog.m7975d("HuaweiApiClientImpl", "In connect, process time out");
                        if (HuaweiApiClientImpl.this.f15424l.get() == 2) {
                            HuaweiApiClientImpl.this.m9233c(1);
                        }
                        return true;
                    }
                });
            }
            boolean sendEmptyMessageDelayed = this.f15435w.sendEmptyMessageDelayed(3, 3000L);
            HMSLog.m7979a("HuaweiApiClientImpl", "sendEmptyMessageDelayed for onConnectionResult 3 seconds. the result is : " + sendEmptyMessageDelayed);
        }
    }

    /* renamed from: d */
    private void m9231d(int i) {
        if (i == 2) {
            synchronized (f15413a) {
                if (this.f15434v != null) {
                    this.f15434v.removeMessages(i);
                    this.f15434v = null;
                }
            }
        }
        if (i == 3) {
            synchronized (f15414b) {
                if (this.f15435w != null) {
                    this.f15435w.removeMessages(i);
                    this.f15435w = null;
                }
            }
        }
        synchronized (f15413a) {
            if (this.f15434v != null) {
                this.f15434v.removeMessages(2);
                this.f15434v = null;
            }
        }
    }

    @Override // com.huawei.hms.p313c.HuaweiApiClient
    /* renamed from: a */
    public void mo9247a() {
        int i = this.f15424l.get();
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter disconnect, Connection Status: " + i);
        switch (i) {
            case 1:
            case 4:
            default:
                return;
            case 2:
                m9233c(4);
                return;
            case 3:
                m9233c(4);
                m9219t();
                return;
            case 5:
                m9231d(2);
                m9233c(4);
                return;
        }
    }

    /* renamed from: k */
    public Activity m9228k() {
        WeakReference<Activity> weakReference = this.f15422j;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: t */
    private void m9219t() {
        ConnectService.m8030a(this, m9218u()).mo8046a(new C3246b(this, null));
    }

    /* renamed from: u */
    private DisconnectInfo m9218u() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.AbstractC3231a> map = this.f15426n;
        if (map != null) {
            for (Api<?> aVar : map.keySet()) {
                arrayList.add(aVar.m9276a());
            }
        }
        return new DisconnectInfo(this.f15425m, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m9239a(ResolveResult<DisconnectResp> cVar) {
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter onDisconnectionResult, disconnect from server result: " + cVar.mo8041b().m8043a());
        m9215x();
        m9233c(1);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter onServiceConnected.");
        m9231d(2);
        this.f15419g = IAIDLInvoke.AbstractBinderC3270a.m9023a(iBinder);
        if (this.f15419g == null) {
            HMSLog.m7975d("HuaweiApiClientImpl", "In onServiceConnected, mCoreService must not be null.");
            m9215x();
            m9233c(1);
            if (this.f15433u != null) {
                PendingIntent pendingIntent = null;
                WeakReference<Activity> weakReference = this.f15421i;
                if (!(weakReference == null || weakReference.get() == null)) {
                    pendingIntent = HuaweiApiAvailability.m9252b().mo9201a(this.f15421i.get(), 10);
                }
                ConnectionResult dVar = new ConnectionResult(10, pendingIntent);
                this.f15433u.m9248a(dVar);
                this.f15431s = dVar;
            }
        } else if (this.f15424l.get() == 5) {
            m9233c(2);
            m9217v();
            m9220s();
        } else if (this.f15424l.get() != 3) {
            m9215x();
        }
    }

    /* renamed from: v */
    private void m9217v() {
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter sendConnectApiServceRequest.");
        ConnectService.m8031a(this, m9216w()).mo8046a(new C3244a(this, null));
    }

    /* renamed from: w */
    private ConnectInfo m9216w() {
        String d = new PackageManagerHelper(this.f15415c).m8244d(this.f15415c.getPackageName());
        if (d == null) {
            d = "";
        }
        SubAppInfo iVar = this.f15427o;
        return new ConnectInfo(m9227l(), this.f15425m, d, iVar == null ? null : iVar.m8035a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m9234b(ResolveResult<ConnectResp> cVar) {
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter onConnectionResult");
        if (this.f15419g == null || this.f15424l.get() != 2) {
            HMSLog.m7975d("HuaweiApiClientImpl", "Invalid onConnectionResult");
            return;
        }
        m9231d(3);
        ConnectResp a = cVar.m8025a();
        if (a != null) {
            this.f15420h = a.f16257b;
        }
        SubAppInfo iVar = this.f15427o;
        PendingIntent pendingIntent = null;
        String a2 = iVar == null ? null : iVar.m8035a();
        if (!TextUtils.isEmpty(a2)) {
            this.f15417e = a2;
        }
        int a3 = cVar.mo8041b().m8043a();
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter onConnectionResult, connect to server result: " + a3);
        if (Status.f16237a.equals(cVar.mo8041b())) {
            if (cVar.m8025a() != null) {
                ProtocolNegotiate.m9206a().m9205a(cVar.m8025a().f16256a);
            }
            m9233c(3);
            this.f15431s = null;
            HuaweiApiClient.AbstractC3238a aVar = this.f15432t;
            if (aVar != null) {
                aVar.m9250a();
            }
            if (this.f15421i != null) {
                m9214y();
            }
            for (Map.Entry<Api<?>, Api.AbstractC3231a> entry : m9229h().entrySet()) {
                if (entry.getKey().m9275b() != null && !entry.getKey().m9275b().isEmpty()) {
                    HMSLog.m7977b("HuaweiApiClientImpl", "Enter onConnectionResult, get the ConnetctPostList ");
                    for (ConnectionPostProcessor aVar2 : entry.getKey().m9275b()) {
                        HMSLog.m7977b("HuaweiApiClientImpl", "Enter onConnectionResult, processor.run");
                        aVar2.m9194a(this, this.f15421i);
                    }
                }
            }
        } else if (cVar.mo8041b() == null || cVar.mo8041b().m8043a() != 1001) {
            m9215x();
            m9233c(1);
            if (this.f15433u != null) {
                WeakReference<Activity> weakReference = this.f15421i;
                if (!(weakReference == null || weakReference.get() == null)) {
                    pendingIntent = HuaweiApiAvailability.m9252b().mo9201a(this.f15421i.get(), a3);
                }
                ConnectionResult dVar = new ConnectionResult(a3, pendingIntent);
                this.f15433u.m9248a(dVar);
                this.f15431s = dVar;
            }
        } else {
            m9215x();
            m9233c(1);
            HuaweiApiClient.AbstractC3238a aVar3 = this.f15432t;
            if (aVar3 != null) {
                aVar3.m9249a(3);
            }
        }
    }

    /* renamed from: x */
    private void m9215x() {
        C3419n.m8223a(this.f15415c, this);
        this.f15419g = null;
    }

    /* renamed from: y */
    private void m9214y() {
        if (this.f15423k) {
            HMSLog.m7977b("HuaweiApiClientImpl", "Connect notice has been shown.");
        } else if (HuaweiApiAvailability.m9252b().mo9199a(this.f15415c) == 0) {
            ConnectService.m8032a(this, 0, "5.0.0.301").mo8046a(new C3248c(this, null));
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        HMSLog.m7977b("HuaweiApiClientImpl", "Enter onServiceDisconnected.");
        this.f15419g = null;
        m9233c(1);
        HuaweiApiClient.AbstractC3238a aVar = this.f15432t;
        if (aVar != null) {
            aVar.m9249a(1);
        }
    }

    /* renamed from: l */
    public List<String> m9227l() {
        ArrayList arrayList = new ArrayList();
        Map<Api<?>, Api.AbstractC3231a> map = this.f15426n;
        if (map != null) {
            for (Api<?> aVar : map.keySet()) {
                arrayList.add(aVar.m9276a());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HuaweiApiClientImpl.java */
    /* renamed from: com.huawei.hms.c.g$b */
    /* loaded from: classes.dex */
    public class C3246b implements ResultCallback<ResolveResult<DisconnectResp>> {
        private C3246b() {
        }

        /* synthetic */ C3246b(HuaweiApiClientImpl gVar, C32401 r2) {
            this();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo8044a(final ResolveResult<DisconnectResp> cVar) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.huawei.hms.c.g.b.1
                @Override // java.lang.Runnable
                public void run() {
                    HuaweiApiClientImpl.this.m9239a(cVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HuaweiApiClientImpl.java */
    /* renamed from: com.huawei.hms.c.g$a */
    /* loaded from: classes.dex */
    public class C3244a implements ResultCallback<ResolveResult<ConnectResp>> {
        private C3244a() {
        }

        /* synthetic */ C3244a(HuaweiApiClientImpl gVar, C32401 r2) {
            this();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo8044a(final ResolveResult<ConnectResp> cVar) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.huawei.hms.c.g.a.1
                @Override // java.lang.Runnable
                public void run() {
                    HuaweiApiClientImpl.this.m9234b(cVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HuaweiApiClientImpl.java */
    /* renamed from: com.huawei.hms.c.g$c */
    /* loaded from: classes.dex */
    public class C3248c implements ResultCallback<ResolveResult<JosGetNoticeResp>> {
        private C3248c() {
        }

        /* synthetic */ C3248c(HuaweiApiClientImpl gVar, C32401 r2) {
            this();
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo8044a(ResolveResult<JosGetNoticeResp> cVar) {
            JosGetNoticeResp a;
            Intent b;
            if (cVar != null && cVar.mo8041b().m8038e() && (b = (a = cVar.m8025a()).m8019b()) != null && a.m8022a() == 0) {
                HMSLog.m7977b("HuaweiApiClientImpl", "get notice has intent.");
                Activity a2 = C3419n.m8227a((Activity) HuaweiApiClientImpl.this.f15421i.get(), HuaweiApiClientImpl.this.m9228k());
                if (a2 == null) {
                    HMSLog.m7975d("HuaweiApiClientImpl", "showNotice no valid activity!");
                    return;
                }
                HuaweiApiClientImpl.this.f15423k = true;
                a2.startActivity(b);
            }
        }
    }
}
