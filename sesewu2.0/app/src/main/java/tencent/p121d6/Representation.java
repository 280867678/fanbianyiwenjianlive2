package tencent.p121d6;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import tencent.p089c6.DashSegmentIndex;
import tencent.p121d6.SegmentBase;
import tencent.p679v4.Format;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d6.i */
/* loaded from: classes.dex */
public abstract class Representation {

    /* renamed from: a */
    public final Format f7365a;

    /* renamed from: b */
    public final String f7366b;

    /* renamed from: c */
    public final long f7367c;

    /* renamed from: d */
    public final List<Descriptor> f7368d;

    /* renamed from: e */
    public final RangedUri f7369e;

    /* compiled from: Representation.java */
    /* renamed from: tencent.d6.i$b */
    /* loaded from: classes.dex */
    public static class C1497b extends Representation implements DashSegmentIndex {

        /* renamed from: f */
        public final SegmentBase.AbstractC1499a f7370f;

        public C1497b(long j, Format y0Var, String str, SegmentBase.AbstractC1499a aVar, List<Descriptor> list) {
            super(j, y0Var, str, aVar, list, null);
            this.f7370f = aVar;
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: a */
        public long mo9165a(long j, long j2) {
            return this.f7370f.m9171f(j, j2);
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: b */
        public long mo9164b(long j) {
            return this.f7370f.m9170g(j);
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: c */
        public long mo9163c(long j, long j2) {
            return this.f7370f.m9172e(j, j2);
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: d */
        public long mo9162d(long j, long j2) {
            return this.f7370f.m9173c(j, j2);
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: e */
        public long mo9161e(long j, long j2) {
            SegmentBase.AbstractC1499a aVar = this.f7370f;
            if (aVar.f7379f != null) {
                return -9223372036854775807L;
            }
            long b = aVar.m9174b(j, j2) + aVar.m9173c(j, j2);
            return (aVar.m9172e(b, j) + aVar.m9170g(b)) - aVar.f7382i;
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: f */
        public RangedUri mo9160f(long j) {
            return this.f7370f.mo9166h(this, j);
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: g */
        public boolean mo9159g() {
            return this.f7370f.mo9169i();
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: h */
        public long mo9158h() {
            return this.f7370f.f7377d;
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: i */
        public long mo9157i(long j) {
            return this.f7370f.mo9167d(j);
        }

        @Override // tencent.p089c6.DashSegmentIndex
        /* renamed from: j */
        public long mo9156j(long j, long j2) {
            return this.f7370f.m9174b(j, j2);
        }

        @Override // tencent.p121d6.Representation
        /* renamed from: k */
        public String mo9177k() {
            return null;
        }

        @Override // tencent.p121d6.Representation
        /* renamed from: l */
        public DashSegmentIndex mo9176l() {
            return this;
        }

        @Override // tencent.p121d6.Representation
        /* renamed from: m */
        public RangedUri mo9175m() {
            return null;
        }
    }

    /* compiled from: Representation.java */
    /* renamed from: tencent.d6.i$c */
    /* loaded from: classes.dex */
    public static class C1498c extends Representation {

        /* renamed from: f */
        public final String f7371f;

        /* renamed from: g */
        public final RangedUri f7372g;

        /* renamed from: h */
        public final SingleSegmentIndex f7373h;

        public C1498c(long j, Format y0Var, String str, SegmentBase.C1503e eVar, List<Descriptor> list, String str2, long j2) {
            super(j, y0Var, str, eVar, list, null);
            Uri.parse(str);
            long j3 = eVar.f7390e;
            SingleSegmentIndex lVar = null;
            RangedUri hVar = j3 <= 0 ? null : new RangedUri(null, eVar.f7389d, j3);
            this.f7372g = hVar;
            this.f7371f = str2;
            this.f7373h = hVar == null ? new SingleSegmentIndex(new RangedUri(null, 0L, j2)) : lVar;
        }

        @Override // tencent.p121d6.Representation
        /* renamed from: k */
        public String mo9177k() {
            return this.f7371f;
        }

        @Override // tencent.p121d6.Representation
        /* renamed from: l */
        public DashSegmentIndex mo9176l() {
            return this.f7373h;
        }

        @Override // tencent.p121d6.Representation
        /* renamed from: m */
        public RangedUri mo9175m() {
            return this.f7372g;
        }
    }

    public Representation(long j, Format y0Var, String str, SegmentBase jVar, List list, C1496a aVar) {
        List<Descriptor> list2;
        this.f7365a = y0Var;
        this.f7366b = str;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = Collections.unmodifiableList(list);
        }
        this.f7368d = list2;
        this.f7369e = jVar.mo9168a(this);
        this.f7367c = C6958m0.m637P(jVar.f7376c, 1000000L, jVar.f7375b);
    }

    /* renamed from: k */
    public abstract String mo9177k();

    /* renamed from: l */
    public abstract DashSegmentIndex mo9176l();

    /* renamed from: m */
    public abstract RangedUri mo9175m();
}
