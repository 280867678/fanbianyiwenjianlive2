package com.google.android.exoplayer2.text.p216h;

import android.support.annotation.AbstractC0208af;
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
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.google.android.exoplayer2.text.p216h.C6657e;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.text.h.f */
/* loaded from: classes4.dex */
public final class C6660f {

    /* renamed from: a */
    public static final Pattern f21667a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    private static final Pattern f21668b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    private static final char f21669c = '<';

    /* renamed from: d */
    private static final char f21670d = '>';

    /* renamed from: e */
    private static final char f21671e = '/';

    /* renamed from: f */
    private static final char f21672f = '&';

    /* renamed from: g */
    private static final char f21673g = ';';

    /* renamed from: h */
    private static final char f21674h = ' ';

    /* renamed from: i */
    private static final String f21675i = "lt";

    /* renamed from: j */
    private static final String f21676j = "gt";

    /* renamed from: k */
    private static final String f21677k = "amp";

    /* renamed from: l */
    private static final String f21678l = "nbsp";

    /* renamed from: m */
    private static final String f21679m = "b";

    /* renamed from: n */
    private static final String f21680n = "i";

    /* renamed from: o */
    private static final String f21681o = "u";

    /* renamed from: p */
    private static final String f21682p = "c";

    /* renamed from: q */
    private static final String f21683q = "v";

    /* renamed from: r */
    private static final String f21684r = "lang";

    /* renamed from: s */
    private static final int f21685s = 1;

    /* renamed from: t */
    private static final int f21686t = 2;

    /* renamed from: u */
    private static final String f21687u = "WebvttCueParser";

    /* renamed from: v */
    private final StringBuilder f21688v = new StringBuilder();

    /* renamed from: a */
    public boolean m48481a(C6836r rVar, C6657e.C6659a aVar, List<C6654d> list) {
        String E = rVar.m47608E();
        if (E == null) {
            return false;
        }
        Matcher matcher = f21667a.matcher(E);
        if (matcher.matches()) {
            return m48474a(null, matcher, rVar, aVar, this.f21688v, list);
        }
        String E2 = rVar.m47608E();
        if (E2 == null) {
            return false;
        }
        Matcher matcher2 = f21667a.matcher(E2);
        if (matcher2.matches()) {
            return m48474a(E.trim(), matcher2, rVar, aVar, this.f21688v, list);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m48477a(String str, C6657e.C6659a aVar) {
        Matcher matcher = f21668b.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            try {
                if ("line".equals(group)) {
                    m48471b(group2, aVar);
                } else if ("align".equals(group)) {
                    aVar.m48491a(m48472b(group2));
                } else if (C16398a.f51281O.equals(group)) {
                    m48469c(group2, aVar);
                } else if ("size".equals(group)) {
                    aVar.m48484c(C6664h.m48457b(group2));
                } else {
                    Log.w(f21687u, "Unknown cue setting " + group + C16737c.f52579I + group2);
                }
            } catch (NumberFormatException unused) {
                Log.w(f21687u, "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m48475a(String str, String str2, C6657e.C6659a aVar, List<C6654d> list) {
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
                    m48478a(str2.substring(i, indexOf), spannableStringBuilder);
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
                int i2 = i + 1;
                if (i2 < str2.length()) {
                    int i3 = 1;
                    boolean z = str2.charAt(i2) == '/';
                    i2 = m48479a(str2, i2);
                    int i4 = i2 - 2;
                    boolean z2 = str2.charAt(i4) == '/';
                    if (z) {
                        i3 = 2;
                    }
                    int i5 = i + i3;
                    if (!z2) {
                        i4 = i2 - 1;
                    }
                    String substring = str2.substring(i5, i4);
                    String d = m48468d(substring);
                    if (d != null && m48470c(d)) {
                        if (z) {
                            while (!arrayDeque.isEmpty()) {
                                C6661a aVar2 = (C6661a) arrayDeque.pop();
                                m48476a(str, aVar2, spannableStringBuilder, list, arrayList);
                                if (aVar2.f21690a.equals(d)) {
                                    break;
                                }
                            }
                        } else if (!z2) {
                            arrayDeque.push(C6661a.m48466a(substring, spannableStringBuilder.length()));
                        }
                    }
                }
                i = i2;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m48476a(str, (C6661a) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        m48476a(str, C6661a.m48467a(), spannableStringBuilder, list, arrayList);
        aVar.m48490a(spannableStringBuilder);
    }

    /* renamed from: a */
    private static boolean m48474a(String str, Matcher matcher, C6836r rVar, C6657e.C6659a aVar, StringBuilder sb, List<C6654d> list) {
        try {
            aVar.m48492a(C6664h.m48459a(matcher.group(1))).m48486b(C6664h.m48459a(matcher.group(2)));
            m48477a(matcher.group(3), aVar);
            sb.setLength(0);
            while (true) {
                String E = rVar.m47608E();
                if (!TextUtils.isEmpty(E)) {
                    if (sb.length() > 0) {
                        sb.append("\n");
                    }
                    sb.append(E.trim());
                } else {
                    m48475a(str, sb.toString(), aVar, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(f21687u, "Skipping cue with bad header: " + matcher.group());
            return false;
        }
    }

    /* renamed from: b */
    private static void m48471b(String str, C6657e.C6659a aVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.m48487b(m48480a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.m48487b(Integer.MIN_VALUE);
        }
        if (str.endsWith("%")) {
            aVar.m48494a(C6664h.m48457b(str)).m48493a(0);
            return;
        }
        int parseInt = Integer.parseInt(str);
        if (parseInt < 0) {
            parseInt--;
        }
        aVar.m48494a(parseInt).m48493a(1);
    }

    /* renamed from: c */
    private static void m48469c(String str, C6657e.C6659a aVar) throws NumberFormatException {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            aVar.m48483c(m48480a(str.substring(indexOf + 1)));
            str = str.substring(0, indexOf);
        } else {
            aVar.m48483c(Integer.MIN_VALUE);
        }
        aVar.m48488b(C6664h.m48457b(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static int m48480a(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(C6639b.f21501J)) {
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
                if (str.equals(C6639b.f21504M)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals(C6639b.f21503L)) {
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
        Log.w(f21687u, "Invalid anchor value: " + str);
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    private static Layout.Alignment m48472b(String str) {
        char c;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(C6639b.f21501J)) {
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
                if (str.equals(C6639b.f21504M)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3317767:
                if (str.equals(C6639b.f21500I)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 108511772:
                if (str.equals(C6639b.f21502K)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 109757538:
                if (str.equals(C6639b.f21503L)) {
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
        Log.w(f21687u, "Invalid alignment value: " + str);
        return null;
    }

    /* renamed from: a */
    private static int m48479a(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: a */
    private static void m48478a(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 3309) {
            if (str.equals(f21676j)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3464) {
            if (str.equals(f21675i)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 96708) {
            if (hashCode == 3374865 && str.equals(f21678l)) {
                c = 2;
            }
            c = 65535;
        } else {
            if (str.equals(f21677k)) {
                c = 3;
            }
            c = 65535;
        }
        if (c == 0) {
            spannableStringBuilder.append('<');
        } else if (c == 1) {
            spannableStringBuilder.append('>');
        } else if (c == 2) {
            spannableStringBuilder.append(f21674h);
        } else if (c != 3) {
            Log.w(f21687u, "ignoring unsupported entity: '&" + str + ";'");
        } else {
            spannableStringBuilder.append('&');
        }
    }

    /* renamed from: c */
    private static boolean m48470c(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 98) {
            if (str.equals("b")) {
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
            if (str.equals(f21684r)) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str.equals(f21683q)) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str.equals(f21681o)) {
                c = 4;
            }
            c = 65535;
        }
        return c == 0 || c == 1 || c == 2 || c == 3 || c == 4 || c == 5;
    }

    /* renamed from: a */
    private static void m48476a(String str, C6661a aVar, SpannableStringBuilder spannableStringBuilder, List<C6654d> list, List<C6662b> list2) {
        char c;
        int i = aVar.f21691b;
        int length = spannableStringBuilder.length();
        String str2 = aVar.f21690a;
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
            if (str2.equals(f21684r)) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode == 98) {
            if (str2.equals("b")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str2.equals("c")) {
                c = 3;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals(f21683q)) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str2.equals(f21681o)) {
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
        m48473a(list, str, aVar, list2);
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            m48482a(spannableStringBuilder, list2.get(i2).f21695b, i, length);
        }
    }

    /* renamed from: a */
    private static void m48482a(SpannableStringBuilder spannableStringBuilder, C6654d dVar, int i, int i2) {
        if (dVar != null) {
            if (dVar.m48514b() != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(dVar.m48514b()), i, i2, 33);
            }
            if (dVar.m48510c()) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
            }
            if (dVar.m48507d()) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
            }
            if (dVar.m48502g()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(dVar.m48503f()), i, i2, 33);
            }
            if (dVar.m48500i()) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(dVar.m48501h()), i, i2, 33);
            }
            if (dVar.m48504e() != null) {
                spannableStringBuilder.setSpan(new TypefaceSpan(dVar.m48504e()), i, i2, 33);
            }
            if (dVar.m48499j() != null) {
                spannableStringBuilder.setSpan(new AlignmentSpan.Standard(dVar.m48499j()), i, i2, 33);
            }
            int k = dVar.m48498k();
            if (k == 1) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) dVar.m48497l(), true), i, i2, 33);
            } else if (k == 2) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.m48497l()), i, i2, 33);
            } else if (k == 3) {
                spannableStringBuilder.setSpan(new RelativeSizeSpan(dVar.m48497l() / 100.0f), i, i2, 33);
            }
        }
    }

    /* renamed from: d */
    private static String m48468d(String str) {
        String trim = str.trim();
        if (trim.isEmpty()) {
            return null;
        }
        return C6812ad.m47749b(trim, "[ \\.]")[0];
    }

    /* renamed from: a */
    private static void m48473a(List<C6654d> list, String str, C6661a aVar, List<C6662b> list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C6654d dVar = list.get(i);
            int a = dVar.m48518a(str, aVar.f21690a, aVar.f21693d, aVar.f21692c);
            if (a > 0) {
                list2.add(new C6662b(a, dVar));
            }
        }
        Collections.sort(list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.h.f$b */
    /* loaded from: classes4.dex */
    public static final class C6662b implements Comparable<C6662b> {

        /* renamed from: a */
        public final int f21694a;

        /* renamed from: b */
        public final C6654d f21695b;

        public C6662b(int i, C6654d dVar) {
            this.f21694a = i;
            this.f21695b = dVar;
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6662b bVar) {
            return this.f21694a - bVar.f21694a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.text.h.f$a */
    /* loaded from: classes4.dex */
    public static final class C6661a {

        /* renamed from: e */
        private static final String[] f21689e = new String[0];

        /* renamed from: a */
        public final String f21690a;

        /* renamed from: b */
        public final int f21691b;

        /* renamed from: c */
        public final String f21692c;

        /* renamed from: d */
        public final String[] f21693d;

        private C6661a(String str, int i, String str2, String[] strArr) {
            this.f21691b = i;
            this.f21690a = str;
            this.f21692c = str2;
            this.f21693d = strArr;
        }

        /* renamed from: a */
        public static C6661a m48466a(String str, int i) {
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
            String[] a = C6812ad.m47775a(trim, "\\.");
            String str3 = a[0];
            if (a.length > 1) {
                strArr = (String[]) Arrays.copyOfRange(a, 1, a.length);
            } else {
                strArr = f21689e;
            }
            return new C6661a(str3, i, str2, strArr);
        }

        /* renamed from: a */
        public static C6661a m48467a() {
            return new C6661a("", 0, "", new String[0]);
        }
    }
}
