package com.google.android.exoplayer2.source.hls.p325v;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p152l2.C2221c;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.AbstractC2766s;
import p063c.p120j.p184b.p186b.C2775v;

/* renamed from: com.google.android.exoplayer2.source.hls.v.g */
/* loaded from: classes.dex */
public final class C4422g extends AbstractC4429h {

    /* renamed from: d */
    public final int f16575d;

    /* renamed from: e */
    public final long f16576e;

    /* renamed from: f */
    public final long f16577f;

    /* renamed from: g */
    public final boolean f16578g;

    /* renamed from: h */
    public final int f16579h;

    /* renamed from: i */
    public final long f16580i;

    /* renamed from: j */
    public final int f16581j;

    /* renamed from: k */
    public final long f16582k;

    /* renamed from: l */
    public final long f16583l;

    /* renamed from: m */
    public final boolean f16584m;

    /* renamed from: n */
    public final boolean f16585n;

    /* renamed from: o */
    public final C1860t f16586o;

    /* renamed from: p */
    public final List<C4426d> f16587p;

    /* renamed from: q */
    public final List<C4424b> f16588q;

    /* renamed from: r */
    public final Map<Uri, C4425c> f16589r;

    /* renamed from: s */
    public final long f16590s;

    /* renamed from: t */
    public final C4428f f16591t;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$b */
    /* loaded from: classes.dex */
    public static final class C4424b extends C4427e {

        /* renamed from: l */
        public final boolean f16592l;

        /* renamed from: m */
        public final boolean f16593m;

        public C4424b(String str, C4426d c4426d, long j, int i, long j2, C1860t c1860t, String str2, String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, c4426d, j, i, j2, c1860t, str2, str3, j3, j4, z);
            this.f16592l = z2;
            this.f16593m = z3;
        }

        /* renamed from: b */
        public C4424b m12709b(long j, int i) {
            return new C4424b(this.f16599a, this.f16600b, this.f16601c, i, j, this.f16604f, this.f16605g, this.f16606h, this.f16607i, this.f16608j, this.f16609k, this.f16592l, this.f16593m);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$c */
    /* loaded from: classes.dex */
    public static final class C4425c {

        /* renamed from: a */
        public final Uri f16594a;

        /* renamed from: b */
        public final long f16595b;

        /* renamed from: c */
        public final int f16596c;

        public C4425c(Uri uri, long j, int i) {
            this.f16594a = uri;
            this.f16595b = j;
            this.f16596c = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$d */
    /* loaded from: classes.dex */
    public static final class C4426d extends C4427e {

        /* renamed from: l */
        public final String f16597l;

        /* renamed from: m */
        public final List<C4424b> f16598m;

        public C4426d(String str, long j, long j2, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, AbstractC2758q.m17206p());
        }

        public C4426d(String str, C4426d c4426d, String str2, long j, int i, long j2, C1860t c1860t, String str3, String str4, long j3, long j4, boolean z, List<C4424b> list) {
            super(str, c4426d, j, i, j2, c1860t, str3, str4, j3, j4, z);
            this.f16597l = str2;
            this.f16598m = AbstractC2758q.m17209m(list);
        }

        /* renamed from: b */
        public C4426d m12708b(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.f16598m.size(); i2++) {
                C4424b c4424b = this.f16598m.get(i2);
                arrayList.add(c4424b.m12709b(j2, i));
                j2 += c4424b.f16601c;
            }
            return new C4426d(this.f16599a, this.f16600b, this.f16597l, this.f16601c, i, j, this.f16604f, this.f16605g, this.f16606h, this.f16607i, this.f16608j, this.f16609k, arrayList);
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$e */
    /* loaded from: classes.dex */
    public static class C4427e implements Comparable<Long> {

        /* renamed from: a */
        public final String f16599a;

        /* renamed from: b */
        public final C4426d f16600b;

        /* renamed from: c */
        public final long f16601c;

        /* renamed from: d */
        public final int f16602d;

        /* renamed from: e */
        public final long f16603e;

        /* renamed from: f */
        public final C1860t f16604f;

        /* renamed from: g */
        public final String f16605g;

        /* renamed from: h */
        public final String f16606h;

        /* renamed from: i */
        public final long f16607i;

        /* renamed from: j */
        public final long f16608j;

        /* renamed from: k */
        public final boolean f16609k;

        private C4427e(String str, C4426d c4426d, long j, int i, long j2, C1860t c1860t, String str2, String str3, long j3, long j4, boolean z) {
            this.f16599a = str;
            this.f16600b = c4426d;
            this.f16601c = j;
            this.f16602d = i;
            this.f16603e = j2;
            this.f16604f = c1860t;
            this.f16605g = str2;
            this.f16606h = str3;
            this.f16607i = j3;
            this.f16608j = j4;
            this.f16609k = z;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(Long l) {
            if (this.f16603e > l.longValue()) {
                return 1;
            }
            return this.f16603e < l.longValue() ? -1 : 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.v.g$f */
    /* loaded from: classes.dex */
    public static final class C4428f {

        /* renamed from: a */
        public final long f16610a;

        /* renamed from: b */
        public final boolean f16611b;

        /* renamed from: c */
        public final long f16612c;

        /* renamed from: d */
        public final long f16613d;

        /* renamed from: e */
        public final boolean f16614e;

        public C4428f(long j, boolean z, long j2, long j3, boolean z2) {
            this.f16610a = j;
            this.f16611b = z;
            this.f16612c = j2;
            this.f16613d = j3;
            this.f16614e = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4422g(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, long j5, boolean z2, boolean z3, boolean z4, C1860t c1860t, List<C4426d> list2, List<C4424b> list3, C4428f c4428f, Map<Uri, C4425c> map) {
        super(str, list, z2);
        C4427e c4427e;
        this.f16575d = i;
        this.f16577f = j2;
        this.f16578g = z;
        this.f16579h = i2;
        this.f16580i = j3;
        this.f16581j = i3;
        this.f16582k = j4;
        this.f16583l = j5;
        this.f16584m = z3;
        this.f16585n = z4;
        this.f16586o = c1860t;
        this.f16587p = AbstractC2758q.m17209m(list2);
        this.f16588q = AbstractC2758q.m17209m(list3);
        this.f16589r = AbstractC2766s.m17183c(map);
        if (!list3.isEmpty()) {
            c4427e = (C4424b) C2775v.m17142b(list3);
        } else if (list2.isEmpty()) {
            this.f16590s = 0L;
            this.f16576e = j != -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.f16590s + j;
            this.f16591t = c4428f;
        } else {
            c4427e = (C4426d) C2775v.m17142b(list2);
        }
        this.f16590s = c4427e.f16603e + c4427e.f16601c;
        this.f16576e = j != -9223372036854775807L ? -9223372036854775807L : j >= 0 ? j : this.f16590s + j;
        this.f16591t = c4428f;
    }

    @Override // p063c.p120j.p121a.p122a.p152l2.AbstractC2219a
    /* renamed from: b */
    public C4422g mo12615a(List<C2221c> list) {
        return this;
    }

    /* renamed from: c */
    public C4422g m12713c(long j, int i) {
        return new C4422g(this.f16575d, this.f16615a, this.f16616b, this.f16576e, j, true, i, this.f16580i, this.f16581j, this.f16582k, this.f16583l, this.f16617c, this.f16584m, this.f16585n, this.f16586o, this.f16587p, this.f16588q, this.f16591t, this.f16589r);
    }

    /* renamed from: d */
    public C4422g m12712d() {
        return this.f16584m ? this : new C4422g(this.f16575d, this.f16615a, this.f16616b, this.f16576e, this.f16577f, this.f16578g, this.f16579h, this.f16580i, this.f16581j, this.f16582k, this.f16583l, this.f16617c, true, this.f16585n, this.f16586o, this.f16587p, this.f16588q, this.f16591t, this.f16589r);
    }

    /* renamed from: e */
    public long m12711e() {
        return this.f16577f + this.f16590s;
    }

    /* renamed from: f */
    public boolean m12710f(C4422g c4422g) {
        if (c4422g != null) {
            long j = this.f16580i;
            long j2 = c4422g.f16580i;
            if (j > j2) {
                return true;
            }
            if (j < j2) {
                return false;
            }
            int size = this.f16587p.size() - c4422g.f16587p.size();
            if (size != 0) {
                return size > 0;
            }
            int size2 = this.f16588q.size();
            int size3 = c4422g.f16588q.size();
            if (size2 > size3) {
                return true;
            }
            return size2 == size3 && this.f16584m && !c4422g.f16584m;
        }
        return true;
    }
}
