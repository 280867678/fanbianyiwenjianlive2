package com.p232b;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.LocationManagerBase;
import com.amap.api.location.UmidtokenInfo;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.tencent.imsdk.BaseConstants;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.b.cd */
/* loaded from: classes.dex */
public class AmapLocationManager implements LocationManagerBase {

    /* renamed from: b */
    public HandlerC2600c f12772b;

    /* renamed from: c */
    GpsLocation f12773c;

    /* renamed from: g */
    LastLocationManager f12777g;

    /* renamed from: j */
    Intent f12780j;

    /* renamed from: l */
    HandlerThreadC2599b f12782l;

    /* renamed from: p */
    ReportUtil f12786p;

    /* renamed from: v */
    HandlerC2598a f12792v;

    /* renamed from: y */
    private Context f12795y;

    /* renamed from: a */
    AMapLocationClientOption f12771a = new AMapLocationClientOption();

    /* renamed from: z */
    private boolean f12796z = false;

    /* renamed from: A */
    private volatile boolean f12766A = false;

    /* renamed from: d */
    ArrayList<AMapLocationListener> f12774d = new ArrayList<>();

    /* renamed from: e */
    boolean f12775e = false;

    /* renamed from: B */
    private boolean f12767B = true;

    /* renamed from: f */
    public boolean f12776f = true;

    /* renamed from: h */
    Messenger f12778h = null;

    /* renamed from: i */
    Messenger f12779i = null;

    /* renamed from: k */
    int f12781k = 0;

    /* renamed from: C */
    private boolean f12768C = true;

    /* renamed from: m */
    boolean f12783m = false;

    /* renamed from: n */
    AMapLocationClientOption.AMapLocationMode f12784n = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;

    /* renamed from: o */
    Object f12785o = new Object();

    /* renamed from: q */
    boolean f12787q = false;

    /* renamed from: r */
    ApsManager f12788r = null;

    /* renamed from: D */
    private H5LocationClient f12769D = null;

    /* renamed from: s */
    String f12789s = null;

    /* renamed from: E */
    private ServiceConnection f12770E = new ServiceConnection() { // from class: com.b.cd.1
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                AmapLocationManager.this.f12778h = new Messenger(iBinder);
                AmapLocationManager.this.f12796z = true;
                AmapLocationManager.this.f12787q = true;
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager", "onServiceConnected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            AmapLocationManager cdVar = AmapLocationManager.this;
            cdVar.f12778h = null;
            cdVar.f12796z = false;
        }
    };

    /* renamed from: t */
    boolean f12790t = false;

    /* renamed from: u */
    boolean f12791u = false;

    /* renamed from: w */
    String f12793w = null;

    /* renamed from: x */
    boolean f12794x = false;

    /* compiled from: AmapLocationManager.java */
    /* renamed from: com.b.cd$a */
    /* loaded from: classes.dex */
    public class HandlerC2598a extends Handler {
        public HandlerC2598a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                super.handleMessage(message);
                switch (message.what) {
                    case 1002:
                        AmapLocationManager.m12216a(AmapLocationManager.this, (AMapLocationListener) message.obj);
                        return;
                    case 1003:
                        AmapLocationManager.this.m12204d();
                        return;
                    case 1004:
                        AmapLocationManager.this.m12201e();
                        return;
                    case 1005:
                        AmapLocationManager.m12209b(AmapLocationManager.this, (AMapLocationListener) message.obj);
                        return;
                    case 1006:
                    case 1007:
                        return;
                    case 1008:
                        AmapLocationManager.m12193i(AmapLocationManager.this);
                        return;
                    case 1009:
                        AmapLocationManager.m12192j(AmapLocationManager.this);
                        return;
                    case 1010:
                        return;
                    case 1011:
                        AmapLocationManager.this.m12230a();
                        return;
                    case 1012:
                    case 1013:
                    default:
                        return;
                    case 1014:
                        AmapLocationManager.m12210b(AmapLocationManager.this, message);
                        return;
                    case 1015:
                        AmapLocationManager.this.f12773c.m11908a(AmapLocationManager.this.f12771a);
                        AmapLocationManager.this.m12227a(1025, (Object) null, 300000L);
                        return;
                    case 1016:
                        if (AmapLocationManager.this.f12773c.m11903b()) {
                            AmapLocationManager.this.m12227a(1016, (Object) null, 1000L);
                            return;
                        } else {
                            AmapLocationManager.m12198f(AmapLocationManager.this);
                            return;
                        }
                    case 1017:
                        AmapLocationManager.this.f12773c.m11914a();
                        AmapLocationManager.this.m12229a(1025);
                        return;
                    case 1018:
                        AmapLocationManager.this.f12771a = (AMapLocationClientOption) message.obj;
                        if (AmapLocationManager.this.f12771a != null) {
                            AmapLocationManager.m12194h(AmapLocationManager.this);
                            return;
                        }
                        return;
                    case 1019:
                    case Constants.WARN_ADM_PLAYOUT_ABNORMAL_FREQUENCY /* 1020 */:
                    case 1021:
                    case 1022:
                        return;
                    case 1023:
                        AmapLocationManager.m12205c(AmapLocationManager.this, message);
                        return;
                    case 1024:
                        AmapLocationManager.m12202d(AmapLocationManager.this, message);
                        return;
                    case 1025:
                        if (AmapLocationManager.this.f12773c != null) {
                            if (AmapLocationManager.this.f12773c.m11888f()) {
                                AmapLocationManager.this.f12773c.m11914a();
                                AmapLocationManager.this.f12773c.m11908a(AmapLocationManager.this.f12771a);
                            }
                            AmapLocationManager.this.m12227a(1025, (Object) null, 300000L);
                            return;
                        }
                        return;
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AMapLocationManage$MHandlerr", "handleMessage");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AmapLocationManager.java */
    /* renamed from: com.b.cd$b */
    /* loaded from: classes.dex */
    public static class HandlerThreadC2599b extends HandlerThread {

        /* renamed from: a */
        AmapLocationManager f12802a;

        public HandlerThreadC2599b(String str, AmapLocationManager cdVar) {
            super(str);
            this.f12802a = null;
            this.f12802a = cdVar;
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                this.f12802a.f12777g.m11877a();
                this.f12802a.m12197g();
                super.onLooperPrepared();
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable unused) {
            }
        }
    }

    /* compiled from: AmapLocationManager.java */
    /* renamed from: com.b.cd$c */
    /* loaded from: classes.dex */
    public class HandlerC2600c extends Handler {
        public HandlerC2600c() {
        }

        public HandlerC2600c(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                super.handleMessage(message);
                if (!AmapLocationManager.this.f12783m || C2607cm.m12088d()) {
                    int i = message.what;
                    if (i != 100) {
                        switch (i) {
                            case 1:
                                AmapLocationManager.m12218a(AmapLocationManager.this, message.getData());
                                return;
                            case 2:
                                break;
                            case 3:
                                return;
                            default:
                                switch (i) {
                                    case 5:
                                        Bundle data = message.getData();
                                        data.putBundle("optBundle", C2607cm.m12097a(AmapLocationManager.this.f12771a));
                                        AmapLocationManager.this.m12228a(10, data);
                                        return;
                                    case 6:
                                        Bundle data2 = message.getData();
                                        if (AmapLocationManager.this.f12773c != null) {
                                            AmapLocationManager.this.f12773c.m11911a(data2);
                                            return;
                                        }
                                        return;
                                    case 7:
                                        Bundle data3 = message.getData();
                                        AmapLocationManager.this.f12768C = data3.getBoolean("ngpsAble");
                                        return;
                                    case 8:
                                        ReportUtil.m12041a((String) null, 2141);
                                        break;
                                    default:
                                        return;
                                }
                        }
                        AmapLocationManager.m12217a(AmapLocationManager.this, message);
                        return;
                    }
                    AmapLocationManager.m12220a(AmapLocationManager.this);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager$MainHandler", "handleMessage");
            }
        }
    }

    public AmapLocationManager(Context context, Intent intent) {
        this.f12773c = null;
        this.f12780j = null;
        this.f12782l = null;
        this.f12786p = null;
        this.f12792v = null;
        this.f12795y = context;
        this.f12780j = intent;
        if (C2607cm.m12088d()) {
            try {
                RollBackDynamic.m12028a(this.f12795y, C2607cm.m12092b());
            } catch (Throwable unused) {
            }
        }
        try {
            this.f12772b = Looper.myLooper() == null ? new HandlerC2600c(this.f12795y.getMainLooper()) : new HandlerC2600c();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "init 1");
        }
        try {
            this.f12777g = new LastLocationManager(this.f12795y);
            this.f12782l = new HandlerThreadC2599b("amapLocManagerThread", this);
            this.f12782l.setPriority(5);
            this.f12782l.start();
            this.f12792v = m12225a(this.f12782l.getLooper());
            try {
                this.f12773c = new GpsLocation(this.f12795y, this.f12772b);
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, "AmapLocationManager", "init 3");
            }
            if (this.f12786p == null) {
                this.f12786p = new ReportUtil();
            }
        }
    }

    /* renamed from: a */
    private AMapLocationServer m12222a(Aps brVar) {
        if (!this.f12771a.isLocationCacheEnable()) {
            return null;
        }
        try {
            return brVar.m12378j();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "doFirstCacheLoc");
            return null;
        }
    }

    /* renamed from: a */
    private HandlerC2598a m12225a(Looper looper) {
        HandlerC2598a aVar;
        synchronized (this.f12785o) {
            this.f12792v = new HandlerC2598a(looper);
            aVar = this.f12792v;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12229a(int i) {
        synchronized (this.f12785o) {
            if (this.f12792v != null) {
                this.f12792v.removeMessages(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12228a(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.f12778h = null;
                    this.f12796z = false;
                }
                C2607cm.m12093a(th, "AmapLocationManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.f12789s)) {
            this.f12789s = C2607cm.m12091b(this.f12795y);
        }
        bundle.putString("c", this.f12789s);
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.setData(bundle);
        obtain.replyTo = this.f12779i;
        if (this.f12778h != null) {
            this.f12778h.send(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12227a(int i, Object obj, long j) {
        synchronized (this.f12785o) {
            if (this.f12792v != null) {
                Message obtain = Message.obtain();
                obtain.what = i;
                if (obj instanceof Bundle) {
                    obtain.setData((Bundle) obj);
                } else {
                    obtain.obj = obj;
                }
                this.f12792v.sendMessageDelayed(obtain, j);
            }
        }
    }

    /* renamed from: a */
    private void m12226a(Intent intent, boolean z) {
        if (this.f12795y != null) {
            if (Build.VERSION.SDK_INT >= 26 && z) {
                try {
                    this.f12795y.getClass().getMethod("startForegroundService", Intent.class).invoke(this.f12795y, intent);
                } catch (Throwable unused) {
                }
                this.f12794x = true;
            }
            this.f12795y.startService(intent);
            this.f12794x = true;
        }
    }

    /* renamed from: a */
    private void m12224a(AMapLocation aMapLocation) {
        try {
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    ReportUtil.m12040a("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || !this.f12773c.m11903b()) {
                aMapLocation.setAltitude(C2613cu.m11988b(aMapLocation.getAltitude()));
                aMapLocation.setBearing(C2613cu.m12010a(aMapLocation.getBearing()));
                aMapLocation.setSpeed(C2613cu.m12010a(aMapLocation.getSpeed()));
                Iterator<AMapLocationListener> it2 = this.f12774d.iterator();
                while (it2.hasNext()) {
                    try {
                        it2.next().onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: a */
    private synchronized void m12223a(AMapLocation aMapLocation, Throwable th, long j) {
        try {
            if (!C2607cm.m12088d() || aMapLocation != null) {
                if (aMapLocation == null) {
                    aMapLocation = new AMapLocation("");
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("amapLocation is null#0801");
                }
                if (!"gps".equalsIgnoreCase(aMapLocation.getProvider())) {
                    aMapLocation.setProvider("lbs");
                }
                AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
                aMapLocationQualityReport.setLocationMode(this.f12771a.getLocationMode());
                if (this.f12773c != null) {
                    aMapLocationQualityReport.setGPSSatellites(this.f12773c.m11891e());
                    aMapLocationQualityReport.setGpsStatus(this.f12773c.m11894d());
                }
                aMapLocationQualityReport.setWifiAble(C2613cu.m11961g(this.f12795y));
                aMapLocationQualityReport.setNetworkType(C2613cu.m11958h(this.f12795y));
                if (aMapLocation.getLocationType() == 1 || "gps".equalsIgnoreCase(aMapLocation.getProvider())) {
                    j = 0;
                }
                aMapLocationQualityReport.setNetUseTime(j);
                aMapLocation.setLocationQualityReport(aMapLocationQualityReport);
                if (this.f12766A) {
                    String str = this.f12793w;
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("loc", aMapLocation);
                    bundle.putString("lastLocNb", str);
                    m12227a(1014, bundle, 0L);
                    ReportUtil.m12051a(this.f12795y, aMapLocation);
                    ReportUtil.m12036b(this.f12795y, aMapLocation);
                    m12224a(aMapLocation.clone());
                }
                if (!this.f12783m || C2607cm.m12088d()) {
                    RollBackDynamic.m12026b(this.f12795y);
                    if (this.f12771a.isOnceLocation()) {
                        m12201e();
                    }
                }
            } else if (th != null) {
                RollBackDynamic.m12027a(this.f12795y, "loc", th.getMessage());
            } else {
                RollBackDynamic.m12027a(this.f12795y, "loc", "amaplocation is null");
            }
        } catch (Throwable th2) {
            C2607cm.m12093a(th2, "AmapLocationManager", "handlerLocation part3");
        }
    }

    /* renamed from: a */
    private static void m12221a(Aps brVar, AMapLocationServer aMapLocationServer) {
        if (aMapLocationServer != null) {
            try {
                if (aMapLocationServer.getErrorCode() == 0) {
                    brVar.m12394a(aMapLocationServer);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m12220a(AmapLocationManager cdVar) {
        boolean z;
        try {
            boolean z2 = true;
            if (cdVar.f12795y.checkCallingOrSelfPermission("android.permission.SYSTEM_ALERT_WINDOW") == 0) {
                z = true;
            } else if (cdVar.f12795y instanceof Activity) {
                z = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                AlertDialog.Builder builder = new AlertDialog.Builder(cdVar.f12795y);
                builder.setMessage(C2605cl.m12130f());
                if (!"".equals(C2605cl.m12128g()) && C2605cl.m12128g() != null) {
                    builder.setPositiveButton(C2605cl.m12128g(), new DialogInterface.OnClickListener() { // from class: com.b.cd.2
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            AmapLocationManager.this.m12207c();
                            dialogInterface.cancel();
                        }
                    });
                }
                builder.setNegativeButton(C2605cl.m12126h(), new DialogInterface.OnClickListener() { // from class: com.b.cd.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                });
                AlertDialog create = builder.create();
                if (z) {
                    create.getWindow().setType(2003);
                }
                create.setCanceledOnTouchOutside(false);
                create.show();
                return;
            }
            cdVar.m12207c();
        } catch (Throwable th) {
            cdVar.m12207c();
            C2607cm.m12093a(th, "AmapLocationManager", "showDialog");
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m12218a(AmapLocationManager cdVar, Bundle bundle) {
        AMapLocation aMapLocation;
        AMapLocation aMapLocation2;
        long j = 0;
        Throwable th = null;
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                aMapLocation = (AMapLocation) bundle.getParcelable("loc");
                cdVar.f12793w = bundle.getString("nb");
                j = bundle.getLong("netUseTime", 0L);
                if (!(aMapLocation == null || aMapLocation.getErrorCode() != 0 || cdVar.f12773c == null)) {
                    cdVar.f12773c.m11898c();
                    if (!TextUtils.isEmpty(aMapLocation.getAdCode())) {
                        cdVar.f12773c.f13050A = aMapLocation;
                    }
                }
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, "AmapLocationManager", "resultLbsLocationSuccess");
                th = th2;
                aMapLocation2 = null;
            }
        } else {
            aMapLocation = null;
        }
        aMapLocation2 = cdVar.f12773c != null ? cdVar.f12773c.m11909a(aMapLocation, cdVar.f12793w) : aMapLocation;
        cdVar.m12223a(aMapLocation2, th, j);
    }

    /* renamed from: a */
    static /* synthetic */ void m12217a(AmapLocationManager cdVar, Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            if (cdVar.f12776f && cdVar.f12778h != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", C2607cm.m12097a(cdVar.f12771a));
                cdVar.m12228a(0, bundle);
                cdVar.f12776f = false;
            }
            cdVar.m12223a(aMapLocation, (Throwable) null, 0L);
            if (cdVar.f12768C) {
                cdVar.m12228a(7, (Bundle) null);
            }
            cdVar.m12229a(1025);
            cdVar.m12227a(1025, (Object) null, 300000L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "resultGpsLocationSuccess");
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m12216a(AmapLocationManager cdVar, AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener != null) {
            if (cdVar.f12774d == null) {
                cdVar.f12774d = new ArrayList<>();
            }
            if (!cdVar.f12774d.contains(aMapLocationListener)) {
                cdVar.f12774d.add(aMapLocationListener);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("listener参数不能为null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0111, code lost:
        if (r12 == null) goto L_0x0114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0114, code lost:
        return r5;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.autonavi.aps.amapapi.model.AMapLocationServer m12213b(com.p232b.Aps r12) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.AmapLocationManager.m12213b(com.b.br):com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* renamed from: b */
    static /* synthetic */ void m12210b(AmapLocationManager cdVar, Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            if (aMapLocation != null) {
                AMapLocation aMapLocation2 = null;
                try {
                    if (LastLocationManager.f13093b != null) {
                        aMapLocation2 = LastLocationManager.f13093b.m12238a();
                    } else if (cdVar.f12777g != null) {
                        aMapLocation2 = cdVar.f12777g.m11874b();
                    }
                    ReportUtil.m12042a(aMapLocation2, aMapLocation);
                } catch (Throwable unused) {
                }
            }
            if (cdVar.f12777g.m11876a(aMapLocation, string)) {
                cdVar.f12777g.m11872d();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "doSaveLastLocation");
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m12209b(AmapLocationManager cdVar, AMapLocationListener aMapLocationListener) {
        if (!cdVar.f12774d.isEmpty() && cdVar.f12774d.contains(aMapLocationListener)) {
            cdVar.f12774d.remove(aMapLocationListener);
        }
        if (cdVar.f12774d.isEmpty()) {
            cdVar.m12201e();
        }
    }

    /* renamed from: b */
    private boolean m12214b() {
        boolean z = false;
        int i = 0;
        do {
            try {
                if (this.f12778h != null) {
                    break;
                }
                Thread.sleep(100L);
                i++;
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager", "checkAPSManager");
            }
        } while (i < 50);
        if (this.f12778h == null) {
            Message obtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setErrorCode(10);
            aMapLocation.setLocationDetail(!C2613cu.m11951k(this.f12795y.getApplicationContext()) ? "请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003" : "启动ApsServcie失败#1001");
            bundle.putParcelable("loc", aMapLocation);
            obtain.setData(bundle);
            obtain.what = 1;
            this.f12772b.sendMessage(obtain);
        } else {
            z = true;
        }
        if (!z) {
            ReportUtil.m12041a((String) null, !C2613cu.m11951k(this.f12795y.getApplicationContext()) ? 2103 : 2101);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12207c() {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.autonavi.minimap", C2605cl.m12120k()));
            intent.setFlags(268435456);
            intent.setData(Uri.parse(C2605cl.m12124i()));
            this.f12795y.startActivity(intent);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "callAMap part1");
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(C2605cl.m12122j()));
                intent2.setFlags(268435456);
                this.f12795y.startActivity(intent2);
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, "AmapLocationManager", "callAMap part2");
            }
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m12205c(AmapLocationManager cdVar, Message message) {
        if (message != null) {
            try {
                Bundle data = message.getData();
                if (data != null) {
                    int i = data.getInt("i", 0);
                    Intent h = cdVar.m12195h();
                    h.putExtra("i", i);
                    h.putExtra("h", (Notification) data.getParcelable("h"));
                    h.putExtra("g", 1);
                    cdVar.m12226a(h, true);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager", "doEnableBackgroundLocation");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public synchronized void m12204d() {
        if (this.f12771a == null) {
            this.f12771a = new AMapLocationClientOption();
        }
        if (!this.f12766A) {
            this.f12766A = true;
            long j = 0;
            switch (this.f12771a.getLocationMode()) {
                case Battery_Saving:
                    m12227a(1017, (Object) null, 0L);
                    m12227a(1016, (Object) null, 0L);
                    return;
                case Device_Sensors:
                    m12229a(1016);
                    m12227a(1015, (Object) null, 0L);
                    return;
                case Hight_Accuracy:
                    m12227a(1015, (Object) null, 0L);
                    if (this.f12771a.isGpsFirst() && this.f12771a.isOnceLocation()) {
                        j = BaseConstants.DEFAULT_MSG_TIMEOUT;
                    }
                    m12227a(1016, (Object) null, j);
                    break;
            }
        }
    }

    /* renamed from: d */
    static /* synthetic */ void m12202d(AmapLocationManager cdVar, Message message) {
        if (message != null) {
            try {
                Bundle data = message.getData();
                if (data != null) {
                    boolean z = data.getBoolean("j", true);
                    Intent h = cdVar.m12195h();
                    h.putExtra("j", z);
                    h.putExtra("g", 2);
                    cdVar.m12226a(h, false);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager", "doDisableBackgroundLocation");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m12201e() {
        try {
            m12229a(1025);
            if (this.f12773c != null) {
                this.f12773c.m11914a();
            }
            m12229a(1016);
            this.f12766A = false;
            this.f12781k = 0;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "stopLocation");
        }
    }

    /* renamed from: f */
    private void m12199f() {
        if (this.f12771a.getLocationMode() != AMapLocationClientOption.AMapLocationMode.Device_Sensors) {
            long j = 1000;
            if (this.f12771a.getInterval() >= 1000) {
                j = this.f12771a.getInterval();
            }
            m12227a(1016, (Object) null, j);
        }
    }

    /* renamed from: f */
    static /* synthetic */ void m12198f(AmapLocationManager cdVar) {
        try {
            if (cdVar.f12767B) {
                cdVar.f12767B = false;
                AMapLocationServer b = cdVar.m12213b(new Aps());
                if (cdVar.m12214b()) {
                    Bundle bundle = new Bundle();
                    String str = "0";
                    if (b != null && (b.getLocationType() == 2 || b.getLocationType() == 4)) {
                        str = "1";
                    }
                    bundle.putBundle("optBundle", C2607cm.m12097a(cdVar.f12771a));
                    bundle.putString("isCacheLoc", str);
                    cdVar.m12228a(0, bundle);
                }
            } else {
                if (cdVar.f12787q && !cdVar.isStarted() && !cdVar.f12791u) {
                    cdVar.f12791u = true;
                    cdVar.m12197g();
                }
                if (cdVar.m12214b()) {
                    cdVar.f12791u = false;
                    Bundle bundle2 = new Bundle();
                    bundle2.putBundle("optBundle", C2607cm.m12097a(cdVar.f12771a));
                    bundle2.putString("d", UmidtokenInfo.getUmidtoken());
                    if (!cdVar.f12773c.m11903b()) {
                        cdVar.m12228a(1, bundle2);
                    }
                }
            }
            try {
                if (!cdVar.f12771a.isOnceLocation()) {
                    cdVar.m12199f();
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            try {
                C2607cm.m12093a(th, "AmapLocationManager", "doLBSLocation");
                try {
                    if (!cdVar.f12771a.isOnceLocation()) {
                        cdVar.m12199f();
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th2) {
                try {
                    if (!cdVar.f12771a.isOnceLocation()) {
                        cdVar.m12199f();
                    }
                } catch (Throwable unused3) {
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m12197g() {
        try {
            if (this.f12779i == null) {
                this.f12779i = new Messenger(this.f12772b);
            }
            this.f12795y.bindService(m12195h(), this.f12770E, 1);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: h */
    private Intent m12195h() {
        if (this.f12780j == null) {
            this.f12780j = new Intent(this.f12795y, APSService.class);
        }
        String str = "";
        try {
            str = !TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY()) ? AMapLocationClientOption.getAPIKEY() : C2627dd.m11852f(this.f12795y);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "startServiceImpl p2");
        }
        this.f12780j.putExtra(HmsInstanceId.f15345a, str);
        this.f12780j.putExtra(HmsInstanceIdEx.f15351a, C2627dd.m11855c(this.f12795y));
        this.f12780j.putExtra("d", UmidtokenInfo.getUmidtoken());
        this.f12780j.putExtra("f", AMapLocationClientOption.isDownloadCoordinateConvertLibrary());
        return this.f12780j;
    }

    /* renamed from: h */
    static /* synthetic */ void m12194h(AmapLocationManager cdVar) {
        int i;
        Context context;
        ReportUtil crVar;
        cdVar.f12773c.m11901b(cdVar.f12771a);
        if (cdVar.f12766A && !cdVar.f12771a.getLocationMode().equals(cdVar.f12784n)) {
            cdVar.m12201e();
            cdVar.m12204d();
        }
        cdVar.f12784n = cdVar.f12771a.getLocationMode();
        if (cdVar.f12786p != null) {
            if (cdVar.f12771a.isOnceLocation()) {
                crVar = cdVar.f12786p;
                context = cdVar.f12795y;
                i = 0;
            } else {
                crVar = cdVar.f12786p;
                context = cdVar.f12795y;
                i = 1;
            }
            crVar.m12054a(context, i);
            cdVar.f12786p.m12050a(cdVar.f12795y, cdVar.f12771a);
        }
    }

    /* renamed from: i */
    static /* synthetic */ void m12193i(AmapLocationManager cdVar) {
        try {
            if (cdVar.f12778h != null) {
                cdVar.f12781k = 0;
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", C2607cm.m12097a(cdVar.f12771a));
                cdVar.m12228a(2, bundle);
                return;
            }
            cdVar.f12781k++;
            if (cdVar.f12781k < 10) {
                cdVar.m12227a(1008, (Object) null, 50L);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "startAssistantLocationImpl");
        }
    }

    /* renamed from: j */
    static /* synthetic */ void m12192j(AmapLocationManager cdVar) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBundle("optBundle", C2607cm.m12097a(cdVar.f12771a));
            cdVar.m12228a(3, bundle);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "stopAssistantLocationImpl");
        }
    }

    /* renamed from: a */
    final void m12230a() {
        m12228a(12, (Bundle) null);
        this.f12767B = true;
        this.f12776f = true;
        this.f12796z = false;
        this.f12787q = false;
        m12201e();
        ReportUtil crVar = this.f12786p;
        if (crVar != null) {
            crVar.m12037b(this.f12795y);
        }
        ReportUtil.m12055a(this.f12795y);
        ApsManager cwVar = this.f12788r;
        if (cwVar != null) {
            cwVar.m11930b().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.f12770E;
            if (serviceConnection != null) {
                this.f12795y.unbindService(serviceConnection);
            }
        }
        try {
            if (this.f12794x) {
                this.f12795y.stopService(m12195h());
            }
        } catch (Throwable unused) {
        }
        this.f12794x = false;
        ArrayList<AMapLocationListener> arrayList = this.f12774d;
        if (arrayList != null) {
            arrayList.clear();
            this.f12774d = null;
        }
        this.f12770E = null;
        synchronized (this.f12785o) {
            if (this.f12792v != null) {
                this.f12792v.removeCallbacksAndMessages(null);
            }
            this.f12792v = null;
        }
        if (this.f12782l != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                try {
                    C2609cp.m12068a(this.f12782l, HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused2) {
                }
            }
            this.f12782l.quit();
        }
        this.f12782l = null;
        HandlerC2600c cVar = this.f12772b;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
        }
        LastLocationManager daVar = this.f12777g;
        if (daVar != null) {
            daVar.m11873c();
            this.f12777g = null;
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void disableBackgroundLocation(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("j", z);
            m12227a(1024, bundle, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "disableBackgroundLocation");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void enableBackgroundLocation(int i, Notification notification) {
        if (i != 0 && notification != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putInt("i", i);
                bundle.putParcelable("h", notification);
                m12227a(1023, bundle, 0L);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "AmapLocationManager", "disableBackgroundLocation");
            }
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public AMapLocation getLastKnownLocation() {
        try {
            if (this.f12777g != null) {
                return this.f12777g.m11874b();
            }
            return null;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "getLastKnownLocation");
            return null;
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public boolean isStarted() {
        return this.f12796z;
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void onDestroy() {
        try {
            if (this.f12769D != null) {
                this.f12769D.m11881b();
                this.f12769D = null;
            }
            m12227a(1011, (Object) null, 0L);
            this.f12783m = true;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "onDestroy");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void setLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            m12227a(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "setLocationListener");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void setLocationOption(AMapLocationClientOption aMapLocationClientOption) {
        try {
            m12227a(1018, aMapLocationClientOption.clone(), 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "setLocationOption");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void startAssistantLocation() {
        try {
            m12227a(1008, (Object) null, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "startAssistantLocation");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void startAssistantLocation(WebView webView) {
        if (this.f12769D == null) {
            this.f12769D = new H5LocationClient(this.f12795y, webView);
        }
        this.f12769D.m11885a();
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void startLocation() {
        try {
            m12227a(1003, (Object) null, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "startLocation");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void stopAssistantLocation() {
        try {
            if (this.f12769D != null) {
                this.f12769D.m11881b();
                this.f12769D = null;
            }
            m12227a(1009, (Object) null, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "stopAssistantLocation");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void stopLocation() {
        try {
            m12227a(1004, (Object) null, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "stopLocation");
        }
    }

    @Override // com.amap.api.location.LocationManagerBase
    public void unRegisterLocationListener(AMapLocationListener aMapLocationListener) {
        try {
            m12227a(1005, aMapLocationListener, 0L);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "AmapLocationManager", "unRegisterLocationListener");
        }
    }
}
