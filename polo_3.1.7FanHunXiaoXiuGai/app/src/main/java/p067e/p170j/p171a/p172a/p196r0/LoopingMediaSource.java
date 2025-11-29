package p067e.p170j.p171a.p172a.p196r0;

import android.support.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import p067e.p170j.p171a.p172a.ExoPlayer;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.ShuffleOrder;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4617a0;
import p067e.p170j.p171a.p172a.p217v0.Allocator;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.r0.x */
/* loaded from: classes.dex */
public final class LoopingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: k */
    public final MediaSource f15700k;

    /* renamed from: l */
    public final int f15701l;

    /* renamed from: m */
    public final Map<MediaSource.C4574a, MediaSource.C4574a> f15702m;

    /* renamed from: n */
    public final Map<MediaPeriod, MediaSource.C4574a> f15703n;

    /* compiled from: LoopingMediaSource.java */
    /* renamed from: e.j.a.a.r0.x$a */
    /* loaded from: classes.dex */
    public static final class C4571a extends ForwardingTimeline {
        public C4571a(Timeline g0Var) {
            super(g0Var);
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public int mo7039a(int i, int i2, boolean z) {
            int a = this.f15699b.mo7039a(i, i2, z);
            return a == -1 ? mo7046a(z) : a;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: b */
        public int mo7038b(int i, int i2, boolean z) {
            int b = this.f15699b.mo7038b(i, i2, z);
            return b == -1 ? mo7045b(z) : b;
        }
    }

    /* compiled from: LoopingMediaSource.java */
    /* renamed from: e.j.a.a.r0.x$b */
    /* loaded from: classes.dex */
    public static final class C4572b extends AbstractConcatenatedTimeline {

        /* renamed from: e */
        public final Timeline f15704e;

        /* renamed from: f */
        public final int f15705f;

        /* renamed from: g */
        public final int f15706g;

        /* renamed from: h */
        public final int f15707h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4572b(Timeline g0Var, int i) {
            super(false, new ShuffleOrder.C4496a(i));
            boolean z = false;
            this.f15704e = g0Var;
            this.f15705f = g0Var.mo7037a();
            this.f15706g = g0Var.mo7036b();
            this.f15707h = i;
            int i2 = this.f15705f;
            if (i2 > 0) {
                Assertions.m6340b(i <= Integer.MAX_VALUE / i2 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: a */
        public int mo7037a() {
            return this.f15705f * this.f15707h;
        }

        @Override // p067e.p170j.p171a.p172a.Timeline
        /* renamed from: b */
        public int mo7036b() {
            return this.f15706g * this.f15707h;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: c */
        public int mo7033c(int i) {
            return i / this.f15706g;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: d */
        public Object mo7032d(int i) {
            return Integer.valueOf(i);
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: e */
        public int mo7031e(int i) {
            return i * this.f15705f;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: f */
        public int mo7030f(int i) {
            return i * this.f15706g;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: g */
        public Timeline mo7029g(int i) {
            return this.f15704e;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: b */
        public int mo7035b(int i) {
            return i / this.f15705f;
        }

        @Override // p067e.p170j.p171a.p172a.p196r0.AbstractConcatenatedTimeline
        /* renamed from: b */
        public int mo7034b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }
    }

    public LoopingMediaSource(MediaSource zVar) {
        this(zVar, Integer.MAX_VALUE);
    }

    public LoopingMediaSource(MediaSource zVar, int i) {
        Assertions.m6343a(i > 0);
        this.f15700k = zVar;
        this.f15701l = i;
        this.f15702m = new HashMap();
        this.f15703n = new HashMap();
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.CompositeMediaSource, p067e.p170j.p171a.p172a.p196r0.BaseMediaSource
    /* renamed from: a */
    public void mo7044a(ExoPlayer jVar, boolean z, @Nullable AbstractC4617a0 a0Var) {
        super.mo7044a(jVar, z, a0Var);
        m7105a((LoopingMediaSource) null, this.f15700k);
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public MediaPeriod mo7010a(MediaSource.C4574a aVar, Allocator dVar) {
        if (this.f15701l == Integer.MAX_VALUE) {
            return this.f15700k.mo7010a(aVar, dVar);
        }
        MediaSource.C4574a a = aVar.m7007a(AbstractConcatenatedTimeline.m7119c(aVar.f15708a));
        this.f15702m.put(a, aVar);
        MediaPeriod a2 = this.f15700k.mo7010a(a, dVar);
        this.f15703n.put(a2, a);
        return a2;
    }

    @Override // p067e.p170j.p171a.p172a.p196r0.MediaSource
    /* renamed from: a */
    public void mo7011a(MediaPeriod yVar) {
        this.f15700k.mo7011a(yVar);
        MediaSource.C4574a remove = this.f15703n.remove(yVar);
        if (remove != null) {
            this.f15702m.remove(remove);
        }
    }

    /* renamed from: a */
    public void mo7040b(Void r1, MediaSource zVar, Timeline g0Var, @Nullable Object obj) {
        int i = this.f15701l;
        m7116a(i != Integer.MAX_VALUE ? new C4572b(g0Var, i) : new C4571a(g0Var), obj);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.C4574a mo7043a(Void r2, MediaSource.C4574a aVar) {
        return this.f15701l != Integer.MAX_VALUE ? this.f15702m.get(aVar) : aVar;
    }
}
