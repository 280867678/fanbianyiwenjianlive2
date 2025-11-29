package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import com.google.android.exoplayer2.text.b;
import com.google.android.exoplayer2.util.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: TtmlNode.java */
/* renamed from: pf  reason: default package */
/* loaded from: classes.dex */
final class pf {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final sf f;
    public final String g;
    private final String[] h;
    private final HashMap<String, Integer> i;
    private final HashMap<String, Integer> j;
    private List<pf> k;

    private pf(String str, String str2, long j, long j2, sf sfVar, String[] strArr, String str3) {
        this.a = str;
        this.b = str2;
        this.f = sfVar;
        this.h = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        a.a(str3);
        this.g = str3;
        this.i = new HashMap<>();
        this.j = new HashMap<>();
    }

    public static pf a(String str) {
        return new pf(null, rf.a(str), -9223372036854775807L, -9223372036854775807L, null, null, "");
    }

    public long[] b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it2 = treeSet.iterator();
        while (it2.hasNext()) {
            i++;
            jArr[i] = it2.next().longValue();
        }
        return jArr;
    }

    public static pf a(String str, long j, long j2, sf sfVar, String[] strArr, String str2) {
        return new pf(str, null, j, j2, sfVar, strArr, str2);
    }

    public boolean a(long j) {
        return (this.d == -9223372036854775807L && this.e == -9223372036854775807L) || (this.d <= j && this.e == -9223372036854775807L) || ((this.d == -9223372036854775807L && j < this.e) || (this.d <= j && j < this.e));
    }

    public void a(pf pfVar) {
        if (this.k == null) {
            this.k = new ArrayList();
        }
        this.k.add(pfVar);
    }

    private void b(long j, Map<String, sf> map, Map<String, SpannableStringBuilder> map2) {
        int i;
        if (a(j)) {
            Iterator<Map.Entry<String, Integer>> it2 = this.j.entrySet().iterator();
            while (true) {
                i = 0;
                if (it2.hasNext()) {
                    Map.Entry<String, Integer> next = it2.next();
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

    public pf a(int i) {
        List<pf> list = this.k;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int a() {
        List<pf> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    private void a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.a);
        if (z || equals) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.k != null) {
            for (int i = 0; i < this.k.size(); i++) {
                this.k.get(i).a(treeSet, z || equals);
            }
        }
    }

    public List<b> a(long j, Map<String, sf> map, Map<String, qf> map2) {
        TreeMap treeMap = new TreeMap();
        a(j, false, this.g, (Map<String, SpannableStringBuilder>) treeMap);
        b(j, map, treeMap);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            qf qfVar = map2.get(entry.getKey());
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) entry.getValue();
            a(spannableStringBuilder);
            arrayList.add(new b(spannableStringBuilder, (Layout.Alignment) null, qfVar.c, qfVar.d, qfVar.e, qfVar.b, Integer.MIN_VALUE, qfVar.f, qfVar.g, qfVar.h));
        }
        return arrayList;
    }

    private void a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.i.clear();
        this.j.clear();
        if (!"metadata".equals(this.a)) {
            if (!"".equals(this.g)) {
                str = this.g;
            }
            if (this.c && z) {
                a(str, map).append((CharSequence) this.b);
            } else if ("br".equals(this.a) && z) {
                a(str, map).append('\n');
            } else if (a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.i.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = "p".equals(this.a);
                for (int i = 0; i < a(); i++) {
                    a(i).a(j, z || equals, str, map);
                }
                if (equals) {
                    rf.a(a(str, map));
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

    private void a(Map<String, sf> map, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        sf a = rf.a(this.f, this.h, map);
        if (a != null) {
            rf.a(spannableStringBuilder, i, i2, a);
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
