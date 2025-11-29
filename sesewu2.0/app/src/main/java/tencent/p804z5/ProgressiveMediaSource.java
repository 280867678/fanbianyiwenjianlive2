package tencent.p804z5;

import java.util.Objects;
import tencent.p056b5.DefaultDrmSessionManagerProvider;
import tencent.p056b5.DrmSessionManager;
import tencent.p056b5.DrmSessionManagerProvider;
import tencent.p120d5.ExtractorsFactory;
import tencent.p679v4.MediaItem;
import tencent.p679v4.Timeline;
import tencent.p712w6.AbstractC6127k;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.DefaultLoadErrorHandlingPolicy;
import tencent.p712w6.LoadErrorHandlingPolicy;
import tencent.p712w6.TransferListener;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.ProgressiveMediaExtractor;
import tencent.p804z5.ProgressiveMediaPeriod;

/* renamed from: tencent.z5.i0 */
/* loaded from: classes.dex */
public final class ProgressiveMediaSource extends BaseMediaSource implements ProgressiveMediaPeriod.AbstractC7145b {

    /* renamed from: g */
    public final MediaItem f27089g;

    /* renamed from: h */
    public final MediaItem.C5725g f27090h;

    /* renamed from: i */
    public final AbstractC6127k.AbstractC6128a f27091i;

    /* renamed from: j */
    public final ProgressiveMediaExtractor.AbstractC7142a f27092j;

    /* renamed from: k */
    public final DrmSessionManager f27093k;

    /* renamed from: l */
    public final LoadErrorHandlingPolicy f27094l;

    /* renamed from: m */
    public final int f27095m;

    /* renamed from: n */
    public boolean f27096n = true;

    /* renamed from: o */
    public long f27097o = -9223372036854775807L;

    /* renamed from: p */
    public boolean f27098p;

    /* renamed from: q */
    public boolean f27099q;

    /* renamed from: r */
    public TransferListener f27100r;

    /* compiled from: ProgressiveMediaSource.java */
    /* renamed from: tencent.z5.i0$a */
    /* loaded from: classes.dex */
    public class C7150a extends ForwardingTimeline {
        public C7150a(Timeline z1Var) {
            super(z1Var);
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: g */
        public Timeline.C5790b mo195g(int i, Timeline.C5790b bVar, boolean z) {
            this.f27216b.mo195g(i, bVar, z);
            bVar.f22267f = true;
            return bVar;
        }

        @Override // tencent.p804z5.ForwardingTimeline, tencent.p679v4.Timeline
        /* renamed from: o */
        public Timeline.C5791c mo192o(int i, Timeline.C5791c cVar, long j) {
            this.f27216b.mo192o(i, cVar, j);
            cVar.f22284l = true;
            return cVar;
        }
    }

    /* compiled from: ProgressiveMediaSource.java */
    /* renamed from: tencent.z5.i0$b */
    /* loaded from: classes.dex */
    public static final class C7151b implements MediaSourceFactory {

        /* renamed from: a */
        public final AbstractC6127k.AbstractC6128a f27101a;

        /* renamed from: b */
        public ProgressiveMediaExtractor.AbstractC7142a f27102b;

        /* renamed from: c */
        public DrmSessionManagerProvider f27103c = new DefaultDrmSessionManagerProvider();

        /* renamed from: d */
        public LoadErrorHandlingPolicy f27104d = new DefaultLoadErrorHandlingPolicy();

        /* renamed from: e */
        public int f27105e = 1048576;

        public C7151b(AbstractC6127k.AbstractC6128a aVar, ExtractorsFactory jVar) {
            C7154k kVar = new C7154k(jVar);
            this.f27101a = aVar;
            this.f27102b = kVar;
        }
    }

    public ProgressiveMediaSource(MediaItem d1Var, AbstractC6127k.AbstractC6128a aVar, ProgressiveMediaExtractor.AbstractC7142a aVar2, DrmSessionManager xVar, LoadErrorHandlingPolicy wVar, int i, C7150a aVar3) {
        MediaItem.C5725g gVar = d1Var.f21719b;
        Objects.requireNonNull(gVar);
        this.f27090h = gVar;
        this.f27089g = d1Var;
        this.f27091i = aVar;
        this.f27092j = aVar2;
        this.f27093k = xVar;
        this.f27094l = wVar;
        this.f27095m = i;
    }

    /* renamed from: A */
    public void m318A(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.f27097o;
        }
        if (this.f27096n || this.f27097o != j || this.f27098p != z || this.f27099q != z2) {
            this.f27097o = j;
            this.f27098p = z;
            this.f27099q = z2;
            this.f27096n = false;
            m317z();
        }
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: a */
    public MediaItem mo202a() {
        return this.f27089g;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: d */
    public void mo201d() {
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: f */
    public void mo200f(MediaPeriod b0Var) {
        ProgressiveMediaPeriod h0Var = (ProgressiveMediaPeriod) b0Var;
        if (h0Var.f27061v) {
            for (SampleQueue k0Var : h0Var.f27058s) {
                k0Var.m307B();
            }
        }
        h0Var.f27050k.m1848g(h0Var);
        h0Var.f27055p.removeCallbacksAndMessages(null);
        h0Var.f27056q = null;
        h0Var.f27039V = true;
    }

    @Override // tencent.p804z5.AbstractC7134d0
    /* renamed from: o */
    public MediaPeriod mo199o(AbstractC7134d0.C7135a aVar, DefaultAllocator nVar, long j) {
        AbstractC6127k createDataSource = this.f27091i.createDataSource();
        TransferListener d0Var = this.f27100r;
        if (d0Var != null) {
            createDataSource.mo223m(d0Var);
        }
        return new ProgressiveMediaPeriod(this.f27090h.f21771a, createDataSource, new BundledExtractorsAdapter(((C7154k) this.f27092j).f27119a), this.f27093k, this.f27163d.m9752g(0, aVar), this.f27094l, this.f27162c.m339r(0, aVar, 0L), this, nVar, this.f27090h.f21776f, this.f27095m);
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: w */
    public void mo198w(TransferListener d0Var) {
        this.f27100r = d0Var;
        this.f27093k.mo9750e();
        m317z();
    }

    @Override // tencent.p804z5.BaseMediaSource
    /* renamed from: y */
    public void mo197y() {
        this.f27093k.release();
    }

    /* renamed from: z */
    public final void m317z() {
        Timeline o0Var = new SinglePeriodTimeline(this.f27097o, this.f27098p, false, this.f27099q, null, this.f27089g);
        if (this.f27096n) {
            o0Var = new C7150a(o0Var);
        }
        m264x(o0Var);
    }
}
