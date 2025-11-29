package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.C2061C;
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
    public static final String f17421A = "textDecoration";

    /* renamed from: B */
    public static final String f17422B = "textAlign";

    /* renamed from: C */
    public static final String f17423C = "linethrough";

    /* renamed from: D */
    public static final String f17424D = "nolinethrough";

    /* renamed from: E */
    public static final String f17425E = "underline";

    /* renamed from: F */
    public static final String f17426F = "nounderline";

    /* renamed from: G */
    public static final String f17427G = "italic";

    /* renamed from: H */
    public static final String f17428H = "bold";

    /* renamed from: I */
    public static final String f17429I = "left";

    /* renamed from: J */
    public static final String f17430J = "center";

    /* renamed from: K */
    public static final String f17431K = "right";

    /* renamed from: L */
    public static final String f17432L = "start";

    /* renamed from: M */
    public static final String f17433M = "end";

    /* renamed from: a */
    public static final String f17434a = "tt";

    /* renamed from: b */
    public static final String f17435b = "head";

    /* renamed from: c */
    public static final String f17436c = "body";

    /* renamed from: d */
    public static final String f17437d = "div";

    /* renamed from: e */
    public static final String f17438e = "p";

    /* renamed from: f */
    public static final String f17439f = "span";

    /* renamed from: g */
    public static final String f17440g = "br";

    /* renamed from: h */
    public static final String f17441h = "style";

    /* renamed from: i */
    public static final String f17442i = "styling";

    /* renamed from: j */
    public static final String f17443j = "layout";

    /* renamed from: k */
    public static final String f17444k = "region";

    /* renamed from: l */
    public static final String f17445l = "metadata";

    /* renamed from: m */
    public static final String f17446m = "smpte:image";

    /* renamed from: n */
    public static final String f17447n = "smpte:data";

    /* renamed from: o */
    public static final String f17448o = "smpte:information";

    /* renamed from: p */
    public static final String f17449p = "";

    /* renamed from: q */
    public static final String f17450q = "id";

    /* renamed from: r */
    public static final String f17451r = "origin";

    /* renamed from: s */
    public static final String f17452s = "extent";

    /* renamed from: t */
    public static final String f17453t = "displayAlign";

    /* renamed from: u */
    public static final String f17454u = "backgroundColor";

    /* renamed from: v */
    public static final String f17455v = "fontStyle";

    /* renamed from: w */
    public static final String f17456w = "fontSize";

    /* renamed from: x */
    public static final String f17457x = "fontFamily";

    /* renamed from: y */
    public static final String f17458y = "fontWeight";

    /* renamed from: z */
    public static final String f17459z = "color";

    /* renamed from: N */
    public final String f17460N;

    /* renamed from: O */
    public final String f17461O;

    /* renamed from: P */
    public final boolean f17462P;

    /* renamed from: Q */
    public final long f17463Q;

    /* renamed from: R */
    public final long f17464R;

    /* renamed from: S */
    public final TtmlStyle f17465S;

    /* renamed from: T */
    public final String f17466T;

    /* renamed from: U */
    private final String[] f17467U;

    /* renamed from: V */
    private final HashMap<String, Integer> f17468V;

    /* renamed from: W */
    private final HashMap<String, Integer> f17469W;

    /* renamed from: X */
    private List<TtmlNode> f17470X;

    /* renamed from: a */
    public static TtmlNode m21119a(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m21108a(str), C2061C.f13111b, C2061C.f13111b, null, null, "");
    }

    /* renamed from: a */
    public static TtmlNode m21118a(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2) {
        return new TtmlNode(str, null, j, j2, ttmlStyle, strArr, str2);
    }

    private TtmlNode(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3) {
        this.f17460N = str;
        this.f17461O = str2;
        this.f17465S = ttmlStyle;
        this.f17467U = strArr;
        this.f17462P = str2 != null;
        this.f17463Q = j;
        this.f17464R = j2;
        this.f17466T = (String) Assertions.m20406a(str3);
        this.f17468V = new HashMap<>();
        this.f17469W = new HashMap<>();
    }

    /* renamed from: a */
    public boolean m21124a(long j) {
        return (this.f17463Q == C2061C.f13111b && this.f17464R == C2061C.f13111b) || (this.f17463Q <= j && this.f17464R == C2061C.f13111b) || ((this.f17463Q == C2061C.f13111b && j < this.f17464R) || (this.f17463Q <= j && j < this.f17464R));
    }

    /* renamed from: a */
    public void m21120a(TtmlNode bVar) {
        if (this.f17470X == null) {
            this.f17470X = new ArrayList();
        }
        this.f17470X.add(bVar);
    }

    /* renamed from: a */
    public TtmlNode m21125a(int i) {
        List<TtmlNode> list = this.f17470X;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: a */
    public int m21126a() {
        List<TtmlNode> list = this.f17470X;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: b */
    public long[] m21114b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m21115a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i++;
            jArr[i] = it.next().longValue();
        }
        return jArr;
    }

    /* renamed from: a */
    private void m21115a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = f17438e.equals(this.f17460N);
        if (z || equals) {
            long j = this.f17463Q;
            if (j != C2061C.f13111b) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f17464R;
            if (j2 != C2061C.f13111b) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f17470X != null) {
            for (int i = 0; i < this.f17470X.size(); i++) {
                this.f17470X.get(i).m21115a(treeSet, z || equals);
            }
        }
    }

    /* renamed from: c */
    public String[] m21112c() {
        return this.f17467U;
    }

    /* renamed from: a */
    public List<Cue> m21123a(long j, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2) {
        TreeMap treeMap = new TreeMap();
        m21122a(j, false, this.f17466T, (Map<String, SpannableStringBuilder>) treeMap);
        m21113b(j, map, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion cVar = map2.get(entry.getKey());
            arrayList.add(new Cue(m21121a((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, cVar.f17473c, cVar.f17474d, cVar.f17475e, cVar.f17472b, Integer.MIN_VALUE, cVar.f17476f, cVar.f17477g, cVar.f17478h));
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m21122a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.f17468V.clear();
        this.f17469W.clear();
        if (!f17445l.equals(this.f17460N)) {
            if (!"".equals(this.f17466T)) {
                str = this.f17466T;
            }
            if (this.f17462P && z) {
                m21117a(str, map).append((CharSequence) this.f17461O);
            } else if (f17440g.equals(this.f17460N) && z) {
                m21117a(str, map).append('\n');
            } else if (m21124a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.f17468V.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = f17438e.equals(this.f17460N);
                for (int i = 0; i < m21126a(); i++) {
                    m21125a(i).m21122a(j, z || equals, str, map);
                }
                if (equals) {
                    TtmlRenderUtil.m21111a(m21117a(str, map));
                }
                for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                    this.f17469W.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
                }
            }
        }
    }

    /* renamed from: a */
    private static SpannableStringBuilder m21117a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    /* renamed from: b */
    private void m21113b(long j, Map<String, TtmlStyle> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (m21124a(j)) {
            Iterator<Map.Entry<String, Integer>> it = this.f17469W.entrySet().iterator();
            while (true) {
                i = 0;
                if (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    String key = next.getKey();
                    if (this.f17468V.containsKey(key)) {
                        i = this.f17468V.get(key).intValue();
                    }
                    int intValue = next.getValue().intValue();
                    if (i != intValue) {
                        m21116a(map, map2.get(key), i, intValue);
                    }
                }
            }
            while (i < m21126a()) {
                m21125a(i).m21113b(j, map, map2);
                i++;
            }
        }
    }

    /* renamed from: a */
    private void m21116a(Map<String, TtmlStyle> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        TtmlStyle a = TtmlRenderUtil.m21109a(this.f17465S, this.f17467U, map);
        if (a != null) {
            TtmlRenderUtil.m21110a(spannableStringBuilder, i, i2, a);
        }
    }

    /* renamed from: a */
    private SpannableStringBuilder m21121a(SpannableStringBuilder spannableStringBuilder) {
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
