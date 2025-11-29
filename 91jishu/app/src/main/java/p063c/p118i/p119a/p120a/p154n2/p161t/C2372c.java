package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.umeng.analytics.pro.C6475am;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.t.c */
/* loaded from: classes.dex */
public final class C2372c {

    /* renamed from: a */
    public final String f10087a;

    /* renamed from: b */
    public final String f10088b;

    /* renamed from: c */
    public final boolean f10089c;

    /* renamed from: d */
    public final long f10090d;

    /* renamed from: e */
    public final long f10091e;

    /* renamed from: f */
    public final C2375f f10092f;

    /* renamed from: g */
    private final String[] f10093g;

    /* renamed from: h */
    public final String f10094h;

    /* renamed from: i */
    public final String f10095i;

    /* renamed from: j */
    public final C2372c f10096j;

    /* renamed from: k */
    private final HashMap<String, Integer> f10097k;

    /* renamed from: l */
    private final HashMap<String, Integer> f10098l;

    /* renamed from: m */
    private List<C2372c> f10099m;

    private C2372c(String str, String str2, long j, long j2, C2375f c2375f, String[] strArr, String str3, String str4, C2372c c2372c) {
        this.f10087a = str;
        this.f10088b = str2;
        this.f10095i = str4;
        this.f10092f = c2375f;
        this.f10093g = strArr;
        this.f10089c = str2 != null;
        this.f10090d = j;
        this.f10091e = j2;
        this.f10094h = (String) C2445f.m17560e(str3);
        this.f10096j = c2372c;
        this.f10097k = new HashMap<>();
        this.f10098l = new HashMap<>();
    }

    /* renamed from: b */
    private void m17932b(Map<String, C2375f> map, C2314c.C2316b c2316b, int i, int i2) {
        C2375f m17912f = C2374e.m17912f(this.f10092f, this.f10093g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c2316b.m18137e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c2316b.m18129m(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (m17912f != null) {
            C2374e.m17917a(spannableStringBuilder2, i, i2, m17912f, this.f10096j, map);
            c2316b.m18128n(m17912f.m17896k());
        }
    }

    /* renamed from: c */
    public static C2372c m17931c(String str, long j, long j2, C2375f c2375f, String[] strArr, String str2, String str3, C2372c c2372c) {
        return new C2372c(str, null, j, j2, c2375f, strArr, str2, str3, c2372c);
    }

    /* renamed from: d */
    public static C2372c m17930d(String str) {
        return new C2372c(null, C2374e.m17916b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: e */
    private static void m17929e(SpannableStringBuilder spannableStringBuilder) {
        C2367a[] c2367aArr;
        for (C2367a c2367a : (C2367a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C2367a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c2367a), spannableStringBuilder.getSpanEnd(c2367a), "");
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
    private void m17925i(TreeSet<Long> treeSet, boolean z) {
        boolean equals = C6475am.f26182ax.equals(this.f10087a);
        boolean equals2 = "div".equals(this.f10087a);
        if (z || equals || (equals2 && this.f10095i != null)) {
            long j = this.f10090d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f10091e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f10099m == null) {
            return;
        }
        for (int i = 0; i < this.f10099m.size(); i++) {
            this.f10099m.get(i).m17925i(treeSet, z || equals);
        }
    }

    /* renamed from: k */
    private static SpannableStringBuilder m17923k(String str, Map<String, C2314c.C2316b> map) {
        if (!map.containsKey(str)) {
            C2314c.C2316b c2316b = new C2314c.C2316b();
            c2316b.m18129m(new SpannableStringBuilder());
            map.put(str, c2316b);
        }
        return (SpannableStringBuilder) C2445f.m17560e(map.get(str).m18137e());
    }

    /* renamed from: n */
    private void m17920n(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f10094h)) {
            str = this.f10094h;
        }
        if (m17921m(j) && "div".equals(this.f10087a) && this.f10095i != null) {
            list.add(new Pair<>(str, this.f10095i));
            return;
        }
        for (int i = 0; i < m17927g(); i++) {
            m17928f(i).m17920n(j, str, list);
        }
    }

    /* renamed from: o */
    private void m17919o(long j, Map<String, C2375f> map, Map<String, C2314c.C2316b> map2) {
        int i;
        if (!m17921m(j)) {
            return;
        }
        Iterator<Map.Entry<String, Integer>> it = this.f10098l.entrySet().iterator();
        while (true) {
            i = 0;
            if (it.hasNext()) {
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                if (this.f10097k.containsKey(key)) {
                    i = this.f10097k.get(key).intValue();
                }
                int intValue = next.getValue().intValue();
                if (i != intValue) {
                    m17932b(map, (C2314c.C2316b) C2445f.m17560e(map2.get(key)), i, intValue);
                }
            }
        }
        while (i < m17927g()) {
            m17928f(i).m17919o(j, map, map2);
            i++;
        }
    }

    /* renamed from: p */
    private void m17918p(long j, boolean z, String str, Map<String, C2314c.C2316b> map) {
        this.f10097k.clear();
        this.f10098l.clear();
        if ("metadata".equals(this.f10087a)) {
            return;
        }
        if (!"".equals(this.f10094h)) {
            str = this.f10094h;
        }
        if (this.f10089c && z) {
            m17923k(str, map).append((CharSequence) C2445f.m17560e(this.f10088b));
        } else if ("br".equals(this.f10087a) && z) {
            m17923k(str, map).append('\n');
        } else if (m17921m(j)) {
            for (Map.Entry<String, C2314c.C2316b> entry : map.entrySet()) {
                this.f10097k.put(entry.getKey(), Integer.valueOf(((CharSequence) C2445f.m17560e(entry.getValue().m18137e())).length()));
            }
            boolean equals = C6475am.f26182ax.equals(this.f10087a);
            for (int i = 0; i < m17927g(); i++) {
                m17928f(i).m17918p(j, z || equals, str, map);
            }
            if (equals) {
                C2374e.m17915c(m17923k(str, map));
            }
            for (Map.Entry<String, C2314c.C2316b> entry2 : map.entrySet()) {
                this.f10098l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C2445f.m17560e(entry2.getValue().m18137e())).length()));
            }
        }
    }

    /* renamed from: a */
    public void m17933a(C2372c c2372c) {
        if (this.f10099m == null) {
            this.f10099m = new ArrayList();
        }
        this.f10099m.add(c2372c);
    }

    /* renamed from: f */
    public C2372c m17928f(int i) {
        List<C2372c> list = this.f10099m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: g */
    public int m17927g() {
        List<C2372c> list = this.f10099m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public List<C2314c> m17926h(long j, Map<String, C2375f> map, Map<String, C2373d> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m17920n(j, this.f10094h, arrayList);
        TreeMap treeMap = new TreeMap();
        m17918p(j, false, this.f10094h, treeMap);
        m17919o(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C2373d c2373d = (C2373d) C2445f.m17560e(map2.get(pair.first));
                arrayList2.add(new C2314c.C2316b().m18136f(decodeByteArray).m18132j(c2373d.f10101b).m18131k(0).m18134h(c2373d.f10102c, 0).m18133i(c2373d.f10104e).m18130l(c2373d.f10105f).m18135g(c2373d.f10106g).m18126p(c2373d.f10109j).m18141a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C2373d c2373d2 = (C2373d) C2445f.m17560e(map2.get(entry.getKey()));
            C2314c.C2316b c2316b = (C2314c.C2316b) entry.getValue();
            m17929e((SpannableStringBuilder) C2445f.m17560e(c2316b.m18137e()));
            c2316b.m18134h(c2373d2.f10102c, c2373d2.f10103d);
            c2316b.m18133i(c2373d2.f10104e);
            c2316b.m18132j(c2373d2.f10101b);
            c2316b.m18130l(c2373d2.f10105f);
            c2316b.m18127o(c2373d2.f10108i, c2373d2.f10107h);
            c2316b.m18126p(c2373d2.f10109j);
            arrayList2.add(c2316b.m18141a());
        }
        return arrayList2;
    }

    /* renamed from: j */
    public long[] m17924j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m17925i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    /* renamed from: l */
    public String[] m17922l() {
        return this.f10093g;
    }

    /* renamed from: m */
    public boolean m17921m(long j) {
        long j2 = this.f10090d;
        return (j2 == -9223372036854775807L && this.f10091e == -9223372036854775807L) || (j2 <= j && this.f10091e == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.f10091e) || (j2 <= j && j < this.f10091e));
    }
}
