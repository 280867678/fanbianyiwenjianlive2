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
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import java.io.File;

/* renamed from: com.umeng.commonsdk.stateless.e */
/* loaded from: classes3.dex */
public class C16103e {

    /* renamed from: a */
    public static final int f50103a = 273;

    /* renamed from: b */
    private static Context f50104b = null;

    /* renamed from: c */
    private static HandlerThread f50105c = null;

    /* renamed from: d */
    private static Handler f50106d = null;

    /* renamed from: f */
    private static final int f50108f = 512;

    /* renamed from: g */
    private static IntentFilter f50109g;

    /* renamed from: e */
    private static Object f50107e = new Object();

    /* renamed from: h */
    private static boolean f50110h = false;

    /* renamed from: i */
    private static BroadcastReceiver f50111i = new BroadcastReceiver() { // from class: com.umeng.commonsdk.stateless.e.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context != null && intent != null) {
                try {
                    if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        Context unused = C16103e.f50104b = context.getApplicationContext();
                        if (!(C16103e.f50104b == null || (connectivityManager = (ConnectivityManager) C16103e.f50104b.getSystemService("connectivity")) == null)) {
                            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                                C16138j.m23900a("walle", "[stateless] net reveiver disconnected --->>>");
                                boolean unused2 = C16103e.f50110h = false;
                            } else {
                                boolean unused3 = C16103e.f50110h = true;
                                C16138j.m23900a("walle", "[stateless] net reveiver ok --->>>");
                                C16103e.m24068b(273);
                            }
                        }
                    }
                } catch (Throwable th) {
                    C16030ag.m24421a(context, th);
                }
            }
        }
    };

    public C16103e(Context context) {
        synchronized (f50107e) {
            if (context != null) {
                f50104b = context.getApplicationContext();
                if (f50104b != null && f50105c == null) {
                    f50105c = new HandlerThread("SL-NetWorkSender");
                    f50105c.start();
                    if (f50106d == null) {
                        f50106d = new Handler(f50105c.getLooper()) { // from class: com.umeng.commonsdk.stateless.e.2
                            @Override // android.os.Handler
                            public void handleMessage(Message message) {
                                int i = message.what;
                                if (i == 273) {
                                    C16103e.m24065e();
                                } else if (i == 512) {
                                    C16103e.m24064f();
                                }
                            }
                        };
                    }
                    if (C16113b.m24025a(f50104b, "android.permission.ACCESS_NETWORK_STATE")) {
                        C16138j.m23900a("walle", "[stateless] begin register receiver");
                        if (f50109g == null) {
                            f50109g = new IntentFilter();
                            f50109g.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                            if (f50111i != null) {
                                C16138j.m23900a("walle", "[stateless] register receiver ok");
                                f50104b.registerReceiver(f50111i, f50109g);
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m24072a(int i) {
        Handler handler;
        if (f50110h && (handler = f50106d) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            f50106d.sendMessage(obtainMessage);
        }
    }

    /* renamed from: b */
    public static void m24068b(int i) {
        try {
            if (f50110h && f50106d != null && !f50106d.hasMessages(i)) {
                C16138j.m23900a("walle", "[stateless] sendMsgOnce !!!!");
                Message obtainMessage = f50106d.obtainMessage();
                obtainMessage.what = i;
                f50106d.sendMessage(obtainMessage);
            }
        } catch (Throwable th) {
            C16030ag.m24421a(f50104b, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static void m24065e() {
        Context context;
        if (f50110h && (context = f50104b) != null) {
            try {
                File a = C16108g.m24059a(context);
                if (a != null && a.getParentFile() != null && !TextUtils.isEmpty(a.getParentFile().getName())) {
                    C16106f fVar = new C16106f(f50104b);
                    String str = new String(Base64.decode(a.getParentFile().getName(), 0));
                    C16138j.m23900a("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                    byte[] bArr = null;
                    try {
                        bArr = C16108g.m24056a(a.getAbsolutePath());
                    } catch (Exception unused) {
                    }
                    if (fVar.m24062a(bArr, str)) {
                        C16138j.m23900a("walle", "[stateless] Send envelope file success, delete it.");
                        File file = new File(a.getAbsolutePath());
                        if (!file.delete()) {
                            C16138j.m23900a("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                        }
                        m24068b(273);
                        return;
                    }
                    C16138j.m23900a("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                }
            } catch (Throwable th) {
                C16030ag.m24421a(f50104b, th);
            }
        }
    }

    /* renamed from: a */
    public static void m24073a() {
        m24068b(512);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m24064f() {
        if (f50109g != null) {
            BroadcastReceiver broadcastReceiver = f50111i;
            if (broadcastReceiver != null) {
                Context context = f50104b;
                if (context != null) {
                    context.unregisterReceiver(broadcastReceiver);
                }
                f50111i = null;
            }
            f50109g = null;
        }
        HandlerThread handlerThread = f50105c;
        if (handlerThread != null) {
            handlerThread.quit();
            if (f50105c != null) {
                f50105c = null;
            }
            if (f50106d != null) {
                f50106d = null;
            }
        }
    }
}
