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
import com.umeng.analytics.pro.C6475am;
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
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2356a;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2357b;
import p063c.p118i.p119a.p120a.p154n2.p158q.C2358c;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.n2.v.h */
/* loaded from: classes.dex */
public final class C2386h {

    /* renamed from: a */
    public static final Pattern f10167a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    private static final Pattern f10168b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    private static final Map<String, Integer> f10169c;

    /* renamed from: d */
    private static final Map<String, Integer> f10170d;

    /* renamed from: c.i.a.a.n2.v.h$b */
    /* loaded from: classes.dex */
    public static class C2388b {

        /* renamed from: a */
        private static final Comparator<C2388b> f10171a = C2379a.f10140a;

        /* renamed from: b */
        private final C2389c f10172b;

        /* renamed from: c */
        private final int f10173c;

        private C2388b(C2389c c2389c, int i) {
            this.f10172b = c2389c;
            this.f10173c = i;
        }
    }

    /* renamed from: c.i.a.a.n2.v.h$c */
    /* loaded from: classes.dex */
    public static final class C2389c {

        /* renamed from: a */
        public final String f10174a;

        /* renamed from: b */
        public final int f10175b;

        /* renamed from: c */
        public final String f10176c;

        /* renamed from: d */
        public final Set<String> f10177d;

        private C2389c(String str, int i, String str2, Set<String> set) {
            this.f10175b = i;
            this.f10174a = str;
            this.f10176c = str2;
            this.f10177d = set;
        }

        /* renamed from: a */
        public static C2389c m17807a(String str, int i) {
            String str2;
            String trim = str.trim();
            C2445f.m17564a(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] m17428N0 = C2476p0.m17428N0(trim, "\\.");
            String str3 = m17428N0[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < m17428N0.length; i2++) {
                hashSet.add(m17428N0[i2]);
            }
            return new C2389c(str3, i, str2, hashSet);
        }

        /* renamed from: b */
        public static C2389c m17806b() {
            return new C2389c("", 0, "", Collections.emptySet());
        }
    }

    /* renamed from: c.i.a.a.n2.v.h$d */
    /* loaded from: classes.dex */
    public static final class C2390d implements Comparable<C2390d> {

        /* renamed from: a */
        public final int f10178a;

        /* renamed from: b */
        public final C2384f f10179b;

        public C2390d(int i, C2384f c2384f) {
            this.f10178a = i;
            this.f10179b = c2384f;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2390d c2390d) {
            return Integer.compare(this.f10178a, c2390d.f10178a);
        }
    }

    /* renamed from: c.i.a.a.n2.v.h$e */
    /* loaded from: classes.dex */
    public static final class C2391e {

        /* renamed from: c */
        public CharSequence f10182c;

        /* renamed from: a */
        public long f10180a = 0;

        /* renamed from: b */
        public long f10181b = 0;

        /* renamed from: d */
        public int f10183d = 2;

        /* renamed from: e */
        public float f10184e = -3.4028235E38f;

        /* renamed from: f */
        public int f10185f = 1;

        /* renamed from: g */
        public int f10186g = 0;

        /* renamed from: h */
        public float f10187h = -3.4028235E38f;

        /* renamed from: i */
        public int f10188i = Integer.MIN_VALUE;

        /* renamed from: j */
        public float f10189j = 1.0f;

        /* renamed from: k */
        public int f10190k = Integer.MIN_VALUE;

        /* renamed from: b */
        private static float m17803b(float f, int i) {
            int i2 = (f > (-3.4028235E38f) ? 1 : (f == (-3.4028235E38f) ? 0 : -1));
            if (i2 == 0 || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return i2 != 0 ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: c */
        private static Layout.Alignment m17802c(int i) {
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
                            C2485u.m17296h("WebvttCueParser", sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: d */
        private static float m17801d(int i, float f) {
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
        private static float m17800e(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: f */
        private static int m17799f(int i) {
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
        public C2385g m17804a() {
            return new C2385g(m17798g().m18141a(), this.f10180a, this.f10181b);
        }

        /* renamed from: g */
        public C2314c.C2316b m17798g() {
            float f = this.f10187h;
            if (f == -3.4028235E38f) {
                f = m17800e(this.f10183d);
            }
            int i = this.f10188i;
            if (i == Integer.MIN_VALUE) {
                i = m17799f(this.f10183d);
            }
            C2314c.C2316b m18126p = new C2314c.C2316b().m18128n(m17802c(this.f10183d)).m18134h(m17803b(this.f10184e, this.f10185f), this.f10185f).m18133i(this.f10186g).m18132j(f).m18131k(i).m18130l(Math.min(this.f10189j, m17801d(i, f))).m18126p(this.f10190k);
            CharSequence charSequence = this.f10182c;
            if (charSequence != null) {
                m18126p.m18129m(charSequence);
            }
            return m18126p;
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
        f10169c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f10170d = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m17834a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i, int i2) {
        Object foregroundColorSpan;
        for (String str : set) {
            Map<String, Integer> map = f10169c;
            if (map.containsKey(str)) {
                foregroundColorSpan = new ForegroundColorSpan(map.get(str).intValue());
            } else {
                Map<String, Integer> map2 = f10170d;
                if (map2.containsKey(str)) {
                    foregroundColorSpan = new BackgroundColorSpan(map2.get(str).intValue());
                }
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, i, i2, 33);
        }
    }

    /* renamed from: b */
    private static void m17833b(String str, SpannableStringBuilder spannableStringBuilder) {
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
                C2485u.m17296h("WebvttCueParser", sb.toString());
                return;
        }
        spannableStringBuilder.append(c);
    }

    /* renamed from: c */
    private static void m17832c(SpannableStringBuilder spannableStringBuilder, String str, C2389c c2389c, List<C2388b> list, List<C2384f> list2) {
        int m17826i = m17826i(list2, str, c2389c);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, C2388b.f10171a);
        int i = c2389c.f10175b;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ("rt".equals(((C2388b) arrayList.get(i3)).f10172b.f10174a)) {
                C2388b c2388b = (C2388b) arrayList.get(i3);
                int m17828g = m17828g(m17826i(list2, str, c2388b.f10172b), m17826i, 1);
                int i4 = c2388b.f10172b.f10175b - i2;
                int i5 = c2388b.f10173c - i2;
                CharSequence subSequence = spannableStringBuilder.subSequence(i4, i5);
                spannableStringBuilder.delete(i4, i5);
                spannableStringBuilder.setSpan(new C2357b(subSequence.toString(), m17828g), i, i4, 33);
                i2 += subSequence.length();
                i = i4;
            }
        }
    }

    /* renamed from: d */
    private static void m17831d(String str, C2389c c2389c, List<C2388b> list, SpannableStringBuilder spannableStringBuilder, List<C2384f> list2) {
        Object styleSpan;
        int i = c2389c.f10175b;
        int length = spannableStringBuilder.length();
        String str2 = c2389c.f10174a;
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
                if (str2.equals(C6475am.f26138aF)) {
                    c = 2;
                    break;
                }
                break;
            case 105:
                if (str2.equals(C6475am.f26135aC)) {
                    c = 3;
                    break;
                }
                break;
            case 117:
                if (str2.equals(C6475am.f26139aG)) {
                    c = 4;
                    break;
                }
                break;
            case 118:
                if (str2.equals(C6475am.f26137aE)) {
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
                m17834a(spannableStringBuilder, c2389c.f10177d, i, length);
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
                m17832c(spannableStringBuilder, str, c2389c, list, list2);
                break;
            default:
                return;
        }
        List<C2390d> m17827h = m17827h(list2, str, c2389c);
        for (int i2 = 0; i2 < m17827h.size(); i2++) {
            m17830e(spannableStringBuilder, m17827h.get(i2).f10179b, i, length);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m17830e(SpannableStringBuilder spannableStringBuilder, C2384f c2384f, int i, int i2) {
        Object absoluteSizeSpan;
        if (c2384f == null) {
            return;
        }
        if (c2384f.m17852i() != -1) {
            C2358c.m17975a(spannableStringBuilder, new StyleSpan(c2384f.m17852i()), i, i2, 33);
        }
        if (c2384f.m17849l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2384f.m17848m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2384f.m17850k()) {
            C2358c.m17975a(spannableStringBuilder, new ForegroundColorSpan(c2384f.m17858c()), i, i2, 33);
        }
        if (c2384f.m17851j()) {
            C2358c.m17975a(spannableStringBuilder, new BackgroundColorSpan(c2384f.m17860a()), i, i2, 33);
        }
        if (c2384f.m17857d() != null) {
            C2358c.m17975a(spannableStringBuilder, new TypefaceSpan(c2384f.m17857d()), i, i2, 33);
        }
        int m17855f = c2384f.m17855f();
        if (m17855f == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) c2384f.m17856e(), true);
        } else if (m17855f != 2) {
            if (m17855f == 3) {
                absoluteSizeSpan = new RelativeSizeSpan(c2384f.m17856e() / 100.0f);
            }
            if (c2384f.m17859b()) {
                return;
            }
            spannableStringBuilder.setSpan(new C2356a(), i, i2, 33);
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(c2384f.m17856e());
        }
        C2358c.m17975a(spannableStringBuilder, absoluteSizeSpan, i, i2, 33);
        if (c2384f.m17859b()) {
        }
    }

    /* renamed from: f */
    private static int m17829f(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: g */
    private static int m17828g(int i, int i2, int i3) {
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
    private static List<C2390d> m17827h(List<C2384f> list, String str, C2389c c2389c) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            C2384f c2384f = list.get(i);
            int m17853h = c2384f.m17853h(str, c2389c.f10174a, c2389c.f10177d, c2389c.f10176c);
            if (m17853h > 0) {
                arrayList.add(new C2390d(m17853h, c2384f));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    private static int m17826i(List<C2384f> list, String str, C2389c c2389c) {
        List<C2390d> m17827h = m17827h(list, str, c2389c);
        for (int i = 0; i < m17827h.size(); i++) {
            C2384f c2384f = m17827h.get(i).f10179b;
            if (c2384f.m17854g() != -1) {
                return c2384f.m17854g();
            }
        }
        return -1;
    }

    /* renamed from: j */
    private static String m17825j(String str) {
        String trim = str.trim();
        C2445f.m17564a(!trim.isEmpty());
        return C2476p0.m17426O0(trim, "[ \\.]")[0];
    }

    /* renamed from: k */
    private static boolean m17824k(String str) {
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
                if (str.equals(C6475am.f26138aF)) {
                    c = 1;
                    break;
                }
                break;
            case 105:
                if (str.equals(C6475am.f26135aC)) {
                    c = 2;
                    break;
                }
                break;
            case 117:
                if (str.equals(C6475am.f26139aG)) {
                    c = 3;
                    break;
                }
                break;
            case 118:
                if (str.equals(C6475am.f26137aE)) {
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
    public static C2314c m17823l(CharSequence charSequence) {
        C2391e c2391e = new C2391e();
        c2391e.f10182c = charSequence;
        return c2391e.m17798g().m18141a();
    }

    /* renamed from: m */
    public static C2385g m17822m(C2437b0 c2437b0, List<C2384f> list) {
        String m17592p = c2437b0.m17592p();
        if (m17592p == null) {
            return null;
        }
        Pattern pattern = f10167a;
        Matcher matcher = pattern.matcher(m17592p);
        if (matcher.matches()) {
            return m17821n(null, matcher, c2437b0, list);
        }
        String m17592p2 = c2437b0.m17592p();
        if (m17592p2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(m17592p2);
        if (!matcher2.matches()) {
            return null;
        }
        return m17821n(m17592p.trim(), matcher2, c2437b0, list);
    }

    /* renamed from: n */
    private static C2385g m17821n(String str, Matcher matcher, C2437b0 c2437b0, List<C2384f> list) {
        C2391e c2391e = new C2391e();
        try {
            c2391e.f10180a = C2393j.m17791d((String) C2445f.m17560e(matcher.group(1)));
            c2391e.f10181b = C2393j.m17791d((String) C2445f.m17560e(matcher.group(2)));
            m17819p((String) C2445f.m17560e(matcher.group(3)), c2391e);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String m17592p = c2437b0.m17592p();
                if (TextUtils.isEmpty(m17592p)) {
                    c2391e.f10182c = m17818q(str, sb.toString(), list);
                    return c2391e.m17804a();
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(m17592p.trim());
            }
        } catch (NumberFormatException unused) {
            String valueOf = String.valueOf(matcher.group());
            C2485u.m17296h("WebvttCueParser", valueOf.length() != 0 ? "Skipping cue with bad header: ".concat(valueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* renamed from: o */
    public static C2314c.C2316b m17820o(String str) {
        C2391e c2391e = new C2391e();
        m17819p(str, c2391e);
        return c2391e.m17798g();
    }

    /* renamed from: p */
    private static void m17819p(String str, C2391e c2391e) {
        Matcher matcher = f10168b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C2445f.m17560e(matcher.group(1));
            String str3 = (String) C2445f.m17560e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m17816s(str3, c2391e);
                } else if ("align".equals(str2)) {
                    c2391e.f10183d = m17813v(str3);
                } else if ("position".equals(str2)) {
                    m17814u(str3, c2391e);
                } else if ("size".equals(str2)) {
                    c2391e.f10189j = C2393j.m17792c(str3);
                } else if ("vertical".equals(str2)) {
                    c2391e.f10190k = m17812w(str3);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(":");
                    sb.append(str3);
                    C2485u.m17296h("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                String valueOf = String.valueOf(matcher.group());
                C2485u.m17296h("WebvttCueParser", valueOf.length() != 0 ? "Skipping bad cue setting: ".concat(valueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* renamed from: q */
    public static SpannedString m17818q(String str, String str2, List<C2384f> list) {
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
                    m17833b(str2.substring(i, indexOf), spannableStringBuilder);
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
                    i2 = m17829f(str2, i2);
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
                        String m17825j = m17825j(substring);
                        if (m17824k(m17825j)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    C2389c c2389c = (C2389c) arrayDeque.pop();
                                    m17831d(str, c2389c, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new C2388b(c2389c, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (c2389c.f10174a.equals(m17825j)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(C2389c.m17807a(substring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m17831d(str, (C2389c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m17831d(str, C2389c.m17806b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: r */
    private static int m17817r(String str) {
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
                C2485u.m17296h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: s */
    private static void m17816s(String str, C2391e c2391e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c2391e.f10186g = m17817r(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c2391e.f10184e = C2393j.m17792c(str);
            c2391e.f10185f = 0;
            return;
        }
        c2391e.f10184e = Integer.parseInt(str);
        c2391e.f10185f = 1;
    }

    /* renamed from: t */
    private static int m17815t(String str) {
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
                C2485u.m17296h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: u */
    private static void m17814u(String str, C2391e c2391e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c2391e.f10188i = m17815t(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        c2391e.f10187h = C2393j.m17792c(str);
    }

    /* renamed from: v */
    private static int m17813v(String str) {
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
                C2485u.m17296h("WebvttCueParser", str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    /* renamed from: w */
    private static int m17812w(String str) {
        str.hashCode();
        if (!str.equals("lr")) {
            if (str.equals("rl")) {
                return 1;
            }
            C2485u.m17296h("WebvttCueParser", str.length() != 0 ? "Invalid 'vertical' value: ".concat(str) : new String("Invalid 'vertical' value: "));
            return Integer.MIN_VALUE;
        }
        return 2;
    }
}
