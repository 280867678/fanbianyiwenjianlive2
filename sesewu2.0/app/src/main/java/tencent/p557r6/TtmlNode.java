package tencent.p557r6;

import android.text.SpannableStringBuilder;
import android.util.Pair;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import tencent.p340k6.Cue;

/* renamed from: tencent.r6.d */
/* loaded from: classes.dex */
public final class TtmlNode {

    /* renamed from: a */
    public final String f18584a;

    /* renamed from: b */
    public final String f18585b;

    /* renamed from: c */
    public final boolean f18586c;

    /* renamed from: d */
    public final long f18587d;

    /* renamed from: e */
    public final long f18588e;

    /* renamed from: f */
    public final TtmlStyle f18589f;

    /* renamed from: g */
    public final String[] f18590g;

    /* renamed from: h */
    public final String f18591h;

    /* renamed from: i */
    public final String f18592i;

    /* renamed from: j */
    public final TtmlNode f18593j;

    /* renamed from: k */
    public final HashMap<String, Integer> f18594k;

    /* renamed from: l */
    public final HashMap<String, Integer> f18595l;

    /* renamed from: m */
    public List<TtmlNode> f18596m;

    public TtmlNode(String str, String str2, long j, long j2, TtmlStyle fVar, String[] strArr, String str3, String str4, TtmlNode dVar) {
        this.f18584a = str;
        this.f18585b = str2;
        this.f18592i = str4;
        this.f18589f = fVar;
        this.f18590g = strArr;
        this.f18586c = str2 != null;
        this.f18587d = j;
        this.f18588e = j2;
        Objects.requireNonNull(str3);
        this.f18591h = str3;
        this.f18593j = dVar;
        this.f18594k = new HashMap<>();
        this.f18595l = new HashMap<>();
    }

    /* renamed from: b */
    public static TtmlNode m4396b(String str) {
        return new TtmlNode(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* renamed from: f */
    public static SpannableStringBuilder m4392f(String str, Map<String, Cue.C2844b> map) {
        if (!map.containsKey(str)) {
            Cue.C2844b bVar = new Cue.C2844b();
            bVar.f12581a = new SpannableStringBuilder();
            map.put(str, bVar);
        }
        CharSequence charSequence = map.get(str).f12581a;
        Objects.requireNonNull(charSequence);
        return (SpannableStringBuilder) charSequence;
    }

    /* renamed from: a */
    public void m4397a(TtmlNode dVar) {
        if (this.f18596m == null) {
            this.f18596m = new ArrayList();
        }
        this.f18596m.add(dVar);
    }

    /* renamed from: c */
    public TtmlNode m4395c(int i) {
        List<TtmlNode> list = this.f18596m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: d */
    public int m4394d() {
        List<TtmlNode> list = this.f18596m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: e */
    public final void m4393e(TreeSet<Long> treeSet, boolean z) {
        boolean equals = UMCommonContent.f4352ao.equals(this.f18584a);
        boolean equals2 = "div".equals(this.f18584a);
        if (z || equals || (equals2 && this.f18592i != null)) {
            long j = this.f18587d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f18588e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f18596m != null) {
            for (int i = 0; i < this.f18596m.size(); i++) {
                this.f18596m.get(i).m4393e(treeSet, z || equals);
            }
        }
    }

    /* renamed from: g */
    public boolean m4391g(long j) {
        long j2 = this.f18587d;
        return (j2 == -9223372036854775807L && this.f18588e == -9223372036854775807L) || (j2 <= j && this.f18588e == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.f18588e) || (j2 <= j && j < this.f18588e));
    }

    /* renamed from: h */
    public final void m4390h(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.f18591h)) {
            str = this.f18591h;
        }
        if (!m4391g(j) || !"div".equals(this.f18584a) || this.f18592i == null) {
            for (int i = 0; i < m4394d(); i++) {
                m4395c(i).m4390h(j, str, list);
            }
            return;
        }
        list.add(new Pair<>(str, this.f18592i));
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0245 A[SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4389i(long r18, java.util.Map<java.lang.String, tencent.p557r6.TtmlStyle> r20, java.util.Map<java.lang.String, tencent.p557r6.TtmlRegion> r21, java.lang.String r22, java.util.Map<java.lang.String, tencent.p340k6.Cue.C2844b> r23) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p557r6.TtmlNode.m4389i(long, java.util.Map, java.util.Map, java.lang.String, java.util.Map):void");
    }

    /* renamed from: j */
    public final void m4388j(long j, boolean z, String str, Map<String, Cue.C2844b> map) {
        this.f18594k.clear();
        this.f18595l.clear();
        if (!"metadata".equals(this.f18584a)) {
            if (!"".equals(this.f18591h)) {
                str = this.f18591h;
            }
            if (this.f18586c && z) {
                SpannableStringBuilder f = m4392f(str, map);
                String str2 = this.f18585b;
                Objects.requireNonNull(str2);
                f.append((CharSequence) str2);
            } else if ("br".equals(this.f18584a) && z) {
                m4392f(str, map).append('\n');
            } else if (m4391g(j)) {
                for (Map.Entry<String, Cue.C2844b> entry : map.entrySet()) {
                    CharSequence charSequence = entry.getValue().f12581a;
                    Objects.requireNonNull(charSequence);
                    this.f18594k.put(entry.getKey(), Integer.valueOf(charSequence.length()));
                }
                boolean equals = UMCommonContent.f4352ao.equals(this.f18584a);
                for (int i = 0; i < m4394d(); i++) {
                    m4395c(i).m4388j(j, z || equals, str, map);
                }
                if (equals) {
                    SpannableStringBuilder f2 = m4392f(str, map);
                    int length = f2.length();
                    do {
                        length--;
                        if (length < 0) {
                            break;
                        }
                    } while (f2.charAt(length) == ' ');
                    if (length >= 0 && f2.charAt(length) != '\n') {
                        f2.append('\n');
                    }
                }
                for (Map.Entry<String, Cue.C2844b> entry2 : map.entrySet()) {
                    CharSequence charSequence2 = entry2.getValue().f12581a;
                    Objects.requireNonNull(charSequence2);
                    this.f18595l.put(entry2.getKey(), Integer.valueOf(charSequence2.length()));
                }
            }
        }
    }
}
