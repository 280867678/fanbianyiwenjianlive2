package e.j.a.a.s0.s;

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
import e.j.a.a.s0.s.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.v;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttCueParser.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    public static final Pattern f10561b = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: c  reason: collision with root package name */
    public static final Pattern f10562c = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: a  reason: collision with root package name */
    public final StringBuilder f10563a = new StringBuilder();

    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: b  reason: collision with root package name */
        public final int f10569b;

        /* renamed from: c  reason: collision with root package name */
        public final d f10570c;

        public b(int i2, d dVar) {
            this.f10569b = i2;
            this.f10570c = dVar;
        }

        /* renamed from: a */
        public int compareTo(@NonNull b bVar) {
            return this.f10569b - bVar.f10569b;
        }
    }

    public static void b(String str, e.b bVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            bVar.a(c(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            bVar.a(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            bVar.a(h.a(str));
            bVar.b(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        bVar.a(parseInt);
        bVar.b(1);
    }

    public static void c(String str, e.b bVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            bVar.c(c(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            bVar.c(Integer.MIN_VALUE);
        }
        bVar.b(h.a(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Layout.Alignment d(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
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
                if (str.equals("end")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 3317767:
                if (str.equals("left")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 108511772:
                if (str.equals("right")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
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
        o.d("WebvttCueParser", "Invalid alignment value: " + str);
        return null;
    }

    public boolean a(v vVar, e.b bVar, List<d> list) {
        String k = vVar.k();
        if (k == null) {
            return false;
        }
        Matcher matcher = f10561b.matcher(k);
        if (matcher.matches()) {
            return a(null, matcher, vVar, bVar, this.f10563a, list);
        }
        String k2 = vVar.k();
        if (k2 == null) {
            return false;
        }
        Matcher matcher2 = f10561b.matcher(k2);
        if (matcher2.matches()) {
            return a(k.trim(), matcher2, vVar, bVar, this.f10563a, list);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(String str) {
        char c2;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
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
                if (str.equals("end")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 109757538:
                if (str.equals("start")) {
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
        o.d("WebvttCueParser", "Invalid anchor value: " + str);
        return Integer.MIN_VALUE;
    }

    public static void a(String str, e.b bVar) {
        Matcher matcher = f10562c.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    b(group2, bVar);
                } else if ("align".equals(group)) {
                    bVar.a(d(group2));
                } else if (PictureConfig.EXTRA_POSITION.equals(group)) {
                    c(group2, bVar);
                } else if ("size".equals(group)) {
                    bVar.c(h.a(group2));
                } else {
                    o.d("WebvttCueParser", "Unknown cue setting " + group + ":" + group2);
                }
            } catch (NumberFormatException unused) {
                o.d("WebvttCueParser", "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    public static boolean b(String str) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == 98) {
            if (str.equals(e.e.a.a.d.c.b.n)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode == 99) {
            if (str.equals("c")) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode == 105) {
            if (str.equals("i")) {
                c2 = 2;
            }
            c2 = 65535;
        } else if (hashCode == 3314158) {
            if (str.equals("lang")) {
                c2 = 3;
            }
            c2 = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str.equals("v")) {
                c2 = 5;
            }
            c2 = 65535;
        } else {
            if (str.equals("u")) {
                c2 = 4;
            }
            c2 = 65535;
        }
        return c2 == 0 || c2 == 1 || c2 == 2 || c2 == 3 || c2 == 4 || c2 == 5;
    }

    /* compiled from: WebvttCueParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: e  reason: collision with root package name */
        public static final String[] f10564e = new String[0];

        /* renamed from: a  reason: collision with root package name */
        public final String f10565a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10566b;

        /* renamed from: c  reason: collision with root package name */
        public final String f10567c;

        /* renamed from: d  reason: collision with root package name */
        public final String[] f10568d;

        public a(String str, int i2, String str2, String[] strArr) {
            this.f10566b = i2;
            this.f10565a = str;
            this.f10567c = str2;
            this.f10568d = strArr;
        }

        public static a a(String str, int i2) {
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
            String[] a2 = i0.a(trim, "\\.");
            String str3 = a2[0];
            if (a2.length > 1) {
                strArr = (String[]) Arrays.copyOfRange(a2, 1, a2.length);
            } else {
                strArr = f10564e;
            }
            return new a(str3, i2, str2, strArr);
        }

        public static a a() {
            return new a("", 0, "", new String[0]);
        }
    }

    public static void a(String str, String str2, e.b bVar, List<d> list) {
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
                        spannableStringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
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
                                if (aVar.f10565a.equals(a2)) {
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

    public static boolean a(String str, Matcher matcher, v vVar, e.b bVar, StringBuilder sb, List<d> list) {
        try {
            bVar.b(h.b(matcher.group(1)));
            bVar.a(h.b(matcher.group(2)));
            a(matcher.group(3), bVar);
            sb.setLength(0);
            while (true) {
                String k = vVar.k();
                if (!TextUtils.isEmpty(k)) {
                    if (sb.length() > 0) {
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    }
                    sb.append(k.trim());
                } else {
                    a(str, sb.toString(), bVar, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            o.d("WebvttCueParser", "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    public static int a(String str, int i2) {
        int indexOf = str.indexOf(62, i2);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    public static void a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c2;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals("gt")) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode == 3464) {
            if (str.equals("lt")) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals("nbsp")) {
                c2 = 2;
            }
            c2 = 65535;
        } else {
            if (str.equals("amp")) {
                c2 = 3;
            }
            c2 = 65535;
        }
        if (c2 == 0) {
            spannableStringBuilder.append('<');
        } else if (c2 == 1) {
            spannableStringBuilder.append('>');
        } else if (c2 == 2) {
            spannableStringBuilder.append(' ');
        } else if (c2 != 3) {
            o.d("WebvttCueParser", "ignoring unsupported entity: '&" + str + ";'");
        } else {
            spannableStringBuilder.append('&');
        }
    }

    public static void a(String str, a aVar, SpannableStringBuilder spannableStringBuilder, List<d> list, List<b> list2) {
        char c2;
        int i2 = aVar.f10566b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.f10565a;
        int hashCode = str2.hashCode();
        if (hashCode == 0) {
            if (str2.equals("")) {
                c2 = 6;
            }
            c2 = 65535;
        } else if (hashCode == 105) {
            if (str2.equals("i")) {
                c2 = 1;
            }
            c2 = 65535;
        } else if (hashCode == 3314158) {
            if (str2.equals("lang")) {
                c2 = 4;
            }
            c2 = 65535;
        } else if (hashCode == 98) {
            if (str2.equals(e.e.a.a.d.c.b.n)) {
                c2 = 0;
            }
            c2 = 65535;
        } else if (hashCode == 99) {
            if (str2.equals("c")) {
                c2 = 3;
            }
            c2 = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals("v")) {
                c2 = 5;
            }
            c2 = 65535;
        } else {
            if (str2.equals("u")) {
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
            a(spannableStringBuilder, list2.get(i3).f10570c, i2, length);
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, d dVar, int i2, int i3) {
        if (dVar != null) {
            if (dVar.f() != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(dVar.f()), i2, i3, 33);
            }
            if (dVar.j()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
            }
            if (dVar.k()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
            }
            if (dVar.i()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(dVar.b()), i2, i3, 33);
            }
            if (dVar.h()) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(dVar.a()), i2, i3, 33);
            }
            if (dVar.c() != null) {
                spannableStringBuilder.setSpan(new TypefaceSpan(dVar.c()), i2, i3, 33);
            }
            if (dVar.g() != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(dVar.g()), i2, i3, 33);
            }
            int e2 = dVar.e();
            if (e2 == 1) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) dVar.d(), true), i2, i3, 33);
            } else if (e2 == 2) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.d()), i2, i3, 33);
            } else if (e2 == 3) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.d() / 100.0f), i2, i3, 33);
            }
        }
    }

    public static String a(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return i0.b(trim, "[ \\.]")[0];
    }

    public static void a(List<d> list, String str, a aVar, List<b> list2) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            d dVar = list.get(i2);
            int a2 = dVar.a(str, aVar.f10565a, aVar.f10568d, aVar.f10567c);
            if (a2 > 0) {
                list2.add(new b(a2, dVar));
            }
        }
        Collections.sort(list2);
    }
}
