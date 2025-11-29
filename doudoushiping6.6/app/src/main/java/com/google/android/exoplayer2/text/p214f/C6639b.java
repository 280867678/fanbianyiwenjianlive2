package com.google.android.exoplayer2.text.p214f;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.util.C6808a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.text.f.b */
/* loaded from: classes4.dex */
final class C6639b {

    /* renamed from: A */
    public static final String f21492A = "textDecoration";

    /* renamed from: B */
    public static final String f21493B = "textAlign";

    /* renamed from: C */
    public static final String f21494C = "linethrough";

    /* renamed from: D */
    public static final String f21495D = "nolinethrough";

    /* renamed from: E */
    public static final String f21496E = "underline";

    /* renamed from: F */
    public static final String f21497F = "nounderline";

    /* renamed from: G */
    public static final String f21498G = "italic";

    /* renamed from: H */
    public static final String f21499H = "bold";

    /* renamed from: I */
    public static final String f21500I = "left";

    /* renamed from: J */
    public static final String f21501J = "center";

    /* renamed from: K */
    public static final String f21502K = "right";

    /* renamed from: L */
    public static final String f21503L = "start";

    /* renamed from: M */
    public static final String f21504M = "end";

    /* renamed from: a */
    public static final String f21505a = "tt";

    /* renamed from: b */
    public static final String f21506b = "head";

    /* renamed from: c */
    public static final String f21507c = "body";

    /* renamed from: d */
    public static final String f21508d = "div";

    /* renamed from: e */
    public static final String f21509e = "p";

    /* renamed from: f */
    public static final String f21510f = "span";

    /* renamed from: g */
    public static final String f21511g = "br";

    /* renamed from: h */
    public static final String f21512h = "style";

    /* renamed from: i */
    public static final String f21513i = "styling";

    /* renamed from: j */
    public static final String f21514j = "layout";

    /* renamed from: k */
    public static final String f21515k = "region";

    /* renamed from: l */
    public static final String f21516l = "metadata";

    /* renamed from: m */
    public static final String f21517m = "smpte:image";

    /* renamed from: n */
    public static final String f21518n = "smpte:data";

    /* renamed from: o */
    public static final String f21519o = "smpte:information";

    /* renamed from: p */
    public static final String f21520p = "";

    /* renamed from: q */
    public static final String f21521q = "id";

    /* renamed from: r */
    public static final String f21522r = "origin";

    /* renamed from: s */
    public static final String f21523s = "extent";

    /* renamed from: t */
    public static final String f21524t = "displayAlign";

    /* renamed from: u */
    public static final String f21525u = "backgroundColor";

    /* renamed from: v */
    public static final String f21526v = "fontStyle";

    /* renamed from: w */
    public static final String f21527w = "fontSize";

    /* renamed from: x */
    public static final String f21528x = "fontFamily";

    /* renamed from: y */
    public static final String f21529y = "fontWeight";

    /* renamed from: z */
    public static final String f21530z = "color";

    /* renamed from: N */
    public final String f21531N;

    /* renamed from: O */
    public final String f21532O;

    /* renamed from: P */
    public final boolean f21533P;

    /* renamed from: Q */
    public final long f21534Q;

    /* renamed from: R */
    public final long f21535R;

    /* renamed from: S */
    public final C6642e f21536S;

    /* renamed from: T */
    public final String f21537T;

    /* renamed from: U */
    private final String[] f21538U;

    /* renamed from: V */
    private final HashMap<String, Integer> f21539V;

    /* renamed from: W */
    private final HashMap<String, Integer> f21540W;

    /* renamed from: X */
    private List<C6639b> f21541X;

    /* renamed from: a */
    public static C6639b m48589a(String str) {
        return new C6639b(null, C6641d.m48578a(str), C6011c.f17743b, C6011c.f17743b, null, null, "");
    }

    /* renamed from: a */
    public static C6639b m48588a(String str, long j, long j2, C6642e eVar, String[] strArr, String str2) {
        return new C6639b(str, null, j, j2, eVar, strArr, str2);
    }

    private C6639b(String str, String str2, long j, long j2, C6642e eVar, String[] strArr, String str3) {
        this.f21531N = str;
        this.f21532O = str2;
        this.f21536S = eVar;
        this.f21538U = strArr;
        this.f21533P = str2 != null;
        this.f21534Q = j;
        this.f21535R = j2;
        this.f21537T = (String) C6808a.m47828a(str3);
        this.f21539V = new HashMap<>();
        this.f21540W = new HashMap<>();
    }

    /* renamed from: a */
    public boolean m48594a(long j) {
        return (this.f21534Q == C6011c.f17743b && this.f21535R == C6011c.f17743b) || (this.f21534Q <= j && this.f21535R == C6011c.f17743b) || ((this.f21534Q == C6011c.f17743b && j < this.f21535R) || (this.f21534Q <= j && j < this.f21535R));
    }

    /* renamed from: a */
    public void m48590a(C6639b bVar) {
        if (this.f21541X == null) {
            this.f21541X = new ArrayList();
        }
        this.f21541X.add(bVar);
    }

    /* renamed from: a */
    public C6639b m48595a(int i) {
        List<C6639b> list = this.f21541X;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: a */
    public int m48596a() {
        List<C6639b> list = this.f21541X;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: b */
    public long[] m48584b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m48585a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it2 = treeSet.iterator();
        while (it2.hasNext()) {
            i++;
            jArr[i] = it2.next().longValue();
        }
        return jArr;
    }

    /* renamed from: a */
    private void m48585a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.f21531N);
        if (z || equals) {
            long j = this.f21534Q;
            if (j != C6011c.f17743b) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f21535R;
            if (j2 != C6011c.f17743b) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f21541X != null) {
            for (int i = 0; i < this.f21541X.size(); i++) {
                this.f21541X.get(i).m48585a(treeSet, z || equals);
            }
        }
    }

    /* renamed from: c */
    public String[] m48582c() {
        return this.f21538U;
    }

    /* renamed from: a */
    public List<C6610b> m48593a(long j, Map<String, C6642e> map, Map<String, C6640c> map2) {
        TreeMap treeMap = new TreeMap();
        m48592a(j, false, this.f21537T, (Map<String, SpannableStringBuilder>) treeMap);
        m48583b(j, map, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            C6640c cVar = map2.get(entry.getKey());
            arrayList.add(new C6610b(m48591a((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, cVar.f21544c, cVar.f21545d, cVar.f21546e, cVar.f21543b, Integer.MIN_VALUE, cVar.f21547f, cVar.f21548g, cVar.f21549h));
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m48592a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.f21539V.clear();
        this.f21540W.clear();
        if (!f21516l.equals(this.f21531N)) {
            if (!"".equals(this.f21537T)) {
                str = this.f21537T;
            }
            if (this.f21533P && z) {
                m48587a(str, map).append((CharSequence) this.f21532O);
            } else if (f21511g.equals(this.f21531N) && z) {
                m48587a(str, map).append('\n');
            } else if (m48594a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.f21539V.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = "p".equals(this.f21531N);
                for (int i = 0; i < m48596a(); i++) {
                    m48595a(i).m48592a(j, z || equals, str, map);
                }
                if (equals) {
                    C6641d.m48581a(m48587a(str, map));
                }
                for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                    this.f21540W.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
                }
            }
        }
    }

    /* renamed from: a */
    private static SpannableStringBuilder m48587a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    /* renamed from: b */
    private void m48583b(long j, Map<String, C6642e> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (m48594a(j)) {
            Iterator<Map.Entry<String, Integer>> it2 = this.f21540W.entrySet().iterator();
            while (true) {
                i = 0;
                if (it2.hasNext()) {
                    Map.Entry<String, Integer> next = it2.next();
                    String key = next.getKey();
                    if (this.f21539V.containsKey(key)) {
                        i = this.f21539V.get(key).intValue();
                    }
                    int intValue = next.getValue().intValue();
                    if (i != intValue) {
                        m48586a(map, map2.get(key), i, intValue);
                    }
                }
            }
            while (i < m48596a()) {
                m48595a(i).m48583b(j, map, map2);
                i++;
            }
        }
    }

    /* renamed from: a */
    private void m48586a(Map<String, C6642e> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        C6642e a = C6641d.m48579a(this.f21536S, this.f21538U, map);
        if (a != null) {
            C6641d.m48580a(spannableStringBuilder, i, i2, a);
        }
    }

    /* renamed from: a */
    private SpannableStringBuilder m48591a(SpannableStringBuilder spannableStringBuilder) {
        int i;
        int i2;
        int i3 = 0;
        int length = spannableStringBuilder.length();
        for (int i4 = 0; i4 < length; i4++) {
            if (spannableStringBuilder.charAt(i4) == ' ') {
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                    i6++;
                }
                int i7 = i6 - i5;
                if (i7 > 0) {
                    spannableStringBuilder.delete(i4, i4 + i7);
                    length -= i7;
                }
            }
        }
        if (length > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
            length--;
        }
        int i8 = 0;
        while (true) {
            i = length - 1;
            if (i8 >= i) {
                break;
            }
            if (spannableStringBuilder.charAt(i8) == '\n') {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    spannableStringBuilder.delete(i9, i8 + 2);
                    length--;
                }
            }
            i8++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i) == ' ') {
            spannableStringBuilder.delete(i, length);
            length--;
        }
        while (true) {
            i2 = length - 1;
            if (i3 >= i2) {
                break;
            }
            if (spannableStringBuilder.charAt(i3) == ' ') {
                int i10 = i3 + 1;
                if (spannableStringBuilder.charAt(i10) == '\n') {
                    spannableStringBuilder.delete(i3, i10);
                    length--;
                }
            }
            i3++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i2) == '\n') {
            spannableStringBuilder.delete(i2, length);
        }
        return spannableStringBuilder;
    }
}
