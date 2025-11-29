package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.text.webvtt.d;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttCueParser.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f5429b = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: c  reason: collision with root package name */
    private static final Pattern f5430c = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: d  reason: collision with root package name */
    private static final char f5431d = '<';
    private static final char e = '>';
    private static final char f = '/';
    private static final char g = '&';
    private static final char h = ';';
    private static final char i = ' ';
    private static final String j = "lt";
    private static final String k = "gt";
    private static final String l = "amp";
    private static final String m = "nbsp";
    private static final String n = "b";
    private static final String o = "i";
    private static final String p = "u";
    private static final String q = "c";
    private static final String r = "v";
    private static final String s = "lang";
    private static final int t = 1;
    private static final int u = 2;
    private static final String v = "WebvttCueParser";

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f5432a = new StringBuilder();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class b implements Comparable<b> {
        public final int o0;
        public final WebvttCssStyle p0;

        public b(int i, WebvttCssStyle webvttCssStyle) {
            this.o0 = i;
            this.p0 = webvttCssStyle;
        }

        /* renamed from: a */
        public int compareTo(@NonNull b bVar) {
            return this.o0 - bVar.o0;
        }
    }

    private static void b(String str, d.b bVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            bVar.a(c(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            bVar.a(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            bVar.a(g.a(str)).b(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        bVar.a(parseInt).b(1);
    }

    private static void c(String str, d.b bVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            bVar.c(c(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            bVar.c(Integer.MIN_VALUE);
        }
        bVar.b(g.a(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static Layout.Alignment d(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.U)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 100571:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.X)) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 3317767:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.T)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 108511772:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.V)) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 109757538:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.W)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0 || c2 == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (c2 == 2 || c2 == 3) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (c2 == 4 || c2 == 5) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        Log.w(v, "Invalid alignment value: " + str);
        return null;
    }

    public boolean a(q qVar, d.b bVar, List<WebvttCssStyle> list) {
        String k2 = qVar.k();
        if (k2 == null) {
            return false;
        }
        Matcher matcher = f5429b.matcher(k2);
        if (matcher.matches()) {
            return a(null, matcher, qVar, bVar, this.f5432a, list);
        }
        String k3 = qVar.k();
        if (k3 == null) {
            return false;
        }
        Matcher matcher2 = f5429b.matcher(k3);
        if (matcher2.matches()) {
            return a(k2.trim(), matcher2, qVar, bVar, this.f5432a, list);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int c(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.U)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 100571:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.X)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 109757538:
                if (str.equals(com.google.android.exoplayer2.text.ttml.b.W)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            return 0;
        }
        if (c2 == 1 || c2 == 2) {
            return 1;
        }
        if (c2 == 3) {
            return 2;
        }
        Log.w(v, "Invalid anchor value: " + str);
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, d.b bVar) {
        Matcher matcher = f5430c.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    b(group2, bVar);
                } else if ("align".equals(group)) {
                    bVar.a(d(group2));
                } else if ("position".equals(group)) {
                    c(group2, bVar);
                } else if ("size".equals(group)) {
                    bVar.c(g.a(group2));
                } else {
                    Log.w(v, "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                Log.w(v, "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    private static boolean b(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == 98) {
            if (str.equals(n)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode == 99) {
            if (str.equals(q)) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode == 105) {
            if (str.equals(o)) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode == 3314158) {
            if (str.equals(s)) {
                c2 = 3;
            }
            c2 = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str.equals("v")) {
                c2 = 5;
            }
            c2 = 65535;
        } else {
            if (str.equals(p)) {
                c2 = 4;
            }
            c2 = 65535;
        }
        return c2 == 0 || c2 == 1 || c2 == 2 || c2 == 3 || c2 == 4 || c2 == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class a {
        private static final String[] e = new String[0];

        /* renamed from: a  reason: collision with root package name */
        public final String f5433a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5434b;

        /* renamed from: c  reason: collision with root package name */
        public final String f5435c;

        /* renamed from: d  reason: collision with root package name */
        public final String[] f5436d;

        private a(String str, int i, String str2, String[] strArr) {
            this.f5434b = i;
            this.f5433a = str;
            this.f5435c = str2;
            this.f5436d = strArr;
        }

        public static a a(String str, int i) {
            String str2;
            String[] strArr;
            String trim = str.trim();
            if (trim.isEmpty()) {
                return null;
            }
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                str2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
            }
            String[] a2 = b0.a(trim, "\\.");
            String str3 = a2[0];
            if (a2.length > 1) {
                strArr = (String[]) Arrays.copyOfRange(a2, 1, a2.length);
            } else {
                strArr = e;
            }
            return new a(str3, i, str2, strArr);
        }

        public static a a() {
            return new a("", 0, "", new String[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2, d.b bVar, List<WebvttCssStyle> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str2.length()) {
            char charAt = str2.charAt(i2);
            if (charAt == '&') {
                i2++;
                int indexOf = str2.indexOf(59, i2);
                int indexOf2 = str2.indexOf(32, i2);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    a(str2.substring(i2, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append(" ");
                    }
                    i2 = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i2++;
            } else {
                i2++;
                if (i2 < str2.length()) {
                    int i3 = 1;
                    boolean z = str2.charAt(i2) == '/';
                    i2 = a(str2, i2);
                    int i4 = i2 - 2;
                    boolean z2 = str2.charAt(i4) == '/';
                    if (z) {
                        i3 = 2;
                    }
                    int i5 = i2 + i3;
                    if (!z2) {
                        i4 = i2 - 1;
                    }
                    String substring = str2.substring(i5, i4);
                    String a2 = a(substring);
                    if (a2 != null && b(a2)) {
                        if (z) {
                            while (!arrayDeque.isEmpty()) {
                                a aVar = (a) arrayDeque.pop();
                                a(str, aVar, spannableStringBuilder, list, arrayList);
                                if (aVar.f5433a.equals(a2)) {
                                    break;
                                }
                            }
                        } else if (!z2) {
                            arrayDeque.push(a.a(substring, spannableStringBuilder.length()));
                        }
                    }
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            a(str, (a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        a(str, a.a(), spannableStringBuilder, list, arrayList);
        bVar.a(spannableStringBuilder);
    }

    private static boolean a(String str, Matcher matcher, q qVar, d.b bVar, StringBuilder sb, List<WebvttCssStyle> list) {
        try {
            bVar.b(g.b(matcher.group(1))).a(g.b(matcher.group(2)));
            a(matcher.group(3), bVar);
            sb.setLength(0);
            while (true) {
                String k2 = qVar.k();
                if (!TextUtils.isEmpty(k2)) {
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(k2.trim());
                } else {
                    a(str, sb.toString(), bVar, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(v, "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    private static int a(String str, int i2) {
        int indexOf = str.indexOf(62, i2);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    private static void a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals(k)) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode == 3464) {
            if (str.equals(j)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals(m)) {
                c2 = 2;
            }
            c2 = 65535;
        } else {
            if (str.equals(l)) {
                c2 = 3;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            spannableStringBuilder.append('<');
        } else if (c2 == 1) {
            spannableStringBuilder.append('>');
        } else if (c2 == 2) {
            spannableStringBuilder.append(i);
        } else if (c2 != 3) {
            Log.w(v, "ignoring unsupported entity: '&" + str + ";'");
        } else {
            spannableStringBuilder.append('&');
        }
    }

    private static void a(String str, a aVar, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list, List<b> list2) {
        char c2;
        int i2 = aVar.f5434b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.f5433a;
        int hashCode = str2.hashCode();
        if (hashCode == 0) {
            if (str2.equals("")) {
                c2 = 6;
            }
            c2 = 65535;
        } else if (hashCode == 105) {
            if (str2.equals(o)) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode == 3314158) {
            if (str2.equals(s)) {
                c2 = 4;
            }
            c2 = 65535;
        } else if (hashCode == 98) {
            if (str2.equals(n)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode == 99) {
            if (str2.equals(q)) {
                c2 = 3;
            }
            c2 = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals("v")) {
                c2 = 5;
            }
            c2 = 65535;
        } else {
            if (str2.equals(p)) {
                c2 = 2;
            }
            c2 = 65535;
        }
        switch (c2) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i2, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
                break;
            case 2:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i2, length, 33);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                return;
        }
        list2.clear();
        a(list, str, aVar, list2);
        int size = list2.size();
        for (int i3 = 0; i3 < size; i3++) {
            a(spannableStringBuilder, list2.get(i3).p0, i2, length);
        }
    }

    private static void a(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i2, int i3) {
        if (webvttCssStyle != null) {
            if (webvttCssStyle.f() != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(webvttCssStyle.f()), i2, i3, 33);
            }
            if (webvttCssStyle.j()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
            }
            if (webvttCssStyle.k()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
            }
            if (webvttCssStyle.i()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(webvttCssStyle.b()), i2, i3, 33);
            }
            if (webvttCssStyle.h()) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(webvttCssStyle.a()), i2, i3, 33);
            }
            if (webvttCssStyle.c() != null) {
                spannableStringBuilder.setSpan(new TypefaceSpan(webvttCssStyle.c()), i2, i3, 33);
            }
            if (webvttCssStyle.g() != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(webvttCssStyle.g()), i2, i3, 33);
            }
            int e2 = webvttCssStyle.e();
            if (e2 == 1) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) webvttCssStyle.d(), true), i2, i3, 33);
            } else if (e2 == 2) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.d()), i2, i3, 33);
            } else if (e2 == 3) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.d() / 100.0f), i2, i3, 33);
            }
        }
    }

    private static String a(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return b0.b(trim, "[ \\.]")[0];
    }

    private static void a(List<WebvttCssStyle> list, String str, a aVar, List<b> list2) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            WebvttCssStyle webvttCssStyle = list.get(i2);
            int a2 = webvttCssStyle.a(str, aVar.f5433a, aVar.f5436d, aVar.f5435c);
            if (a2 > 0) {
                list2.add(new b(a2, webvttCssStyle));
            }
        }
        Collections.sort(list2);
    }
}
