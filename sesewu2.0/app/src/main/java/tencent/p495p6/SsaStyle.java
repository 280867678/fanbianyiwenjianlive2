package tencent.p495p6;

import android.graphics.Color;
import android.graphics.PointF;
import android.util.Log;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.p6.c */
/* loaded from: classes.dex */
public final class SsaStyle {

    /* renamed from: a */
    public final String f17115a;

    /* renamed from: b */
    public final int f17116b;

    /* renamed from: c */
    public final Integer f17117c;

    /* renamed from: d */
    public final float f17118d;

    /* renamed from: e */
    public final boolean f17119e;

    /* renamed from: f */
    public final boolean f17120f;

    /* renamed from: g */
    public final boolean f17121g;

    /* renamed from: h */
    public final boolean f17122h;

    /* compiled from: SsaStyle.java */
    /* renamed from: tencent.p6.c$a */
    /* loaded from: classes.dex */
    public static final class C4297a {

        /* renamed from: a */
        public final int f17123a;

        /* renamed from: b */
        public final int f17124b;

        /* renamed from: c */
        public final int f17125c;

        /* renamed from: d */
        public final int f17126d;

        /* renamed from: e */
        public final int f17127e;

        /* renamed from: f */
        public final int f17128f;

        /* renamed from: g */
        public final int f17129g;

        /* renamed from: h */
        public final int f17130h;

        /* renamed from: i */
        public final int f17131i;

        public C4297a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f17123a = i;
            this.f17124b = i2;
            this.f17125c = i3;
            this.f17126d = i4;
            this.f17127e = i5;
            this.f17128f = i6;
            this.f17129g = i7;
            this.f17130h = i8;
            this.f17131i = i9;
        }
    }

    /* compiled from: SsaStyle.java */
    /* renamed from: tencent.p6.c$b */
    /* loaded from: classes.dex */
    public static final class C4298b {

        /* renamed from: c */
        public static final Pattern f17132c = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: d */
        public static final Pattern f17133d = Pattern.compile(C6958m0.m615n("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: e */
        public static final Pattern f17134e = Pattern.compile(C6958m0.m615n("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: f */
        public static final Pattern f17135f = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: a */
        public final int f17136a;

        /* renamed from: b */
        public final PointF f17137b;

        public C4298b(int i, PointF pointF) {
            this.f17136a = i;
            this.f17137b = pointF;
        }

        /* renamed from: a */
        public static PointF m4942a(String str) {
            String str2;
            String str3;
            Matcher matcher = f17133d.matcher(str);
            Matcher matcher2 = f17134e.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    StringBuilder sb = new StringBuilder(str.length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    Log.i("SsaStyle.Overrides", sb.toString());
                }
                str2 = matcher.group(1);
                str3 = matcher.group(2);
            } else if (!find2) {
                return null;
            } else {
                str2 = matcher2.group(1);
                str3 = matcher2.group(2);
            }
            Objects.requireNonNull(str2);
            float parseFloat = Float.parseFloat(str2.trim());
            Objects.requireNonNull(str3);
            return new PointF(parseFloat, Float.parseFloat(str3.trim()));
        }
    }

    public SsaStyle(String str, int i, Integer num, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f17115a = str;
        this.f17116b = i;
        this.f17117c = num;
        this.f17118d = f;
        this.f17119e = z;
        this.f17120f = z2;
        this.f17121g = z3;
        this.f17122h = z4;
    }

    /* renamed from: a */
    public static int m4945a(String str) {
        boolean z;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        String valueOf = String.valueOf(str);
        Log.w("SsaStyle", valueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(valueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    /* renamed from: b */
    public static boolean m4944b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            tencent.p774y6.Log.m583d("SsaStyle", outline.m3603s(outline.m3657I(str, 33), "Failed to parse boolean value: '", str, "'"), e);
            return false;
        }
    }

    /* renamed from: c */
    public static Integer m4943c(String str) {
        long j;
        try {
            if (str.startsWith("&H")) {
                j = Long.parseLong(str.substring(2), 16);
            } else {
                j = Long.parseLong(str);
            }
            C5817h0.m2460f(j <= 4294967295L);
            return Integer.valueOf(Color.argb(AnimatorSetCompat.m2324p(((j >> 24) & 255) ^ 255), AnimatorSetCompat.m2324p(j & 255), AnimatorSetCompat.m2324p((j >> 8) & 255), AnimatorSetCompat.m2324p((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            tencent.p774y6.Log.m583d("SsaStyle", outline.m3603s(outline.m3657I(str, 36), "Failed to parse color expression: '", str, "'"), e);
            return null;
        }
    }
}
