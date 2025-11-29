package p067e.p170j.p171a.p172a.p205s0.p213s;

import android.support.annotation.NonNull;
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
import com.luck.picture.lib.config.PictureConfig;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p067e.p119e.p120a.p121a.p123d.p124c.AbstractC4277b;
import p067e.p170j.p171a.p172a.p205s0.p213s.WebvttCue;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.s0.s.f */
/* loaded from: classes.dex */
public final class WebvttCueParser {

    /* renamed from: b */
    public static final Pattern f16034b = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: c */
    public static final Pattern f16035c = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: a */
    public final StringBuilder f16036a = new StringBuilder();

    /* compiled from: WebvttCueParser.java */
    /* renamed from: e.j.a.a.s0.s.f$b */
    /* loaded from: classes.dex */
    public static final class C4599b implements Comparable<C4599b> {

        /* renamed from: b */
        public final int f16042b;

        /* renamed from: c */
        public final WebvttCssStyle f16043c;

        public C4599b(int i, WebvttCssStyle dVar) {
            this.f16042b = i;
            this.f16043c = dVar;
        }

        /* renamed from: a */
        public int compareTo(@NonNull C4599b bVar) {
            return this.f16042b - bVar.f16042b;
        }
    }

    /* renamed from: b */
    public static void m6702b(String str, WebvttCue.C4597b bVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            bVar.m6724a(m6701c(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            bVar.m6724a(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            bVar.m6725a(WebvttParserUtil.m6691a(str));
            bVar.m6718b(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        bVar.m6725a(parseInt);
        bVar.m6718b(1);
    }

    /* renamed from: c */
    public static void m6700c(String str, WebvttCue.C4597b bVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            bVar.m6714c(m6701c(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            bVar.m6714c(Integer.MIN_VALUE);
        }
        bVar.m6719b(WebvttParserUtil.m6691a(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    public static Layout.Alignment m6699d(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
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
                if (str.equals("end")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108511772:
                if (str.equals("right")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0 || c == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (c == 2 || c == 3) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (c == 4 || c == 5) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        C4646o.m6182d("WebvttCueParser", "Invalid alignment value: " + str);
        return null;
    }

    /* renamed from: a */
    public boolean m6712a(ParsableByteArray vVar, WebvttCue.C4597b bVar, List<WebvttCssStyle> list) {
        String k = vVar.m6108k();
        if (k == null) {
            return false;
        }
        Matcher matcher = f16034b.matcher(k);
        if (matcher.matches()) {
            return m6705a(null, matcher, vVar, bVar, this.f16036a, list);
        }
        String k2 = vVar.m6108k();
        if (k2 == null) {
            return false;
        }
        Matcher matcher2 = f16034b.matcher(k2);
        if (matcher2.matches()) {
            return m6705a(k.trim(), matcher2, vVar, bVar, this.f16036a, list);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: c */
    public static int m6701c(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1 || c == 2) {
            return 1;
        }
        if (c == 3) {
            return 2;
        }
        C4646o.m6182d("WebvttCueParser", "Invalid anchor value: " + str);
        return Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public static void m6708a(String str, WebvttCue.C4597b bVar) {
        Matcher matcher = f16035c.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    m6702b(group2, bVar);
                } else if ("align".equals(group)) {
                    bVar.m6722a(m6699d(group2));
                } else if (PictureConfig.EXTRA_POSITION.equals(group)) {
                    m6700c(group2, bVar);
                } else if ("size".equals(group)) {
                    bVar.m6715c(WebvttParserUtil.m6691a(group2));
                } else {
                    C4646o.m6182d("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                C4646o.m6182d("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* renamed from: b */
    public static boolean m6703b(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 98) {
            if (str.equals(AbstractC4277b.f13091n)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str.equals("c")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 105) {
            if (str.equals("i")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 3314158) {
            if (str.equals("lang")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str.equals("v")) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str.equals("u")) {
                c = 4;
            }
            c = 65535;
        }
        return c == 0 || c == 1 || c == 2 || c == 3 || c == 4 || c == 5;
    }

    /* compiled from: WebvttCueParser.java */
    /* renamed from: e.j.a.a.s0.s.f$a */
    /* loaded from: classes.dex */
    public static final class C4598a {

        /* renamed from: e */
        public static final String[] f16037e = new String[0];

        /* renamed from: a */
        public final String f16038a;

        /* renamed from: b */
        public final int f16039b;

        /* renamed from: c */
        public final String f16040c;

        /* renamed from: d */
        public final String[] f16041d;

        public C4598a(String str, int i, String str2, String[] strArr) {
            this.f16039b = i;
            this.f16038a = str;
            this.f16040c = str2;
            this.f16041d = strArr;
        }

        /* renamed from: a */
        public static C4598a m6697a(String str, int i) {
            String str2;
            String[] strArr;
            String trim = str.trim();
            if (trim.isEmpty()) {
                return null;
            }
            int indexOf = trim.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE);
            if (indexOf == -1) {
                str2 = "";
            } else {
                str2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
            }
            String[] a = C4643i0.m6260a(trim, "\\.");
            String str3 = a[0];
            if (a.length > 1) {
                strArr = (String[]) Arrays.copyOfRange(a, 1, a.length);
            } else {
                strArr = f16037e;
            }
            return new C4598a(str3, i, str2, strArr);
        }

        /* renamed from: a */
        public static C4598a m6698a() {
            return new C4598a("", 0, "", new String[0]);
        }
    }

    /* renamed from: a */
    public static void m6706a(String str, String str2, WebvttCue.C4597b bVar, List<WebvttCssStyle> list) {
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
                    m6709a(str2.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    }
                    i = indexOf + 1;
                } else {
                    spannableStringBuilder.append(charAt);
                }
            } else if (charAt != '<') {
                spannableStringBuilder.append(charAt);
                i++;
            } else {
                i++;
                if (i < str2.length()) {
                    int i2 = 1;
                    boolean z = str2.charAt(i) == '/';
                    i = m6710a(str2, i);
                    int i3 = i - 2;
                    boolean z2 = str2.charAt(i3) == '/';
                    if (z) {
                        i2 = 2;
                    }
                    int i4 = i + i2;
                    if (!z2) {
                        i3 = i - 1;
                    }
                    String substring = str2.substring(i4, i3);
                    String a = m6711a(substring);
                    if (a != null && m6703b(a)) {
                        if (z) {
                            while (!arrayDeque.isEmpty()) {
                                C4598a aVar = (C4598a) arrayDeque.pop();
                                m6707a(str, aVar, spannableStringBuilder, list, arrayList);
                                if (aVar.f16038a.equals(a)) {
                                    break;
                                }
                            }
                        } else if (!z2) {
                            arrayDeque.push(C4598a.m6697a(substring, spannableStringBuilder.length()));
                        }
                    }
                }
            }
        }
        while (!arrayDeque.isEmpty()) {
            m6707a(str, (C4598a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        m6707a(str, C4598a.m6698a(), spannableStringBuilder, list, arrayList);
        bVar.m6721a(spannableStringBuilder);
    }

    /* renamed from: a */
    public static boolean m6705a(String str, Matcher matcher, ParsableByteArray vVar, WebvttCue.C4597b bVar, StringBuilder sb, List<WebvttCssStyle> list) {
        try {
            bVar.m6717b(WebvttParserUtil.m6689b(matcher.group(1)));
            bVar.m6723a(WebvttParserUtil.m6689b(matcher.group(2)));
            m6708a(matcher.group(3), bVar);
            sb.setLength(0);
            while (true) {
                String k = vVar.m6108k();
                if (!TextUtils.isEmpty(k)) {
                    if (sb.length() > 0) {
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                    sb.append(k.trim());
                } else {
                    m6706a(str, sb.toString(), bVar, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            C4646o.m6182d("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    /* renamed from: a */
    public static int m6710a(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: a */
    public static void m6709a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals("gt")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3464) {
            if (str.equals("lt")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals("nbsp")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals("amp")) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0) {
            spannableStringBuilder.append('<');
        } else if (c == 1) {
            spannableStringBuilder.append('>');
        } else if (c == 2) {
            spannableStringBuilder.append(' ');
        } else if (c != 3) {
            C4646o.m6182d("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
        } else {
            spannableStringBuilder.append('&');
        }
    }

    /* renamed from: a */
    public static void m6707a(String str, C4598a aVar, SpannableStringBuilder spannableStringBuilder, List<WebvttCssStyle> list, List<C4599b> list2) {
        char c;
        int i = aVar.f16039b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.f16038a;
        int hashCode = str2.hashCode();
        if (hashCode == 0) {
            if (str2.equals("")) {
                c = 6;
            }
            c = 65535;
        } else if (hashCode == 105) {
            if (str2.equals("i")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3314158) {
            if (str2.equals("lang")) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode == 98) {
            if (str2.equals(AbstractC4277b.f13091n)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str2.equals("c")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals("v")) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str2.equals("u")) {
                c = 2;
            }
            c = 65535;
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
        m6704a(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            m6713a(spannableStringBuilder, list2.get(i2).f16043c, i, length);
        }
    }

    /* renamed from: a */
    public static void m6713a(SpannableStringBuilder spannableStringBuilder, WebvttCssStyle dVar, int i, int i2) {
        if (dVar != null) {
            if (dVar.m6734f() != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(dVar.m6734f()), i, i2, 33);
            }
            if (dVar.m6730j()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
            }
            if (dVar.m6729k()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
            }
            if (dVar.m6731i()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(dVar.m6744b()), i, i2, 33);
            }
            if (dVar.m6732h()) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(dVar.m6751a()), i, i2, 33);
            }
            if (dVar.m6740c() != null) {
                spannableStringBuilder.setSpan(new TypefaceSpan(dVar.m6740c()), i, i2, 33);
            }
            if (dVar.m6733g() != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(dVar.m6733g()), i, i2, 33);
            }
            int e = dVar.m6735e();
            if (e == 1) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) dVar.m6737d(), true), i, i2, 33);
            } else if (e == 2) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.m6737d()), i, i2, 33);
            } else if (e == 3) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.m6737d() / 100.0f), i, i2, 33);
            }
        }
    }

    /* renamed from: a */
    public static String m6711a(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return C4643i0.m6237b(trim, "[ \\.]")[0];
    }

    /* renamed from: a */
    public static void m6704a(List<WebvttCssStyle> list, String str, C4598a aVar, List<C4599b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            WebvttCssStyle dVar = list.get(i);
            int a = dVar.m6747a(str, aVar.f16038a, aVar.f16041d, aVar.f16040c);
            if (a > 0) {
                list2.add(new C4599b(a, dVar));
            }
        }
        Collections.sort(list2);
    }
}
