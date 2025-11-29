package com.google.android.exoplayer2.source.dash.p190a;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.p190a.SegmentBase;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.dash.a.h */
/* loaded from: classes.dex */
public abstract class Representation {

    /* renamed from: d_ */
    public static final long f18062d_ = -1;

    /* renamed from: b */
    public final String f18063b;

    /* renamed from: c */
    public final long f18064c;

    /* renamed from: d */
    public final Format f18065d;

    /* renamed from: e */
    public final String f18066e;

    /* renamed from: f */
    public final long f18067f;

    /* renamed from: g */
    public final List<Descriptor> f18068g;

    /* renamed from: h */
    private final RangedUri f18069h;

    /* renamed from: d */
    public abstract RangedUri mo24576d();

    /* renamed from: e */
    public abstract DashSegmentIndex mo24575e();

    /* renamed from: f */
    public abstract String mo24574f();

    /* renamed from: a */
    public static Representation m24581a(String str, long j, Format format, String str2, SegmentBase jVar) {
        return m24580a(str, j, format, str2, jVar, null);
    }

    /* renamed from: a */
    public static Representation m24580a(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list) {
        return m24579a(str, j, format, str2, jVar, list, null);
    }

    /* renamed from: a */
    public static Representation m24579a(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list, String str3) {
        if (jVar instanceof SegmentBase.C2668e) {
            return new C2663b(str, j, format, str2, (SegmentBase.C2668e) jVar, list, str3, -1L);
        }
        if (jVar instanceof SegmentBase.AbstractC2664a) {
            return new C2662a(str, j, format, str2, (SegmentBase.AbstractC2664a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    private Representation(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list) {
        List<Descriptor> list2;
        this.f18063b = str;
        this.f18064c = j;
        this.f18065d = format;
        this.f18066e = str2;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f18068g = list2;
        this.f18069h = jVar.mo24566a(this);
        this.f18067f = jVar.m24572a();
    }

    /* renamed from: c */
    public RangedUri m24578c() {
        return this.f18069h;
    }

    /* compiled from: Representation.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.h$b */
    /* loaded from: classes.dex */
    public static class C2663b extends Representation {

        /* renamed from: h */
        public final Uri f18071h;

        /* renamed from: i */
        public final long f18072i;

        /* renamed from: j */
        private final String f18073j;

        /* renamed from: k */
        private final RangedUri f18074k;

        /* renamed from: l */
        private final SingleSegmentIndex f18075l;

        /* renamed from: a */
        public static C2663b m24577a(String str, long j, Format format, String str2, long j2, long j3, long j4, long j5, List<Descriptor> list, String str3, long j6) {
            return new C2663b(str, j, format, str2, new SegmentBase.C2668e(new RangedUri(null, j2, (j3 - j2) + 1), 1L, 0L, j4, (j5 - j4) + 1), list, str3, j6);
        }

        public C2663b(String str, long j, Format format, String str2, SegmentBase.C2668e eVar, List<Descriptor> list, String str3, long j2) {
            super(str, j, format, str2, eVar, list);
            String str4;
            this.f18071h = Uri.parse(str2);
            this.f18074k = eVar.m24563b();
            SingleSegmentIndex kVar = null;
            if (str3 != null) {
                str4 = str3;
            } else if (str != null) {
                str4 = str + "." + format.f15208c + "." + j;
            } else {
                str4 = null;
            }
            this.f18073j = str4;
            this.f18072i = j2;
            this.f18075l = this.f18074k == null ? new SingleSegmentIndex(new RangedUri(null, 0L, j2)) : kVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.Representation
        /* renamed from: d */
        public RangedUri mo24576d() {
            return this.f18074k;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.Representation
        /* renamed from: e */
        public DashSegmentIndex mo24575e() {
            return this.f18075l;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.Representation
        /* renamed from: f */
        public String mo24574f() {
            return this.f18073j;
        }
    }

    /* compiled from: Representation.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.a.h$a */
    /* loaded from: classes.dex */
    public static class C2662a extends Representation implements DashSegmentIndex {

        /* renamed from: h */
        private final SegmentBase.AbstractC2664a f18070h;

        @Override // com.google.android.exoplayer2.source.dash.p190a.Representation
        /* renamed from: d */
        public RangedUri mo24576d() {
            return null;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.Representation
        /* renamed from: e */
        public DashSegmentIndex mo24575e() {
            return this;
        }

        @Override // com.google.android.exoplayer2.source.dash.p190a.Representation
        /* renamed from: f */
        public String mo24574f() {
            return null;
        }

        public C2662a(String str, long j, Format format, String str2, SegmentBase.AbstractC2664a aVar, List<Descriptor> list) {
            super(str, j, format, str2, aVar, list);
            this.f18070h = aVar;
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public RangedUri mo24491b(long j) {
            return this.f18070h.mo24565a(this, j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo24493a(long j, long j2) {
            return this.f18070h.m24570a(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo24494a(long j) {
            return this.f18070h.m24571a(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public long mo24490b(long j, long j2) {
            return this.f18070h.m24568b(j, j2);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: a */
        public long mo24495a() {
            return this.f18070h.m24569b();
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: c */
        public int mo24489c(long j) {
            return this.f18070h.mo24564b(j);
        }

        @Override // com.google.android.exoplayer2.source.dash.DashSegmentIndex
        /* renamed from: b */
        public boolean mo24492b() {
            return this.f18070h.mo24567c();
        }
    }
}
