package tencent.p710w4;

import android.util.SparseArray;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p056b5.DrmSessionEventListener;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.ImmutableMap;
import tencent.p092c9.RegularImmutableList;
import tencent.p092c9.RegularImmutableMap;
import tencent.p525q5.Metadata;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.C;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.Format;
import tencent.p679v4.MediaItem;
import tencent.p679v4.MediaMetadata;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p710w4.AnalyticsListener;
import tencent.p712w6.BandwidthMeter;
import tencent.p741x4.AudioRendererEventListener;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ListenerSet;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaLoadData;
import tencent.p804z5.MediaPeriodId;
import tencent.p804z5.MediaSourceEventListener;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoRendererEventListener;
import tencent.p805z6.VideoSize;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.w4.f1 */
/* loaded from: classes.dex */
public class AnalyticsCollector implements Player.AbstractC5753e, AudioRendererEventListener, VideoRendererEventListener, MediaSourceEventListener, BandwidthMeter.AbstractC6122a, DrmSessionEventListener {

    /* renamed from: a */
    public final AbstractC6953h f23285a;

    /* renamed from: b */
    public final Timeline.C5790b f23286b;

    /* renamed from: d */
    public final C6069a f23288d;

    /* renamed from: f */
    public ListenerSet<AnalyticsListener> f23290f;

    /* renamed from: g */
    public Player f23291g;

    /* renamed from: h */
    public boolean f23292h;

    /* renamed from: c */
    public final Timeline.C5791c f23287c = new Timeline.C5791c();

    /* renamed from: e */
    public final SparseArray<AnalyticsListener.C6072a> f23289e = new SparseArray<>();

    /* compiled from: AnalyticsCollector.java */
    /* renamed from: tencent.w4.f1$a */
    /* loaded from: classes.dex */
    public static final class C6069a {

        /* renamed from: a */
        public final Timeline.C5790b f23293a;

        /* renamed from: b */
        public ImmutableList<AbstractC7134d0.C7135a> f23294b = RegularImmutableList.f6711e;

        /* renamed from: c */
        public ImmutableMap<AbstractC7134d0.C7135a, Timeline> f23295c = RegularImmutableMap.f6714g;

        /* renamed from: d */
        public AbstractC7134d0.C7135a f23296d;

        /* renamed from: e */
        public AbstractC7134d0.C7135a f23297e;

        /* renamed from: f */
        public AbstractC7134d0.C7135a f23298f;

        public C6069a(Timeline.C5790b bVar) {
            this.f23293a = bVar;
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        }

        /* renamed from: b */
        public static AbstractC7134d0.C7135a m1893b(Player o1Var, ImmutableList<AbstractC7134d0.C7135a> rVar, AbstractC7134d0.C7135a aVar, Timeline.C5790b bVar) {
            Timeline J = o1Var.mo2637J();
            int t = o1Var.mo2594t();
            Object m = J.m2566q() ? null : J.mo193m(t);
            int b = (o1Var.mo2607h() || J.m2566q()) ? -1 : J.m2571f(t, bVar).m2564b(C.m2788b(o1Var.getCurrentPosition()) - bVar.f22266e);
            for (int i = 0; i < rVar.size(); i++) {
                AbstractC7134d0.C7135a aVar2 = rVar.get(i);
                if (m1892c(aVar2, m, o1Var.mo2607h(), o1Var.mo2590y(), o1Var.mo2643D(), b)) {
                    return aVar2;
                }
            }
            if (rVar.isEmpty() && aVar != null) {
                if (m1892c(aVar, m, o1Var.mo2607h(), o1Var.mo2590y(), o1Var.mo2643D(), b)) {
                    return aVar;
                }
            }
            return null;
        }

        /* renamed from: c */
        public static boolean m1892c(AbstractC7134d0.C7135a aVar, Object obj, boolean z, int i, int i2, int i3) {
            if (!aVar.f26999a.equals(obj)) {
                return false;
            }
            return (z && aVar.f27000b == i && aVar.f27001c == i2) || (!z && aVar.f27000b == -1 && aVar.f27003e == i3);
        }

        /* renamed from: a */
        public final void m1894a(ImmutableMap.C1326a<AbstractC7134d0.C7135a, Timeline> aVar, AbstractC7134d0.C7135a aVar2, Timeline z1Var) {
            if (aVar2 != null) {
                if (z1Var.mo196b(aVar2.f26999a) != -1) {
                    aVar.m9402c(aVar2, z1Var);
                    return;
                }
                Timeline z1Var2 = this.f23295c.get(aVar2);
                if (z1Var2 != null) {
                    aVar.m9402c(aVar2, z1Var2);
                }
            }
        }

        /* renamed from: d */
        public final void m1891d(Timeline z1Var) {
            ImmutableMap.C1326a<AbstractC7134d0.C7135a, Timeline> aVar = new ImmutableMap.C1326a<>(4);
            if (this.f23294b.isEmpty()) {
                m1894a(aVar, this.f23297e, z1Var);
                if (!AnimatorSetCompat.m2379B(this.f23298f, this.f23297e)) {
                    m1894a(aVar, this.f23298f, z1Var);
                }
                if (!AnimatorSetCompat.m2379B(this.f23296d, this.f23297e) && !AnimatorSetCompat.m2379B(this.f23296d, this.f23298f)) {
                    m1894a(aVar, this.f23296d, z1Var);
                }
            } else {
                for (int i = 0; i < this.f23294b.size(); i++) {
                    m1894a(aVar, this.f23294b.get(i), z1Var);
                }
                if (!this.f23294b.contains(this.f23296d)) {
                    m1894a(aVar, this.f23296d, z1Var);
                }
            }
            this.f23295c = aVar.m9404a();
        }
    }

    public AnalyticsCollector(AbstractC6953h hVar) {
        this.f23285a = hVar;
        this.f23290f = new ListenerSet<>(new CopyOnWriteArraySet(), C6958m0.m609t(), hVar, C6065e0.f23278a);
        Timeline.C5790b bVar = new Timeline.C5790b();
        this.f23286b = bVar;
        this.f23288d = new C6069a(bVar);
    }

    @Override // tencent.p056b5.DrmSessionEventListener
    /* renamed from: a */
    public final void mo246a(int i, AbstractC7134d0.C7135a aVar) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> q0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.q0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDrmKeysRemoved(AnalyticsListener.C6072a.this);
            }
        };
        this.f23289e.put(1034, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1034, q0Var);
        tVar.m591a();
    }

    @Override // tencent.p056b5.DrmSessionEventListener
    /* renamed from: b */
    public final void mo245b(int i, AbstractC7134d0.C7135a aVar, final Exception exc) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> oVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.o
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDrmSessionManagerError(AnalyticsListener.C6072a.this, exc);
            }
        };
        this.f23289e.put(1032, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1032, oVar);
        tVar.m591a();
    }

    @Override // tencent.p056b5.DrmSessionEventListener
    /* renamed from: c */
    public final void mo244c(int i, AbstractC7134d0.C7135a aVar) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> eVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.e
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDrmKeysLoaded(AnalyticsListener.C6072a.this);
            }
        };
        this.f23289e.put(1031, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1031, eVar);
        tVar.m591a();
    }

    @Override // tencent.p056b5.DrmSessionEventListener
    /* renamed from: d */
    public final void mo243d(int i, AbstractC7134d0.C7135a aVar, final int i2) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> b0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.b0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar2 = AnalyticsListener.C6072a.this;
                int i3 = i2;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onDrmSessionAcquired(aVar2);
                g1Var.onDrmSessionAcquired(aVar2, i3);
            }
        };
        this.f23289e.put(1030, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1030, b0Var);
        tVar.m591a();
    }

    @Override // tencent.p056b5.DrmSessionEventListener
    /* renamed from: e */
    public final void mo242e(int i, AbstractC7134d0.C7135a aVar) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> m0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.m0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDrmSessionReleased(AnalyticsListener.C6072a.this);
            }
        };
        this.f23289e.put(1035, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1035, m0Var);
        tVar.m591a();
    }

    @Override // tencent.p056b5.DrmSessionEventListener
    /* renamed from: f */
    public final void mo241f(int i, AbstractC7134d0.C7135a aVar) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> uVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.u
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDrmKeysRestored(AnalyticsListener.C6072a.this);
            }
        };
        this.f23289e.put(1033, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1033, uVar);
        tVar.m591a();
    }

    /* renamed from: g */
    public final AnalyticsListener.C6072a m1900g() {
        return m1898i(this.f23288d.f23296d);
    }

    @RequiresNonNull({"player"})
    /* renamed from: h */
    public final AnalyticsListener.C6072a m1899h(Timeline z1Var, int i, AbstractC7134d0.C7135a aVar) {
        long j;
        AbstractC7134d0.C7135a aVar2 = z1Var.m2566q() ? null : aVar;
        long d = this.f23285a.mo675d();
        boolean z = true;
        boolean z2 = z1Var.equals(this.f23291g.mo2637J()) && i == this.f23291g.mo2632O();
        long j2 = 0;
        if (aVar2 != null && aVar2.m361a()) {
            if (!(z2 && this.f23291g.mo2590y() == aVar2.f27000b && this.f23291g.mo2643D() == aVar2.f27001c)) {
                z = false;
            }
            if (z) {
                j2 = this.f23291g.getCurrentPosition();
            }
        } else if (z2) {
            j = this.f23291g.mo2605i();
            return new AnalyticsListener.C6072a(d, z1Var, i, aVar2, j, this.f23291g.mo2637J(), this.f23291g.mo2632O(), this.f23288d.f23296d, this.f23291g.getCurrentPosition(), this.f23291g.mo2602k());
        } else if (!z1Var.m2566q()) {
            j2 = z1Var.mo192o(i, this.f23287c, 0L).m2560a();
        }
        j = j2;
        return new AnalyticsListener.C6072a(d, z1Var, i, aVar2, j, this.f23291g.mo2637J(), this.f23291g.mo2632O(), this.f23288d.f23296d, this.f23291g.getCurrentPosition(), this.f23291g.mo2602k());
    }

    /* renamed from: i */
    public final AnalyticsListener.C6072a m1898i(AbstractC7134d0.C7135a aVar) {
        Objects.requireNonNull(this.f23291g);
        Timeline z1Var = aVar == null ? null : this.f23288d.f23295c.get(aVar);
        if (aVar != null && z1Var != null) {
            return m1899h(z1Var, z1Var.mo2570h(aVar.f26999a, this.f23286b).f22264c, aVar);
        }
        int O = this.f23291g.mo2632O();
        Timeline J = this.f23291g.mo2637J();
        if (!(O < J.mo191p())) {
            J = Timeline.f22261a;
        }
        return m1899h(J, O, null);
    }

    /* renamed from: j */
    public final AnalyticsListener.C6072a m1897j(int i, AbstractC7134d0.C7135a aVar) {
        Objects.requireNonNull(this.f23291g);
        boolean z = true;
        if (aVar != null) {
            if (this.f23288d.f23295c.get(aVar) == null) {
                z = false;
            }
            if (z) {
                return m1898i(aVar);
            }
            return m1899h(Timeline.f22261a, i, aVar);
        }
        Timeline J = this.f23291g.mo2637J();
        if (i >= J.mo191p()) {
            z = false;
        }
        if (!z) {
            J = Timeline.f22261a;
        }
        return m1899h(J, i, null);
    }

    /* renamed from: k */
    public final AnalyticsListener.C6072a m1896k() {
        return m1898i(this.f23288d.f23297e);
    }

    /* renamed from: l */
    public final AnalyticsListener.C6072a m1895l() {
        return m1898i(this.f23288d.f23298f);
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioCodecError(final Exception exc) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> y0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.y0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onAudioCodecError(AnalyticsListener.C6072a.this, exc);
            }
        };
        this.f23289e.put(1037, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1037, y0Var);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioDecoderInitialized(final String str, final long j, final long j2) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> k0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.k0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                String str2 = str;
                long j3 = j2;
                long j4 = j;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onAudioDecoderInitialized(aVar, str2, j3);
                g1Var.onAudioDecoderInitialized(aVar, str2, j4, j3);
                g1Var.onDecoderInitialized(aVar, 1, str2, j3);
            }
        };
        this.f23289e.put(1009, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1009, k0Var);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioDecoderReleased(final String str) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> jVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.j
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onAudioDecoderReleased(AnalyticsListener.C6072a.this, str);
            }
        };
        this.f23289e.put(1013, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1013, jVar);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioDisabled(final DecoderCounters dVar) {
        final AnalyticsListener.C6072a k = m1896k();
        ListenerSet.AbstractC6964a<AnalyticsListener> tVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.t
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                DecoderCounters dVar2 = dVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onAudioDisabled(aVar, dVar2);
                g1Var.onDecoderDisabled(aVar, 1, dVar2);
            }
        };
        this.f23289e.put(1014, k);
        ListenerSet<AnalyticsListener> tVar2 = this.f23290f;
        tVar2.m590b(1014, tVar);
        tVar2.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioEnabled(final DecoderCounters dVar) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> rVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.r
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                DecoderCounters dVar2 = dVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onAudioEnabled(aVar, dVar2);
                g1Var.onDecoderEnabled(aVar, 1, dVar2);
            }
        };
        this.f23289e.put(1008, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1008, rVar);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioInputFormatChanged(final Format y0Var, final DecoderReuseEvaluation gVar) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> i0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.i0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                Format y0Var2 = y0Var;
                DecoderReuseEvaluation gVar2 = gVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onAudioInputFormatChanged(aVar, y0Var2);
                g1Var.onAudioInputFormatChanged(aVar, y0Var2, gVar2);
                g1Var.onDecoderInputFormatChanged(aVar, 1, y0Var2);
            }
        };
        this.f23289e.put(1010, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1010, i0Var);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioPositionAdvancing(final long j) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> w0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.w0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onAudioPositionAdvancing(AnalyticsListener.C6072a.this, j);
            }
        };
        this.f23289e.put(1011, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1011, w0Var);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioSinkError(final Exception exc) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> kVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.k
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onAudioSinkError(AnalyticsListener.C6072a.this, exc);
            }
        };
        this.f23289e.put(1018, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1018, kVar);
        tVar.m591a();
    }

    @Override // tencent.p741x4.AudioRendererEventListener
    public final void onAudioUnderrun(final int i, final long j, final long j2) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> z0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.z0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onAudioUnderrun(AnalyticsListener.C6072a.this, i, j, j2);
            }
        };
        this.f23289e.put(1012, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1012, z0Var);
        tVar.m591a();
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public final void onDownstreamFormatChanged(int i, AbstractC7134d0.C7135a aVar, final MediaLoadData a0Var) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> a1Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.a1
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDownstreamFormatChanged(AnalyticsListener.C6072a.this, a0Var);
            }
        };
        this.f23289e.put(1004, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1004, a1Var);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onDroppedFrames(final int i, final long j) {
        final AnalyticsListener.C6072a k = m1896k();
        ListenerSet.AbstractC6964a<AnalyticsListener> c0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.c0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onDroppedVideoFrames(AnalyticsListener.C6072a.this, i, j);
            }
        };
        this.f23289e.put(1023, k);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1023, c0Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onIsLoadingChanged(final boolean z) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> nVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.n
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                boolean z2 = z;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onLoadingChanged(aVar, z2);
                g1Var.onIsLoadingChanged(aVar, z2);
            }
        };
        this.f23289e.put(4, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(4, nVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsPlayingChanged(final boolean z) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> f0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.f0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onIsPlayingChanged(AnalyticsListener.C6072a.this, z);
            }
        };
        this.f23289e.put(8, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(8, f0Var);
        tVar.m591a();
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public final void onLoadCanceled(int i, AbstractC7134d0.C7135a aVar, final LoadEventInfo xVar, final MediaLoadData a0Var) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> p0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.p0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onLoadCanceled(AnalyticsListener.C6072a.this, xVar, a0Var);
            }
        };
        this.f23289e.put(1002, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1002, p0Var);
        tVar.m591a();
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public final void onLoadCompleted(int i, AbstractC7134d0.C7135a aVar, final LoadEventInfo xVar, final MediaLoadData a0Var) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> qVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.q
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onLoadCompleted(AnalyticsListener.C6072a.this, xVar, a0Var);
            }
        };
        this.f23289e.put(1001, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1001, qVar);
        tVar.m591a();
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public final void onLoadError(int i, AbstractC7134d0.C7135a aVar, final LoadEventInfo xVar, final MediaLoadData a0Var, final IOException iOException, final boolean z) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> pVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.p
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onLoadError(AnalyticsListener.C6072a.this, xVar, a0Var, iOException, z);
            }
        };
        this.f23289e.put(1003, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1003, pVar);
        tVar.m591a();
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public final void onLoadStarted(int i, AbstractC7134d0.C7135a aVar, final LoadEventInfo xVar, final MediaLoadData a0Var) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> wVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.w
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onLoadStarted(AnalyticsListener.C6072a.this, xVar, a0Var);
            }
        };
        this.f23289e.put(IjkMediaCodecInfo.RANK_MAX, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(IjkMediaCodecInfo.RANK_MAX, wVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onMediaItemTransition(final MediaItem d1Var, final int i) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> u0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.u0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onMediaItemTransition(AnalyticsListener.C6072a.this, d1Var, i);
            }
        };
        this.f23289e.put(1, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1, u0Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaMetadataChanged(final MediaMetadata e1Var) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> vVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.v
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onMediaMetadataChanged(AnalyticsListener.C6072a.this, e1Var);
            }
        };
        this.f23289e.put(15, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(15, vVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p525q5.MetadataOutput
    public final void onMetadata(final Metadata aVar) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> hVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.h
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onMetadata(AnalyticsListener.C6072a.this, aVar);
            }
        };
        this.f23289e.put(1007, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1007, hVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> aVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.a
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlayWhenReadyChanged(AnalyticsListener.C6072a.this, z, i);
            }
        };
        this.f23289e.put(6, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(6, aVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onPlaybackParametersChanged(final PlaybackParameters m1Var) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> bVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.b
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlaybackParametersChanged(AnalyticsListener.C6072a.this, m1Var);
            }
        };
        this.f23289e.put(13, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(13, bVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public final void onPlaybackStateChanged(final int i) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> zVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.z
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlaybackStateChanged(AnalyticsListener.C6072a.this, i);
            }
        };
        this.f23289e.put(5, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(5, zVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> sVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.s
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlaybackSuppressionReasonChanged(AnalyticsListener.C6072a.this, i);
            }
        };
        this.f23289e.put(7, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(7, sVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onPlayerError(final ExoPlaybackException r0Var) {
        final AnalyticsListener.C6072a aVar;
        MediaPeriodId c0Var = r0Var.mediaPeriodId;
        if (c0Var != null) {
            aVar = m1898i(new AbstractC7134d0.C7135a(c0Var));
        } else {
            aVar = m1900g();
        }
        ListenerSet.AbstractC6964a<AnalyticsListener> dVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.d
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlayerError(AnalyticsListener.C6072a.this, r0Var);
            }
        };
        this.f23289e.put(11, aVar);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(11, dVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> iVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.i
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlayerStateChanged(AnalyticsListener.C6072a.this, z, i);
            }
        };
        this.f23289e.put(-1, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(-1, iVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public final void onPositionDiscontinuity(final Player.C5754f fVar, final Player.C5754f fVar2, final int i) {
        if (i == 1) {
            this.f23292h = false;
        }
        C6069a aVar = this.f23288d;
        Player o1Var = this.f23291g;
        Objects.requireNonNull(o1Var);
        aVar.f23296d = C6069a.m1893b(o1Var, aVar.f23294b, aVar.f23297e, aVar.f23293a);
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> h0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.h0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar2 = AnalyticsListener.C6072a.this;
                int i2 = i;
                Player.C5754f fVar3 = fVar;
                Player.C5754f fVar4 = fVar2;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onPositionDiscontinuity(aVar2, i2);
                g1Var.onPositionDiscontinuity(aVar2, fVar3, fVar4, i2);
            }
        };
        this.f23289e.put(12, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(12, h0Var);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onRenderedFirstFrame(final Object obj, final long j) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> l0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.l0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj2) {
                ((AnalyticsListener) obj2).onRenderedFirstFrame(AnalyticsListener.C6072a.this, obj, j);
            }
        };
        this.f23289e.put(1027, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1027, l0Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onRepeatModeChanged(final int i) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> d1Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.d1
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onRepeatModeChanged(AnalyticsListener.C6072a.this, i);
            }
        };
        this.f23289e.put(9, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(9, d1Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public final void onSeekProcessed() {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> xVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.x
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onSeekProcessed(AnalyticsListener.C6072a.this);
            }
        };
        this.f23289e.put(-1, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(-1, xVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> b1Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.b1
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onShuffleModeChanged(AnalyticsListener.C6072a.this, z);
            }
        };
        this.f23289e.put(10, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(10, b1Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> g0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.g0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onSkipSilenceEnabledChanged(AnalyticsListener.C6072a.this, z);
            }
        };
        this.f23289e.put(1017, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1017, g0Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onStaticMetadataChanged(final List<Metadata> list) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> yVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.y
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onStaticMetadataChanged(AnalyticsListener.C6072a.this, list);
            }
        };
        this.f23289e.put(3, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(3, yVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onSurfaceSizeChanged(final int i, final int i2) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> lVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.l
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onSurfaceSizeChanged(AnalyticsListener.C6072a.this, i, i2);
            }
        };
        this.f23289e.put(1029, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1029, lVar);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public final void onTimelineChanged(Timeline z1Var, final int i) {
        C6069a aVar = this.f23288d;
        Player o1Var = this.f23291g;
        Objects.requireNonNull(o1Var);
        aVar.f23296d = C6069a.m1893b(o1Var, aVar.f23294b, aVar.f23297e, aVar.f23293a);
        aVar.m1891d(o1Var.mo2637J());
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> t0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.t0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onTimelineChanged(AnalyticsListener.C6072a.this, i);
            }
        };
        this.f23289e.put(0, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(0, t0Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public final void onTracksChanged(final TrackGroupArray r0Var, final TrackSelectionArray kVar) {
        final AnalyticsListener.C6072a g = m1900g();
        ListenerSet.AbstractC6964a<AnalyticsListener> j0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.j0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onTracksChanged(AnalyticsListener.C6072a.this, r0Var, kVar);
            }
        };
        this.f23289e.put(2, g);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(2, j0Var);
        tVar.m591a();
    }

    @Override // tencent.p804z5.MediaSourceEventListener
    public final void onUpstreamDiscarded(int i, AbstractC7134d0.C7135a aVar, final MediaLoadData a0Var) {
        final AnalyticsListener.C6072a j = m1897j(i, aVar);
        ListenerSet.AbstractC6964a<AnalyticsListener> v0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.v0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onUpstreamDiscarded(AnalyticsListener.C6072a.this, a0Var);
            }
        };
        this.f23289e.put(1005, j);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1005, v0Var);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoCodecError(final Exception exc) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> gVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.g
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onVideoCodecError(AnalyticsListener.C6072a.this, exc);
            }
        };
        this.f23289e.put(1038, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1038, gVar);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoDecoderInitialized(final String str, final long j, final long j2) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> cVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.c
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                String str2 = str;
                long j3 = j2;
                long j4 = j;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onVideoDecoderInitialized(aVar, str2, j3);
                g1Var.onVideoDecoderInitialized(aVar, str2, j4, j3);
                g1Var.onDecoderInitialized(aVar, 2, str2, j3);
            }
        };
        this.f23289e.put(1021, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1021, cVar);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoDecoderReleased(final String str) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> n0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.n0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onVideoDecoderReleased(AnalyticsListener.C6072a.this, str);
            }
        };
        this.f23289e.put(1024, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1024, n0Var);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoDisabled(final DecoderCounters dVar) {
        final AnalyticsListener.C6072a k = m1896k();
        ListenerSet.AbstractC6964a<AnalyticsListener> o0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.o0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                DecoderCounters dVar2 = dVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onVideoDisabled(aVar, dVar2);
                g1Var.onDecoderDisabled(aVar, 2, dVar2);
            }
        };
        this.f23289e.put(1025, k);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1025, o0Var);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoEnabled(final DecoderCounters dVar) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> mVar = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.m
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                DecoderCounters dVar2 = dVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onVideoEnabled(aVar, dVar2);
                g1Var.onDecoderEnabled(aVar, 2, dVar2);
            }
        };
        this.f23289e.put(1020, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1020, mVar);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final AnalyticsListener.C6072a k = m1896k();
        ListenerSet.AbstractC6964a<AnalyticsListener> x0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.x0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onVideoFrameProcessingOffset(AnalyticsListener.C6072a.this, j, i);
            }
        };
        this.f23289e.put(1026, k);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1026, x0Var);
        tVar.m591a();
    }

    @Override // tencent.p805z6.VideoRendererEventListener
    public final void onVideoInputFormatChanged(final Format y0Var, final DecoderReuseEvaluation gVar) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> r0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.r0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                Format y0Var2 = y0Var;
                DecoderReuseEvaluation gVar2 = gVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onVideoInputFormatChanged(aVar, y0Var2);
                g1Var.onVideoInputFormatChanged(aVar, y0Var2, gVar2);
                g1Var.onDecoderInputFormatChanged(aVar, 2, y0Var2);
            }
        };
        this.f23289e.put(1022, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1022, r0Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public final void onVideoSizeChanged(final VideoSize zVar) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> e1Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.e1
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                AnalyticsListener.C6072a aVar = AnalyticsListener.C6072a.this;
                VideoSize zVar2 = zVar;
                AnalyticsListener g1Var = (AnalyticsListener) obj;
                g1Var.onVideoSizeChanged(aVar, zVar2);
                g1Var.onVideoSizeChanged(aVar, zVar2.f27379a, zVar2.f27380b, zVar2.f27381c, zVar2.f27382d);
            }
        };
        this.f23289e.put(1028, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1028, e1Var);
        tVar.m591a();
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public final void onVolumeChanged(final float f) {
        final AnalyticsListener.C6072a l = m1895l();
        ListenerSet.AbstractC6964a<AnalyticsListener> c1Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.c1
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onVolumeChanged(AnalyticsListener.C6072a.this, f);
            }
        };
        this.f23289e.put(1019, l);
        ListenerSet<AnalyticsListener> tVar = this.f23290f;
        tVar.m590b(1019, c1Var);
        tVar.m591a();
    }
}
