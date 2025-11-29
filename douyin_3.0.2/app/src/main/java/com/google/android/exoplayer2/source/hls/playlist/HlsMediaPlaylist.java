package com.google.android.exoplayer2.source.hls.playlist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* renamed from: a */
    public static final int f16437a = 0;

    /* renamed from: b */
    public static final int f16438b = 1;

    /* renamed from: c */
    public static final int f16439c = 2;

    /* renamed from: d */
    public final int f16440d;

    /* renamed from: e */
    public final long f16441e;

    /* renamed from: f */
    public final long f16442f;

    /* renamed from: g */
    public final boolean f16443g;

    /* renamed from: h */
    public final int f16444h;

    /* renamed from: i */
    public final long f16445i;

    /* renamed from: j */
    public final int f16446j;

    /* renamed from: k */
    public final long f16447k;

    /* renamed from: l */
    public final boolean f16448l;

    /* renamed from: m */
    public final boolean f16449m;

    /* renamed from: n */
    public final boolean f16450n;

    /* renamed from: o */
    public final DrmInitData f16451o;

    /* renamed from: p */
    public final List<C2347a> f16452p;

    /* renamed from: q */
    public final long f16453q;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlaylistType {
    }

    /* renamed from: b */
    public HlsMediaPlaylist mo21460a(List<RenditionKey> list) {
        return this;
    }

    /* renamed from: com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist$a */
    /* loaded from: classes.dex */
    public static final class C2347a implements Comparable<Long> {

        /* renamed from: a */
        public final String f16454a;
        @Nullable

        /* renamed from: b */
        public final C2347a f16455b;

        /* renamed from: c */
        public final long f16456c;

        /* renamed from: d */
        public final int f16457d;

        /* renamed from: e */
        public final long f16458e;

        /* renamed from: f */
        public final String f16459f;

        /* renamed from: g */
        public final String f16460g;

        /* renamed from: h */
        public final long f16461h;

        /* renamed from: i */
        public final long f16462i;

        /* renamed from: j */
        public final boolean f16463j;

        public C2347a(String str, long j, long j2) {
            this(str, null, 0L, -1, C2061C.f13111b, null, null, j, j2, false);
        }

        public C2347a(String str, C2347a aVar, long j, int i, long j2, String str2, String str3, long j3, long j4, boolean z) {
            this.f16454a = str;
            this.f16455b = aVar;
            this.f16456c = j;
            this.f16457d = i;
            this.f16458e = j2;
            this.f16459f = str2;
            this.f16460g = str3;
            this.f16461h = j3;
            this.f16462i = j4;
            this.f16463j = z;
        }

        /* renamed from: a */
        public int compareTo(@NonNull Long l) {
            if (this.f16458e > l.longValue()) {
                return 1;
            }
            return this.f16458e < l.longValue() ? -1 : 0;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List<C2347a> list2) {
        super(str, list);
        long j5;
        this.f16440d = i;
        this.f16442f = j2;
        this.f16443g = z;
        this.f16444h = i2;
        this.f16445i = j3;
        this.f16446j = i3;
        this.f16447k = j4;
        this.f16448l = z2;
        this.f16449m = z3;
        this.f16450n = z4;
        this.f16451o = drmInitData;
        this.f16452p = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            C2347a aVar = list2.get(list2.size() - 1);
            this.f16453q = aVar.f16458e + aVar.f16456c;
        } else {
            this.f16453q = 0L;
        }
        if (j == C2061C.f13111b) {
            j5 = -9223372036854775807L;
        } else {
            j5 = j >= 0 ? j : this.f16453q + j;
        }
        this.f16441e = j5;
    }

    /* renamed from: a */
    public boolean m21701a(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist != null) {
            long j = this.f16445i;
            long j2 = hlsMediaPlaylist.f16445i;
            if (j <= j2) {
                if (j < j2) {
                    return false;
                }
                int size = this.f16452p.size();
                int size2 = hlsMediaPlaylist.f16452p.size();
                if (size <= size2) {
                    return size == size2 && this.f16449m && !hlsMediaPlaylist.f16449m;
                }
                return true;
            }
        }
        return true;
    }

    /* renamed from: a */
    public long m21703a() {
        return this.f16442f + this.f16453q;
    }

    /* renamed from: a */
    public HlsMediaPlaylist m21702a(long j, int i) {
        return new HlsMediaPlaylist(this.f16440d, this.f16502r, this.f16503s, this.f16441e, j, true, i, this.f16445i, this.f16446j, this.f16447k, this.f16448l, this.f16449m, this.f16450n, this.f16451o, this.f16452p);
    }

    /* renamed from: b */
    public HlsMediaPlaylist m21700b() {
        if (this.f16449m) {
            return this;
        }
        return new HlsMediaPlaylist(this.f16440d, this.f16502r, this.f16503s, this.f16441e, this.f16442f, this.f16443g, this.f16444h, this.f16445i, this.f16446j, this.f16447k, this.f16448l, true, this.f16450n, this.f16451o, this.f16452p);
    }
}
