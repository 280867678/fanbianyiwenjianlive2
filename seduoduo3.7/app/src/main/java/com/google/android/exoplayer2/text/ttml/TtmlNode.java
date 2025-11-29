package com.google.android.exoplayer2.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class TtmlNode {
    @Nullable

    /* renamed from: a */
    public final String f18307a;
    @Nullable

    /* renamed from: b */
    public final String f18308b;

    /* renamed from: c */
    public final boolean f18309c;

    /* renamed from: d */
    public final long f18310d;

    /* renamed from: e */
    public final long f18311e;
    @Nullable

    /* renamed from: f */
    public final TtmlStyle f18312f;
    @Nullable

    /* renamed from: g */
    public final String[] f18313g;

    /* renamed from: h */
    public final String f18314h;
    @Nullable

    /* renamed from: i */
    public final String f18315i;
    @Nullable

    /* renamed from: j */
    public final TtmlNode f18316j;

    /* renamed from: k */
    public final HashMap<String, Integer> f18317k;

    /* renamed from: l */
    public final HashMap<String, Integer> f18318l;

    /* renamed from: m */
    public List<TtmlNode> f18319m;

    public TtmlNode(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable TtmlStyle ttmlStyle, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable TtmlNode ttmlNode) {
        this.f18307a = str;
        this.f18308b = str2;
        this.f18315i = str4;
        this.f18312f = ttmlStyle;
        this.f18313g = strArr;
        this.f18309c = str2 != null;
        this.f18310d = j;
        this.f18311e = j2;
        Assertions.m25717a(str3);
        this.f18314h = str3;
        this.f18316j = ttmlNode;
        this.f18317k = new HashMap<>();
        this.f18318l = new HashMap<>();
    }

    /* renamed from: a */
    public static TtmlNode m26757a(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m26746a(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: b */
    public long[] m26752b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m26753a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i++;
            jArr[i] = it.next().longValue();
        }
        return jArr;
    }

    @Nullable
    /* renamed from: c */
    public String[] m26751c() {
        return this.f18313g;
    }

    /* renamed from: a */
    public static TtmlNode m26756a(@Nullable String str, long j, long j2, @Nullable TtmlStyle ttmlStyle, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable TtmlNode ttmlNode) {
        return new TtmlNode(str, null, j, j2, ttmlStyle, strArr, str2, str3, ttmlNode);
    }

    /* renamed from: a */
    public boolean m26764a(long j) {
        return (this.f18310d == -9223372036854775807L && this.f18311e == -9223372036854775807L) || (this.f18310d <= j && this.f18311e == -9223372036854775807L) || ((this.f18310d == -9223372036854775807L && j < this.f18311e) || (this.f18310d <= j && j < this.f18311e));
    }

    /* renamed from: a */
    public void m26758a(TtmlNode ttmlNode) {
        if (this.f18319m == null) {
            this.f18319m = new ArrayList();
        }
        this.f18319m.add(ttmlNode);
    }

    /* renamed from: a */
    public TtmlNode m26765a(int i) {
        List<TtmlNode> list = this.f18319m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: a */
    public int m26766a() {
        List<TtmlNode> list = this.f18319m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public final void m26753a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.f18307a);
        boolean equals2 = "div".equals(this.f18307a);
        if (z || equals || (equals2 && this.f18315i != null)) {
            long j = this.f18310d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f18311e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f18319m != null) {
            for (int i = 0; i < this.f18319m.size(); i++) {
                this.f18319m.get(i).m26753a(treeSet, z || equals);
            }
        }
    }

    /* renamed from: a */
    public List<Cue> m26761a(long j, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m26763a(j, this.f18314h, arrayList);
        TreeMap treeMap = new TreeMap();
        m26760a(j, false, this.f18314h, (Map<String, Cue.Builder>) treeMap);
        m26762a(j, map, map2, this.f18314h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                TtmlRegion ttmlRegion = map2.get(pair.first);
                Assertions.m25717a(ttmlRegion);
                TtmlRegion ttmlRegion2 = ttmlRegion;
                arrayList2.add(new Cue.Builder().m26972a(decodeByteArray).m26968b(ttmlRegion2.f18321b).m26966b(0).m26974a(ttmlRegion2.f18322c, 0).m26973a(ttmlRegion2.f18324e).m26960d(ttmlRegion2.f18325f).m26975a(ttmlRegion2.f18326g).m26962c(ttmlRegion2.f18329j).m26976a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion ttmlRegion3 = map2.get(entry.getKey());
            Assertions.m25717a(ttmlRegion3);
            TtmlRegion ttmlRegion4 = ttmlRegion3;
            Cue.Builder builder = (Cue.Builder) entry.getValue();
            CharSequence e = builder.m26958e();
            Assertions.m25717a(e);
            m26759a((SpannableStringBuilder) e);
            builder.m26974a(ttmlRegion4.f18322c, ttmlRegion4.f18323d);
            builder.m26973a(ttmlRegion4.f18324e);
            builder.m26968b(ttmlRegion4.f18321b);
            builder.m26960d(ttmlRegion4.f18325f);
            builder.m26967b(ttmlRegion4.f18328i, ttmlRegion4.f18327h);
            builder.m26962c(ttmlRegion4.f18329j);
            arrayList2.add(builder.m26976a());
        }
        return arrayList2;
    }

    /* renamed from: a */
    public final void m26763a(long j, String str, List<Pair<String, String>> list) {
        String str2;
        if (!"".equals(this.f18314h)) {
            str = this.f18314h;
        }
        if (!m26764a(j) || !"div".equals(this.f18307a) || (str2 = this.f18315i) == null) {
            for (int i = 0; i < m26766a(); i++) {
                m26765a(i).m26763a(j, str, list);
            }
            return;
        }
        list.add(new Pair<>(str, str2));
    }

    /* renamed from: a */
    public final void m26760a(long j, boolean z, String str, Map<String, Cue.Builder> map) {
        this.f18317k.clear();
        this.f18318l.clear();
        if (!"metadata".equals(this.f18307a)) {
            if (!"".equals(this.f18314h)) {
                str = this.f18314h;
            }
            if (this.f18309c && z) {
                SpannableStringBuilder a = m26755a(str, map);
                String str2 = this.f18308b;
                Assertions.m25717a(str2);
                a.append((CharSequence) str2);
            } else if ("br".equals(this.f18307a) && z) {
                m26755a(str, map).append('\n');
            } else if (m26764a(j)) {
                for (Map.Entry<String, Cue.Builder> entry : map.entrySet()) {
                    CharSequence e = entry.getValue().m26958e();
                    Assertions.m25717a(e);
                    this.f18317k.put(entry.getKey(), Integer.valueOf(e.length()));
                }
                boolean equals = "p".equals(this.f18307a);
                for (int i = 0; i < m26766a(); i++) {
                    m26765a(i).m26760a(j, z || equals, str, map);
                }
                if (equals) {
                    TtmlRenderUtil.m26749a(m26755a(str, map));
                }
                for (Map.Entry<String, Cue.Builder> entry2 : map.entrySet()) {
                    CharSequence e2 = entry2.getValue().m26958e();
                    Assertions.m25717a(e2);
                    this.f18318l.put(entry2.getKey(), Integer.valueOf(e2.length()));
                }
            }
        }
    }

    /* renamed from: a */
    public static SpannableStringBuilder m26755a(String str, Map<String, Cue.Builder> map) {
        if (!map.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.m26970a(new SpannableStringBuilder());
            map.put(str, builder);
        }
        CharSequence e = map.get(str).m26958e();
        Assertions.m25717a(e);
        return (SpannableStringBuilder) e;
    }

    /* renamed from: a */
    public final void m26762a(long j, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, String str, Map<String, Cue.Builder> map3) {
        int i;
        if (m26764a(j)) {
            String str2 = "".equals(this.f18314h) ? str : this.f18314h;
            Iterator<Map.Entry<String, Integer>> it = this.f18318l.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    String key = next.getKey();
                    int intValue = this.f18317k.containsKey(key) ? this.f18317k.get(key).intValue() : 0;
                    int intValue2 = next.getValue().intValue();
                    if (intValue != intValue2) {
                        Cue.Builder builder = map3.get(key);
                        Assertions.m25717a(builder);
                        Cue.Builder builder2 = builder;
                        TtmlRegion ttmlRegion = map2.get(str2);
                        Assertions.m25717a(ttmlRegion);
                        m26754a(map, builder2, intValue, intValue2, ttmlRegion.f18329j);
                    }
                }
            }
            for (i = 0; i < m26766a(); i++) {
                m26765a(i).m26762a(j, map, map2, str2, map3);
            }
        }
    }

    /* renamed from: a */
    public final void m26754a(Map<String, TtmlStyle> map, Cue.Builder builder, int i, int i2, int i3) {
        TtmlStyle a = TtmlRenderUtil.m26747a(this.f18312f, this.f18313g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.m26958e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            builder.m26970a(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (a != null) {
            TtmlRenderUtil.m26750a(spannableStringBuilder2, i, i2, a, this.f18316j, map, i3);
            if ("p".equals(this.f18307a)) {
                if (a.m26716j() != Float.MAX_VALUE) {
                    builder.m26963c((a.m26716j() * (-90.0f)) / 100.0f);
                }
                if (a.m26714l() != null) {
                    builder.m26965b(a.m26714l());
                }
                if (a.m26719g() != null) {
                    builder.m26971a(a.m26719g());
                }
            }
        }
    }

    /* renamed from: a */
    public static void m26759a(SpannableStringBuilder spannableStringBuilder) {
        DeleteTextSpan[] deleteTextSpanArr;
        for (DeleteTextSpan deleteTextSpan : (DeleteTextSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DeleteTextSpan.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(deleteTextSpan), spannableStringBuilder.getSpanEnd(deleteTextSpan), "");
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
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
    }
}
