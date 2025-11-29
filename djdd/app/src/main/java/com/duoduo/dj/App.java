package com.duoduo.dj;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Process;
import android.support.multidex.MultiDexApplication;
import android.util.Log;
import com.duoduo.dynamicdex.DuoMobAdUtils;
import com.duoduo.dynamicdex.DuoMobApp;
import com.duoduo.service.DDService;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.h;
import com.duoduo.util.i;
import com.duoduo.util.o0;
import com.duoduo.util.p;
import com.duoduo.util.w0.m;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.tencent.bugly.crashreport.CrashReport;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import d.e.b.g.f;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.List;

/* loaded from: classes.dex */
public class App extends MultiDexApplication {
    public static final String APP_ID = "2882303761517289436";
    public static final String APP_KEY = "5781728926436";
    public static final String TAG = "DJDuoduoApp";

    /* renamed from: a  reason: collision with root package name */
    private static App f3800a;

    /* renamed from: b  reason: collision with root package name */
    private static Handler f3801b = new Handler();

    /* renamed from: c  reason: collision with root package name */
    private static long f3802c = Thread.currentThread().getId();

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f3803d = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements IPushActionListener {
        a() {
        }

        /* renamed from: ًًًٌٌٍٍٍٍَََْْْْٕٕٖٟٕٖٜٟٖٗٔٝٛٚٝ٘ٗٓٛٓٗٛٔٗ  reason: not valid java name and contains not printable characters */
        private static int m2665(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-659287656);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍَُُّّْْٟٕٜٖٟٟٖٕٖٜٕٞٝٚ٘ٛٗٓٛٙٔٚٔٝٚ٘  reason: not valid java name and contains not printable characters */
        private static String m2666(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9104));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41857));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55077));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void onStateChanged(int i2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends com.heytap.mcssdk.h.b {
        b() {
        }

        /* renamed from: ٌٌٌٌٍٍَََََُُُِّْٜٟٟٟٕٜٖٖٕٛٞٚٓٝٙٓٓٓ٘ٚٔٞٞ  reason: not valid java name and contains not printable characters */
        private static int m2667(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-823629809);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍٍٍََُِِْْْٟٜٕٟٜٖٗٓٚٝٚ٘ٞٝٗٛٝٛٓٞ٘ٓٔ  reason: not valid java name and contains not printable characters */
        private static String m2668(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39900));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 12746));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58046));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.heytap.mcssdk.h.b, com.heytap.mcssdk.h.c
        public void b(int i2, String str) {
            super.b(i2, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements d.l.a.a.a.a {
        c() {
        }

        /* renamed from: ٌٍٍٍٍَُُُِّّْْْٟٟٜٟٜٕٟٜ٘ٔٚٝٓٗٚٝٝ٘٘ٙٔٚٔٓٚ  reason: not valid java name and contains not printable characters */
        private static String m2669(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60161));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47721));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34627));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍَََُُِِّّٖٕٕٟٖٙٛٗٗٚ٘ٓ٘ٝٞٞٙٝ٘٘ٓٝٓٛٗٗ  reason: not valid java name and contains not printable characters */
        private static int m2670(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 102457098;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.l.a.a.a.a
        public void a(String str) {
        }

        @Override // d.l.a.a.a.a
        public void a(String str, Throwable th) {
            com.duoduo.util.v0.a.a(m2669("\ueb45먣蜇ﾊ\ueb6e먍蜶ﾐ\ueb40먙蜳").intern(), str);
        }

        @Override // d.l.a.a.a.a
        public void b(String str) {
            com.duoduo.util.v0.a.a(m2669("\ueb45먣蜇ﾊ\ueb6e먍蜶ﾐ\ueb40먙蜳").intern(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements Thread.UncaughtExceptionHandler {
        private d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0161 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r1v3, types: [android.app.Application, com.duoduo.dj.App] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void a(java.lang.String r6) {
            /*
                Method dump skipped, instructions count: 364
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dj.App.d.a(java.lang.String):void");
        }

        /* renamed from: ًٌٍٍََََُُِِِِِِّْْٟٖٜٕٟٜٟٖٔ٘ٚٔٛٝٞٓٔ٘ٛٞٔ  reason: not valid java name and contains not printable characters */
        private static String m2671(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4991));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52098));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49406));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍََََُُُِِِِّّّّْْْٖٜٜٟٖٕٜٟٜٜٛٛٔ٘ٙٞٛٗٔ  reason: not valid java name and contains not printable characters */
        private static int m2672(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1851662388;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            th.printStackTrace();
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            a(stringWriter.toString());
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            Process.killProcess(Process.myPid());
            System.exit(0);
        }

        /* synthetic */ d(App app, a aVar) {
            this();
        }
    }

    public App() {
        Log.e(m2663("萧턩⠆ﾊ萌턇⠷ﾐ萢턓⠲").intern(), m2663("萢턓⠲\uffdf萀턌⠬ﾌ萗턑⠷ﾜ萗턊⠭ﾑ").intern());
    }

    private void b() {
        String[] list;
        String a2 = a(a(i.a(0), m2663("萧턖⠭ﾻ萖턌⠅ﾞ萎턆").intern(), m2663("萂턀⠶ﾖ萕턆").intern()), m2663("萀턌⠯\uffd1萐턋⠭ﾊ萉턊⠦ﾊ萌턇⠷ﾐ葍턇⠨").intern());
        if (p.p(a2) && (list = new File(a2).list()) != null && list.length > 0) {
            String str = list[0];
            if (!m2663("萀턌⠯\uffd1萐턋⠭ﾊ萉턊⠦ﾊ萌턇⠷ﾐ葍턑⠫ﾑ萄턗⠭ﾑ萆텍⠱ﾚ萂턑⠡ﾗ").intern().equals(str)) {
                m2663("萀턌⠯\uffd1萐턋⠭ﾊ萉턊⠦ﾊ萌턇⠷ﾐ葍턑⠫ﾑ萄턗⠭ﾑ萆텍⠤ﾚ萆턇⠣ﾛ").intern().equals(str);
            }
        }
    }

    private static void c() {
        f3803d = true;
    }

    public static App d() {
        return f3800a;
    }

    public static App e() {
        return f3800a;
    }

    public static Handler f() {
        return f3801b;
    }

    public static long g() {
        return f3802c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h() {
        o0.a((Context) this);
        n();
        com.duoduo.util.b.d();
        h.d();
        NetworkStateUtil.i();
        i();
        i.b.a.c.c().a(new com.shoujiduoduo.dj.c()).b();
        if (com.duoduo.util.c.b((Context) this)) {
            m.i().a();
            f.b().a();
        }
        m();
        if (com.duoduo.util.c.b((Context) this)) {
            j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void i() {
        CrashReport.UserStrategy userStrategy = new CrashReport.UserStrategy(this);
        userStrategy.setAppChannel(com.duoduo.util.b.UMENG_CHANNEL);
        userStrategy.setAppVersion(com.duoduo.util.b.VERSION_NAME);
        CrashReport.initCrashReport(StubApp.getOrigApplicationContext(getApplicationContext()), m2663("萇텒⠣ﾚ葔턆⠠ￌ萀턁").intern(), false, userStrategy);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void j() {
        if (!m2663("萭턬⠃ﾻ").intern().equals(com.duoduo.util.b.UMENG_CHANNEL)) {
            try {
                DuoMobApp.Ins.init(this);
                DuoMobAdUtils.Ins.prepareFmAssert(1, m2663("萇턖⠭ﾠ萁턼⠣\uffd1萉턓⠥").intern(), d.e.b.a.a() + m2663("葌턇⠨\uffd0萁턊⠬\uffd0萇턖⠭ﾛ萖턌⠯ﾠ萁턂⠫ﾛ萖턼⡱\uffd1萉턂⠰").intern(), null);
                DuoMobAdUtils.Ins.prepareFmAssert(2, m2663("萇턖⠭ﾠ萄턼⠣\uffd1萉턓⠥").intern(), d.e.b.a.a() + m2663("葌턇⠨\uffd0萁턊⠬\uffd0萇턖⠭ﾛ萖턌⠯ﾠ萄턇⠶ﾠ著텍⠨ﾞ萑").intern(), null);
            } catch (Exception e2) {
                o0.c(m2663("萪턍⠫ﾋ萧턖⠭ﾛ萖턌⠃ﾻ").intern(), e2.getMessage());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k() {
        if (q()) {
            com.xiaomi.mipush.sdk.i.d(this, m2663("葑텛⡺ￍ葐텓⡱\uffc8葕텒⡷ￎ葔텑⡺ￆ著텐⡴").intern(), m2663("葖텔⡺ￎ葔텑⡺ￆ葑텕⡶ￌ葕").intern());
        }
        com.xiaomi.mipush.sdk.h.a(this, new c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void l() {
        if (com.duoduo.util.c.b((Context) this)) {
            try {
                com.heytap.mcssdk.a.w().a(this, m2663("著턖⠬ￊ萂텓⡱ﾷ葓턁⠛ￇ萀턴⠵ￇ萈턔⠁ￏ萔텛⠉ﾔ萠").intern(), m2663("葖턧⠠\uffc9萡텚⡵ﾹ葑턅⡳ﾙ萧텔⠣ￍ葕턆⡴ￏ葔턦⠇ￋ葓텚⡷ﾺ营텛⠤ￎ").intern(), new b());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void m() {
        if (com.heytap.mcssdk.a.d((Context) this)) {
            l();
        } else if (h.i()) {
            o();
        } else {
            k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void n() {
        j.a.c.a((Application) this).b(false).c(false).l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void o() {
        if (com.duoduo.util.c.b((Context) this)) {
            try {
                PushClient.getInstance(this).initialize();
                PushClient.getInstance(this).turnOnPush(new a());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean p() {
        return f3803d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean q() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) getSystemService(m2663("萂턀⠶ﾖ萕턊⠶ﾆ").intern());
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0)) {
            String packageName = getPackageName();
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid && packageName.equals(runningAppProcessInfo.processName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: ًٌٍََََُُّّّْْْٟٟٕٖٕٖٓٔٝٝٞٔٓٛٚٝٝٔٞ٘٘ٓٞٓٞ  reason: not valid java name and contains not printable characters */
    private static String m2663(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33891));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53603));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10306));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌَََُُُّّّْْٟٜٜٖٜٜٟٕٗ٘ٔ٘ٓٛٝٓٙٔٚٛٓٗٞٗ  reason: not valid java name and contains not printable characters */
    private static int m2664(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1785676415);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a() {
        c();
        if (d.e.b.a.SEND_HEADSET_MSG) {
            o0.e(m2663("萫턆⠣ﾛ萐턆⠶ﾼ萌턖⠬ﾋ").intern());
        }
        o0.a();
        DDService.f();
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate() {
        App.super.onCreate();
        Log.e(m2663("萧턩⠆ﾊ萌턇⠷ﾐ萢턓⠲").intern(), m2663("萢턓⠲\uffdf萌턍⠁ﾍ萆턂⠶ﾚ").intern());
        f3800a = this;
        a(false);
        h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onLowMemory() {
        com.duoduo.util.v0.a.b(m2663("萧턩⠆ﾊ萌턇⠷ﾐ萢턓⠲").intern(), m2663("萌턍⠎ﾐ萔턮⠧ﾒ萌턑⠻").intern());
        System.gc();
        App.super.onLowMemory();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTerminate() {
        com.duoduo.util.v0.a.b(m2663("萧턩⠆ﾊ萌턇⠷ﾐ萢턓⠲").intern(), m2663("萢턓⠲\uffdf萌턍⠖ﾚ萑턎⠫ﾑ萂턗⠧").intern());
        App.super.onTerminate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onTrimMemory(int i2) {
        com.duoduo.util.v0.a.b(m2663("萧턩⠆ﾊ萌턇⠷ﾐ萢턓⠲").intern(), m2663("萌턍⠖ﾍ萊턎⠏ﾚ萎턌⠰ﾆ葏텃⠮ﾚ萕턆⠮\uffdf萊턐⡢").intern() + i2);
        System.gc();
        App.super.onTrimMemory(i2);
    }

    private static String a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            if (str != null) {
                if (str.endsWith(File.separator)) {
                    str = str.substring(0, str.length() - 1);
                }
                if (!str.startsWith(File.separator)) {
                    sb.append(File.separator);
                }
                sb.append(str);
            }
        }
        return sb.toString();
    }

    private void a(boolean z) {
        if (z) {
            com.duoduo.util.v0.a.a(true);
            com.duoduo.util.v0.a.b(true);
            Thread.setDefaultUncaughtExceptionHandler(new d(this, null));
            return;
        }
        com.duoduo.util.v0.a.a(false);
        com.duoduo.util.v0.a.b(false);
    }
}
