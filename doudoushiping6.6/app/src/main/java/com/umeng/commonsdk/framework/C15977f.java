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
import com.umeng.commonsdk.internal.C15987c;
import com.umeng.commonsdk.internal.C15988d;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.C16182f;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p409c.C16166b;
import com.umeng.commonsdk.statistics.p410d.C16180c;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.commonsdk.framework.f */
/* loaded from: classes3.dex */
public class C15977f {

    /* renamed from: a */
    private static HandlerThread f49591a = null;

    /* renamed from: b */
    private static Handler f49592b = null;

    /* renamed from: c */
    private static Handler f49593c = null;

    /* renamed from: d */
    private static final int f49594d = 273;

    /* renamed from: e */
    private static final int f49595e = 512;

    /* renamed from: f */
    private static final int f49596f = 769;

    /* renamed from: g */
    private static FileObserverC15982a f49597g;

    /* renamed from: h */
    private static ConnectivityManager f49598h;

    /* renamed from: i */
    private static NetworkInfo f49599i;

    /* renamed from: j */
    private static IntentFilter f49600j;

    /* renamed from: k */
    private static C16166b f49601k;

    /* renamed from: l */
    private static C16180c f49602l;

    /* renamed from: m */
    private static boolean f49603m;

    /* renamed from: n */
    private static BroadcastReceiver f49604n = new BroadcastReceiver() { // from class: com.umeng.commonsdk.framework.f.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            new Thread(new Runnable() { // from class: com.umeng.commonsdk.framework.f.1.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (context != null) {
                            C15971b.m24681a(context, C15987c.f49626j, C15988d.m24619a(context).m24620a(), null);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }).start();
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                Context a = C15976e.m24655a();
                ConnectivityManager unused = C15977f.f49598h = (ConnectivityManager) a.getSystemService("connectivity");
                try {
                    NetworkInfo unused2 = C15977f.f49599i = C15977f.f49598h.getActiveNetworkInfo();
                    if (C15977f.f49599i == null || !C15977f.f49599i.isAvailable()) {
                        C16138j.m23891c("--->>> network disconnected.");
                        boolean unused3 = C15977f.f49603m = false;
                    } else {
                        C16138j.m23891c("--->>> network isAvailable, check if there are any files to send.");
                        boolean unused4 = C15977f.f49603m = true;
                        C15977f.m24640c(273);
                        if (C15977f.f49599i.getType() == 1) {
                            C16138j.m23891c("--->>> wifi connection available, send uop packet now.");
                            new Thread(new Runnable() { // from class: com.umeng.commonsdk.framework.f.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Class<?> cls = Class.forName("com.umeng.commonsdk.internal.oplus.UMUdpSenderAgent");
                                        if (cls != null) {
                                            cls.getMethod("DoSendUdpGroupMsg", Context.class).invoke(cls, context);
                                        }
                                    } catch (Throwable unused5) {
                                    }
                                }
                            }).start();
                        }
                    }
                } catch (Throwable th) {
                    C16030ag.m24421a(a, th);
                }
            }
        }
    };

    public C15977f(Context context, Handler handler) {
        f49593c = handler;
        try {
            if (f49591a == null) {
                f49591a = new HandlerThread("NetWorkSender");
                f49591a.start();
                if (f49597g == null) {
                    f49597g = new FileObserverC15982a(C15973d.m24660h(context));
                    f49597g.startWatching();
                    C16138j.m23897b("--->>> FileMonitor has already started!");
                }
                Context a = C15976e.m24655a();
                if (C16113b.m24025a(a, "android.permission.ACCESS_NETWORK_STATE") && f49600j == null) {
                    f49600j = new IntentFilter();
                    f49600j.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    if (f49604n != null) {
                        a.registerReceiver(f49604n, f49600j);
                    }
                }
                if (f49601k == null) {
                    f49601k = C16166b.m23794a(context);
                    f49602l = C16180c.m23746a(context, f49601k);
                }
                if (f49592b == null) {
                    f49592b = new Handler(f49591a.getLooper()) { // from class: com.umeng.commonsdk.framework.f.2
                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            int i = message.what;
                            if (i == 273) {
                                C16138j.m23897b("--->>> handleMessage: recv MSG_PROCESS_NEXT msg.");
                                C15977f.m24633j();
                            } else if (i == 512) {
                                C15977f.m24634i();
                            }
                        }
                    };
                }
            }
        } catch (Throwable th) {
            C16030ag.m24421a(context, th);
        }
    }

    /* renamed from: h */
    private static void m24635h() {
        if (f49591a != null) {
            f49591a = null;
        }
        if (f49592b != null) {
            f49592b = null;
        }
        if (f49593c != null) {
            f49593c = null;
        }
        if (f49602l != null) {
            f49602l = null;
        }
        if (f49601k != null) {
            f49601k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static void m24634i() {
        FileObserverC15982a aVar = f49597g;
        if (aVar != null) {
            aVar.stopWatching();
            f49597g = null;
        }
        if (f49600j != null) {
            if (f49604n != null) {
                C15976e.m24655a().unregisterReceiver(f49604n);
                f49604n = null;
            }
            f49600j = null;
        }
        C16138j.m23897b("--->>> handleQuit: Quit sender thread.");
        HandlerThread handlerThread = f49591a;
        if (handlerThread != null) {
            handlerThread.quit();
            m24635h();
        }
    }

    /* renamed from: a */
    public static void m24650a() {
        m24640c(512);
    }

    /* renamed from: b */
    private static void m24642b(int i) {
        Handler handler;
        if (f49603m && (handler = f49592b) != null && !handler.hasMessages(i)) {
            Message obtainMessage = f49592b.obtainMessage();
            obtainMessage.what = i;
            f49592b.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m24640c(int i) {
        Handler handler;
        if (f49603m && (handler = f49592b) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            f49592b.sendMessage(obtainMessage);
        }
    }

    /* renamed from: a */
    private static void m24647a(int i, long j) {
        Handler handler;
        if (f49603m && (handler = f49592b) != null) {
            Message obtainMessage = handler.obtainMessage();
            obtainMessage.what = i;
            f49592b.sendMessageDelayed(obtainMessage, j);
        }
    }

    /* renamed from: b */
    public static void m24643b() {
        m24642b(273);
    }

    /* renamed from: a */
    private static void m24648a(int i, int i2) {
        Handler handler;
        if (f49603m && (handler = f49593c) != null) {
            handler.removeMessages(i);
            Message obtainMessage = f49593c.obtainMessage();
            obtainMessage.what = i;
            f49593c.sendMessageDelayed(obtainMessage, i2);
        }
    }

    /* renamed from: c */
    public static void m24641c() {
        m24648a((int) f49596f, 3000);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.commonsdk.framework.f$a */
    /* loaded from: classes3.dex */
    public static class FileObserverC15982a extends FileObserver {
        public FileObserverC15982a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) == 8) {
                C16138j.m23897b("--->>> envelope file created >>> " + str);
                C15977f.m24640c(273);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static void m24633j() {
        C16138j.m23897b("--->>> handleProcessNext: Enter...");
        if (f49603m) {
            Context a = C15976e.m24655a();
            try {
                if (C15973d.m24666c(a) > 0) {
                    C16138j.m23897b("--->>> The envelope file exists.");
                    if (C15973d.m24666c(a) > 100) {
                        C16138j.m23897b("--->>> Number of envelope files is greater than 100, remove old files first.");
                        C15973d.m24664d(a);
                    }
                    File e = C15973d.m24663e(a);
                    if (e != null) {
                        String path = e.getPath();
                        C16138j.m23897b("--->>> Ready to send envelope file [" + path + "].");
                        C16182f fVar = new C16182f(a);
                        if (f49602l != null && f49602l.m23745b()) {
                            f49602l.m23744c();
                            long d = f49602l.m23743d();
                            if (d > 0) {
                                C16138j.m23891c("start lacency policy, wait [" + d + "] milliseconds .");
                                Thread.sleep(d * 1000);
                            }
                        }
                        if (fVar.m23731a(e)) {
                            C16138j.m23897b("--->>> Send envelope file success, delete it.");
                            if (!C15973d.m24670a(e)) {
                                C16138j.m23897b("--->>> Failed to delete already processed file. We try again after delete failed.");
                                C15973d.m24670a(e);
                            }
                            m24640c(273);
                            return;
                        }
                        C16138j.m23897b("--->>> Send envelope file failed, abandon and wait next trigger!");
                        return;
                    }
                }
                C16138j.m23897b("--->>> The envelope file not exists, start auto process for module cache data.");
                m24641c();
            } catch (Throwable th) {
                C16030ag.m24421a(a, th);
            }
        }
    }
}
