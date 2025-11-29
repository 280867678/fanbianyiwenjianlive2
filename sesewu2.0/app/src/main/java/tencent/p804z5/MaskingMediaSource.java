package tencent.p804z5;

import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p026a6.AdPlaybackState;
import tencent.p679v4.MediaItem;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.TransferListener;
import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.CompositeMediaSource;

/* renamed from: tencent.z5.z */
/* loaded from: classes.dex */
public final class MaskingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: j */
    public final AbstractC7134d0 f27231j;

    /* renamed from: k */
    public final boolean f27232k;

    /* renamed from: l */
    public final Timeline.C5791c f27233l;

    /* renamed from: m */
    public final Timeline.C5790b f27234m;

    /* renamed from: n */
    public C7168a f27235n;

    /* renamed from: o */
    public MaskingMediaPeriod f27236o;

    /* renamed from: p */
    public boolean f27237p;

    /* renamed from: q */
    public boolean f27238q;

    /* renamed from: r */
    public boolean f27239r;

    /* compiled from: MaskingMediaSource.java */
    /* renamed from: tencent.z5.z$a */
    /* loaded from: classes.dex */
    public static final class C7168a extends ForwardingTimeline {

        /* renamed from: e */
        public static final Object f27240e = new Object();

        /* renamed from: c */
        public final Object f27241c;

        /* renamed from: d */
        public final Object f27242d;

        public C7168a(Timeline z1Var, Object obj, Object obj2) {
            super(z1Var);
            this.f27241c = obj;
            this.f27242d = obj2;
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: b */
        public int mo196b(Object obj) {
            Object obj2;
            Timeline z1Var = this.f27216b;
            if (f27240e.equals(obj) && (obj2 = this.f27242d) != null) {
                obj = obj2;
            }
            return z1Var.mo196b(obj);
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: g */
        public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
            this.f27216b.mo195g(i, bVar, z);
            if (C6958m0.m628a(bVar.f22263b, this.f27242d) && z) {
                bVar.f22263b = f27240e;
            }
            return bVar;
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: m */
        public Object mo193m(int i) {
            Object m = this.f27216b.mo193m(i);
            return C6958m0.m628a(m, this.f27242d) ? f27240e : m;
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: o */
        public Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
            this.f27216b.mo192o(i, cVar, j);
            if (C6958m0.m628a(cVar.f22273a, this.f27241c)) {
                cVar.f22273a = Timeline.C5791c.f22269r;
            }
            return cVar;
        }
    }

    /* compiled from: MaskingMediaSource.java */
    /* renamed from: tencent.z5.z$b */
    /* loaded from: classes.dex */
    public static final class C7169b extends Timeline {

        /* renamed from: b */
        public final MediaItem f27243b;

        public C7169b(MediaItem d1Var) {
            this.f27243b = d1Var;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: b */
        public int mo196b(Object obj) {
            return obj == C7168a.f27240e ? 0 : -1;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: g */
        public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
            Object obj = null;
            Integer num = z ? 0 : null;
            if (z) {
                obj = C7168a.f27240e;
            }
            bVar.m2561e(num, obj, 0, -9223372036854775807L, 0L, AdPlaybackState.f5340g, true);
            return bVar;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: i */
        public int mo194i() {
            return 1;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: m */
        public Object mo193m(int i) {
            return C7168a.f27240e;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: o */
        public Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
            cVar.m2557d(Timeline.C5791c.f22269r, this.f27243b, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f22284l = true;
            return cVar;
        }

        @Override // tencent.p679v4.Timeline
        /* renamed from: p */
        public int mo191p() {
            return 1;
        }
    }

    public MaskingMediaSource(AbstractC7134d0 d0Var, boolean z) {
        this.f27231j = d0Var;
        this.f27232k = z && d0Var.m360e();
        this.f27233l = new Timeline.C5791c();
        this.f27234m = new Timeline.C5790b();
        Timeline g = d0Var.m359g();
        if (g != null) {
            this.f27235n = new C7168a(g, null, null);
            this.f27239r = true;
            return;
        }
        this.f27235n = new C7168a(new C7169b(d0Var.mo202a()), Timeline.C5791c.f22269r, C7168a.f27240e);
    }

    /* renamed from: A */
    public MaskingMediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        MaskingMediaPeriod yVar = new MaskingMediaPeriod(aVar, nVar, j);
        AbstractC7134d0 d0Var = this.f27231j;
        C5817h0.m2426r(yVar.f27227d == null);
        yVar.f27227d = d0Var;
        if (this.f27238q) {
            Object obj = aVar.f26999a;
            if (this.f27235n.f27242d != null && obj.equals(C7168a.f27240e)) {
                obj = this.f27235n.f27242d;
            }
            yVar.m220a(aVar.m358b(obj));
        } else {
            this.f27236o = yVar;
            if (!this.f27237p) {
                this.f27237p = true;
                m247z(null, this.f27231j);
            }
        }
        return yVar;
    }

    @RequiresNonNull({"unpreparedMaskingMediaPeriod"})
    /* renamed from: B */
    public final void m203B(long j) {
        MaskingMediaPeriod yVar = this.f27236o;
        int b = this.f27235n.mo196b(yVar.f27224a.f26999a);
        if (b != -1) {
            long j2 = this.f27235n.m2571f(b, this.f27234m).f22265d;
            if (j2 != -9223372036854775807L && j >= j2) {
                j = Math.max(0L, j2 - 1);
            }
            yVar.f27230g = j;
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f27231j.mo202a();
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: f */
    public void mo200f(MediaPeriod b0Var) {
        MaskingMediaPeriod yVar = (MaskingMediaPeriod) b0Var;
        if (yVar.f27228e != null) {
            AbstractC7134d0 d0Var = yVar.f27227d;
            Objects.requireNonNull(d0Var);
            d0Var.mo200f(yVar.f27228e);
        }
        if (b0Var == this.f27236o) {
            this.f27236o = null;
        }
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f27198i = d0Var;
        this.f27197h = C6958m0.m617l();
        if (!this.f27232k) {
            this.f27237p = true;
            m247z(null, this.f27231j);
        }
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        this.f27238q = false;
        this.f27237p = false;
        for (CompositeMediaSource.C7164b bVar : this.f27196g.values()) {
            bVar.f27202a.mo270j(bVar.f27203b);
            bVar.f27202a.mo268n(bVar.f27204c);
            bVar.f27202a.mo273c(bVar.f27204c);
        }
        this.f27196g.clear();
    }
}
