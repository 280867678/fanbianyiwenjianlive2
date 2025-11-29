package com.umeng.commonsdk.stateless;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C6678a;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.vchannel.C6802a;
import java.io.File;
import java.util.LinkedList;

/* renamed from: com.umeng.commonsdk.stateless.b */
/* loaded from: classes.dex */
public class C6708b {

    /* renamed from: a */
    public static final int f27934a = 273;

    /* renamed from: b */
    private static Context f27935b = null;

    /* renamed from: c */
    private static HandlerThread f27936c = null;

    /* renamed from: d */
    private static Handler f27937d = null;

    /* renamed from: f */
    private static final int f27939f = 274;

    /* renamed from: g */
    private static final int f27940g = 275;

    /* renamed from: h */
    private static final int f27941h = 512;

    /* renamed from: i */
    private static FileObserverC6711a f27942i = null;

    /* renamed from: j */
    private static IntentFilter f27943j = null;

    /* renamed from: k */
    private static boolean f27944k = false;

    /* renamed from: e */
    private static Object f27938e = new Object();

    /* renamed from: l */
    private static LinkedList<String> f27945l = new LinkedList<>();

    /* renamed from: m */
    private static BroadcastReceiver f27946m = new BroadcastReceiver() { // from class: com.umeng.commonsdk.stateless.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context == null || intent == null) {
                return;
            }
            try {
                if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    Context unused = C6708b.f27935b = context.getApplicationContext();
                    if (C6708b.f27935b != null && (connectivityManager = (ConnectivityManager) C6708b.f27935b.getSystemService("connectivity")) != null) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
                            boolean unused2 = C6708b.f27944k = false;
                        } else {
                            boolean unused3 = C6708b.f27944k = true;
                            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
                            C6708b.m3231b(C6708b.f27939f);
                        }
                    }
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(context, th);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.umeng.commonsdk.stateless.b$a */
    /* loaded from: classes.dex */
    public static class FileObserverC6711a extends FileObserver {
        public FileObserverC6711a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) != 8) {
                return;
            }
            UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C6708b.m3235a((int) C6708b.f27939f);
        }
    }

    public C6708b(Context context) {
        synchronized (f27938e) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    f27935b = applicationContext;
                    if (applicationContext != null && f27936c == null) {
                        HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                        f27936c = handlerThread;
                        handlerThread.start();
                        if (f27942i == null) {
                            String str = f27935b.getFilesDir() + File.separator + C6707a.f27928f;
                            File file = new File(str);
                            if (!file.exists()) {
                                UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                file.mkdir();
                            }
                            FileObserverC6711a fileObserverC6711a = new FileObserverC6711a(str);
                            f27942i = fileObserverC6711a;
                            fileObserverC6711a.startWatching();
                            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                        }
                        if (f27937d == null) {
                            f27937d = new Handler(f27936c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.2
                                @Override // android.os.Handler
                                public void handleMessage(Message message) {
                                    int i = message.what;
                                    if (i != 512) {
                                        switch (i) {
                                            case 273:
                                                C6708b.m3220m();
                                                return;
                                            case C6708b.f27939f /* 274 */:
                                                C6708b.m3218o();
                                                return;
                                            case C6708b.f27940g /* 275 */:
                                                C6708b.m3216q();
                                                break;
                                            default:
                                                return;
                                        }
                                    }
                                    C6708b.m3215r();
                                }
                            };
                        }
                        if (DeviceConfig.checkPermission(f27935b, "android.permission.ACCESS_NETWORK_STATE")) {
                            ULog.m3125i("walle", "[stateless] begin register receiver");
                            if (f27943j == null) {
                                IntentFilter intentFilter = new IntentFilter();
                                f27943j = intentFilter;
                                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                                if (f27946m != null) {
                                    UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：注册网络状态监听器。");
                                    f27935b.registerReceiver(f27946m, f27943j);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3235a(int i) {
        Handler handler;
        if (!f27944k || (handler = f27937d) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        f27937d.sendMessage(obtainMessage);
    }

    /* renamed from: a */
    public static boolean m3236a() {
        synchronized (f27938e) {
            return f27942i != null;
        }
    }

    /* renamed from: b */
    public static void m3232b() {
        UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        m3231b(f27939f);
    }

    /* renamed from: b */
    public static void m3231b(int i) {
        Handler handler;
        try {
            if (!f27944k || (handler = f27937d) == null || handler.hasMessages(i)) {
                return;
            }
            Message obtainMessage = f27937d.obtainMessage();
            obtainMessage.what = i;
            f27937d.sendMessage(obtainMessage);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f27935b, th);
        }
    }

    /* renamed from: c */
    public static void m3230c() {
        m3231b(f27940g);
    }

    /* renamed from: d */
    public static void m3229d() {
        m3231b(512);
    }

    /* renamed from: j */
    private static void m3223j() {
        File[] m3196c = C6713d.m3196c(f27935b);
        if (m3196c != null) {
            if (f27945l.size() > 0) {
                f27945l.clear();
            }
            for (File file : m3196c) {
                f27945l.add(file.getAbsolutePath());
            }
        }
    }

    /* renamed from: k */
    private static String m3222k() {
        String str = null;
        try {
            String peek = f27945l.peek();
            if (peek == null) {
                return peek;
            }
            try {
                f27945l.removeFirst();
                return peek;
            } catch (Throwable unused) {
                str = peek;
                return str;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private static void m3221l() {
        String pollFirst;
        if (f27945l.size() <= 0) {
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            pollFirst = Build.VERSION.SDK_INT >= 9 ? f27945l.pollFirst() : m3222k();
            if (!TextUtils.isEmpty(pollFirst)) {
                File file = new File(pollFirst);
                if (!file.exists()) {
                    UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                    continue;
                } else {
                    C6712c c6712c = new C6712c(f27935b);
                    byte[] bArr = null;
                    try {
                        bArr = C6713d.m3203a(pollFirst);
                    } catch (Exception unused) {
                    }
                    String name = file.getName();
                    String substring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : C6475am.f26139aG;
                    String m3193d = C6713d.m3193d(name);
                    String str = C6707a.f27932j;
                    String m3195c = C6713d.m3195c(m3193d);
                    if (C6802a.f28260c.equalsIgnoreCase(m3195c)) {
                        str = C6802a.f28258a;
                    }
                    if (c6712c.m3213a(bArr, m3195c, str, substring) && !file.delete()) {
                        file.delete();
                        continue;
                    }
                }
            }
        } while (pollFirst != null);
        f27945l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static void m3220m() {
        File m3209a;
        File file;
        if (!f27944k || f27935b == null) {
            return;
        }
        do {
            try {
                m3209a = C6713d.m3209a(f27935b);
                if (m3209a != null && m3209a.getParentFile() != null && !TextUtils.isEmpty(m3209a.getParentFile().getName())) {
                    C6712c c6712c = new C6712c(f27935b);
                    String str = new String(Base64.decode(m3209a.getParentFile().getName(), 0));
                    if (!C6678a.f27837a.equalsIgnoreCase(str) && !C6678a.f27838b.equalsIgnoreCase(str) && !C6678a.f27831D.equalsIgnoreCase(str)) {
                        ULog.m3125i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        byte[] bArr = null;
                        try {
                            bArr = C6713d.m3203a(m3209a.getAbsolutePath());
                        } catch (Exception unused) {
                        }
                        String str2 = "";
                        if (C6802a.f28260c.equalsIgnoreCase(str)) {
                            str2 = C6802a.f28258a;
                        }
                        String str3 = C6475am.f26139aG;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str3 = C6475am.f26134aB;
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str3 = C6475am.f26182ax;
                        }
                        if (!c6712c.m3213a(bArr, str, str2, str3)) {
                            ULog.m3125i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.m3125i("walle", "[stateless] Send envelope file success, delete it.");
                        file = new File(m3209a.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.m3125i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                            continue;
                        } else {
                            continue;
                        }
                    }
                    file = new File(m3209a.getAbsolutePath());
                    file.delete();
                    continue;
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f27935b, th);
            }
        } while (m3209a != null);
        m3219n();
    }

    /* renamed from: n */
    private static void m3219n() {
        try {
            File file = new File(f27935b.getFilesDir() + File.separator + C6707a.f27927e);
            if (!file.exists() || !file.isDirectory()) {
                return;
            }
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
            C6713d.m3204a(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static void m3218o() {
        if (!f27944k || f27935b == null) {
            return;
        }
        m3223j();
        m3221l();
        m3230c();
    }

    /* renamed from: p */
    private static void m3217p() {
        try {
            File file = new File(f27935b.getFilesDir() + File.separator + C6707a.f27927e);
            if (!file.exists() || !file.isDirectory()) {
                return;
            }
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
            m3231b(273);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m3216q() {
        m3217p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m3215r() {
    }
}
