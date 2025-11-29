package org.eclipse.jetty.util.p574c;

import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.Bugly;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintStream;
import java.security.AccessControlException;
import java.util.Properties;
import kotlin.text.C19749ac;
import org.eclipse.jetty.util.C20949j;

/* renamed from: org.eclipse.jetty.util.c.h */
/* loaded from: classes.dex */
public class C20907h extends AbstractC20899a {

    /* renamed from: a */
    public static final int f65102a = 0;

    /* renamed from: b */
    public static final int f65103b = 1;

    /* renamed from: c */
    public static final int f65104c = 2;

    /* renamed from: d */
    public static final int f65105d = 3;

    /* renamed from: f */
    private static C20949j f65107f;

    /* renamed from: j */
    private int f65111j;

    /* renamed from: k */
    private int f65112k;

    /* renamed from: l */
    private PrintStream f65113l;

    /* renamed from: m */
    private boolean f65114m;

    /* renamed from: n */
    private boolean f65115n;

    /* renamed from: o */
    private final String f65116o;

    /* renamed from: p */
    private final String f65117p;

    /* renamed from: q */
    private boolean f65118q;

    /* renamed from: e */
    private static final String f65106e = System.getProperty("line.separator");

    /* renamed from: g */
    private static final Properties f65108g = new Properties();

    /* renamed from: h */
    private static final boolean f65109h = Boolean.parseBoolean(C20902d.f65084c.getProperty("org.eclipse.jetty.util.log.SOURCE", C20902d.f65084c.getProperty("org.eclipse.jetty.util.log.stderr.SOURCE", Bugly.SDK_IS_DEV)));

    /* renamed from: i */
    private static final boolean f65110i = Boolean.parseBoolean(C20902d.f65084c.getProperty("org.eclipse.jetty.util.log.stderr.LONG", Bugly.SDK_IS_DEV));

    static {
        String[] strArr;
        f65108g.putAll(C20902d.f65084c);
        for (String str : new String[]{"DEBUG", "org.eclipse.jetty.util.log.DEBUG", "org.eclipse.jetty.util.log.stderr.DEBUG"}) {
            if (System.getProperty(str) != null) {
                System.err.printf("System Property [%s] has been deprecated! (Use org.eclipse.jetty.LEVEL=DEBUG instead)%n", str);
            }
        }
        try {
            f65107f = new C20949j("yyyy-MM-dd HH:mm:ss");
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    public C20907h() {
        this(null);
    }

    public C20907h(String str) {
        this(str, f65108g);
    }

    public C20907h(String str, Properties properties) {
        Properties properties2;
        this.f65111j = 2;
        this.f65113l = null;
        this.f65114m = f65109h;
        this.f65115n = f65110i;
        this.f65118q = false;
        if (!(properties == null || properties == (properties2 = f65108g))) {
            properties2.putAll(properties);
        }
        this.f65116o = str == null ? "" : str;
        this.f65117p = m3396c(this.f65116o);
        this.f65111j = m3405a(properties, this.f65116o);
        this.f65112k = this.f65111j;
        try {
            this.f65114m = Boolean.parseBoolean(properties.getProperty(this.f65116o + ".SOURCE", Boolean.toString(this.f65114m)));
        } catch (AccessControlException unused) {
            this.f65114m = f65109h;
        }
    }

    /* renamed from: a */
    public static int m3405a(Properties properties, String str) {
        while (str != null && str.length() > 0) {
            String property = properties.getProperty(str + ".LEVEL");
            int a = m3416a(str + ".LEVEL", property);
            if (a != -1) {
                return a;
            }
            int lastIndexOf = str.lastIndexOf(46);
            str = lastIndexOf >= 0 ? str.substring(0, lastIndexOf) : null;
        }
        return m3416a("log.LEVEL", properties.getProperty("log.LEVEL", "INFO"));
    }

    /* renamed from: a */
    protected static int m3416a(String str, String str2) {
        if (str2 == null) {
            return -1;
        }
        String trim = str2.trim();
        if ("ALL".equalsIgnoreCase(trim)) {
            return 0;
        }
        if ("DEBUG".equalsIgnoreCase(trim)) {
            return 1;
        }
        if ("INFO".equalsIgnoreCase(trim)) {
            return 2;
        }
        if ("WARN".equalsIgnoreCase(trim)) {
            return 3;
        }
        PrintStream printStream = System.err;
        printStream.println("Unknown StdErrLog level [" + str + "]=[" + trim + "], expecting only [ALL, DEBUG, INFO, WARN] as values.");
        return -1;
    }

    /* renamed from: c */
    protected static String m3396c(String str) {
        String[] split = str.split("\\.");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < split.length - 1; i++) {
            sb.append(split[i].charAt(0));
        }
        if (sb.length() > 0) {
            sb.append('.');
        }
        sb.append(split[split.length - 1]);
        return sb.toString();
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public String mo3419a() {
        return this.f65116o;
    }

    /* renamed from: b */
    public void m3398b(boolean z) {
        this.f65115n = z;
    }

    /* renamed from: c */
    public boolean m3397c() {
        return this.f65115n;
    }

    /* renamed from: d */
    public boolean m3391d() {
        return this.f65118q;
    }

    /* renamed from: c */
    public void m3392c(boolean z) {
        this.f65118q = z;
    }

    /* renamed from: e */
    public boolean m3388e() {
        return this.f65114m;
    }

    /* renamed from: d */
    public void m3389d(boolean z) {
        this.f65114m = z;
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3414a(String str, Object... objArr) {
        if (this.f65111j <= 3) {
            StringBuilder sb = new StringBuilder(64);
            m3410a(sb, ":WARN:", str, objArr);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3407a(Throwable th) {
        mo3415a("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3415a(String str, Throwable th) {
        if (this.f65111j <= 3) {
            StringBuilder sb = new StringBuilder(64);
            m3411a(sb, ":WARN:", str, th);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3400b(String str, Object... objArr) {
        if (this.f65111j <= 2) {
            StringBuilder sb = new StringBuilder(64);
            m3410a(sb, ":INFO:", str, objArr);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3399b(Throwable th) {
        mo3401b("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3401b(String str, Throwable th) {
        if (this.f65111j <= 2) {
            StringBuilder sb = new StringBuilder(64);
            m3411a(sb, ":INFO:", str, th);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public boolean mo3403b() {
        return this.f65111j <= 1;
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3404a(boolean z) {
        if (z) {
            this.f65111j = 1;
            for (AbstractC20904e eVar : C20902d.m3421g().values()) {
                if (eVar.mo3419a().startsWith(mo3419a()) && (eVar instanceof C20907h)) {
                    ((C20907h) eVar).m3418a(1);
                }
            }
            return;
        }
        this.f65111j = this.f65112k;
        for (AbstractC20904e eVar2 : C20902d.m3421g().values()) {
            if (eVar2.mo3419a().startsWith(mo3419a()) && (eVar2 instanceof C20907h)) {
                C20907h hVar = (C20907h) eVar2;
                hVar.m3418a(hVar.f65112k);
            }
        }
    }

    /* renamed from: f */
    public int m3387f() {
        return this.f65111j;
    }

    /* renamed from: a */
    public void m3418a(int i) {
        this.f65111j = i;
    }

    /* renamed from: a */
    public void m3417a(PrintStream printStream) {
        if (printStream == System.err) {
            printStream = null;
        }
        this.f65113l = printStream;
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3394c(String str, Object... objArr) {
        if (this.f65111j <= 1) {
            StringBuilder sb = new StringBuilder(64);
            m3410a(sb, ":DBUG:", str, objArr);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3393c(Throwable th) {
        mo3395c("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3395c(String str, Throwable th) {
        if (this.f65111j <= 1) {
            StringBuilder sb = new StringBuilder(64);
            m3411a(sb, ":DBUG:", str, th);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }

    /* renamed from: a */
    private void m3410a(StringBuilder sb, String str, String str2, Object... objArr) {
        m3412a(sb, f65107f.m3101d(), f65107f.m3100e(), str);
        m3409a(sb, str2, objArr);
    }

    /* renamed from: a */
    private void m3411a(StringBuilder sb, String str, String str2, Throwable th) {
        m3410a(sb, str, str2, new Object[0]);
        if (m3391d()) {
            m3409a(sb, String.valueOf(th), new Object[0]);
        } else {
            m3408a(sb, th);
        }
    }

    /* renamed from: a */
    private void m3412a(StringBuilder sb, String str, int i, String str2) {
        StackTraceElement[] stackTrace;
        sb.setLength(0);
        sb.append(str);
        if (i > 99) {
            sb.append('.');
        } else if (i > 9) {
            sb.append(".0");
        } else {
            sb.append(".00");
        }
        sb.append(i);
        sb.append(str2);
        if (this.f65115n) {
            sb.append(this.f65116o);
        } else {
            sb.append(this.f65117p);
        }
        sb.append(':');
        if (this.f65114m) {
            for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                String className = stackTraceElement.getClassName();
                if (!className.equals(C20907h.class.getName()) && !className.equals(C20902d.class.getName())) {
                    if (this.f65115n || !className.startsWith("org.eclipse.jetty.")) {
                        sb.append(className);
                    } else {
                        sb.append(m3396c(className));
                    }
                    sb.append('#');
                    sb.append(stackTraceElement.getMethodName());
                    if (stackTraceElement.getFileName() != null) {
                        sb.append('(');
                        sb.append(stackTraceElement.getFileName());
                        sb.append(':');
                        sb.append(stackTraceElement.getLineNumber());
                        sb.append(')');
                    }
                    sb.append(':');
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    private void m3409a(StringBuilder sb, String str, Object... objArr) {
        if (str == null) {
            String str2 = "";
            for (int i = 0; i < objArr.length; i++) {
                str2 = str2 + "{} ";
            }
            str = str2;
        }
        int i2 = 0;
        for (Object obj : objArr) {
            int indexOf = str.indexOf("{}", i2);
            if (indexOf < 0) {
                m3413a(sb, str.substring(i2));
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(obj);
                i2 = str.length();
            } else {
                m3413a(sb, str.substring(i2, indexOf));
                sb.append(String.valueOf(obj));
                i2 = indexOf + 2;
            }
        }
        m3413a(sb, str.substring(i2));
    }

    /* renamed from: a */
    private void m3413a(StringBuilder sb, String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isISOControl(charAt)) {
                sb.append(charAt);
            } else if (charAt == '\n') {
                sb.append('|');
            } else if (charAt == '\r') {
                sb.append(C19749ac.f60354d);
            } else {
                sb.append('?');
            }
        }
    }

    /* renamed from: a */
    private void m3408a(StringBuilder sb, Throwable th) {
        if (th == null) {
            sb.append(Constants.f8361n);
            return;
        }
        sb.append(f65106e);
        m3409a(sb, th.toString(), new Object[0]);
        StackTraceElement[] stackTrace = th.getStackTrace();
        for (int i = 0; stackTrace != null && i < stackTrace.length; i++) {
            sb.append(f65106e);
            sb.append("\tat ");
            m3409a(sb, stackTrace[i].toString(), new Object[0]);
        }
        Throwable cause = th.getCause();
        if (!(cause == null || cause == th)) {
            sb.append(f65106e);
            sb.append("Caused by: ");
            m3408a(sb, cause);
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20899a
    /* renamed from: b */
    protected AbstractC20904e mo3402b(String str) {
        C20907h hVar = new C20907h(str);
        hVar.m3398b(this.f65115n);
        hVar.m3389d(this.f65114m);
        hVar.f65113l = this.f65113l;
        int i = this.f65111j;
        if (i != this.f65112k) {
            hVar.f65111j = i;
        }
        return hVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("StdErrLog:");
        sb.append(this.f65116o);
        sb.append(":LEVEL=");
        int i = this.f65111j;
        if (i == 0) {
            sb.append("ALL");
        } else if (i == 1) {
            sb.append("DEBUG");
        } else if (i == 2) {
            sb.append("INFO");
        } else if (i != 3) {
            sb.append("?");
        } else {
            sb.append("WARN");
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static void m3406a(Properties properties) {
        f65108g.clear();
        f65108g.putAll(properties);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: d */
    public void mo3390d(Throwable th) {
        if (this.f65111j <= 0) {
            StringBuilder sb = new StringBuilder(64);
            m3411a(sb, ":IGNORED:", "", th);
            PrintStream printStream = this.f65113l;
            if (printStream == null) {
                printStream = System.err;
            }
            printStream.println(sb);
        }
    }
}
