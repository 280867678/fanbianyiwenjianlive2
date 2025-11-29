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
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C7020a;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.vchannel.C7144a;
import java.io.File;
import java.util.LinkedList;

/* renamed from: com.umeng.commonsdk.stateless.b */
/* loaded from: classes2.dex */
public class C7050b {

    /* renamed from: a */
    public static final int f28692a = 273;

    /* renamed from: b */
    private static Context f28693b = null;

    /* renamed from: c */
    private static HandlerThread f28694c = null;

    /* renamed from: d */
    private static Handler f28695d = null;

    /* renamed from: f */
    private static final int f28697f = 274;

    /* renamed from: g */
    private static final int f28698g = 275;

    /* renamed from: h */
    private static final int f28699h = 512;

    /* renamed from: i */
    private static FileObserverC7053a f28700i = null;

    /* renamed from: j */
    private static IntentFilter f28701j = null;

    /* renamed from: k */
    private static boolean f28702k = false;

    /* renamed from: e */
    private static Object f28696e = new Object();

    /* renamed from: l */
    private static LinkedList<String> f28703l = new LinkedList<>();

    /* renamed from: m */
    private static BroadcastReceiver f28704m = new BroadcastReceiver() { // from class: com.umeng.commonsdk.stateless.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context == null || intent == null) {
                return;
            }
            try {
                if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    Context unused = C7050b.f28693b = context.getApplicationContext();
                    if (C7050b.f28693b != null && (connectivityManager = (ConnectivityManager) C7050b.f28693b.getSystemService("connectivity")) != null) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
                            boolean unused2 = C7050b.f28702k = false;
                        } else {
                            boolean unused3 = C7050b.f28702k = true;
                            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
                            C7050b.m3360b(C7050b.f28697f);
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
    /* loaded from: classes2.dex */
    public static class FileObserverC7053a extends FileObserver {
        public FileObserverC7053a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) != 8) {
                return;
            }
            UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C7050b.m3364a((int) C7050b.f28697f);
        }
    }

    public C7050b(Context context) {
        synchronized (f28696e) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    f28693b = applicationContext;
                    if (applicationContext != null && f28694c == null) {
                        HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                        f28694c = handlerThread;
                        handlerThread.start();
                        if (f28700i == null) {
                            String str = f28693b.getFilesDir() + File.separator + C7049a.f28686f;
                            File file = new File(str);
                            if (!file.exists()) {
                                UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                file.mkdir();
                            }
                            FileObserverC7053a fileObserverC7053a = new FileObserverC7053a(str);
                            f28700i = fileObserverC7053a;
                            fileObserverC7053a.startWatching();
                            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                        }
                        if (f28695d == null) {
                            f28695d = new Handler(f28694c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.2
                                @Override // android.os.Handler
                                public void handleMessage(Message message) {
                                    int i = message.what;
                                    if (i != 512) {
                                        switch (i) {
                                            case 273:
                                                C7050b.m3349m();
                                                return;
                                            case C7050b.f28697f /* 274 */:
                                                C7050b.m3347o();
                                                return;
                                            case C7050b.f28698g /* 275 */:
                                                C7050b.m3345q();
                                                break;
                                            default:
                                                return;
                                        }
                                    }
                                    C7050b.m3344r();
                                }
                            };
                        }
                        if (DeviceConfig.checkPermission(f28693b, "android.permission.ACCESS_NETWORK_STATE")) {
                            ULog.m3254i("walle", "[stateless] begin register receiver");
                            if (f28701j == null) {
                                IntentFilter intentFilter = new IntentFilter();
                                f28701j = intentFilter;
                                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                                if (f28704m != null) {
                                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：注册网络状态监听器。");
                                    f28693b.registerReceiver(f28704m, f28701j);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3364a(int i) {
        Handler handler;
        if (!f28702k || (handler = f28695d) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        f28695d.sendMessage(obtainMessage);
    }

    /* renamed from: a */
    public static boolean m3365a() {
        synchronized (f28696e) {
            return f28700i != null;
        }
    }

    /* renamed from: b */
    public static void m3361b() {
        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        m3360b(f28697f);
    }

    /* renamed from: b */
    public static void m3360b(int i) {
        Handler handler;
        try {
            if (!f28702k || (handler = f28695d) == null || handler.hasMessages(i)) {
                return;
            }
            Message obtainMessage = f28695d.obtainMessage();
            obtainMessage.what = i;
            f28695d.sendMessage(obtainMessage);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f28693b, th);
        }
    }

    /* renamed from: c */
    public static void m3359c() {
        m3360b(f28698g);
    }

    /* renamed from: d */
    public static void m3358d() {
        m3360b(512);
    }

    /* renamed from: j */
    private static void m3352j() {
        File[] m3325c = C7055d.m3325c(f28693b);
        if (m3325c != null) {
            if (f28703l.size() > 0) {
                f28703l.clear();
            }
            for (File file : m3325c) {
                f28703l.add(file.getAbsolutePath());
            }
        }
    }

    /* renamed from: k */
    private static String m3351k() {
        String str = null;
        try {
            String peek = f28703l.peek();
            if (peek == null) {
                return peek;
            }
            try {
                f28703l.removeFirst();
                return peek;
            } catch (Throwable unused) {
                str = peek;
                return str;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private static void m3350l() {
        String pollFirst;
        if (f28703l.size() <= 0) {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            pollFirst = Build.VERSION.SDK_INT >= 9 ? f28703l.pollFirst() : m3351k();
            if (!TextUtils.isEmpty(pollFirst)) {
                File file = new File(pollFirst);
                if (!file.exists()) {
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                    continue;
                } else {
                    C7054c c7054c = new C7054c(f28693b);
                    byte[] bArr = null;
                    try {
                        bArr = C7055d.m3332a(pollFirst);
                    } catch (Exception unused) {
                    }
                    String name = file.getName();
                    String substring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : C6817am.f26897aG;
                    String m3322d = C7055d.m3322d(name);
                    String str = C7049a.f28690j;
                    String m3324c = C7055d.m3324c(m3322d);
                    if (C7144a.f29018c.equalsIgnoreCase(m3324c)) {
                        str = C7144a.f29016a;
                    }
                    if (c7054c.m3342a(bArr, m3324c, str, substring) && !file.delete()) {
                        file.delete();
                        continue;
                    }
                }
            }
        } while (pollFirst != null);
        f28703l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static void m3349m() {
        File m3338a;
        File file;
        if (!f28702k || f28693b == null) {
            return;
        }
        do {
            try {
                m3338a = C7055d.m3338a(f28693b);
                if (m3338a != null && m3338a.getParentFile() != null && !TextUtils.isEmpty(m3338a.getParentFile().getName())) {
                    C7054c c7054c = new C7054c(f28693b);
                    String str = new String(Base64.decode(m3338a.getParentFile().getName(), 0));
                    if (!C7020a.f28595a.equalsIgnoreCase(str) && !C7020a.f28596b.equalsIgnoreCase(str) && !C7020a.f28589D.equalsIgnoreCase(str)) {
                        ULog.m3254i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        byte[] bArr = null;
                        try {
                            bArr = C7055d.m3332a(m3338a.getAbsolutePath());
                        } catch (Exception unused) {
                        }
                        String str2 = "";
                        if (C7144a.f29018c.equalsIgnoreCase(str)) {
                            str2 = C7144a.f29016a;
                        }
                        String str3 = C6817am.f26897aG;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str3 = C6817am.f26892aB;
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str3 = C6817am.f26940ax;
                        }
                        if (!c7054c.m3342a(bArr, str, str2, str3)) {
                            ULog.m3254i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.m3254i("walle", "[stateless] Send envelope file success, delete it.");
                        file = new File(m3338a.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.m3254i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                            continue;
                        } else {
                            continue;
                        }
                    }
                    file = new File(m3338a.getAbsolutePath());
                    file.delete();
                    continue;
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f28693b, th);
            }
        } while (m3338a != null);
        m3348n();
    }

    /* renamed from: n */
    private static void m3348n() {
        try {
            File file = new File(f28693b.getFilesDir() + File.separator + C7049a.f28685e);
            if (!file.exists() || !file.isDirectory()) {
                return;
            }
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
            C7055d.m3333a(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static void m3347o() {
        if (!f28702k || f28693b == null) {
            return;
        }
        m3352j();
        m3350l();
        m3359c();
    }

    /* renamed from: p */
    private static void m3346p() {
        try {
            File file = new File(f28693b.getFilesDir() + File.separator + C7049a.f28685e);
            if (!file.exists() || !file.isDirectory()) {
                return;
            }
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
            m3360b(273);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m3345q() {
        m3346p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m3344r() {
    }
}
