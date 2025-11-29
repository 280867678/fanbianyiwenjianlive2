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
import com.umeng.commonsdk.internal.C7020a;
import com.umeng.commonsdk.internal.C7021b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.C7064c;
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
/* loaded from: classes2.dex */
public class C7016a implements UMImprintChangeCallback {

    /* renamed from: a */
    private static HandlerThread f28560a = null;

    /* renamed from: b */
    private static Handler f28561b = null;

    /* renamed from: c */
    private static Handler f28562c = null;

    /* renamed from: d */
    private static final int f28563d = 200;

    /* renamed from: e */
    private static final int f28564e = 273;

    /* renamed from: f */
    private static final int f28565f = 274;

    /* renamed from: g */
    private static final int f28566g = 512;

    /* renamed from: h */
    private static final int f28567h = 769;

    /* renamed from: i */
    private static FileObserverC7019a f28568i = null;

    /* renamed from: j */
    private static ConnectivityManager f28569j = null;

    /* renamed from: k */
    private static NetworkInfo f28570k = null;

    /* renamed from: l */
    private static IntentFilter f28571l = null;

    /* renamed from: m */
    private static boolean f28572m = false;

    /* renamed from: n */
    private static ArrayList<UMSenderStateNotify> f28573n = null;

    /* renamed from: q */
    private static final String f28576q = "report_policy";

    /* renamed from: r */
    private static final String f28577r = "report_interval";

    /* renamed from: t */
    private static final int f28579t = 15;

    /* renamed from: u */
    private static final int f28580u = 3;

    /* renamed from: v */
    private static final int f28581v = 90;

    /* renamed from: o */
    private static Object f28574o = new Object();

    /* renamed from: p */
    private static ReentrantLock f28575p = new ReentrantLock();

    /* renamed from: s */
    private static boolean f28578s = false;

    /* renamed from: w */
    private static int f28582w = 15;

    /* renamed from: x */
    private static Object f28583x = new Object();

    /* renamed from: y */
    private static BroadcastReceiver f28584y = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.a.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int size;
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Context appContext = UMModuleRegister.getAppContext();
                try {
                    if (C7016a.f28569j == null) {
                        return;
                    }
                    NetworkInfo unused = C7016a.f28570k = C7016a.f28569j.getActiveNetworkInfo();
                    if (C7016a.f28570k == null || !C7016a.f28570k.isAvailable()) {
                        ULog.m3257i("--->>> network disconnected.");
                        boolean unused2 = C7016a.f28572m = false;
                        return;
                    }
                    ULog.m3257i("--->>> network isAvailable, check if there are any files to send.");
                    boolean unused3 = C7016a.f28572m = true;
                    synchronized (C7016a.f28574o) {
                        if (C7016a.f28573n != null && (size = C7016a.f28573n.size()) > 0) {
                            for (int i = 0; i < size; i++) {
                                ((UMSenderStateNotify) C7016a.f28573n.get(i)).onConnectionAvailable();
                            }
                        }
                    }
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "网络状态通知：尝试发送 MSG_PROCESS_NEXT");
                    C7016a.m3466d();
                    if (C7016a.f28570k.getType() != 1 || context == null) {
                        return;
                    }
                    try {
                        if (UMWorkDispatch.eventHasExist(C7020a.f28605k)) {
                            return;
                        }
                        UMWorkDispatch.sendEvent(context, C7020a.f28605k, C7021b.m3449a(context).m3450a(), null);
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(appContext, th);
                }
            }
        }
    };

    /* renamed from: com.umeng.commonsdk.framework.a$a */
    /* loaded from: classes2.dex */
    static class FileObserverC7019a extends FileObserver {
        public FileObserverC7019a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) != 8) {
                return;
            }
            ULog.m3269d("--->>> envelope file created >>> " + str);
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C7016a.m3467c(273);
        }
    }

    public C7016a(Context context, Handler handler) {
        Context appContext = UMModuleRegister.getAppContext();
        f28569j = (ConnectivityManager) appContext.getSystemService("connectivity");
        f28562c = handler;
        try {
            if (f28560a != null) {
                return;
            }
            HandlerThread handlerThread = new HandlerThread("NetWorkSender");
            f28560a = handlerThread;
            handlerThread.start();
            if (f28568i == null) {
                FileObserverC7019a fileObserverC7019a = new FileObserverC7019a(UMFrUtils.getEnvelopeDirPath(context));
                f28568i = fileObserverC7019a;
                fileObserverC7019a.startWatching();
                ULog.m3269d("--->>> FileMonitor has already started!");
            }
            if (DeviceConfig.checkPermission(appContext, "android.permission.ACCESS_NETWORK_STATE") && f28569j != null && f28571l == null) {
                IntentFilter intentFilter = new IntentFilter();
                f28571l = intentFilter;
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                BroadcastReceiver broadcastReceiver = f28584y;
                if (broadcastReceiver != null) {
                    appContext.registerReceiver(broadcastReceiver, f28571l);
                }
            }
            m3456n();
            if (f28561b == null) {
                f28561b = new Handler(f28560a.getLooper()) { // from class: com.umeng.commonsdk.framework.a.2
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        int i = message.what;
                        if (i == 273) {
                            ULog.m3269d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                            try {
                                C7016a.f28575p.tryLock(1L, TimeUnit.SECONDS);
                                try {
                                    C7016a.m3452r();
                                } catch (Throwable unused) {
                                }
                                C7016a.f28575p.unlock();
                            } catch (Throwable unused2) {
                            }
                        } else if (i == C7016a.f28565f) {
                            C7016a.m3454p();
                        } else if (i != 512) {
                        } else {
                            C7016a.m3453q();
                        }
                    }
                };
            }
            ImprintHandler.getImprintService(context).registImprintCallback(f28576q, this);
            ImprintHandler.getImprintService(context).registImprintCallback(f28577r, this);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: a */
    private static void m3475a(int i, int i2) {
        Handler handler;
        if (!f28572m || (handler = f28561b) == null) {
            return;
        }
        handler.removeMessages(i);
        Message obtainMessage = f28561b.obtainMessage();
        obtainMessage.what = i;
        f28561b.sendMessageDelayed(obtainMessage, i2);
    }

    /* renamed from: a */
    private static void m3474a(int i, long j) {
        Handler handler;
        if (!f28572m || (handler = f28561b) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j);
        f28561b.sendMessageDelayed(obtainMessage, j);
    }

    /* renamed from: a */
    public static void m3472a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f28574o) {
            if (f28573n == null) {
                f28573n = new ArrayList<>();
            }
            if (uMSenderStateNotify != null) {
                for (int i = 0; i < f28573n.size(); i++) {
                    if (uMSenderStateNotify == f28573n.get(i)) {
                        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                        return;
                    }
                }
                f28573n.add(uMSenderStateNotify);
            }
        }
    }

    /* renamed from: a */
    public static boolean m3477a() {
        boolean z;
        synchronized (f28583x) {
            z = f28578s;
        }
        return z;
    }

    /* renamed from: b */
    public static int m3470b() {
        int i;
        synchronized (f28583x) {
            i = f28582w;
        }
        return i;
    }

    /* renamed from: b */
    private static void m3469b(int i) {
        Handler handler;
        if (!f28572m || (handler = f28561b) == null || handler.hasMessages(i)) {
            return;
        }
        Message obtainMessage = f28561b.obtainMessage();
        obtainMessage.what = i;
        f28561b.sendMessage(obtainMessage);
    }

    /* renamed from: c */
    public static void m3468c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m3467c(int i) {
        Handler handler;
        if (!f28572m || (handler = f28561b) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        f28561b.sendMessage(obtainMessage);
    }

    /* renamed from: d */
    public static void m3466d() {
        if (f28575p.tryLock()) {
            try {
                m3469b(273);
            } finally {
                f28575p.unlock();
            }
        }
    }

    /* renamed from: e */
    public static void m3465e() {
        m3475a((int) f28565f, 3000);
    }

    /* renamed from: n */
    private void m3456n() {
        synchronized (f28583x) {
            if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f28576q, ""))) {
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                f28578s = true;
                f28582w = 15;
                int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f28577r, "15")).intValue();
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 3 && intValue <= 90) {
                    f28582w = intValue * IjkMediaCodecInfo.RANK_MAX;
                }
                f28582w = 15;
            } else {
                f28578s = false;
            }
        }
    }

    /* renamed from: o */
    private static void m3455o() {
        if (f28560a != null) {
            f28560a = null;
        }
        if (f28561b != null) {
            f28561b = null;
        }
        if (f28562c != null) {
            f28562c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m3454p() {
        int size;
        synchronized (f28574o) {
            ArrayList<UMSenderStateNotify> arrayList = f28573n;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                for (int i = 0; i < size; i++) {
                    f28573n.get(i).onSenderIdle();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m3453q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m3452r() {
        ULog.m3269d("--->>> handleProcessNext: Enter...");
        if (!f28572m) {
            return;
        }
        Context appContext = UMModuleRegister.getAppContext();
        try {
            if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                ULog.m3269d("--->>> The envelope file exists.");
                if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                    ULog.m3269d("--->>> Number of envelope files is greater than 200, remove old files first.");
                    UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                }
                File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                if (envelopeFile != null) {
                    String path = envelopeFile.getPath();
                    ULog.m3269d("--->>> Ready to send envelope file [" + path + "].");
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                    if (!new C7064c(appContext).m3302a(envelopeFile)) {
                        ULog.m3269d("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                    }
                    ULog.m3269d("--->>> Send envelope file success, delete it.");
                    if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                        ULog.m3269d("--->>> Failed to delete already processed file. We try again after delete failed.");
                        UMFrUtils.removeEnvelopeFile(envelopeFile);
                    }
                    m3467c(273);
                    return;
                }
            }
            m3465e();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(appContext, th);
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f28583x) {
            if (f28576q.equals(str)) {
                if ("11".equals(str2)) {
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f28578s = true;
                } else {
                    f28578s = false;
                }
            }
            if (f28577r.equals(str)) {
                int intValue = Integer.valueOf(str2).intValue();
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 3 && intValue <= 90) {
                    f28582w = intValue * IjkMediaCodecInfo.RANK_MAX;
                    UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f28582w);
                }
                f28582w = 15000;
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> really set report_interval value to: " + f28582w);
            }
        }
    }
}
