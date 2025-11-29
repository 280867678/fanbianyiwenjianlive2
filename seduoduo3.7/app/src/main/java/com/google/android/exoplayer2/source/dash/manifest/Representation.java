package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.manifest.SegmentBase;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Representation {

    /* renamed from: a */
    public final long f17200a;

    /* renamed from: b */
    public final Format f17201b;

    /* renamed from: c */
    public final String f17202c;

    /* renamed from: d */
    public final long f17203d;

    /* renamed from: e */
    public final List<Descriptor> f17204e;

    /* renamed from: f */
    public final RangedUri f17205f;

    /* loaded from: classes.dex */
    public static class MultiSegmentRepresentation extends Representation implements DashSegmentIndex {
        @VisibleForTesting

        /* renamed from: g */
        public final SegmentBase.MultiSegmentBase f17206g;

        public MultiSegmentRepresentation(long j, Format format, String str, SegmentBase.MultiSegmentBase multiSegmentBase, @Nullable List<Descriptor> list) {
            super(j, format, str, multiSegmentBase, list);
            this.f17206g = multiSegmentBase;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo27632a(long j) {
            return this.f17206g.m27643b(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public RangedUri mo27629b(long j) {
            return this.f17206g.mo27635a(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: c */
        public long mo27627c(long j) {
            return this.f17206g.mo27637a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        @Nullable
        /* renamed from: c */
        public String mo27649c() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: d */
        public long mo27625d(long j, long j2) {
            return this.f17206g.m27639e(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        /* renamed from: d */
        public DashSegmentIndex mo27648d() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: e */
        public long mo27624e(long j, long j2) {
            return this.f17206g.m27645a(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        @Nullable
        /* renamed from: e */
        public RangedUri mo27647e() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo27631a(long j, long j2) {
            return this.f17206g.m27640d(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public long mo27630b() {
            return this.f17206g.m27644b();
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: c */
        public long mo27626c(long j, long j2) {
            return this.f17206g.m27641c(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public boolean mo27633a() {
            return this.f17206g.mo27638c();
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public long mo27628b(long j, long j2) {
            return this.f17206g.m27642b(j, j2);
        }
    }

    /* loaded from: classes.dex */
    public static class SingleSegmentRepresentation extends Representation {

        /* renamed from: g */
        public final Uri f17207g;

        /* renamed from: h */
        public final long f17208h;
        @Nullable

        /* renamed from: i */
        public final String f17209i;
        @Nullable

        /* renamed from: j */
        public final RangedUri f17210j;
        @Nullable

        /* renamed from: k */
        public final SingleSegmentIndex f17211k;

        public SingleSegmentRepresentation(long j, Format format, String str, SegmentBase.SingleSegmentBase singleSegmentBase, @Nullable List<Descriptor> list, @Nullable String str2, long j2) {
            super(j, format, str, singleSegmentBase, list);
            this.f17207g = Uri.parse(str);
            this.f17210j = singleSegmentBase.m27634b();
            this.f17209i = str2;
            this.f17208h = j2;
            this.f17211k = this.f17210j != null ? null : new SingleSegmentIndex(new RangedUri(null, 0L, j2));
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        @Nullable
        /* renamed from: c */
        public String mo27649c() {
            return this.f17209i;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        @Nullable
        /* renamed from: d */
        public DashSegmentIndex mo27648d() {
            return this.f17211k;
        }

        @Override // com.google.android.exoplayer2.source.dash.manifest.Representation
        @Nullable
        /* renamed from: e */
        public RangedUri mo27647e() {
            return this.f17210j;
        }
    }

    /* renamed from: a */
    public static Representation m27652a(long j, Format format, String str, SegmentBase segmentBase, @Nullable List<Descriptor> list) {
        return m27651a(j, format, str, segmentBase, list, null);
    }

    @Nullable
    /* renamed from: c */
    public abstract String mo27649c();

    @Nullable
    /* renamed from: d */
    public abstract DashSegmentIndex mo27648d();

    @Nullable
    /* renamed from: e */
    public abstract RangedUri mo27647e();

    @Nullable
    /* renamed from: f */
    public RangedUri m27650f() {
        return this.f17205f;
    }

    public Representation(long j, Format format, String str, SegmentBase segmentBase, @Nullable List<Descriptor> list) {
        List<Descriptor> list2;
        this.f17200a = j;
        this.f17201b = format;
        this.f17202c = str;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f17204e = list2;
        this.f17205f = segmentBase.mo27636a(this);
        this.f17203d = segmentBase.m27646a();
    }

    /* renamed from: a */
    public static Representation m27651a(long j, Format format, String str, SegmentBase segmentBase, @Nullable List<Descriptor> list, @Nullable String str2) {
        if (segmentBase instanceof SegmentBase.SingleSegmentBase) {
            return new SingleSegmentRepresentation(j, format, str, (SegmentBase.SingleSegmentBase) segmentBase, list, str2, -1L);
        }
        if (segmentBase instanceof SegmentBase.MultiSegmentBase) {
            return new MultiSegmentRepresentation(j, format, str, (SegmentBase.MultiSegmentBase) segmentBase, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }
}
