package com.google.android.exoplayer2.source.smoothstreaming.p321e;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1959p;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2195a;
import p063c.p118i.p119a.p120a.p150l2.C2197c;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2474o0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a */
/* loaded from: classes.dex */
public class C4375a implements AbstractC2195a<C4375a> {

    /* renamed from: a */
    public final int f16558a;

    /* renamed from: b */
    public final int f16559b;

    /* renamed from: c */
    public final int f16560c;

    /* renamed from: d */
    public final boolean f16561d;

    /* renamed from: e */
    public final C4376a f16562e;

    /* renamed from: f */
    public final C4377b[] f16563f;

    /* renamed from: g */
    public final long f16564g;

    /* renamed from: h */
    public final long f16565h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a$a */
    /* loaded from: classes.dex */
    public static class C4376a {

        /* renamed from: a */
        public final UUID f16566a;

        /* renamed from: b */
        public final byte[] f16567b;

        /* renamed from: c */
        public final C1959p[] f16568c;

        public C4376a(UUID uuid, byte[] bArr, C1959p[] c1959pArr) {
            this.f16566a = uuid;
            this.f16567b = bArr;
            this.f16568c = c1959pArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a$b */
    /* loaded from: classes.dex */
    public static class C4377b {

        /* renamed from: a */
        public final int f16569a;

        /* renamed from: b */
        public final String f16570b;

        /* renamed from: c */
        public final long f16571c;

        /* renamed from: d */
        public final String f16572d;

        /* renamed from: e */
        public final int f16573e;

        /* renamed from: f */
        public final int f16574f;

        /* renamed from: g */
        public final int f16575g;

        /* renamed from: h */
        public final int f16576h;

        /* renamed from: i */
        public final String f16577i;

        /* renamed from: j */
        public final C2521v0[] f16578j;

        /* renamed from: k */
        public final int f16579k;

        /* renamed from: l */
        private final String f16580l;

        /* renamed from: m */
        private final String f16581m;

        /* renamed from: n */
        private final List<Long> f16582n;

        /* renamed from: o */
        private final long[] f16583o;

        /* renamed from: p */
        private final long f16584p;

        public C4377b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, C2521v0[] c2521v0Arr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, c2521v0Arr, list, C2476p0.m17436J0(list, 1000000L, j), C2476p0.m17438I0(j2, 1000000L, j));
        }

        private C4377b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, C2521v0[] c2521v0Arr, List<Long> list, long[] jArr, long j2) {
            this.f16580l = str;
            this.f16581m = str2;
            this.f16569a = i;
            this.f16570b = str3;
            this.f16571c = j;
            this.f16572d = str4;
            this.f16573e = i2;
            this.f16574f = i3;
            this.f16575g = i4;
            this.f16576h = i5;
            this.f16577i = str5;
            this.f16578j = c2521v0Arr;
            this.f16582n = list;
            this.f16583o = jArr;
            this.f16584p = j2;
            this.f16579k = list.size();
        }

        /* renamed from: a */
        public Uri m11703a(int i, int i2) {
            boolean z = true;
            C2445f.m17559f(this.f16578j != null);
            C2445f.m17559f(this.f16582n != null);
            if (i2 >= this.f16582n.size()) {
                z = false;
            }
            C2445f.m17559f(z);
            String num = Integer.toString(this.f16578j[i].f10664h);
            String l = this.f16582n.get(i2).toString();
            return C2474o0.m17459d(this.f16580l, this.f16581m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }

        /* renamed from: b */
        public C4377b m11702b(C2521v0[] c2521v0Arr) {
            return new C4377b(this.f16580l, this.f16581m, this.f16569a, this.f16570b, this.f16571c, this.f16572d, this.f16573e, this.f16574f, this.f16575g, this.f16576h, this.f16577i, c2521v0Arr, this.f16582n, this.f16583o, this.f16584p);
        }

        /* renamed from: c */
        public long m11701c(int i) {
            if (i == this.f16579k - 1) {
                return this.f16584p;
            }
            long[] jArr = this.f16583o;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: d */
        public int m11700d(long j) {
            return C2476p0.m17389h(this.f16583o, j, true, true);
        }

        /* renamed from: e */
        public long m11699e(int i) {
            return this.f16583o[i];
        }
    }

    private C4375a(int i, int i2, long j, long j2, int i3, boolean z, C4376a c4376a, C4377b[] c4377bArr) {
        this.f16558a = i;
        this.f16559b = i2;
        this.f16564g = j;
        this.f16565h = j2;
        this.f16560c = i3;
        this.f16561d = z;
        this.f16562e = c4376a;
        this.f16563f = c4377bArr;
    }

    public C4375a(int i, int i2, long j, long j2, long j3, int i3, boolean z, C4376a c4376a, C4377b[] c4377bArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : C2476p0.m17438I0(j2, 1000000L, j), j3 != 0 ? C2476p0.m17438I0(j3, 1000000L, j) : -9223372036854775807L, i3, z, c4376a, c4377bArr);
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2195a
    /* renamed from: b */
    public final C4375a mo11705a(List<C2197c> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C4377b c4377b = null;
        int i = 0;
        while (i < arrayList.size()) {
            C2197c c2197c = (C2197c) arrayList.get(i);
            C4377b c4377b2 = this.f16563f[c2197c.f9385b];
            if (c4377b2 != c4377b && c4377b != null) {
                arrayList2.add(c4377b.m11702b((C2521v0[]) arrayList3.toArray(new C2521v0[0])));
                arrayList3.clear();
            }
            arrayList3.add(c4377b2.f16578j[c2197c.f9386c]);
            i++;
            c4377b = c4377b2;
        }
        if (c4377b != null) {
            arrayList2.add(c4377b.m11702b((C2521v0[]) arrayList3.toArray(new C2521v0[0])));
        }
        return new C4375a(this.f16558a, this.f16559b, this.f16564g, this.f16565h, this.f16560c, this.f16561d, this.f16562e, (C4377b[]) arrayList2.toArray(new C4377b[0]));
    }
}
