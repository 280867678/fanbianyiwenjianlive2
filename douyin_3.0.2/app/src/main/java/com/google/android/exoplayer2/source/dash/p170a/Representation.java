package com.google.android.exoplayer2.source.dash.p170a;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.p170a.SegmentBase;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.h */
/* loaded from: classes.dex */
public abstract class Representation {

    /* renamed from: d_ */
    public static final long f16036d_ = -1;

    /* renamed from: b */
    public final String f16037b;

    /* renamed from: c */
    public final long f16038c;

    /* renamed from: d */
    public final Format f16039d;

    /* renamed from: e */
    public final String f16040e;

    /* renamed from: f */
    public final long f16041f;

    /* renamed from: g */
    public final List<Descriptor> f16042g;

    /* renamed from: h */
    private final RangedUri f16043h;

    /* renamed from: d */
    public abstract RangedUri mo21991d();

    /* renamed from: e */
    public abstract DashSegmentIndex mo21990e();

    /* renamed from: f */
    public abstract String mo21989f();

    /* renamed from: a */
    public static Representation m21996a(String str, long j, Format format, String str2, SegmentBase jVar) {
        return m21995a(str, j, format, str2, jVar, null);
    }

    /* renamed from: a */
    public static Representation m21995a(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list) {
        return m21994a(str, j, format, str2, jVar, list, null);
    }

    /* renamed from: a */
    public static Representation m21994a(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list, String str3) {
        if (jVar instanceof SegmentBase.C2306e) {
            return new C2301b(str, j, format, str2, (SegmentBase.C2306e) jVar, list, str3, -1L);
        }
        if (jVar instanceof SegmentBase.AbstractC2302a) {
            return new C2300a(str, j, format, str2, (SegmentBase.AbstractC2302a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    private Representation(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list) {
        List<Descriptor> list2;
        this.f16037b = str;
        this.f16038c = j;
        this.f16039d = format;
        this.f16040e = str2;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f16042g = list2;
        this.f16043h = jVar.mo21981a(this);
        this.f16041f = jVar.m21987a();
    }

    /* renamed from: c */
    public RangedUri m21993c() {
        return this.f16043h;
    }

    /* compiled from: Representation.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.h$b */
    /* loaded from: classes.dex */
    public static class C2301b extends Representation {

        /* renamed from: h */
        public final Uri f16045h;

        /* renamed from: i */
        public final long f16046i;

        /* renamed from: j */
        private final String f16047j;

        /* renamed from: k */
        private final RangedUri f16048k;

        /* renamed from: l */
        private final SingleSegmentIndex f16049l;

        /* renamed from: a */
        public static C2301b m21992a(String str, long j, Format format, String str2, long j2, long j3, long j4, long j5, List<Descriptor> list, String str3, long j6) {
            return new C2301b(str, j, format, str2, new SegmentBase.C2306e(new RangedUri(null, j2, (j3 - j2) + 1), 1L, 0L, j4, (j5 - j4) + 1), list, str3, j6);
        }

        public C2301b(String str, long j, Format format, String str2, SegmentBase.C2306e eVar, List<Descriptor> list, String str3, long j2) {
            super(str, j, format, str2, eVar, list);
            String str4;
            this.f16045h = Uri.parse(str2);
            this.f16048k = eVar.m21978b();
            SingleSegmentIndex kVar = null;
            if (str3 != null) {
                str4 = str3;
            } else if (str != null) {
                str4 = str + "." + format.f13182c + "." + j;
            } else {
                str4 = null;
            }
            this.f16047j = str4;
            this.f16046i = j2;
            this.f16049l = this.f16048k == null ? new SingleSegmentIndex(new RangedUri(null, 0L, j2)) : kVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.Representation
        /* renamed from: d */
        public RangedUri mo21991d() {
            return this.f16048k;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.Representation
        /* renamed from: e */
        public DashSegmentIndex mo21990e() {
            return this.f16049l;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.Representation
        /* renamed from: f */
        public String mo21989f() {
            return this.f16047j;
        }
    }

    /* compiled from: Representation.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.h$a */
    /* loaded from: classes.dex */
    public static class C2300a extends Representation implements DashSegmentIndex {

        /* renamed from: h */
        private final SegmentBase.AbstractC2302a f16044h;

        @Override // com.google.android.exoplayer2.source.dash.p170a.Representation
        /* renamed from: d */
        public RangedUri mo21991d() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.Representation
        /* renamed from: e */
        public DashSegmentIndex mo21990e() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.p170a.Representation
        /* renamed from: f */
        public String mo21989f() {
            return null;
        }

        public C2300a(String str, long j, Format format, String str2, SegmentBase.AbstractC2302a aVar, List<Descriptor> list) {
            super(str, j, format, str2, aVar, list);
            this.f16044h = aVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public RangedUri mo21906b(long j) {
            return this.f16044h.mo21980a(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo21908a(long j, long j2) {
            return this.f16044h.m21985a(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo21909a(long j) {
            return this.f16044h.m21986a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public long mo21905b(long j, long j2) {
            return this.f16044h.m21983b(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo21910a() {
            return this.f16044h.m21984b();
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: c */
        public int mo21904c(long j) {
            return this.f16044h.mo21979b(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public boolean mo21907b() {
            return this.f16044h.mo21982c();
        }
    }
}
