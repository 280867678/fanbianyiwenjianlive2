package com.google.android.exoplayer2.source.hls.p320v;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p150l2.C2197c;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.AbstractC2742s;
import p063c.p118i.p182b.p184b.C2751v;

/* renamed from: com.google.android.exoplayer2.source.hls.v.g */
/* loaded from: classes.dex */
public final class C4349g extends AbstractC4356h {

    /* renamed from: d */
    public final int f16402d;

    /* renamed from: e */
    public final long f16403e;

    /* renamed from: f */
    public final long f16404f;

    /* renamed from: g */
    public final boolean f16405g;

    /* renamed from: h */
    public final int f16406h;

    /* renamed from: i */
    public final long f16407i;

    /* renamed from: j */
    public final int f16408j;

    /* renamed from: k */
    public final long f16409k;

    /* renamed from: l */
    public final long f16410l;

    /* renamed from: m */
    public final boolean f16411m;

    /* renamed from: n */
    public final boolean f16412n;

    /* renamed from: o */
    public final C1836t f16413o;

    /* renamed from: p */
    public final List<C4353d> f16414p;

    /* renamed from: q */
    public final List<C4351b> f16415q;

    /* renamed from: r */
    public final Map<Uri, C4352c> f16416r;

    /* renamed from: s */
    public final long f16417s;

    /* renamed from: t */
    public final C4355f f16418t;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$b */
    /* loaded from: classes.dex */
    public static final class C4351b extends C4354e {

        /* renamed from: l */
        public final boolean f16419l;

        /* renamed from: m */
        public final boolean f16420m;

        public C4351b(String str, C4353d c4353d, long j, int i, long j2, C1836t c1836t, String str2, String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, c4353d, j, i, j2, c1836t, str2, str3, j3, j4, z);
            this.f16419l = z2;
            this.f16420m = z3;
        }

        /* renamed from: b */
        public C4351b m11799b(long j, int i) {
            return new C4351b(this.f16426a, this.f16427b, this.f16428c, i, j, this.f16431f, this.f16432g, this.f16433h, this.f16434i, this.f16435j, this.f16436k, this.f16419l, this.f16420m);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$c */
    /* loaded from: classes.dex */
    public static final class C4352c {

        /* renamed from: a */
        public final Uri f16421a;

        /* renamed from: b */
        public final long f16422b;

        /* renamed from: c */
        public final int f16423c;

        public C4352c(Uri uri, long j, int i) {
            this.f16421a = uri;
            this.f16422b = j;
            this.f16423c = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$d */
    /* loaded from: classes.dex */
    public static final class C4353d extends C4354e {

        /* renamed from: l */
        public final String f16424l;

        /* renamed from: m */
        public final List<C4351b> f16425m;

        public C4353d(String str, long j, long j2, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, AbstractC2734q.m16199p());
        }

        public C4353d(String str, C4353d c4353d, String str2, long j, int i, long j2, C1836t c1836t, String str3, String str4, long j3, long j4, boolean z, List<C4351b> list) {
            super(str, c4353d, j, i, j2, c1836t, str3, str4, j3, j4, z);
            this.f16424l = str2;
            this.f16425m = AbstractC2734q.m16202m(list);
        }

        /* renamed from: b */
        public C4353d m11798b(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.f16425m.size(); i2++) {
                C4351b c4351b = this.f16425m.get(i2);
                arrayList.add(c4351b.m11799b(j2, i));
                j2 += c4351b.f16428c;
            }
            return new C4353d(this.f16426a, this.f16427b, this.f16424l, this.f16428c, i, j, this.f16431f, this.f16432g, this.f16433h, this.f16434i, this.f16435j, this.f16436k, arrayList);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$e */
    /* loaded from: classes.dex */
    public static class C4354e implements Comparable<Long> {

        /* renamed from: a */
        public final String f16426a;

        /* renamed from: b */
        public final C4353d f16427b;

        /* renamed from: c */
        public final long f16428c;

        /* renamed from: d */
        public final int f16429d;

        /* renamed from: e */
        public final long f16430e;

        /* renamed from: f */
        public final C1836t f16431f;

        /* renamed from: g */
        public final String f16432g;

        /* renamed from: h */
        public final String f16433h;

        /* renamed from: i */
        public final long f16434i;

        /* renamed from: j */
        public final long f16435j;

        /* renamed from: k */
        public final boolean f16436k;

        private C4354e(String str, C4353d c4353d, long j, int i, long j2, C1836t c1836t, String str2, String str3, long j3, long j4, boolean z) {
            this.f16426a = str;
            this.f16427b = c4353d;
            this.f16428c = j;
            this.f16429d = i;
            this.f16430e = j2;
            this.f16431f = c1836t;
            this.f16432g = str2;
            this.f16433h = str3;
            this.f16434i = j3;
            this.f16435j = j4;
            this.f16436k = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(Long l) {
            if (this.f16430e > l.longValue()) {
                return 1;
            }
            return this.f16430e < l.longValue() ? -1 : 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$f */
    /* loaded from: classes.dex */
    public static final class C4355f {

        /* renamed from: a */
        public final long f16437a;

        /* renamed from: b */
        public final boolean f16438b;

        /* renamed from: c */
        public final long f16439c;

        /* renamed from: d */
        public final long f16440d;

        /* renamed from: e */
        public final boolean f16441e;

        public C4355f(long j, boolean z, long j2, long j3, boolean z2) {
            this.f16437a = j;
            this.f16438b = z;
            this.f16439c = j2;
            this.f16440d = j3;
            this.f16441e = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4349g(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, long j5, boolean z2, boolean z3, boolean z4, C1836t c1836t, List<C4353d> list2, List<C4351b> list3, C4355f c4355f, Map<Uri, C4352c> map) {
        super(str, list, z2);
        C4354e c4354e;
        this.f16402d = i;
        this.f16404f = j2;
        this.f16405g = z;
        this.f16406h = i2;
        this.f16407i = j3;
        this.f16408j = i3;
        this.f16409k = j4;
        this.f16410l = j5;
        this.f16411m = z3;
        this.f16412n = z4;
        this.f16413o = c1836t;
        this.f16414p = AbstractC2734q.m16202m(list2);
        this.f16415q = AbstractC2734q.m16202m(list3);
        this.f16416r = AbstractC2742s.m16176c(map);
        if (!list3.isEmpty()) {
            c4354e = (C4351b) C2751v.m16135b(list3);
        } else if (list2.isEmpty()) {
            this.f16417s = 0L;
            this.f16403e = j != -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.f16417s + j;
            this.f16418t = c4355f;
        } else {
            c4354e = (C4353d) C2751v.m16135b(list2);
        }
        this.f16417s = c4354e.f16430e + c4354e.f16428c;
        this.f16403e = j != -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.f16417s + j;
        this.f16418t = c4355f;
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2195a
    /* renamed from: b */
    public C4349g mo11705a(List<C2197c> list) {
        return this;
    }

    /* renamed from: c */
    public C4349g m11803c(long j, int i) {
        return new C4349g(this.f16402d, this.f16442a, this.f16443b, this.f16403e, j, true, i, this.f16407i, this.f16408j, this.f16409k, this.f16410l, this.f16444c, this.f16411m, this.f16412n, this.f16413o, this.f16414p, this.f16415q, this.f16418t, this.f16416r);
    }

    /* renamed from: d */
    public C4349g m11802d() {
        return this.f16411m ? this : new C4349g(this.f16402d, this.f16442a, this.f16443b, this.f16403e, this.f16404f, this.f16405g, this.f16406h, this.f16407i, this.f16408j, this.f16409k, this.f16410l, this.f16444c, true, this.f16412n, this.f16413o, this.f16414p, this.f16415q, this.f16418t, this.f16416r);
    }

    /* renamed from: e */
    public long m11801e() {
        return this.f16404f + this.f16417s;
    }

    /* renamed from: f */
    public boolean m11800f(C4349g c4349g) {
        if (c4349g != null) {
            long j = this.f16407i;
            long j2 = c4349g.f16407i;
            if (j > j2) {
                return true;
            }
            if (j < j2) {
                return false;
            }
            int size = this.f16414p.size() - c4349g.f16414p.size();
            if (size != 0) {
                return size > 0;
            }
            int size2 = this.f16415q.size();
            int size3 = c4349g.f16415q.size();
            if (size2 > size3) {
                return true;
            }
            return size2 == size3 && this.f16411m && !c4349g.f16411m;
        }
        return true;
    }
}
