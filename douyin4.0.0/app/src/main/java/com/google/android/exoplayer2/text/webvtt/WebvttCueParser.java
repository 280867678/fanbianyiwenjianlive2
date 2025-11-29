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
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.webvtt.e */
/* loaded from: classes.dex */
public final class WebvttCueParser {

    /* renamed from: a */
    public static final Pattern f19569a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    private static final Pattern f19570b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    private static final char f19571c = '<';

    /* renamed from: d */
    private static final char f19572d = '>';

    /* renamed from: e */
    private static final char f19573e = '/';

    /* renamed from: f */
    private static final char f19574f = '&';

    /* renamed from: g */
    private static final char f19575g = ';';

    /* renamed from: h */
    private static final char f19576h = ' ';

    /* renamed from: i */
    private static final String f19577i = "lt";

    /* renamed from: j */
    private static final String f19578j = "gt";

    /* renamed from: k */
    private static final String f19579k = "amp";

    /* renamed from: l */
    private static final String f19580l = "nbsp";

    /* renamed from: m */
    private static final String f19581m = "b";

    /* renamed from: n */
    private static final String f19582n = "i";

    /* renamed from: o */
    private static final String f19583o = "u";

    /* renamed from: p */
    private static final String f19584p = "c";

    /* renamed from: q */
    private static final String f19585q = "v";

    /* renamed from: r */
    private static final String f19586r = "lang";

    /* renamed from: s */
    private static final int f19587s = 1;

    /* renamed from: t */
    private static final int f19588t = 2;

    /* renamed from: u */
    private static final String f19589u = "WebvttCueParser";

    /* renamed from: v */
    private final StringBuilder f19590v = new StringBuilder();

    /* renamed from: a */
    public boolean m23631a(ParsableByteArray qVar, WebvttCue.C2785a aVar, List<WebvttCssStyle> list) {
        String E = qVar.m22787E();
        if (E == null) {
            return false;
        }
        Matcher matcher = f19569a.matcher(E);
        if (matcher.matches()) {
            return m23624a(null, matcher, qVar, aVar, this.f19590v, list);
        }
        String E2 = qVar.m22787E();
        if (E2 == null) {
            return false;
        }
        Matcher matcher2 = f19569a.matcher(E2);
        if (matcher2.matches()) {
            return m23624a(E.trim(), matcher2, qVar, aVar, this.f19590v, list);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m23627a(String str, WebvttCue.C2785a aVar) {
        Matcher matcher = f19570b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    m23621b(group2, aVar);
                } else if ("align".equals(group)) {
                    aVar.m23641a(m23622b(group2));
                } else if ("position".equals(group)) {
                    m23619c(group2, aVar);
                } else if ("size".equals(group)) {
                    aVar.m23634c(WebvttParserUtil.m23607b(group2));
                } else {
                    Log.w(f19589u, "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                Log.w(f19589u, "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m23625a(String str, String str2, WebvttCue.C2785a aVar, List<WebvttCssStyle> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str2.length()) {
            char charAt = str2.charAt(i);
            if (charAt == '&') {
                i++;
                int indexOf = str2.indexOf(59, i);
                int indexOf2 = str2.indexOf(32, i);
                if (indexOf == -1) {
                    indexOf = indexOf2;
                } else if (indexOf2 != -1) {
                    indexOf = Math.min(indexOf, indexOf2);
                }
                if (indexOf != -1) {
                    m23628a(str2.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append(" ");
                    }
                    i = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i++;
            } else {
                int i2 = i + 1;
                if (i2 >= str2.length()) {
                    i = i2;
                } else {
                    int i3 = 1;
                    boolean z = str2.charAt(i2) == '/';
                    int a = m23629a(str2, i2);
                    int i4 = a - 2;
                    boolean z2 = str2.charAt(i4) == '/';
                    if (z) {
                        i3 = 2;
                    }
                    int i5 = i + i3;
                    if (!z2) {
                        i4 = a - 1;
                    }
                    String substring = str2.substring(i5, i4);
                    String d = m23618d(substring);
                    if (d == null || !m23620c(d)) {
                        i = a;
                    } else {
                        if (z) {
                            while (!arrayDeque.isEmpty()) {
                                C2786a aVar2 = (C2786a) arrayDeque.pop();
                                m23626a(str, aVar2, spannableStringBuilder, list, arrayList);
                                if (aVar2.f19592a.equals(d)) {
                                    break;
                                }
                            }
                        } else if (!z2) {
                            arrayDeque.push(C2786a.m23616a(substring, spannableStringBuilder.length()));
                        }
                        i = a;
                    }
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            m23626a(str, (C2786a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        m23626a(str, C2786a.m23617a(), spannableStringBuilder, list, arrayList);
        aVar.m23640a(spannableStringBuilder);
    }

    /* renamed from: a */
    private static boolean m23624a(String str, Matcher matcher, ParsableByteArray qVar, WebvttCue.C2785a aVar, StringBuilder sb, List<WebvttCssStyle> list) {
        try {
            aVar.m23642a(WebvttParserUtil.m23609a(matcher.group(1))).m23636b(WebvttParserUtil.m23609a(matcher.group(2)));
            m23627a(matcher.group(3), aVar);
            sb.setLength(0);
            while (true) {
                String E = qVar.m22787E();
                if (!TextUtils.isEmpty(E)) {
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(E.trim());
                } else {
                    m23625a(str, sb.toString(), aVar, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(f19589u, "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    /* renamed from: b */
    private static void m23621b(String str, WebvttCue.C2785a aVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.m23637b(m23630a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.m23637b(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            aVar.m23644a(WebvttParserUtil.m23607b(str)).m23643a(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        aVar.m23644a(parseInt).m23643a(1);
    }

    /* renamed from: c */
    private static void m23619c(String str, WebvttCue.C2785a aVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.m23633c(m23630a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.m23633c(Integer.MIN_VALUE);
        }
        aVar.m23638b(WebvttParserUtil.m23607b(str));
    }

    /* renamed from: a */
    private static int m23630a(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1364013995) {
            if (str.equals(TtmlNode.f19456J)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == -1074341483) {
            if (str.equals("middle")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 100571) {
            if (hashCode == 109757538 && str.equals(TtmlNode.f19458L)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(TtmlNode.f19459M)) {
                c = 3;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                return 0;
            case 1:
            case 2:
                return 1;
            case 3:
                return 2;
            default:
                Log.w(f19589u, "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private static Layout.Alignment m23622b(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.f19456J)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 100571:
                if (str.equals(TtmlNode.f19459M)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3317767:
                if (str.equals(TtmlNode.f19455I)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108511772:
                if (str.equals(TtmlNode.f19457K)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals(TtmlNode.f19458L)) {
                    c = 0;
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
            case 1:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 3:
                return Layout.Alignment.ALIGN_CENTER;
            case 4:
            case 5:
                return Layout.Alignment.ALIGN_OPPOSITE;
            default:
                Log.w(f19589u, "Invalid alignment value: " + str);
                return null;
        }
    }

    /* renamed from: a */
    private static int m23629a(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: a */
    private static void m23628a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals(f19578j)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3464) {
            if (str.equals(f19577i)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals(f19580l)) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals(f19579k)) {
                c = 3;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                spannableStringBuilder.append('<');
                return;
            case 1:
                spannableStringBuilder.append('>');
                return;
            case 2:
                spannableStringBuilder.append(f19576h);
                return;
            case 3:
                spannableStringBuilder.append('&');
                return;
            default:
                Log.w(f19589u, "ignoring unsupported entity: '&" + str + ";'");
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    private static boolean m23620c(String str) {
        char c;
        switch (str.hashCode()) {
            case 98:
                if (str.equals(f19581m)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 99:
                if (str.equals(f19584p)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 105:
                if (str.equals(f19582n)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 117:
                if (str.equals(f19583o)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 118:
                if (str.equals("v")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3314158:
                if (str.equals(f19586r)) {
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
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static void m23626a(String str, C2786a aVar, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list, List<C2787b> list2) {
        char c;
        int i = aVar.f19593b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.f19592a;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 98:
                if (str2.equals(f19581m)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 99:
                if (str2.equals(f19584p)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 105:
                if (str2.equals(f19582n)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 117:
                if (str2.equals(f19583o)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 118:
                if (str2.equals("v")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 3314158:
                if (str2.equals(f19586r)) {
                    c = 4;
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
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 2:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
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
        m23623a(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            m23632a(spannableStringBuilder, list2.get(i2).f19597b, i, length);
        }
    }

    /* renamed from: a */
    private static void m23632a(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i, int i2) {
        if (webvttCssStyle != null) {
            if (webvttCssStyle.m23679b() != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(webvttCssStyle.m23679b()), i, i2, 33);
            }
            if (webvttCssStyle.m23675c()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
            }
            if (webvttCssStyle.m23672d()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
            }
            if (webvttCssStyle.m23667g()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(webvttCssStyle.m23668f()), i, i2, 33);
            }
            if (webvttCssStyle.m23665i()) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(webvttCssStyle.m23666h()), i, i2, 33);
            }
            if (webvttCssStyle.m23669e() != null) {
                spannableStringBuilder.setSpan(new TypefaceSpan(webvttCssStyle.m23669e()), i, i2, 33);
            }
            if (webvttCssStyle.m23664j() != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(webvttCssStyle.m23664j()), i, i2, 33);
            }
            switch (webvttCssStyle.m23663k()) {
                case 1:
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) webvttCssStyle.m23662l(), true), i, i2, 33);
                    return;
                case 2:
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.m23662l()), i, i2, 33);
                    return;
                case 3:
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.m23662l() / 100.0f), i, i2, 33);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: d */
    private static String m23618d(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return C2855ab.m22926b(trim, "[ \\.]")[0];
    }

    /* renamed from: a */
    private static void m23623a(List<WebvttCssStyle> list, String str, C2786a aVar, List<C2787b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WebvttCssStyle webvttCssStyle = list.get(i);
            int a = webvttCssStyle.m23683a(str, aVar.f19592a, aVar.f19595d, aVar.f19594c);
            if (a > 0) {
                list2.add(new C2787b(a, webvttCssStyle));
            }
        }
        Collections.sort(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebvttCueParser.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.e$b */
    /* loaded from: classes.dex */
    public static final class C2787b implements Comparable<C2787b> {

        /* renamed from: a */
        public final int f19596a;

        /* renamed from: b */
        public final WebvttCssStyle f19597b;

        public C2787b(int i, WebvttCssStyle webvttCssStyle) {
            this.f19596a = i;
            this.f19597b = webvttCssStyle;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2787b bVar) {
            return this.f19596a - bVar.f19596a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebvttCueParser.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.e$a */
    /* loaded from: classes.dex */
    public static final class C2786a {

        /* renamed from: e */
        private static final String[] f19591e = new String[0];

        /* renamed from: a */
        public final String f19592a;

        /* renamed from: b */
        public final int f19593b;

        /* renamed from: c */
        public final String f19594c;

        /* renamed from: d */
        public final String[] f19595d;

        private C2786a(String str, int i, String str2, String[] strArr) {
            this.f19593b = i;
            this.f19592a = str;
            this.f19594c = str2;
            this.f19595d = strArr;
        }

        /* renamed from: a */
        public static C2786a m23616a(String str, int i) {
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
            String[] a = C2855ab.m22952a(trim, "\\.");
            String str3 = a[0];
            if (a.length > 1) {
                strArr = (String[]) Arrays.copyOfRange(a, 1, a.length);
            } else {
                strArr = f19591e;
            }
            return new C2786a(str3, i, str2, strArr);
        }

        /* renamed from: a */
        public static C2786a m23617a() {
            return new C2786a("", 0, "", new String[0]);
        }
    }
}
