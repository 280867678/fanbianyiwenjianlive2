package com.p381uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6398f;
import com.p381uc.crashsdk.p382a.C6399g;
import com.p381uc.crashsdk.p382a.C6400h;
import com.p381uc.crashsdk.p382a.RunnableC6397e;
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
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.b */
/* loaded from: classes.dex */
public class C6402b {

    /* renamed from: A */
    private static boolean f23680A = false;

    /* renamed from: B */
    private static boolean f23681B = false;

    /* renamed from: C */
    private static boolean f23682C = false;

    /* renamed from: D */
    private static boolean f23683D = false;

    /* renamed from: E */
    private static boolean f23684E = false;

    /* renamed from: F */
    private static boolean f23685F = false;

    /* renamed from: H */
    private static String f23687H = null;

    /* renamed from: I */
    private static int f23688I = 0;

    /* renamed from: J */
    private static boolean f23689J = false;

    /* renamed from: K */
    private static boolean f23690K = false;

    /* renamed from: L */
    private static boolean f23691L = true;

    /* renamed from: M */
    private static RandomAccessFile f23692M = null;

    /* renamed from: N */
    private static boolean f23693N = false;

    /* renamed from: P */
    private static String f23695P = null;

    /* renamed from: Q */
    private static boolean f23696Q = false;

    /* renamed from: R */
    private static volatile Object[] f23697R = null;

    /* renamed from: a */
    public static boolean f23706a = false;

    /* renamed from: b */
    public static boolean f23718b = false;

    /* renamed from: c */
    public static boolean f23719c = false;

    /* renamed from: d */
    public static boolean f23720d = false;

    /* renamed from: f */
    public static boolean f23722f = false;

    /* renamed from: g */
    public static boolean f23723g = true;

    /* renamed from: h */
    public static boolean f23724h = false;

    /* renamed from: i */
    static final /* synthetic */ boolean f23725i = true;

    /* renamed from: j */
    private static String f23726j = null;

    /* renamed from: k */
    private static String f23727k = null;

    /* renamed from: l */
    private static String f23728l = null;

    /* renamed from: m */
    private static String f23729m = null;

    /* renamed from: n */
    private static String f23730n = null;

    /* renamed from: o */
    private static String f23731o = null;

    /* renamed from: p */
    private static String f23732p = null;

    /* renamed from: q */
    private static String f23733q = null;

    /* renamed from: r */
    private static String f23734r = null;

    /* renamed from: s */
    private static String f23735s = null;

    /* renamed from: t */
    private static String f23736t = null;

    /* renamed from: u */
    private static String f23737u = null;

    /* renamed from: v */
    private static String f23738v = null;

    /* renamed from: w */
    private static String f23739w = null;

    /* renamed from: x */
    private static boolean f23740x = false;

    /* renamed from: y */
    private static boolean f23741y = false;

    /* renamed from: z */
    private static volatile boolean f23742z = false;

    /* renamed from: e */
    public static final Object f23721e = new Object();

    /* renamed from: G */
    private static final Object f23686G = new Object();

    /* renamed from: O */
    private static final Object f23694O = new Object();

    /* renamed from: S */
    private static Runnable f23698S = new RunnableC6397e(101);

    /* renamed from: T */
    private static boolean f23699T = false;

    /* renamed from: U */
    private static long f23700U = 0;

    /* renamed from: V */
    private static final Object f23701V = new Object();

    /* renamed from: W */
    private static long f23702W = 0;

    /* renamed from: X */
    private static boolean f23703X = false;

    /* renamed from: Y */
    private static boolean f23704Y = false;

    /* renamed from: Z */
    private static boolean f23705Z = false;

    /* renamed from: aa */
    private static long f23707aa = 0;

    /* renamed from: ab */
    private static final WeakHashMap<Activity, Integer> f23708ab = new WeakHashMap<>();

    /* renamed from: ac */
    private static boolean f23709ac = false;

    /* renamed from: ad */
    private static String f23710ad = null;

    /* renamed from: ae */
    private static boolean f23711ae = false;

    /* renamed from: af */
    private static boolean f23712af = false;

    /* renamed from: ag */
    private static boolean f23713ag = false;

    /* renamed from: ah */
    private static boolean f23714ah = false;

    /* renamed from: ai */
    private static boolean f23715ai = false;

    /* renamed from: aj */
    private static final Object f23716aj = new Object();

    /* renamed from: ak */
    private static PendingIntent f23717ak = null;

    /* renamed from: A */
    public static boolean m27692A() {
        return f23704Y || !m27729ad();
    }

    /* renamed from: B */
    public static boolean m27693B() {
        return f23704Y && !f23740x;
    }

    /* renamed from: C */
    public static void m27694C() {
        C6398f.m27601a(2, new RunnableC6397e(100));
    }

    /* renamed from: D */
    public static void m27695D() {
        String str;
        if (!f23720d || (str = f23710ad) == null) {
            return;
        }
        JNIBridge.set(129, str);
    }

    /* renamed from: E */
    public static String m27696E() {
        String str = f23710ad;
        return str == null ? "" : str;
    }

    /* renamed from: F */
    public static boolean m27697F() {
        if (!f23711ae) {
            if (!C6399g.m27621a(C6392a.f23600a) && C6392a.f23600a.equals(C6405e.m27879h())) {
                f23712af = true;
                if (f23720d) {
                    JNIBridge.set(2, true);
                }
            }
            f23711ae = true;
        }
        return f23712af;
    }

    /* renamed from: G */
    public static void m27698G() {
        f23713ag = true;
        if (f23720d) {
            JNIBridge.set(34, true);
        }
    }

    /* renamed from: H */
    public static boolean m27699H() {
        return f23713ag;
    }

    /* renamed from: I */
    public static int m27700I() {
        boolean m27712U = m27712U();
        return m27758t() ? m27712U ? 3 : 6 : m27757s() ? m27712U ? 2 : 5 : m27712U ? 4 : 1;
    }

    /* renamed from: J */
    public static int m27701J() {
        boolean m27713V = m27713V();
        boolean m27714W = m27714W();
        boolean m27715X = m27715X();
        if (m27758t()) {
            if (m27713V) {
                return 12;
            }
            if (m27714W) {
                return 14;
            }
            return m27715X ? 16 : 98;
        } else if (!m27757s()) {
            return 1;
        } else {
            if (m27713V) {
                return 11;
            }
            if (m27714W) {
                return 13;
            }
            return m27715X ? 15 : 97;
        }
    }

    /* renamed from: K */
    public static void m27702K() {
        if (f23720d) {
            JNIBridge.nativeSet(27, f23688I, "12", null);
            JNIBridge.set(30, f23691L);
        }
    }

    /* renamed from: L */
    public static boolean m27703L() {
        if (!f23715ai) {
            synchronized (f23716aj) {
                if (!f23715ai) {
                    f23714ah = m27730ae();
                    f23715ai = true;
                }
            }
        }
        return f23714ah;
    }

    /* renamed from: M */
    public static void m27704M() {
        if (C6405e.m27782F() || m27703L() || f23717ak != null || C6411g.m27997h() < 0) {
            return;
        }
        try {
            Context m27607a = C6399g.m27607a();
            Intent launchIntentForPackage = m27607a.getPackageManager().getLaunchIntentForPackage(m27607a.getPackageName());
            launchIntentForPackage.addFlags(335544320);
            f23717ak = PendingIntent.getActivity(m27607a, 0, launchIntentForPackage, 0);
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: N */
    public static boolean m27705N() {
        if (f23717ak == null) {
            C6393a.m27565b("Restart intent is null!");
            return false;
        }
        try {
            C6393a.m27563a("crashsdk", "restarting ...");
            ((AlarmManager) C6399g.m27607a().getSystemService("alarm")).set(1, System.currentTimeMillis() + 200, f23717ak);
            return true;
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return false;
        }
    }

    /* renamed from: Q */
    private static String m27708Q() {
        if (f23726j == null) {
            f23726j = m27739d("ss");
        }
        return f23726j;
    }

    /* renamed from: R */
    private static String m27709R() {
        if (f23728l == null) {
            f23728l = m27739d("ctn");
        }
        return f23728l;
    }

    /* renamed from: S */
    private static String m27710S() {
        if (f23729m == null) {
            f23729m = m27739d("cta");
        }
        return f23729m;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {, blocks: (B:8:0x000d, B:10:0x0011, B:13:0x0013, B:18:0x0057, B:20:0x005b, B:22:0x005f, B:24:0x0063, B:28:0x0079, B:29:0x007b, B:25:0x006b, B:27:0x0071), top: B:7:0x000d }] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m27711T() {
        boolean z;
        if (f23742z || f23741y) {
            return;
        }
        synchronized (f23686G) {
            if (f23742z) {
                return;
            }
            m27743f(C6411g.m27972U());
            String m27754p = m27754p();
            File file = new File(m27731b());
            File file2 = new File(m27709R());
            f23680A = "f".equals(m27754p);
            f23681B = "b".equals(m27754p);
            f23683D = file.exists();
            boolean exists = file2.exists();
            f23684E = exists;
            if (!f23683D && !exists) {
                z = false;
                f23682C = z;
                if (!z && (f23680A || f23681B)) {
                    boolean m27756r = m27756r();
                    f23685F = m27756r;
                    f23682C = m27756r;
                }
                if (m27764z()) {
                    m27717Z();
                }
                f23742z = true;
            }
            z = true;
            f23682C = z;
            if (!z) {
                boolean m27756r2 = m27756r();
                f23685F = m27756r2;
                f23682C = m27756r2;
            }
            if (m27764z()) {
            }
            f23742z = true;
        }
    }

    /* renamed from: U */
    private static boolean m27712U() {
        m27711T();
        return f23682C;
    }

    /* renamed from: V */
    private static boolean m27713V() {
        m27711T();
        return f23683D;
    }

    /* renamed from: W */
    private static boolean m27714W() {
        m27711T();
        return f23684E;
    }

    /* renamed from: X */
    private static boolean m27715X() {
        m27711T();
        return f23685F;
    }

    /* renamed from: Y */
    private static void m27716Y() {
        if (f23720d) {
            JNIBridge.set(26, f23740x);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:13:0x0044). Please submit an issue!!! */
    /* renamed from: Z */
    private static void m27717Z() {
        if (!f23699T) {
            f23699T = true;
            try {
                new File(m27731b()).delete();
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
            try {
                new File(m27709R()).delete();
            } catch (Throwable th2) {
                C6399g.m27616a(th2);
            }
            try {
                if (f23720d) {
                    JNIBridge.cmd(16);
                } else {
                    new File(m27710S()).delete();
                }
            } catch (Throwable th3) {
                C6399g.m27616a(th3);
            }
        }
        Object[] m27727ab = m27727ab();
        if (!m27727ab[0].equals(f23695P) && f23697R == null) {
            m27723a(m27727ab);
            return;
        }
        f23696Q = true;
        m27726aa();
    }

    /* renamed from: a */
    private static Object m27718a(Object obj, Class<?> cls, String str) {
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
            C6399g.m27616a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m27719a() {
        String sb;
        char c;
        String str = f23687H;
        if (str != null) {
            return str;
        }
        String m27879h = C6405e.m27879h();
        if (C6399g.m27621a(m27879h)) {
            sb = "LLUN";
        } else {
            int i = 0;
            if (m27879h.length() > 48) {
                m27879h = m27879h.substring(0, 48);
                i = m27879h.length() - 48;
            }
            StringBuilder sb2 = new StringBuilder();
            byte[] bytes = m27879h.getBytes();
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
        f23687H = sb;
        return f23687H;
    }

    /* renamed from: a */
    public static String m27720a(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(".st");
        if (!f23725i && lastIndexOf < 0) {
            throw new AssertionError();
        }
        String substring = str.substring(0, lastIndexOf);
        if (substring.length() <= 0) {
            return null;
        }
        return substring + ".stcb";
    }

    /* renamed from: a */
    public static void m27721a(int i) {
        Object m27718a;
        Activity activity;
        int i2;
        boolean z = false;
        boolean z2 = true;
        switch (i) {
            case 100:
                Object m27728ac = m27728ac();
                if (m27728ac == null || (m27718a = m27718a(m27728ac, (Class<?>) null, "mActivities")) == null) {
                    return;
                }
                try {
                    boolean z3 = false;
                    for (Map.Entry entry : ((Map) m27718a).entrySet()) {
                        Object value = entry.getValue();
                        if (value != null && (activity = (Activity) m27718a(value, (Class<?>) null, "activity")) != null) {
                            boolean booleanValue = ((Boolean) m27718a(value, (Class<?>) null, "paused")).booleanValue();
                            boolean booleanValue2 = ((Boolean) m27718a(value, (Class<?>) null, "stopped")).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = f23708ab;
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
                    m27735b(z3);
                    return;
                } catch (Throwable th) {
                    C6399g.m27616a(th);
                    return;
                }
            case 101:
                try {
                    if (new File(m27708Q()).exists()) {
                        z2 = false;
                    }
                    f23693N = z2;
                    if (!z2 && !f23696Q) {
                        return;
                    }
                    m27723a(m27727ab());
                    f23696Q = false;
                    return;
                } catch (Throwable th2) {
                    C6399g.m27616a(th2);
                    return;
                }
            case 102:
                C6398f.m27601a(1, new RunnableC6397e(103));
                return;
            case 103:
                try {
                    C6399g.m27618a(new File(m27710S()));
                    return;
                } catch (Throwable th3) {
                    C6399g.m27616a(th3);
                    return;
                }
            case 104:
                C6400h.m27670d();
                C6410f.m27928a(102);
                if (!m27697F()) {
                    return;
                }
                C6405e.m27779C();
                return;
            default:
                if (!f23725i) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    public static void m27722a(boolean z) {
        f23691L = z;
        if (f23720d) {
            JNIBridge.set(30, z);
        }
    }

    /* renamed from: a */
    private static void m27723a(Object[] objArr) {
        f23697R = objArr;
        synchronized (f23694O) {
            String str = (String) objArr[0];
            long longValue = ((Long) objArr[1]).longValue();
            if (longValue < f23700U) {
                C6393a.m27567c("crashsdk", String.format(Locale.US, "Update state generation %d, last is: %d", Long.valueOf(longValue), Long.valueOf(f23700U)));
                return;
            }
            f23700U = longValue;
            String m27708Q = m27708Q();
            if (f23720d) {
                RandomAccessFile randomAccessFile = f23692M;
                if (randomAccessFile != null) {
                    C6399g.m27614a(randomAccessFile);
                    f23692M = null;
                }
                boolean nativeChangeState = JNIBridge.nativeChangeState(m27708Q, str, f23693N);
                f23693N = false;
                if (!nativeChangeState) {
                    C6393a.m27565b("write state failed: " + str);
                }
            } else {
                RandomAccessFile randomAccessFile2 = f23692M;
                if (randomAccessFile2 == null || f23693N) {
                    if (randomAccessFile2 != null) {
                        C6399g.m27614a(randomAccessFile2);
                        f23692M = null;
                    }
                    try {
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(m27708Q, "rw");
                        f23692M = randomAccessFile3;
                        randomAccessFile3.seek(0L);
                        f23693N = false;
                    } catch (Exception e) {
                        C6399g.m27616a(e);
                    }
                }
                try {
                    f23692M.write(str.getBytes());
                    f23692M.seek(0L);
                } catch (Exception e2) {
                    C6399g.m27616a(e2);
                }
            }
            f23695P = str;
            f23697R = null;
        }
    }

    /* renamed from: a */
    public static boolean m27724a(Context context) {
        try {
            ((Application) context).registerActivityLifecycleCallbacks(new C6403c());
            if (!C6411g.m27961J()) {
                return true;
            }
            m27694C();
            return true;
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m27725a(Object obj, String str, RunnableC6397e runnableC6397e) {
        FileChannel fileChannel;
        boolean z;
        synchronized (obj) {
            FileChannel fileChannel2 = null;
            r1 = null;
            FileLock lock = null;
            fileChannel2 = null;
            boolean z2 = false;
            if (f23720d) {
                int nativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (nativeOpenFile < 0) {
                    C6393a.m27564a("crashsdk", "Can not open file: " + str, null);
                    return false;
                }
                boolean nativeLockFile = JNIBridge.nativeLockFile(nativeOpenFile, true);
                try {
                    z = runnableC6397e.mo23362a();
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
                        C6399g.m27616a(e);
                    }
                }
                try {
                    try {
                        fileChannel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Exception e2) {
                        try {
                            C6399g.m27616a(e2);
                            fileChannel = null;
                        } catch (Exception e3) {
                            e = e3;
                            C6399g.m27616a(e);
                            C6399g.m27614a(fileChannel2);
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
                                    C6399g.m27616a(e4);
                                } catch (Exception e5) {
                                    e = e5;
                                    fileChannel2 = fileChannel;
                                    C6399g.m27616a(e);
                                    C6399g.m27614a(fileChannel2);
                                    z = z2;
                                    return z;
                                }
                            }
                        } catch (Throwable th) {
                            fileChannel2 = fileChannel;
                            th = th;
                            C6399g.m27614a(fileChannel2);
                            throw th;
                        }
                    }
                    try {
                        z2 = runnableC6397e.mo23362a();
                        C6399g.m27614a(fileChannel);
                        z = z2;
                    } finally {
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (Exception e6) {
                                C6399g.m27616a(e6);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C6399g.m27614a(fileChannel2);
                    throw th;
                }
            }
            return z;
        }
    }

    /* renamed from: aa */
    private static void m27726aa() {
        if (!C6398f.m27604b(f23698S)) {
            C6398f.m27601a(1, f23698S);
            return;
        }
        Object[] objArr = f23697R;
        if (objArr != null && m27727ab()[0].equals(objArr[0])) {
            return;
        }
        C6398f.m27600a(f23698S);
        C6398f.m27601a(1, f23698S);
    }

    /* renamed from: ab */
    private static Object[] m27727ab() {
        synchronized (f23701V) {
            long j = f23702W + 1;
            f23702W = j;
            if (f23740x) {
                return new Object[]{"e", Long.valueOf(j)};
            } else if (m27693B()) {
                return new Object[]{"f", Long.valueOf(f23702W)};
            } else {
                return new Object[]{"b", Long.valueOf(f23702W)};
            }
        }
    }

    /* renamed from: ac */
    private static Object m27728ac() {
        Object m27718a;
        Object m27718a2 = m27718a((Application) C6399g.m27607a(), Application.class, "mLoadedApk");
        if (m27718a2 == null || (m27718a = m27718a(m27718a2, (Class<?>) null, "mActivityThread")) == null) {
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    return declaredMethod.invoke(null, new Object[0]);
                }
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
            return null;
        }
        return m27718a;
    }

    /* renamed from: ad */
    private static boolean m27729ad() {
        String m27608a = C6399g.m27608a(new File("/proc/self/cgroup"), (int) IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, false);
        if (C6399g.m27621a(m27608a)) {
            return false;
        }
        return m27608a.contains("/bg_non_interactive") || m27608a.contains("/background");
    }

    /* renamed from: ae */
    private static boolean m27730ae() {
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
            C6399g.m27616a(th);
        }
        int myUid = Process.myUid() % 100000;
        return myUid >= 99000 && myUid <= 99999;
    }

    /* renamed from: b */
    public static String m27731b() {
        if (f23727k == null) {
            f23727k = m27739d("ctj");
        }
        return f23727k;
    }

    /* renamed from: b */
    public static String m27732b(String str) {
        return "debug.crs." + str;
    }

    /* renamed from: b */
    public static void m27733b(int i) {
        f23688I = i;
        m27702K();
    }

    /* renamed from: b */
    public static void m27734b(Context context) {
        C6393a.m27562a("Restart APP");
        if (context == null) {
            return;
        }
        if (f23732p == null) {
            f23732p = m27739d("rt");
        }
        File file = new File(f23732p);
        long j = -1;
        try {
            j = Long.parseLong(C6399g.m27631d(file));
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        boolean z = false;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        if (C6411g.m27997h() >= 0 && (j <= 0 || currentTimeMillis - j > C6411g.m27997h())) {
            m27743f(C6411g.m27972U());
            C6399g.m27619a(file, String.valueOf(currentTimeMillis));
            z = true;
        }
        C6393a.m27562a("lastTime: " + j + ", currentTime: " + currentTimeMillis + ", needRestart: " + z);
        if (!z) {
            return;
        }
        try {
            C6404d.m27772a(true);
        } catch (Throwable th2) {
            C6399g.m27616a(th2);
        }
        m27705N();
    }

    /* renamed from: b */
    public static void m27735b(boolean z) {
        if (C6405e.m27904u()) {
            return;
        }
        if (z && f23740x) {
            if (C6411g.m27964M()) {
                Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }
            f23740x = false;
            m27716Y();
        }
        boolean z2 = C6405e.m27782F() || m27703L();
        long currentTimeMillis = System.currentTimeMillis();
        if (f23703X && !f23704Y && z) {
            long j = f23707aa;
            if (j != 0 && !z2 && currentTimeMillis - j > 1800000) {
                C6398f.m27602a(1, new RunnableC6397e(104), 1000L);
            }
        }
        f23707aa = currentTimeMillis;
        f23704Y = z;
        if (z) {
            f23703X = true;
        }
        if (f23720d) {
            JNIBridge.nativeSetForeground(z);
        }
        if (f23740x || z2) {
            return;
        }
        m27711T();
        m27717Z();
        if (z) {
            C6392a.m27541a(false);
            if (!f23705Z) {
                C6405e.m27778B();
                f23705Z = true;
            }
        }
        if (!f23693N) {
            m27726aa();
        }
        C6405e.m27854c(z);
    }

    /* renamed from: c */
    public static String m27736c() {
        if (f23730n == null) {
            f23730n = m27739d("st");
        }
        return f23730n;
    }

    /* renamed from: c */
    public static boolean m27738c(int i) {
        return (i & f23688I) != 0;
    }

    /* renamed from: d */
    private static String m27739d(String str) {
        return C6411g.m27972U() + m27719a() + "." + str;
    }

    /* renamed from: d */
    public static File[] m27740d() {
        return m27742e(".st");
    }

    /* renamed from: e */
    public static String m27741e() {
        if (f23731o == null) {
            f23731o = m27739d("stcb");
        }
        return f23731o;
    }

    /* renamed from: e */
    private static File[] m27742e(String str) {
        if (f23725i || str.length() > 0) {
            File[] listFiles = new File(C6411g.m27972U()).listFiles();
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
    private static boolean m27743f(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        C6393a.m27564a("crashsdk", "Crash log directory was placed by a file!", null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    /* renamed from: f */
    public static File[] m27744f() {
        return m27742e(".stcb");
    }

    /* renamed from: g */
    public static String m27745g() {
        if (f23738v == null) {
            f23738v = m27739d("bati");
        }
        return f23738v;
    }

    /* renamed from: h */
    public static String m27746h() {
        if (f23739w == null) {
            f23739w = m27739d("hdr");
        }
        return f23739w;
    }

    /* renamed from: i */
    public static String m27747i() {
        if (f23733q == null) {
            f23733q = C6411g.m27972U() + "up";
        }
        return f23733q;
    }

    /* renamed from: j */
    public static String m27748j() {
        if (f23734r == null) {
            f23734r = C6411g.m27972U() + "authu";
        }
        return f23734r;
    }

    /* renamed from: k */
    public static String m27749k() {
        if (f23735s == null) {
            f23735s = C6411g.m27972U() + "statu";
        }
        return f23735s;
    }

    /* renamed from: l */
    public static String m27750l() {
        if (f23736t == null) {
            f23736t = C6411g.m27972U() + "poli";
        }
        return f23736t;
    }

    /* renamed from: m */
    public static String m27751m() {
        if (f23737u == null) {
            f23737u = C6411g.m27972U() + "ver";
        }
        return f23737u;
    }

    /* renamed from: n */
    public static String m27752n() {
        return C6411g.m27972U() + "bvu";
    }

    /* renamed from: o */
    public static String m27753o() {
        return C6411g.m27972U() + "fds";
    }

    /* renamed from: p */
    public static String m27754p() {
        return C6399g.m27608a(new File(m27708Q()), 8, false);
    }

    /* renamed from: q */
    public static boolean m27755q() {
        return f23741y;
    }

    /* renamed from: r */
    public static boolean m27756r() {
        if (!f23689J) {
            f23690K = f23720d ? JNIBridge.cmd(15) == 1 : new File(m27710S()).exists();
            f23689J = true;
        }
        return f23690K;
    }

    /* renamed from: s */
    public static boolean m27757s() {
        m27711T();
        return f23680A;
    }

    /* renamed from: t */
    public static boolean m27758t() {
        m27711T();
        return f23681B;
    }

    /* renamed from: u */
    public static boolean m27759u() {
        return f23740x;
    }

    /* renamed from: v */
    public static void m27760v() {
        boolean z;
        m27743f(C6411g.m27972U());
        f23741y = true;
        f23680A = false;
        f23681B = false;
        f23682C = false;
        f23683D = false;
        f23684E = false;
        f23685F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {"up", "authu", "statu", "poli"};
        File[] listFiles = new File(C6411g.m27972U()).listFiles();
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
                    C6393a.m27563a("crashsdk", "delete file: " + file.getPath());
                    C6399g.m27618a(file);
                }
            }
        }
        m27717Z();
    }

    /* renamed from: w */
    public static void m27761w() {
        if (f23740x) {
            return;
        }
        f23740x = true;
        if (m27703L() || C6405e.m27904u()) {
            return;
        }
        m27743f(C6411g.m27972U());
        m27716Y();
        m27717Z();
    }

    /* renamed from: x */
    public static boolean m27762x() {
        return m27743f(C6411g.m27972U());
    }

    /* renamed from: y */
    public static boolean m27763y() {
        return m27743f(C6411g.m27973V());
    }

    /* renamed from: z */
    public static boolean m27764z() {
        return f23703X || !m27729ad();
    }
}
