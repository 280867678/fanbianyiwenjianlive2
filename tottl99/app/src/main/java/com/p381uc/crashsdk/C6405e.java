package com.p381uc.crashsdk;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Debug;
import android.os.Environment;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StatFs;
import android.os.StrictMode;
import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.p381uc.crashsdk.export.CrashStatKey;
import com.p381uc.crashsdk.export.LogType;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6394b;
import com.p381uc.crashsdk.p382a.C6395c;
import com.p381uc.crashsdk.p382a.C6396d;
import com.p381uc.crashsdk.p382a.C6398f;
import com.p381uc.crashsdk.p382a.C6399g;
import com.p381uc.crashsdk.p382a.C6400h;
import com.p381uc.crashsdk.p382a.RunnableC6397e;
import com.umeng.analytics.pro.C6520d;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.uc.crashsdk.e */
/* loaded from: classes.dex */
public class C6405e implements Thread.UncaughtExceptionHandler {

    /* renamed from: b */
    private static long f23786b;

    /* renamed from: i */
    private static String f23792i;

    /* renamed from: e */
    private final List<FileInputStream> f23810e = new ArrayList();

    /* renamed from: a */
    static final /* synthetic */ boolean f23778a = true;

    /* renamed from: c */
    private static final AtomicBoolean f23787c = new AtomicBoolean(false);

    /* renamed from: d */
    private static boolean f23788d = false;

    /* renamed from: f */
    private static long f23789f = 0;

    /* renamed from: g */
    private static long f23790g = -1;

    /* renamed from: h */
    private static boolean f23791h = true;

    /* renamed from: j */
    private static String f23793j = "";

    /* renamed from: k */
    private static String f23794k = null;

    /* renamed from: l */
    private static String f23795l = null;

    /* renamed from: m */
    private static String f23796m = null;

    /* renamed from: n */
    private static final Object f23797n = new Object();

    /* renamed from: o */
    private static final ConditionVariable f23798o = new ConditionVariable();

    /* renamed from: p */
    private static final Object f23799p = new Object();

    /* renamed from: q */
    private static final Object f23800q = new Object();

    /* renamed from: r */
    private static final Object f23801r = new Object();

    /* renamed from: s */
    private static final ArrayList<String> f23802s = new ArrayList<>();

    /* renamed from: t */
    private static int f23803t = 0;

    /* renamed from: u */
    private static String f23804u = null;

    /* renamed from: v */
    private static boolean f23805v = false;

    /* renamed from: w */
    private static String f23806w = null;

    /* renamed from: x */
    private static String f23807x = null;

    /* renamed from: y */
    private static final Object f23808y = new Object();

    /* renamed from: z */
    private static final Object f23809z = new Object();

    /* renamed from: A */
    private static Map<String, Integer> f23752A = null;

    /* renamed from: B */
    private static String f23753B = null;

    /* renamed from: C */
    private static int f23754C = -1;

    /* renamed from: D */
    private static int f23755D = -1;

    /* renamed from: E */
    private static int f23756E = -1;

    /* renamed from: F */
    private static int f23757F = -1;

    /* renamed from: G */
    private static int f23758G = -1;

    /* renamed from: H */
    private static int f23759H = -1;

    /* renamed from: I */
    private static int f23760I = -1;

    /* renamed from: J */
    private static String f23761J = "?";

    /* renamed from: K */
    private static boolean f23762K = false;

    /* renamed from: L */
    private static boolean f23763L = false;

    /* renamed from: M */
    private static int f23764M = 0;

    /* renamed from: N */
    private static int f23765N = 0;

    /* renamed from: O */
    private static boolean f23766O = false;

    /* renamed from: P */
    private static RunnableC6397e f23767P = new RunnableC6397e(405);

    /* renamed from: Q */
    private static C6408c f23768Q = new C6408c((byte) 0);

    /* renamed from: R */
    private static boolean f23769R = false;

    /* renamed from: S */
    private static final RunnableC6397e f23770S = new RunnableC6397e(412);

    /* renamed from: T */
    private static Thread.UncaughtExceptionHandler f23771T = null;

    /* renamed from: U */
    private static Throwable f23772U = null;

    /* renamed from: V */
    private static boolean f23773V = false;

    /* renamed from: W */
    private static boolean f23774W = false;

    /* renamed from: X */
    private static Runnable f23775X = null;

    /* renamed from: Y */
    private static final Object f23776Y = new Object();

    /* renamed from: Z */
    private static int f23777Z = 101;

    /* renamed from: aa */
    private static Runnable f23779aa = new RunnableC6397e(407);

    /* renamed from: ab */
    private static final Object f23780ab = new Object();

    /* renamed from: ac */
    private static volatile boolean f23781ac = false;

    /* renamed from: ad */
    private static Object f23782ad = new Object();

    /* renamed from: ae */
    private static ParcelFileDescriptor f23783ae = null;

    /* renamed from: af */
    private static boolean f23784af = false;

    /* renamed from: ag */
    private static boolean f23785ag = false;

    /* renamed from: com.uc.crashsdk.e$a */
    /* loaded from: classes.dex */
    public static class C6406a extends OutputStream {

        /* renamed from: a */
        private final long f23811a;

        /* renamed from: b */
        private final OutputStream f23812b;

        /* renamed from: c */
        private int f23813c = 0;

        /* renamed from: d */
        private int f23814d = 0;

        /* renamed from: e */
        private boolean f23815e = false;

        C6406a(long j, OutputStream outputStream) {
            this.f23811a = j;
            this.f23812b = outputStream;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private int m27911a(byte[] bArr, int i, int i2) {
            int i3;
            this.f23814d += i2;
            if (this.f23815e) {
                return 0;
            }
            int m28014y = C6411g.m28014y();
            if (m28014y > 0) {
                int i4 = this.f23813c;
                if (i4 + i2 > m28014y) {
                    i3 = m28014y - i4;
                    this.f23813c += i3;
                    if (this.f23811a == 0) {
                        m27912b(new String(bArr, i, i3));
                    } else {
                        this.f23812b.write(bArr, i, i3);
                    }
                    if (i3 < i2) {
                        this.f23815e = true;
                    }
                    return i3;
                }
            }
            i3 = i2;
            this.f23813c += i3;
            if (this.f23811a == 0) {
            }
            if (i3 < i2) {
            }
            return i3;
        }

        /* renamed from: b */
        private void m27912b(String str) {
            if (C6402b.f23720d) {
                JNIBridge.nativeClientWriteData(this.f23811a, str);
            }
        }

        /* renamed from: a */
        final void mo23381a() {
            try {
                if (this.f23814d - this.f23813c > 0) {
                    mo23382a("\n");
                    mo23382a("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                }
                mo23382a(String.format(Locale.US, "Full: %d bytes, write: %d bytes, limit: %d bytes, reject: %d bytes.\n", Integer.valueOf(this.f23814d), Integer.valueOf(this.f23813c), Integer.valueOf(C6411g.m28014y()), Integer.valueOf(this.f23814d - this.f23813c)));
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
        }

        /* renamed from: a */
        final void mo23382a(String str) {
            if (C6405e.f23791h && C6405e.m27791O()) {
                C6393a.m27568d("DEBUG", str);
            }
            if (this.f23811a != 0) {
                m27912b(str);
            } else {
                this.f23812b.write(str.getBytes("UTF-8"));
            }
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            if (C6405e.f23791h && C6405e.m27791O()) {
                C6393a.m27568d("DEBUG", String.format(Locale.US, "%c", Integer.valueOf(i)));
            }
            if (this.f23811a != 0) {
                m27912b(String.format(Locale.US, "%c", Integer.valueOf(i)));
            } else {
                this.f23812b.write(i);
            }
            this.f23813c++;
            this.f23814d++;
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr) {
            if (C6405e.f23791h && C6405e.m27791O() && (bArr.length != 1 || bArr[0] != 10)) {
                try {
                    C6393a.m27568d("DEBUG", new String(bArr));
                } catch (Throwable unused) {
                }
            }
            m27911a(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            if (C6405e.f23791h && C6405e.m27791O()) {
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                if (i2 != 1 || bArr2[0] != 10) {
                    try {
                        C6393a.m27568d("DEBUG", new String(bArr2));
                    } catch (Throwable unused) {
                    }
                }
            }
            m27911a(bArr, i, i2);
        }
    }

    /* renamed from: com.uc.crashsdk.e$b */
    /* loaded from: classes.dex */
    public static class C6407b implements Comparator<File> {
        private C6407b() {
        }

        /* synthetic */ C6407b(byte b) {
            this();
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(File file, File file2) {
            File file3 = file;
            File file4 = file2;
            if (file3.lastModified() > file4.lastModified()) {
                return 1;
            }
            return file3.lastModified() < file4.lastModified() ? -1 : 0;
        }
    }

    /* renamed from: com.uc.crashsdk.e$c */
    /* loaded from: classes.dex */
    public static class C6408c extends BroadcastReceiver {
        private C6408c() {
        }

        /* synthetic */ C6408c(byte b) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.intent.action.BATTERY_CHANGED".equals(action)) {
                if ("android.intent.action.BATTERY_LOW".equals(action) || "android.intent.action.BATTERY_OKAY".equals(action)) {
                    boolean unused = C6405e.f23762K = "android.intent.action.BATTERY_LOW".equals(action);
                    C6405e.m27787K();
                    return;
                } else if (!"android.intent.action.ANR".equals(action)) {
                    return;
                } else {
                    try {
                        C6405e.m27860d(context);
                        return;
                    } catch (Throwable th) {
                        C6399g.m27616a(th);
                        return;
                    }
                }
            }
            int unused2 = C6405e.f23754C = intent.getIntExtra("level", -1);
            int unused3 = C6405e.f23755D = intent.getIntExtra("scale", -1);
            int unused4 = C6405e.f23756E = intent.getIntExtra("voltage", -1);
            int unused5 = C6405e.f23757F = intent.getIntExtra("health", -1);
            int unused6 = C6405e.f23758G = intent.getIntExtra("plugged", -1);
            int unused7 = C6405e.f23759H = intent.getIntExtra("status", -1);
            int unused8 = C6405e.f23760I = intent.getIntExtra("temperature", -1);
            String unused9 = C6405e.f23761J = intent.getStringExtra("technology");
            if (C6405e.m27786J() < 2) {
                return;
            }
            C6405e.m27787K();
            int unused10 = C6405e.f23764M = 0;
        }
    }

    /* renamed from: com.uc.crashsdk.e$d */
    /* loaded from: classes.dex */
    public static class C6409d {

        /* renamed from: a */
        long f23816a;

        /* renamed from: b */
        long f23817b;

        /* renamed from: c */
        int f23818c;

        /* renamed from: d */
        int f23819d;

        /* renamed from: e */
        boolean f23820e;

        /* renamed from: f */
        boolean f23821f;

        /* renamed from: g */
        boolean f23822g;

        private C6409d() {
            this.f23816a = 0L;
            this.f23817b = 0L;
            this.f23818c = 0;
            this.f23819d = 0;
            this.f23820e = false;
            this.f23821f = false;
            this.f23822g = false;
        }

        /* synthetic */ C6409d(byte b) {
            this();
        }
    }

    public C6405e() {
        try {
            m27789M();
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: A */
    public static void m27777A() {
        if (!C6411g.m28006q()) {
            return;
        }
        C6398f.m27602a(0, new RunnableC6397e(403), 10000L);
    }

    /* renamed from: B */
    public static void m27778B() {
        if (!f23781ac && !C6402b.m27703L()) {
            C6398f.m27602a(1, new RunnableC6397e(408), 1000L);
        }
    }

    /* renamed from: C */
    public static void m27779C() {
        C6398f.m27602a(1, new RunnableC6397e(409), 7000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x003f, code lost:
        if ((java.lang.System.currentTimeMillis() % 3) == 0) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
        if (r0 == 1) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
        r3 = false;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m27780D() {
        int m27963L = C6411g.m27963L();
        boolean z = true;
        boolean z2 = false;
        if (m27963L == 0 || m27963L == 3 || m27963L == 4) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 21 && i <= 25) {
                boolean z3 = m27963L != 0;
                if (m27963L == 3) {
                    z3 = System.currentTimeMillis() % 10 == 0;
                }
                if (m27963L != 4) {
                    z = z3;
                }
            }
        }
        if (!z) {
            C6393a.m27563a("crashsdk", "SIG 3 is disabled by settings");
        }
        boolean m27703L = C6402b.m27703L();
        if (Looper.getMainLooper() == Looper.myLooper() || !z) {
            z2 = z;
        } else {
            C6398f.m27601a(2, new RunnableC6397e(413));
        }
        JNIBridge.nativeCmd(7, m27703L ? 1L : 0L, null, null);
        if (z2) {
            JNIBridge.cmd(8);
        }
    }

    /* renamed from: E */
    public static ParcelFileDescriptor m27781E() {
        if (!C6402b.f23720d) {
            C6393a.m27568d("crashsdk", "Crash so is not loaded!");
            return null;
        }
        synchronized (f23782ad) {
            ParcelFileDescriptor parcelFileDescriptor = f23783ae;
            if (parcelFileDescriptor != null) {
                return parcelFileDescriptor;
            }
            int cmd = (int) JNIBridge.cmd(14);
            if (cmd == -1) {
                return null;
            }
            ParcelFileDescriptor adoptFd = ParcelFileDescriptor.adoptFd(cmd);
            f23783ae = adoptFd;
            f23784af = true;
            return adoptFd;
        }
    }

    /* renamed from: F */
    public static boolean m27782F() {
        return f23785ag;
    }

    /* renamed from: G */
    public static void m27783G() {
        String m27973V = C6411g.m27973V();
        File file = new File(m27973V);
        if (!file.exists() || !file.isDirectory()) {
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            C6393a.m27565b("Ucebu can not list folder: " + m27973V);
            return;
        }
        for (File file2 : listFiles) {
            if (file2.isFile() && file2.getName().contains("ucebu")) {
                m27833a(false, false);
                return;
            }
        }
    }

    /* renamed from: J */
    static /* synthetic */ int m27786J() {
        int i = f23764M + 1;
        f23764M = i;
        return i;
    }

    /* renamed from: K */
    static /* synthetic */ void m27787K() {
        StringBuilder m27801Y;
        if (C6402b.f23720d && (m27801Y = m27801Y()) != null) {
            JNIBridge.set(125, m27801Y.toString());
        }
        f23763L = true;
        m27802Z();
    }

    /* renamed from: M */
    private void m27789M() {
        int m27958G = C6411g.m27958G();
        for (int i = 0; i < m27958G; i++) {
            try {
                this.f23810e.add(new FileInputStream("/dev/null"));
            } catch (Exception e) {
                C6399g.m27616a(e);
                return;
            }
        }
    }

    /* renamed from: N */
    private void m27790N() {
        for (FileInputStream fileInputStream : this.f23810e) {
            C6399g.m27614a(fileInputStream);
        }
        this.f23810e.clear();
    }

    /* renamed from: O */
    public static boolean m27791O() {
        if (C6411g.m27965N()) {
            return true;
        }
        return m27826a();
    }

    /* renamed from: P */
    private static String m27792P() {
        return C6411g.m27994e() + "_";
    }

    /* renamed from: Q */
    private static String m27793Q() {
        return C6402b.m27693B() ? "fg" : "bg";
    }

    /* renamed from: R */
    private static byte[] m27794R() {
        byte[] bArr = null;
        int i = 1024;
        while (bArr == null && i > 0) {
            try {
                bArr = new byte[i];
            } catch (Throwable unused) {
                i /= 2;
                if (i < 16) {
                    break;
                }
            }
        }
        return bArr;
    }

    /* renamed from: S */
    private static String m27795S() {
        return (!C6402b.m27697F() || f23788d) ? LogType.JAVA_TYPE : "ucebujava";
    }

    /* renamed from: T */
    private static void m27796T() {
        String str;
        BufferedReader bufferedReader;
        Throwable th;
        FileReader fileReader;
        String str2 = "-";
        try {
            str = Build.HARDWARE;
        } catch (Throwable th2) {
            C6399g.m27616a(th2);
            str = str2;
        }
        try {
            fileReader = new FileReader(new File("/proc/cpuinfo"));
            try {
                bufferedReader = new BufferedReader(fileReader, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
                int i = 0;
                do {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (readLine.startsWith("Hardware")) {
                            str = readLine.substring(readLine.indexOf(":") + 1).trim();
                        } else if (readLine.startsWith("Processor")) {
                            str2 = readLine.substring(readLine.indexOf(":") + 1).trim();
                        }
                        i++;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            C6399g.m27616a(th);
                            C6399g.m27614a(fileReader);
                            C6399g.m27614a(bufferedReader);
                            f23794k = str;
                            f23795l = str2;
                        } catch (Throwable th4) {
                            C6399g.m27614a(fileReader);
                            C6399g.m27614a(bufferedReader);
                            throw th4;
                        }
                    }
                } while (i < 2);
            } catch (Throwable th5) {
                bufferedReader = null;
                th = th5;
            }
        } catch (Throwable th6) {
            bufferedReader = null;
            th = th6;
            fileReader = null;
        }
        C6399g.m27614a(fileReader);
        C6399g.m27614a(bufferedReader);
        f23794k = str;
        f23795l = str2;
    }

    /* renamed from: U */
    private static String m27797U() {
        return C6411g.m27972U() + "bytes";
    }

    /* renamed from: V */
    private static boolean m27798V() {
        return Build.VERSION.SDK_INT < 29;
    }

    /* renamed from: W */
    private static void m27799W() {
        if (f23766O || C6402b.m27697F() || C6402b.m27703L()) {
            return;
        }
        JNIBridge.cmd(18);
    }

    /* renamed from: X */
    private static void m27800X() {
        C6398f.m27602a(3, new RunnableC6397e(414), 1000L);
    }

    /* renamed from: Y */
    private static StringBuilder m27801Y() {
        String str;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("level: ");
            sb.append(f23754C);
            sb.append("\n");
            sb.append("scale: ");
            sb.append(f23755D);
            sb.append("\n");
            String str2 = " (Unknown)";
            switch (f23757F) {
                case 1:
                    str = str2;
                    break;
                case 2:
                    str = " (Good)";
                    break;
                case 3:
                    str = " (Overheat)";
                    break;
                case 4:
                    str = " (Dead)";
                    break;
                case 5:
                    str = " (Over voltage)";
                    break;
                case 6:
                    str = " (Unspecified failure)";
                    break;
                case 7:
                    str = " (Cold)";
                    break;
                default:
                    str = " (?)";
                    break;
            }
            sb.append("health: ");
            sb.append(f23757F);
            sb.append(str);
            sb.append("\n");
            int i = f23758G;
            String str3 = i != 0 ? i != 1 ? i != 2 ? i != 4 ? " (?)" : " (Wireless)" : " (USB port)" : " (AC charger)" : " (None)";
            sb.append("pluged: ");
            sb.append(f23758G);
            sb.append(str3);
            sb.append("\n");
            int i2 = f23759H;
            if (i2 != 1) {
                str2 = i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? " (?)" : " (Full)" : " (Not charging)" : " (Discharging)" : " (Charging)";
            }
            sb.append("status: ");
            sb.append(f23759H);
            sb.append(str2);
            sb.append("\n");
            sb.append("voltage: ");
            sb.append(f23756E);
            sb.append("\n");
            sb.append("temperature: ");
            sb.append(f23760I);
            sb.append("\n");
            sb.append("technology: ");
            sb.append(f23761J);
            sb.append("\n");
            sb.append("battery low: ");
            sb.append(f23762K);
            sb.append("\n");
            return sb;
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return null;
        }
    }

    /* renamed from: Z */
    private static void m27802Z() {
        if (!C6402b.f23719c || !f23763L || !C6392a.f23602c) {
            return;
        }
        f23763L = false;
        if (C6398f.m27604b(f23767P)) {
            return;
        }
        C6398f.m27602a(0, f23767P, 2000L);
    }

    /* renamed from: a */
    public static int m27803a(OutputStream outputStream, String str, int i) {
        int i2 = 0;
        if (str == null) {
            m27817a(outputStream);
            return 0;
        }
        try {
            String m27569a = C6394b.m27569a(str);
            if (m27569a == null) {
                m27569a = "file: '" + str + "' not found or decode failed!";
            }
            int length = m27569a.length();
            if (length <= i + 32) {
                i = length;
            }
            if (i > 0) {
                try {
                    outputStream.write(m27569a.getBytes("UTF-8"), 0, i);
                    outputStream.write("\n".getBytes("UTF-8"));
                } catch (Throwable th) {
                    th = th;
                    i2 = i;
                    m27823a(th, outputStream);
                    i = i2;
                    m27817a(outputStream);
                    return i;
                }
            }
            if (i < m27569a.length()) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(m27569a.length() - i)).getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        m27817a(outputStream);
        return i;
    }

    /* renamed from: a */
    private static long m27804a(StatFs statFs, String str, String str2) {
        try {
            if (Build.VERSION.SDK_INT >= 18) {
                Method declaredMethod = StatFs.class.getDeclaredMethod(str, new Class[0]);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(statFs, new Object[0]);
                if (invoke != null && (invoke instanceof Long)) {
                    return ((Long) invoke).longValue();
                }
            }
        } catch (Throwable unused) {
        }
        try {
            Method declaredMethod2 = StatFs.class.getDeclaredMethod(str2, new Class[0]);
            declaredMethod2.setAccessible(true);
            Object invoke2 = declaredMethod2.invoke(statFs, new Object[0]);
            if (invoke2 != null && (invoke2 instanceof Integer)) {
                return ((Integer) invoke2).intValue();
            }
            return 0L;
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return 0L;
        }
    }

    /* renamed from: a */
    private static BufferedReader m27805a(InputStreamReader inputStreamReader) {
        BufferedReader bufferedReader = null;
        int i = 8192;
        while (bufferedReader == null && i > 0) {
            try {
                bufferedReader = new BufferedReader(inputStreamReader, i);
            } catch (Throwable unused) {
                i /= 2;
                if (i < 512) {
                    break;
                }
            }
        }
        return bufferedReader;
    }

    /* renamed from: a */
    public static String m27806a(int i) {
        try {
            String m27608a = C6399g.m27608a(new File(String.format(Locale.US, "/proc/%d/cmdline", Integer.valueOf(i))), 128, false);
            return C6399g.m27626b(m27608a) ? m27887l(m27608a) : "unknown";
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return "unknown";
        }
    }

    /* renamed from: a */
    private static String m27807a(File file) {
        String str;
        try {
            str = file.getCanonicalPath();
        } catch (Throwable unused) {
            str = null;
        }
        return C6399g.m27621a(str) ? file.getPath() : str;
    }

    /* renamed from: a */
    public static String m27808a(String str) {
        int lastIndexOf;
        int indexOf;
        int i;
        int indexOf2;
        File file;
        byte[] m27633e;
        if (C6411g.m28013x() && (lastIndexOf = str.lastIndexOf(47)) > 0 && (indexOf = str.indexOf(95, lastIndexOf)) > lastIndexOf && (indexOf2 = str.indexOf(95, (i = indexOf + 1))) > indexOf) {
            String m27629c = C6399g.m27629c("CrashSDK" + str.substring(lastIndexOf + 1, indexOf) + str.substring(i, indexOf2));
            if (m27629c == null || (m27633e = C6399g.m27633e((file = new File(str)))) == null || m27633e.length <= 0) {
                return str;
            }
            byte[] bArr = null;
            try {
                bArr = C6395c.m27585b(m27633e, m27629c.substring(0, 16).getBytes());
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
            if (bArr == null) {
                return str;
            }
            String str2 = str + ".ec";
            File file2 = new File(str2 + ".tmp");
            if (!C6399g.m27620a(file2, bArr)) {
                return str;
            }
            if (!file2.renameTo(new File(str2))) {
                file2.delete();
                return str;
            }
            file.delete();
            return str2;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0063, code lost:
        r3.write(r4.getBytes("UTF-8"));
        r3.write("\n".getBytes("UTF-8"));
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m27809a(String str, String str2) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(Build.VERSION.SDK_INT >= 26 ? new String[]{"ps", "-ef"} : new String[]{"ps"}).getInputStream()));
            boolean m27626b = C6399g.m27626b(str);
            boolean m27626b2 = C6399g.m27626b(str2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                boolean z = true;
                if ((!m27626b || !readLine.contains(str)) && ((!m27626b2 || !readLine.contains(str2)) && (readLine.indexOf(47) >= 0 || readLine.indexOf(46) <= 0))) {
                    z = false;
                }
            }
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return "exception exists.";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0355 A[Catch: all -> 0x0365, TryCatch #15 {all -> 0x0365, blocks: (B:98:0x0351, B:100:0x0355, B:101:0x035f), top: B:97:0x0351 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02d7 A[Catch: all -> 0x0331, TRY_LEAVE, TryCatch #13 {all -> 0x0331, blocks: (B:16:0x003d, B:31:0x0105, B:41:0x0181, B:43:0x0190, B:45:0x0194, B:47:0x01a8, B:49:0x01b3, B:55:0x01f9, B:57:0x020d, B:75:0x02c1, B:77:0x02d3, B:79:0x02d7, B:81:0x02eb, B:84:0x02ff, B:86:0x0303, B:88:0x0317, B:89:0x0319, B:110:0x0225, B:35:0x011c, B:90:0x031f, B:46:0x0196, B:20:0x0091, B:24:0x00bd, B:26:0x00c3, B:28:0x00cd, B:21:0x009a, B:23:0x00ab, B:80:0x02d9, B:48:0x01aa, B:82:0x02ed, B:29:0x00ea, B:52:0x01cd, B:54:0x01d1, B:115:0x01e3, B:117:0x01e9, B:37:0x0127, B:13:0x002f, B:15:0x0033, B:83:0x02f6, B:50:0x01b6, B:40:0x0160, B:30:0x00f7, B:56:0x01ff, B:51:0x01bf, B:18:0x0046, B:42:0x0187, B:32:0x0108, B:19:0x0050, B:76:0x02ca, B:87:0x0305, B:33:0x0111, B:39:0x013b), top: B:12:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0303 A[Catch: all -> 0x0331, TRY_LEAVE, TryCatch #13 {all -> 0x0331, blocks: (B:16:0x003d, B:31:0x0105, B:41:0x0181, B:43:0x0190, B:45:0x0194, B:47:0x01a8, B:49:0x01b3, B:55:0x01f9, B:57:0x020d, B:75:0x02c1, B:77:0x02d3, B:79:0x02d7, B:81:0x02eb, B:84:0x02ff, B:86:0x0303, B:88:0x0317, B:89:0x0319, B:110:0x0225, B:35:0x011c, B:90:0x031f, B:46:0x0196, B:20:0x0091, B:24:0x00bd, B:26:0x00c3, B:28:0x00cd, B:21:0x009a, B:23:0x00ab, B:80:0x02d9, B:48:0x01aa, B:82:0x02ed, B:29:0x00ea, B:52:0x01cd, B:54:0x01d1, B:115:0x01e3, B:117:0x01e9, B:37:0x0127, B:13:0x002f, B:15:0x0033, B:83:0x02f6, B:50:0x01b6, B:40:0x0160, B:30:0x00f7, B:56:0x01ff, B:51:0x01bf, B:18:0x0046, B:42:0x0187, B:32:0x0108, B:19:0x0050, B:76:0x02ca, B:87:0x0305, B:33:0x0111, B:39:0x013b), top: B:12:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x034e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m27810a(Throwable th, String str, long j, boolean z) {
        FileOutputStream fileOutputStream;
        try {
            if (!C6402b.m27703L()) {
                C6411g.m27981a();
                m27825a(true);
            }
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            fileOutputStream = i == 0 ? new FileOutputStream(str) : null;
            try {
                C6406a c6406a = new C6406a(j, fileOutputStream);
                try {
                    if (C6402b.f23720d) {
                        JNIBridge.set(126, str);
                    }
                    m27843b(c6406a, str, m27795S());
                    if (z) {
                        c6406a.flush();
                    }
                    c6406a.write(("Process Name: '" + m27879h() + "'\n").getBytes("UTF-8"));
                    c6406a.write(("Thread Name: '" + Thread.currentThread().getName() + "'\n").getBytes("UTF-8"));
                    c6406a.write("Back traces starts.\n".getBytes("UTF-8"));
                    Field declaredField = Throwable.class.getDeclaredField("detailMessage");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(th);
                    if (obj != null) {
                        declaredField.set(th, ((String) obj).replaceAll("\n\t", "\n->  "));
                    }
                    String message = th.getMessage();
                    if (message != null && !message.equals(th.getLocalizedMessage())) {
                        c6406a.write(("Message: " + message + "\n").getBytes("UTF-8"));
                    }
                    th.printStackTrace(new PrintStream(c6406a));
                    c6406a.write("Back traces ends.\n".getBytes("UTF-8"));
                    m27817a((OutputStream) c6406a);
                    c6406a.flush();
                    C6392a.m27535a(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                    if (z) {
                        c6406a.flush();
                    }
                    c6406a.write("meminfo:\n".getBytes("UTF-8"));
                    m27836b(c6406a, "/proc/meminfo", 10240);
                    String format = String.format(Locale.US, "/proc/%d/status", Integer.valueOf(Process.myPid()));
                    c6406a.write("status:\n".getBytes("UTF-8"));
                    m27836b(c6406a, format, 10240);
                    c6406a.write(("memory info:\n" + m27873g()).getBytes("UTF-8"));
                    m27817a((OutputStream) c6406a);
                    m27875g(c6406a);
                    C6392a.m27537a(c6406a, "UTF-8", (ArrayList<String>) null);
                    if (f23785ag) {
                        f23791h = false;
                        c6406a.write(m27901s("JAVADUMPFILES").getBytes("UTF-8"));
                        f23791h = true;
                    }
                    c6406a.flush();
                    m27842b((OutputStream) c6406a);
                    c6406a.flush();
                    c6406a.write("battery info:\n".getBytes("UTF-8"));
                    if (f23785ag) {
                        f23791h = false;
                        c6406a.write(m27901s("BATTERYINFO").getBytes("UTF-8"));
                        f23791h = true;
                    } else {
                        StringBuilder m27801Y = m27801Y();
                        if (m27801Y != null) {
                            c6406a.write(m27801Y.toString().getBytes("UTF-8"));
                        }
                    }
                    m27817a((OutputStream) c6406a);
                    m27852c(c6406a);
                    c6406a.write("device status:\n".getBytes("UTF-8"));
                    if (f23785ag) {
                        try {
                            f23791h = false;
                            c6406a.write(m27901s("DEVICESTATUS").getBytes("UTF-8"));
                            f23791h = true;
                        } catch (Throwable th2) {
                            th = th2;
                            m27823a(th, c6406a);
                            m27817a((OutputStream) c6406a);
                            m27858d(c6406a);
                            m27865e(c6406a);
                            C6392a.m27546b(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f23785ag) {
                            }
                            c6406a.flush();
                            C6392a.m27536a(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f23785ag) {
                            }
                            c6406a.mo23381a();
                            m27815a(c6406a);
                            c6406a.flush();
                            if (i != 0) {
                            }
                            C6399g.m27614a(c6406a);
                            C6399g.m27614a(fileOutputStream);
                            if (!f23785ag) {
                            }
                            m27845b(f23785ag ? m27808a(m27889m(str)) : str, LogType.JAVA_TYPE);
                            return str;
                        }
                    } else {
                        try {
                            Locale locale = Locale.US;
                            c6406a.write(String.format(locale, "has root: %s\n", Boolean.valueOf(C6399g.m27632e())).getBytes("UTF-8"));
                            String str2 = "";
                            String str3 = Build.TAGS;
                            if (str3 != null) {
                                str2 = str3;
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("build tags: ");
                            sb.append(str2);
                            if (C6399g.m27634f()) {
                                sb.append(" (default root)");
                            }
                            sb.append("\n");
                            c6406a.write(sb.toString().getBytes("UTF-8"));
                            String m27636h = C6399g.m27636h();
                            if (C6399g.m27626b(m27636h)) {
                                c6406a.write(String.format(locale, "su binary: %s\n", m27636h).getBytes("UTF-8"));
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("su permission: ");
                                sb2.append(C6399g.m27635g() ? "valid (" : "invalid (");
                                sb2.append(C6399g.m27637i());
                                sb2.append(")\n");
                                c6406a.write(sb2.toString().getBytes("UTF-8"));
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            m27823a(th, c6406a);
                            m27817a((OutputStream) c6406a);
                            m27858d(c6406a);
                            m27865e(c6406a);
                            C6392a.m27546b(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f23785ag) {
                            }
                            c6406a.flush();
                            C6392a.m27536a(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                            if (f23785ag) {
                            }
                            c6406a.mo23381a();
                            m27815a(c6406a);
                            c6406a.flush();
                            if (i != 0) {
                            }
                            C6399g.m27614a(c6406a);
                            C6399g.m27614a(fileOutputStream);
                            if (!f23785ag) {
                            }
                            m27845b(f23785ag ? m27808a(m27889m(str)) : str, LogType.JAVA_TYPE);
                            return str;
                        }
                    }
                    m27817a((OutputStream) c6406a);
                    m27858d(c6406a);
                    m27865e(c6406a);
                    C6392a.m27546b(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                    if (f23785ag) {
                        f23791h = false;
                        c6406a.write(m27901s("JAVACACHEDINFOS").getBytes("UTF-8"));
                        f23791h = true;
                    }
                    c6406a.flush();
                    C6392a.m27536a(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", null);
                    if (f23785ag) {
                        f23791h = false;
                        c6406a.write(m27901s("JAVACALLBACKINFOS").getBytes("UTF-8"));
                        f23791h = true;
                    }
                    c6406a.mo23381a();
                    m27815a(c6406a);
                    c6406a.flush();
                    if (i != 0) {
                        m27841b(c6406a);
                    }
                    C6399g.m27614a(c6406a);
                }
            } catch (Throwable th4) {
                th = th4;
                try {
                    m27823a(th, (OutputStream) null);
                    if (j != 0) {
                        m27841b((C6406a) null);
                    }
                    C6399g.m27614a((Closeable) null);
                    C6399g.m27614a(fileOutputStream);
                    if (!f23785ag) {
                    }
                    m27845b(f23785ag ? m27808a(m27889m(str)) : str, LogType.JAVA_TYPE);
                    return str;
                } catch (Throwable th5) {
                    if (j != 0) {
                        m27841b((C6406a) null);
                    }
                    C6399g.m27614a((Closeable) null);
                    C6399g.m27614a(fileOutputStream);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
        }
        C6399g.m27614a(fileOutputStream);
        if (!f23785ag) {
            m27900r(str);
        }
        try {
            m27845b(f23785ag ? m27808a(m27889m(str)) : str, LogType.JAVA_TYPE);
        } catch (Throwable th7) {
            C6399g.m27616a(th7);
        }
        return str;
    }

    /* renamed from: a */
    private static String m27811a(Date date) {
        return String.format(Locale.US, "%d%02d%02d%02d%02d%02d", Integer.valueOf(date.getYear() + 1900), Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes()), Integer.valueOf(date.getSeconds()));
    }

    /* renamed from: a */
    public static StringBuilder m27812a(StackTraceElement[] stackTraceElementArr, String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            boolean z = str == null;
            int i2 = 0;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                i2++;
                sb.append("  at ");
                sb.append(stackTraceElement.toString());
                sb.append("\n");
                if (!z && stackTraceElement.getMethodName().contains(str)) {
                    sb.delete(0, sb.length());
                    z = true;
                    i2 = 0;
                }
            }
            i = i2;
        }
        if (i == 0) {
            sb.append("  (no java stack)\n");
        }
        return sb;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static void m27813a(int i, Object[] objArr) {
        int i2;
        switch (i) {
            case 401:
                JNIBridge.nativeCmd(10, C6402b.m27700I() == 5 ? 1L : 0L, null, null);
                C6392a.f23602c = true;
                C6392a.m27541a(false);
                f23763L = true;
                m27802Z();
                m27908y();
                return;
            case 402:
                Object obj = f23776Y;
                synchronized (obj) {
                    if (f23775X == null) {
                        return;
                    }
                    f23774W = true;
                    if (C6402b.m27755q()) {
                        return;
                    }
                    if (!C6396d.m27593e()) {
                        C6393a.m27567c("DEBUG", C6396d.m27590b());
                        return;
                    } else if (!m27861d(LogType.UNEXP_TYPE)) {
                        C6393a.m27568d("DEBUG", "unexp sample miss");
                        return;
                    } else {
                        int nativeGenerateUnexpLog = JNIBridge.nativeGenerateUnexpLog(C6411g.m28004o(), C6411g.m28005p());
                        if (nativeGenerateUnexpLog != 0) {
                            C6410f.m27928a(11);
                            if ((nativeGenerateUnexpLog & 4352) != 0) {
                                f23777Z = 105;
                                i2 = 30;
                            } else if ((nativeGenerateUnexpLog & LogType.UNEXP_EXIT) != 0) {
                                f23777Z = 104;
                                i2 = 31;
                            } else if ((nativeGenerateUnexpLog & LogType.UNEXP_RESTART) != 0) {
                                f23777Z = 106;
                                i2 = 32;
                            } else {
                                if ((nativeGenerateUnexpLog & LogType.UNEXP_ANR) != 0) {
                                    f23777Z = 103;
                                    C6410f.m27928a(10);
                                } else if ((nativeGenerateUnexpLog & LogType.UNEXP_LOW_MEMORY) != 0) {
                                    f23777Z = 107;
                                    C6410f.m27928a(29);
                                } else {
                                    f23777Z = 102;
                                }
                                m27825a(true);
                            }
                            C6410f.m27928a(i2);
                            m27825a(true);
                        }
                        synchronized (obj) {
                            f23775X = null;
                        }
                        return;
                    }
                }
            case 403:
                m27835ab();
                return;
            case 404:
            default:
                if (!f23778a) {
                    throw new AssertionError();
                }
                return;
            case 405:
                f23763L = false;
                StringBuilder m27801Y = m27801Y();
                String m27745g = C6402b.m27745g();
                if (m27801Y == null) {
                    return;
                }
                C6399g.m27619a(new File(m27745g), m27801Y.toString());
                return;
            case 406:
                if (!f23778a && objArr == null) {
                    throw new AssertionError();
                }
                m27821a((String) objArr[0], ((Boolean) objArr[1]).booleanValue(), ((Boolean) objArr[2]).booleanValue());
                return;
            case 407:
                try {
                    C6392a.m27549d();
                    return;
                } catch (Throwable th) {
                    C6399g.m27616a(th);
                    return;
                }
            case 408:
                synchronized (f23780ab) {
                    if (!f23781ac && C6411g.m27966O() && C6402b.m27764z()) {
                        C6402b.m27757s();
                        C6400h.m27673f();
                        C6410f.m27943c();
                        if (C6402b.m27697F()) {
                            m27779C();
                        }
                        if (C6411g.m27966O()) {
                            m27824a(Calendar.getInstance());
                        }
                        f23781ac = true;
                        return;
                    }
                    return;
                }
            case 409:
                m27859d(false);
                return;
            case 410:
                m27833a(false, true);
                return;
            case 411:
                if (!C6402b.f23720d) {
                    return;
                }
                JNIBridge.set(28, m27861d(LogType.NATIVE_TYPE));
                JNIBridge.set(29, m27861d(LogType.ANR_TYPE));
                return;
            case 412:
                if (!f23769R && C6402b.m27693B() && C6411g.m27962K()) {
                    m27840b(C6399g.m27607a());
                    return;
                } else if (!f23769R) {
                    return;
                } else {
                    if (C6402b.m27693B() && C6411g.m27962K()) {
                        return;
                    }
                    try {
                        C6399g.m27607a().unregisterReceiver(f23768Q);
                        f23769R = false;
                        return;
                    } catch (Throwable th2) {
                        C6399g.m27616a(th2);
                        return;
                    }
                }
            case 413:
                JNIBridge.cmd(8);
                return;
            case 414:
                try {
                    if (m27860d(C6399g.m27607a())) {
                        return;
                    }
                    int i3 = f23765N + 1;
                    f23765N = i3;
                    if (i3 < 10) {
                        m27800X();
                        return;
                    } else if (!C6402b.f23720d) {
                        return;
                    } else {
                        JNIBridge.set(130, "(get failed)");
                        return;
                    }
                } catch (Throwable th3) {
                    C6399g.m27616a(th3);
                    return;
                }
            case 415:
                if (!f23778a && objArr == null) {
                    throw new AssertionError();
                }
                long longValue = ((Long) objArr[0]).longValue();
                Calendar calendar = Calendar.getInstance();
                if (calendar.getTimeInMillis() >= longValue) {
                    C6400h.m27674g();
                    C6410f.m27928a(100);
                    m27859d(true);
                    C6410f.m27925a(true);
                    C6400h.m27659b();
                } else {
                    C6400h.m27675h();
                    C6400h.m27676i();
                    C6400h.m27668c();
                }
                m27824a(calendar);
                break;
            case 416:
                break;
        }
        m27799W();
    }

    /* renamed from: a */
    public static void m27814a(Context context) {
        try {
            if (!m27798V()) {
                return;
            }
            context.registerReceiver(new C6408c((byte) 0), new IntentFilter("android.intent.action.ANR"), null, C6398f.m27597a(3));
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: a */
    private static void m27815a(C6406a c6406a) {
        try {
            c6406a.mo23382a(String.format(Locale.US, "log end: %s\n", m27891n()));
        } catch (Throwable th) {
            m27823a(th, c6406a);
        }
    }

    /* renamed from: a */
    private static void m27816a(C6406a c6406a, String str, long j) {
        String nativeDumpThreads;
        String str2 = null;
        if (C6402b.f23720d) {
            try {
                c6406a.flush();
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
            nativeDumpThreads = JNIBridge.nativeDumpThreads(str, j);
            if (f23785ag || nativeDumpThreads == null || nativeDumpThreads.length() >= 512 || !nativeDumpThreads.startsWith("/") || nativeDumpThreads.indexOf(10) >= 0) {
                str2 = nativeDumpThreads;
            } else {
                if (!new File(nativeDumpThreads).exists()) {
                    str2 = "Can not found " + nativeDumpThreads;
                }
                String str3 = str2;
                str2 = nativeDumpThreads;
                nativeDumpThreads = str3;
            }
        } else {
            nativeDumpThreads = "Native not initialized, skip dump!";
        }
        if (nativeDumpThreads != null) {
            try {
                c6406a.write(nativeDumpThreads.getBytes("UTF-8"));
                c6406a.write("\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                C6399g.m27616a(th2);
            }
            m27817a((OutputStream) c6406a);
        } else if (str2 != null && !f23785ag) {
            m27836b(c6406a, str2, (int) LogType.ANR);
            File file = new File(str2);
            if (file.exists()) {
                file.delete();
            }
        }
        try {
            c6406a.flush();
        } catch (Throwable th3) {
            C6399g.m27616a(th3);
        }
    }

    /* renamed from: a */
    private static void m27817a(OutputStream outputStream) {
        try {
            outputStream.write("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m27823a(th, outputStream);
        }
    }

    /* renamed from: a */
    public static void m27818a(OutputStream outputStream, String str, String str2) {
        f23791h = false;
        try {
            outputStream.write(String.format(Locale.US, "$^%s`%s^$", str, str2).getBytes("UTF-8"));
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        f23791h = true;
    }

    /* renamed from: a */
    public static void m27819a(OutputStream outputStream, String str, String str2, int i, boolean z, boolean z2) {
        int i2 = 0;
        f23791h = false;
        try {
            Locale locale = Locale.US;
            Object[] objArr = new Object[5];
            objArr[0] = str;
            objArr[1] = str2;
            objArr[2] = Integer.valueOf(i);
            objArr[3] = Integer.valueOf(z ? 1 : 0);
            if (z2) {
                i2 = 1;
            }
            objArr[4] = Integer.valueOf(i2);
            outputStream.write(String.format(locale, "$^%s`%s`%d`%d,%d^$", objArr).getBytes("UTF-8"));
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        f23791h = true;
        m27817a(outputStream);
    }

    /* renamed from: a */
    private static void m27820a(OutputStream outputStream, String str, Set<String> set) {
        if (C6399g.m27621a(str) || set.contains(str) || str.equals("/storage/emulated")) {
            return;
        }
        set.add(str);
        try {
            StatFs statFs = new StatFs(str);
            long m27804a = m27804a(statFs, "getBlockCountLong", "getBlockCount");
            long m27804a2 = m27804a(statFs, "getBlockSizeLong", "getBlockSize");
            if ((m27804a / IjkMediaMeta.AV_CH_SIDE_RIGHT) * m27804a2 < 10240) {
                return;
            }
            long m27804a3 = m27804a(statFs, "getAvailableBlocksLong", "getAvailableBlocks");
            long m27804a4 = m27804a(statFs, "getFreeBlocksLong", "getFreeBlocks");
            try {
                Locale locale = Locale.US;
                outputStream.write(String.format(locale, "%s:\n", str).getBytes("UTF-8"));
                double d = m27804a2;
                outputStream.write(String.format(locale, "  total:      %d kB\n", Long.valueOf((long) (((m27804a * 1.0d) * d) / 1024.0d))).getBytes("UTF-8"));
                outputStream.write(String.format(locale, "  available:  %d kB\n", Long.valueOf((long) (((m27804a3 * 1.0d) * d) / 1024.0d))).getBytes("UTF-8"));
                outputStream.write(String.format(locale, "  free:       %d kB\n", Long.valueOf((long) (((m27804a4 * 1.0d) * d) / 1024.0d))).getBytes("UTF-8"));
                outputStream.write(String.format(locale, "  block size: %d B\n\n", Long.valueOf(m27804a2)).getBytes("UTF-8"));
            } catch (Throwable th) {
                m27823a(th, outputStream);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02f2 A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x042b A[Catch: all -> 0x043c, TRY_ENTER, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0348 A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03a1 A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d8 A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020d A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0223 A[Catch: all -> 0x0431, TryCatch #2 {all -> 0x043c, blocks: (B:11:0x042b, B:12:0x042d, B:13:0x043a, B:4:0x000a, B:6:0x0010, B:8:0x001f, B:9:0x002f, B:17:0x0034, B:19:0x003a, B:20:0x004d, B:22:0x005d, B:24:0x0067, B:29:0x03bd, B:30:0x006d, B:32:0x007b, B:34:0x008d, B:35:0x00ae, B:37:0x00be, B:41:0x00cb, B:46:0x00f7, B:51:0x00e9, B:67:0x01c4, B:69:0x01d8, B:71:0x01dc, B:72:0x01de, B:74:0x01e3, B:75:0x01e5, B:76:0x01ea, B:80:0x020d, B:83:0x0223, B:85:0x0229, B:87:0x0232, B:88:0x023e, B:90:0x025d, B:91:0x0270, B:93:0x0282, B:95:0x0290, B:96:0x02a1, B:97:0x02e3, B:101:0x02f2, B:105:0x02fe, B:109:0x030d, B:111:0x031b, B:113:0x0328, B:115:0x032f, B:118:0x033c, B:120:0x0348, B:122:0x0362, B:123:0x0367, B:125:0x0377, B:126:0x0384, B:131:0x03ae, B:133:0x03d1, B:135:0x03d8, B:137:0x03df, B:139:0x03e6, B:141:0x03ed, B:143:0x03f4, B:148:0x0406, B:150:0x040d, B:152:0x0414, B:154:0x041b, B:155:0x03ff, B:156:0x037e, B:157:0x03a1, B:159:0x03a6, B:163:0x02a7, B:165:0x02ad, B:168:0x02b5, B:170:0x02b9, B:172:0x02cd, B:174:0x02d1, B:177:0x01f4, B:179:0x0202, B:181:0x0208, B:184:0x01c1), top: B:3:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m27821a(String str, boolean z, boolean z2) {
        String str2;
        String str3;
        int i;
        boolean z3;
        boolean z4;
        int i2;
        String path;
        String m27838b;
        File m27767a;
        int i3;
        String str4;
        String str5;
        int i4;
        File file;
        boolean z5;
        C6393a.m27563a("crashsdk", "crashsdk uploading logs");
        synchronized (f23797n) {
            try {
                if (C6399g.m27626b(str)) {
                    String m27973V = C6411g.m27973V();
                    File file2 = new File(m27973V);
                    if (!file2.exists()) {
                        str2 = "Folder not exist: " + m27973V;
                        str3 = "crashsdk";
                    } else {
                        File[] listFiles = file2.listFiles();
                        if (listFiles == null) {
                            C6393a.m27565b("List folder failed: " + m27973V);
                        } else {
                            int length = listFiles.length;
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            int i8 = 0;
                            int i9 = 0;
                            int i10 = 0;
                            int i11 = 0;
                            int i12 = 0;
                            int i13 = 0;
                            boolean z6 = false;
                            boolean z7 = false;
                            boolean z8 = false;
                            while (true) {
                                if (i5 >= length) {
                                    i = i8;
                                    z3 = z6;
                                    z4 = z7;
                                    break;
                                }
                                File file3 = listFiles[i5];
                                File[] fileArr = listFiles;
                                if (!file3.isFile()) {
                                    C6399g.m27618a(file3);
                                } else {
                                    String name = file3.getName();
                                    if (!name.endsWith(".tmp")) {
                                        i2 = length;
                                        z3 = z6;
                                        z4 = z7;
                                        if (file3.length() == 0) {
                                            i6++;
                                            C6399g.m27618a(file3);
                                        } else {
                                            if (z) {
                                                long currentTimeMillis = (System.currentTimeMillis() - file3.lastModified()) / 1000;
                                                if (currentTimeMillis < 0 || (currentTimeMillis >= 2 && (currentTimeMillis >= 5 || !file3.getName().endsWith(".log")))) {
                                                    z5 = true;
                                                    C6393a.m27562a(String.format(Locale.US, "file: %s, modify interval: %d s, safe upload: %s", file3.getName(), Long.valueOf(currentTimeMillis), Boolean.valueOf(z5)));
                                                    if (!z5) {
                                                        i8++;
                                                    }
                                                }
                                                z5 = false;
                                                C6393a.m27562a(String.format(Locale.US, "file: %s, modify interval: %d s, safe upload: %s", file3.getName(), Long.valueOf(currentTimeMillis), Boolean.valueOf(z5)));
                                                if (!z5) {
                                                }
                                            }
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                i = i8;
                                            }
                                            if (C6411g.m28000k()) {
                                                Matcher matcher = Pattern.compile("([^_]+)_([^_]+)_([^_]+)\\.crashsdk").matcher(file3.getName());
                                                if (matcher.matches()) {
                                                    i = i8;
                                                    try {
                                                        file = new File(C6411g.m27973V() + String.format(Locale.US, "%s%s_%s_%s.%s", m27883j(matcher.group(2)), m27891n(), m27793Q(), matcher.group(1), matcher.group(3)));
                                                        C6393a.m27563a("crashsdk", "File " + file3.getPath() + " matches, rename to " + file.getPath());
                                                        file3.renameTo(file);
                                                        if (file != file3) {
                                                            i12++;
                                                        }
                                                        file3 = file;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        C6399g.m27616a(th);
                                                        path = file3.getPath();
                                                        boolean[] m27892n = m27892n(path);
                                                        m27838b = m27838b(path, m27892n[0], m27892n[1]);
                                                        if (path != m27838b) {
                                                        }
                                                        m27767a = C6404d.m27767a(file3);
                                                        if (m27767a == null) {
                                                        }
                                                        if (m27767a == null) {
                                                        }
                                                        z7 = z4;
                                                        i5++;
                                                        listFiles = fileArr;
                                                        length = i2;
                                                        z6 = z3;
                                                        i8 = i;
                                                    }
                                                    path = file3.getPath();
                                                    boolean[] m27892n2 = m27892n(path);
                                                    m27838b = m27838b(path, m27892n2[0], m27892n2[1]);
                                                    if (path != m27838b) {
                                                        if (m27892n2[0]) {
                                                            i11++;
                                                        }
                                                        if (m27892n2[1]) {
                                                            i9++;
                                                        }
                                                        file3 = new File(m27838b);
                                                    }
                                                    m27767a = C6404d.m27767a(file3);
                                                    if (m27767a == null) {
                                                        m27767a = null;
                                                    } else if (file3 != m27767a && !file3.getName().equals(m27767a.getName()) && file3.exists()) {
                                                        file3.delete();
                                                    }
                                                    if (m27767a == null) {
                                                        C6393a.m27565b("onBeforeUploadLog return null, skip upload: " + file3.getAbsolutePath());
                                                    } else {
                                                        int m28015z = C6411g.m28015z();
                                                        if (m28015z <= 0 || m27767a.length() < m28015z) {
                                                            C6409d c6409d = new C6409d((byte) 0);
                                                            c6409d.f23817b = 0L;
                                                            c6409d.f23816a = System.currentTimeMillis();
                                                            String m27797U = m27797U();
                                                            if (new File(m27797U).exists()) {
                                                                m27829a(m27797U, new RunnableC6397e(451, new Object[]{m27797U, c6409d}));
                                                            }
                                                            long m27952A = C6411g.m27952A();
                                                            int m27953B = C6411g.m27953B();
                                                            int m27954C = C6411g.m27954C();
                                                            if (m27952A >= 0) {
                                                                i3 = i9;
                                                                if (c6409d.f23817b + m27767a.length() > m27952A) {
                                                                    c6409d.f23820e = true;
                                                                    str4 = "Reach max upload bytes: " + m27952A;
                                                                    C6393a.m27565b(str4);
                                                                    if (!c6409d.f23820e) {
                                                                        i9 = i3;
                                                                        z7 = z4;
                                                                        z3 = true;
                                                                    } else if (c6409d.f23822g) {
                                                                        i9 = i3;
                                                                        z7 = true;
                                                                    } else if (c6409d.f23821f) {
                                                                        i9 = i3;
                                                                        z7 = z4;
                                                                        z8 = true;
                                                                    } else {
                                                                        String name2 = m27767a.getName();
                                                                        if (name2.startsWith(m27792P())) {
                                                                            String[] split = name2.split("_", 10);
                                                                            if (split.length == 9) {
                                                                                str5 = split[1];
                                                                                boolean z9 = str5 == null && str5.equals(C6411g.m27969R());
                                                                                if (!C6395c.m27575a(m27767a, m27767a.getName(), str)) {
                                                                                    C6393a.m27564a("crashsdk", "Uploaded log: " + m27767a.getName(), null);
                                                                                    if (z9) {
                                                                                        C6410f.m27928a(13);
                                                                                    }
                                                                                    c6409d.f23817b += m27767a.length();
                                                                                    if (m27849b(m27767a)) {
                                                                                        c6409d.f23818c++;
                                                                                    } else {
                                                                                        c6409d.f23819d++;
                                                                                    }
                                                                                    String m27797U2 = m27797U();
                                                                                    m27829a(m27797U2, new RunnableC6397e(452, new Object[]{m27797U2, c6409d}));
                                                                                    m27767a.delete();
                                                                                    i4 = 3;
                                                                                    i13 = 0;
                                                                                } else {
                                                                                    i13++;
                                                                                    if (z9) {
                                                                                        C6410f.m27928a(14);
                                                                                    }
                                                                                    i4 = 3;
                                                                                }
                                                                                if (i13 < i4) {
                                                                                    C6393a.m27564a("crashsdk", "Upload failed 3 times continuously, abort upload!", null);
                                                                                    i9 = i3;
                                                                                    break;
                                                                                }
                                                                                i9 = i3;
                                                                                z7 = z4;
                                                                            }
                                                                        }
                                                                        str5 = null;
                                                                        if (str5 == null) {
                                                                        }
                                                                        if (!C6395c.m27575a(m27767a, m27767a.getName(), str)) {
                                                                        }
                                                                        if (i13 < i4) {
                                                                        }
                                                                    }
                                                                    i5++;
                                                                    listFiles = fileArr;
                                                                    length = i2;
                                                                    z6 = z3;
                                                                    i8 = i;
                                                                }
                                                            } else {
                                                                i3 = i9;
                                                            }
                                                            if (!C6411g.m27995f()) {
                                                                if (m27849b(m27767a)) {
                                                                    if (m27953B >= 0 && c6409d.f23818c >= m27953B) {
                                                                        c6409d.f23822g = true;
                                                                        str4 = "Reach max upload builtin log count: " + m27953B;
                                                                        C6393a.m27565b(str4);
                                                                    }
                                                                } else if (m27954C >= 0 && c6409d.f23819d >= m27954C) {
                                                                    c6409d.f23821f = true;
                                                                    str4 = "Reach max upload custom log count: " + m27954C;
                                                                    C6393a.m27565b(str4);
                                                                }
                                                            }
                                                            if (!c6409d.f23820e) {
                                                            }
                                                            i5++;
                                                            listFiles = fileArr;
                                                            length = i2;
                                                            z6 = z3;
                                                            i8 = i;
                                                        } else {
                                                            i10++;
                                                            C6399g.m27618a(m27767a);
                                                        }
                                                    }
                                                    z7 = z4;
                                                    i5++;
                                                    listFiles = fileArr;
                                                    length = i2;
                                                    z6 = z3;
                                                    i8 = i;
                                                }
                                            }
                                            i = i8;
                                            file = file3;
                                            if (file != file3) {
                                            }
                                            file3 = file;
                                            path = file3.getPath();
                                            boolean[] m27892n22 = m27892n(path);
                                            m27838b = m27838b(path, m27892n22[0], m27892n22[1]);
                                            if (path != m27838b) {
                                            }
                                            m27767a = C6404d.m27767a(file3);
                                            if (m27767a == null) {
                                            }
                                            if (m27767a == null) {
                                            }
                                            z7 = z4;
                                            i5++;
                                            listFiles = fileArr;
                                            length = i2;
                                            z6 = z3;
                                            i8 = i;
                                        }
                                        i = i8;
                                        z7 = z4;
                                        i5++;
                                        listFiles = fileArr;
                                        length = i2;
                                        z6 = z3;
                                        i8 = i;
                                    } else if ((System.currentTimeMillis() - file3.lastModified()) / 1000 > 30) {
                                        i2 = length;
                                        C6393a.m27565b("delete legacy tmp file: " + name);
                                        i7++;
                                        C6399g.m27618a(file3);
                                        i = i8;
                                        z3 = z6;
                                        i5++;
                                        listFiles = fileArr;
                                        length = i2;
                                        z6 = z3;
                                        i8 = i;
                                    }
                                }
                                i2 = length;
                                i = i8;
                                z3 = z6;
                                i5++;
                                listFiles = fileArr;
                                length = i2;
                                z6 = z3;
                                i8 = i;
                            }
                            if (i7 > 0) {
                                C6410f.m27929a(200, i7);
                            }
                            if (i6 > 0) {
                                C6410f.m27929a(15, i6);
                            }
                            if (i10 > 0) {
                                C6410f.m27929a(17, i10);
                            }
                            if (z3) {
                                C6410f.m27928a(19);
                            }
                            if (z4) {
                                C6410f.m27928a(20);
                            }
                            if (z8) {
                                C6410f.m27928a(21);
                            }
                            if (z3 || z4 || z8) {
                                C6410f.m27928a(18);
                            }
                            if (i11 > 0) {
                                C6410f.m27929a(24, i11);
                            }
                            if (i9 > 0) {
                                C6410f.m27929a((int) CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, i9);
                            }
                            if (i12 > 0) {
                                C6410f.m27929a(25, i12);
                            }
                            if (i > 0) {
                                C6410f.m27929a(26, i);
                            }
                        }
                        if (z2) {
                            f23798o.open();
                        }
                    }
                } else {
                    str2 = "upload url is empty!";
                    str3 = "crashsdk";
                }
                C6393a.m27563a(str3, str2);
                if (z2) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: a */
    private static void m27822a(Throwable th) {
        try {
            C6393a.m27568d("DEBUG", m27812a(th.getStackTrace(), (String) null).toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m27823a(Throwable th, OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.write("[DEBUG] CrashHandler occurred new exception:\n".getBytes("UTF-8"));
                th.printStackTrace(new PrintStream(outputStream));
                outputStream.write("\n\n".getBytes("UTF-8"));
            } catch (Throwable th2) {
                C6399g.m27616a(th2);
            }
        }
        C6399g.m27616a(th);
    }

    /* renamed from: a */
    private static void m27824a(Calendar calendar) {
        if (!C6411g.m27968Q()) {
            return;
        }
        long timeInMillis = calendar.getTimeInMillis();
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis2 = calendar.getTimeInMillis();
        long j = timeInMillis2 - timeInMillis;
        long j2 = 3600000;
        if (j <= 3600000) {
            j2 = 1000 + j;
        }
        C6398f.m27602a(0, new RunnableC6397e(415, new Object[]{Long.valueOf(timeInMillis2)}), j2);
    }

    /* renamed from: a */
    public static void m27825a(boolean z) {
        File[] listFiles;
        try {
            if (!C6402b.m27763y() || (listFiles = new File(C6411g.m27973V()).listFiles()) == null) {
                return;
            }
            int m28001l = C6411g.m28001l();
            int m28002m = C6411g.m28002m();
            if (listFiles.length < Math.min(m28001l, m28002m)) {
                return;
            }
            int i = 0;
            int i2 = 0;
            for (File file : listFiles) {
                if (m27849b(file)) {
                    i++;
                } else {
                    i2++;
                }
            }
            int i3 = (!z || i < m28001l) ? 0 : (i - m28001l) + 1;
            int i4 = (z || i2 < m28002m) ? 0 : (i2 - m28002m) + 1;
            if (i3 == 0 && i4 == 0) {
                return;
            }
            Arrays.sort(listFiles, new C6407b((byte) 0));
            int i5 = i3;
            int i6 = i4;
            for (File file2 : listFiles) {
                boolean m27849b = m27849b(file2);
                if (m27849b && i5 > 0) {
                    C6393a.m27563a("crashsdk", "Delete oldest crash log: " + file2.getPath());
                    file2.delete();
                    i5 += -1;
                } else if (!m27849b && i6 > 0) {
                    C6393a.m27563a("crashsdk", "Delete oldest custom log: " + file2.getPath());
                    file2.delete();
                    i6 += -1;
                }
                if (i5 == 0 && i6 == 0) {
                    break;
                }
            }
            C6410f.m27929a(16, i3 + i4);
            if (i3 > 0) {
                C6410f.m27929a(22, i3);
            }
            if (i4 <= 0) {
                return;
            }
            C6410f.m27929a(23, i4);
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: a */
    public static boolean m27826a() {
        if (f23789f == 0) {
            f23789f = 2L;
            if (m27878h(C6402b.m27732b("logs")) == 1) {
                f23789f = 1L;
            }
        }
        return f23789f == 1;
    }

    /* renamed from: a */
    public static boolean m27827a(ParcelFileDescriptor parcelFileDescriptor) {
        String str;
        if (f23784af) {
            str = "Can not call setHostFd and getHostFd in the same process!";
        } else if (C6402b.f23720d) {
            if (f23783ae != null) {
                C6393a.m27567c("crashsdk", "Has already set host fd!");
            }
            f23783ae = parcelFileDescriptor;
            int fd = parcelFileDescriptor.getFd();
            int nativeCmd = (int) JNIBridge.nativeCmd(13, fd, null, null);
            f23785ag = nativeCmd != -1;
            return fd == -1 || nativeCmd != -1;
        } else {
            str = "Crash so is not loaded!";
        }
        C6393a.m27568d("crashsdk", str);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m27828a(String str, long j, StringBuffer stringBuffer, String str2, long j2, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str3) {
        FileOutputStream fileOutputStream;
        C6406a c6406a;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            try {
                fileOutputStream = new FileOutputStream(str);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                c6406a = null;
                C6399g.m27616a(th);
                if (c6406a == null) {
                }
            }
        } else {
            fileOutputStream = null;
        }
        try {
            c6406a = new C6406a(j, fileOutputStream);
            try {
                synchronized (f23802s) {
                    f23804u = str;
                    if (C6402b.f23720d) {
                        JNIBridge.set(126, f23804u);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                C6399g.m27616a(th);
                if (c6406a == null) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            c6406a = null;
        }
        if (c6406a == null) {
            return false;
        }
        if ((j2 & 1) != 0) {
            try {
                m27843b(c6406a, str, str2);
            } catch (Throwable th4) {
                try {
                    m27823a(th4, c6406a);
                } finally {
                    C6399g.m27614a(c6406a);
                    C6399g.m27614a(fileOutputStream);
                }
            }
        }
        c6406a.write(stringBuffer.toString().getBytes());
        c6406a.write("\n".getBytes("UTF-8"));
        c6406a.flush();
        m27817a((OutputStream) c6406a);
        if ((j2 & 4) != 0) {
            m27842b((OutputStream) c6406a);
            c6406a.flush();
        }
        if (arrayList != null && arrayList.size() > 0) {
            C6392a.m27537a(c6406a, "UTF-8", arrayList);
        }
        if (arrayList2 != null && arrayList2.size() > 0) {
            C6392a.m27536a(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList2);
        }
        if (arrayList3 != null && arrayList3.size() > 0) {
            C6392a.m27546b(c6406a, "UTF-8", "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n", arrayList3);
        }
        if (str3 != null) {
            c6406a.flush();
            c6406a.write("threads dump:\n".getBytes("UTF-8"));
            f23791h = false;
            f23806w = str3;
            m27816a(c6406a, str3, j);
            f23806w = null;
            f23791h = true;
        }
        if ((j2 & 8) != 0 && i == 0) {
            c6406a.flush();
            c6406a.write("all threads dump:\n".getBytes("UTF-8"));
            f23805v = true;
            m27816a(c6406a, "all", 0L);
            f23805v = false;
        }
        if ((j2 & 16) != 0) {
            m27871f(c6406a);
        }
        if ((j2 & 2) != 0) {
            c6406a.mo23381a();
            m27815a(c6406a);
        }
        if (i != 0) {
            m27841b(c6406a);
        }
        try {
            ArrayList<String> arrayList4 = f23802s;
            synchronized (arrayList4) {
                f23803t++;
                String str4 = f23804u;
                if (str4 != null) {
                    arrayList4.add(str4);
                    if (arrayList4.size() > 3) {
                        arrayList4.remove(0);
                    }
                    if (C6402b.f23720d) {
                        JNIBridge.set(127, f23804u);
                    }
                    f23804u = null;
                }
                if (C6402b.f23720d) {
                    JNIBridge.set(25, f23803t);
                }
            }
        } catch (Throwable th5) {
            C6399g.m27616a(th5);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* renamed from: a */
    private static boolean m27829a(String str, RunnableC6397e runnableC6397e) {
        boolean z;
        FileChannel fileChannel;
        Exception e;
        synchronized (f23799p) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e2) {
                    C6399g.m27616a(e2);
                }
            }
            ?? r5 = 0;
            r5 = null;
            FileLock lock = null;
            z = false;
            try {
                try {
                    try {
                        fileChannel = new RandomAccessFile(file, "rw").getChannel();
                    } catch (Throwable th) {
                        th = th;
                        r5 = file;
                        C6399g.m27614a((Closeable) r5);
                        throw th;
                    }
                } catch (Exception e3) {
                    try {
                        C6399g.m27616a(e3);
                        fileChannel = null;
                    } catch (Exception e4) {
                        fileChannel = null;
                        e = e4;
                        C6399g.m27616a(e);
                        C6399g.m27614a(fileChannel);
                        return z;
                    }
                }
                if (fileChannel != null) {
                    try {
                        lock = fileChannel.lock();
                    } catch (Exception e5) {
                        try {
                            C6399g.m27616a(e5);
                        } catch (Exception e6) {
                            e = e6;
                            C6399g.m27616a(e);
                            C6399g.m27614a(fileChannel);
                            return z;
                        }
                    }
                }
                try {
                    z = runnableC6397e.mo23362a();
                    C6399g.m27614a(fileChannel);
                } finally {
                    if (lock != null) {
                        try {
                            lock.release();
                        } catch (Exception e7) {
                            C6399g.m27616a(e7);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m27830a(String str, C6409d c6409d) {
        String m27608a = C6399g.m27608a(new File(str), 64, false);
        if (m27608a == null) {
            return false;
        }
        try {
            Matcher matcher = Pattern.compile("(\\d+)\\s+(\\d+)\\s+(\\d+)\\s+(\\d+)").matcher(m27608a);
            if (matcher.find()) {
                long parseLong = Long.parseLong(matcher.group(1));
                if (System.currentTimeMillis() - parseLong < 86400000) {
                    c6409d.f23817b = Long.parseLong(matcher.group(2));
                    c6409d.f23818c = Integer.parseInt(matcher.group(3));
                    c6409d.f23819d = Integer.parseInt(matcher.group(4));
                    c6409d.f23816a = parseLong;
                }
            }
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m27831a(String str, String str2, boolean z) {
        if (m27894o(str2)) {
            C6400h.m27657a(str, str2, true, z);
            C6393a.m27565b(String.format(Locale.US, "Custom log '%s' has reach max count!", str2));
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m27832a(StringBuffer stringBuffer, String str, long j, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3, String str2) {
        long j2;
        boolean z;
        boolean m27828a;
        long j3;
        if (f23787c.get()) {
            C6393a.m27565b("Processing java crash, skip generate custom log: " + str);
            return false;
        }
        boolean z2 = f23785ag || C6402b.m27703L();
        if (!z2 && !C6396d.m27593e()) {
            C6393a.m27567c("DEBUG", C6396d.m27590b());
            return false;
        } else if (!m27861d(str)) {
            C6393a.m27568d("DEBUG", "custom log sample miss: " + str);
            return false;
        } else if (m27834aa()) {
            C6393a.m27565b("Processing native crash, skip generate custom log: " + str);
            return false;
        } else if (stringBuffer == null || str == null) {
            return false;
        } else {
            String str3 = C6411g.m27973V() + m27886k(str);
            boolean z3 = (j & 32) != 0;
            if (z2) {
                if (C6402b.f23720d) {
                    int i = z3 ? 1 : 0;
                    int i2 = z3 ? 1 : 0;
                    j3 = JNIBridge.nativeClientCreateConnection(str3, "custom", str, i);
                } else {
                    j3 = 0;
                }
                if (j3 == 0) {
                    C6393a.m27568d("DEBUG", "skip custom log: " + str);
                    return false;
                }
                j2 = j3;
            } else if (m27831a(m27879h(), str, z3)) {
                return false;
            } else {
                C6411g.m27981a();
                m27825a(false);
                j2 = 0;
            }
            synchronized (f23800q) {
                long j4 = j2;
                boolean z4 = z3 ? 1 : 0;
                Object[] objArr = z3 ? 1 : 0;
                z = z4;
                m27828a = m27828a(str3, j4, stringBuffer, str, j, arrayList, arrayList2, arrayList3, str2);
            }
            if (m27828a && !z2) {
                m27846b(m27879h(), str, z);
            }
            if (j2 != 0) {
                JNIBridge.nativeClientCloseConnection(j2);
            }
            if (!m27828a) {
                return false;
            }
            if (!z2) {
                m27900r(str3);
            }
            if (!z2) {
                str3 = m27808a(m27889m(str3));
            }
            m27845b(str3, str);
            if (!z || z2) {
                return true;
            }
            try {
                m27833a(true, false);
                return true;
            } catch (Throwable th) {
                C6399g.m27616a(th);
                return true;
            }
        }
    }

    /* renamed from: a */
    public static boolean m27833a(boolean z, boolean z2) {
        if (!f23788d) {
            if (C6402b.f23720d) {
                JNIBridge.set(1, true);
            }
            f23788d = true;
        }
        try {
            String m27885k = m27885k();
            if (C6399g.m27621a(m27885k)) {
                C6393a.m27563a("crashsdk", "CrashHandler url is empty!");
                return false;
            }
            if (C6398f.m27601a(z ? 1 : 0, new RunnableC6397e(406, new Object[]{m27885k, Boolean.valueOf(z2), Boolean.valueOf(z)})) && z) {
                ConditionVariable conditionVariable = f23798o;
                conditionVariable.close();
                if (!conditionVariable.block(3000L)) {
                    C6393a.m27563a("crashsdk", "timeout to wait for uploading");
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return false;
        }
    }

    /* renamed from: aa */
    private static boolean m27834aa() {
        return C6402b.f23720d && JNIBridge.nativeIsCrashing();
    }

    /* renamed from: ab */
    private static void m27835ab() {
        String m27974W = C6411g.m27974W();
        File file = new File(m27974W);
        if (!file.isDirectory()) {
            return;
        }
        try {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length <= 150) {
                return;
            }
            Arrays.sort(listFiles, new C6407b((byte) 0));
            int length = listFiles.length - 150;
            int i = length < 0 ? 0 : length;
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = 0;
            int i3 = 0;
            while (i2 < listFiles.length) {
                File file2 = listFiles[i2];
                boolean z = i2 < i;
                if (!z && currentTimeMillis - file2.lastModified() >= 432000000) {
                    z = true;
                }
                if (!z) {
                    break;
                }
                file2.delete();
                i3++;
                if (0 >= 3) {
                    break;
                }
                i2++;
            }
            C6393a.m27562a("Removed " + i3 + " logs in " + m27974W);
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: b */
    public static int m27836b(OutputStream outputStream, String str, int i) {
        int i2;
        DataInputStream dataInputStream;
        int i3;
        DataInputStream dataInputStream2 = null;
        int i4 = 0;
        try {
            File file = new File(str);
            if (file.exists()) {
                byte[] m27794R = m27794R();
                if (m27794R == null) {
                    outputStream.write("(alloc buffer failed!)\n".getBytes("UTF-8"));
                    return 0;
                }
                dataInputStream = new DataInputStream(new FileInputStream(file));
                i3 = 0;
                i2 = 0;
                loop0: while (true) {
                    boolean z = false;
                    while (true) {
                        try {
                            int read = dataInputStream.read(m27794R);
                            if (read == -1) {
                                break loop0;
                            }
                            i3 += read;
                            int i5 = i - i2;
                            if (read <= i5 + 32) {
                                i5 = read;
                            }
                            if (i5 > 0 && !z) {
                                outputStream.write(m27794R, 0, i5);
                                i2 += i5;
                            }
                            if (!z) {
                                if (i5 < read || i2 >= i) {
                                    z = true;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            i4 = i2;
                            dataInputStream2 = dataInputStream;
                            try {
                                m27823a(th, outputStream);
                                C6399g.m27614a(dataInputStream2);
                                i2 = i4;
                                m27817a(outputStream);
                                return i2;
                            } finally {
                                C6399g.m27614a(dataInputStream2);
                            }
                        }
                    }
                }
            } else {
                outputStream.write(("file: '" + str + "' not exists!\n").getBytes("UTF-8"));
                dataInputStream = null;
                i3 = 0;
                i2 = 0;
            }
            if (i2 > 0) {
                outputStream.write("\n".getBytes("UTF-8"));
            }
            if (i2 < i3) {
                outputStream.write(String.format(Locale.US, "(truncated %d bytes)\n", Integer.valueOf(i3 - i2)).getBytes("UTF-8"));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        m27817a(outputStream);
        return i2;
    }

    /* renamed from: b */
    public static long m27837b() {
        if (f23790g == -1) {
            f23790g = m27878h(C6402b.m27732b("local"));
        }
        return f23790g;
    }

    /* renamed from: b */
    private static String m27838b(String str, boolean z, boolean z2) {
        if (z) {
            try {
                str = m27889m(str);
            } catch (Throwable th) {
                C6399g.m27616a(th);
            }
        }
        if (z2) {
            try {
                return m27808a(str);
            } catch (Throwable th2) {
                C6399g.m27616a(th2);
                return str;
            }
        }
        return str;
    }

    /* renamed from: b */
    public static void m27839b(int i) {
        C6398f.m27602a(0, new RunnableC6397e(410), i * IjkMediaCodecInfo.RANK_MAX);
    }

    /* renamed from: b */
    public static void m27840b(Context context) {
        if (!C6411g.m27962K()) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            intentFilter.addAction("android.intent.action.BATTERY_LOW");
            intentFilter.addAction("android.intent.action.BATTERY_OKAY");
            context.registerReceiver(f23768Q, intentFilter, null, C6398f.m27597a(1));
            f23769R = true;
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: b */
    private static void m27841b(C6406a c6406a) {
        f23791h = false;
        try {
            c6406a.write((m27901s("LOG_END") + "\n").getBytes("UTF-8"));
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        f23791h = true;
    }

    /* renamed from: b */
    private static void m27842b(OutputStream outputStream) {
        BufferedReader bufferedReader = null;
        try {
            outputStream.write("logcat:\n".getBytes("UTF-8"));
        } finally {
            try {
                C6399g.m27614a(bufferedReader);
                m27817a(outputStream);
            } finally {
            }
        }
        if (C6411g.m28003n() <= 0) {
            outputStream.write("[DEBUG] custom java logcat lines count is 0!\n".getBytes("UTF-8"));
            m27817a(outputStream);
            return;
        }
        int m28003n = C6411g.m28003n();
        bufferedReader = m27805a(new InputStreamReader(Runtime.getRuntime().exec(new String[]{"logcat", "-d", "-b", C6520d.f24335ar, "-b", "main", "-v", "threadtime", "-t", String.valueOf(m28003n)}).getInputStream()));
        if (bufferedReader == null) {
            outputStream.write("[DEBUG] alloc buffer failed!\n".getBytes("UTF-8"));
            m27817a(outputStream);
            return;
        }
        f23791h = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            i++;
            if (i2 < m28003n && !readLine.contains(" I auditd ") && !readLine.contains(" I liblog ")) {
                outputStream.write(readLine.getBytes("UTF-8"));
                outputStream.write("\n".getBytes("UTF-8"));
                i2++;
            }
        }
        outputStream.write(String.format(Locale.US, "[DEBUG] Read %d lines, wrote %d lines.\n", Integer.valueOf(i), Integer.valueOf(i2)).getBytes("UTF-8"));
        f23791h = true;
        C6399g.m27614a(bufferedReader);
        m27817a(outputStream);
    }

    /* renamed from: b */
    private static void m27843b(OutputStream outputStream, String str, String str2) {
        String str3;
        try {
            outputStream.write("*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m27823a(th, outputStream);
        }
        try {
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "Basic Information: 'pid: %d/tid: %d/time: %s'\n", Integer.valueOf(Process.myPid()), Integer.valueOf(Process.myTid()), m27891n()).getBytes("UTF-8"));
            Object[] objArr = new Object[3];
            objArr[0] = m27864e();
            if (C6399g.m27621a(f23795l)) {
                m27796T();
            }
            objArr[1] = f23795l;
            objArr[2] = m27869f();
            outputStream.write(String.format(locale, "Cpu Information: 'abi: %s/processor: %s/hardware: %s'\n", objArr).getBytes("UTF-8"));
        } catch (Throwable th2) {
            m27823a(th2, outputStream);
        }
        try {
            Locale locale2 = Locale.US;
            outputStream.write(String.format(locale2, "Mobile Information: 'model: %s/version: %s/sdk: %d'\n", Build.MODEL, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT)).getBytes("UTF-8"));
            outputStream.write(("Build fingerprint: '" + Build.FINGERPRINT + "'\n").getBytes("UTF-8"));
            Object[] objArr2 = new Object[4];
            objArr2[0] = m27811a(new Date(f23786b));
            objArr2[1] = Long.valueOf(Runtime.getRuntime().maxMemory());
            objArr2[2] = C6399g.m27630d();
            objArr2[3] = C6402b.m27693B() ? "fg" : "bg";
            outputStream.write(String.format(locale2, "Runtime Information: 'start: %s/maxheap: %s/primaryabi: %s/ground: %s'\n", objArr2).getBytes("UTF-8"));
        } catch (Throwable th3) {
            m27823a(th3, outputStream);
        }
        try {
            Locale locale3 = Locale.US;
            outputStream.write(String.format(locale3, "Application Information: 'version: %s/subversion: %s/buildseq: %s/versioncode: %d'\n", C6411g.m27969R(), C6411g.m27970S(), C6411g.m27971T(), Integer.valueOf(C6392a.m27547c())).getBytes("UTF-8"));
            String str4 = "0";
            String str5 = "";
            if (C6402b.f23720d) {
                String nativeGet = JNIBridge.nativeGet(1, 0L, null);
                str3 = JNIBridge.nativeGet(2, 0L, null);
                str4 = nativeGet;
            } else {
                str3 = str5;
            }
            outputStream.write(String.format(locale3, "CrashSDK Information: 'version: %s/nativeseq: %s/javaseq: %s/arch: %s/target: %s'\n", "3.3.1.1", str4, "210916105822", str3, "release").getBytes("UTF-8"));
            if (str != null) {
                str5 = str;
            }
            outputStream.write(("Report Name: " + str5.substring(str5.lastIndexOf(47) + 1) + "\n").getBytes("UTF-8"));
        } catch (Throwable th4) {
            m27823a(th4, outputStream);
        }
        try {
            outputStream.write(String.format("UUID: %s\n", f23785ag ? m27901s("UUID") : f23753B).getBytes("UTF-8"));
            outputStream.write(("Log Type: " + str2 + "\n").getBytes("UTF-8"));
        } catch (Throwable th5) {
            m27823a(th5, outputStream);
        }
        try {
            String m27696E = C6402b.m27696E();
            if (C6399g.m27621a(m27696E)) {
                m27696E = "(none)";
            }
            outputStream.write(("Activity: " + m27696E + "\n").getBytes("UTF-8"));
        } catch (Throwable th6) {
            m27823a(th6, outputStream);
        }
        m27817a(outputStream);
        try {
            C6392a.m27534a(outputStream, "UTF-8");
            if (f23785ag) {
                f23791h = false;
                outputStream.write(m27901s("HEADER").getBytes("UTF-8"));
                f23791h = true;
            }
        } catch (Throwable th7) {
            m27823a(th7, outputStream);
        }
        m27817a(outputStream);
    }

    /* renamed from: b */
    public static void m27844b(String str) {
        synchronized (f23808y) {
            f23807x = str;
            C6394b.m27571a(C6402b.m27747i(), str + "\n");
        }
    }

    /* renamed from: b */
    private static void m27845b(String str, String str2) {
        try {
            C6404d.m27771a(str, m27879h(), str2);
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: b */
    public static void m27846b(String str, String str2, boolean z) {
        C6400h.m27657a(str, str2, false, z);
    }

    /* renamed from: b */
    public static void m27847b(boolean z) {
        try {
            boolean z2 = C6411g.m28007r() && C6402b.m27697F() && !f23788d;
            if (!z2) {
                z2 = C6411g.m28008s();
            }
            if (!z2) {
                return;
            }
            if (!z) {
                m27833a(true, false);
                return;
            }
            String m27885k = m27885k();
            if (C6399g.m27621a(m27885k)) {
                return;
            }
            m27884j();
            m27821a(m27885k, false, false);
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: b */
    public static boolean m27848b(int i, Object[] objArr) {
        if (i == 451) {
            if (!f23778a && objArr == null) {
                throw new AssertionError();
            }
            return m27830a((String) objArr[0], (C6409d) objArr[1]);
        } else if (i != 452) {
            if (!f23778a) {
                throw new AssertionError();
            }
            return false;
        } else if (!f23778a && objArr == null) {
            throw new AssertionError();
        } else {
            C6409d c6409d = (C6409d) objArr[1];
            return C6399g.m27620a(new File((String) objArr[0]), String.format(Locale.US, "%d %d %d %d", Long.valueOf(c6409d.f23816a), Long.valueOf(c6409d.f23817b), Integer.valueOf(c6409d.f23818c), Integer.valueOf(c6409d.f23819d)).getBytes());
        }
    }

    /* renamed from: b */
    private static boolean m27849b(File file) {
        int indexOf;
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(95);
        if (lastIndexOf > 0 && (indexOf = name.indexOf(46, lastIndexOf)) > 0) {
            String substring = name.substring(lastIndexOf + 1, indexOf);
            return LogType.JAVA_TYPE.equals(substring) || "ucebujava".equals(substring) || LogType.NATIVE_TYPE.equals(substring) || "ucebujni".equals(substring) || LogType.UNEXP_TYPE.equals(substring) || LogType.ANR_TYPE.equals(substring);
        }
        return false;
    }

    /* renamed from: c */
    public static void m27851c() {
        f23792i = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:22:0x004d, B:24:0x0065, B:26:0x006b, B:28:0x006e, B:30:0x0076), top: B:21:0x004d }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m27852c(OutputStream outputStream) {
        HashSet hashSet;
        Throwable th;
        File file;
        File[] listFiles;
        try {
            outputStream.write("disk info:\n".getBytes("UTF-8"));
        } catch (Throwable th2) {
            m27823a(th2, outputStream);
        }
        if (f23785ag) {
            f23791h = false;
            try {
                outputStream.write(m27901s("FSSTAT").getBytes("UTF-8"));
            } catch (Throwable th3) {
                m27823a(th3, outputStream);
            }
            f23791h = true;
        } else {
            try {
                hashSet = new HashSet();
                try {
                    m27820a(outputStream, m27807a(new File(C6399g.m27623b())), hashSet);
                } catch (Throwable th4) {
                    th = th4;
                    m27823a(th, outputStream);
                    m27820a(outputStream, m27807a(Environment.getExternalStorageDirectory()), hashSet);
                    file = new File("/storage");
                    if (file.exists()) {
                        while (r2 < r3) {
                        }
                    }
                    m27817a(outputStream);
                }
            } catch (Throwable th5) {
                hashSet = null;
                th = th5;
            }
            try {
                m27820a(outputStream, m27807a(Environment.getExternalStorageDirectory()), hashSet);
                file = new File("/storage");
                if (file.exists() && (listFiles = file.listFiles()) != null) {
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            m27820a(outputStream, m27807a(file2), hashSet);
                        }
                    }
                }
            } catch (Throwable th6) {
                m27823a(th6, outputStream);
            }
        }
        m27817a(outputStream);
    }

    /* renamed from: c */
    public static void m27853c(String str) {
        synchronized (f23809z) {
            String m27750l = C6402b.m27750l();
            C6394b.m27571a(m27750l, str + "\n");
        }
    }

    /* renamed from: c */
    public static void m27854c(boolean z) {
        boolean z2 = true;
        if (!f23769R ? !z || !C6411g.m27962K() : z && C6411g.m27962K()) {
            z2 = false;
        }
        if (z2) {
            RunnableC6397e runnableC6397e = f23770S;
            if (C6398f.m27604b(runnableC6397e)) {
                C6398f.m27600a(runnableC6397e);
            }
            C6398f.m27602a(0, runnableC6397e, 3000L);
        }
    }

    /* renamed from: d */
    public static String m27857d() {
        String str = f23792i;
        if (str != null) {
            return str;
        }
        String m27883j = m27883j(null);
        f23792i = m27883j;
        return m27883j;
    }

    /* renamed from: d */
    private static void m27858d(OutputStream outputStream) {
        if (C6402b.f23720d) {
            String m27753o = C6402b.m27753o();
            f23791h = false;
            if (1 == JNIBridge.cmd(17, m27753o)) {
                File file = new File(m27753o);
                try {
                    byte[] m27633e = C6399g.m27633e(file);
                    if (m27633e != null) {
                        outputStream.write(m27633e);
                    }
                } catch (Throwable th) {
                    m27823a(th, outputStream);
                }
                try {
                    file.delete();
                } catch (Throwable th2) {
                    m27823a(th2, outputStream);
                }
                f23791h = true;
                m27817a(outputStream);
            }
            f23791h = true;
            return;
        }
        File[] fileArr = null;
        int i = IMediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR;
        try {
            i = C6411g.m27959H();
            fileArr = new File("/proc/self/fd").listFiles();
            if (fileArr != null) {
                outputStream.write(String.format(Locale.US, "opened file count: %d, write limit: %d.\n", Integer.valueOf(fileArr.length), Integer.valueOf(i)).getBytes("UTF-8"));
            } else {
                outputStream.write("[DEBUG] listFiles failed!\n".getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            m27823a(th3, outputStream);
        }
        if (fileArr != null) {
            try {
                if (fileArr.length >= i) {
                    outputStream.write("opened files:\n".getBytes("UTF-8"));
                    StringBuilder sb = new StringBuilder();
                    for (File file2 : fileArr) {
                        sb.append(file2.getName());
                        sb.append(" -> ");
                        sb.append(file2.getCanonicalPath());
                        sb.append("\n");
                    }
                    outputStream.write(sb.toString().getBytes("UTF-8"));
                }
            } catch (Throwable th4) {
                m27823a(th4, outputStream);
            }
        }
        m27817a(outputStream);
    }

    /* renamed from: d */
    public static void m27859d(boolean z) {
        C6410f.m27946d(false);
        if (z) {
            C6410f.m27936a(C6402b.m27736c(), false);
        } else {
            C6410f.m27923a();
        }
        C6400h.m27676i();
    }

    /* renamed from: d */
    public static boolean m27860d(Context context) {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        boolean z = false;
        if (activityManager == null || (processesInErrorState = activityManager.getProcessesInErrorState()) == null) {
            return false;
        }
        int myPid = Process.myPid();
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.ProcessErrorStateInfo next = it.next();
            if (next.pid == myPid) {
                f23766O = true;
                if (m27791O()) {
                    C6393a.m27568d("crashsdk", "ANR occurred in process: " + next.processName);
                }
                if (C6402b.f23720d) {
                    JNIBridge.set(130, next.longMsg);
                }
                z = true;
            }
        }
        if (!z && C6402b.f23720d) {
            m27799W();
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m27861d(String str) {
        if (f23785ag) {
            return true;
        }
        try {
            return m27896p(str);
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return true;
        }
    }

    /* renamed from: e */
    public static int m27863e(boolean z) {
        return C6410f.m27925a(z);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:30|(2:32|33)|34|35|36|(1:40)|41|(1:45)|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0141, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0142, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #1 {all -> 0x00d1, blocks: (B:28:0x0098, B:30:0x00ad), top: B:27:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:36:0x00d8, B:38:0x00de, B:40:0x00e6, B:41:0x010c, B:43:0x0112, B:45:0x011a), top: B:35:0x00d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0112 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:36:0x00d8, B:38:0x00de, B:40:0x00e6, B:41:0x010c, B:43:0x0112, B:45:0x011a), top: B:35:0x00d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x006d  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m27864e() {
        String str;
        String str2;
        boolean z;
        String str3;
        String str4;
        Method declaredMethod;
        if (!C6399g.m27621a(f23793j)) {
            return f23793j;
        }
        String str5 = null;
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                Field declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                if (obj != null && (obj instanceof String[])) {
                    String[] strArr = (String[]) obj;
                    StringBuilder sb = new StringBuilder();
                    int length = strArr.length;
                    int i = 0;
                    boolean z2 = true;
                    while (i < length) {
                        String str6 = strArr[i];
                        if (!z2) {
                            sb.append(",");
                        }
                        sb.append(str6);
                        i++;
                        z2 = false;
                    }
                    f23793j = sb.toString();
                }
            }
        } catch (Throwable unused) {
        }
        if (C6399g.m27621a(f23793j)) {
            try {
                str = Build.CPU_ABI;
            } catch (Throwable unused2) {
                str = null;
            }
            try {
                str2 = Build.CPU_ABI2;
            } catch (Throwable unused3) {
                str2 = null;
                z = !C6399g.m27621a(str);
                if (z) {
                }
                if (!C6399g.m27621a(str2)) {
                }
                declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
                if (declaredMethod != null) {
                }
            }
            z = !C6399g.m27621a(str);
            if (z) {
                f23793j = str;
            }
            if (!C6399g.m27621a(str2)) {
                if (z) {
                    f23793j += ",";
                    f23793j += str2;
                } else {
                    f23793j = str2;
                }
            }
        }
        try {
            declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class, String.class);
        } catch (Throwable th) {
            th = th;
            str3 = null;
        }
        if (declaredMethod != null) {
            str4 = null;
            if (!C6399g.m27621a(str5)) {
                f23793j += ",";
                f23793j += str5;
            }
            if (!C6399g.m27621a(str4)) {
                f23793j += ",";
                f23793j += str4;
            }
            return f23793j;
        }
        declaredMethod.setAccessible(true);
        str3 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi", null);
        try {
            str4 = (String) declaredMethod.invoke(null, "ro.product.cpu.abi2", null);
        } catch (Throwable th2) {
            th = th2;
            C6399g.m27616a(th);
            str4 = null;
            str5 = str3;
            if (!C6399g.m27621a(str5)) {
            }
            if (!C6399g.m27621a(str4)) {
            }
            return f23793j;
        }
        str5 = str3;
        if (!C6399g.m27621a(str5) && !f23793j.contains(str5)) {
            f23793j += ",";
            f23793j += str5;
        }
        if (!C6399g.m27621a(str4) && !f23793j.contains(str4)) {
            f23793j += ",";
            f23793j += str4;
        }
        return f23793j;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m27865e(OutputStream outputStream) {
        int i;
        int i2;
        File[] fileArr = null;
        try {
            i = C6411g.m27960I();
            try {
                fileArr = new File("/proc/self/task").listFiles();
            } catch (Throwable th) {
                th = th;
                C6399g.m27616a(th);
                i2 = 0;
                if (fileArr != null) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            i = IjkMediaCodecInfo.RANK_SECURE;
        }
        if (fileArr == null) {
            return;
        }
        i2 = fileArr.length;
        if (i2 < i) {
            return;
        }
        if (fileArr != null) {
            return;
        }
        try {
            outputStream.write("threads info:\n".getBytes("UTF-8"));
            outputStream.write(String.format(Locale.US, "threads count: %d, dump limit: %d.\n", Integer.valueOf(i2), Integer.valueOf(i)).getBytes("UTF-8"));
            outputStream.write(" tid     name\n".getBytes("UTF-8"));
            for (File file : fileArr) {
                outputStream.write(String.format(Locale.US, "%5s %s\n", file.getName(), m27887l(C6399g.m27608a(new File(file.getPath(), "comm"), 128, false))).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            m27823a(th3, outputStream);
        }
        m27817a(outputStream);
    }

    /* renamed from: e */
    public static boolean m27866e(String str) {
        try {
            if (!C6399g.m27626b(str) || !str.startsWith("lib") || !str.endsWith(".so")) {
                return false;
            }
            System.loadLibrary(str.substring(3, str.length() - 3));
            return true;
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return false;
        }
    }

    /* renamed from: f */
    public static int m27868f(boolean z) {
        int m27937b = z ? C6410f.m27934a(C6402b.m27736c()) ? 1 : 0 : C6410f.m27937b();
        int m27938b = C6410f.m27938b(z);
        return m27938b > m27937b ? m27938b : m27937b;
    }

    /* renamed from: f */
    public static String m27869f() {
        if (C6399g.m27621a(f23794k)) {
            m27796T();
        }
        return f23794k;
    }

    /* renamed from: f */
    public static StringBuilder m27870f(String str) {
        return m27812a(Thread.currentThread().getStackTrace(), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m27871f(OutputStream outputStream) {
        BufferedReader bufferedReader;
        int indexOf;
        boolean z;
        if (!C6402b.f23720d) {
            return;
        }
        try {
            outputStream.write("solib build id:\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m27823a(th, outputStream);
        }
        FileReader fileReader = null;
        try {
            ArrayList arrayList = new ArrayList();
            FileReader fileReader2 = new FileReader(new File("/proc/self/maps"));
            try {
                bufferedReader = new BufferedReader(fileReader2, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        } else if (readLine.endsWith(".so") && (indexOf = readLine.indexOf(47)) != -1) {
                            String substring = readLine.substring(indexOf);
                            if (!substring.contains("/data/") && !substring.contains(C6392a.f23600a)) {
                                z = false;
                                if (z && !arrayList.contains(substring)) {
                                    arrayList.add(substring);
                                    if (!f23785ag) {
                                        outputStream.write((String.format("$^%s`%s^$", "SOBUILDID", substring) + "\n").getBytes("UTF-8"));
                                    } else {
                                        outputStream.write(String.format(Locale.US, "%s: %s\n", substring, JNIBridge.nativeGet(3, 0L, substring)).getBytes("UTF-8"));
                                    }
                                }
                            }
                            z = true;
                            if (z) {
                                arrayList.add(substring);
                                if (!f23785ag) {
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileReader = fileReader2;
                        try {
                            m27823a(th, outputStream);
                            C6399g.m27614a(fileReader);
                            C6399g.m27614a(bufferedReader);
                            m27817a(outputStream);
                        } catch (Throwable th3) {
                            C6399g.m27614a(fileReader);
                            C6399g.m27614a(bufferedReader);
                            throw th3;
                        }
                    }
                }
                C6399g.m27614a(fileReader2);
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
        C6399g.m27614a(bufferedReader);
        m27817a(outputStream);
    }

    /* renamed from: g */
    public static String m27873g() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("JavaMax:    ");
            sb.append(Runtime.getRuntime().maxMemory() / IjkMediaMeta.AV_CH_SIDE_RIGHT);
            sb.append(" kB\n");
            sb.append("JavaTotal:  ");
            sb.append(Runtime.getRuntime().totalMemory() / IjkMediaMeta.AV_CH_SIDE_RIGHT);
            sb.append(" kB\n");
            sb.append("JavaFree:   ");
            sb.append(Runtime.getRuntime().freeMemory() / IjkMediaMeta.AV_CH_SIDE_RIGHT);
            sb.append(" kB\n");
            sb.append("NativeHeap: ");
            sb.append(Debug.getNativeHeapSize() / IjkMediaMeta.AV_CH_SIDE_RIGHT);
            sb.append(" kB\n");
            sb.append("NativeAllocated: ");
            sb.append(Debug.getNativeHeapAllocatedSize() / IjkMediaMeta.AV_CH_SIDE_RIGHT);
            sb.append(" kB\n");
            sb.append("NativeFree: ");
            sb.append(Debug.getNativeHeapFreeSize() / IjkMediaMeta.AV_CH_SIDE_RIGHT);
            sb.append(" kB\n");
            ActivityManager activityManager = (ActivityManager) C6399g.m27607a().getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                sb.append("availMem:   ");
                sb.append(memoryInfo.availMem / IjkMediaMeta.AV_CH_SIDE_RIGHT);
                sb.append(" kB\n");
                sb.append("threshold:  ");
                sb.append(memoryInfo.threshold / IjkMediaMeta.AV_CH_SIDE_RIGHT);
                sb.append(" kB\n");
                sb.append("lowMemory:  ");
                sb.append(memoryInfo.lowMemory);
                sb.append("\n");
            }
            return sb.toString();
        } catch (Throwable th) {
            C6399g.m27616a(th);
            return "";
        }
    }

    /* renamed from: g */
    private static void m27875g(OutputStream outputStream) {
        try {
            outputStream.write("recent status:\n".getBytes("UTF-8"));
        } catch (Throwable th) {
            m27823a(th, outputStream);
        }
        try {
            outputStream.write(String.format(Locale.US, "last version: '%s'\n", f23785ag ? m27901s("LASTVER") : C6392a.m27558m()).getBytes("UTF-8"));
        } catch (Throwable th2) {
            m27823a(th2, outputStream);
        }
        try {
            ArrayList<String> arrayList = f23802s;
            synchronized (arrayList) {
                if (f23804u != null) {
                    outputStream.write(String.format(Locale.US, "generating log: %s\n", f23804u).getBytes("UTF-8"));
                }
                if (f23803t > 0 || arrayList.size() > 0) {
                    outputStream.write(String.format(Locale.US, "generated %d logs, recent are:\n", Integer.valueOf(f23803t)).getBytes("UTF-8"));
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        outputStream.write(String.format(Locale.US, "* %s\n", it.next()).getBytes("UTF-8"));
                    }
                }
            }
            Locale locale = Locale.US;
            outputStream.write(String.format(locale, "dumping all threads: %s\n", Boolean.valueOf(f23805v)).getBytes("UTF-8"));
            String str = f23806w;
            if (str != null) {
                outputStream.write(String.format(locale, "dumping threads: %s\n", str).getBytes("UTF-8"));
            }
        } catch (Throwable th3) {
            m27823a(th3, outputStream);
        }
        m27817a(outputStream);
    }

    /* renamed from: h */
    private static long m27878h(String str) {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("getLong", String.class, Long.TYPE);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return ((Long) declaredMethod.invoke(null, str, 0L)).longValue();
            }
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        return 0L;
    }

    /* renamed from: h */
    public static String m27879h() {
        String str = f23796m;
        if (str != null) {
            return str;
        }
        String m27806a = m27806a(Process.myPid());
        f23796m = m27806a;
        return m27806a;
    }

    /* renamed from: i */
    private static String m27881i(String str) {
        try {
            return str.replaceAll("[^0-9a-zA-Z-.]", "-");
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: i */
    public static boolean m27882i() {
        return f23788d;
    }

    /* renamed from: j */
    private static String m27883j(String str) {
        if (str == null) {
            str = String.valueOf(System.currentTimeMillis()) + new Random().nextInt(BufferedRandomAccessFile.BuffSz_);
        }
        return String.format(Locale.US, "%s%s_%s_%s_%s_%s_", m27792P(), C6411g.m27969R(), C6411g.m27971T(), m27881i(Build.MODEL), m27881i(Build.VERSION.RELEASE), str);
    }

    /* renamed from: j */
    public static void m27884j() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitNetwork().build());
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
    }

    /* renamed from: k */
    public static String m27885k() {
        String str = f23807x;
        if (C6399g.m27621a(str)) {
            synchronized (f23808y) {
                str = C6399g.m27609a(C6402b.m27747i(), C6411g.m27967P() ? "https://errlogos.umeng.com/upload" : "https://errlog.umeng.com/upload", true);
                f23807x = str;
            }
        }
        return str;
    }

    /* renamed from: k */
    private static String m27886k(String str) {
        return String.format(Locale.US, "%s%s_%s_%s.log", m27857d(), m27891n(), m27793Q(), str);
    }

    /* renamed from: l */
    private static String m27887l(String str) {
        if (C6399g.m27626b(str)) {
            int indexOf = str.indexOf(0);
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
            return str.trim();
        }
        return "";
    }

    /* renamed from: l */
    public static void m27888l() {
        synchronized (f23808y) {
            f23807x = null;
        }
    }

    /* renamed from: m */
    private static String m27889m(String str) {
        String m27570a = C6394b.m27570a(str, C6411g.m28012w(), C6411g.m28011v());
        if (!str.equals(m27570a)) {
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
        }
        return m27570a;
    }

    /* renamed from: m */
    public static void m27890m() {
        if (f23785ag) {
            return;
        }
        C6398f.m27602a(1, new RunnableC6397e(411), 1000L);
    }

    /* renamed from: n */
    public static String m27891n() {
        return m27811a(new Date());
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0051, code lost:
        if (r7.endsWith(r3) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        if (r7.indexOf(".log", r7.lastIndexOf(95)) != r7.lastIndexOf(".log")) goto L29;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean[] m27892n(String str) {
        boolean m28011v = C6411g.m28011v();
        boolean m28013x = C6411g.m28013x();
        if (m28011v || m28013x) {
            if (!str.endsWith(".tmp") && !str.contains(".ec")) {
                int lastIndexOf = str.lastIndexOf(File.separatorChar);
                if (lastIndexOf < 0) {
                    lastIndexOf = 0;
                }
                int i = 0;
                do {
                    lastIndexOf = str.indexOf(95, lastIndexOf);
                    if (lastIndexOf >= 0) {
                        i++;
                        lastIndexOf++;
                        continue;
                    }
                } while (lastIndexOf >= 0);
                if (i == 8) {
                    String m28012w = C6411g.m28012w();
                    if (!str.endsWith(".log")) {
                        if (!C6399g.m27621a(m28012w)) {
                        }
                    } else if (!C6399g.m27621a(m28012w)) {
                    }
                    m28011v = false;
                }
            }
            m28011v = false;
            m28013x = false;
        }
        return new boolean[]{m28011v, m28013x};
    }

    /* renamed from: o */
    public static void m27893o() {
        f23786b = System.currentTimeMillis();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:3|4|(3:6|(3:9|(1:11)(17:12|13|14|(13:48|49|18|(1:47)(1:21)|22|(1:24)|25|26|27|29|30|31|32)(1:16)|17|18|(0)|47|22|(0)|25|26|27|29|30|31|32)|7)|53)|54|(0)|25|26|27|29|30|31|32) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(3:6|(3:9|(1:11)(17:12|13|14|(13:48|49|18|(1:47)(1:21)|22|(1:24)|25|26|27|29|30|31|32)(1:16)|17|18|(0)|47|22|(0)|25|26|27|29|30|31|32)|7)|53)|26|27|29|30|31|32) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dd, code lost:
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e2, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27614a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d9, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ea, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27614a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ed, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e1, code lost:
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ae A[Catch: all -> 0x00ee, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0005, B:6:0x0033, B:7:0x0041, B:9:0x0047, B:11:0x0051, B:13:0x0056, B:49:0x0068, B:18:0x0078, B:22:0x0083, B:24:0x00ae, B:31:0x00d5, B:32:0x00e8, B:43:0x00ea, B:44:0x00ed, B:39:0x00e5, B:52:0x0072), top: B:3:0x0005, inners: #5 }] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m27894o(String str) {
        boolean z;
        boolean z2;
        int parseInt;
        synchronized (f23801r) {
            File file = new File(C6411g.m27972U() + "customlog");
            String m27608a = C6399g.m27608a(file, 1024, false);
            long currentTimeMillis = System.currentTimeMillis();
            StringBuffer stringBuffer = new StringBuffer();
            try {
                if (m27608a != null) {
                    stringBuffer.append(m27608a);
                    Matcher matcher = Pattern.compile("([^\\n\\r\\t\\s]+) (\\d+) (\\d+)").matcher(stringBuffer);
                    for (int i = 0; matcher.find(i); i = matcher.end()) {
                        if (str.equals(matcher.group(1))) {
                            long parseLong = Long.parseLong(matcher.group(2));
                            if (currentTimeMillis - parseLong < 86400000) {
                                try {
                                    parseInt = Integer.parseInt(matcher.group(3));
                                } catch (Exception e) {
                                    C6399g.m27616a(e);
                                }
                                int m27955D = C6411g.m27955D();
                                z2 = m27955D < 0 && parseInt >= m27955D;
                                stringBuffer.replace(matcher.start(), matcher.end(), String.format(Locale.US, "%s %d %d", str, Long.valueOf(parseLong), Integer.valueOf(parseInt + 1)));
                                z = true;
                                if (!z) {
                                    stringBuffer.append(String.format(Locale.US, "%s %d 1\n", str, Long.valueOf(currentTimeMillis)));
                                }
                                FileWriter fileWriter = null;
                                FileWriter fileWriter2 = new FileWriter(file);
                                String stringBuffer2 = stringBuffer.toString();
                                fileWriter2.write(stringBuffer2, 0, stringBuffer2.length());
                                C6399g.m27614a(fileWriter2);
                            } else {
                                parseLong = currentTimeMillis;
                            }
                            parseInt = 0;
                            int m27955D2 = C6411g.m27955D();
                            if (m27955D2 < 0) {
                            }
                            stringBuffer.replace(matcher.start(), matcher.end(), String.format(Locale.US, "%s %d %d", str, Long.valueOf(parseLong), Integer.valueOf(parseInt + 1)));
                            z = true;
                            if (!z) {
                            }
                            FileWriter fileWriter3 = null;
                            FileWriter fileWriter22 = new FileWriter(file);
                            String stringBuffer22 = stringBuffer.toString();
                            fileWriter22.write(stringBuffer22, 0, stringBuffer22.length());
                            C6399g.m27614a(fileWriter22);
                        }
                    }
                }
                FileWriter fileWriter222 = new FileWriter(file);
                String stringBuffer222 = stringBuffer.toString();
                fileWriter222.write(stringBuffer222, 0, stringBuffer222.length());
                C6399g.m27614a(fileWriter222);
            } catch (Throwable th) {
                th = th;
            }
            z = false;
            z2 = false;
            if (!z) {
            }
            FileWriter fileWriter32 = null;
        }
        return z2;
    }

    /* renamed from: p */
    public static void m27895p() {
        String str;
        Throwable th;
        if (!C6399g.m27621a(f23753B)) {
            return;
        }
        String str2 = null;
        try {
            File file = new File(C6411g.m27972U() + "unique");
            if (file.exists()) {
                str = C6399g.m27608a(file, 48, false);
                try {
                    if (str != null) {
                        try {
                            if (str.length() == 36) {
                                str2 = str.replaceAll("[^0-9a-zA-Z-]", "-");
                            }
                        } catch (Exception e) {
                            C6399g.m27616a(e);
                        }
                    }
                    str2 = str;
                } catch (Throwable th2) {
                    th = th2;
                    C6399g.m27616a(th);
                    str2 = str;
                    f23753B = str2;
                }
            }
            if (C6399g.m27621a(str2)) {
                C6402b.m27698G();
                str2 = UUID.randomUUID().toString();
                if (!C6399g.m27621a(str2)) {
                    C6399g.m27620a(file, str2.getBytes());
                }
            }
        } catch (Throwable th3) {
            str = str2;
            th = th3;
        }
        f23753B = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ae A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:7:0x0018, B:9:0x0023, B:10:0x002d, B:12:0x00ae, B:17:0x00d3, B:23:0x00ee, B:24:0x00de, B:37:0x00fa, B:40:0x0104, B:44:0x0033, B:46:0x003b, B:47:0x0044, B:49:0x004c, B:51:0x0054, B:53:0x005c, B:58:0x006a, B:60:0x0074, B:62:0x0081, B:64:0x008b, B:65:0x0096, B:67:0x00a0), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a0 A[Catch: all -> 0x0106, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:7:0x0018, B:9:0x0023, B:10:0x002d, B:12:0x00ae, B:17:0x00d3, B:23:0x00ee, B:24:0x00de, B:37:0x00fa, B:40:0x0104, B:44:0x0033, B:46:0x003b, B:47:0x0044, B:49:0x004c, B:51:0x0054, B:53:0x005c, B:58:0x006a, B:60:0x0074, B:62:0x0081, B:64:0x008b, B:65:0x0096, B:67:0x00a0), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ab  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m27896p(String str) {
        boolean z;
        boolean z2;
        int i;
        Integer num;
        synchronized (f23809z) {
            z = false;
            if (f23752A == null) {
                f23752A = m27898q(C6399g.m27609a(C6402b.m27750l(), "all:1", false));
            }
            if (f23752A.containsKey("all")) {
                num = f23752A.get("all");
            } else if (f23752A.containsKey(str)) {
                num = f23752A.get(str);
            } else {
                if (!LogType.JAVA_TYPE.equals(str) && !LogType.NATIVE_TYPE.equals(str) && !LogType.ANR_TYPE.equals(str) && !LogType.UNEXP_TYPE.equals(str)) {
                    z2 = false;
                    if (!z2 && f23752A.containsKey("crash")) {
                        num = f23752A.get("crash");
                    } else if (z2 && f23752A.containsKey("nocrash")) {
                        num = f23752A.get("nocrash");
                    } else if (!f23752A.containsKey("other")) {
                        num = f23752A.get("other");
                    } else {
                        i = 1;
                        if (i != 0) {
                            long j = i;
                            if (j < 0) {
                                long j2 = 30;
                                if (j == -2) {
                                    j2 = 7;
                                } else if (j == -3) {
                                    j2 = 15;
                                } else if (j == -4) {
                                    j2 = 60;
                                }
                                long m27543b = C6392a.m27543b();
                                long currentTimeMillis = m27543b == 0 ? -1L : (System.currentTimeMillis() - m27543b) / 86400000;
                                j = currentTimeMillis <= j2 ? 1L : currentTimeMillis - j2;
                            }
                            if (j != 1) {
                                if (j > 0) {
                                    if (System.currentTimeMillis() % j == 0) {
                                    }
                                }
                            }
                            z = true;
                        }
                    }
                }
                z2 = true;
                if (!z2) {
                }
                if (z2) {
                }
                if (!f23752A.containsKey("other")) {
                }
            }
            i = num.intValue();
            if (i != 0) {
            }
        }
        return z;
    }

    /* renamed from: q */
    public static String m27897q() {
        return f23753B;
    }

    /* renamed from: q */
    private static Map<String, Integer> m27898q(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("\\|", 30)) {
            String[] split = str2.split(":", 3);
            if (split.length == 2) {
                String trim = split[0].trim();
                if (!C6399g.m27621a(trim)) {
                    int i = 1;
                    try {
                        i = Integer.parseInt(split[1].trim(), 10);
                    } catch (Throwable th) {
                        C6399g.m27616a(th);
                    }
                    hashMap.put(trim, Integer.valueOf(i));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: r */
    public static void m27899r() {
        f23766O = false;
        if (!C6402b.m27693B()) {
            C6398f.m27602a(3, new RunnableC6397e(416), 11000L);
        }
        if (m27798V()) {
            return;
        }
        f23765N = 0;
        m27800X();
    }

    /* renamed from: r */
    private static void m27900r(String str) {
        if (!C6411g.m28006q()) {
            return;
        }
        try {
            m27835ab();
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        if (str == null || "".equals(str)) {
            return;
        }
        try {
            File file = new File(C6411g.m27974W());
            if (!file.exists()) {
                file.mkdirs();
            }
            C6393a.m27563a("crashsdk", "copy log to: " + file);
            C6399g.m27615a(new File(str), file);
        } catch (Throwable th2) {
            C6399g.m27616a(th2);
        }
    }

    /* renamed from: s */
    private static String m27901s(String str) {
        return String.format("$^%s^$", str);
    }

    /* renamed from: s */
    public static void m27902s() {
        f23771T = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new C6405e());
    }

    /* renamed from: t */
    public static void m27903t() {
        Thread.setDefaultUncaughtExceptionHandler(f23771T);
    }

    /* renamed from: u */
    public static boolean m27904u() {
        return f23787c.get() || m27834aa();
    }

    /* renamed from: v */
    public static Throwable m27905v() {
        return f23772U;
    }

    /* renamed from: w */
    public static int m27906w() {
        if (C6402b.m27700I() == 5) {
            return f23777Z;
        }
        return 100;
    }

    /* renamed from: x */
    public static void m27907x() {
        long m28004o = C6411g.m28004o();
        if (m28004o < 0) {
            return;
        }
        boolean z = C6402b.m27700I() == 5;
        C6398f.m27601a(0, new RunnableC6397e(401));
        if (!z) {
            return;
        }
        RunnableC6397e runnableC6397e = new RunnableC6397e(402);
        f23775X = runnableC6397e;
        C6398f.m27602a(0, runnableC6397e, m28004o);
    }

    /* renamed from: y */
    public static void m27908y() {
        if (!C6402b.f23719c || !C6392a.f23602c || C6398f.m27604b(f23779aa)) {
            return;
        }
        C6398f.m27602a(0, f23779aa, 1000L);
    }

    /* renamed from: z */
    public static boolean m27909z() {
        synchronized (f23776Y) {
            Runnable runnable = f23775X;
            if (runnable == null || f23774W) {
                return false;
            }
            C6398f.m27600a(runnable);
            f23775X = null;
            return true;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(1:367)|(3:399|400|(15:403|404|405|(1:372)|373|374|375|376|(1:378)|379|(1:383)|384|(1:387)|389|(2:391|392)(1:393)))|369|(1:372)|373|374|375|376|(0)|379|(2:381|383)|384|(1:387)|389|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:145|(3:177|178|(15:181|182|183|(1:150)|151|152|153|154|(1:156)|157|(1:161)|162|(1:165)|167|(2:169|170)(1:171)))|147|(1:150)|151|152|153|154|(0)|157|(2:159|161)|162|(1:165)|167|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:193|(3:225|226|(15:229|230|231|(1:198)|199|200|201|202|(1:204)|205|(1:209)|210|(1:213)|215|(2:217|218)(1:219)))|195|(1:198)|199|200|201|202|(0)|205|(2:207|209)|210|(1:213)|215|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(15:71|(3:103|104|(15:107|108|109|(1:76)|77|78|79|80|(1:82)|83|(1:87)|88|(1:91)|93|(2:95|96)(1:97)))|73|(1:76)|77|78|79|80|(0)|83|(2:85|87)|88|(1:91)|93|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:313|(1:317)|(3:349|350|(15:353|354|355|(1:322)|323|324|325|326|(1:328)|329|(1:333)|334|(1:337)|339|(2:341|342)(1:343)))|319|(1:322)|323|324|325|326|(0)|329|(2:331|333)|334|(1:337)|339|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:11|(5:14|15|16|(1:18)|12)|66|19|(3:52|53|(15:56|57|58|(1:24)|25|26|27|28|(1:30)|31|(1:35)|36|(1:39)|41|(2:43|44)(1:46)))|21|(1:24)|25|26|27|28|(0)|31|(2:33|35)|36|(1:39)|41|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:472|473|(1:477)|(3:508|509|(17:512|513|514|515|(1:482)|483|484|485|486|(0)|489|(2:491|493)|494|(1:497)|499|(0)|502))|479|(0)|483|484|485|486|(0)|489|(0)|494|(0)|499|(0)|502) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:416|417|(1:419)|421|(1:425)|(3:457|458|(16:461|462|463|464|(1:430)|431|432|433|434|(0)|437|(2:439|441)|442|(1:445)|447|(0)(0)))|427|(0)|431|432|433|434|(0)|437|(0)|442|(0)|447|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00fa, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00fb, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0280, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0281, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0248, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0249, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02fb, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x02fc, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x02c3, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x02c4, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0399, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x039a, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0361, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0362, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0414, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0415, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x03dc, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x03dd, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x05c2, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x05c3, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x058a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x058b, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b1, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b2, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0643, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0644, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x060b, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x060c, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0079, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x007a, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0132, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0133, code lost:
        com.p381uc.crashsdk.p382a.C6399g.m27616a(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f3 A[Catch: all -> 0x020a, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0528, blocks: (B:145:0x0221, B:191:0x0294, B:193:0x029a, B:307:0x0315, B:308:0x031a, B:310:0x031e, B:137:0x01f3, B:305:0x0206, B:143:0x020e), top: B:135:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0269 A[Catch: all -> 0x0280, TryCatch #21 {all -> 0x0280, blocks: (B:154:0x024d, B:157:0x0258, B:159:0x0269, B:161:0x026d, B:162:0x0270, B:165:0x0278), top: B:153:0x024d }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0276 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02e4 A[Catch: all -> 0x02fb, TryCatch #20 {all -> 0x02fb, blocks: (B:202:0x02c8, B:205:0x02d3, B:207:0x02e4, B:209:0x02e8, B:210:0x02eb, B:213:0x02f3), top: B:201:0x02c8 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0458 A[Catch: all -> 0x0526, TryCatch #45 {all -> 0x0526, blocks: (B:240:0x0428, B:243:0x043a, B:245:0x0440, B:247:0x0458, B:248:0x045b, B:250:0x0489, B:313:0x032c, B:249:0x0480), top: B:135:0x01f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04fa A[Catch: all -> 0x0511, TryCatch #41 {all -> 0x0511, blocks: (B:264:0x04de, B:267:0x04e9, B:269:0x04fa, B:271:0x04fe, B:272:0x0501, B:275:0x0509), top: B:263:0x04de }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0507 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:281:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0382 A[Catch: all -> 0x0399, TryCatch #44 {all -> 0x0399, blocks: (B:326:0x0366, B:329:0x0371, B:331:0x0382, B:333:0x0386, B:334:0x0389, B:337:0x0391), top: B:325:0x0366 }] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x038f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a A[Catch: all -> 0x00b1, TryCatch #10 {all -> 0x00b1, blocks: (B:28:0x007e, B:31:0x0089, B:33:0x009a, B:35:0x009e, B:36:0x00a1, B:39:0x00a9), top: B:27:0x007e }] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:343:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x03d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x03fd A[Catch: all -> 0x0414, TryCatch #42 {all -> 0x0414, blocks: (B:376:0x03e1, B:379:0x03ec, B:381:0x03fd, B:383:0x0401, B:384:0x0404, B:387:0x040c), top: B:375:0x03e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x040a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:393:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0581 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x05ab A[Catch: all -> 0x05c2, TryCatch #23 {all -> 0x05c2, blocks: (B:434:0x058f, B:437:0x059a, B:439:0x05ab, B:441:0x05af, B:442:0x05b2, B:445:0x05ba), top: B:433:0x058f }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x05b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:451:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0602 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x062c A[Catch: all -> 0x0643, TryCatch #25 {all -> 0x0643, blocks: (B:486:0x0610, B:489:0x061b, B:491:0x062c, B:493:0x0630, B:494:0x0633, B:497:0x063b), top: B:485:0x0610 }] */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0639 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011b A[Catch: all -> 0x0132, TryCatch #11 {all -> 0x0132, blocks: (B:80:0x00ff, B:83:0x010a, B:85:0x011b, B:87:0x011f, B:88:0x0122, B:91:0x012a), top: B:79:0x00ff }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo23379a(Thread thread, Throwable th, boolean z) {
        boolean z2;
        long j;
        boolean z3;
        boolean m27998i;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        Throwable th2;
        boolean z4;
        boolean m27998i2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2;
        boolean z5;
        String str;
        long nativeClientCreateConnection;
        boolean z6;
        boolean m27998i3;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3;
        boolean z7;
        boolean m27998i4;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler4;
        Throwable th3;
        boolean z8;
        boolean m27998i5;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler5;
        File file;
        boolean z9;
        boolean m27998i6;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler6;
        boolean z10;
        boolean m27998i7;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler7;
        boolean z11;
        boolean m27998i8;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler8;
        boolean z12;
        boolean m27998i9;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler9;
        boolean z13 = (f23785ag && C6402b.f23720d) || C6402b.m27703L();
        try {
            j = 4;
            if (!f23787c.getAndSet(true) || Process.myPid() <= 0) {
                f23772U = th;
                if (z13 || C6396d.m27593e()) {
                    C6393a.m27568d("DEBUG", "encryptLog: " + C6411g.m28013x() + ", zipCrashLog: " + C6411g.m28013x());
                    if (C6411g.f23832a != null) {
                        C6393a.m27568d("DEBUG", "the set zip log to false stack is:");
                        C6411g.f23832a.printStackTrace();
                    }
                    if (C6411g.f23833b != null) {
                        C6393a.m27568d("DEBUG", "the set encrypt to true stack is:");
                        C6411g.f23833b.printStackTrace();
                    }
                    C6393a.m27568d("DEBUG", "begin to generate java report");
                    m27790N();
                    try {
                        z5 = C6411g.m28009t();
                        try {
                            String m27996g = C6411g.m27996g();
                            if (m27996g == null || m27996g.equals("")) {
                                m27996g = m27886k(m27795S());
                            }
                            str = C6411g.m27973V() + m27996g;
                            z2 = false;
                        } catch (Throwable th4) {
                            th = th4;
                            C6393a.m27568d("DEBUG", "get java log name failed: " + th);
                            m27822a(th);
                            C6393a.m27568d("DEBUG", "original exception is: " + th);
                            m27822a(th);
                            str = null;
                            z2 = true;
                            try {
                                if (z13) {
                                }
                                boolean z14 = th instanceof OutOfMemoryError;
                                m27810a(th, str, nativeClientCreateConnection, z14);
                                C6393a.m27568d("DEBUG", "generate java report finished");
                                if (!C6402b.m27703L()) {
                                    String name = new File(str).getName();
                                    String m27974W = C6411g.m27974W();
                                    file = new File(m27974W);
                                    if (!file.exists()) {
                                    }
                                    String format = String.format(Locale.US, "%s%s.hprof", m27974W, name);
                                    C6393a.m27568d("DEBUG", "begin dump hprof: " + format);
                                    long currentTimeMillis = System.currentTimeMillis();
                                    Debug.dumpHprofData(format);
                                    C6393a.m27568d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                                }
                                if (nativeClientCreateConnection != 0) {
                                    JNIBridge.nativeClientCloseConnection(nativeClientCreateConnection);
                                }
                                if (z) {
                                }
                                z8 = false;
                                if (!z8) {
                                }
                                try {
                                    C6410f.m27944c(false);
                                } catch (Throwable th5) {
                                    C6399g.m27616a(th5);
                                }
                                try {
                                    m27998i5 = C6411g.m27998i();
                                    if (!C6396d.m27593e()) {
                                    }
                                    C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i5);
                                    if (m27998i5) {
                                    }
                                    if (C6402b.m27693B()) {
                                    }
                                } catch (Throwable th6) {
                                    C6399g.m27616a(th6);
                                }
                                f23773V = true;
                                if (Process.myPid() > 0) {
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        z5 = false;
                    }
                    try {
                        if (z13) {
                            C6411g.m27981a();
                            try {
                                if (C6402b.m27693B()) {
                                    C6410f.m27928a(3);
                                } else {
                                    C6410f.m27928a(4);
                                }
                            } catch (Throwable th8) {
                                C6399g.m27616a(th8);
                            }
                            new File(C6402b.m27731b()).createNewFile();
                            if (z5) {
                                C6393a.m27568d("DEBUG", "omit java crash");
                                if (z) {
                                    try {
                                    } catch (Throwable th9) {
                                        th = th9;
                                        z10 = false;
                                    }
                                    if (C6411g.m28007r() && !z13) {
                                        try {
                                            m27833a(true, false);
                                            z10 = true;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            z10 = true;
                                            C6399g.m27616a(th);
                                            if (!z10) {
                                            }
                                            C6410f.m27944c(false);
                                            m27998i7 = C6411g.m27998i();
                                            if (!C6396d.m27593e()) {
                                            }
                                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i7);
                                            if (m27998i7) {
                                            }
                                            if (C6402b.m27693B()) {
                                            }
                                            f23773V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        }
                                        if (!z10 && !z13) {
                                            m27847b(false);
                                        }
                                        C6410f.m27944c(false);
                                        m27998i7 = C6411g.m27998i();
                                        if (!C6396d.m27593e()) {
                                            m27998i7 = true;
                                        }
                                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i7);
                                        if (m27998i7 && (uncaughtExceptionHandler7 = f23771T) != null) {
                                            uncaughtExceptionHandler7.uncaughtException(thread, th);
                                        }
                                        if (C6402b.m27693B() && !z13) {
                                            C6402b.m27734b(C6399g.m27607a());
                                        }
                                        f23773V = true;
                                        if (Process.myPid() <= 0) {
                                            return;
                                        }
                                        Process.killProcess(Process.myPid());
                                        return;
                                    }
                                }
                                z10 = false;
                                if (!z10) {
                                    m27847b(false);
                                }
                                C6410f.m27944c(false);
                                m27998i7 = C6411g.m27998i();
                                if (!C6396d.m27593e()) {
                                }
                                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i7);
                                if (m27998i7) {
                                    uncaughtExceptionHandler7.uncaughtException(thread, th);
                                }
                                if (C6402b.m27693B()) {
                                    C6402b.m27734b(C6399g.m27607a());
                                }
                                f23773V = true;
                                if (Process.myPid() <= 0) {
                                }
                            } else if (!m27861d(LogType.JAVA_TYPE)) {
                                C6393a.m27568d("DEBUG", "java log sample miss");
                                if (z) {
                                    try {
                                    } catch (Throwable th11) {
                                        th = th11;
                                        z9 = false;
                                    }
                                    if (C6411g.m28007r() && !z13) {
                                        try {
                                            m27833a(true, false);
                                            z9 = true;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            z9 = true;
                                            C6399g.m27616a(th);
                                            if (!z9) {
                                            }
                                            C6410f.m27944c(false);
                                            m27998i6 = C6411g.m27998i();
                                            if (!C6396d.m27593e()) {
                                            }
                                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i6);
                                            if (m27998i6) {
                                            }
                                            if (C6402b.m27693B()) {
                                            }
                                            f23773V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        }
                                        if (!z9 && !z13) {
                                            m27847b(false);
                                        }
                                        C6410f.m27944c(false);
                                        m27998i6 = C6411g.m27998i();
                                        if (!C6396d.m27593e()) {
                                            m27998i6 = true;
                                        }
                                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i6);
                                        if (m27998i6 && (uncaughtExceptionHandler6 = f23771T) != null) {
                                            uncaughtExceptionHandler6.uncaughtException(thread, th);
                                        }
                                        if (C6402b.m27693B() && !z13) {
                                            C6402b.m27734b(C6399g.m27607a());
                                        }
                                        f23773V = true;
                                        if (Process.myPid() <= 0) {
                                            return;
                                        }
                                        Process.killProcess(Process.myPid());
                                        return;
                                    }
                                }
                                z9 = false;
                                if (!z9) {
                                    m27847b(false);
                                }
                                C6410f.m27944c(false);
                                m27998i6 = C6411g.m27998i();
                                if (!C6396d.m27593e()) {
                                }
                                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i6);
                                if (m27998i6) {
                                    uncaughtExceptionHandler6.uncaughtException(thread, th);
                                }
                                if (C6402b.m27693B()) {
                                    C6402b.m27734b(C6399g.m27607a());
                                }
                                f23773V = true;
                                if (Process.myPid() <= 0) {
                                }
                            } else {
                                nativeClientCreateConnection = 0;
                            }
                        } else {
                            if (z5) {
                                str = "omit";
                                C6393a.m27568d("DEBUG", "omit java crash");
                            }
                            nativeClientCreateConnection = C6402b.f23720d ? JNIBridge.nativeClientCreateConnection(str, LogType.JAVA_TYPE, null, 0) : 0L;
                            int i = (nativeClientCreateConnection > 0L ? 1 : (nativeClientCreateConnection == 0L ? 0 : -1));
                            if (i == 0) {
                                C6393a.m27568d("DEBUG", "skip java crash:");
                                m27822a(th);
                                if (i != 0 && C6402b.f23720d) {
                                    JNIBridge.nativeClientCloseConnection(nativeClientCreateConnection);
                                }
                                if (z) {
                                    try {
                                    } catch (Throwable th13) {
                                        th = th13;
                                        z7 = false;
                                    }
                                    if (C6411g.m28007r() && !z13) {
                                        try {
                                            m27833a(true, false);
                                            z7 = true;
                                        } catch (Throwable th14) {
                                            th = th14;
                                            z7 = true;
                                            C6399g.m27616a(th);
                                            if (!z7) {
                                            }
                                            C6410f.m27944c(false);
                                            m27998i4 = C6411g.m27998i();
                                            if (!C6396d.m27593e()) {
                                            }
                                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i4);
                                            if (m27998i4) {
                                            }
                                            if (C6402b.m27693B()) {
                                            }
                                            f23773V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        }
                                        if (!z7 && !z13) {
                                            m27847b(false);
                                        }
                                        C6410f.m27944c(false);
                                        m27998i4 = C6411g.m27998i();
                                        if (!C6396d.m27593e()) {
                                            m27998i4 = true;
                                        }
                                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i4);
                                        if (m27998i4 && (uncaughtExceptionHandler4 = f23771T) != null) {
                                            uncaughtExceptionHandler4.uncaughtException(thread, th);
                                        }
                                        if (C6402b.m27693B() && !z13) {
                                            C6402b.m27734b(C6399g.m27607a());
                                        }
                                        f23773V = true;
                                        if (Process.myPid() <= 0) {
                                            return;
                                        }
                                        Process.killProcess(Process.myPid());
                                        return;
                                    }
                                }
                                z7 = false;
                                if (!z7) {
                                    m27847b(false);
                                }
                                C6410f.m27944c(false);
                                m27998i4 = C6411g.m27998i();
                                if (!C6396d.m27593e()) {
                                }
                                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i4);
                                if (m27998i4) {
                                    uncaughtExceptionHandler4.uncaughtException(thread, th);
                                }
                                if (C6402b.m27693B()) {
                                    C6402b.m27734b(C6399g.m27607a());
                                }
                                f23773V = true;
                                if (Process.myPid() <= 0) {
                                }
                            } else if (z5) {
                                if (i != 0 && C6402b.f23720d) {
                                    JNIBridge.nativeClientCloseConnection(nativeClientCreateConnection);
                                }
                                if (z) {
                                    try {
                                    } catch (Throwable th15) {
                                        th = th15;
                                        z6 = false;
                                    }
                                    if (C6411g.m28007r() && !z13) {
                                        try {
                                            m27833a(true, false);
                                            z6 = true;
                                        } catch (Throwable th16) {
                                            th = th16;
                                            z6 = true;
                                            C6399g.m27616a(th);
                                            if (!z6) {
                                            }
                                            C6410f.m27944c(false);
                                            m27998i3 = C6411g.m27998i();
                                            if (!C6396d.m27593e()) {
                                            }
                                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i3);
                                            if (m27998i3) {
                                            }
                                            if (C6402b.m27693B()) {
                                            }
                                            f23773V = true;
                                            if (Process.myPid() <= 0) {
                                            }
                                        }
                                        if (!z6 && !z13) {
                                            m27847b(false);
                                        }
                                        C6410f.m27944c(false);
                                        m27998i3 = C6411g.m27998i();
                                        if (!C6396d.m27593e()) {
                                            m27998i3 = true;
                                        }
                                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i3);
                                        if (m27998i3 && (uncaughtExceptionHandler3 = f23771T) != null) {
                                            uncaughtExceptionHandler3.uncaughtException(thread, th);
                                        }
                                        if (C6402b.m27693B() && !z13) {
                                            C6402b.m27734b(C6399g.m27607a());
                                        }
                                        f23773V = true;
                                        if (Process.myPid() <= 0) {
                                            return;
                                        }
                                        Process.killProcess(Process.myPid());
                                        return;
                                    }
                                }
                                z6 = false;
                                if (!z6) {
                                    m27847b(false);
                                }
                                C6410f.m27944c(false);
                                m27998i3 = C6411g.m27998i();
                                if (!C6396d.m27593e()) {
                                }
                                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i3);
                                if (m27998i3) {
                                    uncaughtExceptionHandler3.uncaughtException(thread, th);
                                }
                                if (C6402b.m27693B()) {
                                    C6402b.m27734b(C6399g.m27607a());
                                }
                                f23773V = true;
                                if (Process.myPid() <= 0) {
                                }
                            }
                        }
                        boolean z142 = th instanceof OutOfMemoryError;
                        m27810a(th, str, nativeClientCreateConnection, z142);
                        C6393a.m27568d("DEBUG", "generate java report finished");
                        if (!C6402b.m27703L() && z142 && C6411g.m27999j()) {
                            String name2 = new File(str).getName();
                            String m27974W2 = C6411g.m27974W();
                            file = new File(m27974W2);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String format2 = String.format(Locale.US, "%s%s.hprof", m27974W2, name2);
                            C6393a.m27568d("DEBUG", "begin dump hprof: " + format2);
                            long currentTimeMillis2 = System.currentTimeMillis();
                            Debug.dumpHprofData(format2);
                            C6393a.m27568d("DEBUG", "end dump hprof, use " + (System.currentTimeMillis() - currentTimeMillis2) + " ms");
                        }
                        if (nativeClientCreateConnection != 0 && C6402b.f23720d) {
                            JNIBridge.nativeClientCloseConnection(nativeClientCreateConnection);
                        }
                        if (z) {
                            try {
                            } catch (Throwable th17) {
                                th3 = th17;
                                z8 = false;
                            }
                            if (C6411g.m28007r() && !z13) {
                                try {
                                    m27833a(true, false);
                                    z8 = true;
                                } catch (Throwable th18) {
                                    th3 = th18;
                                    z8 = true;
                                    C6399g.m27616a(th3);
                                    if (!z8) {
                                    }
                                    C6410f.m27944c(false);
                                    m27998i5 = C6411g.m27998i();
                                    if (!C6396d.m27593e()) {
                                    }
                                    C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i5);
                                    if (m27998i5) {
                                    }
                                    if (C6402b.m27693B()) {
                                    }
                                    f23773V = true;
                                    if (Process.myPid() > 0) {
                                    }
                                }
                                if (!z8 && !z13) {
                                    m27847b(false);
                                }
                                C6410f.m27944c(false);
                                m27998i5 = C6411g.m27998i();
                                if (!C6396d.m27593e()) {
                                    m27998i5 = true;
                                }
                                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i5);
                                if (m27998i5 && (uncaughtExceptionHandler5 = f23771T) != null) {
                                    uncaughtExceptionHandler5.uncaughtException(thread, th);
                                }
                                if (C6402b.m27693B() && !z13) {
                                    C6402b.m27734b(C6399g.m27607a());
                                }
                                f23773V = true;
                                if (Process.myPid() > 0) {
                                    return;
                                }
                                Process.killProcess(Process.myPid());
                                return;
                            }
                        }
                        z8 = false;
                        if (!z8) {
                            m27847b(false);
                        }
                        C6410f.m27944c(false);
                        m27998i5 = C6411g.m27998i();
                        if (!C6396d.m27593e()) {
                        }
                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i5);
                        if (m27998i5) {
                            uncaughtExceptionHandler5.uncaughtException(thread, th);
                        }
                        if (C6402b.m27693B()) {
                            C6402b.m27734b(C6399g.m27607a());
                        }
                        f23773V = true;
                        if (Process.myPid() > 0) {
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        try {
                            C6393a.m27568d("DEBUG", "exception occurs while java log: " + th);
                            m27822a(th);
                            if (!z2) {
                                C6393a.m27568d("DEBUG", "original exception is: " + th);
                                m27822a(th);
                            }
                            if (j != 0 && C6402b.f23720d) {
                                JNIBridge.nativeClientCloseConnection(j);
                            }
                            if (z) {
                                try {
                                } catch (Throwable th20) {
                                    th2 = th20;
                                    z4 = false;
                                }
                                if (C6411g.m28007r() && !z13) {
                                    try {
                                        m27833a(true, false);
                                        z4 = true;
                                    } catch (Throwable th21) {
                                        th2 = th21;
                                        z4 = true;
                                        C6399g.m27616a(th2);
                                        if (!z4 && !z13) {
                                            m27847b(false);
                                        }
                                        C6410f.m27944c(false);
                                        m27998i2 = C6411g.m27998i();
                                        if (!C6396d.m27593e()) {
                                            m27998i2 = true;
                                        }
                                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i2);
                                        if (m27998i2 && (uncaughtExceptionHandler2 = f23771T) != null) {
                                            uncaughtExceptionHandler2.uncaughtException(thread, th);
                                        }
                                        if (C6402b.m27693B() && !z13) {
                                            C6402b.m27734b(C6399g.m27607a());
                                        }
                                        f23773V = true;
                                        if (Process.myPid() <= 0) {
                                            return;
                                        }
                                        Process.killProcess(Process.myPid());
                                        return;
                                    }
                                    if (!z4) {
                                        m27847b(false);
                                    }
                                    C6410f.m27944c(false);
                                    m27998i2 = C6411g.m27998i();
                                    if (!C6396d.m27593e()) {
                                    }
                                    C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i2);
                                    if (m27998i2) {
                                        uncaughtExceptionHandler2.uncaughtException(thread, th);
                                    }
                                    if (C6402b.m27693B()) {
                                        C6402b.m27734b(C6399g.m27607a());
                                    }
                                    f23773V = true;
                                    if (Process.myPid() <= 0) {
                                    }
                                }
                            }
                            z4 = false;
                            if (!z4) {
                            }
                            C6410f.m27944c(false);
                            m27998i2 = C6411g.m27998i();
                            if (!C6396d.m27593e()) {
                            }
                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i2);
                            if (m27998i2) {
                            }
                            if (C6402b.m27693B()) {
                            }
                            f23773V = true;
                            if (Process.myPid() <= 0) {
                            }
                        } catch (Throwable th22) {
                            if (j != 0 && C6402b.f23720d) {
                                JNIBridge.nativeClientCloseConnection(j);
                            }
                            if (z) {
                                try {
                                } catch (Throwable th23) {
                                    th = th23;
                                    z3 = false;
                                }
                                if (C6411g.m28007r() && !z13) {
                                    try {
                                        m27833a(true, false);
                                        z3 = true;
                                    } catch (Throwable th24) {
                                        th = th24;
                                        z3 = true;
                                        C6399g.m27616a(th);
                                        if (!z3 && !z13) {
                                            m27847b(false);
                                        }
                                        C6410f.m27944c(false);
                                        m27998i = C6411g.m27998i();
                                        if (!C6396d.m27593e()) {
                                            m27998i = true;
                                        }
                                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i);
                                        if (m27998i && (uncaughtExceptionHandler = f23771T) != null) {
                                            uncaughtExceptionHandler.uncaughtException(thread, th);
                                        }
                                        if (C6402b.m27693B() && !z13) {
                                            C6402b.m27734b(C6399g.m27607a());
                                        }
                                        f23773V = true;
                                        if (Process.myPid() > 0) {
                                            Process.killProcess(Process.myPid());
                                        }
                                        throw th22;
                                    }
                                    if (!z3) {
                                        m27847b(false);
                                    }
                                    C6410f.m27944c(false);
                                    m27998i = C6411g.m27998i();
                                    if (!C6396d.m27593e()) {
                                    }
                                    C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i);
                                    if (m27998i) {
                                        uncaughtExceptionHandler.uncaughtException(thread, th);
                                    }
                                    if (C6402b.m27693B()) {
                                        C6402b.m27734b(C6399g.m27607a());
                                    }
                                    f23773V = true;
                                    if (Process.myPid() > 0) {
                                    }
                                    throw th22;
                                }
                            }
                            z3 = false;
                            if (!z3) {
                            }
                            C6410f.m27944c(false);
                            m27998i = C6411g.m27998i();
                            if (!C6396d.m27593e()) {
                            }
                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i);
                            if (m27998i) {
                            }
                            if (C6402b.m27693B()) {
                            }
                            f23773V = true;
                            if (Process.myPid() > 0) {
                            }
                            throw th22;
                        }
                    }
                } else {
                    C6393a.m27567c("DEBUG", C6396d.m27590b());
                    if (z) {
                        try {
                        } catch (Throwable th25) {
                            th = th25;
                            z11 = false;
                        }
                        if (C6411g.m28007r() && !z13) {
                            try {
                                m27833a(true, false);
                                z11 = true;
                            } catch (Throwable th26) {
                                th = th26;
                                z11 = true;
                                C6399g.m27616a(th);
                                if (!z11) {
                                }
                                C6410f.m27944c(false);
                                m27998i8 = C6411g.m27998i();
                                if (!C6396d.m27593e()) {
                                }
                                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i8);
                                if (m27998i8) {
                                }
                                if (C6402b.m27693B()) {
                                }
                                f23773V = true;
                                if (Process.myPid() <= 0) {
                                }
                            }
                            if (!z11 && !z13) {
                                m27847b(false);
                            }
                            C6410f.m27944c(false);
                            m27998i8 = C6411g.m27998i();
                            if (!C6396d.m27593e()) {
                                m27998i8 = true;
                            }
                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i8);
                            if (m27998i8 && (uncaughtExceptionHandler8 = f23771T) != null) {
                                uncaughtExceptionHandler8.uncaughtException(thread, th);
                            }
                            if (C6402b.m27693B() && !z13) {
                                C6402b.m27734b(C6399g.m27607a());
                            }
                            f23773V = true;
                            if (Process.myPid() <= 0) {
                                return;
                            }
                            Process.killProcess(Process.myPid());
                            return;
                        }
                    }
                    z11 = false;
                    if (!z11) {
                        m27847b(false);
                    }
                    C6410f.m27944c(false);
                    m27998i8 = C6411g.m27998i();
                    if (!C6396d.m27593e()) {
                    }
                    C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i8);
                    if (m27998i8) {
                        uncaughtExceptionHandler8.uncaughtException(thread, th);
                    }
                    if (C6402b.m27693B()) {
                        C6402b.m27734b(C6399g.m27607a());
                    }
                    f23773V = true;
                    if (Process.myPid() <= 0) {
                    }
                }
            } else {
                C6393a.m27568d("DEBUG", "another thread is generating java report!");
                C6393a.m27568d("DEBUG", "current thread exception is:");
                m27822a(th);
                int i2 = 0;
                while (!f23773V) {
                    Thread.sleep(1000L);
                    i2++;
                    if (i2 >= 4) {
                        break;
                    }
                }
                Process.killProcess(Process.myPid());
                if (z) {
                    try {
                    } catch (Throwable th27) {
                        th = th27;
                        z12 = false;
                    }
                    if (C6411g.m28007r() && !z13) {
                        try {
                            m27833a(true, false);
                            z12 = true;
                        } catch (Throwable th28) {
                            th = th28;
                            z12 = true;
                            C6399g.m27616a(th);
                            if (!z12) {
                            }
                            C6410f.m27944c(false);
                            m27998i9 = C6411g.m27998i();
                            if (!C6396d.m27593e()) {
                            }
                            C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i9);
                            if (m27998i9) {
                            }
                            if (C6402b.m27693B()) {
                            }
                            f23773V = true;
                            if (Process.myPid() <= 0) {
                            }
                        }
                        if (!z12 && !z13) {
                            m27847b(false);
                        }
                        C6410f.m27944c(false);
                        m27998i9 = C6411g.m27998i();
                        if (!C6396d.m27593e()) {
                            m27998i9 = true;
                        }
                        C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i9);
                        if (m27998i9 && (uncaughtExceptionHandler9 = f23771T) != null) {
                            uncaughtExceptionHandler9.uncaughtException(thread, th);
                        }
                        if (C6402b.m27693B() && !z13) {
                            C6402b.m27734b(C6399g.m27607a());
                        }
                        f23773V = true;
                        if (Process.myPid() <= 0) {
                            return;
                        }
                        Process.killProcess(Process.myPid());
                        return;
                    }
                }
                z12 = false;
                if (!z12) {
                    m27847b(false);
                }
                C6410f.m27944c(false);
                m27998i9 = C6411g.m27998i();
                if (!C6396d.m27593e()) {
                }
                C6393a.m27563a("crashsdk", "Call java default handler: " + m27998i9);
                if (m27998i9) {
                    uncaughtExceptionHandler9.uncaughtException(thread, th);
                }
                if (C6402b.m27693B()) {
                    C6402b.m27734b(C6399g.m27607a());
                }
                f23773V = true;
                if (Process.myPid() <= 0) {
                }
            }
        } catch (Throwable th29) {
            th = th29;
            z2 = false;
            j = 0;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        mo23379a(thread, th, false);
    }
}
