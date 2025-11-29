package p063c.p120j.p121a.p122a.p156n2.p163t;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.umeng.analytics.pro.C6817am;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.n2.t.c */
/* loaded from: classes.dex */
public final class C2396c {

    /* renamed from: a */
    public final String f10115a;

    /* renamed from: b */
    public final String f10116b;

    /* renamed from: c */
    public final boolean f10117c;

    /* renamed from: d */
    public final long f10118d;

    /* renamed from: e */
    public final long f10119e;

    /* renamed from: f */
    public final C2399f f10120f;

    /* renamed from: g */
    private final String[] f10121g;

    /* renamed from: h */
    public final String f10122h;

    /* renamed from: i */
    public final String f10123i;

    /* renamed from: j */
    public final C2396c f10124j;

    /* renamed from: k */
    private final HashMap<String, Integer> f10125k;

    /* renamed from: l */
    private final HashMap<String, Integer> f10126l;

    /* renamed from: m */
    private List<C2396c> f10127m;

    private C2396c(String str, String str2, long j, long j2, C2399f c2399f, String[] strArr, String str3, String str4, C2396c c2396c) {
        this.f10115a = str;
        this.f10116b = str2;
        this.f10123i = str4;
        this.f10120f = c2399f;
        this.f10121g = strArr;
        this.f10117c = str2 != null;
        this.f10118d = j;
        this.f10119e = j2;
        this.f10122h = (String) C2469f.m18567e(str3);
        this.f10124j = c2396c;
        this.f10125k = new HashMap<>();
        this.f10126l = new HashMap<>();
    }

    /* renamed from: b */
    private void m18939b(Map<String, C2399f> map, C2338c.C2340b c2340b, int i, int i2) {
        C2399f m18919f = C2398e.m18919f(this.f10120f, this.f10121g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c2340b.m19144e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c2340b.m19136m(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (m18919f != null) {
            C2398e.m18924a(spannableStringBuilder2, i, i2, m18919f, this.f10124j, map);
            c2340b.m19135n(m18919f.m18903k());
        }
    }

    /* renamed from: c */
    public static C2396c m18938c(String str, long j, long j2, C2399f c2399f, String[] strArr, String str2, String str3, C2396c c2396c) {
        return new C2396c(str, null, j, j2, c2399f, strArr, str2, str3, c2396c);
    }

    /* renamed from: d */
    public static C2396c m18937d(String str) {
        return new C2396c(null, C2398e.m18923b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: e */
    private static void m18936e(SpannableStringBuilder spannableStringBuilder) {
        C2391a[] c2391aArr;
        for (C2391a c2391a : (C2391a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C2391a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c2391a), spannableStringBuilder.getSpanEnd(c2391a), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* renamed from: i */
    private void m18932i(TreeSet<Long> treeSet, boolean z) {
        boolean equals = C6817am.f26940ax.equals(this.f10115a);
        boolean equals2 = "div".equals(this.f10115a);
        if (z || equals || (equals2 && this.f10123i != null)) {
            long j = this.f10118d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f10119e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f10127m == null) {
            return;
        }
        for (int i = 0; i < this.f10127m.size(); i++) {
            this.f10127m.get(i).m18932i(treeSet, z || equals);
        }
    }

    /* renamed from: k */
    private static SpannableStringBuilder m18930k(String str, Map<String, C2338c.C2340b> map) {
        if (!map.containsKey(str)) {
            C2338c.C2340b c2340b = new C2338c.C2340b();
            c2340b.m19136m(new SpannableStringBuilder());
            map.put(str, c2340b);
        }
        return (SpannableStringBuilder) C2469f.m18567e(map.get(str).m19144e());
    }

    /* renamed from: n */
    private void m18927n(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f10122h)) {
            str = this.f10122h;
        }
        if (m18928m(j) && "div".equals(this.f10115a) && this.f10123i != null) {
            list.add(new Pair<>(str, this.f10123i));
            return;
        }
        for (int i = 0; i < m18934g(); i++) {
            m18935f(i).m18927n(j, str, list);
        }
    }

    /* renamed from: o */
    private void m18926o(long j, Map<String, C2399f> map, Map<String, C2338c.C2340b> map2) {
        int i;
        if (!m18928m(j)) {
            return;
        }
        Iterator<Map.Entry<String, Integer>> it = this.f10126l.entrySet().iterator();
        while (true) {
            i = 0;
            if (it.hasNext()) {
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                if (this.f10125k.containsKey(key)) {
                    i = this.f10125k.get(key).intValue();
                }
                int intValue = next.getValue().intValue();
                if (i != intValue) {
                    m18939b(map, (C2338c.C2340b) C2469f.m18567e(map2.get(key)), i, intValue);
                }
            }
        }
        while (i < m18934g()) {
            m18935f(i).m18926o(j, map, map2);
            i++;
        }
    }

    /* renamed from: p */
    private void m18925p(long j, boolean z, String str, Map<String, C2338c.C2340b> map) {
        this.f10125k.clear();
        this.f10126l.clear();
        if ("metadata".equals(this.f10115a)) {
            return;
        }
        if (!"".equals(this.f10122h)) {
            str = this.f10122h;
        }
        if (this.f10117c && z) {
            m18930k(str, map).append((CharSequence) C2469f.m18567e(this.f10116b));
        } else if ("br".equals(this.f10115a) && z) {
            m18930k(str, map).append('\n');
        } else if (m18928m(j)) {
            for (Map.Entry<String, C2338c.C2340b> entry : map.entrySet()) {
                this.f10125k.put(entry.getKey(), Integer.valueOf(((CharSequence) C2469f.m18567e(entry.getValue().m19144e())).length()));
            }
            boolean equals = C6817am.f26940ax.equals(this.f10115a);
            for (int i = 0; i < m18934g(); i++) {
                m18935f(i).m18925p(j, z || equals, str, map);
            }
            if (equals) {
                C2398e.m18922c(m18930k(str, map));
            }
            for (Map.Entry<String, C2338c.C2340b> entry2 : map.entrySet()) {
                this.f10126l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C2469f.m18567e(entry2.getValue().m19144e())).length()));
            }
        }
    }

    /* renamed from: a */
    public void m18940a(C2396c c2396c) {
        if (this.f10127m == null) {
            this.f10127m = new ArrayList();
        }
        this.f10127m.add(c2396c);
    }

    /* renamed from: f */
    public C2396c m18935f(int i) {
        List<C2396c> list = this.f10127m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: g */
    public int m18934g() {
        List<C2396c> list = this.f10127m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public List<C2338c> m18933h(long j, Map<String, C2399f> map, Map<String, C2397d> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m18927n(j, this.f10122h, arrayList);
        TreeMap treeMap = new TreeMap();
        m18925p(j, false, this.f10122h, treeMap);
        m18926o(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C2397d c2397d = (C2397d) C2469f.m18567e(map2.get(pair.first));
                arrayList2.add(new C2338c.C2340b().m19143f(decodeByteArray).m19139j(c2397d.f10129b).m19138k(0).m19141h(c2397d.f10130c, 0).m19140i(c2397d.f10132e).m19137l(c2397d.f10133f).m19142g(c2397d.f10134g).m19133p(c2397d.f10137j).m19148a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C2397d c2397d2 = (C2397d) C2469f.m18567e(map2.get(entry.getKey()));
            C2338c.C2340b c2340b = (C2338c.C2340b) entry.getValue();
            m18936e((SpannableStringBuilder) C2469f.m18567e(c2340b.m19144e()));
            c2340b.m19141h(c2397d2.f10130c, c2397d2.f10131d);
            c2340b.m19140i(c2397d2.f10132e);
            c2340b.m19139j(c2397d2.f10129b);
            c2340b.m19137l(c2397d2.f10133f);
            c2340b.m19134o(c2397d2.f10136i, c2397d2.f10135h);
            c2340b.m19133p(c2397d2.f10137j);
            arrayList2.add(c2340b.m19148a());
        }
        return arrayList2;
    }

    /* renamed from: j */
    public long[] m18931j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m18932i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    /* renamed from: l */
    public String[] m18929l() {
        return this.f10121g;
    }

    /* renamed from: m */
    public boolean m18928m(long j) {
        long j2 = this.f10118d;
        return (j2 == -9223372036854775807L && this.f10119e == -9223372036854775807L) || (j2 <= j && this.f10119e == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.f10119e) || (j2 <= j && j < this.f10119e));
    }
}
