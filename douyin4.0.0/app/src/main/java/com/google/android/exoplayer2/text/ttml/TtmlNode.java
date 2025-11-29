package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* renamed from: com.google.android.exoplayer2.text.ttml.b */
/* loaded from: classes.dex */
final class TtmlNode {

    /* renamed from: A */
    public static final String f19447A = "textDecoration";

    /* renamed from: B */
    public static final String f19448B = "textAlign";

    /* renamed from: C */
    public static final String f19449C = "linethrough";

    /* renamed from: D */
    public static final String f19450D = "nolinethrough";

    /* renamed from: E */
    public static final String f19451E = "underline";

    /* renamed from: F */
    public static final String f19452F = "nounderline";

    /* renamed from: G */
    public static final String f19453G = "italic";

    /* renamed from: H */
    public static final String f19454H = "bold";

    /* renamed from: I */
    public static final String f19455I = "left";

    /* renamed from: J */
    public static final String f19456J = "center";

    /* renamed from: K */
    public static final String f19457K = "right";

    /* renamed from: L */
    public static final String f19458L = "start";

    /* renamed from: M */
    public static final String f19459M = "end";

    /* renamed from: a */
    public static final String f19460a = "tt";

    /* renamed from: b */
    public static final String f19461b = "head";

    /* renamed from: c */
    public static final String f19462c = "body";

    /* renamed from: d */
    public static final String f19463d = "div";

    /* renamed from: e */
    public static final String f19464e = "p";

    /* renamed from: f */
    public static final String f19465f = "span";

    /* renamed from: g */
    public static final String f19466g = "br";

    /* renamed from: h */
    public static final String f19467h = "style";

    /* renamed from: i */
    public static final String f19468i = "styling";

    /* renamed from: j */
    public static final String f19469j = "layout";

    /* renamed from: k */
    public static final String f19470k = "region";

    /* renamed from: l */
    public static final String f19471l = "metadata";

    /* renamed from: m */
    public static final String f19472m = "smpte:image";

    /* renamed from: n */
    public static final String f19473n = "smpte:data";

    /* renamed from: o */
    public static final String f19474o = "smpte:information";

    /* renamed from: p */
    public static final String f19475p = "";

    /* renamed from: q */
    public static final String f19476q = "id";

    /* renamed from: r */
    public static final String f19477r = "origin";

    /* renamed from: s */
    public static final String f19478s = "extent";

    /* renamed from: t */
    public static final String f19479t = "displayAlign";

    /* renamed from: u */
    public static final String f19480u = "backgroundColor";

    /* renamed from: v */
    public static final String f19481v = "fontStyle";

    /* renamed from: w */
    public static final String f19482w = "fontSize";

    /* renamed from: x */
    public static final String f19483x = "fontFamily";

    /* renamed from: y */
    public static final String f19484y = "fontWeight";

    /* renamed from: z */
    public static final String f19485z = "color";

    /* renamed from: N */
    public final String f19486N;

    /* renamed from: O */
    public final String f19487O;

    /* renamed from: P */
    public final boolean f19488P;

    /* renamed from: Q */
    public final long f19489Q;

    /* renamed from: R */
    public final long f19490R;

    /* renamed from: S */
    public final TtmlStyle f19491S;

    /* renamed from: T */
    public final String f19492T;

    /* renamed from: U */
    private final String[] f19493U;

    /* renamed from: V */
    private final HashMap<String, Integer> f19494V;

    /* renamed from: W */
    private final HashMap<String, Integer> f19495W;

    /* renamed from: X */
    private List<TtmlNode> f19496X;

    /* renamed from: a */
    public static TtmlNode m23704a(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m23693a(str), C2423C.f15137b, C2423C.f15137b, null, null, "");
    }

    /* renamed from: a */
    public static TtmlNode m23703a(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2) {
        return new TtmlNode(str, null, j, j2, ttmlStyle, strArr, str2);
    }

    private TtmlNode(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3) {
        this.f19486N = str;
        this.f19487O = str2;
        this.f19491S = ttmlStyle;
        this.f19493U = strArr;
        this.f19488P = str2 != null;
        this.f19489Q = j;
        this.f19490R = j2;
        this.f19492T = (String) Assertions.m22991a(str3);
        this.f19494V = new HashMap<>();
        this.f19495W = new HashMap<>();
    }

    /* renamed from: a */
    public boolean m23709a(long j) {
        return (this.f19489Q == C2423C.f15137b && this.f19490R == C2423C.f15137b) || (this.f19489Q <= j && this.f19490R == C2423C.f15137b) || ((this.f19489Q == C2423C.f15137b && j < this.f19490R) || (this.f19489Q <= j && j < this.f19490R));
    }

    /* renamed from: a */
    public void m23705a(TtmlNode bVar) {
        if (this.f19496X == null) {
            this.f19496X = new ArrayList();
        }
        this.f19496X.add(bVar);
    }

    /* renamed from: a */
    public TtmlNode m23710a(int i) {
        List<TtmlNode> list = this.f19496X;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: a */
    public int m23711a() {
        List<TtmlNode> list = this.f19496X;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: b */
    public long[] m23699b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m23700a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i++;
            jArr[i] = it.next().longValue();
        }
        return jArr;
    }

    /* renamed from: a */
    private void m23700a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = f19464e.equals(this.f19486N);
        if (z || equals) {
            long j = this.f19489Q;
            if (j != C2423C.f15137b) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f19490R;
            if (j2 != C2423C.f15137b) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f19496X != null) {
            for (int i = 0; i < this.f19496X.size(); i++) {
                this.f19496X.get(i).m23700a(treeSet, z || equals);
            }
        }
    }

    /* renamed from: c */
    public String[] m23697c() {
        return this.f19493U;
    }

    /* renamed from: a */
    public List<Cue> m23708a(long j, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2) {
        TreeMap treeMap = new TreeMap();
        m23707a(j, false, this.f19492T, (Map<String, SpannableStringBuilder>) treeMap);
        m23698b(j, map, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion cVar = map2.get(entry.getKey());
            arrayList.add(new Cue(m23706a((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, cVar.f19499c, cVar.f19500d, cVar.f19501e, cVar.f19498b, Integer.MIN_VALUE, cVar.f19502f, cVar.f19503g, cVar.f19504h));
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m23707a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.f19494V.clear();
        this.f19495W.clear();
        if (!f19471l.equals(this.f19486N)) {
            if (!"".equals(this.f19492T)) {
                str = this.f19492T;
            }
            if (this.f19488P && z) {
                m23702a(str, map).append((CharSequence) this.f19487O);
            } else if (f19466g.equals(this.f19486N) && z) {
                m23702a(str, map).append('\n');
            } else if (m23709a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.f19494V.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = f19464e.equals(this.f19486N);
                for (int i = 0; i < m23711a(); i++) {
                    m23710a(i).m23707a(j, z || equals, str, map);
                }
                if (equals) {
                    TtmlRenderUtil.m23696a(m23702a(str, map));
                }
                for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                    this.f19495W.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
                }
            }
        }
    }

    /* renamed from: a */
    private static SpannableStringBuilder m23702a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    /* renamed from: b */
    private void m23698b(long j, Map<String, TtmlStyle> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (m23709a(j)) {
            Iterator<Map.Entry<String, Integer>> it = this.f19495W.entrySet().iterator();
            while (true) {
                i = 0;
                if (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    String key = next.getKey();
                    if (this.f19494V.containsKey(key)) {
                        i = this.f19494V.get(key).intValue();
                    }
                    int intValue = next.getValue().intValue();
                    if (i != intValue) {
                        m23701a(map, map2.get(key), i, intValue);
                    }
                }
            }
            while (i < m23711a()) {
                m23710a(i).m23698b(j, map, map2);
                i++;
            }
        }
    }

    /* renamed from: a */
    private void m23701a(Map<String, TtmlStyle> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        TtmlStyle a = TtmlRenderUtil.m23694a(this.f19491S, this.f19493U, map);
        if (a != null) {
            TtmlRenderUtil.m23695a(spannableStringBuilder, i, i2, a);
        }
    }

    /* renamed from: a */
    private SpannableStringBuilder m23706a(SpannableStringBuilder spannableStringBuilder) {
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
