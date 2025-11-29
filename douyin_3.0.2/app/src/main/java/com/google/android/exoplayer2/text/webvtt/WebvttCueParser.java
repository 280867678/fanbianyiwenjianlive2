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
import com.google.android.exoplayer2.util.C2493ab;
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
    public static final Pattern f17543a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    private static final Pattern f17544b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    private static final char f17545c = '<';

    /* renamed from: d */
    private static final char f17546d = '>';

    /* renamed from: e */
    private static final char f17547e = '/';

    /* renamed from: f */
    private static final char f17548f = '&';

    /* renamed from: g */
    private static final char f17549g = ';';

    /* renamed from: h */
    private static final char f17550h = ' ';

    /* renamed from: i */
    private static final String f17551i = "lt";

    /* renamed from: j */
    private static final String f17552j = "gt";

    /* renamed from: k */
    private static final String f17553k = "amp";

    /* renamed from: l */
    private static final String f17554l = "nbsp";

    /* renamed from: m */
    private static final String f17555m = "b";

    /* renamed from: n */
    private static final String f17556n = "i";

    /* renamed from: o */
    private static final String f17557o = "u";

    /* renamed from: p */
    private static final String f17558p = "c";

    /* renamed from: q */
    private static final String f17559q = "v";

    /* renamed from: r */
    private static final String f17560r = "lang";

    /* renamed from: s */
    private static final int f17561s = 1;

    /* renamed from: t */
    private static final int f17562t = 2;

    /* renamed from: u */
    private static final String f17563u = "WebvttCueParser";

    /* renamed from: v */
    private final StringBuilder f17564v = new StringBuilder();

    /* renamed from: a */
    public boolean m21046a(ParsableByteArray qVar, WebvttCue.C2423a aVar, List<WebvttCssStyle> list) {
        String E = qVar.m20202E();
        if (E == null) {
            return false;
        }
        Matcher matcher = f17543a.matcher(E);
        if (matcher.matches()) {
            return m21039a(null, matcher, qVar, aVar, this.f17564v, list);
        }
        String E2 = qVar.m20202E();
        if (E2 == null) {
            return false;
        }
        Matcher matcher2 = f17543a.matcher(E2);
        if (matcher2.matches()) {
            return m21039a(E.trim(), matcher2, qVar, aVar, this.f17564v, list);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21042a(String str, WebvttCue.C2423a aVar) {
        Matcher matcher = f17544b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    m21036b(group2, aVar);
                } else if ("align".equals(group)) {
                    aVar.m21056a(m21037b(group2));
                } else if ("position".equals(group)) {
                    m21034c(group2, aVar);
                } else if ("size".equals(group)) {
                    aVar.m21049c(WebvttParserUtil.m21022b(group2));
                } else {
                    Log.w(f17563u, "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                Log.w(f17563u, "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21040a(String str, String str2, WebvttCue.C2423a aVar, List<WebvttCssStyle> list) {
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
                    m21043a(str2.substring(i, indexOf), spannableStringBuilder);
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
                    int a = m21044a(str2, i2);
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
                    String d = m21033d(substring);
                    if (d == null || !m21035c(d)) {
                        i = a;
                    } else {
                        if (z) {
                            while (!arrayDeque.isEmpty()) {
                                C2424a aVar2 = (C2424a) arrayDeque.pop();
                                m21041a(str, aVar2, spannableStringBuilder, list, arrayList);
                                if (aVar2.f17566a.equals(d)) {
                                    break;
                                }
                            }
                        } else if (!z2) {
                            arrayDeque.push(C2424a.m21031a(substring, spannableStringBuilder.length()));
                        }
                        i = a;
                    }
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            m21041a(str, (C2424a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        m21041a(str, C2424a.m21032a(), spannableStringBuilder, list, arrayList);
        aVar.m21055a(spannableStringBuilder);
    }

    /* renamed from: a */
    private static boolean m21039a(String str, Matcher matcher, ParsableByteArray qVar, WebvttCue.C2423a aVar, StringBuilder sb, List<WebvttCssStyle> list) {
        try {
            aVar.m21057a(WebvttParserUtil.m21024a(matcher.group(1))).m21051b(WebvttParserUtil.m21024a(matcher.group(2)));
            m21042a(matcher.group(3), aVar);
            sb.setLength(0);
            while (true) {
                String E = qVar.m20202E();
                if (!TextUtils.isEmpty(E)) {
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(E.trim());
                } else {
                    m21040a(str, sb.toString(), aVar, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(f17563u, "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    /* renamed from: b */
    private static void m21036b(String str, WebvttCue.C2423a aVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.m21052b(m21045a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.m21052b(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            aVar.m21059a(WebvttParserUtil.m21022b(str)).m21058a(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        aVar.m21059a(parseInt).m21058a(1);
    }

    /* renamed from: c */
    private static void m21034c(String str, WebvttCue.C2423a aVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.m21048c(m21045a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.m21048c(Integer.MIN_VALUE);
        }
        aVar.m21053b(WebvttParserUtil.m21022b(str));
    }

    /* renamed from: a */
    private static int m21045a(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == -1364013995) {
            if (str.equals(TtmlNode.f17430J)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == -1074341483) {
            if (str.equals("middle")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 100571) {
            if (hashCode == 109757538 && str.equals(TtmlNode.f17432L)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(TtmlNode.f17433M)) {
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
                Log.w(f17563u, "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private static Layout.Alignment m21037b(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(TtmlNode.f17430J)) {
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
                if (str.equals(TtmlNode.f17433M)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3317767:
                if (str.equals(TtmlNode.f17429I)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108511772:
                if (str.equals(TtmlNode.f17431K)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals(TtmlNode.f17432L)) {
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
                Log.w(f17563u, "Invalid alignment value: " + str);
                return null;
        }
    }

    /* renamed from: a */
    private static int m21044a(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: a */
    private static void m21043a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals(f17552j)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3464) {
            if (str.equals(f17551i)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals(f17554l)) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals(f17553k)) {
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
                spannableStringBuilder.append(f17550h);
                return;
            case 3:
                spannableStringBuilder.append('&');
                return;
            default:
                Log.w(f17563u, "ignoring unsupported entity: '&" + str + ";'");
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    private static boolean m21035c(String str) {
        char c;
        switch (str.hashCode()) {
            case 98:
                if (str.equals(f17555m)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 99:
                if (str.equals(f17558p)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 105:
                if (str.equals(f17556n)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 117:
                if (str.equals(f17557o)) {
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
                if (str.equals(f17560r)) {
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
    private static void m21041a(String str, C2424a aVar, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list, List<C2425b> list2) {
        char c;
        int i = aVar.f17567b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.f17566a;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 98:
                if (str2.equals(f17555m)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 99:
                if (str2.equals(f17558p)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 105:
                if (str2.equals(f17556n)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 117:
                if (str2.equals(f17557o)) {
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
                if (str2.equals(f17560r)) {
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
        m21038a(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            m21047a(spannableStringBuilder, list2.get(i2).f17571b, i, length);
        }
    }

    /* renamed from: a */
    private static void m21047a(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle webvttCssStyle, int i, int i2) {
        if (webvttCssStyle != null) {
            if (webvttCssStyle.m21094b() != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(webvttCssStyle.m21094b()), i, i2, 33);
            }
            if (webvttCssStyle.m21090c()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
            }
            if (webvttCssStyle.m21087d()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
            }
            if (webvttCssStyle.m21082g()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(webvttCssStyle.m21083f()), i, i2, 33);
            }
            if (webvttCssStyle.m21080i()) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(webvttCssStyle.m21081h()), i, i2, 33);
            }
            if (webvttCssStyle.m21084e() != null) {
                spannableStringBuilder.setSpan(new TypefaceSpan(webvttCssStyle.m21084e()), i, i2, 33);
            }
            if (webvttCssStyle.m21079j() != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(webvttCssStyle.m21079j()), i, i2, 33);
            }
            switch (webvttCssStyle.m21078k()) {
                case 1:
                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) webvttCssStyle.m21077l(), true), i, i2, 33);
                    return;
                case 2:
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.m21077l()), i, i2, 33);
                    return;
                case 3:
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(webvttCssStyle.m21077l() / 100.0f), i, i2, 33);
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: d */
    private static String m21033d(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return C2493ab.m20341b(trim, "[ \\.]")[0];
    }

    /* renamed from: a */
    private static void m21038a(List<WebvttCssStyle> list, String str, C2424a aVar, List<C2425b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WebvttCssStyle webvttCssStyle = list.get(i);
            int a = webvttCssStyle.m21098a(str, aVar.f17566a, aVar.f17569d, aVar.f17568c);
            if (a > 0) {
                list2.add(new C2425b(a, webvttCssStyle));
            }
        }
        Collections.sort(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebvttCueParser.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.e$b */
    /* loaded from: classes.dex */
    public static final class C2425b implements Comparable<C2425b> {

        /* renamed from: a */
        public final int f17570a;

        /* renamed from: b */
        public final WebvttCssStyle f17571b;

        public C2425b(int i, WebvttCssStyle webvttCssStyle) {
            this.f17570a = i;
            this.f17571b = webvttCssStyle;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C2425b bVar) {
            return this.f17570a - bVar.f17570a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: WebvttCueParser.java */
    /* renamed from: com.google.android.exoplayer2.text.webvtt.e$a */
    /* loaded from: classes.dex */
    public static final class C2424a {

        /* renamed from: e */
        private static final String[] f17565e = new String[0];

        /* renamed from: a */
        public final String f17566a;

        /* renamed from: b */
        public final int f17567b;

        /* renamed from: c */
        public final String f17568c;

        /* renamed from: d */
        public final String[] f17569d;

        private C2424a(String str, int i, String str2, String[] strArr) {
            this.f17567b = i;
            this.f17566a = str;
            this.f17568c = str2;
            this.f17569d = strArr;
        }

        /* renamed from: a */
        public static C2424a m21031a(String str, int i) {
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
            String[] a = C2493ab.m20367a(trim, "\\.");
            String str3 = a[0];
            if (a.length > 1) {
                strArr = (String[]) Arrays.copyOfRange(a, 1, a.length);
            } else {
                strArr = f17565e;
            }
            return new C2424a(str3, i, str2, strArr);
        }

        /* renamed from: a */
        public static C2424a m21032a() {
            return new C2424a("", 0, "", new String[0]);
        }
    }
}
