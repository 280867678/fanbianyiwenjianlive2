package com.google.android.exoplayer2.source.hls.playlist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* renamed from: a */
    public static final int f18463a = 0;

    /* renamed from: b */
    public static final int f18464b = 1;

    /* renamed from: c */
    public static final int f18465c = 2;

    /* renamed from: d */
    public final int f18466d;

    /* renamed from: e */
    public final long f18467e;

    /* renamed from: f */
    public final long f18468f;

    /* renamed from: g */
    public final boolean f18469g;

    /* renamed from: h */
    public final int f18470h;

    /* renamed from: i */
    public final long f18471i;

    /* renamed from: j */
    public final int f18472j;

    /* renamed from: k */
    public final long f18473k;

    /* renamed from: l */
    public final boolean f18474l;

    /* renamed from: m */
    public final boolean f18475m;

    /* renamed from: n */
    public final boolean f18476n;

    /* renamed from: o */
    public final DrmInitData f18477o;

    /* renamed from: p */
    public final List<C2709a> f18478p;

    /* renamed from: q */
    public final long f18479q;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlaylistType {
    }

    /* renamed from: b */
    public HlsMediaPlaylist mo24045a(List<RenditionKey> list) {
        return this;
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$a */
    /* loaded from: classes.dex */
    public static final class C2709a implements Comparable<Long> {

        /* renamed from: a */
        public final String f18480a;
        @Nullable

        /* renamed from: b */
        public final C2709a f18481b;

        /* renamed from: c */
        public final long f18482c;

        /* renamed from: d */
        public final int f18483d;

        /* renamed from: e */
        public final long f18484e;

        /* renamed from: f */
        public final String f18485f;

        /* renamed from: g */
        public final String f18486g;

        /* renamed from: h */
        public final long f18487h;

        /* renamed from: i */
        public final long f18488i;

        /* renamed from: j */
        public final boolean f18489j;

        public C2709a(String str, long j, long j2) {
            this(str, null, 0L, -1, C2423C.f15137b, null, null, j, j2, false);
        }

        public C2709a(String str, C2709a aVar, long j, int i, long j2, String str2, String str3, long j3, long j4, boolean z) {
            this.f18480a = str;
            this.f18481b = aVar;
            this.f18482c = j;
            this.f18483d = i;
            this.f18484e = j2;
            this.f18485f = str2;
            this.f18486g = str3;
            this.f18487h = j3;
            this.f18488i = j4;
            this.f18489j = z;
        }

        /* renamed from: a */
        public int compareTo(@NonNull Long l) {
            if (this.f18484e > l.longValue()) {
                return 1;
            }
            return this.f18484e < l.longValue() ? -1 : 0;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List<C2709a> list2) {
        super(str, list);
        long j5;
        this.f18466d = i;
        this.f18468f = j2;
        this.f18469g = z;
        this.f18470h = i2;
        this.f18471i = j3;
        this.f18472j = i3;
        this.f18473k = j4;
        this.f18474l = z2;
        this.f18475m = z3;
        this.f18476n = z4;
        this.f18477o = drmInitData;
        this.f18478p = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            C2709a aVar = list2.get(list2.size() - 1);
            this.f18479q = aVar.f18484e + aVar.f18482c;
        } else {
            this.f18479q = 0L;
        }
        if (j == C2423C.f15137b) {
            j5 = -9223372036854775807L;
        } else {
            j5 = j >= 0 ? j : this.f18479q + j;
        }
        this.f18467e = j5;
    }

    /* renamed from: a */
    public boolean m24286a(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist != null) {
            long j = this.f18471i;
            long j2 = hlsMediaPlaylist.f18471i;
            if (j <= j2) {
                if (j < j2) {
                    return false;
                }
                int size = this.f18478p.size();
                int size2 = hlsMediaPlaylist.f18478p.size();
                if (size <= size2) {
                    return size == size2 && this.f18475m && !hlsMediaPlaylist.f18475m;
                }
                return true;
            }
        }
        return true;
    }

    /* renamed from: a */
    public long m24288a() {
        return this.f18468f + this.f18479q;
    }

    /* renamed from: a */
    public HlsMediaPlaylist m24287a(long j, int i) {
        return new HlsMediaPlaylist(this.f18466d, this.f18528r, this.f18529s, this.f18467e, j, true, i, this.f18471i, this.f18472j, this.f18473k, this.f18474l, this.f18475m, this.f18476n, this.f18477o, this.f18478p);
    }

    /* renamed from: b */
    public HlsMediaPlaylist m24285b() {
        if (this.f18475m) {
            return this;
        }
        return new HlsMediaPlaylist(this.f18466d, this.f18528r, this.f18529s, this.f18467e, this.f18468f, this.f18469g, this.f18470h, this.f18471i, this.f18472j, this.f18473k, this.f18474l, true, this.f18476n, this.f18477o, this.f18478p);
    }
}
