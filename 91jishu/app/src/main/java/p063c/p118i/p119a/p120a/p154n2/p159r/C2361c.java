package p063c.p118i.p119a.p120a.p154n2.p159r;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p186d.C2764c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.r.c */
/* loaded from: classes.dex */
public final class C2361c {

    /* renamed from: a */
    public final String f10048a;

    /* renamed from: b */
    public final int f10049b;

    /* renamed from: c */
    public final Integer f10050c;

    /* renamed from: d */
    public final float f10051d;

    /* renamed from: c.i.a.a.n2.r.c$a */
    /* loaded from: classes.dex */
    static final class C2362a {

        /* renamed from: a */
        public final int f10052a;

        /* renamed from: b */
        public final int f10053b;

        /* renamed from: c */
        public final int f10054c;

        /* renamed from: d */
        public final int f10055d;

        /* renamed from: e */
        public final int f10056e;

        private C2362a(int i, int i2, int i3, int i4, int i5) {
            this.f10052a = i;
            this.f10053b = i2;
            this.f10054c = i3;
            this.f10055d = i4;
            this.f10056e = i5;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public static C2362a m17955a(String str) {
            char c;
            String[] split = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            for (int i5 = 0; i5 < split.length; i5++) {
                String m17414U0 = C2476p0.m17414U0(split[i5].trim());
                m17414U0.hashCode();
                switch (m17414U0.hashCode()) {
                    case -70925746:
                        if (m17414U0.equals("primarycolour")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3373707:
                        if (m17414U0.equals("name")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 366554320:
                        if (m17414U0.equals("fontsize")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1767875043:
                        if (m17414U0.equals("alignment")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        i3 = i5;
                        break;
                    case 1:
                        i = i5;
                        break;
                    case 2:
                        i4 = i5;
                        break;
                    case 3:
                        i2 = i5;
                        break;
                }
            }
            if (i != -1) {
                return new C2362a(i, i2, i3, i4, split.length);
            }
            return null;
        }
    }

    /* renamed from: c.i.a.a.n2.r.c$b */
    /* loaded from: classes.dex */
    static final class C2363b {

        /* renamed from: a */
        private static final Pattern f10057a = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: b */
        private static final Pattern f10058b = Pattern.compile(C2476p0.m17451C("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: c */
        private static final Pattern f10059c = Pattern.compile(C2476p0.m17451C("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: d */
        private static final Pattern f10060d = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: e */
        public final int f10061e;

        /* renamed from: f */
        public final PointF f10062f;

        private C2363b(int i, PointF pointF) {
            this.f10061e = i;
            this.f10062f = pointF;
        }

        /* renamed from: a */
        private static int m17954a(String str) {
            Matcher matcher = f10060d.matcher(str);
            if (matcher.find()) {
                return C2361c.m17958d((String) C2445f.m17560e(matcher.group(1)));
            }
            return -1;
        }

        /* renamed from: b */
        public static C2363b m17953b(String str) {
            Matcher matcher = f10057a.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) C2445f.m17560e(matcher.group(1));
                try {
                    PointF m17952c = m17952c(str2);
                    if (m17952c != null) {
                        pointF = m17952c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int m17954a = m17954a(str2);
                    if (m17954a != -1) {
                        i = m17954a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new C2363b(i, pointF);
        }

        /* renamed from: c */
        private static PointF m17952c(String str) {
            String group;
            String group2;
            Matcher matcher = f10058b.matcher(str);
            Matcher matcher2 = f10059c.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    C2485u.m17298f("SsaStyle.Overrides", sb.toString());
                }
                group = matcher.group(1);
                group2 = matcher.group(2);
            } else if (!find2) {
                return null;
            } else {
                group = matcher2.group(1);
                group2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C2445f.m17560e(group)).trim()), Float.parseFloat(((String) C2445f.m17560e(group2)).trim()));
        }

        /* renamed from: d */
        public static String m17951d(String str) {
            return f10057a.matcher(str).replaceAll("");
        }
    }

    private C2361c(String str, int i, Integer num, float f) {
        this.f10048a = str;
        this.f10049b = i;
        this.f10050c = num;
        this.f10051d = f;
    }

    /* renamed from: b */
    public static C2361c m17960b(String str, C2362a c2362a) {
        C2445f.m17564a(str.startsWith("Style:"));
        String[] split = TextUtils.split(str.substring(6), ",");
        int length = split.length;
        int i = c2362a.f10056e;
        if (length != i) {
            C2485u.m17296h("SsaStyle", C2476p0.m17451C("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(split.length), str));
            return null;
        }
        try {
            return new C2361c(split[c2362a.f10052a].trim(), m17958d(split[c2362a.f10053b].trim()), m17957e(split[c2362a.f10054c].trim()), m17956f(split[c2362a.f10055d].trim()));
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(str.length() + 36);
            sb.append("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            C2485u.m17295i("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: c */
    private static boolean m17959c(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static int m17958d(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (m17959c(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        String valueOf = String.valueOf(str);
        C2485u.m17296h("SsaStyle", valueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(valueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    /* renamed from: e */
    public static Integer m17957e(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C2445f.m17564a(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(C2764c.m16106c(((parseLong >> 24) & 255) ^ 255), C2764c.m16106c(parseLong & 255), C2764c.m16106c((parseLong >> 8) & 255), C2764c.m16106c((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            C2485u.m17295i("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: f */
    private static float m17956f(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
            sb.append("Failed to parse font size: '");
            sb.append(str);
            sb.append("'");
            C2485u.m17295i("SsaStyle", sb.toString(), e);
            return -3.4028235E38f;
        }
    }
}
