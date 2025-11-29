package com.google.android.exoplayer2.source.smoothstreaming.p322e;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1941p;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2177a;
import p063c.p118i.p119a.p120a.p150l2.C2179c;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2456o0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a */
/* loaded from: classes.dex */
public class C4353a implements AbstractC2177a<C4353a> {

    /* renamed from: a */
    public final int f16545a;

    /* renamed from: b */
    public final int f16546b;

    /* renamed from: c */
    public final int f16547c;

    /* renamed from: d */
    public final boolean f16548d;

    /* renamed from: e */
    public final C4354a f16549e;

    /* renamed from: f */
    public final C4355b[] f16550f;

    /* renamed from: g */
    public final long f16551g;

    /* renamed from: h */
    public final long f16552h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a$a */
    /* loaded from: classes.dex */
    public static class C4354a {

        /* renamed from: a */
        public final UUID f16553a;

        /* renamed from: b */
        public final byte[] f16554b;

        /* renamed from: c */
        public final C1941p[] f16555c;

        public C4354a(UUID uuid, byte[] bArr, C1941p[] c1941pArr) {
            this.f16553a = uuid;
            this.f16554b = bArr;
            this.f16555c = c1941pArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a$b */
    /* loaded from: classes.dex */
    public static class C4355b {

        /* renamed from: a */
        public final int f16556a;

        /* renamed from: b */
        public final String f16557b;

        /* renamed from: c */
        public final long f16558c;

        /* renamed from: d */
        public final String f16559d;

        /* renamed from: e */
        public final int f16560e;

        /* renamed from: f */
        public final int f16561f;

        /* renamed from: g */
        public final int f16562g;

        /* renamed from: h */
        public final int f16563h;

        /* renamed from: i */
        public final String f16564i;

        /* renamed from: j */
        public final C2503v0[] f16565j;

        /* renamed from: k */
        public final int f16566k;

        /* renamed from: l */
        private final String f16567l;

        /* renamed from: m */
        private final String f16568m;

        /* renamed from: n */
        private final List<Long> f16569n;

        /* renamed from: o */
        private final long[] f16570o;

        /* renamed from: p */
        private final long f16571p;

        public C4355b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, C2503v0[] c2503v0Arr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, c2503v0Arr, list, C2458p0.m11913J0(list, 1000000L, j), C2458p0.m11911I0(j2, 1000000L, j));
        }

        private C4355b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, C2503v0[] c2503v0Arr, List<Long> list, long[] jArr, long j2) {
            this.f16567l = str;
            this.f16568m = str2;
            this.f16556a = i;
            this.f16557b = str3;
            this.f16558c = j;
            this.f16559d = str4;
            this.f16560e = i2;
            this.f16561f = i3;
            this.f16562g = i4;
            this.f16563h = i5;
            this.f16564i = str5;
            this.f16565j = c2503v0Arr;
            this.f16569n = list;
            this.f16570o = jArr;
            this.f16571p = j2;
            this.f16566k = list.size();
        }

        /* renamed from: a */
        public Uri mo15322a(int i, int i2) {
            boolean z = true;
            C2427f.m11767f(this.f16565j != null);
            C2427f.m11767f(this.f16569n != null);
            if (i2 >= this.f16569n.size()) {
                z = false;
            }
            C2427f.m11767f(z);
            String num = Integer.toString(this.f16565j[i].f10658h);
            String l = this.f16569n.get(i2).toString();
            return C2456o0.m11890d(this.f16567l, this.f16568m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }

        /* renamed from: b */
        public C4355b mo15323b(C2503v0[] c2503v0Arr) {
            return new C4355b(this.f16567l, this.f16568m, this.f16556a, this.f16557b, this.f16558c, this.f16559d, this.f16560e, this.f16561f, this.f16562g, this.f16563h, this.f16564i, c2503v0Arr, this.f16569n, this.f16570o, this.f16571p);
        }

        /* renamed from: c */
        public long mo15324c(int i) {
            if (i == this.f16566k - 1) {
                return this.f16571p;
            }
            long[] jArr = this.f16570o;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: d */
        public int mo15325d(long j) {
            return C2458p0.m11960h(this.f16570o, j, true, true);
        }

        /* renamed from: e */
        public long mo15326e(int i) {
            return this.f16570o[i];
        }
    }

    private C4353a(int i, int i2, long j, long j2, int i3, boolean z, C4354a c4354a, C4355b[] c4355bArr) {
        this.f16545a = i;
        this.f16546b = i2;
        this.f16551g = j;
        this.f16552h = j2;
        this.f16547c = i3;
        this.f16548d = z;
        this.f16549e = c4354a;
        this.f16550f = c4355bArr;
    }

    public C4353a(int i, int i2, long j, long j2, long j3, int i3, boolean z, C4354a c4354a, C4355b[] c4355bArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : C2458p0.m11911I0(j2, 1000000L, j), j3 != 0 ? C2458p0.m11911I0(j3, 1000000L, j) : -9223372036854775807L, i3, z, c4354a, c4355bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2177a
    /* renamed from: b */
    public final C4353a mo8203a(List<C2179c> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C4355b c4355b = null;
        int i = 0;
        while (i < arrayList.size()) {
            C2179c c2179c = (C2179c) arrayList.get(i);
            C4355b c4355b2 = this.f16550f[c2179c.f9379b];
            if (c4355b2 != c4355b && c4355b != null) {
                arrayList2.add(c4355b.mo15323b((C2503v0[]) arrayList3.toArray(new C2503v0[0])));
                arrayList3.clear();
            }
            arrayList3.add(c4355b2.f16565j[c2179c.f9380c]);
            i++;
            c4355b = c4355b2;
        }
        if (c4355b != null) {
            arrayList2.add(c4355b.mo15323b((C2503v0[]) arrayList3.toArray(new C2503v0[0])));
        }
        return new C4353a(this.f16545a, this.f16546b, this.f16551g, this.f16552h, this.f16547c, this.f16548d, this.f16549e, (C4355b[]) arrayList2.toArray(new C4355b[0]));
    }
}
