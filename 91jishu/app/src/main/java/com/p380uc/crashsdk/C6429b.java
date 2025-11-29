package com.p380uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.p380uc.crashsdk.p381a.C6420a;
import com.p380uc.crashsdk.p381a.C6425f;
import com.p380uc.crashsdk.p381a.C6426g;
import com.p380uc.crashsdk.p381a.C6427h;
import com.p380uc.crashsdk.p381a.RunnableC6424e;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.b */
/* loaded from: classes.dex */
public class C6429b {

    /* renamed from: A */
    private static boolean f25837A = false;

    /* renamed from: B */
    private static boolean f25838B = false;

    /* renamed from: C */
    private static boolean f25839C = false;

    /* renamed from: D */
    private static boolean f25840D = false;

    /* renamed from: E */
    private static boolean f25841E = false;

    /* renamed from: F */
    private static boolean f25842F = false;

    /* renamed from: H */
    private static String f25844H = null;

    /* renamed from: I */
    private static int f25845I = 0;

    /* renamed from: J */
    private static boolean f25846J = false;

    /* renamed from: K */
    private static boolean f25847K = false;

    /* renamed from: L */
    private static boolean f25848L = true;

    /* renamed from: M */
    private static RandomAccessFile f25849M = null;

    /* renamed from: N */
    private static boolean f25850N = false;

    /* renamed from: P */
    private static String f25852P = null;

    /* renamed from: Q */
    private static boolean f25853Q = false;

    /* renamed from: R */
    private static volatile Object[] f25854R = null;

    /* renamed from: a */
    public static boolean f25863a = false;

    /* renamed from: b */
    public static boolean f25875b = false;

    /* renamed from: c */
    public static boolean f25876c = false;

    /* renamed from: d */
    public static boolean f25877d = false;

    /* renamed from: f */
    public static boolean f25879f = false;

    /* renamed from: g */
    public static boolean f25880g = true;

    /* renamed from: h */
    public static boolean f25881h = false;

    /* renamed from: i */
    static final /* synthetic */ boolean f25882i = true;

    /* renamed from: j */
    private static String f25883j = null;

    /* renamed from: k */
    private static String f25884k = null;

    /* renamed from: l */
    private static String f25885l = null;

    /* renamed from: m */
    private static String f25886m = null;

    /* renamed from: n */
    private static String f25887n = null;

    /* renamed from: o */
    private static String f25888o = null;

    /* renamed from: p */
    private static String f25889p = null;

    /* renamed from: q */
    private static String f25890q = null;

    /* renamed from: r */
    private static String f25891r = null;

    /* renamed from: s */
    private static String f25892s = null;

    /* renamed from: t */
    private static String f25893t = null;

    /* renamed from: u */
    private static String f25894u = null;

    /* renamed from: v */
    private static String f25895v = null;

    /* renamed from: w */
    private static String f25896w = null;

    /* renamed from: x */
    private static boolean f25897x = false;

    /* renamed from: y */
    private static boolean f25898y = false;

    /* renamed from: z */
    private static volatile boolean f25899z = false;

    /* renamed from: e */
    public static final Object f25878e = new Object();

    /* renamed from: G */
    private static final Object f25843G = new Object();

    /* renamed from: O */
    private static final Object f25851O = new Object();

    /* renamed from: S */
    private static Runnable f25855S = new RunnableC6424e(101);

    /* renamed from: T */
    private static boolean f25856T = false;

    /* renamed from: U */
    private static long f25857U = 0;

    /* renamed from: V */
    private static final Object f25858V = new Object();

    /* renamed from: W */
    private static long f25859W = 0;

    /* renamed from: X */
    private static boolean f25860X = false;

    /* renamed from: Y */
    private static boolean f25861Y = false;

    /* renamed from: Z */
    private static boolean f25862Z = false;

    /* renamed from: aa */
    private static long f25864aa = 0;

    /* renamed from: ab */
    private static final WeakHashMap<Activity, Integer> f25865ab = new WeakHashMap<>();

    /* renamed from: ac */
    private static boolean f25866ac = false;

    /* renamed from: ad */
    private static String f25867ad = null;

    /* renamed from: ae */
    private static boolean f25868ae = false;

    /* renamed from: af */
    private static boolean f25869af = false;

    /* renamed from: ag */
    private static boolean f25870ag = false;

    /* renamed from: ah */
    private static boolean f25871ah = false;

    /* renamed from: ai */
    private static boolean f25872ai = false;

    /* renamed from: aj */
    private static final Object f25873aj = new Object();

    /* renamed from: ak */
    private static PendingIntent f25874ak = null;

    /* renamed from: A */
    public static boolean m4412A() {
        return f25861Y || !m4375ad();
    }

    /* renamed from: B */
    public static boolean m4411B() {
        return f25861Y && !f25897x;
    }

    /* renamed from: C */
    public static void m4410C() {
        C6425f.m4505a(2, new RunnableC6424e(100));
    }

    /* renamed from: D */
    public static void m4409D() {
        String str;
        if (!f25877d || (str = f25867ad) == null) {
            return;
        }
        JNIBridge.set(129, str);
    }

    /* renamed from: E */
    public static String m4408E() {
        String str = f25867ad;
        return str == null ? "" : str;
    }

    /* renamed from: F */
    public static boolean m4407F() {
        if (!f25868ae) {
            if (!C6426g.m4488a(C6419a.f25757a) && C6419a.f25757a.equals(C6432e.m4226h())) {
                f25869af = true;
                if (f25877d) {
                    JNIBridge.set(2, true);
                }
            }
            f25868ae = true;
        }
        return f25869af;
    }

    /* renamed from: G */
    public static void m4406G() {
        f25870ag = true;
        if (f25877d) {
            JNIBridge.set(34, true);
        }
    }

    /* renamed from: H */
    public static boolean m4405H() {
        return f25870ag;
    }

    /* renamed from: I */
    public static int m4404I() {
        boolean m4392U = m4392U();
        return m4346t() ? m4392U ? 3 : 6 : m4347s() ? m4392U ? 2 : 5 : m4392U ? 4 : 1;
    }

    /* renamed from: J */
    public static int m4403J() {
        boolean m4391V = m4391V();
        boolean m4390W = m4390W();
        boolean m4389X = m4389X();
        if (m4346t()) {
            if (m4391V) {
                return 12;
            }
            if (m4390W) {
                return 14;
            }
            return m4389X ? 16 : 98;
        } else if (!m4347s()) {
            return 1;
        } else {
            if (m4391V) {
                return 11;
            }
            if (m4390W) {
                return 13;
            }
            return m4389X ? 15 : 97;
        }
    }

    /* renamed from: K */
    public static void m4402K() {
        if (f25877d) {
            JNIBridge.nativeSet(27, f25845I, "12", null);
            JNIBridge.set(30, f25848L);
        }
    }

    /* renamed from: L */
    public static boolean m4401L() {
        if (!f25872ai) {
            synchronized (f25873aj) {
                if (!f25872ai) {
                    f25871ah = m4374ae();
                    f25872ai = true;
                }
            }
        }
        return f25871ah;
    }

    /* renamed from: M */
    public static void m4400M() {
        if (C6432e.m4322F() || m4401L() || f25874ak != null || C6438g.m4107h() < 0) {
            return;
        }
        try {
            Context m4498a = C6426g.m4498a();
            Intent launchIntentForPackage = m4498a.getPackageManager().getLaunchIntentForPackage(m4498a.getPackageName());
            launchIntentForPackage.addFlags(335544320);
            f25874ak = PendingIntent.getActivity(m4498a, 0, launchIntentForPackage, 0);
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
    }

    /* renamed from: N */
    public static boolean m4399N() {
        if (f25874ak == null) {
            C6420a.m4539b("Restart intent is null!");
            return false;
        }
        try {
            C6420a.m4541a("crashsdk", "restarting ...");
            ((AlarmManager) C6426g.m4498a().getSystemService("alarm")).set(1, System.currentTimeMillis() + 200, f25874ak);
            return true;
        } catch (Throwable th) {
            C6426g.m4484a(th);
            return false;
        }
    }

    /* renamed from: Q */
    private static String m4396Q() {
        if (f25883j == null) {
            f25883j = m4364d("ss");
        }
        return f25883j;
    }

    /* renamed from: R */
    private static String m4395R() {
        if (f25885l == null) {
            f25885l = m4364d("ctn");
        }
        return f25885l;
    }

    /* renamed from: S */
    private static String m4394S() {
        if (f25886m == null) {
            f25886m = m4364d("cta");
        }
        return f25886m;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {, blocks: (B:8:0x000d, B:10:0x0011, B:13:0x0013, B:18:0x0057, B:20:0x005b, B:22:0x005f, B:24:0x0063, B:28:0x0079, B:29:0x007b, B:25:0x006b, B:27:0x0071), top: B:7:0x000d }] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m4393T() {
        boolean z;
        if (f25899z || f25898y) {
            return;
        }
        synchronized (f25843G) {
            if (f25899z) {
                return;
            }
            m4360f(C6438g.m4132U());
            String m4350p = m4350p();
            File file = new File(m4373b());
            File file2 = new File(m4395R());
            f25837A = "f".equals(m4350p);
            f25838B = "b".equals(m4350p);
            f25840D = file.exists();
            boolean exists = file2.exists();
            f25841E = exists;
            if (!f25840D && !exists) {
                z = false;
                f25839C = z;
                if (!z && (f25837A || f25838B)) {
                    boolean m4348r = m4348r();
                    f25842F = m4348r;
                    f25839C = m4348r;
                }
                if (m4340z()) {
                    m4387Z();
                }
                f25899z = true;
            }
            z = true;
            f25839C = z;
            if (!z) {
                boolean m4348r2 = m4348r();
                f25842F = m4348r2;
                f25839C = m4348r2;
            }
            if (m4340z()) {
            }
            f25899z = true;
        }
    }

    /* renamed from: U */
    private static boolean m4392U() {
        m4393T();
        return f25839C;
    }

    /* renamed from: V */
    private static boolean m4391V() {
        m4393T();
        return f25840D;
    }

    /* renamed from: W */
    private static boolean m4390W() {
        m4393T();
        return f25841E;
    }

    /* renamed from: X */
    private static boolean m4389X() {
        m4393T();
        return f25842F;
    }

    /* renamed from: Y */
    private static void m4388Y() {
        if (f25877d) {
            JNIBridge.set(26, f25897x);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:13:0x0044). Please submit an issue!!! */
    /* renamed from: Z */
    private static void m4387Z() {
        if (!f25856T) {
            f25856T = true;
            try {
                new File(m4373b()).delete();
            } catch (Throwable th) {
                C6426g.m4484a(th);
            }
            try {
                new File(m4395R()).delete();
            } catch (Throwable th2) {
                C6426g.m4484a(th2);
            }
            try {
                if (f25877d) {
                    JNIBridge.cmd(16);
                } else {
                    new File(m4394S()).delete();
                }
            } catch (Throwable th3) {
                C6426g.m4484a(th3);
            }
        }
        Object[] m4377ab = m4377ab();
        if (!m4377ab[0].equals(f25852P) && f25854R == null) {
            m4379a(m4377ab);
            return;
        }
        f25853Q = true;
        m4378aa();
    }

    /* renamed from: a */
    private static Object m4383a(Object obj, Class<?> cls, String str) {
        if (obj == null) {
            return null;
        }
        if (cls == null) {
            cls = obj.getClass();
        }
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable th) {
            C6426g.m4484a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m4386a() {
        String sb;
        char c;
        String str = f25844H;
        if (str != null) {
            return str;
        }
        String m4226h = C6432e.m4226h();
        if (C6426g.m4488a(m4226h)) {
            sb = "LLUN";
        } else {
            int i = 0;
            if (m4226h.length() > 48) {
                m4226h = m4226h.substring(0, 48);
                i = m4226h.length() - 48;
            }
            StringBuilder sb2 = new StringBuilder();
            byte[] bytes = m4226h.getBytes();
            for (int length = bytes.length - 1; length >= 0; length--) {
                int i2 = bytes[length];
                if (i2 == 46) {
                    sb2.append('0');
                } else {
                    if (i2 == 58) {
                        c = '1';
                    } else {
                        if (i2 >= 97 && i2 <= 122) {
                            i2 = (i2 + 65) - 97;
                        } else if ((i2 < 65 || i2 > 90) && (i2 < 48 || i2 > 57)) {
                            c = '2';
                        }
                        c = (char) i2;
                    }
                    sb2.append(c);
                }
            }
            if (i > 0) {
                sb2.append(String.valueOf(i));
            }
            sb = sb2.toString();
        }
        f25844H = sb;
        return f25844H;
    }

    /* renamed from: a */
    public static String m4381a(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(".st");
        if (!f25882i && lastIndexOf < 0) {
            throw new AssertionError();
        }
        String substring = str.substring(0, lastIndexOf);
        if (substring.length() <= 0) {
            return null;
        }
        return substring + ".stcb";
    }

    /* renamed from: a */
    public static void m4385a(int i) {
        Object m4383a;
        Activity activity;
        int i2;
        boolean z = false;
        boolean z2 = true;
        switch (i) {
            case 100:
                Object m4376ac = m4376ac();
                if (m4376ac == null || (m4383a = m4383a(m4376ac, (Class<?>) null, "mActivities")) == null) {
                    return;
                }
                try {
                    boolean z3 = false;
                    for (Map.Entry entry : ((Map) m4383a).entrySet()) {
                        Object value = entry.getValue();
                        if (value != null && (activity = (Activity) m4383a(value, (Class<?>) null, "activity")) != null) {
                            boolean booleanValue = ((Boolean) m4383a(value, (Class<?>) null, "paused")).booleanValue();
                            boolean booleanValue2 = ((Boolean) m4383a(value, (Class<?>) null, "stopped")).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = f25865ab;
                            synchronized (weakHashMap) {
                                if (booleanValue || booleanValue2) {
                                    i2 = 2;
                                } else {
                                    i2 = 1;
                                    z3 = true;
                                }
                                weakHashMap.put(activity, Integer.valueOf(i2));
                            }
                        }
                        z = true;
                    }
                    if (!z) {
                        return;
                    }
                    m4369b(z3);
                    return;
                } catch (Throwable th) {
                    C6426g.m4484a(th);
                    return;
                }
            case 101:
                try {
                    if (new File(m4396Q()).exists()) {
                        z2 = false;
                    }
                    f25850N = z2;
                    if (!z2 && !f25853Q) {
                        return;
                    }
                    m4379a(m4377ab());
                    f25853Q = false;
                    return;
                } catch (Throwable th2) {
                    C6426g.m4484a(th2);
                    return;
                }
            case 102:
                C6425f.m4505a(1, new RunnableC6424e(103));
                return;
            case 103:
                try {
                    C6426g.m4494a(new File(m4394S()));
                    return;
                } catch (Throwable th3) {
                    C6426g.m4484a(th3);
                    return;
                }
            case 104:
                C6427h.m4434d();
                C6437f.m4180a(102);
                if (!m4407F()) {
                    return;
                }
                C6432e.m4325C();
                return;
            default:
                if (!f25882i) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    public static void m4380a(boolean z) {
        f25848L = z;
        if (f25877d) {
            JNIBridge.set(30, z);
        }
    }

    /* renamed from: a */
    private static void m4379a(Object[] objArr) {
        f25854R = objArr;
        synchronized (f25851O) {
            String str = (String) objArr[0];
            long longValue = ((Long) objArr[1]).longValue();
            if (longValue < f25857U) {
                C6420a.m4537c("crashsdk", String.format(Locale.US, "Update state generation %d, last is: %d", Long.valueOf(longValue), Long.valueOf(f25857U)));
                return;
            }
            f25857U = longValue;
            String m4396Q = m4396Q();
            if (f25877d) {
                RandomAccessFile randomAccessFile = f25849M;
                if (randomAccessFile != null) {
                    C6426g.m4495a(randomAccessFile);
                    f25849M = null;
                }
                boolean nativeChangeState = JNIBridge.nativeChangeState(m4396Q, str, f25850N);
                f25850N = false;
                if (!nativeChangeState) {
                    C6420a.m4539b("write state failed: " + str);
                }
            } else {
                RandomAccessFile randomAccessFile2 = f25849M;
                if (randomAccessFile2 == null || f25850N) {
                    if (randomAccessFile2 != null) {
                        C6426g.m4495a(randomAccessFile2);
                        f25849M = null;
                    }
                    try {
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(m4396Q, "rw");
                        f25849M = randomAccessFile3;
                        randomAccessFile3.seek(0L);
                        f25850N = false;
                    } catch (Exception e) {
                        C6426g.m4484a(e);
                    }
                }
                try {
                    f25849M.write(str.getBytes());
                    f25849M.seek(0L);
                } catch (Exception e2) {
                    C6426g.m4484a(e2);
                }
            }
            f25852P = str;
            f25854R = null;
        }
    }

    /* renamed from: a */
    public static boolean m4384a(Context context) {
        try {
            ((Application) context).registerActivityLifecycleCallbacks(new C6430c());
            if (!C6438g.m4143J()) {
                return true;
            }
            m4410C();
            return true;
        } catch (Throwable th) {
            C6426g.m4484a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m4382a(Object obj, String str, RunnableC6424e runnableC6424e) {
        FileChannel fileChannel;
        boolean z;
        synchronized (obj) {
            FileChannel fileChannel2 = null;
            r1 = null;
            FileLock lock = null;
            fileChannel2 = null;
            boolean z2 = false;
            if (f25877d) {
                int nativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (nativeOpenFile < 0) {
                    C6420a.m4540a("crashsdk", "Can not open file: " + str, null);
                    return false;
                }
                boolean nativeLockFile = JNIBridge.nativeLockFile(nativeOpenFile, true);
                try {
                    z = runnableC6424e.m4508a();
                    JNIBridge.nativeCloseFile(nativeOpenFile);
                } finally {
                    if (nativeLockFile) {
                        JNIBridge.nativeLockFile(nativeOpenFile, false);
                    }
                }
            } else {
                File file = new File(str);
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (Exception e) {
                        C6426g.m4484a(e);
                    }
                }
                try {
                    try {
                        fileChannel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Exception e2) {
                        try {
                            C6426g.m4484a(e2);
                            fileChannel = null;
                        } catch (Exception e3) {
                            e = e3;
                            C6426g.m4484a(e);
                            C6426g.m4495a(fileChannel2);
                            z = z2;
                            return z;
                        }
                    }
                    if (fileChannel != null) {
                        try {
                            try {
                                lock = fileChannel.lock();
                            } catch (Exception e4) {
                                try {
                                    C6426g.m4484a(e4);
                                } catch (Exception e5) {
                                    e = e5;
                                    fileChannel2 = fileChannel;
                                    C6426g.m4484a(e);
                                    C6426g.m4495a(fileChannel2);
                                    z = z2;
                                    return z;
                                }
                            }
                        } catch (Throwable th) {
                            fileChannel2 = fileChannel;
                            th = th;
                            C6426g.m4495a(fileChannel2);
                            throw th;
                        }
                    }
                    try {
                        z2 = runnableC6424e.m4508a();
                        C6426g.m4495a(fileChannel);
                        z = z2;
                    } finally {
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (Exception e6) {
                                C6426g.m4484a(e6);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C6426g.m4495a(fileChannel2);
                    throw th;
                }
            }
            return z;
        }
    }

    /* renamed from: aa */
    private static void m4378aa() {
        if (!C6425f.m4500b(f25855S)) {
            C6425f.m4505a(1, f25855S);
            return;
        }
        Object[] objArr = f25854R;
        if (objArr != null && m4377ab()[0].equals(objArr[0])) {
            return;
        }
        C6425f.m4502a(f25855S);
        C6425f.m4505a(1, f25855S);
    }

    /* renamed from: ab */
    private static Object[] m4377ab() {
        synchronized (f25858V) {
            long j = f25859W + 1;
            f25859W = j;
            if (f25897x) {
                return new Object[]{"e", Long.valueOf(j)};
            } else if (m4411B()) {
                return new Object[]{"f", Long.valueOf(f25859W)};
            } else {
                return new Object[]{"b", Long.valueOf(f25859W)};
            }
        }
    }

    /* renamed from: ac */
    private static Object m4376ac() {
        Object m4383a;
        Object m4383a2 = m4383a((Application) C6426g.m4498a(), Application.class, "mLoadedApk");
        if (m4383a2 == null || (m4383a = m4383a(m4383a2, (Class<?>) null, "mActivityThread")) == null) {
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    return declaredMethod.invoke(null, new Object[0]);
                }
            } catch (Throwable th) {
                C6426g.m4484a(th);
            }
            return null;
        }
        return m4383a;
    }

    /* renamed from: ad */
    private static boolean m4375ad() {
        String m4492a = C6426g.m4492a(new File("/proc/self/cgroup"), (int) IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, false);
        if (C6426g.m4488a(m4492a)) {
            return false;
        }
        return m4492a.contains("/bg_non_interactive") || m4492a.contains("/background");
    }

    /* renamed from: ae */
    private static boolean m4374ae() {
        try {
            Method declaredMethod = Process.class.getDeclaredMethod("isIsolated", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, new Object[0]);
                if (invoke != null && (invoke instanceof Boolean)) {
                    return ((Boolean) invoke).booleanValue();
                }
            }
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        int myUid = Process.myUid() % 100000;
        return myUid >= 99000 && myUid <= 99999;
    }

    /* renamed from: b */
    public static String m4373b() {
        if (f25884k == null) {
            f25884k = m4364d("ctj");
        }
        return f25884k;
    }

    /* renamed from: b */
    public static String m4370b(String str) {
        return "debug.crs." + str;
    }

    /* renamed from: b */
    public static void m4372b(int i) {
        f25845I = i;
        m4402K();
    }

    /* renamed from: b */
    public static void m4371b(Context context) {
        C6420a.m4542a("Restart APP");
        if (context == null) {
            return;
        }
        if (f25889p == null) {
            f25889p = m4364d("rt");
        }
        File file = new File(f25889p);
        long j = -1;
        try {
            j = Long.parseLong(C6426g.m4473d(file));
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        boolean z = false;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        if (C6438g.m4107h() >= 0 && (j <= 0 || currentTimeMillis - j > C6438g.m4107h())) {
            m4360f(C6438g.m4132U());
            C6426g.m4490a(file, String.valueOf(currentTimeMillis));
            z = true;
        }
        C6420a.m4542a("lastTime: " + j + ", currentTime: " + currentTimeMillis + ", needRestart: " + z);
        if (!z) {
            return;
        }
        try {
            C6431d.m4331a(true);
        } catch (Throwable th2) {
            C6426g.m4484a(th2);
        }
        m4399N();
    }

    /* renamed from: b */
    public static void m4369b(boolean z) {
        if (C6432e.m4199u()) {
            return;
        }
        if (z && f25897x) {
            if (C6438g.m4140M()) {
                Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }
            f25897x = false;
            m4388Y();
        }
        boolean z2 = C6432e.m4322F() || m4401L();
        long currentTimeMillis = System.currentTimeMillis();
        if (f25860X && !f25861Y && z) {
            long j = f25864aa;
            if (j != 0 && !z2 && currentTimeMillis - j > 1800000) {
                C6425f.m4504a(1, new RunnableC6424e(104), 1000L);
            }
        }
        f25864aa = currentTimeMillis;
        f25861Y = z;
        if (z) {
            f25860X = true;
        }
        if (f25877d) {
            JNIBridge.nativeSetForeground(z);
        }
        if (f25897x || z2) {
            return;
        }
        m4393T();
        m4387Z();
        if (z) {
            C6419a.m4563a(false);
            if (!f25862Z) {
                C6432e.m4326B();
                f25862Z = true;
            }
        }
        if (!f25850N) {
            m4378aa();
        }
        C6432e.m4248c(z);
    }

    /* renamed from: c */
    public static String m4368c() {
        if (f25887n == null) {
            f25887n = m4364d("st");
        }
        return f25887n;
    }

    /* renamed from: c */
    public static boolean m4367c(int i) {
        return (i & f25845I) != 0;
    }

    /* renamed from: d */
    private static String m4364d(String str) {
        return C6438g.m4132U() + m4386a() + "." + str;
    }

    /* renamed from: d */
    public static File[] m4365d() {
        return m4362e(".st");
    }

    /* renamed from: e */
    public static String m4363e() {
        if (f25888o == null) {
            f25888o = m4364d("stcb");
        }
        return f25888o;
    }

    /* renamed from: e */
    private static File[] m4362e(String str) {
        if (f25882i || str.length() > 0) {
            File[] listFiles = new File(C6438g.m4132U()).listFiles();
            if (listFiles == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (File file : listFiles) {
                if (file.getPath().endsWith(str)) {
                    arrayList.add(file);
                }
            }
            return (File[]) arrayList.toArray(new File[arrayList.size()]);
        }
        throw new AssertionError();
    }

    /* renamed from: f */
    private static boolean m4360f(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        C6420a.m4540a("crashsdk", "Crash log directory was placed by a file!", null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    /* renamed from: f */
    public static File[] m4361f() {
        return m4362e(".stcb");
    }

    /* renamed from: g */
    public static String m4359g() {
        if (f25895v == null) {
            f25895v = m4364d("bati");
        }
        return f25895v;
    }

    /* renamed from: h */
    public static String m4358h() {
        if (f25896w == null) {
            f25896w = m4364d("hdr");
        }
        return f25896w;
    }

    /* renamed from: i */
    public static String m4357i() {
        if (f25890q == null) {
            f25890q = C6438g.m4132U() + "up";
        }
        return f25890q;
    }

    /* renamed from: j */
    public static String m4356j() {
        if (f25891r == null) {
            f25891r = C6438g.m4132U() + "authu";
        }
        return f25891r;
    }

    /* renamed from: k */
    public static String m4355k() {
        if (f25892s == null) {
            f25892s = C6438g.m4132U() + "statu";
        }
        return f25892s;
    }

    /* renamed from: l */
    public static String m4354l() {
        if (f25893t == null) {
            f25893t = C6438g.m4132U() + "poli";
        }
        return f25893t;
    }

    /* renamed from: m */
    public static String m4353m() {
        if (f25894u == null) {
            f25894u = C6438g.m4132U() + "ver";
        }
        return f25894u;
    }

    /* renamed from: n */
    public static String m4352n() {
        return C6438g.m4132U() + "bvu";
    }

    /* renamed from: o */
    public static String m4351o() {
        return C6438g.m4132U() + "fds";
    }

    /* renamed from: p */
    public static String m4350p() {
        return C6426g.m4492a(new File(m4396Q()), 8, false);
    }

    /* renamed from: q */
    public static boolean m4349q() {
        return f25898y;
    }

    /* renamed from: r */
    public static boolean m4348r() {
        if (!f25846J) {
            f25847K = f25877d ? JNIBridge.cmd(15) == 1 : new File(m4394S()).exists();
            f25846J = true;
        }
        return f25847K;
    }

    /* renamed from: s */
    public static boolean m4347s() {
        m4393T();
        return f25837A;
    }

    /* renamed from: t */
    public static boolean m4346t() {
        m4393T();
        return f25838B;
    }

    /* renamed from: u */
    public static boolean m4345u() {
        return f25897x;
    }

    /* renamed from: v */
    public static void m4344v() {
        boolean z;
        m4360f(C6438g.m4132U());
        f25898y = true;
        f25837A = false;
        f25838B = false;
        f25839C = false;
        f25840D = false;
        f25841E = false;
        f25842F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {"up", "authu", "statu", "poli"};
        File[] listFiles = new File(C6438g.m4132U()).listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                String name = file.getName();
                int i = 0;
                while (true) {
                    if (i >= 7) {
                        z = false;
                        break;
                    } else if (name.endsWith(strArr[i])) {
                        z = true;
                        break;
                    } else {
                        i++;
                    }
                }
                if (!z) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 4) {
                            break;
                        } else if (name.equals(strArr2[i2])) {
                            z = true;
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (z) {
                    C6420a.m4541a("crashsdk", "delete file: " + file.getPath());
                    C6426g.m4494a(file);
                }
            }
        }
        m4387Z();
    }

    /* renamed from: w */
    public static void m4343w() {
        if (f25897x) {
            return;
        }
        f25897x = true;
        if (m4401L() || C6432e.m4199u()) {
            return;
        }
        m4360f(C6438g.m4132U());
        m4388Y();
        m4387Z();
    }

    /* renamed from: x */
    public static boolean m4342x() {
        return m4360f(C6438g.m4132U());
    }

    /* renamed from: y */
    public static boolean m4341y() {
        return m4360f(C6438g.m4131V());
    }

    /* renamed from: z */
    public static boolean m4340z() {
        return f25860X || !m4375ad();
    }
}
