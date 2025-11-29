package p067e.p170j.p171a.p172a.p196r0.p201k0.p202q;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p194p0.StreamKey;

/* renamed from: e.j.a.a.r0.k0.q.e */
/* loaded from: classes.dex */
public final class HlsMediaPlaylist extends HlsPlaylist {

    /* renamed from: d */
    public final int f15460d;

    /* renamed from: e */
    public final long f15461e;

    /* renamed from: f */
    public final long f15462f;

    /* renamed from: g */
    public final boolean f15463g;

    /* renamed from: h */
    public final int f15464h;

    /* renamed from: i */
    public final long f15465i;

    /* renamed from: j */
    public final int f15466j;

    /* renamed from: k */
    public final long f15467k;

    /* renamed from: l */
    public final boolean f15468l;

    /* renamed from: m */
    public final boolean f15469m;
    @Nullable

    /* renamed from: n */
    public final DrmInitData f15470n;

    /* renamed from: o */
    public final List<C4550a> f15471o;

    /* renamed from: p */
    public final long f15472p;

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: e.j.a.a.r0.k0.q.e$a */
    /* loaded from: classes.dex */
    public static final class C4550a implements Comparable<Long> {

        /* renamed from: b */
        public final String f15473b;
        @Nullable

        /* renamed from: c */
        public final C4550a f15474c;

        /* renamed from: d */
        public final long f15475d;

        /* renamed from: e */
        public final int f15476e;

        /* renamed from: f */
        public final long f15477f;
        @Nullable

        /* renamed from: g */
        public final DrmInitData f15478g;
        @Nullable

        /* renamed from: h */
        public final String f15479h;
        @Nullable

        /* renamed from: i */
        public final String f15480i;

        /* renamed from: j */
        public final long f15481j;

        /* renamed from: k */
        public final long f15482k;

        /* renamed from: l */
        public final boolean f15483l;

        public C4550a(String str, long j, long j2) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, null, null, j, j2, false);
        }

        /* renamed from: a */
        public int compareTo(@NonNull Long l) {
            if (this.f15477f > l.longValue()) {
                return 1;
            }
            return this.f15477f < l.longValue() ? -1 : 0;
        }

        public C4550a(String str, @Nullable C4550a aVar, String str2, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str3, @Nullable String str4, long j3, long j4, boolean z) {
            this.f15473b = str;
            this.f15474c = aVar;
            this.f15475d = j;
            this.f15476e = i;
            this.f15477f = j2;
            this.f15478g = drmInitData;
            this.f15479h = str3;
            this.f15480i = str4;
            this.f15481j = j3;
            this.f15482k = j4;
            this.f15483l = z;
        }
    }

    public HlsMediaPlaylist(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, @Nullable DrmInitData drmInitData, List<C4550a> list2) {
        super(str, list, z2);
        long j5;
        this.f15460d = i;
        this.f15462f = j2;
        this.f15463g = z;
        this.f15464h = i2;
        this.f15465i = j3;
        this.f15466j = i3;
        this.f15467k = j4;
        this.f15468l = z3;
        this.f15469m = z4;
        this.f15470n = drmInitData;
        this.f15471o = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            C4550a aVar = list2.get(list2.size() - 1);
            this.f15472p = aVar.f15477f + aVar.f15475d;
        } else {
            this.f15472p = 0L;
        }
        if (j == -9223372036854775807L) {
            j5 = -9223372036854775807L;
        } else {
            j5 = j >= 0 ? j : this.f15472p + j;
        }
        this.f15461e = j5;
    }

    @Override // p067e.p170j.p171a.p172a.p194p0.FilterableManifest
    /* renamed from: a */
    public HlsPlaylist mo7130a(List<StreamKey> list) {
        return this;
    }

    /* renamed from: b */
    public long m7177b() {
        return this.f15462f + this.f15472p;
    }

    /* renamed from: a */
    public boolean m7178a(HlsMediaPlaylist eVar) {
        if (eVar == null) {
            return true;
        }
        long j = this.f15465i;
        long j2 = eVar.f15465i;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.f15471o.size();
        int size2 = eVar.f15471o.size();
        if (size <= size2) {
            return size == size2 && this.f15468l && !eVar.f15468l;
        }
        return true;
    }

    /* renamed from: a */
    public HlsMediaPlaylist m7179a(long j, int i) {
        return new HlsMediaPlaylist(this.f15460d, this.f15484a, this.f15485b, this.f15461e, j, true, i, this.f15465i, this.f15466j, this.f15467k, this.f15486c, this.f15468l, this.f15469m, this.f15470n, this.f15471o);
    }

    /* renamed from: a */
    public HlsMediaPlaylist m7180a() {
        if (this.f15468l) {
            return this;
        }
        return new HlsMediaPlaylist(this.f15460d, this.f15484a, this.f15485b, this.f15461e, this.f15462f, this.f15463g, this.f15464h, this.f15465i, this.f15466j, this.f15467k, this.f15486c, true, this.f15469m, this.f15470n, this.f15471o);
    }
}
