package com.google.android.exoplayer2.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class SsaStyle {

    /* renamed from: a */
    public final String f18251a;

    /* renamed from: b */
    public final int f18252b;
    @Nullable
    @ColorInt

    /* renamed from: c */
    public final Integer f18253c;

    /* renamed from: d */
    public final float f18254d;

    /* renamed from: e */
    public final boolean f18255e;

    /* renamed from: f */
    public final boolean f18256f;

    /* renamed from: g */
    public final boolean f18257g;

    /* renamed from: h */
    public final boolean f18258h;

    /* loaded from: classes.dex */
    static final class Format {

        /* renamed from: a */
        public final int f18259a;

        /* renamed from: b */
        public final int f18260b;

        /* renamed from: c */
        public final int f18261c;

        /* renamed from: d */
        public final int f18262d;

        /* renamed from: e */
        public final int f18263e;

        /* renamed from: f */
        public final int f18264f;

        /* renamed from: g */
        public final int f18265g;

        /* renamed from: h */
        public final int f18266h;

        /* renamed from: i */
        public final int f18267i;

        public Format(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.f18259a = i;
            this.f18260b = i2;
            this.f18261c = i3;
            this.f18262d = i4;
            this.f18263e = i5;
            this.f18264f = i6;
            this.f18265g = i7;
            this.f18266h = i8;
            this.f18267i = i9;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Nullable
        /* renamed from: a */
        public static Format m26792a(String str) {
            char c;
            String[] split = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            for (int i9 = 0; i9 < split.length; i9++) {
                String a = Ascii.m19140a(split[i9].trim());
                switch (a.hashCode()) {
                    case -1178781136:
                        if (a.equals("italic")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1026963764:
                        if (a.equals("underline")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case -192095652:
                        if (a.equals("strikeout")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case -70925746:
                        if (a.equals("primarycolour")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3029637:
                        if (a.equals("bold")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case 3373707:
                        if (a.equals(VUserManagerService.TAG_NAME)) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 366554320:
                        if (a.equals("fontsize")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1767875043:
                        if (a.equals("alignment")) {
                            c = 1;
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
                        i = i9;
                        break;
                    case 1:
                        i2 = i9;
                        break;
                    case 2:
                        i3 = i9;
                        break;
                    case 3:
                        i4 = i9;
                        break;
                    case 4:
                        i5 = i9;
                        break;
                    case 5:
                        i6 = i9;
                        break;
                    case 6:
                        i7 = i9;
                        break;
                    case 7:
                        i8 = i9;
                        break;
                }
            }
            if (i != -1) {
                return new Format(i, i2, i3, i4, i5, i6, i7, i8, split.length);
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    static final class Overrides {

        /* renamed from: a */
        public static final Pattern f18268a = Pattern.compile("\\{([^}]*)\\}");

        /* renamed from: b */
        public static final Pattern f18269b = Pattern.compile(Util.m25329a("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: c */
        public static final Pattern f18270c = Pattern.compile(Util.m25329a("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* renamed from: d */
        public static final Pattern f18271d = Pattern.compile("\\\\an(\\d+)");

        /* renamed from: e */
        public final int f18272e;
        @Nullable

        /* renamed from: f */
        public final PointF f18273f;

        public Overrides(int i, @Nullable PointF pointF) {
            this.f18272e = i;
            this.f18273f = pointF;
        }

        /* renamed from: a */
        public static int m26791a(String str) {
            Matcher matcher = f18271d.matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String group = matcher.group(1);
            Assertions.m25717a(group);
            return SsaStyle.m26796b(group);
        }

        /* renamed from: b */
        public static Overrides m26790b(String str) {
            Matcher matcher = f18268a.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String group = matcher.group(1);
                Assertions.m25717a(group);
                String str2 = group;
                try {
                    PointF c = m26789c(str2);
                    if (c != null) {
                        pointF = c;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int a = m26791a(str2);
                    if (a != -1) {
                        i = a;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new Overrides(i, pointF);
        }

        @Nullable
        /* renamed from: c */
        public static PointF m26789c(String str) {
            String str2;
            String str3;
            Matcher matcher = f18269b.matcher(str);
            Matcher matcher2 = f18270c.matcher(str);
            boolean find = matcher.find();
            boolean find2 = matcher2.find();
            if (find) {
                if (find2) {
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 82);
                    sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                    sb.append(str);
                    sb.append("'");
                    Log.m25593c("SsaStyle.Overrides", sb.toString());
                }
                str2 = matcher.group(1);
                str3 = matcher.group(2);
            } else if (!find2) {
                return null;
            } else {
                str2 = matcher2.group(1);
                str3 = matcher2.group(2);
            }
            Assertions.m25717a(str2);
            float parseFloat = Float.parseFloat(str2.trim());
            Assertions.m25717a(str3);
            return new PointF(parseFloat, Float.parseFloat(str3.trim()));
        }

        /* renamed from: d */
        public static String m26788d(String str) {
            return f18268a.matcher(str).replaceAll("");
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface SsaAlignment {
    }

    public SsaStyle(String str, int i, @Nullable @ColorInt Integer num, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f18251a = str;
        this.f18252b = i;
        this.f18253c = num;
        this.f18254d = f;
        this.f18255e = z;
        this.f18256f = z2;
        this.f18257g = z3;
        this.f18258h = z4;
    }

    /* renamed from: a */
    public static boolean m26799a(int i) {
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

    /* renamed from: b */
    public static int m26796b(String str) {
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (m26799a(parseInt)) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        String valueOf = String.valueOf(str);
        Log.m25592d("SsaStyle", valueOf.length() != 0 ? "Ignoring unknown alignment: ".concat(valueOf) : new String("Ignoring unknown alignment: "));
        return -1;
    }

    /* renamed from: c */
    public static boolean m26795c(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 33);
            sb.append("Failed to parse boolean value: '");
            sb.append(str);
            sb.append("'");
            Log.m25595b("SsaStyle", sb.toString(), e);
            return false;
        }
    }

    @Nullable
    @ColorInt
    /* renamed from: d */
    public static Integer m26794d(String str) {
        long j;
        try {
            if (str.startsWith("&H")) {
                j = Long.parseLong(str.substring(2), 16);
            } else {
                j = Long.parseLong(str);
            }
            Assertions.m25714a(j <= 4294967295L);
            return Integer.valueOf(Color.argb(Ints.m17129a(((j >> 24) & 255) ^ 255), Ints.m17129a(j & 255), Ints.m17129a((j >> 8) & 255), Ints.m17129a((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Failed to parse color expression: '");
            sb.append(str);
            sb.append("'");
            Log.m25595b("SsaStyle", sb.toString(), e);
            return null;
        }
    }

    /* renamed from: e */
    public static float m26793e(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 29);
            sb.append("Failed to parse font size: '");
            sb.append(str);
            sb.append("'");
            Log.m25595b("SsaStyle", sb.toString(), e);
            return -3.4028235E38f;
        }
    }

    @Nullable
    /* renamed from: a */
    public static SsaStyle m26797a(String str, Format format) {
        Assertions.m25714a(str.startsWith("Style:"));
        String[] split = TextUtils.split(str.substring(6), ",");
        int length = split.length;
        int i = format.f18267i;
        if (length != i) {
            Log.m25592d("SsaStyle", Util.m25329a("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(split.length), str));
            return null;
        }
        try {
            return new SsaStyle(split[format.f18259a].trim(), format.f18260b != -1 ? m26796b(split[format.f18260b].trim()) : -1, format.f18261c != -1 ? m26794d(split[format.f18261c].trim()) : null, format.f18262d != -1 ? m26793e(split[format.f18262d].trim()) : -3.4028235E38f, format.f18263e != -1 ? m26795c(split[format.f18263e].trim()) : false, format.f18264f != -1 ? m26795c(split[format.f18264f].trim()) : false, format.f18265g != -1 ? m26795c(split[format.f18265g].trim()) : false, format.f18266h != -1 ? m26795c(split[format.f18266h].trim()) : false);
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("Skipping malformed 'Style:' line: '");
            sb.append(str);
            sb.append("'");
            Log.m25595b("SsaStyle", sb.toString(), e);
            return null;
        }
    }
}
