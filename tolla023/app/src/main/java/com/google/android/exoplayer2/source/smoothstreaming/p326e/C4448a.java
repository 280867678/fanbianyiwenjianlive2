package com.google.android.exoplayer2.source.smoothstreaming.p326e;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1983p;
import p063c.p120j.p121a.p122a.p152l2.AbstractC2219a;
import p063c.p120j.p121a.p122a.p152l2.C2221c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2498o0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a */
/* loaded from: classes.dex */
public class C4448a implements AbstractC2219a<C4448a> {

    /* renamed from: a */
    public final int f16731a;

    /* renamed from: b */
    public final int f16732b;

    /* renamed from: c */
    public final int f16733c;

    /* renamed from: d */
    public final boolean f16734d;

    /* renamed from: e */
    public final C4449a f16735e;

    /* renamed from: f */
    public final C4450b[] f16736f;

    /* renamed from: g */
    public final long f16737g;

    /* renamed from: h */
    public final long f16738h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a$a */
    /* loaded from: classes.dex */
    public static class C4449a {

        /* renamed from: a */
        public final UUID f16739a;

        /* renamed from: b */
        public final byte[] f16740b;

        /* renamed from: c */
        public final C1983p[] f16741c;

        public C4449a(UUID uuid, byte[] bArr, C1983p[] c1983pArr) {
            this.f16739a = uuid;
            this.f16740b = bArr;
            this.f16741c = c1983pArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.e.a$b */
    /* loaded from: classes.dex */
    public static class C4450b {

        /* renamed from: a */
        public final int f16742a;

        /* renamed from: b */
        public final String f16743b;

        /* renamed from: c */
        public final long f16744c;

        /* renamed from: d */
        public final String f16745d;

        /* renamed from: e */
        public final int f16746e;

        /* renamed from: f */
        public final int f16747f;

        /* renamed from: g */
        public final int f16748g;

        /* renamed from: h */
        public final int f16749h;

        /* renamed from: i */
        public final String f16750i;

        /* renamed from: j */
        public final C2545v0[] f16751j;

        /* renamed from: k */
        public final int f16752k;

        /* renamed from: l */
        private final String f16753l;

        /* renamed from: m */
        private final String f16754m;

        /* renamed from: n */
        private final List<Long> f16755n;

        /* renamed from: o */
        private final long[] f16756o;

        /* renamed from: p */
        private final long f16757p;

        public C4450b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, C2545v0[] c2545v0Arr, List<Long> list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, c2545v0Arr, list, C2500p0.m18443J0(list, 1000000L, j), C2500p0.m18445I0(j2, 1000000L, j));
        }

        private C4450b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, C2545v0[] c2545v0Arr, List<Long> list, long[] jArr, long j2) {
            this.f16753l = str;
            this.f16754m = str2;
            this.f16742a = i;
            this.f16743b = str3;
            this.f16744c = j;
            this.f16745d = str4;
            this.f16746e = i2;
            this.f16747f = i3;
            this.f16748g = i4;
            this.f16749h = i5;
            this.f16750i = str5;
            this.f16751j = c2545v0Arr;
            this.f16755n = list;
            this.f16756o = jArr;
            this.f16757p = j2;
            this.f16752k = list.size();
        }

        /* renamed from: a */
        public Uri m12613a(int i, int i2) {
            boolean z = true;
            C2469f.m18566f(this.f16751j != null);
            C2469f.m18566f(this.f16755n != null);
            if (i2 >= this.f16755n.size()) {
                z = false;
            }
            C2469f.m18566f(z);
            String num = Integer.toString(this.f16751j[i].f10692h);
            String l = this.f16755n.get(i2).toString();
            return C2498o0.m18466d(this.f16753l, this.f16754m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }

        /* renamed from: b */
        public C4450b m12612b(C2545v0[] c2545v0Arr) {
            return new C4450b(this.f16753l, this.f16754m, this.f16742a, this.f16743b, this.f16744c, this.f16745d, this.f16746e, this.f16747f, this.f16748g, this.f16749h, this.f16750i, c2545v0Arr, this.f16755n, this.f16756o, this.f16757p);
        }

        /* renamed from: c */
        public long m12611c(int i) {
            if (i == this.f16752k - 1) {
                return this.f16757p;
            }
            long[] jArr = this.f16756o;
            return jArr[i + 1] - jArr[i];
        }

        /* renamed from: d */
        public int m12610d(long j) {
            return C2500p0.m18396h(this.f16756o, j, true, true);
        }

        /* renamed from: e */
        public long m12609e(int i) {
            return this.f16756o[i];
        }
    }

    private C4448a(int i, int i2, long j, long j2, int i3, boolean z, C4449a c4449a, C4450b[] c4450bArr) {
        this.f16731a = i;
        this.f16732b = i2;
        this.f16737g = j;
        this.f16738h = j2;
        this.f16733c = i3;
        this.f16734d = z;
        this.f16735e = c4449a;
        this.f16736f = c4450bArr;
    }

    public C4448a(int i, int i2, long j, long j2, long j3, int i3, boolean z, C4449a c4449a, C4450b[] c4450bArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : C2500p0.m18445I0(j2, 1000000L, j), j3 != 0 ? C2500p0.m18445I0(j3, 1000000L, j) : -9223372036854775807L, i3, z, c4449a, c4450bArr);
    }

    @Override // p063c.p120j.p121a.p122a.p152l2.AbstractC2219a
    /* renamed from: b */
    public final C4448a mo12615a(List<C2221c> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C4450b c4450b = null;
        int i = 0;
        while (i < arrayList.size()) {
            C2221c c2221c = (C2221c) arrayList.get(i);
            C4450b c4450b2 = this.f16736f[c2221c.f9413b];
            if (c4450b2 != c4450b && c4450b != null) {
                arrayList2.add(c4450b.m12612b((C2545v0[]) arrayList3.toArray(new C2545v0[0])));
                arrayList3.clear();
            }
            arrayList3.add(c4450b2.f16751j[c2221c.f9414c]);
            i++;
            c4450b = c4450b2;
        }
        if (c4450b != null) {
            arrayList2.add(c4450b.m12612b((C2545v0[]) arrayList3.toArray(new C2545v0[0])));
        }
        return new C4448a(this.f16731a, this.f16732b, this.f16737g, this.f16738h, this.f16733c, this.f16734d, this.f16735e, (C4450b[]) arrayList2.toArray(new C4450b[0]));
    }
}
