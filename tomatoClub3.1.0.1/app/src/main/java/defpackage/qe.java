package defpackage;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Collections;
import java.util.List;

/* compiled from: HlsMediaPlaylist.java */
/* renamed from: qe  reason: default package */
/* loaded from: classes.dex */
public final class qe extends re {
    public final long b;
    public final int c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final DrmInitData g;
    public final List<a> h;
    public final long i;

    /* compiled from: HlsMediaPlaylist.java */
    /* renamed from: qe$a */
    /* loaded from: classes.dex */
    public static final class a implements Comparable<Long> {
        public final String a;
        @Nullable
        public final a b;
        public final long c;
        public final int d;
        public final long e;
        public final String f;
        public final String g;
        public final long h;
        public final long i;
        public final boolean j;

        public a(String str, long j, long j2) {
            this(str, null, 0L, -1, -9223372036854775807L, null, null, j, j2, false);
        }

        /* renamed from: a */
        public int compareTo(@NonNull Long l) {
            if (this.e > l.longValue()) {
                return 1;
            }
            return this.e < l.longValue() ? -1 : 0;
        }

        public a(String str, a aVar, long j, int i, long j2, String str2, String str3, long j3, long j4, boolean z) {
            this.a = str;
            this.b = aVar;
            this.c = j;
            this.d = i;
            this.e = j2;
            this.f = str2;
            this.g = str3;
            this.h = j3;
            this.i = j4;
            this.j = z;
        }
    }

    public qe(int i, String str, List<String> list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List<a> list2) {
        super(str, list);
        this.b = j2;
        this.c = i2;
        this.d = j3;
        this.e = z2;
        this.f = z3;
        this.g = drmInitData;
        this.h = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            a aVar = list2.get(list2.size() - 1);
            this.i = aVar.e + aVar.c;
        } else {
            this.i = 0L;
        }
        if (j != -9223372036854775807L) {
            int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        }
    }

    public long a() {
        return this.b + this.i;
    }
}
