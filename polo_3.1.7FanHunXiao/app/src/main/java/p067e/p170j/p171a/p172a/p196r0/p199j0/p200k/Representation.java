package p067e.p170j.p171a.p172a.p196r0.p199j0.p200k;

import android.net.Uri;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex;
import p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.SegmentBase;

/* renamed from: e.j.a.a.r0.j0.k.i */
/* loaded from: classes.dex */
public abstract class Representation {

    /* renamed from: a */
    public final Format f15240a;

    /* renamed from: b */
    public final String f15241b;

    /* renamed from: c */
    public final long f15242c;

    /* renamed from: d */
    public final List<Descriptor> f15243d;

    /* renamed from: e */
    public final RangedUri f15244e;

    /* compiled from: Representation.java */
    /* renamed from: e.j.a.a.r0.j0.k.i$b */
    /* loaded from: classes.dex */
    public static class C4529b extends Representation implements DashSegmentIndex {

        /* renamed from: f */
        public final SegmentBase.AbstractC4531a f15245f;

        public C4529b(String str, long j, Format format, String str2, SegmentBase.AbstractC4531a aVar, List<Descriptor> list) {
            super(str, j, format, str2, aVar, list);
            this.f15245f = aVar;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: a */
        public long mo7336a(long j) {
            return this.f15245f.m7344b(j);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: b */
        public RangedUri mo7333b(long j) {
            return this.f15245f.mo7339a(this, j);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: c */
        public int mo7331c(long j) {
            return this.f15245f.mo7341a(j);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation
        /* renamed from: c */
        public String mo7350c() {
            return null;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation
        /* renamed from: d */
        public DashSegmentIndex mo7349d() {
            return this;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation
        /* renamed from: e */
        public RangedUri mo7348e() {
            return null;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: a */
        public long mo7335a(long j, long j2) {
            return this.f15245f.m7346a(j, j2);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: b */
        public long mo7332b(long j, long j2) {
            return this.f15245f.m7343b(j, j2);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: a */
        public boolean mo7337a() {
            return this.f15245f.mo7342c();
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.DashSegmentIndex
        /* renamed from: b */
        public long mo7334b() {
            return this.f15245f.m7345b();
        }
    }

    /* compiled from: Representation.java */
    /* renamed from: e.j.a.a.r0.j0.k.i$c */
    /* loaded from: classes.dex */
    public static class C4530c extends Representation {

        /* renamed from: f */
        public final String f15246f;

        /* renamed from: g */
        public final RangedUri f15247g;

        /* renamed from: h */
        public final SingleSegmentIndex f15248h;

        public C4530c(String str, long j, Format format, String str2, SegmentBase.C4535e eVar, List<Descriptor> list, String str3, long j2) {
            super(str, j, format, str2, eVar, list);
            String str4;
            Uri.parse(str2);
            this.f15247g = eVar.m7338b();
            SingleSegmentIndex kVar = null;
            if (str3 != null) {
                str4 = str3;
            } else if (str != null) {
                str4 = str + InstructionFileId.DOT + format.f3244b + InstructionFileId.DOT + j;
            } else {
                str4 = null;
            }
            this.f15246f = str4;
            this.f15248h = this.f15247g == null ? new SingleSegmentIndex(new RangedUri(null, 0L, j2)) : kVar;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation
        /* renamed from: c */
        public String mo7350c() {
            return this.f15246f;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation
        /* renamed from: d */
        public DashSegmentIndex mo7349d() {
            return this.f15248h;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.p199j0.p200k.Representation
        /* renamed from: e */
        public RangedUri mo7348e() {
            return this.f15247g;
        }
    }

    /* renamed from: a */
    public static Representation m7353a(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list) {
        return m7352a(str, j, format, str2, jVar, list, null);
    }

    /* renamed from: c */
    public abstract String mo7350c();

    /* renamed from: d */
    public abstract DashSegmentIndex mo7349d();

    /* renamed from: e */
    public abstract RangedUri mo7348e();

    /* renamed from: f */
    public RangedUri m7351f() {
        return this.f15244e;
    }

    public Representation(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list) {
        List<Descriptor> list2;
        this.f15240a = format;
        this.f15241b = str2;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f15243d = list2;
        this.f15244e = jVar.mo7340a(this);
        this.f15242c = jVar.m7347a();
    }

    /* renamed from: a */
    public static Representation m7352a(String str, long j, Format format, String str2, SegmentBase jVar, List<Descriptor> list, String str3) {
        if (jVar instanceof SegmentBase.C4535e) {
            return new C4530c(str, j, format, str2, (SegmentBase.C4535e) jVar, list, str3, -1L);
        }
        if (jVar instanceof SegmentBase.AbstractC4531a) {
            return new C4529b(str, j, format, str2, (SegmentBase.AbstractC4531a) jVar, list);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }
}
