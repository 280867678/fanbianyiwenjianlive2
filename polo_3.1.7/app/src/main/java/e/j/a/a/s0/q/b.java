package e.j.a.a.s0.q;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.Nullable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import e.j.a.a.w0.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* compiled from: TtmlNode.java */
/* loaded from: classes.dex */
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final String f10505a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f10506b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f10507c;

    /* renamed from: d  reason: collision with root package name */
    public final long f10508d;

    /* renamed from: e  reason: collision with root package name */
    public final long f10509e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public final e f10510f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public final String[] f10511g;

    /* renamed from: h  reason: collision with root package name */
    public final String f10512h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final String f10513i;
    public final HashMap<String, Integer> j;
    public final HashMap<String, Integer> k;
    public List<b> l;

    public b(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable e eVar, @Nullable String[] strArr, String str3, @Nullable String str4) {
        this.f10505a = str;
        this.f10506b = str2;
        this.f10513i = str4;
        this.f10510f = eVar;
        this.f10511g = strArr;
        this.f10507c = str2 != null;
        this.f10508d = j;
        this.f10509e = j2;
        e.a(str3);
        this.f10512h = str3;
        this.j = new HashMap<>();
        this.k = new HashMap<>();
    }

    public static b a(String str) {
        return new b(null, d.a(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null);
    }

    public long[] b() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i2 = 0;
        a(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i2++;
            jArr[i2] = it.next().longValue();
        }
        return jArr;
    }

    public static b a(@Nullable String str, long j, long j2, @Nullable e eVar, @Nullable String[] strArr, String str2, @Nullable String str3) {
        return new b(str, null, j, j2, eVar, strArr, str2, str3);
    }

    public boolean a(long j) {
        return (this.f10508d == -9223372036854775807L && this.f10509e == -9223372036854775807L) || (this.f10508d <= j && this.f10509e == -9223372036854775807L) || ((this.f10508d == -9223372036854775807L && j < this.f10509e) || (this.f10508d <= j && j < this.f10509e));
    }

    public void a(b bVar) {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        this.l.add(bVar);
    }

    public b a(int i2) {
        List<b> list = this.l;
        if (list != null) {
            return list.get(i2);
        }
        throw new IndexOutOfBoundsException();
    }

    public int a() {
        List<b> list = this.l;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final void a(TreeSet<Long> treeSet, boolean z) {
        boolean equals = "p".equals(this.f10505a);
        boolean equals2 = "div".equals(this.f10505a);
        if (z || equals || (equals2 && this.f10513i != null)) {
            long j = this.f10508d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f10509e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.l != null) {
            for (int i2 = 0; i2 < this.l.size(); i2++) {
                this.l.get(i2).a(treeSet, z || equals);
            }
        }
    }

    public List<e.j.a.a.s0.b> a(long j, Map<String, e> map, Map<String, c> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        a(j, this.f10512h, arrayList);
        TreeMap treeMap = new TreeMap();
        a(j, false, this.f10512h, (Map<String, SpannableStringBuilder>) treeMap);
        a(j, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                c cVar = map2.get(pair.first);
                arrayList2.add(new e.j.a.a.s0.b(decodeByteArray, cVar.f10515b, 1, cVar.f10516c, cVar.f10518e, cVar.f10519f, Float.MIN_VALUE));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            c cVar2 = map2.get(entry.getKey());
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) entry.getValue();
            a(spannableStringBuilder);
            arrayList2.add(new e.j.a.a.s0.b(spannableStringBuilder, (Layout.Alignment) null, cVar2.f10516c, cVar2.f10517d, cVar2.f10518e, cVar2.f10515b, Integer.MIN_VALUE, cVar2.f10519f, cVar2.f10520g, cVar2.f10521h));
        }
        return arrayList2;
    }

    public final void a(long j, String str, List<Pair<String, String>> list) {
        String str2;
        if (!"".equals(this.f10512h)) {
            str = this.f10512h;
        }
        if (!a(j) || !"div".equals(this.f10505a) || (str2 = this.f10513i) == null) {
            for (int i2 = 0; i2 < a(); i2++) {
                a(i2).a(j, str, list);
            }
            return;
        }
        list.add(new Pair<>(str, str2));
    }

    public final void a(long j, boolean z, String str, Map<String, SpannableStringBuilder> map) {
        this.j.clear();
        this.k.clear();
        if (!"metadata".equals(this.f10505a)) {
            if (!"".equals(this.f10512h)) {
                str = this.f10512h;
            }
            if (this.f10507c && z) {
                a(str, map).append((CharSequence) this.f10506b);
            } else if ("br".equals(this.f10505a) && z) {
                a(str, map).append('\n');
            } else if (a(j)) {
                for (Map.Entry<String, SpannableStringBuilder> entry : map.entrySet()) {
                    this.j.put(entry.getKey(), Integer.valueOf(entry.getValue().length()));
                }
                boolean equals = "p".equals(this.f10505a);
                for (int i2 = 0; i2 < a(); i2++) {
                    a(i2).a(j, z || equals, str, map);
                }
                if (equals) {
                    d.a(a(str, map));
                }
                for (Map.Entry<String, SpannableStringBuilder> entry2 : map.entrySet()) {
                    this.k.put(entry2.getKey(), Integer.valueOf(entry2.getValue().length()));
                }
            }
        }
    }

    public static SpannableStringBuilder a(String str, Map<String, SpannableStringBuilder> map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return map.get(str);
    }

    public final void a(long j, Map<String, e> map, Map<String, SpannableStringBuilder> map2) {
        int i2;
        if (a(j)) {
            Iterator<Map.Entry<String, Integer>> it = this.k.entrySet().iterator();
            while (true) {
                i2 = 0;
                if (it.hasNext()) {
                    Map.Entry<String, Integer> next = it.next();
                    String key = next.getKey();
                    if (this.j.containsKey(key)) {
                        i2 = this.j.get(key).intValue();
                    }
                    int intValue = next.getValue().intValue();
                    if (i2 != intValue) {
                        a(map, map2.get(key), i2, intValue);
                    }
                }
            }
            while (i2 < a()) {
                a(i2).a(j, map, map2);
                i2++;
            }
        }
    }

    public final void a(Map<String, e> map, SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
        e a2 = d.a(this.f10510f, this.f10511g, map);
        if (a2 != null) {
            d.a(spannableStringBuilder, i2, i3, a2);
        }
    }

    public final SpannableStringBuilder a(SpannableStringBuilder spannableStringBuilder) {
        int i2;
        int i3;
        int i4 = 0;
        int length = spannableStringBuilder.length();
        for (int i5 = 0; i5 < length; i5++) {
            if (spannableStringBuilder.charAt(i5) == ' ') {
                int i6 = i5 + 1;
                int i7 = i6;
                while (i7 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i7) == ' ') {
                    i7++;
                }
                int i8 = i7 - i6;
                if (i8 > 0) {
                    spannableStringBuilder.delete(i5, i5 + i8);
                    length -= i8;
                }
            }
        }
        if (length > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
            length--;
        }
        int i9 = 0;
        while (true) {
            i2 = length - 1;
            if (i9 >= i2) {
                break;
            }
            if (spannableStringBuilder.charAt(i9) == '\n') {
                int i10 = i9 + 1;
                if (spannableStringBuilder.charAt(i10) == ' ') {
                    spannableStringBuilder.delete(i10, i9 + 2);
                    length--;
                }
            }
            i9++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i2) == ' ') {
            spannableStringBuilder.delete(i2, length);
            length--;
        }
        while (true) {
            i3 = length - 1;
            if (i4 >= i3) {
                break;
            }
            if (spannableStringBuilder.charAt(i4) == ' ') {
                int i11 = i4 + 1;
                if (spannableStringBuilder.charAt(i11) == '\n') {
                    spannableStringBuilder.delete(i4, i11);
                    length--;
                }
            }
            i4++;
        }
        if (length > 0 && spannableStringBuilder.charAt(i3) == '\n') {
            spannableStringBuilder.delete(i3, length);
        }
        return spannableStringBuilder;
    }
}
