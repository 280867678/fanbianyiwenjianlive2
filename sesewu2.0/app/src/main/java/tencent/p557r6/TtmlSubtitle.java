package tencent.p557r6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.TreeSet;
import tencent.p340k6.Cue;
import tencent.p340k6.Subtitle;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.r6.g */
/* loaded from: classes.dex */
public final class TtmlSubtitle implements Subtitle {

    /* renamed from: a */
    public final TtmlNode f18626a;

    /* renamed from: b */
    public final long[] f18627b;

    /* renamed from: c */
    public final Map<String, TtmlStyle> f18628c;

    /* renamed from: d */
    public final Map<String, TtmlRegion> f18629d;

    /* renamed from: e */
    public final Map<String, String> f18630e;

    public TtmlSubtitle(TtmlNode dVar, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        this.f18626a = dVar;
        this.f18629d = map2;
        this.f18630e = map3;
        this.f18628c = Collections.unmodifiableMap(map);
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        dVar.m4393e(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            i++;
            jArr[i] = it.next().longValue();
        }
        this.f18627b = jArr;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: a */
    public int mo3392a(long j) {
        int b = C6958m0.m627b(this.f18627b, j, false, false);
        if (b < this.f18627b.length) {
            return b;
        }
        return -1;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: b */
    public long mo3391b(int i) {
        return this.f18627b[i];
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: f */
    public List<Cue> mo3390f(long j) {
        DeleteTextSpan[] aVarArr;
        TtmlNode dVar = this.f18626a;
        Map<String, TtmlStyle> map = this.f18628c;
        Map<String, TtmlRegion> map2 = this.f18629d;
        Map<String, String> map3 = this.f18630e;
        Objects.requireNonNull(dVar);
        ArrayList arrayList = new ArrayList();
        dVar.m4390h(j, dVar.f18591h, arrayList);
        TreeMap treeMap = new TreeMap();
        dVar.m4388j(j, false, dVar.f18591h, treeMap);
        dVar.m4389i(j, map, map2, dVar.f18591h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                TtmlRegion eVar = map2.get(pair.first);
                Objects.requireNonNull(eVar);
                arrayList2.add(new Cue(null, null, null, decodeByteArray, eVar.f18599c, 0, eVar.f18601e, eVar.f18598b, 0, Integer.MIN_VALUE, -3.4028235E38f, eVar.f18602f, eVar.f18603g, false, -16777216, eVar.f18606j, 0.0f, null));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion eVar2 = map2.get(entry.getKey());
            Objects.requireNonNull(eVar2);
            Cue.C2844b bVar = (Cue.C2844b) entry.getValue();
            CharSequence charSequence = bVar.f12581a;
            Objects.requireNonNull(charSequence);
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (DeleteTextSpan aVar : (DeleteTextSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DeleteTextSpan.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), (CharSequence) "");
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
            float f = eVar2.f18599c;
            int i9 = eVar2.f18600d;
            bVar.f12585e = f;
            bVar.f12586f = i9;
            bVar.f12587g = eVar2.f18601e;
            bVar.f12588h = eVar2.f18598b;
            bVar.f12592l = eVar2.f18602f;
            float f2 = eVar2.f18605i;
            int i10 = eVar2.f18604h;
            bVar.f12591k = f2;
            bVar.f12590j = i10;
            bVar.f12596p = eVar2.f18606j;
            arrayList2.add(bVar.m7456a());
        }
        return arrayList2;
    }

    @Override // tencent.p340k6.Subtitle
    /* renamed from: g */
    public int mo3389g() {
        return this.f18627b.length;
    }
}
