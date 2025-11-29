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
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.vchannel.C6775a;
import java.io.File;
import java.util.LinkedList;

/* renamed from: com.umeng.commonsdk.stateless.b */
/* loaded from: classes.dex */
public class C6681b {

    /* renamed from: a */
    public static final int f25085a = 273;

    /* renamed from: b */
    private static Context f25086b = null;

    /* renamed from: c */
    private static HandlerThread f25087c = null;

    /* renamed from: d */
    private static Handler f25088d = null;

    /* renamed from: f */
    private static final int f25090f = 274;

    /* renamed from: g */
    private static final int f25091g = 275;

    /* renamed from: h */
    private static final int f25092h = 512;

    /* renamed from: i */
    private static FileObserverC6684a f25093i = null;

    /* renamed from: j */
    private static IntentFilter f25094j = null;

    /* renamed from: k */
    private static boolean f25095k = false;

    /* renamed from: e */
    private static Object f25089e = new Object();

    /* renamed from: l */
    private static LinkedList<String> f25096l = new LinkedList<>();

    /* renamed from: m */
    private static BroadcastReceiver f25097m = new BroadcastReceiver() { // from class: com.umeng.commonsdk.stateless.b.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ConnectivityManager connectivityManager;
            if (context == null || intent == null) {
                return;
            }
            try {
                if (intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    Context unused = C6681b.f25086b = context.getApplicationContext();
                    if (C6681b.f25086b != null && (connectivityManager = (ConnectivityManager) C6681b.f25086b.getSystemService("connectivity")) != null) {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>网络断连： 2号数据仓");
                            boolean unused2 = C6681b.f25095k = false;
                        } else {
                            boolean unused3 = C6681b.f25095k = true;
                            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>网络可用： 触发2号数据仓信封消费动作。");
                            C6681b.m29035b(C6681b.f25090f);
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
    public static class FileObserverC6684a extends FileObserver {
        public FileObserverC6684a(String str) {
            super(str);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i, String str) {
            if ((i & 8) != 8) {
                return;
            }
            UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> envelope file created >>> " + str);
            C6681b.m29031a((int) C6681b.f25090f);
        }
    }

    public C6681b(Context context) {
        synchronized (f25089e) {
            if (context != null) {
                try {
                    Context applicationContext = context.getApplicationContext();
                    f25086b = applicationContext;
                    if (applicationContext != null && f25087c == null) {
                        HandlerThread handlerThread = new HandlerThread("SL-NetWorkSender");
                        f25087c = handlerThread;
                        handlerThread.start();
                        if (f25093i == null) {
                            String str = f25086b.getFilesDir() + File.separator + C6680a.f25079f;
                            File file = new File(str);
                            if (!file.exists()) {
                                UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓目录不存在，创建之。");
                                file.mkdir();
                            }
                            FileObserverC6684a fileObserverC6684a = new FileObserverC6684a(str);
                            f25093i = fileObserverC6684a;
                            fileObserverC6684a.startWatching();
                            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓File Monitor启动.");
                        }
                        if (f25088d == null) {
                            f25088d = new Handler(f25087c.getLooper()) { // from class: com.umeng.commonsdk.stateless.b.2
                                @Override // android.os.Handler
                                public void handleMessage(Message message) {
                                    int i = message.what;
                                    if (i != 512) {
                                        switch (i) {
                                            case 273:
                                                C6681b.m29046m();
                                                return;
                                            case C6681b.f25090f /* 274 */:
                                                C6681b.m29048o();
                                                return;
                                            case C6681b.f25091g /* 275 */:
                                                C6681b.m29050q();
                                                break;
                                            default:
                                                return;
                                        }
                                    }
                                    C6681b.m29051r();
                                }
                            };
                        }
                        if (DeviceConfig.checkPermission(f25086b, "android.permission.ACCESS_NETWORK_STATE")) {
                            ULog.m29141i("walle", "[stateless] begin register receiver");
                            if (f25094j == null) {
                                IntentFilter intentFilter = new IntentFilter();
                                f25094j = intentFilter;
                                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                                if (f25097m != null) {
                                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：注册网络状态监听器。");
                                    f25086b.registerReceiver(f25097m, f25094j);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m29031a(int i) {
        Handler handler;
        if (!f25095k || (handler = f25088d) == null) {
            return;
        }
        Message obtainMessage = handler.obtainMessage();
        obtainMessage.what = i;
        f25088d.sendMessage(obtainMessage);
    }

    /* renamed from: a */
    public static boolean m29032a() {
        synchronized (f25089e) {
            return f25093i != null;
        }
    }

    /* renamed from: b */
    public static void m29034b() {
        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>信封构建成功： 触发2号数据仓信封消费动作。");
        m29035b(f25090f);
    }

    /* renamed from: b */
    public static void m29035b(int i) {
        Handler handler;
        try {
            if (!f25095k || (handler = f25088d) == null || handler.hasMessages(i)) {
                return;
            }
            Message obtainMessage = f25088d.obtainMessage();
            obtainMessage.what = i;
            f25088d.sendMessage(obtainMessage);
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f25086b, th);
        }
    }

    /* renamed from: c */
    public static void m29036c() {
        m29035b(f25091g);
    }

    /* renamed from: d */
    public static void m29037d() {
        m29035b(512);
    }

    /* renamed from: j */
    private static void m29043j() {
        File[] m29072c = C6686d.m29072c(f25086b);
        if (m29072c != null) {
            if (f25096l.size() > 0) {
                f25096l.clear();
            }
            for (File file : m29072c) {
                f25096l.add(file.getAbsolutePath());
            }
        }
    }

    /* renamed from: k */
    private static String m29044k() {
        String str = null;
        try {
            String peek = f25096l.peek();
            if (peek == null) {
                return peek;
            }
            try {
                f25096l.removeFirst();
                return peek;
            } catch (Throwable unused) {
                str = peek;
                return str;
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: l */
    private static void m29045l() {
        String pollFirst;
        if (f25096l.size() <= 0) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> todoList无内容，无需处理。");
            return;
        }
        do {
            pollFirst = Build.VERSION.SDK_INT >= 9 ? f25096l.pollFirst() : m29044k();
            if (!TextUtils.isEmpty(pollFirst)) {
                File file = new File(pollFirst);
                if (!file.exists()) {
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 信封文件不存在，处理下一个文件。");
                    continue;
                } else {
                    C6685c c6685c = new C6685c(f25086b);
                    byte[] bArr = null;
                    try {
                        bArr = C6686d.m29063a(pollFirst);
                    } catch (Exception unused) {
                    }
                    String name = file.getName();
                    String substring = !TextUtils.isEmpty(name) ? name.substring(0, 1) : C6448am.f23978aG;
                    String m29073d = C6686d.m29073d(name);
                    String str = C6680a.f25083j;
                    String m29070c = C6686d.m29070c(m29073d);
                    if (C6775a.f25411c.equalsIgnoreCase(m29070c)) {
                        str = C6775a.f25409a;
                    }
                    if (c6685c.mo23975a(bArr, m29070c, str, substring) && !file.delete()) {
                        file.delete();
                        continue;
                    }
                }
            }
        } while (pollFirst != null);
        f25096l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static void m29046m() {
        File m29057a;
        File file;
        if (!f25095k || f25086b == null) {
            return;
        }
        do {
            try {
                m29057a = C6686d.m29057a(f25086b);
                if (m29057a != null && m29057a.getParentFile() != null && !TextUtils.isEmpty(m29057a.getParentFile().getName())) {
                    C6685c c6685c = new C6685c(f25086b);
                    String str = new String(Base64.decode(m29057a.getParentFile().getName(), 0));
                    if (!C6651a.f24988a.equalsIgnoreCase(str) && !C6651a.f24989b.equalsIgnoreCase(str) && !C6651a.f24982D.equalsIgnoreCase(str)) {
                        ULog.m29141i("walle", "[stateless] handleProcessNext, pathUrl is " + str);
                        byte[] bArr = null;
                        try {
                            bArr = C6686d.m29063a(m29057a.getAbsolutePath());
                        } catch (Exception unused) {
                        }
                        String str2 = "";
                        if (C6775a.f25411c.equalsIgnoreCase(str)) {
                            str2 = C6775a.f25409a;
                        }
                        String str3 = C6448am.f23978aG;
                        if (UMServerURL.PATH_SHARE.equalsIgnoreCase(str)) {
                            str3 = C6448am.f23973aB;
                        }
                        if (UMServerURL.PATH_PUSH_LAUNCH.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_REGIST.equalsIgnoreCase(str) || UMServerURL.PATH_PUSH_LOG.equalsIgnoreCase(str)) {
                            str3 = C6448am.f24021ax;
                        }
                        if (!c6685c.mo23975a(bArr, str, str2, str3)) {
                            ULog.m29141i("walle", "[stateless] Send envelope file failed, abandon and wait next trigger!");
                            return;
                        }
                        ULog.m29141i("walle", "[stateless] Send envelope file success, delete it.");
                        file = new File(m29057a.getAbsolutePath());
                        if (!file.delete()) {
                            ULog.m29141i("walle", "[stateless] Failed to delete already processed file. We try again after delete failed.");
                            file.delete();
                            continue;
                        } else {
                            continue;
                        }
                    }
                    file = new File(m29057a.getAbsolutePath());
                    file.delete();
                    continue;
                }
            } catch (Throwable th) {
                UMCrashManager.reportCrash(f25086b, th);
            }
        } while (m29057a != null);
        m29047n();
    }

    /* renamed from: n */
    private static void m29047n() {
        try {
            File file = new File(f25086b.getFilesDir() + File.separator + C6680a.f25078e);
            if (!file.exists() || !file.isDirectory()) {
                return;
            }
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 2号数据仓：删除stateless目录。");
            C6686d.m29062a(file);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static void m29048o() {
        if (!f25095k || f25086b == null) {
            return;
        }
        m29043j();
        m29045l();
        m29036c();
    }

    /* renamed from: p */
    private static void m29049p() {
        try {
            File file = new File(f25086b.getFilesDir() + File.separator + C6680a.f25078e);
            if (!file.exists() || !file.isDirectory()) {
                return;
            }
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>>2号数据仓：检测到stateless目录。");
            m29035b(273);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m29050q() {
        m29049p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static void m29051r() {
    }
}
