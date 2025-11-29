package com.umeng.commonsdk.stateless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;

/* renamed from: com.umeng.commonsdk.stateless.d */
/* loaded from: classes2.dex */
public class UMSLNetWorkSender {

    /* renamed from: a */
    public static Context f34708a;

    /* renamed from: b */
    public static HandlerThread f34709b;

    /* renamed from: c */
    public static Handler f34710c;

    /* renamed from: e */
    public static IntentFilter f34712e;

    /* renamed from: d */
    public static Object f34711d = new Object();

    /* renamed from: f */
    public static boolean f34713f = false;

    /* renamed from: g */
    public static BroadcastReceiver f34714g = new BroadcastReceiver() { // from class: com.umeng.commonsdk.stateless.d.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context != null && intent != null) {
                try {
                    if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        Context unused = UMSLNetWorkSender.f34708a = context.getApplicationContext();
                        if (!(UMSLNetWorkSender.f34708a == null || (connectivityManager = (ConnectivityManager) UMSLNetWorkSender.f34708a.getSystemService("connectivity")) == null)) {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                                ULog.m6601b("walle", "[stateless] net reveiver disconnected --->>>");
                                boolean unused2 = UMSLNetWorkSender.f34713f = false;
                            } else {
                                boolean unused3 = UMSLNetWorkSender.f34713f = true;
                                ULog.m6601b("walle", "[stateless] net reveiver ok --->>>");
                                UMSLNetWorkSender.m6734a(273);
                            }
                        }
                    }
                } catch (Throwable th) {
                    UMCrashManager.m7016a(context, th);
                }
            }
        }
    };

    public UMSLNetWorkSender(Context context) {
        synchronized (f34711d) {
            if (context != null) {
                f34708a = context.getApplicationContext();
                if (f34708a != null && f34709b == null) {
                    f34709b = new HandlerThread("SL-NetWorkSender");
                    f34709b.start();
                    if (f34710c == null) {
                        f34710c = new Handler(f34709b.getLooper()) { // from class: com.umeng.commonsdk.stateless.d.2
                            @Override // android.os.Handler
                            public void handleMessage(Message message) {
                                int i = message.what;
                                if (i == 273) {
                                    UMSLNetWorkSender.m6729d();
                                } else if (i == 512) {
                                    UMSLNetWorkSender.m6728e();
                                }
                            }
                        };
                    }
                    if (DeviceConfig.m6683a(f34708a, "android.permission.ACCESS_NETWORK_STATE")) {
                        ULog.m6601b("walle", "[stateless] begin register receiver");
                        if (f34712e == null) {
                            f34712e = new IntentFilter();
                            f34712e.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                            if (f34714g != null) {
                                ULog.m6601b("walle", "[stateless] register receiver ok");
                                f34708a.registerReceiver(f34714g, f34712e);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public static void m6729d() {
        Context context;
        if (f34713f && (context = f34708a) != null) {
            try {
                File a = UMSLUtils.m6722a(context);
                if (a != null && a.getParentFile() != null && !TextUtils.isEmpty(a.getParentFile().getName())) {
                    UMSLNetWorkSenderHelper eVar = new UMSLNetWorkSenderHelper(f34708a);
                    String str = new String(Base64.decode(a.getParentFile().getName(), 0));
                    ULog.m6601b("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                    byte[] bArr = null;
                    try {
                        bArr = UMSLUtils.m6719a(a.getAbsolutePath());
                    } catch (Exception unused) {
                    }
                    if (eVar.m6726a(bArr, str)) {
                        ULog.m6601b("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(a.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.m6601b("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                        m6734a(273);
                        return;
                    }
                    ULog.m6601b("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                }
            } catch (Throwable th) {
                UMCrashManager.m7016a(f34708a, th);
            }
        }
    }

    /* renamed from: e */
    public static void m6728e() {
        if (f34712e != null) {
            BroadcastReceiver broadcastReceiver = f34714g;
            if (broadcastReceiver != null) {
                Context context = f34708a;
                if (context != null) {
                    context.unregisterReceiver(broadcastReceiver);
                }
                f34714g = null;
            }
            f34712e = null;
        }
        HandlerThread handlerThread = f34709b;
        if (handlerThread != null) {
            handlerThread.quit();
            if (f34709b != null) {
                f34709b = null;
            }
            if (f34710c != null) {
                f34710c = null;
            }
        }
    }

    /* renamed from: a */
    public static void m6734a(int i) {
        try {
            if (f34713f && f34710c != null && !f34710c.hasMessages(i)) {
                ULog.m6601b("walle", "[stateless] sendMsgOnce !!!!");
                Message obtainMessage = f34710c.obtainMessage();
                obtainMessage.what = i;
                f34710c.sendMessage(obtainMessage);
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(f34708a, th);
        }
    }
}
