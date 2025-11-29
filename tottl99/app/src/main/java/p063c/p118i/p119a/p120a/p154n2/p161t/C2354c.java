package p063c.p118i.p119a.p120a.p154n2.p161t;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.umeng.analytics.pro.C6448am;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.n2.t.c */
/* loaded from: classes.dex */
public final class C2354c {

    /* renamed from: a */
    public final String f10081a;

    /* renamed from: b */
    public final String f10082b;

    /* renamed from: c */
    public final boolean f10083c;

    /* renamed from: d */
    public final long f10084d;

    /* renamed from: e */
    public final long f10085e;

    /* renamed from: f */
    public final C2357f f10086f;

    /* renamed from: g */
    private final String[] f10087g;

    /* renamed from: h */
    public final String f10088h;

    /* renamed from: i */
    public final String f10089i;

    /* renamed from: j */
    public final C2354c f10090j;

    /* renamed from: k */
    private final HashMap<String, Integer> f10091k;

    /* renamed from: l */
    private final HashMap<String, Integer> f10092l;

    /* renamed from: m */
    private List<C2354c> f10093m;

    private C2354c(String str, String str2, long j, long j2, C2357f c2357f, String[] strArr, String str3, String str4, C2354c c2354c) {
        this.f10081a = str;
        this.f10082b = str2;
        this.f10089i = str4;
        this.f10086f = c2357f;
        this.f10087g = strArr;
        this.f10083c = str2 != null;
        this.f10084d = j;
        this.f10085e = j2;
        this.f10088h = (String) C2427f.m11766e(str3);
        this.f10090j = c2354c;
        this.f10091k = new HashMap<>();
        this.f10092l = new HashMap<>();
    }

    /* renamed from: b */
    private void m11335b(Map<String, C2357f> map, C2296c.C2298b c2298b, int i, int i2) {
        C2357f m11356f = C2356e.m11356f(this.f10086f, this.f10087g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c2298b.mo8574e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c2298b.mo8582m(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (m11356f != null) {
            C2356e.m11351a(spannableStringBuilder2, i, i2, m11356f, this.f10090j, map);
            c2298b.mo8583n(m11356f.mo8666k());
        }
    }

    /* renamed from: c */
    public static C2354c m11336c(String str, long j, long j2, C2357f c2357f, String[] strArr, String str2, String str3, C2354c c2354c) {
        return new C2354c(str, null, j, j2, c2357f, strArr, str2, str3, c2354c);
    }

    /* renamed from: d */
    public static C2354c m11337d(String str) {
        return new C2354c(null, C2356e.m11352b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: e */
    private static void m11338e(SpannableStringBuilder spannableStringBuilder) {
        C2349a[] c2349aArr;
        for (C2349a c2349a : (C2349a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C2349a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(c2349a), spannableStringBuilder.getSpanEnd(c2349a), "");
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
    private void m11339i(TreeSet<Long> treeSet, boolean z) {
        boolean equals = C6448am.f24021ax.equals(this.f10081a);
        boolean equals2 = "div".equals(this.f10081a);
        if (z || equals || (equals2 && this.f10089i != null)) {
            long j = this.f10084d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f10085e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f10093m == null) {
            return;
        }
        for (int i = 0; i < this.f10093m.size(); i++) {
            this.f10093m.get(i).m11339i(treeSet, z || equals);
        }
    }

    /* renamed from: k */
    private static SpannableStringBuilder m11340k(String str, Map<String, C2296c.C2298b> map) {
        if (!map.containsKey(str)) {
            C2296c.C2298b c2298b = new C2296c.C2298b();
            c2298b.mo8582m(new SpannableStringBuilder());
            map.put(str, c2298b);
        }
        return (SpannableStringBuilder) C2427f.m11766e(map.get(str).mo8574e());
    }

    /* renamed from: n */
    private void m11341n(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f10088h)) {
            str = this.f10088h;
        }
        if (mo8650m(j) && "div".equals(this.f10081a) && this.f10089i != null) {
            list.add(new Pair<>(str, this.f10089i));
            return;
        }
        for (int i = 0; i < mo8646g(); i++) {
            mo8645f(i).m11341n(j, str, list);
        }
    }

    /* renamed from: o */
    private void m11342o(long j, Map<String, C2357f> map, Map<String, C2296c.C2298b> map2) {
        int i;
        if (!mo8650m(j)) {
            return;
        }
        Iterator<Map.Entry<String, Integer>> it = this.f10092l.entrySet().iterator();
        while (true) {
            i = 0;
            if (it.hasNext()) {
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                if (this.f10091k.containsKey(key)) {
                    i = this.f10091k.get(key).intValue();
                }
                int intValue = next.getValue().intValue();
                if (i != intValue) {
                    m11335b(map, (C2296c.C2298b) C2427f.m11766e(map2.get(key)), i, intValue);
                }
            }
        }
        while (i < mo8646g()) {
            mo8645f(i).m11342o(j, map, map2);
            i++;
        }
    }

    /* renamed from: p */
    private void m11343p(long j, boolean z, String str, Map<String, C2296c.C2298b> map) {
        this.f10091k.clear();
        this.f10092l.clear();
        if ("metadata".equals(this.f10081a)) {
            return;
        }
        if (!"".equals(this.f10088h)) {
            str = this.f10088h;
        }
        if (this.f10083c && z) {
            m11340k(str, map).append((CharSequence) C2427f.m11766e(this.f10082b));
        } else if ("br".equals(this.f10081a) && z) {
            m11340k(str, map).append('\n');
        } else if (mo8650m(j)) {
            for (Map.Entry<String, C2296c.C2298b> entry : map.entrySet()) {
                this.f10091k.put(entry.getKey(), Integer.valueOf(((CharSequence) C2427f.m11766e(entry.getValue().mo8574e())).length()));
            }
            boolean equals = C6448am.f24021ax.equals(this.f10081a);
            for (int i = 0; i < mo8646g(); i++) {
                mo8645f(i).m11343p(j, z || equals, str, map);
            }
            if (equals) {
                C2356e.m11353c(m11340k(str, map));
            }
            for (Map.Entry<String, C2296c.C2298b> entry2 : map.entrySet()) {
                this.f10092l.put(entry2.getKey(), Integer.valueOf(((CharSequence) C2427f.m11766e(entry2.getValue().mo8574e())).length()));
            }
        }
    }

    /* renamed from: a */
    public void mo8644a(C2354c c2354c) {
        if (this.f10093m == null) {
            this.f10093m = new ArrayList();
        }
        this.f10093m.add(c2354c);
    }

    /* renamed from: f */
    public C2354c mo8645f(int i) {
        List<C2354c> list = this.f10093m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: g */
    public int mo8646g() {
        List<C2354c> list = this.f10093m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: h */
    public List<C2296c> mo8647h(long j, Map<String, C2357f> map, Map<String, C2355d> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m11341n(j, this.f10088h, arrayList);
        TreeMap treeMap = new TreeMap();
        m11343p(j, false, this.f10088h, treeMap);
        m11342o(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                C2355d c2355d = (C2355d) C2427f.m11766e(map2.get(pair.first));
                arrayList2.add(new C2296c.C2298b().mo8575f(decodeByteArray).mo8579j(c2355d.f10095b).mo8580k(0).mo8577h(c2355d.f10096c, 0).mo8578i(c2355d.f10098e).mo8581l(c2355d.f10099f).mo8576g(c2355d.f10100g).mo8585p(c2355d.f10103j).mo8570a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            C2355d c2355d2 = (C2355d) C2427f.m11766e(map2.get(entry.getKey()));
            C2296c.C2298b c2298b = (C2296c.C2298b) entry.getValue();
            m11338e((SpannableStringBuilder) C2427f.m11766e(c2298b.mo8574e()));
            c2298b.mo8577h(c2355d2.f10096c, c2355d2.f10097d);
            c2298b.mo8578i(c2355d2.f10098e);
            c2298b.mo8579j(c2355d2.f10095b);
            c2298b.mo8581l(c2355d2.f10099f);
            c2298b.mo8584o(c2355d2.f10102i, c2355d2.f10101h);
            c2298b.mo8585p(c2355d2.f10103j);
            arrayList2.add(c2298b.mo8570a());
        }
        return arrayList2;
    }

    /* renamed from: j */
    public long[] mo8648j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m11339i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    /* renamed from: l */
    public String[] mo8649l() {
        return this.f10087g;
    }

    /* renamed from: m */
    public boolean mo8650m(long j) {
        long j2 = this.f10084d;
        return (j2 == -9223372036854775807L && this.f10085e == -9223372036854775807L) || (j2 <= j && this.f10085e == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.f10085e) || (j2 <= j && j < this.f10085e));
    }
}
