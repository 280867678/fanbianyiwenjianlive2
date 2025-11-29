package com.p232b;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.huawei.hms.framework.common.ContainerUtils;
import com.p416ut.device.AidConstants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

/* renamed from: com.b.cw */
/* loaded from: classes.dex */
public final class ApsManager {

    /* renamed from: g */
    static boolean f13007g = false;

    /* renamed from: e */
    Context f13017e;

    /* renamed from: t */
    private boolean f13031t = false;

    /* renamed from: u */
    private boolean f13032u = false;

    /* renamed from: a */
    String f13013a = null;

    /* renamed from: b */
    HandlerThreadC2616b f13014b = null;

    /* renamed from: v */
    private long f13033v = 0;

    /* renamed from: w */
    private long f13034w = 0;

    /* renamed from: x */
    private AMapLocationServer f13035x = null;

    /* renamed from: c */
    AMapLocation f13015c = null;

    /* renamed from: y */
    private long f13036y = 0;

    /* renamed from: z */
    private int f13037z = 0;

    /* renamed from: d */
    HandlerC2615a f13016d = null;

    /* renamed from: A */
    private LastLocationManager f13008A = null;

    /* renamed from: f */
    Aps f13018f = null;

    /* renamed from: h */
    HashMap<Messenger, Long> f13019h = new HashMap<>();

    /* renamed from: i */
    ReportUtil f13020i = null;

    /* renamed from: j */
    long f13021j = 0;

    /* renamed from: k */
    long f13022k = 0;

    /* renamed from: l */
    String f13023l = null;

    /* renamed from: B */
    private boolean f13009B = true;

    /* renamed from: C */
    private String f13010C = "";

    /* renamed from: m */
    AMapLocationClientOption f13024m = null;

    /* renamed from: n */
    AMapLocationClientOption f13025n = new AMapLocationClientOption();

    /* renamed from: o */
    ServerSocket f13026o = null;

    /* renamed from: p */
    boolean f13027p = false;

    /* renamed from: q */
    Socket f13028q = null;

    /* renamed from: r */
    boolean f13029r = false;

    /* renamed from: s */
    C2617c f13030s = null;

    /* renamed from: D */
    private final int f13011D = GLMapStaticValue.TMC_REFRESH_TIMELIMIT;

    /* renamed from: E */
    private String f13012E = "jsonp1";

    /* compiled from: ApsManager.java */
    /* renamed from: com.b.cw$a */
    /* loaded from: classes.dex */
    public class HandlerC2615a extends Handler {
        public HandlerC2615a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x004f A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0069 A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0074 A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007f A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008a A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00ca A[Catch: Throwable -> 0x00d8, TryCatch #3 {Throwable -> 0x00d8, blocks: (B:19:0x0041, B:20:0x0048, B:21:0x004a, B:23:0x004f, B:24:0x0056, B:25:0x005d, B:26:0x0069, B:27:0x0074, B:28:0x007f, B:29:0x008a, B:31:0x0097, B:34:0x009e, B:37:0x00ac, B:40:0x00b3, B:42:0x00bf, B:43:0x00ca, B:44:0x00d4), top: B:55:0x0041 }] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void handleMessage(android.os.Message r7) {
            /*
                Method dump skipped, instructions count: 256
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p232b.ApsManager.HandlerC2615a.handleMessage(android.os.Message):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApsManager.java */
    /* renamed from: com.b.cw$b */
    /* loaded from: classes.dex */
    public class HandlerThreadC2616b extends HandlerThread {
        public HandlerThreadC2616b(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            try {
                ApsManager.this.f13008A = new LastLocationManager(ApsManager.this.f13017e);
                ApsManager.this.f13018f = new Aps();
                super.onLooperPrepared();
            }
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                super.run();
            } catch (Throwable th) {
                C2607cm.m12093a(th, "APSManager$ActionThread", "run");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ApsManager.java */
    /* renamed from: com.b.cw$c */
    /* loaded from: classes.dex */
    public class C2617c extends Thread {
        C2617c() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (!ApsManager.this.f13027p) {
                    ApsManager.this.f13027p = true;
                    ApsManager.this.f13026o = new ServerSocket(43689);
                }
                while (ApsManager.this.f13027p && ApsManager.this.f13026o != null) {
                    ApsManager.this.f13028q = ApsManager.this.f13026o.accept();
                    ApsManager.m11933a(ApsManager.this, ApsManager.this.f13028q);
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ApsServiceCore", "run");
            }
            super.run();
        }
    }

    public ApsManager(Context context) {
        this.f13017e = null;
        this.f13017e = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static AMapLocationServer m11947a(int i, String str) {
        try {
            AMapLocationServer aMapLocationServer = new AMapLocationServer("");
            aMapLocationServer.setErrorCode(i);
            aMapLocationServer.setLocationDetail(str);
            return aMapLocationServer;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11945a(Bundle bundle) {
        try {
            if (!this.f13031t) {
                C2607cm.m12101a(this.f13017e);
                if (bundle != null) {
                    this.f13025n = C2607cm.m12100a(bundle.getBundle("optBundle"));
                }
                this.f13031t = true;
                this.f13018f.m12396a(this.f13017e);
                this.f13018f.m12399a();
                m11940a(this.f13025n);
                this.f13018f.m12388b();
            }
        } catch (Throwable th) {
            this.f13009B = false;
            this.f13010C = th.getMessage();
            C2607cm.m12093a(th, "ApsServiceCore", "init");
        }
    }

    /* renamed from: a */
    private void m11944a(Messenger messenger) {
        try {
            if (C2605cl.m12133d(this.f13017e)) {
                m11943a(messenger, 100, (Bundle) null);
            }
            this.f13016d.removeMessages(4);
            if (C2605cl.m12146a()) {
                this.f13016d.sendEmptyMessage(4);
            }
            this.f13016d.removeMessages(5);
            if (C2605cl.m12136c() && C2605cl.m12134d() > 2) {
                this.f13016d.sendEmptyMessage(5);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "checkConfig");
        }
    }

    /* renamed from: a */
    private static void m11943a(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message obtain = Message.obtain();
                obtain.setData(bundle);
                obtain.what = i;
                messenger.send(obtain);
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11941a(Messenger messenger, AMapLocation aMapLocation, String str, long j) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putLong("netUseTime", j);
        this.f13019h.put(messenger, Long.valueOf(C2613cu.m11989b()));
        m11943a(messenger, 1, bundle);
    }

    /* renamed from: a */
    private void m11940a(AMapLocationClientOption aMapLocationClientOption) {
        try {
            if (this.f13018f != null) {
                this.f13018f.m12395a(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                f13007g = aMapLocationClientOption.isKillProcess();
                if (!(this.f13024m == null || (aMapLocationClientOption.isOffset() == this.f13024m.isOffset() && aMapLocationClientOption.isNeedAddress() == this.f13024m.isNeedAddress() && aMapLocationClientOption.isLocationCacheEnable() == this.f13024m.isLocationCacheEnable() && this.f13024m.getGeoLanguage() == aMapLocationClientOption.getGeoLanguage()))) {
                    this.f13034w = 0L;
                    this.f13015c = null;
                }
                this.f13024m = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "setExtra");
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m11939a(ApsManager cwVar) {
        try {
            if (cwVar.f13037z < C2605cl.m12139b()) {
                cwVar.f13037z++;
                cwVar.f13018f.m12383e();
                cwVar.f13016d.sendEmptyMessageDelayed(4, 2000L);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "doGpsFusion");
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m11937a(ApsManager cwVar, Messenger messenger) {
        try {
            cwVar.m11927b(messenger);
            C2605cl.m12129f(cwVar.f13017e);
            try {
                Aps brVar = cwVar.f13018f;
                Context context = cwVar.f13017e;
                brVar.m12380h();
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m11936a(ApsManager cwVar, Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (!bundle.isEmpty() && !cwVar.f13032u) {
                    cwVar.f13032u = true;
                    cwVar.m11927b(messenger);
                    C2605cl.m12129f(cwVar.f13017e);
                    try {
                        Aps brVar = cwVar.f13018f;
                        Context context = cwVar.f13017e;
                        brVar.m12381g();
                    } catch (Throwable unused) {
                    }
                    cwVar.m11944a(messenger);
                    if (C2605cl.m12145a(cwVar.f13036y) && "1".equals(bundle.getString("isCacheLoc"))) {
                        cwVar.f13036y = C2613cu.m11989b();
                        cwVar.f13018f.m12383e();
                    }
                    cwVar.m11915h();
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m11933a(ApsManager cwVar, Socket socket) {
        Throwable th;
        if (socket != null) {
            try {
                int i = C2607cm.f12958f;
                BufferedReader bufferedReader = null;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));
                    try {
                        cwVar.m11932a(bufferedReader);
                        String g = cwVar.m11916g();
                        C2607cm.f12958f = i;
                        cwVar.m11920c(g);
                        bufferedReader.close();
                        socket.close();
                    } catch (Throwable th2) {
                        th = th2;
                        String str = cwVar.f13012E + "&&" + cwVar.f13012E + "({'package':'" + cwVar.f13013a + "','error_code':1,'error':'params error'})";
                        C2607cm.m12093a(th, "ApsServiceCore", "invokeSocketLocation");
                        C2607cm.f12958f = i;
                        cwVar.m11920c(str);
                        bufferedReader.close();
                        socket.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                C2607cm.m12093a(th4, "ApsServiceCore", "invokeSocketLocation part4");
            }
        }
    }

    /* renamed from: a */
    private void m11932a(BufferedReader bufferedReader) throws Exception {
        String[] split;
        String[] split2;
        String[] split3;
        String readLine = bufferedReader.readLine();
        int i = 30000;
        if (readLine != null && readLine.length() > 0 && (split = readLine.split(" ")) != null && split.length > 1 && (split2 = split[1].split("\\?")) != null && split2.length > 1 && (split3 = split2[1].split(ContainerUtils.FIELD_DELIMITER)) != null && split3.length > 0) {
            int i2 = 30000;
            for (String str : split3) {
                String[] split4 = str.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (split4 != null && split4.length > 1) {
                    if ("to".equals(split4[0])) {
                        i2 = C2613cu.m11957h(split4[1]);
                    }
                    if ("callback".equals(split4[0])) {
                        this.f13012E = split4[1];
                    }
                }
            }
            i = i2;
        }
        C2607cm.f12958f = i;
    }

    /* renamed from: b */
    private AMapLocationClientOption m11928b(Bundle bundle) {
        AMapLocationClientOption a = C2607cm.m12100a(bundle.getBundle("optBundle"));
        m11940a(a);
        try {
            String string = bundle.getString("d");
            if (!TextUtils.isEmpty(string)) {
                C2641dh.m11823a(string);
            }
        } catch (Throwable th) {
            try {
                C2607cm.m12093a(th, "APSManager", "doLocation setUmidToken");
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, "APSManager", "parseBundle");
            }
        }
        return a;
    }

    /* renamed from: b */
    private void m11927b(Messenger messenger) {
        try {
            Aps brVar = this.f13018f;
            Aps.m12387b(this.f13017e);
            if (C2605cl.m12114q()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("ngpsAble", C2605cl.m12112s());
                m11943a(messenger, 7, bundle);
                C2605cl.m12113r();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "initAuth");
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m11926b(ApsManager cwVar) {
        Aps brVar;
        try {
            if (C2605cl.m12132e()) {
                brVar = cwVar.f13018f;
            } else {
                if (!C2613cu.m11967e(cwVar.f13017e)) {
                    brVar = cwVar.f13018f;
                }
                cwVar.f13016d.sendEmptyMessageDelayed(5, C2605cl.m12134d() * AidConstants.EVENT_REQUEST_STARTED);
            }
            brVar.m12383e();
            cwVar.f13016d.sendEmptyMessageDelayed(5, C2605cl.m12134d() * AidConstants.EVENT_REQUEST_STARTED);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "doOffFusion");
        }
    }

    /* renamed from: b */
    static /* synthetic */ void m11925b(ApsManager cwVar, Messenger messenger) {
        cwVar.f13019h.remove(messenger);
    }

    /* renamed from: b */
    static /* synthetic */ void m11924b(ApsManager cwVar, Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    AMapLocationClientOption b = cwVar.m11928b(bundle);
                    if (cwVar.f13019h.containsKey(messenger) && !b.isOnceLocation()) {
                        if (C2613cu.m11989b() - cwVar.f13019h.get(messenger).longValue() < 800) {
                            return;
                        }
                    }
                    if (!cwVar.f13009B) {
                        cwVar.f13035x = m11947a(9, "init error : " + cwVar.f13010C + "#0901");
                        cwVar.m11941a(messenger, cwVar.f13035x, cwVar.f13035x.m12629l(), 0L);
                        ReportUtil.m12041a((String) null, 2091);
                        return;
                    }
                    long b2 = C2613cu.m11989b();
                    long j = 0;
                    if (!C2613cu.m11995a(cwVar.f13035x) || b2 - cwVar.f13034w >= 600) {
                        ReportEntity cqVar = new ReportEntity();
                        cqVar.m12060a(C2613cu.m11989b());
                        cwVar.f13035x = cwVar.f13018f.m12384d();
                        if (cwVar.f13035x.getLocationType() == 6 || cwVar.f13035x.getLocationType() == 5) {
                            j = cwVar.f13035x.m12630k();
                        }
                        cqVar.m12059a(cwVar.f13035x);
                        cwVar.f13035x = cwVar.f13018f.m12392a(cwVar.f13035x, new String[0]);
                        cqVar.m12057b(C2613cu.m11989b());
                        if (C2613cu.m11995a(cwVar.f13035x)) {
                            cwVar.f13034w = C2613cu.m11989b();
                        }
                        if (cwVar.f13035x == null) {
                            cwVar.f13035x = m11947a(8, "loc is null#0801");
                        }
                        String l = cwVar.f13035x != null ? cwVar.f13035x.m12629l() : null;
                        AMapLocation aMapLocation = cwVar.f13035x;
                        if (b.isLocationCacheEnable() && cwVar.f13008A != null) {
                            aMapLocation = cwVar.f13008A.m11875a(cwVar.f13035x, l, b.getLastLocationLifeCycle());
                        }
                        cwVar.m11941a(messenger, aMapLocation, l, j);
                        ReportUtil.m12049a(cwVar.f13017e, cqVar);
                    } else {
                        cwVar.m11941a(messenger, cwVar.f13035x, cwVar.f13035x.m12629l(), 0L);
                    }
                    cwVar.m11927b(messenger);
                    if (C2605cl.m12154A()) {
                        cwVar.m11944a(messenger);
                    }
                    if (C2605cl.m12145a(cwVar.f13036y) && cwVar.f13035x != null && (cwVar.f13035x.getLocationType() == 2 || cwVar.f13035x.getLocationType() == 4 || cwVar.f13035x.getLocationType() == 9)) {
                        cwVar.f13036y = C2613cu.m11989b();
                        cwVar.f13018f.m12383e();
                    }
                    cwVar.m11915h();
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ApsServiceCore", "doLocation");
            }
        }
    }

    /* renamed from: c */
    static /* synthetic */ void m11921c(ApsManager cwVar) {
        try {
            if (C2605cl.m12143a(cwVar.f13017e, cwVar.f13033v)) {
                cwVar.f13033v = C2613cu.m12012a();
                cwVar.f13018f.m12383e();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "doNGps");
        }
    }

    /* renamed from: c */
    private void m11920c(String str) throws UnsupportedEncodingException, IOException {
        PrintStream printStream = new PrintStream(this.f13028q.getOutputStream(), true, "UTF-8");
        printStream.println("HTTP/1.0 200 OK");
        printStream.println("Content-Length:" + str.getBytes("UTF-8").length);
        printStream.println();
        printStream.println(str);
        printStream.close();
    }

    /* renamed from: f */
    public static void m11917f() {
        f13007g = false;
    }

    /* renamed from: g */
    private String m11916g() {
        StringBuilder sb;
        String str;
        long currentTimeMillis = System.currentTimeMillis();
        if (C2613cu.m11967e(this.f13017e)) {
            sb = new StringBuilder();
            sb.append(this.f13012E);
            sb.append("&&");
            sb.append(this.f13012E);
            sb.append("({'package':'");
            sb.append(this.f13013a);
            str = "','error_code':36,'error':'app is background'})";
        } else {
            AMapLocationServer aMapLocationServer = this.f13035x;
            if (aMapLocationServer == null || currentTimeMillis - aMapLocationServer.getTime() > 5000) {
                try {
                    this.f13035x = this.f13018f.m12384d();
                } catch (Throwable th) {
                    C2607cm.m12093a(th, "ApsServiceCore", "getSocketLocResult");
                }
            }
            AMapLocationServer aMapLocationServer2 = this.f13035x;
            if (aMapLocationServer2 == null) {
                sb = new StringBuilder();
                sb.append(this.f13012E);
                sb.append("&&");
                sb.append(this.f13012E);
                sb.append("({'package':'");
                sb.append(this.f13013a);
                str = "','error_code':8,'error':'unknown error'})";
            } else if (aMapLocationServer2.getErrorCode() != 0) {
                sb = new StringBuilder();
                sb.append(this.f13012E);
                sb.append("&&");
                sb.append(this.f13012E);
                sb.append("({'package':'");
                sb.append(this.f13013a);
                sb.append("','error_code':");
                sb.append(this.f13035x.getErrorCode());
                sb.append(",'error':'");
                sb.append(this.f13035x.getErrorInfo());
                str = "'})";
            } else {
                sb = new StringBuilder();
                sb.append(this.f13012E);
                sb.append("&&");
                sb.append(this.f13012E);
                sb.append("({'package':'");
                sb.append(this.f13013a);
                sb.append("','error_code':0,'error':'','location':{'y':");
                sb.append(this.f13035x.getLatitude());
                sb.append(",'precision':");
                sb.append(this.f13035x.getAccuracy());
                sb.append(",'x':");
                sb.append(this.f13035x.getLongitude());
                str = "},'version_code':'4.3.0','version':'4.3.0'})";
            }
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: h */
    private void m11915h() {
        try {
            if (this.f13018f != null) {
                this.f13018f.m12377k();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "startColl");
        }
    }

    /* renamed from: a */
    public final void m11948a() {
        try {
            this.f13020i = new ReportUtil();
            this.f13014b = new HandlerThreadC2616b("amapLocCoreThread");
            this.f13014b.setPriority(5);
            this.f13014b.start();
            this.f13016d = new HandlerC2615a(this.f13014b.getLooper());
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "onCreate");
        }
    }

    /* renamed from: a */
    public final void m11946a(Intent intent) {
        HandlerC2615a aVar;
        if ("true".equals(intent.getStringExtra("as")) && (aVar = this.f13016d) != null) {
            aVar.sendEmptyMessageDelayed(9, 100L);
        }
    }

    /* renamed from: a */
    final void m11942a(Messenger messenger, Bundle bundle) {
        float f;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty() && C2605cl.m12107x()) {
                    double d = bundle.getDouble("lat");
                    double d2 = bundle.getDouble("lon");
                    m11928b(bundle);
                    if (this.f13015c != null) {
                        f = C2613cu.m11990a(new double[]{d, d2, this.f13015c.getLatitude(), this.f13015c.getLongitude()});
                        if (f < C2605cl.m12106y() * 3) {
                            Bundle bundle2 = new Bundle();
                            bundle2.setClassLoader(AMapLocation.class.getClassLoader());
                            bundle2.putInt("I_MAX_GEO_DIS", C2605cl.m12106y() * 3);
                            bundle2.putInt("I_MIN_GEO_DIS", C2605cl.m12106y());
                            bundle2.putParcelable("loc", this.f13015c);
                            m11943a(messenger, 6, bundle2);
                        }
                    } else {
                        f = -1.0f;
                    }
                    if (f == -1.0f || f > C2605cl.m12106y()) {
                        m11945a(bundle);
                        this.f13015c = this.f13018f.m12398a(d, d2);
                    }
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    /* renamed from: a */
    public final boolean m11931a(String str) {
        if (TextUtils.isEmpty(this.f13023l)) {
            this.f13023l = C2607cm.m12091b(this.f13017e);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.f13023l);
    }

    /* renamed from: b */
    public final Handler m11930b() {
        return this.f13016d;
    }

    /* renamed from: b */
    public final void m11929b(Intent intent) {
        String stringExtra = intent.getStringExtra(HmsInstanceId.f15345a);
        if (!TextUtils.isEmpty(stringExtra)) {
            C2629de.m11848a(this.f13017e, stringExtra);
        }
        this.f13013a = intent.getStringExtra(HmsInstanceIdEx.f15351a);
        C2627dd.m11858a(this.f13013a);
        String stringExtra2 = intent.getStringExtra("d");
        if (!TextUtils.isEmpty(stringExtra2)) {
            C2641dh.m11823a(stringExtra2);
        }
        C2605cl.f12909a = intent.getBooleanExtra("f", true);
    }

    /* renamed from: c */
    public final void m11922c() {
        try {
            if (!this.f13029r) {
                this.f13030s = new C2617c();
                this.f13030s.start();
                this.f13029r = true;
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "startSocket");
        }
    }

    /* renamed from: d */
    public final void m11919d() {
        try {
            if (this.f13028q != null) {
                this.f13028q.close();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "doStopScocket 1");
        }
        try {
            if (this.f13026o != null) {
                this.f13026o.close();
            }
        } catch (Throwable th2) {
            C2607cm.m12093a(th2, "ApsServiceCore", "doStopScocket 2");
        }
        try {
            if (this.f13030s != null) {
                this.f13030s.interrupt();
            }
        } catch (Throwable unused) {
        }
        this.f13030s = null;
        this.f13026o = null;
        this.f13027p = false;
        this.f13029r = false;
    }

    /* renamed from: e */
    public final void m11918e() {
        try {
            this.f13019h.clear();
            this.f13019h = null;
            if (this.f13018f != null) {
                Aps brVar = this.f13018f;
                Aps.m12387b(this.f13017e);
            }
            if (this.f13016d != null) {
                this.f13016d.removeCallbacksAndMessages(null);
            }
            if (this.f13014b != null) {
                if (Build.VERSION.SDK_INT >= 18) {
                    C2609cp.m12068a(this.f13014b, HandlerThread.class, "quitSafely", new Object[0]);
                } else {
                    this.f13014b.quit();
                }
            }
            this.f13014b = null;
            this.f13016d = null;
            if (this.f13008A != null) {
                this.f13008A.m11873c();
                this.f13008A = null;
            }
            m11919d();
            this.f13031t = false;
            this.f13032u = false;
            this.f13018f.m12382f();
            ReportUtil.m12055a(this.f13017e);
            if (!(this.f13020i == null || this.f13021j == 0 || this.f13022k == 0)) {
                long b = C2613cu.m11989b() - this.f13021j;
                ReportUtil.m12053a(this.f13017e, this.f13020i.m12034c(this.f13017e), this.f13020i.m12033d(this.f13017e), this.f13022k, b);
                this.f13020i.m12032e(this.f13017e);
            }
            C2664k.m11674b();
            if (f13007g) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "threadDestroy");
        }
    }
}
