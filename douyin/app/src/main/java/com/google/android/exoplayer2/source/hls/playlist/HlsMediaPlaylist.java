package com.google.android.exoplayer2.source.hls.playlist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class HlsMediaPlaylist extends c {
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 2;

    /* renamed from: c  reason: collision with root package name */
    public final int f5250c;

    /* renamed from: d  reason: collision with root package name */
    public final long f5251d;
    public final long e;
    public final boolean f;
    public final int g;
    public final long h;
    public final int i;
    public final long j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final DrmInitData n;
    public final List<a> o;
    public final long p;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlaylistType {
    }

    /* loaded from: classes.dex */
    public static final class a implements Comparable<Long> {
        public final String o0;
        @Nullable
        public final a p0;
        public final long q0;
        public final int r0;
        public final long s0;
        public final String t0;
        public final String u0;
        public final long v0;
        public final long w0;
        public final boolean x0;

        public a(String str, long j, long j2) {
            this(str, null, 0L, -1, C.f4435b, null, null, j, j2, false);
        }

        /* renamed from: a */
        public int compareTo(@NonNull Long l) {
            if (this.s0 > l.longValue()) {
                return 1;
            }
            return this.s0 < l.longValue() ? -1 : 0;
        }

        public a(String str, a aVar, long j, int i, long j2, String str2, String str3, long j3, long j4, boolean z) {
            this.o0 = str;
            this.p0 = aVar;
            this.q0 = j;
            this.r0 = i;
            this.s0 = j2;
            this.t0 = str2;
            this.u0 = str3;
            this.v0 = j3;
            this.w0 = j4;
            this.x0 = z;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List<a> list2) {
        super(str, list);
        long j5;
        this.f5250c = i;
        this.e = j2;
        this.f = z;
        this.g = i2;
        this.h = j3;
        this.i = i3;
        this.j = j4;
        this.k = z2;
        this.l = z3;
        this.m = z4;
        this.n = drmInitData;
        this.o = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            a aVar = list2.get(list2.size() - 1);
            this.p = aVar.s0 + aVar.q0;
        } else {
            this.p = 0L;
        }
        if (j == C.f4435b) {
            j5 = -9223372036854775807L;
        } else {
            j5 = j >= 0 ? j : this.p + j;
        }
        this.f5251d = j5;
    }

    @Override // com.google.android.exoplayer2.offline.f
    /* renamed from: a */
    public c a2(List<RenditionKey> list) {
        return this;
    }

    public long b() {
        return this.e + this.p;
    }

    public boolean a(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist == null) {
            return true;
        }
        long j = this.h;
        long j2 = hlsMediaPlaylist.h;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.o.size();
        int size2 = hlsMediaPlaylist.o.size();
        if (size <= size2) {
            return size == size2 && this.l && !hlsMediaPlaylist.l;
        }
        return true;
    }

    public HlsMediaPlaylist a(long j, int i) {
        return new HlsMediaPlaylist(this.f5250c, this.f5256a, this.f5257b, this.f5251d, j, true, i, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    public HlsMediaPlaylist a() {
        if (this.l) {
            return this;
        }
        return new HlsMediaPlaylist(this.f5250c, this.f5256a, this.f5257b, this.f5251d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, true, this.m, this.n, this.o);
    }
}
