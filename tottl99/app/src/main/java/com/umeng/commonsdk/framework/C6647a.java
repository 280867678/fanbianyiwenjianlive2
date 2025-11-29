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
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.C6652b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.C6695c;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.commonsdk.framework.a */
/* loaded from: classes.dex */
public class C6647a implements UMImprintChangeCallback {

    /* renamed from: a */
    private static HandlerThread f24953a = null;

    /* renamed from: b */
    private static Handler f24954b = null;

    /* renamed from: c */
    private static Handler f24955c = null;

    /* renamed from: d */
    private static final int f24956d = 200;

    /* renamed from: e */
    private static final int f24957e = 273;

    /* renamed from: f */
    private static final int f24958f = 274;

    /* renamed from: g */
    private static final int f24959g = 512;

    /* renamed from: h */
    private static final int f24960h = 769;

    /* renamed from: i */
    private static FileObserverC6650a f24961i = null;

    /* renamed from: j */
    private static ConnectivityManager f24962j = null;

    /* renamed from: k */
    private static NetworkInfo f24963k = null;

    /* renamed from: l */
    private static IntentFilter f24964l = null;

    /* renamed from: m */
    private static boolean f24965m = false;

    /* renamed from: n */
    private static ArrayList<UMSenderStateNotify> f24966n = null;

    /* renamed from: q */
    private static final String f24969q = "report_policy";

    /* renamed from: r */
    private static final String f24970r = "report_interval";

    /* renamed from: t */
    private static final int f24972t = 15;

    /* renamed from: u */
    private static final int f24973u = 3;

    /* renamed from: v */
    private static final int f24974v = 90;

    /* renamed from: o */
    private static Object f24967o = new Object();

    /* renamed from: p */
    private static ReentrantLock f24968p = new ReentrantLock();

    /* renamed from: s */
    private static boolean f24971s = false;

    /* renamed from: w */
    private static int f24975w = 15;

    /* renamed from: x */
    private static Object f24976x = new Object();

    /* renamed from: y */
    private static BroadcastReceiver f24977y = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int size;
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Context appContext = UMModuleRegister.getAppContext();
                try {
                    if (C6647a.f24962j == null) {
                        return;
                    }
                    NetworkInfo unused = C6647a.f24963k = C6647a.f24962j.getActiveNetworkInfo();
                    if (C6647a.f24963k == null || !C6647a.f24963k.isAvailable()) {
                        ULog.m29138i("--->>> network disconnected.");
                        boolean unused2 = C6647a.f24965m = false;
                        return;
                    }
                    ULog.m29138i("--->>> network isAvailable, check if there are any files to send.");
                    boolean unused3 = C6647a.f24965m = true;
                    synchronized (C6647a.f24967o) {
                        if (C6647a.f24966n != null && (size = C6647a.f24966n.size()) > 0) {
                            for (int i = 0; i < size; i++) {
                                ((UMSenderStateNotify) C6647a.f24966n.get(i)).onConnectionAvailable();
                            }
                        }
                    }
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
                    C6647a.m28930d();
                    if (C6647a.f24963k.getType() != 1 || context == null) {
                        return;
                    }
                    try {
                        if (UMWorkDispatch.eventHasExist(C6651a.f24998k)) {
                            return;
                        }
                        UMWorkDispatch.sendEvent(context, C6651a.f24998k, C6652b.m28945a(context).mo23951a(), null);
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
    static class FileObserverC6650a extends FileObserver {
        public FileObserverC6650a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) != 8) {
                return;
            }
            ULog.m29126d("--->>> envelope file created >>> " + str);
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C6647a.m28929c(273);
        }
    }

    public C6647a(Context context, Handler handler) {
        Context appContext = UMModuleRegister.getAppContext();
        f24962j = (ConnectivityManager) appContext.getSystemService("connectivity");
        f24955c = handler;
        try {
            if (f24953a != null) {
                return;
            }
            HandlerThread handlerThread = new HandlerThread("NetWorkSender");
            f24953a = handlerThread;
            handlerThread.start();
            if (f24961i == null) {
                FileObserverC6650a fileObserverC6650a = new FileObserverC6650a(UMFrUtils.getEnvelopeDirPath(context));
                f24961i = fileObserverC6650a;
                fileObserverC6650a.startWatching();
                ULog.m29126d("--->>> FileMonitor has already started!");
            }
            if (DeviceConfig.checkPermission(appContext, "android.permission.ACCESS_NETWORK_STATE") && f24962j != null && f24964l == null) {
                IntentFilter intentFilter = new IntentFilter();
                f24964l = intentFilter;
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                BroadcastReceiver broadcastReceiver = f24977y;
                if (broadcastReceiver != null) {
                    appContext.registerReceiver(broadcastReceiver, f24964l);
                }
            }
            m28940n();
            if (f24954b == null) {
                f24954b = new Handler(f24953a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.2
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        int i = message.what;
                        if (i == 273) {
                            ULog.m29126d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                            try {
                                C6647a.f24968p.tryLock(1L, TimeUnit.SECONDS);
                                try {
                                    C6647a.m28944r();
                                } catch (Throwable unused) {
                                }
                                C6647a.f24968p.unlock();
                            } catch (Throwable unused2) {
                            }
                        } else if (i == C6647a.f24958f) {
                            C6647a.m28942p();
                        } else if (i != 512) {
                        } else {
                            C6647a.m28943q();
                        }
                    }
                };
            }
            ImprintHandler.getImprintService(context).registImprintCallback(f24969q, this);
            ImprintHandler.getImprintService(context).registImprintCallback(f24970r, this);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: a */
    private static void m28921a(int i, int i2) {
        Handler handler;
        if (!f24965m || (handler = f24954b) == null) {
            return;
        }
        handler.removeMessages(i);
        Message obtainMessage = f24954b.obtainMessage();
        obtainMessage.what = i;
        f24954b.sendMessageDelayed(obtainMessage, i2);
    }

    /* renamed from: a */
    private static void m28922a(int i, long j) {
        Handler handler;
        if (!f24965m || (handler = f24954b) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j);
        f24954b.sendMessageDelayed(obtainMessage, j);
    }

    /* renamed from: a */
    public static void m28923a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f24967o) {
            if (f24966n == null) {
                f24966n = new ArrayList<>();
            }
            if (uMSenderStateNotify != null) {
                for (int i = 0; i < f24966n.size(); i++) {
                    if (uMSenderStateNotify == f24966n.get(i)) {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                        return;
                    }
                }
                f24966n.add(uMSenderStateNotify);
            }
        }
    }

    /* renamed from: a */
    public static boolean m28924a() {
        boolean z;
        synchronized (f24976x) {
            z = f24971s;
        }
        return z;
    }

    /* renamed from: b */
    public static int m28926b() {
        int i;
        synchronized (f24976x) {
            i = f24975w;
        }
        return i;
    }

    /* renamed from: b */
    private static void m28927b(int i) {
        Handler handler;
        if (!f24965m || (handler = f24954b) == null || handler.hasMessages(i)) {
            return;
        }
        Message obtainMessage = f24954b.obtainMessage();
        obtainMessage.what = i;
        f24954b.sendMessage(obtainMessage);
    }

    /* renamed from: c */
    public static void m28928c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m28929c(int i) {
        Handler handler;
        if (!f24965m || (handler = f24954b) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        f24954b.sendMessage(obtainMessage);
    }

    /* renamed from: d */
    public static void m28930d() {
        if (f24968p.tryLock()) {
            try {
                m28927b(273);
            } finally {
                f24968p.unlock();
            }
        }
    }

    /* renamed from: e */
    public static void m28931e() {
        m28921a((int) f24958f, 3000);
    }

    /* renamed from: n */
    private void m28940n() {
        synchronized (f24976x) {
            if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f24969q, ""))) {
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                f24971s = true;
                f24975w = 15;
                int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f24970r, "15")).intValue();
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 3 && intValue <= 90) {
                    f24975w = intValue * IjkMediaCodecInfo.RANK_MAX;
                }
                f24975w = 15;
            } else {
                f24971s = false;
            }
        }
    }

    /* renamed from: o */
    private static void m28941o() {
        if (f24953a != null) {
            f24953a = null;
        }
        if (f24954b != null) {
            f24954b = null;
        }
        if (f24955c != null) {
            f24955c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m28942p() {
        int size;
        synchronized (f24967o) {
            ArrayList<UMSenderStateNotify> arrayList = f24966n;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                for (int i = 0; i < size; i++) {
                    f24966n.get(i).onSenderIdle();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m28943q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m28944r() {
        ULog.m29126d("--->>> handleProcessNext: Enter...");
        if (!f24965m) {
            return;
        }
        Context appContext = UMModuleRegister.getAppContext();
        try {
            if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                ULog.m29126d("--->>> The envelope file exists.");
                if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                    ULog.m29126d("--->>> Number of envelope files is greater than 200, remove old files first.");
                    UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                }
                File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                if (envelopeFile != null) {
                    String path = envelopeFile.getPath();
                    ULog.m29126d("--->>> Ready to send envelope file [" + path + "].");
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                    if (!new C6695c(appContext).mo23989a(envelopeFile)) {
                        ULog.m29126d("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                    }
                    ULog.m29126d("--->>> Send envelope file success, delete it.");
                    if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                        ULog.m29126d("--->>> Failed to delete already processed file. We try again after delete failed.");
                        UMFrUtils.removeEnvelopeFile(envelopeFile);
                    }
                    m28929c(273);
                    return;
                }
            }
            m28931e();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(appContext, th);
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f24976x) {
            if (f24969q.equals(str)) {
                if ("11".equals(str2)) {
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f24971s = true;
                } else {
                    f24971s = false;
                }
            }
            if (f24970r.equals(str)) {
                int intValue = Integer.valueOf(str2).intValue();
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 3 && intValue <= 90) {
                    f24975w = intValue * IjkMediaCodecInfo.RANK_MAX;
                    UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f24975w);
                }
                f24975w = 15000;
                UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f24975w);
            }
        }
    }
}
