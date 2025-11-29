package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: TtmlNode.java */
/* loaded from: classes.dex */
final class b {
    public static final String A = "";
    public static final String B = "id";
    public static final String C = "origin";
    public static final String D = "extent";
    public static final String E = "displayAlign";
    public static final String F = "backgroundColor";
    public static final String G = "fontStyle";
    public static final String H = "fontSize";
    public static final String I = "fontFamily";
    public static final String J = "fontWeight";
    public static final String K = "color";
    public static final String L = "textDecoration";
    public static final String M = "textAlign";
    public static final String N = "linethrough";
    public static final String O = "nolinethrough";
    public static final String P = "underline";
    public static final String Q = "nounderline";
    public static final String R = "italic";
    public static final String S = "bold";
    public static final String T = "left";
    public static final String U = "center";
    public static final String V = "right";
    public static final String W = "start";
    public static final String X = "end";
    public static final String l = "tt";
    public static final String m = "head";
    public static final String n = "body";
    public static final String o = "div";
    public static final String p = "p";
    public static final String q = "span";
    public static final String r = "br";
    public static final String s = "style";
    public static final String t = "styling";
    public static final String u = "layout";
    public static final String v = "region";
    public static final String w = "metadata";
    public static final String x = "smpte:image";
    public static final String y = "smpte:data";
    public static final String z = "smpte:information";

    /* renamed from: a  reason: collision with root package name */
    public final String f5408a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5409b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5410c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5411d;
    public final long e;
    public final TtmlStyle f;
    public final String g;
    private final String[] h;
    private final HashMap<String, Integer> i;
    private final HashMap<String, Integer> j;
    private List<b> k;

    private b(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3) {
        this.f5408a = str;
        this.f5409b = str2;
        this.f = ttmlStyle;
        this.h = strArr;
        this.f5410c = str2 != null;
        this.f5411d = j;
        this.e = j2;
        this.g = (String) a.a(str3);
        this.i = new HashMap<>();
        this.j = new HashMap<>();
    }

    public static b a(String str) {
        return new b(null, d.a(str), C.f4435b, C.f4435b, null, null, "");
    }

    public long[] b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i++;
            jArr[i] = it.next().longValue();
        }
        return jArr;
    }

    public String[] c() {
        return this.h;
    }

    public static b a(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2) {
        return new b(str, null, j, j2, ttmlStyle, strArr, str2);
    }

    public boolean a(long j) {
        return (this.f5411d == C.f4435b && this.e == C.f4435b) || (this.f5411d <= j && this.e == C.f4435b) || ((this.f5411d == C.f4435b && j < this.e) || (this.f5411d <= j && j < this.e));
    }

    public void a(b bVar) {
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.add(bVar);
    }

    private void b(long j, Map<String, TtmlStyle> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (a(j)) {
            Iterator<Map.Entry<String, Integer>> it = this.j.entrySet().iterator();
            while (true) {
                i = 0;
                if (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    String key = next.getKey();
                    if (this.i.containsKey(key)) {
                        i = this.i.get(key).intValue();
                    }
                    int intValue = next.getValue().intValue();
                    if (i != intValue) {
                        a(map, map2.get(key), i, intValue);
                    }
                }
            }
            while (i < a()) {
                a(i).b(j, map, map2);
                i++;
            }
        }
    }

    public b a(int i) {
        List<b> list = this.k;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int a() {
        List<b> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private void a(TreeSet<Long> treeSet, boolean z2) {
        boolean equals = p.equals(this.f5408a);
        if (z2 || equals) {
            long j = this.f5411d;
            if (j != C.f4435b) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != C.f4435b) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.k != null) {
            for (int i = 0; i < this.k.size(); i++) {
                this.k.get(i).a(treeSet, z2 || equals);
            }
        }
    }

    public List<Cue> a(long j, Map<String, TtmlStyle> map, Map<String, c> map2) {
        TreeMap treeMap = new TreeMap();
        a(j, false, this.g, (Map<String, SpannableStringBuilder>) treeMap);
        b(j, map, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            c cVar = map2.get(entry.getKey());
            arrayList.add(new Cue(a((SpannableStringBuilder) entry.getValue()), (Layout.Alignment) null, cVar.f5414c, cVar.f5415d, cVar.e, cVar.f5413b, Integer.MIN_VALUE, cVar.f, cVar.g, cVar.h));
        }
        return arrayList;
    }

    private void a(long j, boolean z2, String str, Map<String, SpannableStringBuilder> map) {
        this.i.clear();
        this.j.clear();
        if (!w.equals(this.f5408a)) {
            if (!"".equals(this.g)) {
                str = this.g;
            }
            if (this.f5410c && z2) {
                a(str, map).append((CharSequence) this.f5409b);
            } else if (r.equals(this.f5408a) && z2) {
                a(str, map).append('\n');
            } else if (a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.i.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = p.equals(this.f5408a);
                for (int i = 0; i < a(); i++) {
                    a(i).a(j, z2 || equals, str, map);
                }
                if (equals) {
                    d.a(a(str, map));
                }
                for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                    this.j.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
                }
            }
        }
    }

    private static SpannableStringBuilder a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    private void a(Map<String, TtmlStyle> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        TtmlStyle a2 = d.a(this.f, this.h, map);
        if (a2 != null) {
            d.a(spannableStringBuilder, i, i2, a2);
        }
    }

    private SpannableStringBuilder a(SpannableStringBuilder spannableStringBuilder) {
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
