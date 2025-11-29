package com.p385uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6767f;
import com.p385uc.crashsdk.p386a.C6768g;
import com.p385uc.crashsdk.p386a.C6769h;
import com.p385uc.crashsdk.p386a.RunnableC6766e;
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
public class C6771b {

    /* renamed from: A */
    private static boolean f26595A = false;

    /* renamed from: B */
    private static boolean f26596B = false;

    /* renamed from: C */
    private static boolean f26597C = false;

    /* renamed from: D */
    private static boolean f26598D = false;

    /* renamed from: E */
    private static boolean f26599E = false;

    /* renamed from: F */
    private static boolean f26600F = false;

    /* renamed from: H */
    private static String f26602H = null;

    /* renamed from: I */
    private static int f26603I = 0;

    /* renamed from: J */
    private static boolean f26604J = false;

    /* renamed from: K */
    private static boolean f26605K = false;

    /* renamed from: L */
    private static boolean f26606L = true;

    /* renamed from: M */
    private static RandomAccessFile f26607M = null;

    /* renamed from: N */
    private static boolean f26608N = false;

    /* renamed from: P */
    private static String f26610P = null;

    /* renamed from: Q */
    private static boolean f26611Q = false;

    /* renamed from: R */
    private static volatile Object[] f26612R = null;

    /* renamed from: a */
    public static boolean f26621a = false;

    /* renamed from: b */
    public static boolean f26633b = false;

    /* renamed from: c */
    public static boolean f26634c = false;

    /* renamed from: d */
    public static boolean f26635d = false;

    /* renamed from: f */
    public static boolean f26637f = false;

    /* renamed from: g */
    public static boolean f26638g = true;

    /* renamed from: h */
    public static boolean f26639h = false;

    /* renamed from: i */
    static final /* synthetic */ boolean f26640i = true;

    /* renamed from: j */
    private static String f26641j = null;

    /* renamed from: k */
    private static String f26642k = null;

    /* renamed from: l */
    private static String f26643l = null;

    /* renamed from: m */
    private static String f26644m = null;

    /* renamed from: n */
    private static String f26645n = null;

    /* renamed from: o */
    private static String f26646o = null;

    /* renamed from: p */
    private static String f26647p = null;

    /* renamed from: q */
    private static String f26648q = null;

    /* renamed from: r */
    private static String f26649r = null;

    /* renamed from: s */
    private static String f26650s = null;

    /* renamed from: t */
    private static String f26651t = null;

    /* renamed from: u */
    private static String f26652u = null;

    /* renamed from: v */
    private static String f26653v = null;

    /* renamed from: w */
    private static String f26654w = null;

    /* renamed from: x */
    private static boolean f26655x = false;

    /* renamed from: y */
    private static boolean f26656y = false;

    /* renamed from: z */
    private static volatile boolean f26657z = false;

    /* renamed from: e */
    public static final Object f26636e = new Object();

    /* renamed from: G */
    private static final Object f26601G = new Object();

    /* renamed from: O */
    private static final Object f26609O = new Object();

    /* renamed from: S */
    private static Runnable f26613S = new RunnableC6766e(101);

    /* renamed from: T */
    private static boolean f26614T = false;

    /* renamed from: U */
    private static long f26615U = 0;

    /* renamed from: V */
    private static final Object f26616V = new Object();

    /* renamed from: W */
    private static long f26617W = 0;

    /* renamed from: X */
    private static boolean f26618X = false;

    /* renamed from: Y */
    private static boolean f26619Y = false;

    /* renamed from: Z */
    private static boolean f26620Z = false;

    /* renamed from: aa */
    private static long f26622aa = 0;

    /* renamed from: ab */
    private static final WeakHashMap<Activity, Integer> f26623ab = new WeakHashMap<>();

    /* renamed from: ac */
    private static boolean f26624ac = false;

    /* renamed from: ad */
    private static String f26625ad = null;

    /* renamed from: ae */
    private static boolean f26626ae = false;

    /* renamed from: af */
    private static boolean f26627af = false;

    /* renamed from: ag */
    private static boolean f26628ag = false;

    /* renamed from: ah */
    private static boolean f26629ah = false;

    /* renamed from: ai */
    private static boolean f26630ai = false;

    /* renamed from: aj */
    private static final Object f26631aj = new Object();

    /* renamed from: ak */
    private static PendingIntent f26632ak = null;

    /* renamed from: A */
    public static boolean m4541A() {
        return f26619Y || !m4504ad();
    }

    /* renamed from: B */
    public static boolean m4540B() {
        return f26619Y && !f26655x;
    }

    /* renamed from: C */
    public static void m4539C() {
        C6767f.m4634a(2, new RunnableC6766e(100));
    }

    /* renamed from: D */
    public static void m4538D() {
        String str;
        if (!f26635d || (str = f26625ad) == null) {
            return;
        }
        JNIBridge.set(129, str);
    }

    /* renamed from: E */
    public static String m4537E() {
        String str = f26625ad;
        return str == null ? "" : str;
    }

    /* renamed from: F */
    public static boolean m4536F() {
        if (!f26626ae) {
            if (!C6768g.m4617a(C6761a.f26515a) && C6761a.f26515a.equals(C6774e.m4355h())) {
                f26627af = true;
                if (f26635d) {
                    JNIBridge.set(2, true);
                }
            }
            f26626ae = true;
        }
        return f26627af;
    }

    /* renamed from: G */
    public static void m4535G() {
        f26628ag = true;
        if (f26635d) {
            JNIBridge.set(34, true);
        }
    }

    /* renamed from: H */
    public static boolean m4534H() {
        return f26628ag;
    }

    /* renamed from: I */
    public static int m4533I() {
        boolean m4521U = m4521U();
        return m4475t() ? m4521U ? 3 : 6 : m4476s() ? m4521U ? 2 : 5 : m4521U ? 4 : 1;
    }

    /* renamed from: J */
    public static int m4532J() {
        boolean m4520V = m4520V();
        boolean m4519W = m4519W();
        boolean m4518X = m4518X();
        if (m4475t()) {
            if (m4520V) {
                return 12;
            }
            if (m4519W) {
                return 14;
            }
            return m4518X ? 16 : 98;
        } else if (!m4476s()) {
            return 1;
        } else {
            if (m4520V) {
                return 11;
            }
            if (m4519W) {
                return 13;
            }
            return m4518X ? 15 : 97;
        }
    }

    /* renamed from: K */
    public static void m4531K() {
        if (f26635d) {
            JNIBridge.nativeSet(27, f26603I, "12", null);
            JNIBridge.set(30, f26606L);
        }
    }

    /* renamed from: L */
    public static boolean m4530L() {
        if (!f26630ai) {
            synchronized (f26631aj) {
                if (!f26630ai) {
                    f26629ah = m4503ae();
                    f26630ai = true;
                }
            }
        }
        return f26629ah;
    }

    /* renamed from: M */
    public static void m4529M() {
        if (C6774e.m4451F() || m4530L() || f26632ak != null || C6780g.m4236h() < 0) {
            return;
        }
        try {
            Context m4627a = C6768g.m4627a();
            Intent launchIntentForPackage = m4627a.getPackageManager().getLaunchIntentForPackage(m4627a.getPackageName());
            launchIntentForPackage.addFlags(335544320);
            f26632ak = PendingIntent.getActivity(m4627a, 0, launchIntentForPackage, 0);
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
    }

    /* renamed from: N */
    public static boolean m4528N() {
        if (f26632ak == null) {
            C6762a.m4668b("Restart intent is null!");
            return false;
        }
        try {
            C6762a.m4670a("crashsdk", "restarting ...");
            ((AlarmManager) C6768g.m4627a().getSystemService("alarm")).set(1, System.currentTimeMillis() + 200, f26632ak);
            return true;
        } catch (Throwable th) {
            C6768g.m4613a(th);
            return false;
        }
    }

    /* renamed from: Q */
    private static String m4525Q() {
        if (f26641j == null) {
            f26641j = m4493d("ss");
        }
        return f26641j;
    }

    /* renamed from: R */
    private static String m4524R() {
        if (f26643l == null) {
            f26643l = m4493d("ctn");
        }
        return f26643l;
    }

    /* renamed from: S */
    private static String m4523S() {
        if (f26644m == null) {
            f26644m = m4493d("cta");
        }
        return f26644m;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #1 {, blocks: (B:8:0x000d, B:10:0x0011, B:13:0x0013, B:18:0x0057, B:20:0x005b, B:22:0x005f, B:24:0x0063, B:28:0x0079, B:29:0x007b, B:25:0x006b, B:27:0x0071), top: B:7:0x000d }] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m4522T() {
        boolean z;
        if (f26657z || f26656y) {
            return;
        }
        synchronized (f26601G) {
            if (f26657z) {
                return;
            }
            m4489f(C6780g.m4261U());
            String m4479p = m4479p();
            File file = new File(m4502b());
            File file2 = new File(m4524R());
            f26595A = "f".equals(m4479p);
            f26596B = "b".equals(m4479p);
            f26598D = file.exists();
            boolean exists = file2.exists();
            f26599E = exists;
            if (!f26598D && !exists) {
                z = false;
                f26597C = z;
                if (!z && (f26595A || f26596B)) {
                    boolean m4477r = m4477r();
                    f26600F = m4477r;
                    f26597C = m4477r;
                }
                if (m4469z()) {
                    m4516Z();
                }
                f26657z = true;
            }
            z = true;
            f26597C = z;
            if (!z) {
                boolean m4477r2 = m4477r();
                f26600F = m4477r2;
                f26597C = m4477r2;
            }
            if (m4469z()) {
            }
            f26657z = true;
        }
    }

    /* renamed from: U */
    private static boolean m4521U() {
        m4522T();
        return f26597C;
    }

    /* renamed from: V */
    private static boolean m4520V() {
        m4522T();
        return f26598D;
    }

    /* renamed from: W */
    private static boolean m4519W() {
        m4522T();
        return f26599E;
    }

    /* renamed from: X */
    private static boolean m4518X() {
        m4522T();
        return f26600F;
    }

    /* renamed from: Y */
    private static void m4517Y() {
        if (f26635d) {
            JNIBridge.set(26, f26655x);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:13:0x0044). Please submit an issue!!! */
    /* renamed from: Z */
    private static void m4516Z() {
        if (!f26614T) {
            f26614T = true;
            try {
                new File(m4502b()).delete();
            } catch (Throwable th) {
                C6768g.m4613a(th);
            }
            try {
                new File(m4524R()).delete();
            } catch (Throwable th2) {
                C6768g.m4613a(th2);
            }
            try {
                if (f26635d) {
                    JNIBridge.cmd(16);
                } else {
                    new File(m4523S()).delete();
                }
            } catch (Throwable th3) {
                C6768g.m4613a(th3);
            }
        }
        Object[] m4506ab = m4506ab();
        if (!m4506ab[0].equals(f26610P) && f26612R == null) {
            m4508a(m4506ab);
            return;
        }
        f26611Q = true;
        m4507aa();
    }

    /* renamed from: a */
    private static Object m4512a(Object obj, Class<?> cls, String str) {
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
            C6768g.m4613a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static String m4515a() {
        String sb;
        char c;
        String str = f26602H;
        if (str != null) {
            return str;
        }
        String m4355h = C6774e.m4355h();
        if (C6768g.m4617a(m4355h)) {
            sb = "LLUN";
        } else {
            int i = 0;
            if (m4355h.length() > 48) {
                m4355h = m4355h.substring(0, 48);
                i = m4355h.length() - 48;
            }
            StringBuilder sb2 = new StringBuilder();
            byte[] bytes = m4355h.getBytes();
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
        f26602H = sb;
        return f26602H;
    }

    /* renamed from: a */
    public static String m4510a(String str) {
        if (str == null || str.length() <= 0 || !str.endsWith(".st")) {
            return null;
        }
        int lastIndexOf = str.lastIndexOf(".st");
        if (!f26640i && lastIndexOf < 0) {
            throw new AssertionError();
        }
        String substring = str.substring(0, lastIndexOf);
        if (substring.length() <= 0) {
            return null;
        }
        return substring + ".stcb";
    }

    /* renamed from: a */
    public static void m4514a(int i) {
        Object m4512a;
        Activity activity;
        int i2;
        boolean z = false;
        boolean z2 = true;
        switch (i) {
            case 100:
                Object m4505ac = m4505ac();
                if (m4505ac == null || (m4512a = m4512a(m4505ac, (Class<?>) null, "mActivities")) == null) {
                    return;
                }
                try {
                    boolean z3 = false;
                    for (Map.Entry entry : ((Map) m4512a).entrySet()) {
                        Object value = entry.getValue();
                        if (value != null && (activity = (Activity) m4512a(value, (Class<?>) null, "activity")) != null) {
                            boolean booleanValue = ((Boolean) m4512a(value, (Class<?>) null, "paused")).booleanValue();
                            boolean booleanValue2 = ((Boolean) m4512a(value, (Class<?>) null, "stopped")).booleanValue();
                            WeakHashMap<Activity, Integer> weakHashMap = f26623ab;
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
                    m4498b(z3);
                    return;
                } catch (Throwable th) {
                    C6768g.m4613a(th);
                    return;
                }
            case 101:
                try {
                    if (new File(m4525Q()).exists()) {
                        z2 = false;
                    }
                    f26608N = z2;
                    if (!z2 && !f26611Q) {
                        return;
                    }
                    m4508a(m4506ab());
                    f26611Q = false;
                    return;
                } catch (Throwable th2) {
                    C6768g.m4613a(th2);
                    return;
                }
            case 102:
                C6767f.m4634a(1, new RunnableC6766e(103));
                return;
            case 103:
                try {
                    C6768g.m4623a(new File(m4523S()));
                    return;
                } catch (Throwable th3) {
                    C6768g.m4613a(th3);
                    return;
                }
            case 104:
                C6769h.m4563d();
                C6779f.m4309a(102);
                if (!m4536F()) {
                    return;
                }
                C6774e.m4454C();
                return;
            default:
                if (!f26640i) {
                    throw new AssertionError();
                }
                return;
        }
    }

    /* renamed from: a */
    public static void m4509a(boolean z) {
        f26606L = z;
        if (f26635d) {
            JNIBridge.set(30, z);
        }
    }

    /* renamed from: a */
    private static void m4508a(Object[] objArr) {
        f26612R = objArr;
        synchronized (f26609O) {
            String str = (String) objArr[0];
            long longValue = ((Long) objArr[1]).longValue();
            if (longValue < f26615U) {
                C6762a.m4666c("crashsdk", String.format(Locale.US, "Update state generation %d, last is: %d", Long.valueOf(longValue), Long.valueOf(f26615U)));
                return;
            }
            f26615U = longValue;
            String m4525Q = m4525Q();
            if (f26635d) {
                RandomAccessFile randomAccessFile = f26607M;
                if (randomAccessFile != null) {
                    C6768g.m4624a(randomAccessFile);
                    f26607M = null;
                }
                boolean nativeChangeState = JNIBridge.nativeChangeState(m4525Q, str, f26608N);
                f26608N = false;
                if (!nativeChangeState) {
                    C6762a.m4668b("write state failed: " + str);
                }
            } else {
                RandomAccessFile randomAccessFile2 = f26607M;
                if (randomAccessFile2 == null || f26608N) {
                    if (randomAccessFile2 != null) {
                        C6768g.m4624a(randomAccessFile2);
                        f26607M = null;
                    }
                    try {
                        RandomAccessFile randomAccessFile3 = new RandomAccessFile(m4525Q, "rw");
                        f26607M = randomAccessFile3;
                        randomAccessFile3.seek(0L);
                        f26608N = false;
                    } catch (Exception e) {
                        C6768g.m4613a(e);
                    }
                }
                try {
                    f26607M.write(str.getBytes());
                    f26607M.seek(0L);
                } catch (Exception e2) {
                    C6768g.m4613a(e2);
                }
            }
            f26610P = str;
            f26612R = null;
        }
    }

    /* renamed from: a */
    public static boolean m4513a(Context context) {
        try {
            ((Application) context).registerActivityLifecycleCallbacks(new C6772c());
            if (!C6780g.m4272J()) {
                return true;
            }
            m4539C();
            return true;
        } catch (Throwable th) {
            C6768g.m4613a(th);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m4511a(Object obj, String str, RunnableC6766e runnableC6766e) {
        FileChannel fileChannel;
        boolean z;
        synchronized (obj) {
            FileChannel fileChannel2 = null;
            r1 = null;
            FileLock lock = null;
            fileChannel2 = null;
            boolean z2 = false;
            if (f26635d) {
                int nativeOpenFile = JNIBridge.nativeOpenFile(str);
                if (nativeOpenFile < 0) {
                    C6762a.m4669a("crashsdk", "Can not open file: " + str, null);
                    return false;
                }
                boolean nativeLockFile = JNIBridge.nativeLockFile(nativeOpenFile, true);
                try {
                    z = runnableC6766e.m4637a();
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
                        C6768g.m4613a(e);
                    }
                }
                try {
                    try {
                        fileChannel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Exception e2) {
                        try {
                            C6768g.m4613a(e2);
                            fileChannel = null;
                        } catch (Exception e3) {
                            e = e3;
                            C6768g.m4613a(e);
                            C6768g.m4624a(fileChannel2);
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
                                    C6768g.m4613a(e4);
                                } catch (Exception e5) {
                                    e = e5;
                                    fileChannel2 = fileChannel;
                                    C6768g.m4613a(e);
                                    C6768g.m4624a(fileChannel2);
                                    z = z2;
                                    return z;
                                }
                            }
                        } catch (Throwable th) {
                            fileChannel2 = fileChannel;
                            th = th;
                            C6768g.m4624a(fileChannel2);
                            throw th;
                        }
                    }
                    try {
                        z2 = runnableC6766e.m4637a();
                        C6768g.m4624a(fileChannel);
                        z = z2;
                    } finally {
                        if (lock != null) {
                            try {
                                lock.release();
                            } catch (Exception e6) {
                                C6768g.m4613a(e6);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C6768g.m4624a(fileChannel2);
                    throw th;
                }
            }
            return z;
        }
    }

    /* renamed from: aa */
    private static void m4507aa() {
        if (!C6767f.m4629b(f26613S)) {
            C6767f.m4634a(1, f26613S);
            return;
        }
        Object[] objArr = f26612R;
        if (objArr != null && m4506ab()[0].equals(objArr[0])) {
            return;
        }
        C6767f.m4631a(f26613S);
        C6767f.m4634a(1, f26613S);
    }

    /* renamed from: ab */
    private static Object[] m4506ab() {
        synchronized (f26616V) {
            long j = f26617W + 1;
            f26617W = j;
            if (f26655x) {
                return new Object[]{"e", Long.valueOf(j)};
            } else if (m4540B()) {
                return new Object[]{"f", Long.valueOf(f26617W)};
            } else {
                return new Object[]{"b", Long.valueOf(f26617W)};
            }
        }
    }

    /* renamed from: ac */
    private static Object m4505ac() {
        Object m4512a;
        Object m4512a2 = m4512a((Application) C6768g.m4627a(), Application.class, "mLoadedApk");
        if (m4512a2 == null || (m4512a = m4512a(m4512a2, (Class<?>) null, "mActivityThread")) == null) {
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentActivityThread", new Class[0]);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    return declaredMethod.invoke(null, new Object[0]);
                }
            } catch (Throwable th) {
                C6768g.m4613a(th);
            }
            return null;
        }
        return m4512a;
    }

    /* renamed from: ad */
    private static boolean m4504ad() {
        String m4621a = C6768g.m4621a(new File("/proc/self/cgroup"), (int) IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, false);
        if (C6768g.m4617a(m4621a)) {
            return false;
        }
        return m4621a.contains("/bg_non_interactive") || m4621a.contains("/background");
    }

    /* renamed from: ae */
    private static boolean m4503ae() {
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
            C6768g.m4613a(th);
        }
        int myUid = Process.myUid() % 100000;
        return myUid >= 99000 && myUid <= 99999;
    }

    /* renamed from: b */
    public static String m4502b() {
        if (f26642k == null) {
            f26642k = m4493d("ctj");
        }
        return f26642k;
    }

    /* renamed from: b */
    public static String m4499b(String str) {
        return "debug.crs." + str;
    }

    /* renamed from: b */
    public static void m4501b(int i) {
        f26603I = i;
        m4531K();
    }

    /* renamed from: b */
    public static void m4500b(Context context) {
        C6762a.m4671a("Restart APP");
        if (context == null) {
            return;
        }
        if (f26647p == null) {
            f26647p = m4493d("rt");
        }
        File file = new File(f26647p);
        long j = -1;
        try {
            j = Long.parseLong(C6768g.m4602d(file));
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
        boolean z = false;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        if (C6780g.m4236h() >= 0 && (j <= 0 || currentTimeMillis - j > C6780g.m4236h())) {
            m4489f(C6780g.m4261U());
            C6768g.m4619a(file, String.valueOf(currentTimeMillis));
            z = true;
        }
        C6762a.m4671a("lastTime: " + j + ", currentTime: " + currentTimeMillis + ", needRestart: " + z);
        if (!z) {
            return;
        }
        try {
            C6773d.m4460a(true);
        } catch (Throwable th2) {
            C6768g.m4613a(th2);
        }
        m4528N();
    }

    /* renamed from: b */
    public static void m4498b(boolean z) {
        if (C6774e.m4328u()) {
            return;
        }
        if (z && f26655x) {
            if (C6780g.m4269M()) {
                Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }
            f26655x = false;
            m4517Y();
        }
        boolean z2 = C6774e.m4451F() || m4530L();
        long currentTimeMillis = System.currentTimeMillis();
        if (f26618X && !f26619Y && z) {
            long j = f26622aa;
            if (j != 0 && !z2 && currentTimeMillis - j > 1800000) {
                C6767f.m4633a(1, new RunnableC6766e(104), 1000L);
            }
        }
        f26622aa = currentTimeMillis;
        f26619Y = z;
        if (z) {
            f26618X = true;
        }
        if (f26635d) {
            JNIBridge.nativeSetForeground(z);
        }
        if (f26655x || z2) {
            return;
        }
        m4522T();
        m4516Z();
        if (z) {
            C6761a.m4692a(false);
            if (!f26620Z) {
                C6774e.m4455B();
                f26620Z = true;
            }
        }
        if (!f26608N) {
            m4507aa();
        }
        C6774e.m4377c(z);
    }

    /* renamed from: c */
    public static String m4497c() {
        if (f26645n == null) {
            f26645n = m4493d("st");
        }
        return f26645n;
    }

    /* renamed from: c */
    public static boolean m4496c(int i) {
        return (i & f26603I) != 0;
    }

    /* renamed from: d */
    private static String m4493d(String str) {
        return C6780g.m4261U() + m4515a() + "." + str;
    }

    /* renamed from: d */
    public static File[] m4494d() {
        return m4491e(".st");
    }

    /* renamed from: e */
    public static String m4492e() {
        if (f26646o == null) {
            f26646o = m4493d("stcb");
        }
        return f26646o;
    }

    /* renamed from: e */
    private static File[] m4491e(String str) {
        if (f26640i || str.length() > 0) {
            File[] listFiles = new File(C6780g.m4261U()).listFiles();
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
    private static boolean m4489f(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return true;
        }
        C6762a.m4669a("crashsdk", "Crash log directory was placed by a file!", null);
        if (!file.delete()) {
            return false;
        }
        file.mkdirs();
        return true;
    }

    /* renamed from: f */
    public static File[] m4490f() {
        return m4491e(".stcb");
    }

    /* renamed from: g */
    public static String m4488g() {
        if (f26653v == null) {
            f26653v = m4493d("bati");
        }
        return f26653v;
    }

    /* renamed from: h */
    public static String m4487h() {
        if (f26654w == null) {
            f26654w = m4493d("hdr");
        }
        return f26654w;
    }

    /* renamed from: i */
    public static String m4486i() {
        if (f26648q == null) {
            f26648q = C6780g.m4261U() + "up";
        }
        return f26648q;
    }

    /* renamed from: j */
    public static String m4485j() {
        if (f26649r == null) {
            f26649r = C6780g.m4261U() + "authu";
        }
        return f26649r;
    }

    /* renamed from: k */
    public static String m4484k() {
        if (f26650s == null) {
            f26650s = C6780g.m4261U() + "statu";
        }
        return f26650s;
    }

    /* renamed from: l */
    public static String m4483l() {
        if (f26651t == null) {
            f26651t = C6780g.m4261U() + "poli";
        }
        return f26651t;
    }

    /* renamed from: m */
    public static String m4482m() {
        if (f26652u == null) {
            f26652u = C6780g.m4261U() + "ver";
        }
        return f26652u;
    }

    /* renamed from: n */
    public static String m4481n() {
        return C6780g.m4261U() + "bvu";
    }

    /* renamed from: o */
    public static String m4480o() {
        return C6780g.m4261U() + "fds";
    }

    /* renamed from: p */
    public static String m4479p() {
        return C6768g.m4621a(new File(m4525Q()), 8, false);
    }

    /* renamed from: q */
    public static boolean m4478q() {
        return f26656y;
    }

    /* renamed from: r */
    public static boolean m4477r() {
        if (!f26604J) {
            f26605K = f26635d ? JNIBridge.cmd(15) == 1 : new File(m4523S()).exists();
            f26604J = true;
        }
        return f26605K;
    }

    /* renamed from: s */
    public static boolean m4476s() {
        m4522T();
        return f26595A;
    }

    /* renamed from: t */
    public static boolean m4475t() {
        m4522T();
        return f26596B;
    }

    /* renamed from: u */
    public static boolean m4474u() {
        return f26655x;
    }

    /* renamed from: v */
    public static void m4473v() {
        boolean z;
        m4489f(C6780g.m4261U());
        f26656y = true;
        f26595A = false;
        f26596B = false;
        f26597C = false;
        f26598D = false;
        f26599E = false;
        f26600F = false;
        String[] strArr = {".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"};
        String[] strArr2 = {"up", "authu", "statu", "poli"};
        File[] listFiles = new File(C6780g.m4261U()).listFiles();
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
                    C6762a.m4670a("crashsdk", "delete file: " + file.getPath());
                    C6768g.m4623a(file);
                }
            }
        }
        m4516Z();
    }

    /* renamed from: w */
    public static void m4472w() {
        if (f26655x) {
            return;
        }
        f26655x = true;
        if (m4530L() || C6774e.m4328u()) {
            return;
        }
        m4489f(C6780g.m4261U());
        m4517Y();
        m4516Z();
    }

    /* renamed from: x */
    public static boolean m4471x() {
        return m4489f(C6780g.m4261U());
    }

    /* renamed from: y */
    public static boolean m4470y() {
        return m4489f(C6780g.m4260V());
    }

    /* renamed from: z */
    public static boolean m4469z() {
        return f26618X || !m4504ad();
    }
}
