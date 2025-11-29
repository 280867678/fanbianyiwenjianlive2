package p063c.p120j.p121a.p122a.p156n2.p161r;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p188d.C2788c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.n2.r.c */
/* loaded from: classes.dex */
public final class C2385c {

    /* renamed from: a */
    public final String f10076a;

    /* renamed from: b */
    public final int f10077b;

    /* renamed from: c */
    public final Integer f10078c;

    /* renamed from: d */
    public final float f10079d;

    /* renamed from: c.j.a.a.n2.r.c$a */
    /* loaded from: classes.dex */
    static final class C2386a {

        /* renamed from: a */
        public final int f10080a;

        /* renamed from: b */
        public final int f10081b;

        /* renamed from: c */
        public final int f10082c;

        /* renamed from: d */
        public final int f10083d;

        /* renamed from: e */
        public final int f10084e;

        private C2386a(int i, int i2, int i3, int i4, int i5) {
            this.f10080a = i;
            this.f10081b = i2;
            this.f10082c = i3;
            this.f10083d = i4;
            this.f10084e = i5;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public static C2386a m18962a(String str) {
            char c;
            String[] split = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            for (int i5 = 0; i5 < split.length; i5++) {
                String m18421U0 = C2500p0.m18421U0(split[i5].trim());
                m18421U0.hashCode();
                switch (m18421U0.hashCode()) {
                    case -70925746:
                        if (m18421U0.equals("primarycolour")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3373707:
                        if (m18421U0.equals("name")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 366554320:
                        if (m18421U0.equals("fontsize")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1767875043:
                        if (m18421U0.equals("alignment")) {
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
                return new C2386a(i, i2, i3, i4, split.length);
            }
            return null;
        }
    }

    /* renamed from: c.j.a.a.n2.r.c$b */
    /* loaded from: classes.dex */
    static final class C2387b {

        /* renamed from: a */
        private static final Pattern f10085a = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: b */
        private static final Pattern f10086b = Pattern.compile(C2500p0.m18458C("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: c */
        private static final Pattern f10087c = Pattern.compile(C2500p0.m18458C("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: d */
        private static final Pattern f10088d = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: e */
        public final int f10089e;

        /* renamed from: f */
        public final PointF f10090f;

        private C2387b(int i, PointF pointF) {
            this.f10089e = i;
            this.f10090f = pointF;
        }

        /* renamed from: a */
        private static int m18961a(String str) {
            Matcher matcher = f10088d.matcher(str);
            if (matcher.find()) {
                return C2385c.m18965d((String) C2469f.m18567e(matcher.group(1)));
            }
            return -1;
        }

        /* renamed from: b */
        public static C2387b m18960b(String str) {
            Matcher matcher = f10085a.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) C2469f.m18567e(matcher.group(1));
                try {
                    PointF m18959c = m18959c(str2);
                    if (m18959c != null) {
                        pointF = m18959c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int m18961a = m18961a(str2);
                    if (m18961a != -1) {
                        i = m18961a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new C2387b(i, pointF);
        }

        /* renamed from: c */
        private static PointF m18959c(String str) {
            String group;
            String group2;
            Matcher matcher = f10086b.matcher(str);
            Matcher matcher2 = f10087c.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    C2509u.m18305f("SsaStyle.Overrides", sb.toString());
                }
                group = matcher.group(1);
                group2 = matcher.group(2);
            } else if (!find2) {
                return null;
            } else {
                group = matcher2.group(1);
                group2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C2469f.m18567e(group)).trim()), Float.parseFloat(((String) C2469f.m18567e(group2)).trim()));
        }

        /* renamed from: d */
        public static String m18958d(String str) {
            return f10085a.matcher(str).replaceAll("");
        }
    }

    private C2385c(String str, int i, Integer num, float f) {
        this.f10076a = str;
        this.f10077b = i;
        this.f10078c = num;
        this.f10079d = f;
    }

    /* renamed from: b */
    public static C2385c m18967b(String str, C2386a c2386a) {
        C2469f.m18571a(str.startsWith("Style:"));
        String[] split = TextUtils.split(str.substring(6), ",");
        int length = split.length;
        int i = c2386a.f10084e;
        if (length != i) {
            C2509u.m18303h("SsaStyle", C2500p0.m18458C("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(split.length), str));
            return null;
        }
        try {
            return new C2385c(split[c2386a.f10080a].trim(), m18965d(split[c2386a.f10081b].trim()), m18964e(split[c2386a.f10082c].trim()), m18963f(split[c2386a.f10083d].trim()));
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(str.length() + 36);
            sb.append("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            C2509u.m18302i("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: c */
    private static boolean m18966c(int i) {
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
    public static int m18965d(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (m18966c(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        String valueOf = String.valueOf(str);
        C2509u.m18303h("SsaStyle", valueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(valueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    /* renamed from: e */
    public static Integer m18964e(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C2469f.m18571a(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(C2788c.m17113c(((parseLong >> 24) & 255) ^ 255), C2788c.m17113c(parseLong & 255), C2788c.m17113c((parseLong >> 8) & 255), C2788c.m17113c((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            C2509u.m18302i("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: f */
    private static float m18963f(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
            sb.append("Failed to parse font size: '");
            sb.append(str);
            sb.append("'");
            C2509u.m18302i("SsaStyle", sb.toString(), e);
            return -3.4028235E38f;
        }
    }
}
