package com.google.android.exoplayer2.source.hls.playlist;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.hls.playlist.c */
/* loaded from: classes4.dex */
public final class C6509c extends AbstractC6512d {

    /* renamed from: a */
    public static final int f20619a = 0;

    /* renamed from: b */
    public static final int f20620b = 1;

    /* renamed from: c */
    public static final int f20621c = 2;

    /* renamed from: d */
    public final int f20622d;

    /* renamed from: e */
    public final long f20623e;

    /* renamed from: f */
    public final long f20624f;

    /* renamed from: g */
    public final boolean f20625g;

    /* renamed from: h */
    public final int f20626h;

    /* renamed from: i */
    public final long f20627i;

    /* renamed from: j */
    public final int f20628j;

    /* renamed from: k */
    public final long f20629k;

    /* renamed from: l */
    public final boolean f20630l;

    /* renamed from: m */
    public final boolean f20631m;

    /* renamed from: n */
    public final boolean f20632n;

    /* renamed from: o */
    public final DrmInitData f20633o;

    /* renamed from: p */
    public final List<C6511b> f20634p;

    /* renamed from: q */
    public final long f20635q;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.c$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6510a {
    }

    /* renamed from: b */
    public C6509c mo48885a(List<C6515f> list) {
        return this;
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.c$b */
    /* loaded from: classes4.dex */
    public static final class C6511b implements Comparable<Long> {

        /* renamed from: a */
        public final String f20636a;
        @AbstractC0209ag

        /* renamed from: b */
        public final C6511b f20637b;

        /* renamed from: c */
        public final long f20638c;

        /* renamed from: d */
        public final int f20639d;

        /* renamed from: e */
        public final long f20640e;

        /* renamed from: f */
        public final String f20641f;

        /* renamed from: g */
        public final String f20642g;

        /* renamed from: h */
        public final long f20643h;

        /* renamed from: i */
        public final long f20644i;

        /* renamed from: j */
        public final boolean f20645j;

        public C6511b(String str, long j, long j2) {
            this(str, null, 0L, -1, C6011c.f17743b, null, null, j, j2, false);
        }

        public C6511b(String str, C6511b bVar, long j, int i, long j2, String str2, String str3, long j3, long j4, boolean z) {
            this.f20636a = str;
            this.f20637b = bVar;
            this.f20638c = j;
            this.f20639d = i;
            this.f20640e = j2;
            this.f20641f = str2;
            this.f20642g = str3;
            this.f20643h = j3;
            this.f20644i = j4;
            this.f20645j = z;
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af Long l) {
            if (this.f20640e > l.longValue()) {
                return 1;
            }
            return this.f20640e < l.longValue() ? -1 : 0;
        }
    }

    public C6509c(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List<C6511b> list2) {
        super(str, list);
        long j5;
        this.f20622d = i;
        this.f20624f = j2;
        this.f20625g = z;
        this.f20626h = i2;
        this.f20627i = j3;
        this.f20628j = i3;
        this.f20629k = j4;
        this.f20630l = z2;
        this.f20631m = z3;
        this.f20632n = z4;
        this.f20633o = drmInitData;
        this.f20634p = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            C6511b bVar = list2.get(list2.size() - 1);
            this.f20635q = bVar.f20640e + bVar.f20638c;
        } else {
            this.f20635q = 0L;
        }
        if (j == C6011c.f17743b) {
            j5 = -9223372036854775807L;
        } else {
            j5 = j >= 0 ? j : this.f20635q + j;
        }
        this.f20623e = j5;
    }

    /* renamed from: a */
    public boolean m49069a(C6509c cVar) {
        if (cVar == null) {
            return true;
        }
        long j = this.f20627i;
        long j2 = cVar.f20627i;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.f20634p.size();
        int size2 = cVar.f20634p.size();
        if (size <= size2) {
            return size == size2 && this.f20631m && !cVar.f20631m;
        }
        return true;
    }

    /* renamed from: a */
    public long m49071a() {
        return this.f20624f + this.f20635q;
    }

    /* renamed from: a */
    public C6509c m49070a(long j, int i) {
        return new C6509c(this.f20622d, this.f20646r, this.f20647s, this.f20623e, j, true, i, this.f20627i, this.f20628j, this.f20629k, this.f20630l, this.f20631m, this.f20632n, this.f20633o, this.f20634p);
    }

    /* renamed from: b */
    public C6509c m49068b() {
        if (this.f20631m) {
            return this;
        }
        return new C6509c(this.f20622d, this.f20646r, this.f20647s, this.f20623e, this.f20624f, this.f20625g, this.f20626h, this.f20627i, this.f20628j, this.f20629k, this.f20630l, true, this.f20632n, this.f20633o, this.f20634p);
    }
}
