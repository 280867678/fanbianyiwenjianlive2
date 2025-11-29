package tencent.p679v4;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p525q5.Metadata;
import tencent.p583s1.outline;
import tencent.p650u6.ExoTrackSelection;
import tencent.p650u6.TrackSelectionArray;
import tencent.p650u6.TrackSelector;
import tencent.p650u6.TrackSelectorResult;
import tencent.p679v4.C5768v0;
import tencent.p679v4.ExoPlayer;
import tencent.p679v4.Player;
import tencent.p679v4.PlayerMessage;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p710w4.AnalyticsCollector;
import tencent.p710w4.AnalyticsListener;
import tencent.p712w6.BandwidthMeter;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ExoFlags;
import tencent.p774y6.HandlerWrapper;
import tencent.p774y6.ListenerSet;
import tencent.p774y6.SystemHandlerWrapper;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MediaSourceFactory;
import tencent.p804z5.ShuffleOrder;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.v4.t0 */
/* loaded from: classes.dex */
public final class ExoPlayerImpl extends BasePlayer implements ExoPlayer {

    /* renamed from: A */
    public Player.C5749b f22018A;

    /* renamed from: B */
    public MediaMetadata f22019B;

    /* renamed from: C */
    public PlaybackInfo f22020C;

    /* renamed from: D */
    public int f22021D;

    /* renamed from: E */
    public long f22022E;

    /* renamed from: b */
    public final TrackSelectorResult f22023b;

    /* renamed from: c */
    public final Player.C5749b f22024c;

    /* renamed from: d */
    public final Renderer[] f22025d;

    /* renamed from: e */
    public final TrackSelector f22026e;

    /* renamed from: f */
    public final HandlerWrapper f22027f;

    /* renamed from: g */
    public final C5768v0.AbstractC5773e f22028g;

    /* renamed from: h */
    public final C5768v0 f22029h;

    /* renamed from: i */
    public final ListenerSet<Player.AbstractC5751c> f22030i;

    /* renamed from: j */
    public final CopyOnWriteArraySet<ExoPlayer.AbstractC5762a> f22031j;

    /* renamed from: k */
    public final Timeline.C5790b f22032k;

    /* renamed from: l */
    public final List<C5765a> f22033l;

    /* renamed from: m */
    public final boolean f22034m;

    /* renamed from: n */
    public final MediaSourceFactory f22035n;

    /* renamed from: o */
    public final AnalyticsCollector f22036o;

    /* renamed from: p */
    public final Looper f22037p;

    /* renamed from: q */
    public final BandwidthMeter f22038q;

    /* renamed from: r */
    public final AbstractC6953h f22039r;

    /* renamed from: s */
    public int f22040s;

    /* renamed from: t */
    public boolean f22041t;

    /* renamed from: u */
    public int f22042u;

    /* renamed from: v */
    public int f22043v;

    /* renamed from: w */
    public boolean f22044w;

    /* renamed from: x */
    public int f22045x;

    /* renamed from: y */
    public SeekParameters f22046y;

    /* renamed from: z */
    public ShuffleOrder f22047z;

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: tencent.v4.t0$a */
    /* loaded from: classes.dex */
    public static final class C5765a implements MediaSourceInfoHolder {

        /* renamed from: a */
        public final Object f22048a;

        /* renamed from: b */
        public Timeline f22049b;

        public C5765a(Object obj, Timeline z1Var) {
            this.f22048a = obj;
            this.f22049b = z1Var;
        }

        @Override // tencent.p679v4.MediaSourceInfoHolder
        /* renamed from: a */
        public Object mo2718a() {
            return this.f22048a;
        }

        @Override // tencent.p679v4.MediaSourceInfoHolder
        /* renamed from: b */
        public Timeline mo2717b() {
            return this.f22049b;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(Renderer[] s1VarArr, TrackSelector mVar, MediaSourceFactory f0Var, LoadControl c1Var, BandwidthMeter eVar, final AnalyticsCollector f1Var, boolean z, SeekParameters w1Var, LivePlaybackSpeedControl b1Var, long j, boolean z2, AbstractC6953h hVar, Looper looper, final Player o1Var, Player.C5749b bVar) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C6958m0.f26349e;
        StringBuilder R = outline.m3648R(outline.m3657I(str, outline.m3657I(hexString, 30)), "Init ", hexString, " [", "ExoPlayerLib/2.14.2");
        R.append("] [");
        R.append(str);
        R.append("]");
        Log.i("ExoPlayerImpl", R.toString());
        boolean z3 = false;
        C5817h0.m2426r(s1VarArr.length > 0);
        this.f22025d = s1VarArr;
        Objects.requireNonNull(mVar);
        this.f22026e = mVar;
        this.f22035n = f0Var;
        this.f22038q = eVar;
        this.f22036o = f1Var;
        this.f22034m = z;
        this.f22046y = w1Var;
        this.f22037p = looper;
        this.f22039r = hVar;
        this.f22040s = 0;
        this.f22030i = new ListenerSet<>(new CopyOnWriteArraySet(), looper, hVar, new ListenerSet.AbstractC6965b() { // from class: tencent.v4.j
            @Override // tencent.p774y6.ListenerSet.AbstractC6965b
            /* renamed from: a */
            public final void mo587a(Object obj, ExoFlags qVar) {
                ((Player.AbstractC5751c) obj).onEvents(Player.this, new Player.C5752d(qVar));
            }
        });
        this.f22031j = new CopyOnWriteArraySet<>();
        this.f22033l = new ArrayList();
        this.f22047z = new ShuffleOrder.C7161a(0, new Random());
        this.f22023b = new TrackSelectorResult(new RendererConfiguration[s1VarArr.length], new ExoTrackSelection[s1VarArr.length], null);
        this.f22032k = new Timeline.C5790b();
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = {1, 2, 8, 9, 10, 11, 12, 13, 14};
        int i = 0;
        for (int i2 = 9; i < i2; i2 = 9) {
            int i3 = iArr[i];
            C5817h0.m2426r(!false);
            sparseBooleanArray.append(i3, true);
            i++;
        }
        ExoFlags qVar = bVar.f21974a;
        for (int i4 = 0; i4 < qVar.m596b(); i4++) {
            C5817h0.m2445k(i4, 0, qVar.m596b());
            int keyAt = qVar.f26372a.keyAt(i4);
            C5817h0.m2426r(!false);
            sparseBooleanArray.append(keyAt, true);
        }
        C5817h0.m2426r(true);
        Player.C5749b bVar2 = new Player.C5749b(new ExoFlags(sparseBooleanArray, null), null);
        this.f22024c = bVar2;
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        ExoFlags qVar2 = bVar2.f21974a;
        for (int i5 = 0; i5 < qVar2.m596b(); i5++) {
            C5817h0.m2445k(i5, 0, qVar2.m596b());
            int keyAt2 = qVar2.f26372a.keyAt(i5);
            C5817h0.m2426r(!false);
            sparseBooleanArray2.append(keyAt2, true);
        }
        C5817h0.m2426r(true);
        sparseBooleanArray2.append(3, true);
        C5817h0.m2426r(true);
        sparseBooleanArray2.append(7, true);
        C5817h0.m2426r(true);
        this.f22018A = new Player.C5749b(new ExoFlags(sparseBooleanArray2, null), null);
        this.f22019B = MediaMetadata.f21783s;
        this.f22021D = -1;
        this.f22027f = hVar.mo677b(looper, null);
        C5755p pVar = new C5755p(this);
        this.f22028g = pVar;
        this.f22020C = PlaybackInfo.m2778i(this.f22023b);
        if (f1Var != null) {
            C5817h0.m2426r((f1Var.f23291g == null || f1Var.f23288d.f23294b.isEmpty()) ? true : z3);
            f1Var.f23291g = o1Var;
            ListenerSet<AnalyticsListener> tVar = f1Var.f23290f;
            f1Var.f23290f = new ListenerSet<>(tVar.f26383d, looper, tVar.f26380a, new ListenerSet.AbstractC6965b() { // from class: tencent.w4.f
                @Override // tencent.p774y6.ListenerSet.AbstractC6965b
                /* renamed from: a */
                public final void mo587a(Object obj, ExoFlags qVar3) {
                    AnalyticsListener g1Var = (AnalyticsListener) obj;
                    g1Var.onEvents(o1Var, new AnalyticsListener.C6073b(qVar3, AnalyticsCollector.this.f23289e));
                }
            });
            mo2644C(f1Var);
            eVar.mo1869h(new Handler(looper), f1Var);
        }
        this.f22029h = new C5768v0(s1VarArr, mVar, this.f22023b, c1Var, eVar, this.f22040s, this.f22041t, f1Var, w1Var, b1Var, j, z2, looper, hVar, pVar);
    }

    /* renamed from: V */
    public static long m2729V(PlaybackInfo l1Var) {
        Timeline.C5791c cVar = new Timeline.C5791c();
        Timeline.C5790b bVar = new Timeline.C5790b();
        l1Var.f21919a.mo2570h(l1Var.f21920b.f26999a, bVar);
        long j = l1Var.f21921c;
        if (j == -9223372036854775807L) {
            return l1Var.f21919a.m2567n(bVar.f22264c, cVar).f22285m;
        }
        return bVar.f22266e + j;
    }

    /* renamed from: W */
    public static boolean m2728W(PlaybackInfo l1Var) {
        return l1Var.f21923e == 3 && l1Var.f21930l && l1Var.f21931m == 0;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: A */
    public void mo2645A(final int i) {
        if (this.f22040s != i) {
            this.f22040s = i;
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m672b(11, i, 0)).m667b();
            this.f22030i.m590b(9, new ListenerSet.AbstractC6964a() { // from class: tencent.v4.e
                @Override // tencent.p774y6.ListenerSet.AbstractC6964a
                /* renamed from: a */
                public final void mo588a(Object obj) {
                    ((Player.AbstractC5751c) obj).onRepeatModeChanged(i);
                }
            });
            m2720e0();
            this.f22030i.m591a();
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: C */
    public void mo2644C(Player.AbstractC5751c cVar) {
        ListenerSet<Player.AbstractC5751c> tVar = this.f22030i;
        if (!tVar.f26386g) {
            Objects.requireNonNull(cVar);
            tVar.f26383d.add(new ListenerSet.C6966c<>(cVar));
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: D */
    public int mo2643D() {
        if (mo2607h()) {
            return this.f22020C.f21920b.f27001c;
        }
        return -1;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: E */
    public void mo2642E(SurfaceView surfaceView) {
    }

    @Override // tencent.p679v4.Player
    /* renamed from: F */
    public void mo2641F(SurfaceView surfaceView) {
    }

    @Override // tencent.p679v4.Player
    /* renamed from: G */
    public int mo2640G() {
        return this.f22020C.f21931m;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: H */
    public TrackGroupArray mo2639H() {
        return this.f22020C.f21926h;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: I */
    public int mo2638I() {
        return this.f22040s;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: J */
    public Timeline mo2637J() {
        return this.f22020C.f21919a;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: K */
    public Looper mo2636K() {
        return this.f22037p;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: L */
    public boolean mo2635L() {
        return this.f22041t;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: M */
    public void mo2634M(Player.AbstractC5751c cVar) {
        ListenerSet<Player.AbstractC5751c> tVar = this.f22030i;
        Iterator<ListenerSet.C6966c<Player.AbstractC5751c>> it = tVar.f26383d.iterator();
        while (it.hasNext()) {
            ListenerSet.C6966c<Player.AbstractC5751c> next = it.next();
            if (next.f26387a.equals(cVar)) {
                ListenerSet.AbstractC6965b<Player.AbstractC5751c> bVar = tVar.f26382c;
                next.f26390d = true;
                if (next.f26389c) {
                    bVar.mo587a(next.f26387a, next.f26388b.m594b());
                }
                tVar.f26383d.remove(next);
            }
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: N */
    public long mo2633N() {
        if (this.f22020C.f21919a.m2566q()) {
            return this.f22022E;
        }
        PlaybackInfo l1Var = this.f22020C;
        if (l1Var.f21929k.f27002d != l1Var.f21920b.f27002d) {
            return l1Var.f21919a.m2567n(mo2632O(), this.f21862a).m2559b();
        }
        long j = l1Var.f21935q;
        if (this.f22020C.f21929k.m361a()) {
            PlaybackInfo l1Var2 = this.f22020C;
            Timeline.C5790b h = l1Var2.f21919a.mo2570h(l1Var2.f21929k.f26999a, this.f22032k);
            long c = h.m2563c(this.f22020C.f21929k.f27000b);
            j = c == Long.MIN_VALUE ? h.f22265d : c;
        }
        PlaybackInfo l1Var3 = this.f22020C;
        return C.m2787c(m2726Y(l1Var3.f21919a, l1Var3.f21929k, j));
    }

    @Override // tencent.p679v4.Player
    /* renamed from: O */
    public int mo2632O() {
        int T = m2731T();
        if (T == -1) {
            return 0;
        }
        return T;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: P */
    public void mo2631P(TextureView textureView) {
    }

    @Override // tencent.p679v4.Player
    /* renamed from: Q */
    public TrackSelectionArray mo2630Q() {
        return new TrackSelectionArray(this.f22020C.f21927i.f21209c);
    }

    /* renamed from: R */
    public PlayerMessage m2733R(PlayerMessage.AbstractC5758b bVar) {
        return new PlayerMessage(this.f22029h, bVar, this.f22020C.f21919a, mo2632O(), this.f22039r, this.f22029h.f22078i);
    }

    /* renamed from: S */
    public final long m2732S(PlaybackInfo l1Var) {
        if (l1Var.f21919a.m2566q()) {
            return C.m2788b(this.f22022E);
        }
        if (l1Var.f21920b.m361a()) {
            return l1Var.f21937s;
        }
        return m2726Y(l1Var.f21919a, l1Var.f21920b, l1Var.f21937s);
    }

    /* renamed from: T */
    public final int m2731T() {
        if (this.f22020C.f21919a.m2566q()) {
            return this.f22021D;
        }
        PlaybackInfo l1Var = this.f22020C;
        return l1Var.f21919a.mo2570h(l1Var.f21920b.f26999a, this.f22032k).f22264c;
    }

    /* renamed from: U */
    public final Pair<Object, Long> m2730U(Timeline z1Var, int i, long j) {
        if (z1Var.m2566q()) {
            this.f22021D = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f22022E = j;
            return null;
        }
        if (i == -1 || i >= z1Var.mo191p()) {
            i = z1Var.mo230a(this.f22041t);
            j = z1Var.m2567n(i, this.f21862a).m2560a();
        }
        return z1Var.m2569j(this.f21862a, this.f22032k, i, C.m2788b(j));
    }

    /* renamed from: X */
    public final PlaybackInfo m2727X(PlaybackInfo l1Var, Timeline z1Var, Pair<Object, Long> pair) {
        TrackSelectorResult nVar;
        AbstractC7134d0.C7135a aVar;
        List<Metadata> list;
        int i;
        long j;
        C5817h0.m2460f(z1Var.m2566q() || pair != null);
        Timeline z1Var2 = l1Var.f21919a;
        PlaybackInfo h = l1Var.m2779h(z1Var);
        if (z1Var.m2566q()) {
            AbstractC7134d0.C7135a aVar2 = PlaybackInfo.f21918t;
            AbstractC7134d0.C7135a aVar3 = PlaybackInfo.f21918t;
            long b = C.m2788b(this.f22022E);
            TrackGroupArray r0Var = TrackGroupArray.f27209d;
            TrackSelectorResult nVar2 = this.f22023b;
            AbstractIndexedListIterator<Object> aVar4 = ImmutableList.f6743b;
            PlaybackInfo a = h.m2785b(aVar3, b, b, b, 0L, r0Var, nVar2, RegularImmutableList.f6711e).m2786a(aVar3);
            a.f21935q = a.f21937s;
            return a;
        }
        Object obj = h.f21920b.f26999a;
        int i2 = C6958m0.f26345a;
        boolean z = !obj.equals(pair.first);
        AbstractC7134d0.C7135a aVar5 = z ? new AbstractC7134d0.C7135a(pair.first) : h.f21920b;
        long longValue = ((Long) pair.second).longValue();
        long b2 = C.m2788b(mo2605i());
        if (!z1Var2.m2566q()) {
            b2 -= z1Var2.mo2570h(obj, this.f22032k).f22266e;
        }
        if (z || longValue < b2) {
            C5817h0.m2426r(!aVar5.m361a());
            TrackGroupArray r0Var2 = z ? TrackGroupArray.f27209d : h.f21926h;
            if (z) {
                aVar = aVar5;
                nVar = this.f22023b;
            } else {
                aVar = aVar5;
                nVar = h.f21927i;
            }
            TrackSelectorResult nVar3 = nVar;
            if (z) {
                AbstractIndexedListIterator<Object> aVar6 = ImmutableList.f6743b;
                list = RegularImmutableList.f6711e;
            } else {
                list = h.f21928j;
            }
            PlaybackInfo a2 = h.m2785b(aVar, longValue, longValue, longValue, 0L, r0Var2, nVar3, list).m2786a(aVar);
            a2.f21935q = longValue;
            return a2;
        }
        if (i == 0) {
            int b3 = z1Var.mo196b(h.f21929k.f26999a);
            if (b3 == -1 || z1Var.m2571f(b3, this.f22032k).f22264c != z1Var.mo2570h(aVar5.f26999a, this.f22032k).f22264c) {
                z1Var.mo2570h(aVar5.f26999a, this.f22032k);
                if (aVar5.m361a()) {
                    j = this.f22032k.m2565a(aVar5.f27000b, aVar5.f27001c);
                } else {
                    j = this.f22032k.f22265d;
                }
                h = h.m2785b(aVar5, h.f21937s, h.f21937s, h.f21922d, j - h.f21937s, h.f21926h, h.f21927i, h.f21928j).m2786a(aVar5);
                h.f21935q = j;
            }
        } else {
            C5817h0.m2426r(!aVar5.m361a());
            long max = Math.max(0L, h.f21936r - (longValue - b2));
            long j2 = h.f21935q;
            if (h.f21929k.equals(h.f21920b)) {
                j2 = longValue + max;
            }
            h = h.m2785b(aVar5, longValue, longValue, longValue, max, h.f21926h, h.f21927i, h.f21928j);
            h.f21935q = j2;
        }
        return h;
    }

    /* renamed from: Y */
    public final long m2726Y(Timeline z1Var, AbstractC7134d0.C7135a aVar, long j) {
        z1Var.mo2570h(aVar.f26999a, this.f22032k);
        return j + this.f22032k.f22266e;
    }

    /* renamed from: Z */
    public void m2725Z(int i, int i2) {
        PlaybackInfo a0 = m2724a0(i, Math.min(i2, this.f22033l.size()));
        m2719f0(a0, 0, 1, false, !a0.f21920b.f26999a.equals(this.f22020C.f21920b.f26999a), 4, m2732S(a0), -1);
    }

    @Override // tencent.p679v4.ExoPlayer
    /* renamed from: a */
    public TrackSelector mo2620a() {
        return this.f22026e;
    }

    /* renamed from: a0 */
    public final PlaybackInfo m2724a0(int i, int i2) {
        int i3;
        PlaybackInfo l1Var;
        Pair<Object, Long> pair;
        Pair<Object, Long> pair2;
        C5817h0.m2460f(i >= 0 && i2 >= i && i2 <= this.f22033l.size());
        int O = mo2632O();
        Timeline z1Var = this.f22020C.f21919a;
        int size = this.f22033l.size();
        this.f22042u++;
        m2723b0(i, i2);
        PlaylistTimeline q1Var = new PlaylistTimeline(this.f22033l, this.f22047z);
        PlaybackInfo l1Var2 = this.f22020C;
        long i4 = mo2605i();
        if (z1Var.m2566q() || q1Var.m2566q()) {
            i3 = O;
            l1Var = l1Var2;
            boolean z = !z1Var.m2566q() && q1Var.m2566q();
            int T = z ? -1 : m2731T();
            if (z) {
                i4 = -9223372036854775807L;
            }
            pair = m2730U(q1Var, T, i4);
        } else {
            i3 = O;
            pair = z1Var.m2569j(this.f21862a, this.f22032k, mo2632O(), C.m2788b(i4));
            int i5 = C6958m0.f26345a;
            Object obj = pair.first;
            if (q1Var.mo196b(obj) != -1) {
                l1Var = l1Var2;
            } else {
                Object K = C5768v0.m2702K(this.f21862a, this.f22032k, this.f22040s, this.f22041t, obj, z1Var, q1Var);
                if (K != null) {
                    q1Var.mo2570h(K, this.f22032k);
                    int i6 = this.f22032k.f22264c;
                    pair2 = m2730U(q1Var, i6, q1Var.m2567n(i6, this.f21862a).m2560a());
                } else {
                    pair2 = m2730U(q1Var, -1, -9223372036854775807L);
                }
                pair = pair2;
                l1Var = l1Var2;
            }
        }
        PlaybackInfo X = m2727X(l1Var, q1Var, pair);
        int i7 = X.f21923e;
        if (i7 != 1 && i7 != 4 && i < i2 && i2 == size && i3 >= X.f21919a.mo191p()) {
            X = X.m2780g(4);
        }
        C5768v0 v0Var = this.f22029h;
        ShuffleOrder n0Var = this.f22047z;
        SystemHandlerWrapper j0Var = (SystemHandlerWrapper) v0Var.f22076g;
        Objects.requireNonNull(j0Var);
        SystemHandlerWrapper.C6956b d = SystemHandlerWrapper.m670d();
        d.f26330a = j0Var.f26329a.obtainMessage(20, i, i2, n0Var);
        d.m667b();
        return X;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: b */
    public PlaybackParameters mo2618b() {
        return this.f22020C.f21932n;
    }

    /* renamed from: b0 */
    public final void m2723b0(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f22033l.remove(i3);
        }
        this.f22047z = this.f22047z.mo263a(i, i2);
    }

    /* renamed from: c0 */
    public void m2722c0(boolean z, int i, int i2) {
        PlaybackInfo l1Var = this.f22020C;
        if (l1Var.f21930l != z || l1Var.f21931m != i) {
            this.f22042u++;
            PlaybackInfo d = l1Var.m2783d(z, i);
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m672b(1, z ? 1 : 0, i)).m667b();
            m2719f0(d, 0, i2, false, false, 5, -9223372036854775807L, -1);
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: d */
    public void mo2615d(PlaybackParameters m1Var) {
        if (m1Var == null) {
            m1Var = PlaybackParameters.f21942d;
        }
        if (!this.f22020C.f21932n.equals(m1Var)) {
            PlaybackInfo f = this.f22020C.m2781f(m1Var);
            this.f22042u++;
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m671c(4, m1Var)).m667b();
            m2719f0(f, 0, 1, false, false, 5, -9223372036854775807L, -1);
        }
    }

    /* renamed from: d0 */
    public void m2721d0(boolean z, ExoPlaybackException r0Var) {
        PlaybackInfo l1Var;
        if (z) {
            l1Var = m2724a0(0, this.f22033l.size()).m2782e(null);
        } else {
            PlaybackInfo l1Var2 = this.f22020C;
            l1Var = l1Var2.m2786a(l1Var2.f21920b);
            l1Var.f21935q = l1Var.f21937s;
            l1Var.f21936r = 0L;
        }
        PlaybackInfo g = l1Var.m2780g(1);
        if (r0Var != null) {
            g = g.m2782e(r0Var);
        }
        PlaybackInfo l1Var3 = g;
        this.f22042u++;
        ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m673a(6)).m667b();
        m2719f0(l1Var3, 0, 1, false, l1Var3.f21919a.m2566q() && !this.f22020C.f21919a.m2566q(), 4, m2732S(l1Var3), -1);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: e */
    public void mo2613e() {
        PlaybackInfo l1Var = this.f22020C;
        if (l1Var.f21923e == 1) {
            PlaybackInfo e = l1Var.m2782e(null);
            PlaybackInfo g = e.m2780g(e.f21919a.m2566q() ? 4 : 2);
            this.f22042u++;
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m673a(0)).m667b();
            m2719f0(g, 1, 1, false, false, 5, -9223372036854775807L, -1);
        }
    }

    /* renamed from: e0 */
    public final void m2720e0() {
        Player.C5749b bVar = this.f22018A;
        Player.C5749b bVar2 = this.f22024c;
        Player.C5749b.C5750a aVar = new Player.C5749b.C5750a();
        aVar.m2762a(bVar2);
        aVar.m2761b(3, !mo2607h());
        boolean z = false;
        aVar.m2761b(4, mo2764v() && !mo2607h());
        aVar.m2761b(5, (mo2766B() != -1) && !mo2607h());
        if ((mo2765m() != -1) && !mo2607h()) {
            z = true;
        }
        aVar.m2761b(6, z);
        aVar.m2761b(7, true ^ mo2607h());
        Player.C5749b c = aVar.m2760c();
        this.f22018A = c;
        if (!c.equals(bVar)) {
            this.f22030i.m590b(14, new ListenerSet.AbstractC6964a() { // from class: tencent.v4.k
                @Override // tencent.p774y6.ListenerSet.AbstractC6964a
                /* renamed from: a */
                public final void mo588a(Object obj) {
                    ((Player.AbstractC5751c) obj).onAvailableCommandsChanged(ExoPlayerImpl.this.f22018A);
                }
            });
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: f */
    public ExoPlaybackException mo2611f() {
        return this.f22020C.f21924f;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024d  */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2719f0(final tencent.p679v4.PlaybackInfo r37, final int r38, final int r39, boolean r40, boolean r41, final int r42, long r43, int r45) {
        /*
            Method dump skipped, instructions count: 940
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.ExoPlayerImpl.m2719f0(tencent.v4.l1, int, int, boolean, boolean, int, long, int):void");
    }

    @Override // tencent.p679v4.Player
    /* renamed from: g */
    public void mo2609g(boolean z) {
        m2722c0(z, 0, 1);
    }

    @Override // tencent.p679v4.Player
    public long getCurrentPosition() {
        return C.m2787c(m2732S(this.f22020C));
    }

    @Override // tencent.p679v4.Player
    public long getDuration() {
        if (mo2607h()) {
            PlaybackInfo l1Var = this.f22020C;
            AbstractC7134d0.C7135a aVar = l1Var.f21920b;
            l1Var.f21919a.mo2570h(aVar.f26999a, this.f22032k);
            return C.m2787c(this.f22032k.m2565a(aVar.f27000b, aVar.f27001c));
        }
        Timeline J = mo2637J();
        if (J.m2566q()) {
            return -9223372036854775807L;
        }
        return J.m2567n(mo2632O(), this.f21862a).m2559b();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: h */
    public boolean mo2607h() {
        return this.f22020C.f21920b.m361a();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: i */
    public long mo2605i() {
        if (!mo2607h()) {
            return getCurrentPosition();
        }
        PlaybackInfo l1Var = this.f22020C;
        l1Var.f21919a.mo2570h(l1Var.f21920b.f26999a, this.f22032k);
        PlaybackInfo l1Var2 = this.f22020C;
        if (l1Var2.f21921c == -9223372036854775807L) {
            return l1Var2.f21919a.m2567n(mo2632O(), this.f21862a).m2560a();
        }
        return C.m2787c(this.f22032k.f22266e) + C.m2787c(this.f22020C.f21921c);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: j */
    public void mo2603j(Player.AbstractC5753e eVar) {
        mo2644C(eVar);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: k */
    public long mo2602k() {
        return C.m2787c(this.f22020C.f21936r);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: l */
    public void mo2601l(int i, long j) {
        Timeline z1Var = this.f22020C.f21919a;
        if (i < 0 || (!z1Var.m2566q() && i >= z1Var.mo191p())) {
            throw new IllegalSeekPositionException(z1Var, i, j);
        }
        int i2 = 1;
        this.f22042u++;
        if (mo2607h()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C5768v0.C5772d dVar = new C5768v0.C5772d(this.f22020C);
            dVar.m2648a(1);
            ExoPlayerImpl t0Var = ((C5755p) this.f22028g).f21985a;
            ((SystemHandlerWrapper) t0Var.f22027f).f26329a.post(new RunnableC5766u(t0Var, dVar));
            return;
        }
        if (this.f22020C.f21923e != 1) {
            i2 = 2;
        }
        int O = mo2632O();
        PlaybackInfo X = m2727X(this.f22020C.m2780g(i2), z1Var, m2730U(z1Var, i, j));
        ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m671c(3, new C5768v0.C5775g(z1Var, i, C.m2788b(j)))).m667b();
        m2719f0(X, 0, 1, true, true, 1, m2732S(X), O);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: n */
    public Player.C5749b mo2600n() {
        return this.f22018A;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: o */
    public long mo2599o() {
        if (!mo2607h()) {
            return mo2633N();
        }
        PlaybackInfo l1Var = this.f22020C;
        if (l1Var.f21929k.equals(l1Var.f21920b)) {
            return C.m2787c(this.f22020C.f21935q);
        }
        return getDuration();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: p */
    public boolean mo2598p() {
        return this.f22020C.f21930l;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: q */
    public void mo2597q(final boolean z) {
        if (this.f22041t != z) {
            this.f22041t = z;
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22029h.f22076g).m672b(12, z ? 1 : 0, 0)).m667b();
            this.f22030i.m590b(10, new ListenerSet.AbstractC6964a() { // from class: tencent.v4.i
                @Override // tencent.p774y6.ListenerSet.AbstractC6964a
                /* renamed from: a */
                public final void mo588a(Object obj) {
                    ((Player.AbstractC5751c) obj).onShuffleModeEnabledChanged(z);
                }
            });
            m2720e0();
            this.f22030i.m591a();
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: r */
    public int mo2596r() {
        return this.f22020C.f21923e;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: s */
    public List<Metadata> mo2595s() {
        return this.f22020C.f21928j;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: t */
    public int mo2594t() {
        if (this.f22020C.f21919a.m2566q()) {
            return 0;
        }
        PlaybackInfo l1Var = this.f22020C;
        return l1Var.f21919a.mo196b(l1Var.f21920b.f26999a);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: u */
    public List mo2593u() {
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        return RegularImmutableList.f6711e;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: w */
    public void mo2592w(TextureView textureView) {
    }

    @Override // tencent.p679v4.Player
    /* renamed from: x */
    public void mo2591x(Player.AbstractC5753e eVar) {
        mo2634M(eVar);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: y */
    public int mo2590y() {
        if (mo2607h()) {
            return this.f22020C.f21920b.f27000b;
        }
        return -1;
    }
}
