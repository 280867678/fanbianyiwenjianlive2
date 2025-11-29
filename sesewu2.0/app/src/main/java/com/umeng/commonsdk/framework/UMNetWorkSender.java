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
import com.umeng.commonsdk.internal.UMInternalConfig;
import com.umeng.commonsdk.internal.UMInternalData;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.NetWorkManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.youth.banner.config.BannerConfig;
import java.io.File;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.umeng.commonsdk.framework.b */
/* loaded from: classes.dex */
public class UMNetWorkSender implements UMImprintChangeCallback {

    /* renamed from: a */
    private static HandlerThread f4026a = null;

    /* renamed from: b */
    private static Handler f4027b = null;

    /* renamed from: c */
    private static Handler f4028c = null;

    /* renamed from: d */
    private static final int f4029d = 200;

    /* renamed from: e */
    private static final int f4030e = 273;

    /* renamed from: f */
    private static final int f4031f = 274;

    /* renamed from: g */
    private static final int f4032g = 512;

    /* renamed from: h */
    private static final int f4033h = 769;

    /* renamed from: i */
    private static FileObserverC0673a f4034i = null;

    /* renamed from: j */
    private static ConnectivityManager f4035j = null;

    /* renamed from: k */
    private static NetworkInfo f4036k = null;

    /* renamed from: l */
    private static IntentFilter f4037l = null;

    /* renamed from: m */
    private static boolean f4038m = false;

    /* renamed from: n */
    private static ArrayList<UMSenderStateNotify> f4039n = null;

    /* renamed from: p */
    private static final String f4041p = "report_policy";

    /* renamed from: q */
    private static final String f4042q = "report_interval";

    /* renamed from: r */
    private static boolean f4043r = false;

    /* renamed from: s */
    private static final int f4044s = 15000;

    /* renamed from: t */
    private static final int f4045t = 15;

    /* renamed from: u */
    private static final int f4046u = 90;

    /* renamed from: v */
    private static int f4047v = 15000;

    /* renamed from: o */
    private static Object f4040o = new Object();

    /* renamed from: w */
    private static Object f4048w = new Object();

    /* renamed from: x */
    private static BroadcastReceiver f4049x = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int size;
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Context appContext = UMModuleRegister.getAppContext();
                try {
                    if (UMNetWorkSender.f4035j != null) {
                        NetworkInfo unused = UMNetWorkSender.f4036k = UMNetWorkSender.f4035j.getActiveNetworkInfo();
                        if (UMNetWorkSender.f4036k == null || !UMNetWorkSender.f4036k.isAvailable()) {
                            ULog.m10328i("--->>> network disconnected.");
                            boolean unused2 = UMNetWorkSender.f4038m = false;
                            return;
                        }
                        ULog.m10328i("--->>> network isAvailable, check if there are any files to send.");
                        boolean unused3 = UMNetWorkSender.f4038m = true;
                        synchronized (UMNetWorkSender.f4040o) {
                            if (UMNetWorkSender.f4039n != null && (size = UMNetWorkSender.f4039n.size()) > 0) {
                                for (int i = 0; i < size; i++) {
                                    ((UMSenderStateNotify) UMNetWorkSender.f4039n.get(i)).onConnectionAvailable();
                                }
                            }
                        }
                        UMNetWorkSender.m10961c(273);
                        if (UMNetWorkSender.f4036k.getType() == 1 && context != null) {
                            try {
                                if (!UMWorkDispatch.eventHasExist(UMInternalConfig.f4071j)) {
                                    UMWorkDispatch.sendEvent(context, UMInternalConfig.f4071j, UMInternalData.m10932a(context).m10933a(), null);
                                }
                            } catch (Throwable unused4) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(appContext, th);
                }
            }
        }
    };

    /* compiled from: UMNetWorkSender.java */
    /* renamed from: com.umeng.commonsdk.framework.b$a */
    /* loaded from: classes.dex */
    public static class FileObserverC0673a extends FileObserver {
        public FileObserverC0673a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) == 8) {
                ULog.m10340d("--->>> envelope file created >>> " + str);
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
                UMNetWorkSender.m10961c(273);
            }
        }
    }

    public UMNetWorkSender(Context context, Handler handler) {
        Context appContext = UMModuleRegister.getAppContext();
        f4035j = (ConnectivityManager) appContext.getSystemService("connectivity");
        f4028c = handler;
        try {
            if (f4026a == null) {
                HandlerThread handlerThread = new HandlerThread("NetWorkSender");
                f4026a = handlerThread;
                handlerThread.start();
                if (f4034i == null) {
                    FileObserverC0673a aVar = new FileObserverC0673a(UMFrUtils.getEnvelopeDirPath(context));
                    f4034i = aVar;
                    aVar.startWatching();
                    ULog.m10340d("--->>> FileMonitor has already started!");
                }
                if (DeviceConfig.checkPermission(appContext, "android.permission.ACCESS_NETWORK_STATE") && f4035j != null && f4037l == null) {
                    IntentFilter intentFilter = new IntentFilter();
                    f4037l = intentFilter;
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    BroadcastReceiver broadcastReceiver = f4049x;
                    if (broadcastReceiver != null) {
                        appContext.registerReceiver(broadcastReceiver, f4037l);
                    }
                }
                m10951m();
                if (f4027b == null) {
                    f4027b = new Handler(f4026a.getLooper()) { // from class: com.umeng.commonsdk.framework.b.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i = message.what;
                            if (i == 273) {
                                ULog.m10340d("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                UMNetWorkSender.m10947q();
                            } else if (i == UMNetWorkSender.f4031f) {
                                UMNetWorkSender.m10949o();
                            } else if (i == 512) {
                                UMNetWorkSender.m10948p();
                            }
                        }
                    };
                }
                ImprintHandler.getImprintService(context).registImprintCallback(f4041p, this);
                ImprintHandler.getImprintService(context).registImprintCallback(f4042q, this);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(context, th);
        }
    }

    /* renamed from: b */
    public static int m10964b() {
        int i;
        synchronized (f4048w) {
            i = f4047v;
        }
        return i;
    }

    /* renamed from: c */
    public static void m10962c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m10961c(int i) {
        Handler handler;
        if (f4038m && (handler = f4027b) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            f4027b.sendMessage(obtainMessage);
        }
    }

    /* renamed from: d */
    public static void m10960d() {
        m10963b(273);
    }

    /* renamed from: e */
    public static void m10959e() {
        m10969a((int) f4031f, (int) BannerConfig.LOOP_TIME);
    }

    /* renamed from: m */
    private void m10951m() {
        synchronized (f4048w) {
            if ("11".equals(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f4041p, ""))) {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                f4043r = true;
                f4047v = f4044s;
                int intValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(UMModuleRegister.getAppContext(), f4042q, "15")).intValue();
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 15 && intValue <= f4046u) {
                    f4047v = intValue * IjkMediaCodecInfo.RANK_MAX;
                }
                f4047v = f4044s;
            } else {
                f4043r = false;
            }
        }
    }

    /* renamed from: n */
    private static void m10950n() {
        if (f4026a != null) {
            f4026a = null;
        }
        if (f4027b != null) {
            f4027b = null;
        }
        if (f4028c != null) {
            f4028c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static void m10949o() {
        int size;
        synchronized (f4040o) {
            ArrayList<UMSenderStateNotify> arrayList = f4039n;
            if (arrayList != null && (size = arrayList.size()) > 0) {
                for (int i = 0; i < size; i++) {
                    f4039n.get(i).onSenderIdle();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m10948p() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m10947q() {
        ULog.m10340d("--->>> handleProcessNext: Enter...");
        if (f4038m) {
            Context appContext = UMModuleRegister.getAppContext();
            try {
                if (UMFrUtils.envelopeFileNumber(appContext) > 0) {
                    ULog.m10340d("--->>> The envelope file exists.");
                    if (UMFrUtils.envelopeFileNumber(appContext) > 200) {
                        ULog.m10340d("--->>> Number of envelope files is greater than 200, remove old files first.");
                        UMFrUtils.removeRedundantEnvelopeFiles(appContext, 200);
                    }
                    File envelopeFile = UMFrUtils.getEnvelopeFile(appContext);
                    if (envelopeFile != null) {
                        String path = envelopeFile.getPath();
                        ULog.m10340d("--->>> Ready to send envelope file [" + path + "].");
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> send envelope file [ " + path + "].");
                        if (new NetWorkManager(appContext).m10373a(envelopeFile)) {
                            ULog.m10340d("--->>> Send envelope file success, delete it.");
                            if (!UMFrUtils.removeEnvelopeFile(envelopeFile)) {
                                ULog.m10340d("--->>> Failed to delete already processed file. We try again after delete failed.");
                                UMFrUtils.removeEnvelopeFile(envelopeFile);
                            }
                            m10961c(273);
                            return;
                        }
                        ULog.m10340d("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                    }
                }
                m10959e();
            } catch (Throwable th) {
                UMCrashManager.reportCrash(appContext, th);
            }
        }
    }

    @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        synchronized (f4048w) {
            if (f4041p.equals(str)) {
                if ("11".equals(str2)) {
                    UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> switch to report_policy 11");
                    f4043r = true;
                } else {
                    f4043r = false;
                }
            }
            if (f4042q.equals(str)) {
                int intValue = Integer.valueOf(str2).intValue();
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> set report_interval value to: " + intValue);
                if (intValue >= 15 && intValue <= f4046u) {
                    f4047v = intValue * IjkMediaCodecInfo.RANK_MAX;
                }
                f4047v = f4044s;
            }
        }
    }

    /* renamed from: a */
    public static void m10966a(UMSenderStateNotify uMSenderStateNotify) {
        synchronized (f4040o) {
            if (f4039n == null) {
                f4039n = new ArrayList<>();
            }
            if (uMSenderStateNotify != null) {
                for (int i = 0; i < f4039n.size(); i++) {
                    if (uMSenderStateNotify == f4039n.get(i)) {
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> addConnStateObserver: input item has exist.");
                        return;
                    }
                }
                f4039n.add(uMSenderStateNotify);
            }
        }
    }

    /* renamed from: b */
    private static void m10963b(int i) {
        Handler handler;
        if (f4038m && (handler = f4027b) != null && !handler.hasMessages(i)) {
            Message obtainMessage = f4027b.obtainMessage();
            obtainMessage.what = i;
            f4027b.sendMessage(obtainMessage);
        }
    }

    /* renamed from: a */
    public static boolean m10971a() {
        boolean z;
        synchronized (f4048w) {
            z = f4043r;
        }
        return z;
    }

    /* renamed from: a */
    private static void m10968a(int i, long j) {
        Handler handler;
        if (f4038m && (handler = f4027b) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> sendMsgDelayed: " + j);
            f4027b.sendMessageDelayed(obtainMessage, j);
        }
    }

    /* renamed from: a */
    private static void m10969a(int i, int i2) {
        Handler handler;
        if (f4038m && (handler = f4027b) != null) {
            handler.removeMessages(i);
            Message obtainMessage = f4027b.obtainMessage();
            obtainMessage.what = i;
            f4027b.sendMessageDelayed(obtainMessage, i2);
        }
    }
}
