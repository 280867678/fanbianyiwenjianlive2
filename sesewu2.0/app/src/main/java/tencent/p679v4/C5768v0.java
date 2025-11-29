package tencent.p679v4;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableCollection;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p340k6.TextRenderer;
import tencent.p525q5.Metadata;
import tencent.p650u6.ExoTrackSelection;
import tencent.p650u6.TrackSelector;
import tencent.p650u6.TrackSelectorResult;
import tencent.p679v4.DefaultMediaClock;
import tencent.p679v4.MediaItem;
import tencent.p679v4.MediaSourceList;
import tencent.p679v4.PlayerMessage;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p710w4.AnalyticsCollector;
import tencent.p712w6.BandwidthMeter;
import tencent.p712w6.DefaultAllocator;
import tencent.p712w6.TransferListener;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.C6958m0;
import tencent.p774y6.HandlerWrapper;
import tencent.p774y6.MediaClock;
import tencent.p774y6.StandaloneMediaClock;
import tencent.p774y6.SystemHandlerWrapper;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MediaPeriod;
import tencent.p804z5.ShuffleOrder;
import tencent.p804z5.TrackGroupArray;

/* compiled from: ExoPlayerImplInternal.java */
/* renamed from: tencent.v4.v0 */
/* loaded from: classes.dex */
public final class C5768v0 implements Handler.Callback, MediaPeriod.AbstractC7131a, TrackSelector.AbstractC5581a, MediaSourceList.AbstractC5741d, DefaultMediaClock.AbstractC5756a, PlayerMessage.AbstractC5757a {

    /* renamed from: A */
    public boolean f22056A;

    /* renamed from: B */
    public boolean f22057B;

    /* renamed from: C */
    public boolean f22058C;

    /* renamed from: D */
    public int f22059D;

    /* renamed from: O */
    public boolean f22060O;

    /* renamed from: P */
    public boolean f22061P;

    /* renamed from: Q */
    public boolean f22062Q;

    /* renamed from: R */
    public boolean f22063R;

    /* renamed from: S */
    public int f22064S;

    /* renamed from: T */
    public C5775g f22065T;

    /* renamed from: U */
    public long f22066U;

    /* renamed from: V */
    public int f22067V;

    /* renamed from: W */
    public boolean f22068W;

    /* renamed from: X */
    public ExoPlaybackException f22069X;

    /* renamed from: a */
    public final Renderer[] f22070a;

    /* renamed from: b */
    public final RendererCapabilities[] f22071b;

    /* renamed from: c */
    public final TrackSelector f22072c;

    /* renamed from: d */
    public final TrackSelectorResult f22073d;

    /* renamed from: e */
    public final LoadControl f22074e;

    /* renamed from: f */
    public final BandwidthMeter f22075f;

    /* renamed from: g */
    public final HandlerWrapper f22076g;

    /* renamed from: h */
    public final HandlerThread f22077h;

    /* renamed from: i */
    public final Looper f22078i;

    /* renamed from: j */
    public final Timeline.C5791c f22079j;

    /* renamed from: k */
    public final Timeline.C5790b f22080k;

    /* renamed from: l */
    public final long f22081l;

    /* renamed from: m */
    public final boolean f22082m = false;

    /* renamed from: n */
    public final DefaultMediaClock f22083n;

    /* renamed from: o */
    public final ArrayList<C5771c> f22084o;

    /* renamed from: p */
    public final AbstractC6953h f22085p;

    /* renamed from: q */
    public final AbstractC5773e f22086q;

    /* renamed from: r */
    public final MediaPeriodQueue f22087r;

    /* renamed from: s */
    public final MediaSourceList f22088s;

    /* renamed from: t */
    public final LivePlaybackSpeedControl f22089t;

    /* renamed from: u */
    public final long f22090u;

    /* renamed from: v */
    public SeekParameters f22091v;

    /* renamed from: w */
    public PlaybackInfo f22092w;

    /* renamed from: x */
    public C5772d f22093x;

    /* renamed from: y */
    public boolean f22094y;

    /* renamed from: z */
    public boolean f22095z;

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$a */
    /* loaded from: classes.dex */
    public static final class C5769a {

        /* renamed from: a */
        public final List<MediaSourceList.C5740c> f22096a;

        /* renamed from: b */
        public final ShuffleOrder f22097b;

        /* renamed from: c */
        public final int f22098c;

        /* renamed from: d */
        public final long f22099d;

        public C5769a(List list, ShuffleOrder n0Var, int i, long j, ExoPlayerImplInternal u0Var) {
            this.f22096a = list;
            this.f22097b = n0Var;
            this.f22098c = i;
            this.f22099d = j;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$b */
    /* loaded from: classes.dex */
    public static class C5770b {
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$c */
    /* loaded from: classes.dex */
    public static final class C5771c implements Comparable<C5771c> {

        /* renamed from: a */
        public final PlayerMessage f22100a;

        /* renamed from: b */
        public int f22101b;

        /* renamed from: c */
        public long f22102c;

        /* renamed from: d */
        public Object f22103d;

        /* renamed from: a */
        public void m2649a(int i, long j, Object obj) {
            this.f22101b = i;
            this.f22102c = j;
            this.f22103d = obj;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0015, code lost:
            if (r0 != null) goto L13;
         */
        @Override // java.lang.Comparable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int compareTo(tencent.p679v4.C5768v0.C5771c r9) {
            /*
                r8 = this;
                tencent.v4.v0$c r9 = (tencent.p679v4.C5768v0.C5771c) r9
                java.lang.Object r0 = r8.f22103d
                r1 = 1
                r2 = 0
                if (r0 != 0) goto La
                r3 = r1
                goto Lb
            La:
                r3 = r2
            Lb:
                java.lang.Object r4 = r9.f22103d
                if (r4 != 0) goto L11
                r4 = r1
                goto L12
            L11:
                r4 = r2
            L12:
                r5 = -1
                if (r3 == r4) goto L1a
                if (r0 == 0) goto L18
            L17:
                r1 = r5
            L18:
                r2 = r1
                goto L35
            L1a:
                if (r0 != 0) goto L1d
                goto L35
            L1d:
                int r0 = r8.f22101b
                int r3 = r9.f22101b
                int r0 = r0 - r3
                if (r0 == 0) goto L26
                r2 = r0
                goto L35
            L26:
                long r3 = r8.f22102c
                long r6 = r9.f22102c
                int r9 = tencent.p774y6.C6958m0.f26345a
                int r9 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r9 >= 0) goto L31
                goto L17
            L31:
                if (r9 != 0) goto L18
                r1 = r2
                goto L18
            L35:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.C5771c.compareTo(java.lang.Object):int");
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$d */
    /* loaded from: classes.dex */
    public static final class C5772d {

        /* renamed from: a */
        public boolean f22104a;

        /* renamed from: b */
        public PlaybackInfo f22105b;

        /* renamed from: c */
        public int f22106c;

        /* renamed from: d */
        public boolean f22107d;

        /* renamed from: e */
        public int f22108e;

        /* renamed from: f */
        public boolean f22109f;

        /* renamed from: g */
        public int f22110g;

        public C5772d(PlaybackInfo l1Var) {
            this.f22105b = l1Var;
        }

        /* renamed from: a */
        public void m2648a(int i) {
            this.f22104a |= i > 0;
            this.f22106c += i;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$e */
    /* loaded from: classes.dex */
    public interface AbstractC5773e {
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$f */
    /* loaded from: classes.dex */
    public static final class C5774f {

        /* renamed from: a */
        public final AbstractC7134d0.C7135a f22111a;

        /* renamed from: b */
        public final long f22112b;

        /* renamed from: c */
        public final long f22113c;

        /* renamed from: d */
        public final boolean f22114d;

        /* renamed from: e */
        public final boolean f22115e;

        /* renamed from: f */
        public final boolean f22116f;

        public C5774f(AbstractC7134d0.C7135a aVar, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f22111a = aVar;
            this.f22112b = j;
            this.f22113c = j2;
            this.f22114d = z;
            this.f22115e = z2;
            this.f22116f = z3;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* renamed from: tencent.v4.v0$g */
    /* loaded from: classes.dex */
    public static final class C5775g {

        /* renamed from: a */
        public final Timeline f22117a;

        /* renamed from: b */
        public final int f22118b;

        /* renamed from: c */
        public final long f22119c;

        public C5775g(Timeline z1Var, int i, long j) {
            this.f22117a = z1Var;
            this.f22118b = i;
            this.f22119c = j;
        }
    }

    public C5768v0(Renderer[] s1VarArr, TrackSelector mVar, TrackSelectorResult nVar, LoadControl c1Var, BandwidthMeter eVar, int i, boolean z, AnalyticsCollector f1Var, SeekParameters w1Var, LivePlaybackSpeedControl b1Var, long j, boolean z2, Looper looper, AbstractC6953h hVar, AbstractC5773e eVar2) {
        this.f22086q = eVar2;
        this.f22070a = s1VarArr;
        this.f22072c = mVar;
        this.f22073d = nVar;
        this.f22074e = c1Var;
        this.f22075f = eVar;
        this.f22059D = i;
        this.f22060O = z;
        this.f22091v = w1Var;
        this.f22089t = b1Var;
        this.f22090u = j;
        this.f22095z = z2;
        this.f22085p = hVar;
        DefaultLoadControl o0Var = (DefaultLoadControl) c1Var;
        this.f22081l = o0Var.f21971g;
        Objects.requireNonNull(o0Var);
        PlaybackInfo i2 = PlaybackInfo.m2778i(nVar);
        this.f22092w = i2;
        this.f22093x = new C5772d(i2);
        this.f22071b = new RendererCapabilities[s1VarArr.length];
        for (int i3 = 0; i3 < s1VarArr.length; i3++) {
            s1VarArr[i3].mo2745h(i3);
            this.f22071b[i3] = s1VarArr[i3].mo2734v();
        }
        this.f22083n = new DefaultMediaClock(this, hVar);
        this.f22084o = new ArrayList<>();
        this.f22079j = new Timeline.C5791c();
        this.f22080k = new Timeline.C5790b();
        mVar.f21205a = this;
        mVar.f21206b = eVar;
        this.f22068W = true;
        Handler handler = new Handler(looper);
        this.f22087r = new MediaPeriodQueue(f1Var, handler);
        this.f22088s = new MediaSourceList(this, f1Var, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f22077h = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f22078i = looper2;
        this.f22076g = hVar.mo677b(looper2, this);
    }

    /* renamed from: H */
    public static boolean m2705H(C5771c cVar, Timeline z1Var, Timeline z1Var2, int i, boolean z, Timeline.C5791c cVar2, Timeline.C5790b bVar) {
        Object obj = cVar.f22103d;
        if (obj == null) {
            Objects.requireNonNull(cVar.f22100a);
            Objects.requireNonNull(cVar.f22100a);
            long b = C.m2788b(-9223372036854775807L);
            PlayerMessage p1Var = cVar.f22100a;
            Pair<Object, Long> J = m2703J(z1Var, new C5775g(p1Var.f21995d, p1Var.f21999h, b), false, i, z, cVar2, bVar);
            if (J == null) {
                return false;
            }
            cVar.m2649a(z1Var.mo196b(J.first), ((Long) J.second).longValue(), J.first);
            Objects.requireNonNull(cVar.f22100a);
            return true;
        }
        int b2 = z1Var.mo196b(obj);
        if (b2 == -1) {
            return false;
        }
        Objects.requireNonNull(cVar.f22100a);
        cVar.f22101b = b2;
        z1Var2.mo2570h(cVar.f22103d, bVar);
        if (bVar.f22267f && z1Var2.m2567n(bVar.f22264c, cVar2).f22287o == z1Var2.mo196b(cVar.f22103d)) {
            Pair<Object, Long> j = z1Var.m2569j(cVar2, bVar, z1Var.mo2570h(cVar.f22103d, bVar).f22264c, cVar.f22102c + bVar.f22266e);
            cVar.m2649a(z1Var.mo196b(j.first), ((Long) j.second).longValue(), j.first);
        }
        return true;
    }

    /* renamed from: J */
    public static Pair<Object, Long> m2703J(Timeline z1Var, C5775g gVar, boolean z, int i, boolean z2, Timeline.C5791c cVar, Timeline.C5790b bVar) {
        Pair<Object, Long> j;
        Object K;
        Timeline z1Var2 = gVar.f22117a;
        if (z1Var.m2566q()) {
            return null;
        }
        Timeline z1Var3 = z1Var2.m2566q() ? z1Var : z1Var2;
        try {
            j = z1Var3.m2569j(cVar, bVar, gVar.f22118b, gVar.f22119c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (z1Var.equals(z1Var3)) {
            return j;
        }
        if (z1Var.mo196b(j.first) != -1) {
            return (!z1Var3.mo2570h(j.first, bVar).f22267f || z1Var3.m2567n(bVar.f22264c, cVar).f22287o != z1Var3.mo196b(j.first)) ? j : z1Var.m2569j(cVar, bVar, z1Var.mo2570h(j.first, bVar).f22264c, gVar.f22119c);
        }
        if (z && (K = m2702K(cVar, bVar, i, z2, j.first, z1Var3, z1Var)) != null) {
            return z1Var.m2569j(cVar, bVar, z1Var.mo2570h(K, bVar).f22264c, -9223372036854775807L);
        }
        return null;
    }

    /* renamed from: K */
    public static Object m2702K(Timeline.C5791c cVar, Timeline.C5790b bVar, int i, boolean z, Object obj, Timeline z1Var, Timeline z1Var2) {
        int b = z1Var.mo196b(obj);
        int i2 = z1Var.mo194i();
        int i3 = b;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && i4 == -1; i5++) {
            i3 = z1Var.m2572d(i3, bVar, cVar, i, z);
            if (i3 == -1) {
                break;
            }
            i4 = z1Var2.mo196b(z1Var.mo193m(i3));
        }
        if (i4 == -1) {
            return null;
        }
        return z1Var2.mo193m(i4);
    }

    /* renamed from: f0 */
    public static boolean m2675f0(PlaybackInfo l1Var, Timeline.C5790b bVar) {
        AbstractC7134d0.C7135a aVar = l1Var.f21920b;
        Timeline z1Var = l1Var.f21919a;
        return aVar.m361a() || z1Var.m2566q() || z1Var.mo2570h(aVar.f26999a, bVar).f22267f;
    }

    /* renamed from: g */
    public static Format[] m2674g(ExoTrackSelection gVar) {
        int length = gVar != null ? gVar.length() : 0;
        Format[] y0VarArr = new Format[length];
        for (int i = 0; i < length; i++) {
            y0VarArr[i] = gVar.mo3087d(i);
        }
        return y0VarArr;
    }

    /* renamed from: v */
    public static boolean m2654v(Renderer s1Var) {
        return s1Var.getState() != 0;
    }

    /* renamed from: A */
    public final void m2712A() {
        this.f22093x.m2648a(1);
        m2708E(false, false, false, true);
        ((DefaultLoadControl) this.f22074e).m2767b(false);
        m2681c0(this.f22092w.f21919a.m2566q() ? 4 : 2);
        MediaSourceList j1Var = this.f22088s;
        TransferListener a = this.f22075f.mo1875a();
        C5817h0.m2426r(!j1Var.f21898j);
        j1Var.f21899k = a;
        for (int i = 0; i < j1Var.f21889a.size(); i++) {
            MediaSourceList.C5740c cVar = j1Var.f21889a.get(i);
            j1Var.m2793g(cVar);
            j1Var.f21896h.add(cVar);
        }
        j1Var.f21898j = true;
        ((SystemHandlerWrapper) this.f22076g).m669e(2);
    }

    /* renamed from: B */
    public final void m2711B() {
        m2708E(true, false, true, false);
        ((DefaultLoadControl) this.f22074e).m2767b(true);
        m2681c0(1);
        this.f22077h.quit();
        synchronized (this) {
            this.f22094y = true;
            notifyAll();
        }
    }

    /* renamed from: C */
    public final void m2710C(int i, int i2, ShuffleOrder n0Var) {
        boolean z = true;
        this.f22093x.m2648a(1);
        MediaSourceList j1Var = this.f22088s;
        Objects.requireNonNull(j1Var);
        if (i < 0 || i > i2 || i2 > j1Var.m2795e()) {
            z = false;
        }
        C5817h0.m2460f(z);
        j1Var.f21897i = n0Var;
        j1Var.m2791i(i, i2);
        m2659q(j1Var.m2797c(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0048 A[SYNTHETIC] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2709D() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.m2709D():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2708E(boolean r30, boolean r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.m2708E(boolean, boolean, boolean, boolean):void");
    }

    /* renamed from: F */
    public final void m2707F() {
        MediaPeriodHolder f1Var = this.f22087r.f21870h;
        this.f22056A = f1Var != null && f1Var.f21833f.f21859g && this.f22095z;
    }

    /* renamed from: G */
    public final void m2706G(long j) {
        Renderer[] s1VarArr;
        ExoTrackSelection[] gVarArr;
        MediaPeriodHolder f1Var = this.f22087r.f21870h;
        if (f1Var != null) {
            j += f1Var.f21842o;
        }
        this.f22066U = j;
        this.f22083n.f21986a.m683a(j);
        for (Renderer s1Var : this.f22070a) {
            if (m2654v(s1Var)) {
                s1Var.mo2736s(this.f22066U);
            }
        }
        for (MediaPeriodHolder f1Var2 = this.f22087r.f21870h; f1Var2 != null; f1Var2 = f1Var2.f21839l) {
            for (ExoTrackSelection gVar : f1Var2.f21841n.f21209c) {
                if (gVar != null) {
                    gVar.m3096r();
                }
            }
        }
    }

    /* renamed from: I */
    public final void m2704I(Timeline z1Var, Timeline z1Var2) {
        if (!z1Var.m2566q() || !z1Var2.m2566q()) {
            int size = this.f22084o.size();
            while (true) {
                size--;
                if (size < 0) {
                    Collections.sort(this.f22084o);
                    return;
                } else if (!m2705H(this.f22084o.get(size), z1Var, z1Var2, this.f22059D, this.f22060O, this.f22079j, this.f22080k)) {
                    this.f22084o.get(size).f22100a.m2755c(false);
                    this.f22084o.remove(size);
                }
            }
        }
    }

    /* renamed from: L */
    public final void m2701L(long j, long j2) {
        ((SystemHandlerWrapper) this.f22076g).f26329a.removeMessages(2);
        ((SystemHandlerWrapper) this.f22076g).f26329a.sendEmptyMessageAtTime(2, j + j2);
    }

    /* renamed from: M */
    public final void m2700M(boolean z) {
        AbstractC7134d0.C7135a aVar = this.f22087r.f21870h.f21833f.f21853a;
        long P = m2697P(aVar, this.f22092w.f21937s, true, false);
        if (P != this.f22092w.f21937s) {
            PlaybackInfo l1Var = this.f22092w;
            this.f22092w = m2656t(aVar, P, l1Var.f21921c, l1Var.f21922d, z, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:22:0x00a2, B:24:0x00ac, B:27:0x00b2, B:29:0x00b8, B:30:0x00bb, B:32:0x00c1, B:34:0x00cb, B:36:0x00d1, B:40:0x00d9, B:42:0x00e3, B:44:0x00f3, B:48:0x00fd, B:52:0x010f, B:56:0x0118), top: B:73:0x00a2 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00af  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2699N(tencent.p679v4.C5768v0.C5775g r19) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.m2699N(tencent.v4.v0$g):void");
    }

    /* renamed from: O */
    public final long m2698O(AbstractC7134d0.C7135a aVar, long j, boolean z) {
        MediaPeriodQueue h1Var = this.f22087r;
        return m2697P(aVar, j, h1Var.f21870h != h1Var.f21871i, z);
    }

    /* renamed from: P */
    public final long m2697P(AbstractC7134d0.C7135a aVar, long j, boolean z, boolean z2) {
        MediaPeriodQueue h1Var;
        m2670i0();
        this.f22057B = false;
        if (z2 || this.f22092w.f21923e == 3) {
            m2681c0(2);
        }
        MediaPeriodHolder f1Var = this.f22087r.f21870h;
        MediaPeriodHolder f1Var2 = f1Var;
        while (f1Var2 != null && !aVar.equals(f1Var2.f21833f.f21853a)) {
            f1Var2 = f1Var2.f21839l;
        }
        if (z || f1Var != f1Var2 || (f1Var2 != null && f1Var2.f21842o + j < 0)) {
            for (Renderer s1Var : this.f22070a) {
                m2682c(s1Var);
            }
            if (f1Var2 != null) {
                while (true) {
                    h1Var = this.f22087r;
                    if (h1Var.f21870h == f1Var2) {
                        break;
                    }
                    h1Var.m2821a();
                }
                h1Var.m2809m(f1Var2);
                f1Var2.f21842o = 0L;
                m2678e();
            }
        }
        if (f1Var2 != null) {
            this.f22087r.m2809m(f1Var2);
            if (!f1Var2.f21831d) {
                f1Var2.f21833f = f1Var2.f21833f.m2823b(j);
            } else {
                long j2 = f1Var2.f21833f.f21857e;
                if (j2 != -9223372036854775807L && j >= j2) {
                    j = Math.max(0L, j2 - 1);
                }
                if (f1Var2.f21832e) {
                    long u = f1Var2.f21828a.mo205u(j);
                    f1Var2.f21828a.mo206t(u - this.f22081l, this.f22082m);
                    j = u;
                }
            }
            m2706G(j);
            m2652x();
        } else {
            this.f22087r.m2820b();
            m2706G(j);
        }
        m2660p(false);
        ((SystemHandlerWrapper) this.f22076g).m669e(2);
        return j;
    }

    /* renamed from: Q */
    public final void m2696Q(PlayerMessage p1Var) {
        if (p1Var.f21998g == this.f22078i) {
            m2684b(p1Var);
            int i = this.f22092w.f21923e;
            if (i == 3 || i == 2) {
                ((SystemHandlerWrapper) this.f22076g).m669e(2);
                return;
            }
            return;
        }
        ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22076g).m671c(15, p1Var)).m667b();
    }

    /* renamed from: R */
    public final void m2695R(final PlayerMessage p1Var) {
        Looper looper = p1Var.f21998g;
        if (!looper.getThread().isAlive()) {
            Log.w("TAG", "Trying to send message on a dead thread.");
            p1Var.m2755c(false);
            return;
        }
        HandlerWrapper b = this.f22085p.mo677b(looper, null);
        ((SystemHandlerWrapper) b).f26329a.post(new Runnable() { // from class: tencent.v4.y
            @Override // java.lang.Runnable
            public final void run() {
                C5768v0 v0Var = C5768v0.this;
                PlayerMessage p1Var2 = p1Var;
                Objects.requireNonNull(v0Var);
                try {
                    v0Var.m2684b(p1Var2);
                } catch (ExoPlaybackException e) {
                    tencent.p774y6.Log.m585b("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
                    throw new RuntimeException(e);
                }
            }
        });
    }

    /* renamed from: S */
    public final void m2694S(Renderer s1Var, long j) {
        s1Var.mo2739p();
        if (s1Var instanceof TextRenderer) {
            TextRenderer lVar = (TextRenderer) s1Var;
            C5817h0.m2426r(lVar.f21886j);
            lVar.f12617z = j;
        }
    }

    /* renamed from: T */
    public final void m2693T(boolean z, AtomicBoolean atomicBoolean) {
        Renderer[] s1VarArr;
        if (this.f22061P != z) {
            this.f22061P = z;
            if (!z) {
                for (Renderer s1Var : this.f22070a) {
                    if (!m2654v(s1Var)) {
                        s1Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* renamed from: U */
    public final void m2692U(C5769a aVar) {
        this.f22093x.m2648a(1);
        if (aVar.f22098c != -1) {
            this.f22065T = new C5775g(new PlaylistTimeline(aVar.f22096a, aVar.f22097b), aVar.f22098c, aVar.f22099d);
        }
        MediaSourceList j1Var = this.f22088s;
        List<MediaSourceList.C5740c> list = aVar.f22096a;
        ShuffleOrder n0Var = aVar.f22097b;
        j1Var.m2791i(0, j1Var.f21889a.size());
        m2659q(j1Var.m2799a(j1Var.f21889a.size(), list, n0Var), false);
    }

    /* renamed from: V */
    public final void m2691V(boolean z) {
        if (z != this.f22063R) {
            this.f22063R = z;
            PlaybackInfo l1Var = this.f22092w;
            int i = l1Var.f21923e;
            if (z || i == 4 || i == 1) {
                this.f22092w = l1Var.m2784c(z);
            } else {
                ((SystemHandlerWrapper) this.f22076g).m669e(2);
            }
        }
    }

    /* renamed from: W */
    public final void m2690W(boolean z) {
        this.f22095z = z;
        m2707F();
        if (this.f22056A) {
            MediaPeriodQueue h1Var = this.f22087r;
            if (h1Var.f21871i != h1Var.f21870h) {
                m2700M(true);
                m2660p(false);
            }
        }
    }

    /* renamed from: X */
    public final void m2689X(boolean z, int i, boolean z2, int i2) {
        ExoTrackSelection[] gVarArr;
        this.f22093x.m2648a(z2 ? 1 : 0);
        C5772d dVar = this.f22093x;
        dVar.f22104a = true;
        dVar.f22109f = true;
        dVar.f22110g = i2;
        this.f22092w = this.f22092w.m2783d(z, i);
        this.f22057B = false;
        for (MediaPeriodHolder f1Var = this.f22087r.f21870h; f1Var != null; f1Var = f1Var.f21839l) {
            for (ExoTrackSelection gVar : f1Var.f21841n.f21209c) {
                if (gVar != null) {
                    gVar.m3103c(z);
                }
            }
        }
        if (!m2679d0()) {
            m2670i0();
            m2663m0();
            return;
        }
        int i3 = this.f22092w.f21923e;
        if (i3 == 3) {
            m2673g0();
            ((SystemHandlerWrapper) this.f22076g).m669e(2);
        } else if (i3 == 2) {
            ((SystemHandlerWrapper) this.f22076g).m669e(2);
        }
    }

    /* renamed from: Y */
    public final void m2688Y(PlaybackParameters m1Var) {
        this.f22083n.mo579d(m1Var);
        PlaybackParameters b = this.f22083n.mo580b();
        m2657s(b, b.f21943a, true, true);
    }

    /* renamed from: Z */
    public final void m2687Z(int i) {
        this.f22059D = i;
        MediaPeriodQueue h1Var = this.f22087r;
        Timeline z1Var = this.f22092w.f21919a;
        h1Var.f21868f = i;
        if (!h1Var.m2806p(z1Var)) {
            m2700M(true);
        }
        m2660p(false);
    }

    /* renamed from: a */
    public final void m2686a(C5769a aVar, int i) {
        this.f22093x.m2648a(1);
        MediaSourceList j1Var = this.f22088s;
        if (i == -1) {
            i = j1Var.m2795e();
        }
        m2659q(j1Var.m2799a(i, aVar.f22096a, aVar.f22097b), false);
    }

    /* renamed from: a0 */
    public final void m2685a0(boolean z) {
        this.f22060O = z;
        MediaPeriodQueue h1Var = this.f22087r;
        Timeline z1Var = this.f22092w.f21919a;
        h1Var.f21869g = z;
        if (!h1Var.m2806p(z1Var)) {
            m2700M(true);
        }
        m2660p(false);
    }

    /* renamed from: b */
    public final void m2684b(PlayerMessage p1Var) {
        p1Var.m2756b();
        try {
            p1Var.f21992a.mo135m(p1Var.f21996e, p1Var.f21997f);
        } finally {
            p1Var.m2755c(true);
        }
    }

    /* renamed from: b0 */
    public final void m2683b0(ShuffleOrder n0Var) {
        this.f22093x.m2648a(1);
        MediaSourceList j1Var = this.f22088s;
        int e = j1Var.m2795e();
        if (n0Var.mo262b() != e) {
            n0Var = n0Var.mo256h().mo260d(0, e);
        }
        j1Var.f21897i = n0Var;
        m2659q(j1Var.m2797c(), false);
    }

    /* renamed from: c */
    public final void m2682c(Renderer s1Var) {
        if (s1Var.getState() != 0) {
            DefaultMediaClock p0Var = this.f22083n;
            if (s1Var == p0Var.f21988c) {
                p0Var.f21989d = null;
                p0Var.f21988c = null;
                p0Var.f21990e = true;
            }
            if (s1Var.getState() == 2) {
                s1Var.stop();
            }
            s1Var.mo2746e();
            this.f22064S--;
        }
    }

    /* renamed from: c0 */
    public final void m2681c0(int i) {
        PlaybackInfo l1Var = this.f22092w;
        if (l1Var.f21923e != i) {
            this.f22092w = l1Var.m2780g(i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:292:0x04ab, code lost:
        if (r9 == false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
        if (r9 != (-9223372036854775807L)) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0297 A[EDGE_INSN: B:393:0x0297->B:154:0x0297 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x031f A[EDGE_INSN: B:399:0x031f->B:176:0x031f ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2680d() {
        /*
            Method dump skipped, instructions count: 1571
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.m2680d():void");
    }

    /* renamed from: d0 */
    public final boolean m2679d0() {
        PlaybackInfo l1Var = this.f22092w;
        return l1Var.f21930l && l1Var.f21931m == 0;
    }

    /* renamed from: e */
    public final void m2678e() {
        m2676f(new boolean[this.f22070a.length]);
    }

    /* renamed from: e0 */
    public final boolean m2677e0(Timeline z1Var, AbstractC7134d0.C7135a aVar) {
        if (aVar.m361a() || z1Var.m2566q()) {
            return false;
        }
        z1Var.m2567n(z1Var.mo2570h(aVar.f26999a, this.f22080k).f22264c, this.f22079j);
        if (!this.f22079j.m2558c()) {
            return false;
        }
        Timeline.C5791c cVar = this.f22079j;
        return cVar.f22281i && cVar.f22278f != -9223372036854775807L;
    }

    /* renamed from: f */
    public final void m2676f(boolean[] zArr) {
        MediaClock wVar;
        MediaPeriodHolder f1Var = this.f22087r.f21871i;
        TrackSelectorResult nVar = f1Var.f21841n;
        for (int i = 0; i < this.f22070a.length; i++) {
            if (!nVar.m3078b(i)) {
                this.f22070a[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f22070a.length; i2++) {
            if (nVar.m3078b(i2)) {
                boolean z = zArr[i2];
                Renderer s1Var = this.f22070a[i2];
                if (!m2654v(s1Var)) {
                    MediaPeriodQueue h1Var = this.f22087r;
                    MediaPeriodHolder f1Var2 = h1Var.f21871i;
                    boolean z2 = f1Var2 == h1Var.f21870h;
                    TrackSelectorResult nVar2 = f1Var2.f21841n;
                    RendererConfiguration u1Var = nVar2.f21208b[i2];
                    Format[] g = m2674g(nVar2.f21209c[i2]);
                    boolean z3 = m2679d0() && this.f22092w.f21923e == 3;
                    boolean z4 = !z && z3;
                    this.f22064S++;
                    s1Var.mo2743j(u1Var, g, f1Var2.f21830c[i2], this.f22066U, z4, z2, f1Var2.m2834e(), f1Var2.f21842o);
                    s1Var.mo135m(103, new ExoPlayerImplInternal(this));
                    DefaultMediaClock p0Var = this.f22083n;
                    Objects.requireNonNull(p0Var);
                    MediaClock u = s1Var.mo1455u();
                    if (!(u == null || u == (wVar = p0Var.f21989d))) {
                        if (wVar == null) {
                            p0Var.f21989d = u;
                            p0Var.f21988c = s1Var;
                            u.mo579d(p0Var.f21986a.f26321e);
                        } else {
                            throw new ExoPlaybackException(2, new IllegalStateException("Multiple renderer media clocks enabled."));
                        }
                    }
                    if (z3) {
                        s1Var.start();
                    }
                } else {
                    continue;
                }
            }
        }
        f1Var.f21834g = true;
    }

    /* renamed from: g0 */
    public final void m2673g0() {
        Renderer[] s1VarArr;
        this.f22057B = false;
        DefaultMediaClock p0Var = this.f22083n;
        p0Var.f21991f = true;
        p0Var.f21986a.m682c();
        for (Renderer s1Var : this.f22070a) {
            if (m2654v(s1Var)) {
                s1Var.start();
            }
        }
    }

    /* renamed from: h */
    public final long m2672h(Timeline z1Var, Object obj, long j) {
        z1Var.m2567n(z1Var.mo2570h(obj, this.f22080k).f22264c, this.f22079j);
        Timeline.C5791c cVar = this.f22079j;
        if (cVar.f22278f != -9223372036854775807L && cVar.m2558c()) {
            Timeline.C5791c cVar2 = this.f22079j;
            if (cVar2.f22281i) {
                return C.m2788b(C6958m0.m607v(cVar2.f22279g) - this.f22079j.f22278f) - (j + this.f22080k.f22266e);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: h0 */
    public final void m2671h0(boolean z, boolean z2) {
        m2708E(z || !this.f22061P, false, true, false);
        this.f22093x.m2648a(z2 ? 1 : 0);
        ((DefaultLoadControl) this.f22074e).m2767b(true);
        m2681c0(1);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        MediaPeriodHolder f1Var;
        try {
            switch (message.what) {
                case 0:
                    m2712A();
                    break;
                case 1:
                    m2689X(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m2680d();
                    break;
                case 3:
                    m2699N((C5775g) message.obj);
                    break;
                case 4:
                    m2688Y((PlaybackParameters) message.obj);
                    break;
                case 5:
                    this.f22091v = (SeekParameters) message.obj;
                    break;
                case 6:
                    m2671h0(false, true);
                    break;
                case 7:
                    m2711B();
                    return true;
                case 8:
                    m2658r((MediaPeriod) message.obj);
                    break;
                case 9:
                    m2661o((MediaPeriod) message.obj);
                    break;
                case 10:
                    m2709D();
                    break;
                case 11:
                    m2687Z(message.arg1);
                    break;
                case 12:
                    m2685a0(message.arg1 != 0);
                    break;
                case 13:
                    m2693T(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    PlayerMessage p1Var = (PlayerMessage) message.obj;
                    Objects.requireNonNull(p1Var);
                    m2696Q(p1Var);
                    break;
                case 15:
                    m2695R((PlayerMessage) message.obj);
                    break;
                case 16:
                    PlaybackParameters m1Var = (PlaybackParameters) message.obj;
                    m2657s(m1Var, m1Var.f21943a, true, false);
                    break;
                case 17:
                    m2692U((C5769a) message.obj);
                    break;
                case 18:
                    m2686a((C5769a) message.obj, message.arg1);
                    break;
                case 19:
                    m2650z((C5770b) message.obj);
                    break;
                case 20:
                    m2710C(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    m2683b0((ShuffleOrder) message.obj);
                    break;
                case 22:
                    m2659q(this.f22088s.m2797c(), true);
                    break;
                case 23:
                    m2690W(message.arg1 != 0);
                    break;
                case 24:
                    m2691V(message.arg1 == 1);
                    break;
                case 25:
                    m2700M(true);
                    break;
                default:
                    return false;
            }
            m2651y();
        } catch (IOException e) {
            ExoPlaybackException r0Var = new ExoPlaybackException(0, e);
            MediaPeriodHolder f1Var2 = this.f22087r.f21870h;
            if (f1Var2 != null) {
                r0Var = r0Var.m2750a(f1Var2.f21833f.f21853a);
            }
            tencent.p774y6.Log.m585b("ExoPlayerImplInternal", "Playback error", r0Var);
            m2671h0(false, false);
            this.f22092w = this.f22092w.m2782e(r0Var);
            m2651y();
        } catch (RuntimeException e2) {
            ExoPlaybackException r0Var2 = new ExoPlaybackException(2, e2);
            tencent.p774y6.Log.m585b("ExoPlayerImplInternal", "Playback error", r0Var2);
            m2671h0(true, false);
            this.f22092w = this.f22092w.m2782e(r0Var2);
            m2651y();
        } catch (ExoPlaybackException e3) {
            e = e3;
            if (e.type == 1 && (f1Var = this.f22087r.f21871i) != null) {
                e = e.m2750a(f1Var.f21833f.f21853a);
            }
            if (!e.isRecoverable || this.f22069X != null) {
                ExoPlaybackException r0Var3 = this.f22069X;
                if (r0Var3 != null) {
                    r0Var3.addSuppressed(e);
                    e = this.f22069X;
                }
                tencent.p774y6.Log.m585b("ExoPlayerImplInternal", "Playback error", e);
                m2671h0(true, false);
                this.f22092w = this.f22092w.m2782e(e);
            } else {
                tencent.p774y6.Log.m583d("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f22069X = e;
                SystemHandlerWrapper j0Var = (SystemHandlerWrapper) this.f22076g;
                HandlerWrapper.AbstractC6963a c = j0Var.m671c(25, e);
                Objects.requireNonNull(j0Var);
                SystemHandlerWrapper.C6956b bVar = (SystemHandlerWrapper.C6956b) c;
                Handler handler = j0Var.f26329a;
                Message message2 = bVar.f26330a;
                Objects.requireNonNull(message2);
                handler.sendMessageAtFrontOfQueue(message2);
                bVar.m668a();
            }
            m2651y();
        }
        return true;
    }

    @Override // tencent.p804z5.MediaPeriod.AbstractC7131a
    /* renamed from: i */
    public void mo213i(MediaPeriod b0Var) {
        ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22076g).m671c(8, b0Var)).m667b();
    }

    /* renamed from: i0 */
    public final void m2670i0() {
        Renderer[] s1VarArr;
        DefaultMediaClock p0Var = this.f22083n;
        p0Var.f21991f = false;
        StandaloneMediaClock h0Var = p0Var.f21986a;
        if (h0Var.f26318b) {
            h0Var.m683a(h0Var.mo578w());
            h0Var.f26318b = false;
        }
        for (Renderer s1Var : this.f22070a) {
            if (m2654v(s1Var) && s1Var.getState() == 2) {
                s1Var.stop();
            }
        }
    }

    @Override // tencent.p804z5.SequenceableLoader.AbstractC7160a
    /* renamed from: j */
    public void mo212j(MediaPeriod b0Var) {
        ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) this.f22076g).m671c(9, b0Var)).m667b();
    }

    /* renamed from: j0 */
    public final void m2669j0() {
        MediaPeriodHolder f1Var = this.f22087r.f21872j;
        boolean z = this.f22058C || (f1Var != null && f1Var.f21828a.mo219b());
        PlaybackInfo l1Var = this.f22092w;
        if (z != l1Var.f21925g) {
            this.f22092w = new PlaybackInfo(l1Var.f21919a, l1Var.f21920b, l1Var.f21921c, l1Var.f21922d, l1Var.f21923e, l1Var.f21924f, z, l1Var.f21926h, l1Var.f21927i, l1Var.f21928j, l1Var.f21929k, l1Var.f21930l, l1Var.f21931m, l1Var.f21932n, l1Var.f21935q, l1Var.f21936r, l1Var.f21937s, l1Var.f21933o, l1Var.f21934p);
        }
    }

    /* renamed from: k */
    public final long m2668k() {
        MediaPeriodHolder f1Var = this.f22087r.f21871i;
        if (f1Var == null) {
            return 0L;
        }
        long j = f1Var.f21842o;
        if (!f1Var.f21831d) {
            return j;
        }
        int i = 0;
        while (true) {
            Renderer[] s1VarArr = this.f22070a;
            if (i >= s1VarArr.length) {
                return j;
            }
            if (m2654v(s1VarArr[i]) && this.f22070a[i].mo2741n() == f1Var.f21830c[i]) {
                long r = this.f22070a[i].mo2737r();
                if (r == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j = Math.max(r, j);
            }
            i++;
        }
    }

    /* renamed from: k0 */
    public final void m2667k0(Timeline z1Var, AbstractC7134d0.C7135a aVar, Timeline z1Var2, AbstractC7134d0.C7135a aVar2, long j) {
        if (z1Var.m2566q() || !m2677e0(z1Var, aVar)) {
            float f = this.f22083n.mo580b().f21943a;
            PlaybackParameters m1Var = this.f22092w.f21932n;
            if (f != m1Var.f21943a) {
                this.f22083n.mo579d(m1Var);
                return;
            }
            return;
        }
        z1Var.m2567n(z1Var.mo2570h(aVar.f26999a, this.f22080k).f22264c, this.f22079j);
        LivePlaybackSpeedControl b1Var = this.f22089t;
        MediaItem.C5724f fVar = this.f22079j.f22283k;
        int i = C6958m0.f26345a;
        DefaultLivePlaybackSpeedControl n0Var = (DefaultLivePlaybackSpeedControl) b1Var;
        Objects.requireNonNull(n0Var);
        n0Var.f21952d = C.m2788b(fVar.f21766a);
        n0Var.f21955g = C.m2788b(fVar.f21767b);
        n0Var.f21956h = C.m2788b(fVar.f21768c);
        float f2 = fVar.f21769d;
        if (f2 == -3.4028235E38f) {
            f2 = 0.97f;
        }
        n0Var.f21959k = f2;
        float f3 = fVar.f21770e;
        if (f3 == -3.4028235E38f) {
            f3 = 1.03f;
        }
        n0Var.f21958j = f3;
        n0Var.m2770a();
        if (j != -9223372036854775807L) {
            DefaultLivePlaybackSpeedControl n0Var2 = (DefaultLivePlaybackSpeedControl) this.f22089t;
            n0Var2.f21953e = m2672h(z1Var, aVar.f26999a, j);
            n0Var2.m2770a();
            return;
        }
        Object obj = this.f22079j.f22273a;
        Object obj2 = null;
        if (!z1Var2.m2566q()) {
            obj2 = z1Var2.m2567n(z1Var2.mo2570h(aVar2.f26999a, this.f22080k).f22264c, this.f22079j).f22273a;
        }
        if (!C6958m0.m628a(obj2, obj)) {
            DefaultLivePlaybackSpeedControl n0Var3 = (DefaultLivePlaybackSpeedControl) this.f22089t;
            n0Var3.f21953e = -9223372036854775807L;
            n0Var3.m2770a();
        }
    }

    /* renamed from: l */
    public final Pair<AbstractC7134d0.C7135a, Long> m2666l(Timeline z1Var) {
        long j = 0;
        if (z1Var.m2566q()) {
            AbstractC7134d0.C7135a aVar = PlaybackInfo.f21918t;
            return Pair.create(PlaybackInfo.f21918t, 0L);
        }
        Pair<Object, Long> j2 = z1Var.m2569j(this.f22079j, this.f22080k, z1Var.mo230a(this.f22060O), -9223372036854775807L);
        AbstractC7134d0.C7135a n = this.f22087r.m2808n(z1Var, j2.first, 0L);
        long longValue = ((Long) j2.second).longValue();
        if (n.m361a()) {
            z1Var.mo2570h(n.f26999a, this.f22080k);
            if (n.f27001c == this.f22080k.m2562d(n.f27000b)) {
                j = this.f22080k.f22268g.f5346e;
            }
            longValue = j;
        }
        return Pair.create(n, Long.valueOf(longValue));
    }

    /* renamed from: l0 */
    public final void m2665l0(TrackGroupArray r0Var, TrackSelectorResult nVar) {
        LoadControl c1Var = this.f22074e;
        Renderer[] s1VarArr = this.f22070a;
        ExoTrackSelection[] gVarArr = nVar.f21209c;
        DefaultLoadControl o0Var = (DefaultLoadControl) c1Var;
        int i = o0Var.f21970f;
        if (i == -1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = 13107200;
                if (i2 >= s1VarArr.length) {
                    i = Math.max(13107200, i3);
                    break;
                }
                if (gVarArr[i2] != null) {
                    int trackType = s1VarArr[i2].getTrackType();
                    if (trackType == 0) {
                        i4 = 144310272;
                    } else if (trackType != 1) {
                        if (trackType != 2) {
                            i4 = 131072;
                            if (trackType != 3 && trackType != 5 && trackType != 6) {
                                if (trackType == 7) {
                                    i4 = 0;
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            }
                        } else {
                            i4 = 131072000;
                        }
                    }
                    i3 += i4;
                }
                i2++;
            }
        }
        o0Var.f21972h = i;
        o0Var.f21965a.m1877b(i);
    }

    /* renamed from: m */
    public final long m2664m() {
        return m2662n(this.f22092w.f21935q);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01da A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0198 A[LOOP:1: B:76:0x017c->B:86:0x0198, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x013e -> B:62:0x0145). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x017b -> B:76:0x017c). Please submit an issue!!! */
    /* renamed from: m0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2663m0() {
        /*
            Method dump skipped, instructions count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.m2663m0():void");
    }

    /* renamed from: n */
    public final long m2662n(long j) {
        MediaPeriodHolder f1Var = this.f22087r.f21872j;
        if (f1Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.f22066U - f1Var.f21842o));
    }

    /* renamed from: o */
    public final void m2661o(MediaPeriod b0Var) {
        MediaPeriodQueue h1Var = this.f22087r;
        MediaPeriodHolder f1Var = h1Var.f21872j;
        if (f1Var != null && f1Var.f21828a == b0Var) {
            h1Var.m2810l(this.f22066U);
            m2652x();
        }
    }

    /* renamed from: p */
    public final void m2660p(boolean z) {
        long j;
        MediaPeriodHolder f1Var = this.f22087r.f21872j;
        AbstractC7134d0.C7135a aVar = f1Var == null ? this.f22092w.f21920b : f1Var.f21833f.f21853a;
        boolean z2 = !this.f22092w.f21929k.equals(aVar);
        if (z2) {
            this.f22092w = this.f22092w.m2786a(aVar);
        }
        PlaybackInfo l1Var = this.f22092w;
        if (f1Var == null) {
            j = l1Var.f21937s;
        } else {
            j = f1Var.m2835d();
        }
        l1Var.f21935q = j;
        this.f22092w.f21936r = m2664m();
        if ((z2 || z) && f1Var != null && f1Var.f21831d) {
            m2665l0(f1Var.f21840m, f1Var.f21841n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b7  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2659q(tencent.p679v4.Timeline r30, boolean r31) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p679v4.C5768v0.m2659q(tencent.v4.z1, boolean):void");
    }

    /* renamed from: r */
    public final void m2658r(MediaPeriod b0Var) {
        MediaPeriodHolder f1Var = this.f22087r.f21872j;
        if (f1Var != null && f1Var.f21828a == b0Var) {
            float f = this.f22083n.mo580b().f21943a;
            Timeline z1Var = this.f22092w.f21919a;
            f1Var.f21831d = true;
            f1Var.f21840m = f1Var.f21828a.mo208o();
            TrackSelectorResult i = f1Var.m2830i(f, z1Var);
            MediaPeriodInfo g1Var = f1Var.f21833f;
            long j = g1Var.f21854b;
            long j2 = g1Var.f21857e;
            if (j2 != -9223372036854775807L && j >= j2) {
                j = Math.max(0L, j2 - 1);
            }
            long a = f1Var.m2838a(i, j, false, new boolean[f1Var.f21836i.length]);
            long j3 = f1Var.f21842o;
            MediaPeriodInfo g1Var2 = f1Var.f21833f;
            f1Var.f21842o = (g1Var2.f21854b - a) + j3;
            f1Var.f21833f = g1Var2.m2823b(a);
            m2665l0(f1Var.f21840m, f1Var.f21841n);
            if (f1Var == this.f22087r.f21870h) {
                m2706G(f1Var.f21833f.f21854b);
                m2678e();
                PlaybackInfo l1Var = this.f22092w;
                AbstractC7134d0.C7135a aVar = l1Var.f21920b;
                long j4 = f1Var.f21833f.f21854b;
                this.f22092w = m2656t(aVar, j4, l1Var.f21921c, j4, false, 5);
            }
            m2652x();
        }
    }

    /* renamed from: s */
    public final void m2657s(PlaybackParameters m1Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.f22093x.m2648a(1);
            }
            this.f22092w = this.f22092w.m2781f(m1Var);
        }
        float f2 = m1Var.f21943a;
        MediaPeriodHolder f1Var = this.f22087r.f21870h;
        while (true) {
            i = 0;
            if (f1Var == null) {
                break;
            }
            ExoTrackSelection[] gVarArr = f1Var.f21841n.f21209c;
            int length = gVarArr.length;
            while (i < length) {
                ExoTrackSelection gVar = gVarArr[i];
                if (gVar != null) {
                    gVar.mo3097p(f2);
                }
                i++;
            }
            f1Var = f1Var.f21839l;
        }
        Renderer[] s1VarArr = this.f22070a;
        int length2 = s1VarArr.length;
        while (i < length2) {
            Renderer s1Var = s1VarArr[i];
            if (s1Var != null) {
                s1Var.mo131x(f, m1Var.f21943a);
            }
            i++;
        }
    }

    /* renamed from: t */
    public final PlaybackInfo m2656t(AbstractC7134d0.C7135a aVar, long j, long j2, long j3, boolean z, int i) {
        ImmutableList<Object> rVar;
        TrackSelectorResult nVar;
        TrackGroupArray r0Var;
        TrackSelectorResult nVar2;
        ImmutableList<Object> rVar2;
        TrackGroupArray r0Var2;
        int i2 = 0;
        this.f22068W = this.f22068W || j != this.f22092w.f21937s || !aVar.equals(this.f22092w.f21920b);
        m2707F();
        PlaybackInfo l1Var = this.f22092w;
        TrackGroupArray r0Var3 = l1Var.f21926h;
        TrackSelectorResult nVar3 = l1Var.f21927i;
        List<Metadata> list = l1Var.f21928j;
        if (this.f22088s.f21898j) {
            MediaPeriodHolder f1Var = this.f22087r.f21870h;
            if (f1Var == null) {
                r0Var = TrackGroupArray.f27209d;
            } else {
                r0Var = f1Var.f21840m;
            }
            if (f1Var == null) {
                nVar2 = this.f22073d;
            } else {
                nVar2 = f1Var.f21841n;
            }
            ExoTrackSelection[] gVarArr = nVar2.f21209c;
            AnimatorSetCompat.m2334k(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int length = gVarArr.length;
            int i3 = 0;
            boolean z2 = false;
            int i4 = 0;
            while (i3 < length) {
                ExoTrackSelection gVar = gVarArr[i3];
                if (gVar != null) {
                    Metadata aVar2 = gVar.mo3087d(i2).f22203j;
                    if (aVar2 == null) {
                        r0Var2 = r0Var;
                        Metadata aVar3 = new Metadata(new Metadata.AbstractC4477b[i2]);
                        int i5 = i4 + 1;
                        if (objArr.length < i5) {
                            objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i5));
                        }
                        objArr[i4] = aVar3;
                        i4 = i5;
                    } else {
                        r0Var2 = r0Var;
                        int i6 = i4 + 1;
                        if (objArr.length < i6) {
                            objArr = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i6));
                        }
                        objArr[i4] = aVar2;
                        i4 = i6;
                        z2 = true;
                    }
                } else {
                    r0Var2 = r0Var;
                }
                i3++;
                r0Var = r0Var2;
                i2 = 0;
            }
            r0Var3 = r0Var;
            if (z2) {
                rVar2 = ImmutableList.m9429p(objArr, i4);
            } else {
                AbstractIndexedListIterator<Object> aVar4 = ImmutableList.f6743b;
                rVar2 = RegularImmutableList.f6711e;
            }
            if (f1Var != null) {
                MediaPeriodInfo g1Var = f1Var.f21833f;
                if (g1Var.f21855c != j2) {
                    f1Var.f21833f = g1Var.m2824a(j2);
                }
            }
            rVar = rVar2;
            nVar = nVar2;
        } else if (!aVar.equals(l1Var.f21920b)) {
            TrackGroupArray r0Var4 = TrackGroupArray.f27209d;
            TrackSelectorResult nVar4 = this.f22073d;
            AbstractIndexedListIterator<Object> aVar5 = ImmutableList.f6743b;
            rVar = RegularImmutableList.f6711e;
            r0Var3 = r0Var4;
            nVar = nVar4;
        } else {
            nVar = nVar3;
            rVar = list;
        }
        if (z) {
            C5772d dVar = this.f22093x;
            if (!dVar.f22107d || dVar.f22108e == 5) {
                dVar.f22104a = true;
                dVar.f22107d = true;
                dVar.f22108e = i;
            } else {
                C5817h0.m2460f(i == 5);
            }
        }
        return this.f22092w.m2785b(aVar, j, j2, j3, m2664m(), r0Var3, nVar, rVar);
    }

    /* renamed from: u */
    public final boolean m2655u() {
        MediaPeriodHolder f1Var = this.f22087r.f21872j;
        if (f1Var == null) {
            return false;
        }
        return (!f1Var.f21831d ? 0L : f1Var.f21828a.mo217d()) != Long.MIN_VALUE;
    }

    /* renamed from: w */
    public final boolean m2653w() {
        MediaPeriodHolder f1Var = this.f22087r.f21870h;
        long j = f1Var.f21833f.f21857e;
        return f1Var.f21831d && (j == -9223372036854775807L || this.f22092w.f21937s < j || !m2679d0());
    }

    /* renamed from: x */
    public final void m2652x() {
        int i;
        boolean z = false;
        if (m2655u()) {
            MediaPeriodHolder f1Var = this.f22087r.f21872j;
            long n = m2662n(!f1Var.f21831d ? 0L : f1Var.f21828a.mo217d());
            if (f1Var != this.f22087r.f21870h) {
                long j = f1Var.f21833f.f21854b;
            }
            LoadControl c1Var = this.f22074e;
            float f = this.f22083n.mo580b().f21943a;
            DefaultLoadControl o0Var = (DefaultLoadControl) c1Var;
            DefaultAllocator nVar = o0Var.f21965a;
            synchronized (nVar) {
                i = nVar.f23498e * nVar.f23495b;
            }
            boolean z2 = i >= o0Var.f21972h;
            long j2 = o0Var.f21966b;
            if (f > 1.0f) {
                j2 = Math.min(C6958m0.m608u(j2, f), o0Var.f21967c);
            }
            if (n < Math.max(j2, 500000L)) {
                if (!z2) {
                    z = true;
                }
                o0Var.f21973i = z;
                if (!z && n < 500000) {
                    Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
                }
            } else if (n >= o0Var.f21967c || z2) {
                o0Var.f21973i = false;
            }
            z = o0Var.f21973i;
        }
        this.f22058C = z;
        if (z) {
            MediaPeriodHolder f1Var2 = this.f22087r.f21872j;
            long j3 = this.f22066U;
            C5817h0.m2426r(f1Var2.m2832g());
            f1Var2.f21828a.mo215f(j3 - f1Var2.f21842o);
        }
        m2669j0();
    }

    /* renamed from: y */
    public final void m2651y() {
        C5772d dVar = this.f22093x;
        PlaybackInfo l1Var = this.f22092w;
        boolean z = dVar.f22104a | (dVar.f22105b != l1Var);
        dVar.f22104a = z;
        dVar.f22105b = l1Var;
        if (z) {
            ExoPlayerImpl t0Var = ((C5755p) this.f22086q).f21985a;
            ((SystemHandlerWrapper) t0Var.f22027f).f26329a.post(new RunnableC5766u(t0Var, dVar));
            this.f22093x = new C5772d(this.f22092w);
        }
    }

    /* renamed from: z */
    public final void m2650z(C5770b bVar) {
        boolean z = true;
        this.f22093x.m2648a(1);
        MediaSourceList j1Var = this.f22088s;
        Objects.requireNonNull(bVar);
        Objects.requireNonNull(j1Var);
        if (j1Var.m2795e() < 0) {
            z = false;
        }
        C5817h0.m2460f(z);
        j1Var.f21897i = null;
        m2659q(j1Var.m2797c(), false);
    }
}
