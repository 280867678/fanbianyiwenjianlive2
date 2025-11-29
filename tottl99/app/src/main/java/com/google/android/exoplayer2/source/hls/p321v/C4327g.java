package com.google.android.exoplayer2.source.hls.p321v;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p150l2.C2179c;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.AbstractC2724s;
import p063c.p118i.p182b.p184b.C2733v;

/* renamed from: com.google.android.exoplayer2.source.hls.v.g */
/* loaded from: classes.dex */
public final class C4327g extends AbstractC4334h {

    /* renamed from: d */
    public final int f16389d;

    /* renamed from: e */
    public final long f16390e;

    /* renamed from: f */
    public final long f16391f;

    /* renamed from: g */
    public final boolean f16392g;

    /* renamed from: h */
    public final int f16393h;

    /* renamed from: i */
    public final long f16394i;

    /* renamed from: j */
    public final int f16395j;

    /* renamed from: k */
    public final long f16396k;

    /* renamed from: l */
    public final long f16397l;

    /* renamed from: m */
    public final boolean f16398m;

    /* renamed from: n */
    public final boolean f16399n;

    /* renamed from: o */
    public final C1818t f16400o;

    /* renamed from: p */
    public final List<C4331d> f16401p;

    /* renamed from: q */
    public final List<C4329b> f16402q;

    /* renamed from: r */
    public final Map<Uri, C4330c> f16403r;

    /* renamed from: s */
    public final long f16404s;

    /* renamed from: t */
    public final C4333f f16405t;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$b */
    /* loaded from: classes.dex */
    public static final class C4329b extends C4332e {

        /* renamed from: l */
        public final boolean f16406l;

        /* renamed from: m */
        public final boolean f16407m;

        public C4329b(String str, C4331d c4331d, long j, int i, long j2, C1818t c1818t, String str2, String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, c4331d, j, i, j2, c1818t, str2, str3, j3, j4, z);
            this.f16406l = z2;
            this.f16407m = z3;
        }

        /* renamed from: b */
        public C4329b mo15303b(long j, int i) {
            return new C4329b(this.f16413a, this.f16414b, this.f16415c, i, j, this.f16418f, this.f16419g, this.f16420h, this.f16421i, this.f16422j, this.f16423k, this.f16406l, this.f16407m);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$c */
    /* loaded from: classes.dex */
    public static final class C4330c {

        /* renamed from: a */
        public final Uri f16408a;

        /* renamed from: b */
        public final long f16409b;

        /* renamed from: c */
        public final int f16410c;

        public C4330c(Uri uri, long j, int i) {
            this.f16408a = uri;
            this.f16409b = j;
            this.f16410c = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$d */
    /* loaded from: classes.dex */
    public static final class C4331d extends C4332e {

        /* renamed from: l */
        public final String f16411l;

        /* renamed from: m */
        public final List<C4329b> f16412m;

        public C4331d(String str, long j, long j2, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, AbstractC2716q.m13328p());
        }

        public C4331d(String str, C4331d c4331d, String str2, long j, int i, long j2, C1818t c1818t, String str3, String str4, long j3, long j4, boolean z, List<C4329b> list) {
            super(str, c4331d, j, i, j2, c1818t, str3, str4, j3, j4, z);
            this.f16411l = str2;
            this.f16412m = AbstractC2716q.m13327m(list);
        }

        /* renamed from: b */
        public C4331d mo15304b(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.f16412m.size(); i2++) {
                C4329b c4329b = this.f16412m.get(i2);
                arrayList.add(c4329b.mo15303b(j2, i));
                j2 += c4329b.f16415c;
            }
            return new C4331d(this.f16413a, this.f16414b, this.f16411l, this.f16415c, i, j, this.f16418f, this.f16419g, this.f16420h, this.f16421i, this.f16422j, this.f16423k, arrayList);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$e */
    /* loaded from: classes.dex */
    public static class C4332e implements Comparable<Long> {

        /* renamed from: a */
        public final String f16413a;

        /* renamed from: b */
        public final C4331d f16414b;

        /* renamed from: c */
        public final long f16415c;

        /* renamed from: d */
        public final int f16416d;

        /* renamed from: e */
        public final long f16417e;

        /* renamed from: f */
        public final C1818t f16418f;

        /* renamed from: g */
        public final String f16419g;

        /* renamed from: h */
        public final String f16420h;

        /* renamed from: i */
        public final long f16421i;

        /* renamed from: j */
        public final long f16422j;

        /* renamed from: k */
        public final boolean f16423k;

        private C4332e(String str, C4331d c4331d, long j, int i, long j2, C1818t c1818t, String str2, String str3, long j3, long j4, boolean z) {
            this.f16413a = str;
            this.f16414b = c4331d;
            this.f16415c = j;
            this.f16416d = i;
            this.f16417e = j2;
            this.f16418f = c1818t;
            this.f16419g = str2;
            this.f16420h = str3;
            this.f16421i = j3;
            this.f16422j = j4;
            this.f16423k = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(Long l) {
            if (this.f16417e > l.longValue()) {
                return 1;
            }
            return this.f16417e < l.longValue() ? -1 : 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$f */
    /* loaded from: classes.dex */
    public static final class C4333f {

        /* renamed from: a */
        public final long f16424a;

        /* renamed from: b */
        public final boolean f16425b;

        /* renamed from: c */
        public final long f16426c;

        /* renamed from: d */
        public final long f16427d;

        /* renamed from: e */
        public final boolean f16428e;

        public C4333f(long j, boolean z, long j2, long j3, boolean z2) {
            this.f16424a = j;
            this.f16425b = z;
            this.f16426c = j2;
            this.f16427d = j3;
            this.f16428e = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4327g(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, long j5, boolean z2, boolean z3, boolean z4, C1818t c1818t, List<C4331d> list2, List<C4329b> list3, C4333f c4333f, Map<Uri, C4330c> map) {
        super(str, list, z2);
        C4332e c4332e;
        this.f16389d = i;
        this.f16391f = j2;
        this.f16392g = z;
        this.f16393h = i2;
        this.f16394i = j3;
        this.f16395j = i3;
        this.f16396k = j4;
        this.f16397l = j5;
        this.f16398m = z3;
        this.f16399n = z4;
        this.f16400o = c1818t;
        this.f16401p = AbstractC2716q.m13327m(list2);
        this.f16402q = AbstractC2716q.m13327m(list3);
        this.f16403r = AbstractC2724s.m13364c(map);
        if (!list3.isEmpty()) {
            c4332e = (C4329b) C2733v.m13405b(list3);
        } else if (list2.isEmpty()) {
            this.f16404s = 0L;
            this.f16390e = j != -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.f16404s + j;
            this.f16405t = c4333f;
        } else {
            c4332e = (C4331d) C2733v.m13405b(list2);
        }
        this.f16404s = c4332e.f16417e + c4332e.f16415c;
        this.f16390e = j != -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.f16404s + j;
        this.f16405t = c4333f;
    }

    @Override // p063c.p118i.p119a.p120a.p150l2.AbstractC2177a
    /* renamed from: b */
    public C4327g mo8203a(List<C2179c> list) {
        return this;
    }

    /* renamed from: c */
    public C4327g mo15299c(long j, int i) {
        return new C4327g(this.f16389d, this.f16429a, this.f16430b, this.f16390e, j, true, i, this.f16394i, this.f16395j, this.f16396k, this.f16397l, this.f16431c, this.f16398m, this.f16399n, this.f16400o, this.f16401p, this.f16402q, this.f16405t, this.f16403r);
    }

    /* renamed from: d */
    public C4327g mo15300d() {
        return this.f16398m ? this : new C4327g(this.f16389d, this.f16429a, this.f16430b, this.f16390e, this.f16391f, this.f16392g, this.f16393h, this.f16394i, this.f16395j, this.f16396k, this.f16397l, this.f16431c, true, this.f16399n, this.f16400o, this.f16401p, this.f16402q, this.f16405t, this.f16403r);
    }

    /* renamed from: e */
    public long mo15301e() {
        return this.f16391f + this.f16404s;
    }

    /* renamed from: f */
    public boolean mo15302f(C4327g c4327g) {
        if (c4327g != null) {
            long j = this.f16394i;
            long j2 = c4327g.f16394i;
            if (j > j2) {
                return true;
            }
            if (j < j2) {
                return false;
            }
            int size = this.f16401p.size() - c4327g.f16401p.size();
            if (size != 0) {
                return size > 0;
            }
            int size2 = this.f16402q.size();
            int size3 = c4327g.f16402q.size();
            if (size2 > size3) {
                return true;
            }
            return size2 == size3 && this.f16398m && !c4327g.f16398m;
        }
        return true;
    }
}
