package p067e.p170j.p171a.p172a.p205s0.p211q;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.Nullable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.s0.q.b */
/* loaded from: classes.dex */
public final class TtmlNode {
    @Nullable

    /* renamed from: a */
    public final String f15946a;
    @Nullable

    /* renamed from: b */
    public final String f15947b;

    /* renamed from: c */
    public final boolean f15948c;

    /* renamed from: d */
    public final long f15949d;

    /* renamed from: e */
    public final long f15950e;
    @Nullable

    /* renamed from: f */
    public final TtmlStyle f15951f;
    @Nullable

    /* renamed from: g */
    public final String[] f15952g;

    /* renamed from: h */
    public final String f15953h;
    @Nullable

    /* renamed from: i */
    public final String f15954i;

    /* renamed from: j */
    public final HashMap<String, Integer> f15955j;

    /* renamed from: k */
    public final HashMap<String, Integer> f15956k;

    /* renamed from: l */
    public List<TtmlNode> f15957l;

    public TtmlNode(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable TtmlStyle eVar, @Nullable String[] strArr, String str3, @Nullable String str4) {
        this.f15946a = str;
        this.f15947b = str2;
        this.f15954i = str4;
        this.f15951f = eVar;
        this.f15952g = strArr;
        this.f15948c = str2 != null;
        this.f15949d = j;
        this.f15950e = j2;
        Assertions.m6345a(str3);
        this.f15953h = str3;
        this.f15955j = new HashMap<>();
        this.f15956k = new HashMap<>();
    }

    /* renamed from: a */
    public static TtmlNode m6807a(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m6798a(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null);
    }

    /* renamed from: b */
    public long[] m6802b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        m6803a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i++;
            jArr[i] = it.next().longValue();
        }
        return jArr;
    }

    /* renamed from: a */
    public static TtmlNode m6806a(@Nullable String str, long j, long j2, @Nullable TtmlStyle eVar, @Nullable String[] strArr, String str2, @Nullable String str3) {
        return new TtmlNode(str, null, j, j2, eVar, strArr, str2, str3);
    }

    /* renamed from: a */
    public boolean m6814a(long j) {
        return (this.f15949d == -9223372036854775807L && this.f15950e == -9223372036854775807L) || (this.f15949d <= j && this.f15950e == -9223372036854775807L) || ((this.f15949d == -9223372036854775807L && j < this.f15950e) || (this.f15949d <= j && j < this.f15950e));
    }

    /* renamed from: a */
    public void m6808a(TtmlNode bVar) {
        if (this.f15957l == null) {
            this.f15957l = new ArrayList();
        }
        this.f15957l.add(bVar);
    }

    /* renamed from: a */
    public TtmlNode m6815a(int i) {
        List<TtmlNode> list = this.f15957l;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: a */
    public int m6816a() {
        List<TtmlNode> list = this.f15957l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: a */
    public final void m6803a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.f15946a);
        boolean equals2 = "div".equals(this.f15946a);
        if (z || equals || (equals2 && this.f15954i != null)) {
            long j = this.f15949d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f15950e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f15957l != null) {
            for (int i = 0; i < this.f15957l.size(); i++) {
                this.f15957l.get(i).m6803a(treeSet, z || equals);
            }
        }
    }

    /* renamed from: a */
    public List<Cue> m6811a(long j, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        m6813a(j, this.f15953h, arrayList);
        TreeMap treeMap = new TreeMap();
        m6810a(j, false, this.f15953h, (Map<String, SpannableStringBuilder>) treeMap);
        m6812a(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                TtmlRegion cVar = map2.get(pair.first);
                arrayList2.add(new Cue(decodeByteArray, cVar.f15959b, 1, cVar.f15960c, cVar.f15962e, cVar.f15963f, Float.MIN_VALUE));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion cVar2 = map2.get(entry.getKey());
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) entry.getValue();
            m6809a(spannableStringBuilder);
            arrayList2.add(new Cue(spannableStringBuilder, (Layout.Alignment) null, cVar2.f15960c, cVar2.f15961d, cVar2.f15962e, cVar2.f15959b, Integer.MIN_VALUE, cVar2.f15963f, cVar2.f15964g, cVar2.f15965h));
        }
        return arrayList2;
    }

    /* renamed from: a */
    public final void m6813a(long j, String str, List<Pair<String, String>> list) {
        String str2;
        if (!"".equals(this.f15953h)) {
            str = this.f15953h;
        }
        if (!m6814a(j) || !"div".equals(this.f15946a) || (str2 = this.f15954i) == null) {
            for (int i = 0; i < m6816a(); i++) {
                m6815a(i).m6813a(j, str, list);
            }
            return;
        }
        list.add(new Pair<>(str, str2));
    }

    /* renamed from: a */
    public final void m6810a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.f15955j.clear();
        this.f15956k.clear();
        if (!"metadata".equals(this.f15946a)) {
            if (!"".equals(this.f15953h)) {
                str = this.f15953h;
            }
            if (this.f15948c && z) {
                m6805a(str, map).append((CharSequence) this.f15947b);
            } else if ("br".equals(this.f15946a) && z) {
                m6805a(str, map).append('\n');
            } else if (m6814a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.f15955j.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = "p".equals(this.f15946a);
                for (int i = 0; i < m6816a(); i++) {
                    m6815a(i).m6810a(j, z || equals, str, map);
                }
                if (equals) {
                    TtmlRenderUtil.m6801a(m6805a(str, map));
                }
                for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                    this.f15956k.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
                }
            }
        }
    }

    /* renamed from: a */
    public static SpannableStringBuilder m6805a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    /* renamed from: a */
    public final void m6812a(long j, Map<String, TtmlStyle> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (m6814a(j)) {
            Iterator<Map.Entry<String, Integer>> it = this.f15956k.entrySet().iterator();
            while (true) {
                i = 0;
                if (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    String key = next.getKey();
                    if (this.f15955j.containsKey(key)) {
                        i = this.f15955j.get(key).intValue();
                    }
                    int intValue = next.getValue().intValue();
                    if (i != intValue) {
                        m6804a(map, map2.get(key), i, intValue);
                    }
                }
            }
            while (i < m6816a()) {
                m6815a(i).m6812a(j, map, map2);
                i++;
            }
        }
    }

    /* renamed from: a */
    public final void m6804a(Map<String, TtmlStyle> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        TtmlStyle a = TtmlRenderUtil.m6799a(this.f15951f, this.f15952g, map);
        if (a != null) {
            TtmlRenderUtil.m6800a(spannableStringBuilder, i, i2, a);
        }
    }

    /* renamed from: a */
    public final SpannableStringBuilder m6809a(SpannableStringBuilder spannableStringBuilder) {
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
