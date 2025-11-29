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
/* loaded from: classes.dex */
public class UMSLNetWorkSender {

    /* renamed from: a */
    public static final int f4552a = 273;

    /* renamed from: b */
    private static Context f4553b = null;

    /* renamed from: c */
    private static HandlerThread f4554c = null;

    /* renamed from: d */
    private static Handler f4555d = null;

    /* renamed from: f */
    private static final int f4557f = 512;

    /* renamed from: g */
    private static IntentFilter f4558g = null;

    /* renamed from: h */
    private static boolean f4559h = false;

    /* renamed from: e */
    private static Object f4556e = new Object();

    /* renamed from: i */
    private static BroadcastReceiver f4560i = new BroadcastReceiver() { // from class: com.umeng.commonsdk.stateless.d.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context != null && intent != null) {
                try {
                    if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        Context unused = UMSLNetWorkSender.f4553b = context.getApplicationContext();
                        if (!(UMSLNetWorkSender.f4553b == null || (connectivityManager = (ConnectivityManager) UMSLNetWorkSender.f4553b.getSystemService("connectivity")) == null)) {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                                ULog.m10325i("walle", "[stateless] net reveiver disconnected --->>>");
                                boolean unused2 = UMSLNetWorkSender.f4559h = false;
                            } else {
                                boolean unused3 = UMSLNetWorkSender.f4559h = true;
                                ULog.m10325i("walle", "[stateless] net reveiver ok --->>>");
                                UMSLNetWorkSender.m10404b(UMSLNetWorkSender.f4552a);
                            }
                        }
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(context, th);
                }
            }
        }
    };

    public UMSLNetWorkSender(Context context) {
        synchronized (f4556e) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    f4553b = applicationContext;
                    if (applicationContext != null && f4554c == null) {
                        HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                        f4554c = handlerThread;
                        handlerThread.start();
                        if (f4555d == null) {
                            f4555d = new Handler(f4554c.getLooper()) { // from class: com.umeng.commonsdk.stateless.d.2
                                @Override // android.os.Handler
                                public void handleMessage(Message message) {
                                    int i = message.what;
                                    if (i == 273) {
                                        UMSLNetWorkSender.m10401e();
                                    } else if (i == 512) {
                                        UMSLNetWorkSender.m10400f();
                                    }
                                }
                            };
                        }
                        if (DeviceConfig.checkPermission(f4553b, "android.permission.ACCESS_NETWORK_STATE")) {
                            ULog.m10325i("walle", "[stateless] begin register receiver");
                            if (f4558g == null) {
                                IntentFilter intentFilter = new IntentFilter();
                                f4558g = intentFilter;
                                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                                if (f4560i != null) {
                                    ULog.m10325i("walle", "[stateless] register receiver ok");
                                    f4553b.registerReceiver(f4560i, f4558g);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m10401e() {
        Context context;
        if (f4559h && (context = f4553b) != null) {
            try {
                File a = UMSLUtils.m10393a(context);
                if (a != null && a.getParentFile() != null && !TextUtils.isEmpty(a.getParentFile().getName())) {
                    UMSLNetWorkSenderHelper eVar = new UMSLNetWorkSenderHelper(f4553b);
                    String str = new String(Base64.decode(a.getParentFile().getName(), 0));
                    ULog.m10325i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                    byte[] bArr = null;
                    try {
                        bArr = UMSLUtils.m10390a(a.getAbsolutePath());
                    } catch (Exception unused) {
                    }
                    if (eVar.m10398a(bArr, str)) {
                        ULog.m10325i("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(a.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.m10325i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                        m10404b(f4552a);
                        return;
                    }
                    ULog.m10325i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f4553b, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m10400f() {
        if (f4558g != null) {
            BroadcastReceiver broadcastReceiver = f4560i;
            if (broadcastReceiver != null) {
                Context context = f4553b;
                if (context != null) {
                    context.unregisterReceiver(broadcastReceiver);
                }
                f4560i = null;
            }
            f4558g = null;
        }
        HandlerThread handlerThread = f4554c;
        if (handlerThread != null) {
            handlerThread.quit();
            if (f4554c != null) {
                f4554c = null;
            }
            if (f4555d != null) {
                f4555d = null;
            }
        }
    }

    /* renamed from: b */
    public static void m10404b(int i) {
        Handler handler;
        try {
            if (f4559h && (handler = f4555d) != null && !handler.hasMessages(i)) {
                ULog.m10325i("walle", "[stateless] sendMsgOnce !!!!");
                Message obtainMessage = f4555d.obtainMessage();
                obtainMessage.what = i;
                f4555d.sendMessage(obtainMessage);
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f4553b, th);
        }
    }

    /* renamed from: a */
    public static void m10408a(int i) {
        Handler handler;
        if (f4559h && (handler = f4555d) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            f4555d.sendMessage(obtainMessage);
        }
    }

    /* renamed from: a */
    public static void m10409a() {
        m10404b(512);
    }
}
