package p063c.p120j.p121a.p122a.p156n2.p165v;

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
import com.umeng.analytics.pro.C6817am;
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
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p156n2.p160q.C2380a;
import p063c.p120j.p121a.p122a.p156n2.p160q.C2381b;
import p063c.p120j.p121a.p122a.p156n2.p160q.C2382c;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.n2.v.h */
/* loaded from: classes.dex */
public final class C2410h {

    /* renamed from: a */
    public static final Pattern f10195a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");

    /* renamed from: b */
    private static final Pattern f10196b = Pattern.compile("(\\S+?):(\\S+)");

    /* renamed from: c */
    private static final Map<String, Integer> f10197c;

    /* renamed from: d */
    private static final Map<String, Integer> f10198d;

    /* renamed from: c.j.a.a.n2.v.h$b */
    /* loaded from: classes.dex */
    public static class C2412b {

        /* renamed from: a */
        private static final Comparator<C2412b> f10199a = C2403a.f10168a;

        /* renamed from: b */
        private final C2413c f10200b;

        /* renamed from: c */
        private final int f10201c;

        private C2412b(C2413c c2413c, int i) {
            this.f10200b = c2413c;
            this.f10201c = i;
        }
    }

    /* renamed from: c.j.a.a.n2.v.h$c */
    /* loaded from: classes.dex */
    public static final class C2413c {

        /* renamed from: a */
        public final String f10202a;

        /* renamed from: b */
        public final int f10203b;

        /* renamed from: c */
        public final String f10204c;

        /* renamed from: d */
        public final Set<String> f10205d;

        private C2413c(String str, int i, String str2, Set<String> set) {
            this.f10203b = i;
            this.f10202a = str;
            this.f10204c = str2;
            this.f10205d = set;
        }

        /* renamed from: a */
        public static C2413c m18814a(String str, int i) {
            String str2;
            String trim = str.trim();
            C2469f.m18571a(!trim.isEmpty());
            int indexOf = trim.indexOf(" ");
            if (indexOf == -1) {
                str2 = "";
            } else {
                String trim2 = trim.substring(indexOf).trim();
                trim = trim.substring(0, indexOf);
                str2 = trim2;
            }
            String[] m18435N0 = C2500p0.m18435N0(trim, "\\.");
            String str3 = m18435N0[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < m18435N0.length; i2++) {
                hashSet.add(m18435N0[i2]);
            }
            return new C2413c(str3, i, str2, hashSet);
        }

        /* renamed from: b */
        public static C2413c m18813b() {
            return new C2413c("", 0, "", Collections.emptySet());
        }
    }

    /* renamed from: c.j.a.a.n2.v.h$d */
    /* loaded from: classes.dex */
    public static final class C2414d implements Comparable<C2414d> {

        /* renamed from: a */
        public final int f10206a;

        /* renamed from: b */
        public final C2408f f10207b;

        public C2414d(int i, C2408f c2408f) {
            this.f10206a = i;
            this.f10207b = c2408f;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2414d c2414d) {
            return Integer.compare(this.f10206a, c2414d.f10206a);
        }
    }

    /* renamed from: c.j.a.a.n2.v.h$e */
    /* loaded from: classes.dex */
    public static final class C2415e {

        /* renamed from: c */
        public CharSequence f10210c;

        /* renamed from: a */
        public long f10208a = 0;

        /* renamed from: b */
        public long f10209b = 0;

        /* renamed from: d */
        public int f10211d = 2;

        /* renamed from: e */
        public float f10212e = -3.4028235E38f;

        /* renamed from: f */
        public int f10213f = 1;

        /* renamed from: g */
        public int f10214g = 0;

        /* renamed from: h */
        public float f10215h = -3.4028235E38f;

        /* renamed from: i */
        public int f10216i = Integer.MIN_VALUE;

        /* renamed from: j */
        public float f10217j = 1.0f;

        /* renamed from: k */
        public int f10218k = Integer.MIN_VALUE;

        /* renamed from: b */
        private static float m18810b(float f, int i) {
            int i2 = (f > (-3.4028235E38f) ? 1 : (f == (-3.4028235E38f) ? 0 : -1));
            if (i2 == 0 || i != 0 || (f >= 0.0f && f <= 1.0f)) {
                return i2 != 0 ? f : i == 0 ? 1.0f : -3.4028235E38f;
            }
            return 1.0f;
        }

        /* renamed from: c */
        private static Layout.Alignment m18809c(int i) {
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
                            C2509u.m18303h("WebvttCueParser", sb.toString());
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        /* renamed from: d */
        private static float m18808d(int i, float f) {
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
        private static float m18807e(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        /* renamed from: f */
        private static int m18806f(int i) {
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
        public C2409g m18811a() {
            return new C2409g(m18805g().m19148a(), this.f10208a, this.f10209b);
        }

        /* renamed from: g */
        public C2338c.C2340b m18805g() {
            float f = this.f10215h;
            if (f == -3.4028235E38f) {
                f = m18807e(this.f10211d);
            }
            int i = this.f10216i;
            if (i == Integer.MIN_VALUE) {
                i = m18806f(this.f10211d);
            }
            C2338c.C2340b m19133p = new C2338c.C2340b().m19135n(m18809c(this.f10211d)).m19141h(m18810b(this.f10212e, this.f10213f), this.f10213f).m19140i(this.f10214g).m19139j(f).m19138k(i).m19137l(Math.min(this.f10217j, m18808d(i, f))).m19133p(this.f10218k);
            CharSequence charSequence = this.f10210c;
            if (charSequence != null) {
                m19133p.m19136m(charSequence);
            }
            return m19133p;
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
        f10197c = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        hashMap2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        hashMap2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        hashMap2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        hashMap2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        hashMap2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        hashMap2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        hashMap2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f10198d = Collections.unmodifiableMap(hashMap2);
    }

    /* renamed from: a */
    private static void m18841a(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i, int i2) {
        Object foregroundColorSpan;
        for (String str : set) {
            Map<String, Integer> map = f10197c;
            if (map.containsKey(str)) {
                foregroundColorSpan = new ForegroundColorSpan(map.get(str).intValue());
            } else {
                Map<String, Integer> map2 = f10198d;
                if (map2.containsKey(str)) {
                    foregroundColorSpan = new BackgroundColorSpan(map2.get(str).intValue());
                }
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, i, i2, 33);
        }
    }

    /* renamed from: b */
    private static void m18840b(String str, SpannableStringBuilder spannableStringBuilder) {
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
                C2509u.m18303h("WebvttCueParser", sb.toString());
                return;
        }
        spannableStringBuilder.append(c);
    }

    /* renamed from: c */
    private static void m18839c(SpannableStringBuilder spannableStringBuilder, String str, C2413c c2413c, List<C2412b> list, List<C2408f> list2) {
        int m18833i = m18833i(list2, str, c2413c);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, C2412b.f10199a);
        int i = c2413c.f10203b;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if ("rt".equals(((C2412b) arrayList.get(i3)).f10200b.f10202a)) {
                C2412b c2412b = (C2412b) arrayList.get(i3);
                int m18835g = m18835g(m18833i(list2, str, c2412b.f10200b), m18833i, 1);
                int i4 = c2412b.f10200b.f10203b - i2;
                int i5 = c2412b.f10201c - i2;
                CharSequence subSequence = spannableStringBuilder.subSequence(i4, i5);
                spannableStringBuilder.delete(i4, i5);
                spannableStringBuilder.setSpan(new C2381b(subSequence.toString(), m18835g), i, i4, 33);
                i2 += subSequence.length();
                i = i4;
            }
        }
    }

    /* renamed from: d */
    private static void m18838d(String str, C2413c c2413c, List<C2412b> list, SpannableStringBuilder spannableStringBuilder, List<C2408f> list2) {
        Object styleSpan;
        int i = c2413c.f10203b;
        int length = spannableStringBuilder.length();
        String str2 = c2413c.f10202a;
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
                if (str2.equals(C6817am.f26896aF)) {
                    c = 2;
                    break;
                }
                break;
            case 105:
                if (str2.equals(C6817am.f26893aC)) {
                    c = 3;
                    break;
                }
                break;
            case 117:
                if (str2.equals(C6817am.f26897aG)) {
                    c = 4;
                    break;
                }
                break;
            case 118:
                if (str2.equals(C6817am.f26895aE)) {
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
                m18841a(spannableStringBuilder, c2413c.f10205d, i, length);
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
                m18839c(spannableStringBuilder, str, c2413c, list, list2);
                break;
            default:
                return;
        }
        List<C2414d> m18834h = m18834h(list2, str, c2413c);
        for (int i2 = 0; i2 < m18834h.size(); i2++) {
            m18837e(spannableStringBuilder, m18834h.get(i2).f10207b, i, length);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m18837e(SpannableStringBuilder spannableStringBuilder, C2408f c2408f, int i, int i2) {
        Object absoluteSizeSpan;
        if (c2408f == null) {
            return;
        }
        if (c2408f.m18859i() != -1) {
            C2382c.m18982a(spannableStringBuilder, new StyleSpan(c2408f.m18859i()), i, i2, 33);
        }
        if (c2408f.m18856l()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2408f.m18855m()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2408f.m18857k()) {
            C2382c.m18982a(spannableStringBuilder, new ForegroundColorSpan(c2408f.m18865c()), i, i2, 33);
        }
        if (c2408f.m18858j()) {
            C2382c.m18982a(spannableStringBuilder, new BackgroundColorSpan(c2408f.m18867a()), i, i2, 33);
        }
        if (c2408f.m18864d() != null) {
            C2382c.m18982a(spannableStringBuilder, new TypefaceSpan(c2408f.m18864d()), i, i2, 33);
        }
        int m18862f = c2408f.m18862f();
        if (m18862f == 1) {
            absoluteSizeSpan = new AbsoluteSizeSpan((int) c2408f.m18863e(), true);
        } else if (m18862f != 2) {
            if (m18862f == 3) {
                absoluteSizeSpan = new RelativeSizeSpan(c2408f.m18863e() / 100.0f);
            }
            if (c2408f.m18866b()) {
                return;
            }
            spannableStringBuilder.setSpan(new C2380a(), i, i2, 33);
            return;
        } else {
            absoluteSizeSpan = new RelativeSizeSpan(c2408f.m18863e());
        }
        C2382c.m18982a(spannableStringBuilder, absoluteSizeSpan, i, i2, 33);
        if (c2408f.m18866b()) {
        }
    }

    /* renamed from: f */
    private static int m18836f(String str, int i) {
        int indexOf = str.indexOf(62, i);
        return indexOf == -1 ? str.length() : indexOf + 1;
    }

    /* renamed from: g */
    private static int m18835g(int i, int i2, int i3) {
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
    private static List<C2414d> m18834h(List<C2408f> list, String str, C2413c c2413c) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            C2408f c2408f = list.get(i);
            int m18860h = c2408f.m18860h(str, c2413c.f10202a, c2413c.f10205d, c2413c.f10204c);
            if (m18860h > 0) {
                arrayList.add(new C2414d(m18860h, c2408f));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: i */
    private static int m18833i(List<C2408f> list, String str, C2413c c2413c) {
        List<C2414d> m18834h = m18834h(list, str, c2413c);
        for (int i = 0; i < m18834h.size(); i++) {
            C2408f c2408f = m18834h.get(i).f10207b;
            if (c2408f.m18861g() != -1) {
                return c2408f.m18861g();
            }
        }
        return -1;
    }

    /* renamed from: j */
    private static String m18832j(String str) {
        String trim = str.trim();
        C2469f.m18571a(!trim.isEmpty());
        return C2500p0.m18433O0(trim, "[ \\.]")[0];
    }

    /* renamed from: k */
    private static boolean m18831k(String str) {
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
                if (str.equals(C6817am.f26896aF)) {
                    c = 1;
                    break;
                }
                break;
            case 105:
                if (str.equals(C6817am.f26893aC)) {
                    c = 2;
                    break;
                }
                break;
            case 117:
                if (str.equals(C6817am.f26897aG)) {
                    c = 3;
                    break;
                }
                break;
            case 118:
                if (str.equals(C6817am.f26895aE)) {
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
    public static C2338c m18830l(CharSequence charSequence) {
        C2415e c2415e = new C2415e();
        c2415e.f10210c = charSequence;
        return c2415e.m18805g().m19148a();
    }

    /* renamed from: m */
    public static C2409g m18829m(C2461b0 c2461b0, List<C2408f> list) {
        String m18599p = c2461b0.m18599p();
        if (m18599p == null) {
            return null;
        }
        Pattern pattern = f10195a;
        Matcher matcher = pattern.matcher(m18599p);
        if (matcher.matches()) {
            return m18828n(null, matcher, c2461b0, list);
        }
        String m18599p2 = c2461b0.m18599p();
        if (m18599p2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(m18599p2);
        if (!matcher2.matches()) {
            return null;
        }
        return m18828n(m18599p.trim(), matcher2, c2461b0, list);
    }

    /* renamed from: n */
    private static C2409g m18828n(String str, Matcher matcher, C2461b0 c2461b0, List<C2408f> list) {
        C2415e c2415e = new C2415e();
        try {
            c2415e.f10208a = C2417j.m18798d((String) C2469f.m18567e(matcher.group(1)));
            c2415e.f10209b = C2417j.m18798d((String) C2469f.m18567e(matcher.group(2)));
            m18826p((String) C2469f.m18567e(matcher.group(3)), c2415e);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String m18599p = c2461b0.m18599p();
                if (TextUtils.isEmpty(m18599p)) {
                    c2415e.f10210c = m18825q(str, sb.toString(), list);
                    return c2415e.m18811a();
                }
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(m18599p.trim());
            }
        } catch (NumberFormatException unused) {
            String valueOf = String.valueOf(matcher.group());
            C2509u.m18303h("WebvttCueParser", valueOf.length() != 0 ? "Skipping cue with bad header: ".concat(valueOf) : new String("Skipping cue with bad header: "));
            return null;
        }
    }

    /* renamed from: o */
    public static C2338c.C2340b m18827o(String str) {
        C2415e c2415e = new C2415e();
        m18826p(str, c2415e);
        return c2415e.m18805g();
    }

    /* renamed from: p */
    private static void m18826p(String str, C2415e c2415e) {
        Matcher matcher = f10196b.matcher(str);
        while (matcher.find()) {
            String str2 = (String) C2469f.m18567e(matcher.group(1));
            String str3 = (String) C2469f.m18567e(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    m18823s(str3, c2415e);
                } else if ("align".equals(str2)) {
                    c2415e.f10211d = m18820v(str3);
                } else if ("position".equals(str2)) {
                    m18821u(str3, c2415e);
                } else if ("size".equals(str2)) {
                    c2415e.f10217j = C2417j.m18799c(str3);
                } else if ("vertical".equals(str2)) {
                    c2415e.f10218k = m18819w(str3);
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 21 + String.valueOf(str3).length());
                    sb.append("Unknown cue setting ");
                    sb.append(str2);
                    sb.append(":");
                    sb.append(str3);
                    C2509u.m18303h("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                String valueOf = String.valueOf(matcher.group());
                C2509u.m18303h("WebvttCueParser", valueOf.length() != 0 ? "Skipping bad cue setting: ".concat(valueOf) : new String("Skipping bad cue setting: "));
            }
        }
    }

    /* renamed from: q */
    public static SpannedString m18825q(String str, String str2, List<C2408f> list) {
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
                    m18840b(str2.substring(i, indexOf), spannableStringBuilder);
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
                    i2 = m18836f(str2, i2);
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
                        String m18832j = m18832j(substring);
                        if (m18831k(m18832j)) {
                            if (z) {
                                while (!arrayDeque.isEmpty()) {
                                    C2413c c2413c = (C2413c) arrayDeque.pop();
                                    m18838d(str, c2413c, arrayList, spannableStringBuilder, list);
                                    if (!arrayDeque.isEmpty()) {
                                        arrayList.add(new C2412b(c2413c, spannableStringBuilder.length()));
                                    } else {
                                        arrayList.clear();
                                    }
                                    if (c2413c.f10202a.equals(m18832j)) {
                                        break;
                                    }
                                }
                            } else if (!z2) {
                                arrayDeque.push(C2413c.m18814a(substring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i = i2;
            }
        }
        while (!arrayDeque.isEmpty()) {
            m18838d(str, (C2413c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        m18838d(str, C2413c.m18813b(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* renamed from: r */
    private static int m18824r(String str) {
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
                C2509u.m18303h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: s */
    private static void m18823s(String str, C2415e c2415e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c2415e.f10214g = m18824r(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        if (str.endsWith("%")) {
            c2415e.f10212e = C2417j.m18799c(str);
            c2415e.f10213f = 0;
            return;
        }
        c2415e.f10212e = Integer.parseInt(str);
        c2415e.f10213f = 1;
    }

    /* renamed from: t */
    private static int m18822t(String str) {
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
                C2509u.m18303h("WebvttCueParser", str.length() != 0 ? "Invalid anchor value: ".concat(str) : new String("Invalid anchor value: "));
                return Integer.MIN_VALUE;
        }
    }

    /* renamed from: u */
    private static void m18821u(String str, C2415e c2415e) {
        int indexOf = str.indexOf(44);
        if (indexOf != -1) {
            c2415e.f10216i = m18822t(str.substring(indexOf + 1));
            str = str.substring(0, indexOf);
        }
        c2415e.f10215h = C2417j.m18799c(str);
    }

    /* renamed from: v */
    private static int m18820v(String str) {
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
                C2509u.m18303h("WebvttCueParser", str.length() != 0 ? "Invalid alignment value: ".concat(str) : new String("Invalid alignment value: "));
                return 2;
        }
    }

    /* renamed from: w */
    private static int m18819w(String str) {
        str.hashCode();
        if (!str.equals("lr")) {
            if (str.equals("rl")) {
                return 1;
            }
            C2509u.m18303h("WebvttCueParser", str.length() != 0 ? "Invalid 'vertical' value: ".concat(str) : new String("Invalid 'vertical' value: "));
            return Integer.MIN_VALUE;
        }
        return 2;
    }
}
