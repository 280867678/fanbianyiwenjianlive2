package e.j.a.a.r0.k0.q;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.p0.d;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsMediaPlaylist.java */
/* loaded from: classes.dex */
public final class e extends f {

    /* renamed from: d  reason: collision with root package name */
    public final int f10218d;

    /* renamed from: e  reason: collision with root package name */
    public final long f10219e;

    /* renamed from: f  reason: collision with root package name */
    public final long f10220f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f10221g;

    /* renamed from: h  reason: collision with root package name */
    public final int f10222h;

    /* renamed from: i  reason: collision with root package name */
    public final long f10223i;
    public final int j;
    public final long k;
    public final boolean l;
    public final boolean m;
    @Nullable
    public final DrmInitData n;
    public final List<a> o;
    public final long p;

    /* compiled from: HlsMediaPlaylist.java */
    /* loaded from: classes.dex */
    public static final class a implements Comparable<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final String f10224b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final a f10225c;

        /* renamed from: d  reason: collision with root package name */
        public final long f10226d;

        /* renamed from: e  reason: collision with root package name */
        public final int f10227e;

        /* renamed from: f  reason: collision with root package name */
        public final long f10228f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        public final DrmInitData f10229g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public final String f10230h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        public final String f10231i;
        public final long j;
        public final long k;
        public final boolean l;

        public a(String str, long j, long j2) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, null, null, j, j2, false);
        }

        /* renamed from: a */
        public int compareTo(@NonNull Long l) {
            if (this.f10228f > l.longValue()) {
                return 1;
            }
            return this.f10228f < l.longValue() ? -1 : 0;
        }

        public a(String str, @Nullable a aVar, String str2, long j, int i2, long j2, @Nullable DrmInitData drmInitData, @Nullable String str3, @Nullable String str4, long j3, long j4, boolean z) {
            this.f10224b = str;
            this.f10225c = aVar;
            this.f10226d = j;
            this.f10227e = i2;
            this.f10228f = j2;
            this.f10229g = drmInitData;
            this.f10230h = str3;
            this.f10231i = str4;
            this.j = j3;
            this.k = j4;
            this.l = z;
        }
    }

    public e(int i2, String str, List<String> list, long j, long j2, boolean z, int i3, long j3, int i4, long j4, boolean z2, boolean z3, boolean z4, @Nullable DrmInitData drmInitData, List<a> list2) {
        super(str, list, z2);
        long j5;
        this.f10218d = i2;
        this.f10220f = j2;
        this.f10221g = z;
        this.f10222h = i3;
        this.f10223i = j3;
        this.j = i4;
        this.k = j4;
        this.l = z3;
        this.m = z4;
        this.n = drmInitData;
        this.o = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            a aVar = list2.get(list2.size() - 1);
            this.p = aVar.f10228f + aVar.f10226d;
        } else {
            this.p = 0L;
        }
        if (j == -9223372036854775807L) {
            j5 = -9223372036854775807L;
        } else {
            j5 = j >= 0 ? j : this.p + j;
        }
        this.f10219e = j5;
    }

    @Override // e.j.a.a.p0.b
    public f a(List<d> list) {
        return this;
    }

    public long b() {
        return this.f10220f + this.p;
    }

    public boolean a(e eVar) {
        if (eVar == null) {
            return true;
        }
        long j = this.f10223i;
        long j2 = eVar.f10223i;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.o.size();
        int size2 = eVar.o.size();
        if (size <= size2) {
            return size == size2 && this.l && !eVar.l;
        }
        return true;
    }

    public e a(long j, int i2) {
        return new e(this.f10218d, this.f10232a, this.f10233b, this.f10219e, j, true, i2, this.f10223i, this.j, this.k, this.f10234c, this.l, this.m, this.n, this.o);
    }

    public e a() {
        if (this.l) {
            return this;
        }
        return new e(this.f10218d, this.f10232a, this.f10233b, this.f10219e, this.f10220f, this.f10221g, this.f10222h, this.f10223i, this.j, this.k, this.f10234c, true, this.m, this.n, this.o);
    }
}
