package external.org.apache.commons.lang3;

import java.io.PrintStream;

/* loaded from: classes2.dex */
public class SystemUtils {

    /* renamed from: L */
    public static final String f35231L;

    /* renamed from: M */
    public static final String f35232M;

    /* renamed from: N */
    public static final String f35233N;

    /* renamed from: O */
    public static final String f35234O;

    /* renamed from: P */
    public static final String f35235P;

    /* renamed from: Q */
    public static final String f35236Q;

    /* renamed from: R */
    public static final boolean f35237R;

    /* renamed from: S */
    public static final boolean f35238S;

    /* renamed from: T */
    public static final boolean f35239T;

    /* renamed from: U */
    public static final boolean f35240U;

    /* renamed from: V */
    public static final boolean f35241V;

    /* renamed from: W */
    public static final boolean f35242W;

    /* renamed from: X */
    public static final boolean f35243X;

    /* renamed from: Y */
    public static final boolean f35244Y;

    /* renamed from: Z */
    public static final boolean f35245Z;

    /* renamed from: aa */
    public static final boolean f35247aa;

    /* renamed from: ba */
    public static final boolean f35249ba;

    /* renamed from: ca */
    public static final boolean f35251ca;

    /* renamed from: da */
    public static final boolean f35253da;

    /* renamed from: ea */
    public static final boolean f35255ea;

    /* renamed from: fa */
    public static final boolean f35257fa;

    /* renamed from: ga */
    public static final boolean f35259ga;

    /* renamed from: ha */
    public static final boolean f35261ha;

    /* renamed from: ia */
    public static final boolean f35263ia;

    /* renamed from: ja */
    public static final boolean f35265ja;

    /* renamed from: ka */
    public static final boolean f35267ka;

    /* renamed from: la */
    public static final boolean f35269la;

    /* renamed from: ma */
    public static final boolean f35271ma;

    /* renamed from: na */
    public static final boolean f35273na;

    /* renamed from: oa */
    public static final boolean f35275oa;

    /* renamed from: pa */
    public static final boolean f35277pa;

    /* renamed from: qa */
    public static final boolean f35279qa;

    /* renamed from: ra */
    public static final boolean f35281ra;

    /* renamed from: sa */
    public static final boolean f35283sa;

    /* renamed from: ta */
    public static final boolean f35285ta;

    /* renamed from: ua */
    public static final boolean f35287ua;

    /* renamed from: va */
    public static final boolean f35289va;

    /* renamed from: a */
    public static final String f35246a = m6040c("awt.toolkit");

    /* renamed from: b */
    public static final String f35248b = m6040c("file.encoding");

    /* renamed from: c */
    public static final String f35250c = m6040c("file.separator");

    /* renamed from: d */
    public static final String f35252d = m6040c("java.awt.fonts");

    /* renamed from: e */
    public static final String f35254e = m6040c("java.awt.graphicsenv");

    /* renamed from: f */
    public static final String f35256f = m6040c("java.awt.headless");

    /* renamed from: g */
    public static final String f35258g = m6040c("java.awt.printerjob");

    /* renamed from: h */
    public static final String f35260h = m6040c("java.class.path");

    /* renamed from: i */
    public static final String f35262i = m6040c("java.class.version");

    /* renamed from: j */
    public static final String f35264j = m6040c("java.compiler");

    /* renamed from: k */
    public static final String f35266k = m6040c("java.endorsed.dirs");

    /* renamed from: l */
    public static final String f35268l = m6040c("java.ext.dirs");

    /* renamed from: m */
    public static final String f35270m = m6040c("java.home");

    /* renamed from: n */
    public static final String f35272n = m6040c("java.io.tmpdir");

    /* renamed from: o */
    public static final String f35274o = m6040c("java.library.path");

    /* renamed from: p */
    public static final String f35276p = m6040c("java.runtime.name");

    /* renamed from: q */
    public static final String f35278q = m6040c("java.runtime.version");

    /* renamed from: r */
    public static final String f35280r = m6040c("java.specification.name");

    /* renamed from: s */
    public static final String f35282s = m6040c("java.specification.vendor");

    /* renamed from: t */
    public static final String f35284t = m6040c("java.specification.version");

    /* renamed from: u */
    public static final JavaVersion f35286u = JavaVersion.m6051a(f35284t);

    /* renamed from: v */
    public static final String f35288v = m6040c("java.util.prefs.PreferencesFactory");

    /* renamed from: w */
    public static final String f35290w = m6040c("java.vendor");

    /* renamed from: x */
    public static final String f35291x = m6040c("java.vendor.url");

    /* renamed from: y */
    public static final String f35292y = m6040c("java.version");

    /* renamed from: z */
    public static final String f35293z = m6040c("java.vm.info");

    /* renamed from: A */
    public static final String f35220A = m6040c("java.vm.name");

    /* renamed from: B */
    public static final String f35221B = m6040c("java.vm.specification.name");

    /* renamed from: C */
    public static final String f35222C = m6040c("java.vm.specification.vendor");

    /* renamed from: D */
    public static final String f35223D = m6040c("java.vm.specification.version");

    /* renamed from: E */
    public static final String f35224E = m6040c("java.vm.vendor");

    /* renamed from: F */
    public static final String f35225F = m6040c("java.vm.version");

    /* renamed from: G */
    public static final String f35226G = m6040c("line.separator");

    /* renamed from: H */
    public static final String f35227H = m6040c("os.arch");

    /* renamed from: I */
    public static final String f35228I = m6040c("os.name");

    /* renamed from: J */
    public static final String f35229J = m6040c("os.version");

    /* renamed from: K */
    public static final String f35230K = m6040c("path.separator");

    static {
        String str = "user.country";
        if (m6040c(str) == null) {
            str = "user.region";
        }
        f35231L = m6040c(str);
        f35232M = m6040c("user.dir");
        f35233N = m6040c("user.home");
        f35234O = m6040c("user.language");
        f35235P = m6040c("user.name");
        f35236Q = m6040c("user.timezone");
        f35237R = m6045a("1.1");
        f35238S = m6045a("1.2");
        f35239T = m6045a("1.3");
        f35240U = m6045a("1.4");
        f35241V = m6045a("1.5");
        f35242W = m6045a("1.6");
        f35243X = m6045a("1.7");
        f35244Y = m6042b("AIX");
        f35245Z = m6042b("HP-UX");
        f35247aa = m6042b("Irix");
        boolean z = false;
        f35249ba = m6042b("Linux") || m6042b("LINUX");
        f35251ca = m6042b("Mac");
        f35253da = m6042b("Mac OS X");
        f35255ea = m6042b("FreeBSD");
        f35257fa = m6042b("OpenBSD");
        f35259ga = m6042b("NetBSD");
        f35261ha = m6042b("OS/2");
        f35263ia = m6042b("Solaris");
        f35265ja = m6042b("SunOS");
        if (f35244Y || f35245Z || f35247aa || f35249ba || f35253da || f35263ia || f35265ja || f35255ea || f35257fa || f35259ga) {
            z = true;
        }
        f35267ka = z;
        f35269la = m6042b("Windows");
        f35271ma = m6044a("Windows", "5.0");
        f35273na = m6044a("Windows", "5.2");
        f35275oa = m6044a("Windows Server 2008", "6.1");
        f35277pa = m6044a("Windows 9", "4.0");
        f35279qa = m6044a("Windows 9", "4.1");
        f35281ra = m6044a("Windows", "4.9");
        f35283sa = m6042b("Windows NT");
        f35285ta = m6044a("Windows", "5.1");
        f35287ua = m6044a("Windows", "6.0");
        f35289va = m6044a("Windows", "6.1");
    }

    /* renamed from: a */
    public static boolean m6045a(String str) {
        return m6041b(f35284t, str);
    }

    /* renamed from: b */
    public static boolean m6042b(String str) {
        return m6039c(f35228I, str);
    }

    /* renamed from: c */
    public static String m6040c(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            PrintStream printStream = System.err;
            printStream.println("Caught a SecurityException reading the system property '" + str + "'; the SystemUtils property value will default to null.");
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m6044a(String str, String str2) {
        return m6043a(f35228I, f35229J, str, str2);
    }

    /* renamed from: b */
    public static boolean m6041b(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.startsWith(str2);
    }

    /* renamed from: a */
    public static boolean m6046a(JavaVersion javaVersion) {
        return f35286u.m6052a(javaVersion);
    }

    /* renamed from: c */
    public static boolean m6039c(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str.startsWith(str2);
    }

    /* renamed from: a */
    public static boolean m6043a(String str, String str2, String str3, String str4) {
        return str != null && str2 != null && str.startsWith(str3) && str2.startsWith(str4);
    }
}
