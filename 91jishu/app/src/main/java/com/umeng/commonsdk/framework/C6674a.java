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
import com.umeng.commonsdk.internal.C6678a;
import com.umeng.commonsdk.internal.C6679b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.C6722c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.commonsdk.framework.a */
/* loaded from: classes.dex */
public class C6674a implements UMImprintChangeCallback {

    /* renamed from: a */
    private static HandlerThread f27802a = null;

    /* renamed from: b */
    private static Handler f27803b = null;

    /* renamed from: c */
    private static Handler f27804c = null;

    /* renamed from: d */
    private static final int f27805d = 200;

    /* renamed from: e */
    private static final int f27806e = 273;

    /* renamed from: f */
    private static final int f27807f = 274;

    /* renamed from: g */
    private static final int f27808g = 512;

    /* renamed from: h */
    private static final int f27809h = 769;

    /* renamed from: i */
    private static FileObserverC6677a f27810i = null;

    /* renamed from: j */
    private static ConnectivityManager f27811j = null;

    /* renamed from: k */
    private static NetworkInfo f27812k = null;

    /* renamed from: l */
    private static IntentFilter f27813l = null;

    /* renamed from: m */
    private static boolean f27814m = false;

    /* renamed from: n */
    private static ArrayList<UMSenderStateNotify> f27815n = null;

    /* renamed from: q */
    private static final String f27818q = "report_policy";

    /* renamed from: r */
    private static final String f27819r = "report_interval";

    /* renamed from: t */
    private static final int f27821t = 15;

    /* renamed from: u */
    private static final int f27822u = 3;

    /* renamed from: v */
    private static final int f27823v = 90;

    /* renamed from: o */
    private static Object f27816o = new Object();

    /* renamed from: p */
    private static ReentrantLock f27817p = new ReentrantLock();

    /* renamed from: s */
    private static boolean f27820s = false;

    /* renamed from: w */
    private static int f27824w = 15;

    /* renamed from: x */
    private static Object f27825x = new Object();

    /* renamed from: y */
    private static BroadcastReceiver f27826y = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int size;
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Context appContext = UMModuleRegister.getAppContext();
                try {
                    if (C6674a.f27811j == null) {
                        return;
                    }
                    NetworkInfo unused = C6674a.f27812k = C6674a.f27811j.getActiveNetworkInfo();
                    if (C6674a.f27812k == null || !C6674a.f27812k.isAvailable()) {
                        ULog.m3128i("--->>> network disconnected.");
                        boolean unused2 = C6674a.f27814m = false;
                        return;
                    }
                    ULog.m3128i("--->>> network isAvailable, check if there are any files to send.");
                    boolean unused3 = C6674a.f27814m = true;
                    synchronized (C6674a.f27816o) {
                        if (C6674a.f27815n != null && (size = C6674a.f27815n.size()) > 0) {
                            for (int i = 0; i < size; i++) {
                                ((UMSenderStateNotify) C6674a.f27815n.get(i)).onConnectionAvailable();
                            }
                        }
                    }
                    UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
                    C6674a.m3337d();
                    if (C6674a.f27812k.getType() != 1 || context == null) {
                        return;
                    }
                    try {
                        if (UMWorkDispatch.eventHasExist(C6678a.f27847k)) {
                            return;
                        }
                        UMWorkDispatch.sendEvent(context, C6678a.f27847k, C6679b.m3320a(context).m3321a(), null);
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(appContext, th);
                }
            }
        }
    };

    /* renamed from: com.umeng.commonsdk.framework.a$a */
    /* loaded from: classes.dex */
    static class FileObserverC6677a extends FileObserver {
        public FileObserverC6677a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) != 8) {
                return;
            }
            ULog.m3140d("--->>> envelope file created >>> " + str);
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C6674a.m3338c(273);
        }
    }

    public C6674a(Context context, Handler handler) {
        Context appContext = UMModuleRegister.getAppContext();
        f27811j = (ConnectivityManager) appContext.getSystemService("connectivity");
        f27804c = handler;
        try {
            if (f27802a != null) {
                return;
            }
            HandlerThread handlerThread = new HandlerThread("NetWorkSender");
            f27802a = handlerThread;
            handlerThread.start();
            if (f27810i == null) {
                FileObserverC6677a fileObserverC6677a = new FileObserverC6677a(UMFrUtils.getEnvelopeDirPath(context));
                f27810i = fileObserverC6677a;
                fileObserverC6677a.startWatching();
                ULog.m3140d("--->>> FileMonitor has already started!");
            }
            if (DeviceConfig.checkPermission(appContext, "android.permission.ACCESS_NETWORK_STATE") && f27811j != null && f27813l == null) {
                IntentFilter intentFilter = new IntentFilter();
                f27813l = intentFilter;
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                BroadcastReceiver broadcastReceiver = f27826y;
                if (broadcastReceiver != null) {
                    appContext.registerReceiver(broadcastReceiver, f27813l);
                }
            }
            m3327n();
            if (f27803b == null) {
                f27803b = new Handler(f27802a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.2
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        int i = message.what;
                        if (i == 273) {
                            ULog.m3140d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                            try {
                                C6674a.f27817p.tryLock(1L, TimeUnit.SECONDS);
                                try {
                                    C6674a.m3323r();
                                } catch (Throwable unused) {
                                }
                                C6674a.f27817p.unlock();
                            } catch (Throwable unused2) {
                            }
                        } else if (i == C6674a.f27807f) {
                            C6674a.m3325p();
                        } else if (i != 512) {
                        } else {
                            C6674a.m3324q();
                        }
                    }
                };
            }
            ImprintHandler.getImprintService(context).registImprintCallback(f27818q, this);
            ImprintHandler.getImprintService(context).registImprintCallback(f27819r, this);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: a */
    private static void m3346a(int i, int i2) {
        Handler handler;
        if (!f27814m || (handler = f27803b) == null) {
            return;
        }
        handler.removeMessages(i);
        Message obtainMessage = f27803b.obtainMessage();
        obtainMessage.what = i;
        f27803b.sendMessageDelayed(obtainMessage, i2);
    }

    /* renamed from: a */
    private static void m3345a(int i, long j) {
        Handler handler;
        if (!f27814m || (handler = f27803b) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j);
        f27803b.sendMessageDelayed(obtainMessage, j);
    }

    /* renamed from: a */
    public static void m3343a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f27816o) {
            if (f27815n == null) {
                f27815n = new ArrayList<>();
            }
            if (uMSenderStateNotify != null) {
                for (int i = 0; i < f27815n.size(); i++) {
                    if (uMSenderStateNotify == f27815n.get(i)) {
                        UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                        return;
                    }
                }
                f27815n.add(uMSenderStateNotify);
            }
        }
    }

    /* renamed from: a */
    public static boolean m3348a() {
        boolean z;
        synchronized (f27825x) {
            z = f27820s;
        }
        return z;
    }

    /* renamed from: b */
    public static int m3341b() {
        int i;
        synchronized (f27825x) {
            i = f27824w;
        }
        return i;
    }

    /* renamed from: b */
    private static void m3340b(int i) {
        Handler handler;
        if (!f27814m || (handler = f27803b) == null || handler.hasMessages(i)) {
            return;
        }
        Message obtainMessage = f27803b.obtainMessage();
        obtainMessage.what = i;
        f27803b.sendMessage(obtainMessage);
    }

    /* renamed from: c */
    public static void m3339c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m3338c(int i) {
        Handler handler;
        if (!f27814m || (handler = f27803b) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        f27803b.sendMessage(obtainMessage);
    }

    /* renamed from: d */
    public static void m3337d() {
        if (f27817p.tryLock()) {
            try {
                m3340b(273);
            } finally {
                f27817p.unlock();
            }
        }
    }

    /* renamed from: e */
    public static void m3336e() {
        m3346a((int) f27807f, 3000);
    }

    /* renamed from: n */
    private void m3327n() {
        synchronized (f27825x) {
            if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f27818q, ""))) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                f27820s = true;
                f27824w = 15;
                int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f27819r, "15")).intValue();
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 3 && intValue <= 90) {
                    f27824w = intValue * IjkMediaCodecInfo.RANK_MAX;
                }
                f27824w = 15;
            } else {
                f27820s = false;
            }
        }
    }

    /* renamed from: o */
    private static void m3326o() {
        if (f27802a != null) {
            f27802a = null;
        }
        if (f27803b != null) {
            f27803b = null;
        }
        if (f27804c != null) {
            f27804c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m3325p() {
        int size;
        synchronized (f27816o) {
            ArrayList<UMSenderStateNotify> arrayList = f27815n;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                for (int i = 0; i < size; i++) {
                    f27815n.get(i).onSenderIdle();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m3324q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m3323r() {
        ULog.m3140d("--->>> handleProcessNext: Enter...");
        if (!f27814m) {
            return;
        }
        Context appContext = UMModuleRegister.getAppContext();
        try {
            if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                ULog.m3140d("--->>> The envelope file exists.");
                if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                    ULog.m3140d("--->>> Number of envelope files is greater than 200, remove old files first.");
                    UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                }
                File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                if (envelopeFile != null) {
                    String path = envelopeFile.getPath();
                    ULog.m3140d("--->>> Ready to send envelope file [" + path + "].");
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                    if (!new C6722c(appContext).m3173a(envelopeFile)) {
                        ULog.m3140d("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                    }
                    ULog.m3140d("--->>> Send envelope file success, delete it.");
                    if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                        ULog.m3140d("--->>> Failed to delete already processed file. We try again after delete failed.");
                        UMFrUtils.removeEnvelopeFile(envelopeFile);
                    }
                    m3338c(273);
                    return;
                }
            }
            m3336e();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(appContext, th);
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f27825x) {
            if (f27818q.equals(str)) {
                if ("11".equals(str2)) {
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f27820s = true;
                } else {
                    f27820s = false;
                }
            }
            if (f27819r.equals(str)) {
                int intValue = Integer.valueOf(str2).intValue();
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 3 && intValue <= 90) {
                    f27824w = intValue * IjkMediaCodecInfo.RANK_MAX;
                    UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f27824w);
                }
                f27824w = 15000;
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f27824w);
            }
        }
    }
}
