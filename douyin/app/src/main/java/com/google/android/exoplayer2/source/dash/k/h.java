package com.google.android.exoplayer2.source.dash.k;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.d;
import com.google.android.exoplayer2.source.dash.k.j;
import java.util.Collections;
import java.util.List;

/* compiled from: Representation.java */
/* loaded from: classes.dex */
public abstract class h {
    public static final long i = -1;

    /* renamed from: b  reason: collision with root package name */
    public final String f5177b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5178c;

    /* renamed from: d  reason: collision with root package name */
    public final Format f5179d;
    public final String e;
    public final long f;
    public final List<d> g;
    private final g h;

    /* compiled from: Representation.java */
    /* loaded from: classes.dex */
    public static class b extends h implements d {
        private final j.a j;

        public b(String str, long j, Format format, String str2, j.a aVar, List<d> list) {
            super(str, j, format, str2, aVar, list);
            this.j = aVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public long a(long j) {
            return this.j.b(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public g b(long j) {
            return this.j.a(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public int c(long j) {
            return this.j.a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.k.h
        public String c() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.h
        public d d() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.h
        public g e() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public long a(long j, long j2) {
            return this.j.a(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public long b(long j, long j2) {
            return this.j.b(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public boolean a() {
            return this.j.c();
        }

        @Override // com.google.android.exoplayer2.source.dash.d
        public long b() {
            return this.j.b();
        }
    }

    /* compiled from: Representation.java */
    /* loaded from: classes.dex */
    public static class c extends h {
        public final Uri j;
        public final long k;
        private final String l;
        private final g m;
        private final k n;

        public c(String str, long j, Format format, String str2, j.e eVar, List<d> list, String str3, long j2) {
            super(str, j, format, str2, eVar, list);
            String str4;
            this.j = Uri.parse(str2);
            this.m = eVar.b();
            k kVar = null;
            if (str3 != null) {
                str4 = str3;
            } else if (str != null) {
                str4 = str + "." + format.o0 + "." + j;
            } else {
                str4 = null;
            }
            this.l = str4;
            this.k = j2;
            this.n = this.m == null ? new k(new g(null, 0L, j2)) : kVar;
        }

        public static c a(String str, long j, Format format, String str2, long j2, long j3, long j4, long j5, List<d> list, String str3, long j6) {
            return new c(str, j, format, str2, new j.e(new g(null, j2, (j3 - j2) + 1), 1L, 0L, j4, (j5 - j4) + 1), list, str3, j6);
        }

        @Override // com.google.android.exoplayer2.source.dash.k.h
        public String c() {
            return this.l;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.h
        public d d() {
            return this.n;
        }

        @Override // com.google.android.exoplayer2.source.dash.k.h
        public g e() {
            return this.m;
        }
    }

    public static h a(String str, long j, Format format, String str2, j jVar) {
        return a(str, j, format, str2, jVar, null);
    }

    public abstract String c();

    public abstract d d();

    public abstract g e();

    public g f() {
        return this.h;
    }

    private h(String str, long j, Format format, String str2, j jVar, List<d> list) {
        List<d> list2;
        this.f5177b = str;
        this.f5178c = j;
        this.f5179d = format;
        this.e = str2;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.g = list2;
        this.h = jVar.a(this);
        this.f = jVar.a();
    }

    public static h a(String str, long j, Format format, String str2, j jVar, List<d> list) {
        return a(str, j, format, str2, jVar, list, null);
    }

    public static h a(String str, long j, Format format, String str2, j jVar, List<d> list, String str3) {
        if (jVar instanceof j.e) {
            return new c(str, j, format, str2, (j.e) jVar, list, str3, -1L);
        }
        if (jVar instanceof j.a) {
            return new b(str, j, format, str2, (j.a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }
}
