package com.umeng.commonsdk.framework;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.NetWorkManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;

/* renamed from: com.umeng.commonsdk.framework.b */
/* loaded from: classes2.dex */
public class UMNetWorkSender implements UMImprintChangeCallback {

    /* renamed from: a */
    public static HandlerThread f34424a;

    /* renamed from: b */
    public static Handler f34425b;

    /* renamed from: c */
    public static Handler f34426c;

    /* renamed from: d */
    public static FileObserverC5008a f34427d;

    /* renamed from: e */
    public static ConnectivityManager f34428e;

    /* renamed from: f */
    public static NetworkInfo f34429f;

    /* renamed from: g */
    public static IntentFilter f34430g;

    /* renamed from: h */
    public static boolean f34431h;

    /* renamed from: i */
    public static ArrayList<UMSenderStateNotify> f34432i;

    /* renamed from: j */
    public static Object f34433j = new Object();

    /* renamed from: k */
    public static boolean f34434k = false;

    /* renamed from: l */
    public static int f34435l = 15000;

    /* renamed from: m */
    public static Object f34436m = new Object();

    /* renamed from: n */
    public static BroadcastReceiver f34437n = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int size;
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Context a = UMModuleRegister.m7073a();
                try {
                    if (UMNetWorkSender.f34428e != null) {
                        NetworkInfo unused = UMNetWorkSender.f34429f = UMNetWorkSender.f34428e.getActiveNetworkInfo();
                        if (UMNetWorkSender.f34429f == null || !UMNetWorkSender.f34429f.isAvailable()) {
                            ULog.m6599c("--->>> network disconnected.");
                            boolean unused2 = UMNetWorkSender.f34431h = false;
                            return;
                        }
                        ULog.m6599c("--->>> network isAvailable, check if there are any files to send.");
                        boolean unused3 = UMNetWorkSender.f34431h = true;
                        synchronized (UMNetWorkSender.f34433j) {
                            if (UMNetWorkSender.f34432i != null && (size = UMNetWorkSender.f34432i.size()) > 0) {
                                for (int i = 0; i < size; i++) {
                                    ((UMSenderStateNotify) UMNetWorkSender.f34432i.get(i)).mo7067b();
                                }
                            }
                        }
                        UMNetWorkSender.m7048c(273);
                        if (UMNetWorkSender.f34429f.getType() == 1 && context != null) {
                            try {
                                if (!UMWorkDispatch.m7066a(32774)) {
                                    UMWorkDispatch.m7065a(context, 32774, UMInternalData.m7021a(context).m7022a(), null);
                                }
                            } catch (Throwable unused4) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    UMCrashManager.m7016a(a, th);
                }
            }
        }
    };

    /* compiled from: UMNetWorkSender.java */
    /* renamed from: com.umeng.commonsdk.framework.b$a */
    /* loaded from: classes2.dex */
    static class FileObserverC5008a extends FileObserver {
        public FileObserverC5008a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) == 8) {
                ULog.m6607a("--->>> envelope file created >>> " + str);
                UMRTLog.m7104c("MobclickRT", "--->>> envelope file created >>> " + str);
                UMNetWorkSender.m7048c(273);
            }
        }
    }

    public UMNetWorkSender(Context context, Handler handler) {
        Context a = UMModuleRegister.m7073a();
        f34428e = (ConnectivityManager) a.getSystemService("connectivity");
        f34426c = handler;
        try {
            if (f34424a == null) {
                f34424a = new HandlerThread("NetWorkSender");
                f34424a.start();
                if (f34427d == null) {
                    f34427d = new FileObserverC5008a(UMFrUtils.m7086c(context));
                    f34427d.startWatching();
                    ULog.m6607a("--->>> FileMonitor has already started!");
                }
                if (DeviceConfig.m6683a(a, "android.permission.ACCESS_NETWORK_STATE") && f34428e != null && f34430g == null) {
                    f34430g = new IntentFilter();
                    f34430g.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    if (f34437n != null) {
                        a.registerReceiver(f34437n, f34430g);
                    }
                }
                m7038m();
                if (f34425b == null) {
                    f34425b = new Handler(f34424a.getLooper()) { // from class: com.umeng.commonsdk.framework.b.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i = message.what;
                            if (i == 273) {
                                ULog.m6607a("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                UMNetWorkSender.m7035p();
                            } else if (i == 274) {
                                UMNetWorkSender.m7037n();
                            } else if (i == 512) {
                                UMNetWorkSender.m7036o();
                            }
                        }
                    };
                }
                ImprintHandler.m6575a(context).m6564b("report_policy", this);
                ImprintHandler.m6575a(context).m6564b("report_interval", this);
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(context, th);
        }
    }

    /* renamed from: b */
    public static int m7051b() {
        int i;
        synchronized (f34436m) {
            i = f34435l;
        }
        return i;
    }

    /* renamed from: c */
    public static void m7049c() {
    }

    /* renamed from: c */
    public static void m7048c(int i) {
        Handler handler;
        if (f34431h && (handler = f34425b) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            f34425b.sendMessage(obtainMessage);
        }
    }

    /* renamed from: d */
    public static void m7047d() {
        m7050b(273);
    }

    /* renamed from: e */
    public static void m7046e() {
        m7055a(274, 3000);
    }

    /* renamed from: n */
    public static void m7037n() {
        int size;
        synchronized (f34433j) {
            if (f34432i != null && (size = f34432i.size()) > 0) {
                for (int i = 0; i < size; i++) {
                    f34432i.get(i).mo7068a();
                }
            }
        }
    }

    /* renamed from: o */
    public static void m7036o() {
    }

    /* renamed from: p */
    public static void m7035p() {
        ULog.m6607a("--->>> handleProcessNext: Enter...");
        if (f34431h) {
            Context a = UMModuleRegister.m7073a();
            try {
                if (UMFrUtils.m7095a(a) > 0) {
                    ULog.m6607a("--->>> The envelope file exists.");
                    if (UMFrUtils.m7095a(a) > 200) {
                        ULog.m6607a("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.m7094a(a, 200);
                    }
                    File d = UMFrUtils.m7084d(a);
                    if (d != null) {
                        String path = d.getPath();
                        ULog.m6607a("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.m7104c("MobclickRT", "--->>> send envelope file [ " + path + "].");
                        if (new NetWorkManager(a).m6702a(d)) {
                            ULog.m6607a("--->>> Send envelope file success, delete it.");
                            if (!UMFrUtils.m7090a(d)) {
                                ULog.m6607a("--->>> Failed to delete already processed file. We try again after delete failed.");
                                UMFrUtils.m7090a(d);
                            }
                            m7048c(273);
                            return;
                        }
                        ULog.m6607a("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                    }
                }
                m7046e();
            } catch (Throwable th) {
                UMCrashManager.m7016a(a, th);
            }
        }
    }

    /* renamed from: m */
    public final void m7038m() {
        synchronized (f34436m) {
            if ("11".equals(UMEnvelopeBuild.m7100a(UMModuleRegister.m7073a(), "report_policy", ""))) {
                UMRTLog.m7104c("MobclickRT", "--->>> switch to report_policy 11");
                f34434k = true;
                f34435l = 15000;
                int intValue = Integer.valueOf(UMEnvelopeBuild.m7100a(UMModuleRegister.m7073a(), "report_interval", "15")).intValue();
                UMRTLog.m7104c("MobclickRT", "--->>> set report_interval value to: " + intValue);
                if (intValue >= 15 && intValue <= 90) {
                    f34435l = intValue * 1000;
                }
                f34435l = 15000;
            } else {
                f34434k = false;
            }
        }
    }

    /* renamed from: a */
    public static void m7053a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f34433j) {
            if (f34432i == null) {
                f34432i = new ArrayList<>();
            }
            if (uMSenderStateNotify != null) {
                for (int i = 0; i < f34432i.size(); i++) {
                    if (uMSenderStateNotify == f34432i.get(i)) {
                        UMRTLog.m7104c("MobclickRT", "--->>> addConnStateObserver: input item has exist.");
                        return;
                    }
                }
                f34432i.add(uMSenderStateNotify);
            }
        }
    }

    /* renamed from: b */
    public static void m7050b(int i) {
        Handler handler;
        if (f34431h && (handler = f34425b) != null && !handler.hasMessages(i)) {
            Message obtainMessage = f34425b.obtainMessage();
            obtainMessage.what = i;
            f34425b.sendMessage(obtainMessage);
        }
    }

    /* renamed from: a */
    public static boolean m7057a() {
        boolean z;
        synchronized (f34436m) {
            z = f34434k;
        }
        return z;
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    /* renamed from: a */
    public void mo6511a(String str, String str2) {
        synchronized (f34436m) {
            if ("report_policy".equals(str)) {
                if ("11".equals(str2)) {
                    UMRTLog.m7104c("MobclickRT", "--->>> switch to report_policy 11");
                    f34434k = true;
                } else {
                    f34434k = false;
                }
            }
            if ("report_interval".equals(str)) {
                int intValue = Integer.valueOf(str2).intValue();
                UMRTLog.m7104c("MobclickRT", "--->>> set report_interval value to: " + intValue);
                if (intValue >= 15 && intValue <= 90) {
                    f34435l = intValue * 1000;
                }
                f34435l = 15000;
            }
        }
    }

    /* renamed from: a */
    public static void m7055a(int i, int i2) {
        Handler handler;
        if (f34431h && (handler = f34425b) != null) {
            handler.removeMessages(i);
            Message obtainMessage = f34425b.obtainMessage();
            obtainMessage.what = i;
            f34425b.sendMessageDelayed(obtainMessage, i2);
        }
    }
}
