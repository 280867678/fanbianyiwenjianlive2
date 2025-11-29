package com.duoduo.util.v0;

import android.os.Environment;
import com.duoduo.dj.App;
import com.duoduo.util.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: AppLog.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f5018a = false;

    /* renamed from: b  reason: collision with root package name */
    private static com.duoduo.util.v0.b f5019b = null;

    /* renamed from: c  reason: collision with root package name */
    private static final String f5020c = "djdd_log.txt";

    /* renamed from: d  reason: collision with root package name */
    private static final String f5021d = "AppLog";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppLog.java */
    /* renamed from: com.duoduo.util.v0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0114a {
        /* renamed from: ًًًٌٌٍٍَُُِِِِّّْْٕٟٕٕٜٕٟٜٟٖٔٝٗٛٛ٘ٗ٘ٞٚٛٚ  reason: not valid java name and contains not printable characters */
        private static int m4115(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1179074949);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍَُُِِّْْْْٖٟٜٖٕٙٛ٘ٞٛٝٝٙٛٔٔٗ٘ٔٔٛٓٝٞٓ  reason: not valid java name and contains not printable characters */
        private static String m4116(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9871));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53415));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48859));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppLog.java */
    /* loaded from: classes.dex */
    public static final class b extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private static final long f5022a = 1;

        private b() {
        }

        /* renamed from: ًًًٌٍََُُُِِّّّْْٟٟٜٜٕٜٟٓٔٗٛٛٛٚٚٙٗٓٓٛٓٝ٘  reason: not valid java name and contains not printable characters */
        private static int m4117(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 293410214;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍٍٍٍَُِِِّْْٖٕٕٕٕٟ٘ٞٗٛٛٝٗ٘ٚ٘ٝٞٛٝٝٚٞ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m4118(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23519));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 30278));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31649));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* synthetic */ b(C0114a aVar) {
            this();
        }
    }

    public static synchronized void a(boolean z) {
        synchronized (a.class) {
            f5018a = z;
            if (z && f5019b == null) {
                f5019b = com.duoduo.util.v0.b.a(i.a(0) + File.separator + m4114("\ued52춇墁ﾛ\ued69춁墊ﾘ\ued18춙墝ﾋ").intern());
            }
        }
    }

    public static com.duoduo.util.v0.b b() {
        return f5019b;
    }

    public static boolean c() {
        return f5018a;
    }

    public static void d(String str, String str2) {
        if (f5018a) {
            f5019b.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f5018a) {
            f5019b.e(str, str2);
        }
    }

    /* renamed from: ًًٌٌٍٍٍٍََُُِِِِِّّّٕٖٟٜٟٟٕٕٙ٘٘ٔٚٗٚٝٛٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4113(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1504191792;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٍٍََُِْٖٕٕٕٜٕٟٕٟٞٞٔٛٞٝٝ٘ٓٝٙٓٝٝٛٛٓٞ  reason: not valid java name and contains not printable characters */
    private static String m4114(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60726));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52717));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22757));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static synchronized void b(boolean z) {
        synchronized (a.class) {
            if (f5019b == null) {
                f5019b = com.duoduo.util.v0.b.a(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + m4114("\ued52춇墁ﾛ\ued69춁墊ﾘ\ued18춙墝ﾋ").intern());
            }
            if (z) {
                f5019b.c();
            } else {
                f5019b.b();
            }
        }
    }

    public static void c(String str, String str2) {
        if (f5018a) {
            f5019b.c(str, str2);
        }
    }

    public static void d() {
        if (Thread.currentThread().getId() != App.g()) {
            b(m4114("\ued73춿墷ﾰ\ued64").intern(), m4114("닳喖\u0fcd뇄鎉럦ᛈ珼頞").intern());
        }
    }

    public static void e() {
        if (Thread.currentThread().getId() == App.g()) {
            b(m4114("\ued73춿墷ﾰ\ued64").intern(), m4114("钷ꚏ\u0fcd뇄鎉럦ᛈ珼頞").intern());
        }
    }

    public static void a(String str, String str2) {
        if (f5018a) {
            f5019b.a(str, str2);
        }
    }

    public static void a(String str, Throwable th) {
        if (f5018a) {
            f5019b.b(str, th);
        }
    }

    public static void b(String str, String str2) {
        if (f5018a) {
            f5019b.b(str, str2);
        }
    }

    public static void a(Exception exc) {
        if (f5018a) {
            f5019b.b(m4114("\ued7b추墠ﾇ\ued55춈墕ﾋ\ued5f춂墋").intern(), exc);
        }
    }

    public static void a(Class<?> cls, Object obj) {
        if (!cls.isInstance(obj)) {
            b(m4114("\ued73춿墷ﾰ\ued64").intern(), obj.toString() + m4114("닳喖㻊").intern() + cls.toString() + m4114("鮲隽⒞").intern());
        }
    }

    public static String a(Throwable th) {
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        } catch (Throwable unused) {
            return m4114("\ued78춂壅ﾲ\ued53춀墊ﾍ\ued4f췁壅ﾋ\ued5e춟墊ﾈ\ued57춏墉ﾚ\ued04춾墑ﾍ\ued5f춃墂\uffdf\ued50춌墌ﾓ\ued53춉").intern();
        }
    }

    public static String a() {
        try {
            throw new b(null);
        } catch (Exception e2) {
            return a((Throwable) e2);
        }
    }

    public static void a(String str) {
        a(str, a());
    }

    public static void a(boolean z, String str) {
        if (!z && str != null) {
            b(m4114("\ued77춝墕ﾳ\ued59춊").intern(), str);
        }
    }
}
