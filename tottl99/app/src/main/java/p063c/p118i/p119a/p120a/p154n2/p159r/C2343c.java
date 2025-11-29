package p063c.p118i.p119a.p120a.p154n2.p159r;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p186d.C2746c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.r.c */
/* loaded from: classes.dex */
public final class C2343c {

    /* renamed from: a */
    public final String f10042a;

    /* renamed from: b */
    public final int f10043b;

    /* renamed from: c */
    public final Integer f10044c;

    /* renamed from: d */
    public final float f10045d;

    /* renamed from: c.i.a.a.n2.r.c$a */
    /* loaded from: classes.dex */
    static final class C2344a {

        /* renamed from: a */
        public final int f10046a;

        /* renamed from: b */
        public final int f10047b;

        /* renamed from: c */
        public final int f10048c;

        /* renamed from: d */
        public final int f10049d;

        /* renamed from: e */
        public final int f10050e;

        private C2344a(int i, int i2, int i3, int i4, int i5) {
            this.f10046a = i;
            this.f10047b = i2;
            this.f10048c = i3;
            this.f10049d = i4;
            this.f10050e = i5;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* renamed from: a */
        public static C2344a m11303a(String str) {
            char c;
            String[] split = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            for (int i5 = 0; i5 < split.length; i5++) {
                String m11935U0 = C2458p0.m11935U0(split[i5].trim());
                m11935U0.hashCode();
                switch (m11935U0.hashCode()) {
                    case -70925746:
                        if (m11935U0.equals("primarycolour")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3373707:
                        if (m11935U0.equals("name")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case 366554320:
                        if (m11935U0.equals("fontsize")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1767875043:
                        if (m11935U0.equals("alignment")) {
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
                return new C2344a(i, i2, i3, i4, split.length);
            }
            return null;
        }
    }

    /* renamed from: c.i.a.a.n2.r.c$b */
    /* loaded from: classes.dex */
    static final class C2345b {

        /* renamed from: a */
        private static final Pattern f10051a = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: b */
        private static final Pattern f10052b = Pattern.compile(C2458p0.m11898C("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: c */
        private static final Pattern f10053c = Pattern.compile(C2458p0.m11898C("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: d */
        private static final Pattern f10054d = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: e */
        public final int f10055e;

        /* renamed from: f */
        public final PointF f10056f;

        private C2345b(int i, PointF pointF) {
            this.f10055e = i;
            this.f10056f = pointF;
        }

        /* renamed from: a */
        private static int m11304a(String str) {
            Matcher matcher = f10054d.matcher(str);
            if (matcher.find()) {
                return C2343c.m11300d((String) C2427f.m11766e(matcher.group(1)));
            }
            return -1;
        }

        /* renamed from: b */
        public static C2345b m11305b(String str) {
            Matcher matcher = f10051a.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) C2427f.m11766e(matcher.group(1));
                try {
                    PointF m11306c = m11306c(str2);
                    if (m11306c != null) {
                        pointF = m11306c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int m11304a = m11304a(str2);
                    if (m11304a != -1) {
                        i = m11304a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new C2345b(i, pointF);
        }

        /* renamed from: c */
        private static PointF m11306c(String str) {
            String group;
            String group2;
            Matcher matcher = f10052b.matcher(str);
            Matcher matcher2 = f10053c.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    C2467u.m12052f("SsaStyle.Overrides", sb.toString());
                }
                group = matcher.group(1);
                group2 = matcher.group(2);
            } else if (!find2) {
                return null;
            } else {
                group = matcher2.group(1);
                group2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) C2427f.m11766e(group)).trim()), Float.parseFloat(((String) C2427f.m11766e(group2)).trim()));
        }

        /* renamed from: d */
        public static String m11307d(String str) {
            return f10051a.matcher(str).replaceAll("");
        }
    }

    private C2343c(String str, int i, Integer num, float f) {
        this.f10042a = str;
        this.f10043b = i;
        this.f10044c = num;
        this.f10045d = f;
    }

    /* renamed from: b */
    public static C2343c m11298b(String str, C2344a c2344a) {
        C2427f.m11762a(str.startsWith("Style:"));
        String[] split = TextUtils.split(str.substring(6), ",");
        int length = split.length;
        int i = c2344a.f10050e;
        if (length != i) {
            C2467u.m12054h("SsaStyle", C2458p0.m11898C("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(split.length), str));
            return null;
        }
        try {
            return new C2343c(split[c2344a.f10046a].trim(), m11300d(split[c2344a.f10047b].trim()), m11301e(split[c2344a.f10048c].trim()), m11302f(split[c2344a.f10049d].trim()));
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(str.length() + 36);
            sb.append("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            C2467u.m12055i("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: c */
    private static boolean m11299c(int i) {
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
    public static int m11300d(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (m11299c(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        String valueOf = String.valueOf(str);
        C2467u.m12054h("SsaStyle", valueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(valueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    /* renamed from: e */
    public static Integer m11301e(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C2427f.m11762a(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(C2746c.m13434c(((parseLong >> 24) & 255) ^ 255), C2746c.m13434c(parseLong & 255), C2746c.m13434c((parseLong >> 8) & 255), C2746c.m13434c((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            C2467u.m12055i("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: f */
    private static float m11302f(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
            sb.append("Failed to parse font size: '");
            sb.append(str);
            sb.append("'");
            C2467u.m12055i("SsaStyle", sb.toString(), e);
            return -3.4028235E38f;
        }
    }
}
