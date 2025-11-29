package p063c.p118i.p119a.p120a.p154n2.p163v;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2338a;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2339b;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2340c;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.n2.v.h */
/* loaded from: classes.dex */
public final class C2368h {

    /* renamed from: a */
    public static final Pattern f10161a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    private static final Pattern f10162b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    private static final Map<String, Integer> f10163c;

    /* renamed from: d */
    private static final Map<String, Integer> f10164d;

    /* renamed from: c.i.a.a.n2.v.h$b */
    /* loaded from: classes.dex */
    public static class C2370b {

        /* renamed from: a */
        private static final Comparator<C2370b> f10165a = C2361a.f10134a;

        /* renamed from: b */
        private final C2371c f10166b;

        /* renamed from: c */
        private final int f10167c;

        private C2370b(C2371c c2371c, int i) {
            this.f10166b = c2371c;
            this.f10167c = i;
        }
    }

    /* renamed from: c.i.a.a.n2.v.h$c */
    /* loaded from: classes.dex */
    public static final class C2371c {

        /* renamed from: a */
        public final String f10168a;

        /* renamed from: b */
        public final int f10169b;

        /* renamed from: c */
        public final String f10170c;

        /* renamed from: d */
        public final Set<String> f10171d;

        private C2371c(String str, int i, String str2, Set<String> set) {
            this.f10169b = i;
            this.f10168a = str;
            this.f10170c = str2;
            this.f10171d = set;
        }

        /* renamed from: a */
        public static C2371c m11475a(String str, int i) {
            String str2;
            String trim = str.trim();
            C2427f.m11762a(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] m11921N0 = C2458p0.m11921N0(trim, "\\.");
            String str3 = m11921N0[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < m11921N0.length; i2++) {
                hashSet.add(m11921N0[i2]);
            }
            return new C2371c(str3, i, str2, hashSet);
        }

        /* renamed from: b */
        public static C2371c m11476b() {
            return new C2371c("", 0, "", Collections.emptySet());
        }
    }

    /* renamed from: c.i.a.a.n2.v.h$d */
    /* loaded from: classes.dex */
    public static final class C2372d implements Comparable<C2372d> {

        /* renamed from: a */
        public final int f10172a;

        /* renamed from: b */
        public final C2366f f10173b;

        public C2372d(int i, C2366f c2366f) {
            this.f10172a = i;
            this.f10173b = c2366f;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2372d c2372d) {
            return Integer.compare(this.f10172a, c2372d.f10172a);
        }
    }

    /* renamed from: c.i.a.a.n2.v.h$e */
    /* loaded from: classes.dex */
    public static final class C2373e {

        /* renamed from: c */
        public CharSequence f10176c;

        /* renamed from: a */
        public long f10174a = 0;

        /* renamed from: b */
        public long f10175b = 0;

        /* renamed from: d */
        public int f10177d = 2;

        /* renamed from: e */
        public float f10178e = -3.4028235E38f;

        /* renamed from: f */
        public int f10179f = 1;

        /* renamed from: g */
        public int f10180g = 0;

        /* renamed from: h */
        public float f10181h = -3.4028235E38f;

        /* renamed from: i */
        public int f10182i = Integer.MIN_VALUE;

        /* renamed from: j */
        public float f10183j = 1.0f;

        /* renamed from: k */
        public int f10184k = Integer.MIN_VALUE;

        /* renamed from: b */
        private static float m11478b(float f, int i) {
            int i2 = (f > (-3.4028235E38f) ? 1 : (f == (-3.4028235E38f) ? 0 : -1));
            if (i2 == 0 || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return i2 != 0 ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: c */
        private static Layout.Alignment m11479c(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb = new StringBuilder(34);
                            sb.append("Unknown textAlignment: ");
                            sb.append(i);
                            C2467u.m12054h("WebvttCueParser", sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: d */
        private static float m11480d(int i, float f) {
            if (i != 0) {
                if (i == 1) {
                    return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
                } else if (i != 2) {
                    throw new IllegalStateException(String.valueOf(i));
                } else {
                    return f;
                }
            }
            return 1.0f - f;
        }

        /* renamed from: e */
        private static float m11481e(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: f */
        private static int m11482f(int i) {
            if (i != 1) {
                if (i == 3) {
                    return 2;
                }
                if (i == 4) {
                    return 0;
                }
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        /* renamed from: a */
        public C2367g mo8711a() {
            return new C2367g(mo8712g().mo8570a(), this.f10174a, this.f10175b);
        }

        /* renamed from: g */
        public C2296c.C2298b mo8712g() {
            float f = this.f10181h;
            if (f == -3.4028235E38f) {
                f = m11481e(this.f10177d);
            }
            int i = this.f10182i;
            if (i == Integer.MIN_VALUE) {
                i = m11482f(this.f10177d);
            }
            C2296c.C2298b mo8585p = new C2296c.C2298b().mo8583n(m11479c(this.f10177d)).mo8577h(m11478b(this.f10178e, this.f10179f), this.f10179f).mo8578i(this.f10180g).mo8579j(f).mo8580k(i).mo8581l(Math.min(this.f10183j, m11480d(i, f))).mo8585p(this.f10184k);
            CharSequence charSequence = this.f10176c;
            if (charSequence != null) {
                mo8585p.mo8582m(charSequence);
            }
            return mo8585p;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f10163c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f10164d = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m11448a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i, int i2) {
        Object foregroundColorSpan;
        for (String str : set) {
            Map<String, Integer> map = f10163c;
            if (map.containsKey(str)) {
                foregroundColorSpan = new ForegroundColorSpan(map.get(str).intValue());
            } else {
                Map<String, Integer> map2 = f10164d;
                if (map2.containsKey(str)) {
                    foregroundColorSpan = new BackgroundColorSpan(map2.get(str).intValue());
                }
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, i, i2, 33);
        }
    }

    /* renamed from: b */
    private static void m11449b(String str, SpannableStringBuilder spannableStringBuilder) {
        char c;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 3309:
                if (str.equals("gt")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3464:
                if (str.equals("lt")) {
                    c2 = 1;
                    break;
                }
                break;
            case 96708:
                if (str.equals("amp")) {
                    c2 = 2;
                    break;
                }
                break;
            case 3374865:
                if (str.equals("nbsp")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                c = '>';
                break;
            case 1:
                c = '<';
                break;
            case 2:
                c = '&';
                break;
            case 3:
                c = ' ';
                break;
            default:
                StringBuilder sb = new StringBuilder(str.length() + 33);
                sb.append("ignoring unsupported entity: '&");
                sb.append(str);
                sb.append(";'");
                C2467u.m12054h("WebvttCueParser", sb.toString());
                return;
        }
        spannableStringBuilder.append(c);
    }

    /* renamed from: c */
    private static void m11450c(SpannableStringBuilder spannableStringBuilder, String str, C2371c c2371c, List<C2370b> list, List<C2366f> list2) {
        int m11456i = m11456i(list2, str, c2371c);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, C2370b.f10165a);
        int i = c2371c.f10169b;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ("rt".equals(((C2370b) arrayList.get(i3)).f10166b.f10168a)) {
                C2370b c2370b = (C2370b) arrayList.get(i3);
                int m11454g = m11454g(m11456i(list2, str, c2370b.f10166b), m11456i, 1);
                int i4 = c2370b.f10166b.f10169b - i2;
                int i5 = c2370b.f10167c - i2;
                CharSequence subSequence = spannableStringBuilder.subSequence(i4, i5);
                spannableStringBuilder.delete(i4, i5);
                spannableStringBuilder.setSpan(new C2339b(subSequence.toString(), m11454g), i, i4, 33);
                i2 += subSequence.length();
                i = i4;
            }
        }
    }

    /* renamed from: d */
    private static void m11451d(String str, C2371c c2371c, List<C2370b> list, SpannableStringBuilder spannableStringBuilder, List<C2366f> list2) {
        Object styleSpan;
        int i = c2371c.f10169b;
        int length = spannableStringBuilder.length();
        String str2 = c2371c.f10168a;
        str2.hashCode();
        char c = 65535;
        switch (str2.hashCode()) {
            case 0:
                if (str2.equals("")) {
                    c = 0;
                    break;
                }
                break;
            case 98:
                if (str2.equals("b")) {
                    c = 1;
                    break;
                }
                break;
            case 99:
                if (str2.equals(C6448am.f23977aF)) {
                    c = 2;
                    break;
                }
                break;
            case 105:
                if (str2.equals(C6448am.f23974aC)) {
                    c = 3;
                    break;
                }
                break;
            case 117:
                if (str2.equals(C6448am.f23978aG)) {
                    c = 4;
                    break;
                }
                break;
            case 118:
                if (str2.equals(C6448am.f23976aE)) {
                    c = 5;
                    break;
                }
                break;
            case 3314158:
                if (str2.equals("lang")) {
                    c = 6;
                    break;
                }
                break;
            case 3511770:
                if (str2.equals("ruby")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
            case 6:
                break;
            case 1:
                styleSpan = new StyleSpan(1);
                spannableStringBuilder.setSpan(styleSpan, i, length, 33);
                break;
            case 2:
                m11448a(spannableStringBuilder, c2371c.f10171d, i, length);
                break;
            case 3:
                styleSpan = new StyleSpan(2);
                spannableStringBuilder.setSpan(styleSpan, i, length, 33);
                break;
            case 4:
                styleSpan = new UnderlineSpan();
                spannableStringBuilder.setSpan(styleSpan, i, length, 33);
                break;
            case 7:
                m11450c(spannableStringBuilder, str, c2371c, list, list2);
                break;
            default:
                return;
        }
        List<C2372d> m11455h = m11455h(list2, str, c2371c);
        for (int i2 = 0; i2 < m11455h.size(); i2++) {
            m11452e(spannableStringBuilder, m11455h.get(i2).f10173b, i, length);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m11452e(SpannableStringBuilder spannableStringBuilder, C2366f c2366f, int i, int i2) {
        Object absoluteSizeSpan;
        if (c2366f == null) {
            return;
        }
        if (c2366f.mo8692i() != -1) {
            C2340c.m11282a(spannableStringBuilder, new StyleSpan(c2366f.mo8692i()), i, i2, 33);
        }
        if (c2366f.mo8695l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2366f.mo8696m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2366f.mo8694k()) {
            C2340c.m11282a(spannableStringBuilder, new ForegroundColorSpan(c2366f.mo8686c()), i, i2, 33);
        }
        if (c2366f.mo8693j()) {
            C2340c.m11282a(spannableStringBuilder, new BackgroundColorSpan(c2366f.mo8684a()), i, i2, 33);
        }
        if (c2366f.mo8687d() != null) {
            C2340c.m11282a(spannableStringBuilder, new TypefaceSpan(c2366f.mo8687d()), i, i2, 33);
        }
        int mo8689f = c2366f.mo8689f();
        if (mo8689f == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) c2366f.mo8688e(), true);
        } else if (mo8689f != 2) {
            if (mo8689f == 3) {
                absoluteSizeSpan = new RelativeSizeSpan(c2366f.mo8688e() / 100.0f);
            }
            if (c2366f.mo8685b()) {
                return;
            }
            spannableStringBuilder.setSpan(new C2338a(), i, i2, 33);
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(c2366f.mo8688e());
        }
        C2340c.m11282a(spannableStringBuilder, absoluteSizeSpan, i, i2, 33);
        if (c2366f.mo8685b()) {
        }
    }

    /* renamed from: f */
    private static int m11453f(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: g */
    private static int m11454g(int i, int i2, int i3) {
        if (i != -1) {
            return i;
        }
        if (i2 != -1) {
            return i2;
        }
        if (i3 == -1) {
            throw new IllegalArgumentException();
        }
        return i3;
    }

    /* renamed from: h */
    private static List<C2372d> m11455h(List<C2366f> list, String str, C2371c c2371c) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            C2366f c2366f = list.get(i);
            int mo8691h = c2366f.mo8691h(str, c2371c.f10168a, c2371c.f10171d, c2371c.f10170c);
            if (mo8691h > 0) {
                arrayList.add(new C2372d(mo8691h, c2366f));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    private static int m11456i(List<C2366f> list, String str, C2371c c2371c) {
        List<C2372d> m11455h = m11455h(list, str, c2371c);
        for (int i = 0; i < m11455h.size(); i++) {
            C2366f c2366f = m11455h.get(i).f10173b;
            if (c2366f.mo8690g() != -1) {
                return c2366f.mo8690g();
            }
        }
        return -1;
    }

    /* renamed from: j */
    private static String m11457j(String str) {
        String trim = str.trim();
        C2427f.m11762a(!trim.isEmpty());
        return C2458p0.m11923O0(trim, "[ \\.]")[0];
    }

    /* renamed from: k */
    private static boolean m11458k(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 98:
                if (str.equals("b")) {
                    c = 0;
                    break;
                }
                break;
            case 99:
                if (str.equals(C6448am.f23977aF)) {
                    c = 1;
                    break;
                }
                break;
            case 105:
                if (str.equals(C6448am.f23974aC)) {
                    c = 2;
                    break;
                }
                break;
            case 117:
                if (str.equals(C6448am.f23978aG)) {
                    c = 3;
                    break;
                }
                break;
            case 118:
                if (str.equals(C6448am.f23976aE)) {
                    c = 4;
                    break;
                }
                break;
            case 3650:
                if (str.equals("rt")) {
                    c = 5;
                    break;
                }
                break;
            case 3314158:
                if (str.equals("lang")) {
                    c = 6;
                    break;
                }
                break;
            case 3511770:
                if (str.equals("ruby")) {
                    c = 7;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: l */
    public static C2296c m11459l(CharSequence charSequence) {
        C2373e c2373e = new C2373e();
        c2373e.f10176c = charSequence;
        return c2373e.mo8712g().mo8570a();
    }

    /* renamed from: m */
    public static C2367g m11460m(C2419b0 c2419b0, List<C2366f> list) {
        String mo8882p = c2419b0.mo8882p();
        if (mo8882p == null) {
            return null;
        }
        Pattern pattern = f10161a;
        Matcher matcher = pattern.matcher(mo8882p);
        if (matcher.matches()) {
            return m11461n(null, matcher, c2419b0, list);
        }
        String mo8882p2 = c2419b0.mo8882p();
        if (mo8882p2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(mo8882p2);
        if (!matcher2.matches()) {
            return null;
        }
        return m11461n(mo8882p.trim(), matcher2, c2419b0, list);
    }

    /* renamed from: n */
    private static C2367g m11461n(String str, Matcher matcher, C2419b0 c2419b0, List<C2366f> list) {
        C2373e c2373e = new C2373e();
        try {
            c2373e.f10174a = C2375j.m11491d((String) C2427f.m11766e(matcher.group(1)));
            c2373e.f10175b = C2375j.m11491d((String) C2427f.m11766e(matcher.group(2)));
            m11463p((String) C2427f.m11766e(matcher.group(3)), c2373e);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String mo8882p = c2419b0.mo8882p();
                if (TextUtils.isEmpty(mo8882p)) {
                    c2373e.f10176c = m11464q(str, sb.toString(), list);
                    return c2373e.mo8711a();
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(mo8882p.trim());
            }
        } catch (NumberFormatException unused) {
            String valueOf = String.valueOf(matcher.group());
            C2467u.m12054h("WebvttCueParser", valueOf.length() != 0 ? "Skipping cue with bad header: ".concat(valueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* renamed from: o */
    public static C2296c.C2298b m11462o(String str) {
        C2373e c2373e = new C2373e();
        m11463p(str, c2373e);
        return c2373e.mo8712g();
    }

    /* renamed from: p */
    private static void m11463p(String str, C2373e c2373e) {
        Matcher matcher = f10162b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C2427f.m11766e(matcher.group(1));
            String str3 = (String) C2427f.m11766e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m11466s(str3, c2373e);
                } else if ("align".equals(str2)) {
                    c2373e.f10177d = m11469v(str3);
                } else if ("position".equals(str2)) {
                    m11468u(str3, c2373e);
                } else if ("size".equals(str2)) {
                    c2373e.f10183j = C2375j.m11490c(str3);
                } else if ("vertical".equals(str2)) {
                    c2373e.f10184k = m11470w(str3);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(":");
                    sb.append(str3);
                    C2467u.m12054h("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                String valueOf = String.valueOf(matcher.group());
                C2467u.m12054h("WebvttCueParser", valueOf.length() != 0 ? "Skipping bad cue setting: ".concat(valueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* renamed from: q */
    public static SpannedString m11464q(String str, String str2, List<C2366f> list) {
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
                    m11449b(str2.substring(i, indexOf), spannableStringBuilder);
                    if (indexOf == indexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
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
                    i2 = m11453f(str2, i2);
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
                    if (!substring.trim().isEmpty()) {
                        String m11457j = m11457j(substring);
                        if (m11458k(m11457j)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    C2371c c2371c = (C2371c) arrayDeque.pop();
                                    m11451d(str, c2371c, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new C2370b(c2371c, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (c2371c.f10168a.equals(m11457j)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(C2371c.m11475a(substring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m11451d(str, (C2371c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m11451d(str, C2371c.m11476b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: r */
    private static int m11465r(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 1;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 2;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 0;
            default:
                C2467u.m12054h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: s */
    private static void m11466s(String str, C2373e c2373e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c2373e.f10180g = m11465r(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c2373e.f10178e = C2375j.m11490c(str);
            c2373e.f10179f = 0;
            return;
        }
        c2373e.f10178e = Integer.parseInt(str);
        c2373e.f10179f = 1;
    }

    /* renamed from: t */
    private static int m11467t(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1842484672:
                if (str.equals("line-left")) {
                    c = 0;
                    break;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 1;
                    break;
                }
                break;
            case -1276788989:
                if (str.equals("line-right")) {
                    c = 2;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 3;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 4;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 5:
                return 0;
            case 1:
            case 3:
                return 1;
            case 2:
            case 4:
                return 2;
            default:
                C2467u.m12054h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: u */
    private static void m11468u(String str, C2373e c2373e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c2373e.f10182i = m11467t(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        c2373e.f10181h = C2375j.m11490c(str);
    }

    /* renamed from: v */
    private static int m11469v(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -1074341483:
                if (str.equals("middle")) {
                    c = 1;
                    break;
                }
                break;
            case 100571:
                if (str.equals("end")) {
                    c = 2;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c = 3;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c = 4;
                    break;
                }
                break;
            case 109757538:
                if (str.equals("start")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 1;
            default:
                C2467u.m12054h("WebvttCueParser", str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    /* renamed from: w */
    private static int m11470w(String str) {
        str.hashCode();
        if (!str.equals("lr")) {
            if (str.equals("rl")) {
                return 1;
            }
            C2467u.m12054h("WebvttCueParser", str.length() != 0 ? "Invalid 'vertical' value: ".concat(str) : new String("Invalid 'vertical' value: "));
            return Integer.MIN_VALUE;
        }
        return 2;
    }
}
