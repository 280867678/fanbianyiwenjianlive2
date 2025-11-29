package com.google.android.exoplayer2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.ExoPlayerImpl;
import com.google.android.exoplayer2.ExoPlayerImplInternal;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.PlaybackInfo;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ExoFlags;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import p013c.p017b.p018a.p019a.C0762D;
import p013c.p017b.p018a.p019a.C0955k;

/* loaded from: classes.dex */
public final class ExoPlayerImpl extends BasePlayer implements ExoPlayer {

    /* renamed from: A */
    public boolean f13808A;

    /* renamed from: B */
    public Player.Commands f13809B;

    /* renamed from: C */
    public MediaMetadata f13810C;

    /* renamed from: D */
    public PlaybackInfo f13811D;

    /* renamed from: E */
    public int f13812E;

    /* renamed from: F */
    public int f13813F;

    /* renamed from: G */
    public long f13814G;

    /* renamed from: b */
    public final TrackSelectorResult f13815b;

    /* renamed from: c */
    public final Player.Commands f13816c;

    /* renamed from: d */
    public final Renderer[] f13817d;

    /* renamed from: e */
    public final TrackSelector f13818e;

    /* renamed from: f */
    public final HandlerWrapper f13819f;

    /* renamed from: g */
    public final ExoPlayerImplInternal.PlaybackInfoUpdateListener f13820g;

    /* renamed from: h */
    public final ExoPlayerImplInternal f13821h;

    /* renamed from: i */
    public final ListenerSet<Player.EventListener> f13822i;

    /* renamed from: j */
    public final CopyOnWriteArraySet<ExoPlayer.AudioOffloadListener> f13823j;

    /* renamed from: k */
    public final Timeline.Period f13824k;

    /* renamed from: l */
    public final List<MediaSourceHolderSnapshot> f13825l;

    /* renamed from: m */
    public final boolean f13826m;

    /* renamed from: n */
    public final MediaSourceFactory f13827n;
    @Nullable

    /* renamed from: o */
    public final AnalyticsCollector f13828o;

    /* renamed from: p */
    public final Looper f13829p;

    /* renamed from: q */
    public final BandwidthMeter f13830q;

    /* renamed from: r */
    public final Clock f13831r;

    /* renamed from: s */
    public int f13832s;

    /* renamed from: t */
    public boolean f13833t;

    /* renamed from: u */
    public int f13834u;

    /* renamed from: v */
    public int f13835v;

    /* renamed from: w */
    public boolean f13836w;

    /* renamed from: x */
    public int f13837x;

    /* renamed from: y */
    public SeekParameters f13838y;

    /* renamed from: z */
    public ShuffleOrder f13839z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {

        /* renamed from: a */
        public final Object f13840a;

        /* renamed from: b */
        public Timeline f13841b;

        public MediaSourceHolderSnapshot(Object obj, Timeline timeline) {
            this.f13840a = obj;
            this.f13841b = timeline;
        }

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* renamed from: b */
        public Timeline mo30313b() {
            return this.f13841b;
        }

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* renamed from: a */
        public Object mo30315a() {
            return this.f13840a;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(Renderer[] rendererArr, TrackSelector trackSelector, MediaSourceFactory mediaSourceFactory, LoadControl loadControl, BandwidthMeter bandwidthMeter, @Nullable AnalyticsCollector analyticsCollector, boolean z, SeekParameters seekParameters, LivePlaybackSpeedControl livePlaybackSpeedControl, long j, boolean z2, Clock clock, Looper looper, @Nullable Player player, Player.Commands commands) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = Util.f19581e;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.14.2");
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        Log.m25593c("ExoPlayerImpl", sb.toString());
        Assertions.m25710b(rendererArr.length > 0);
        Assertions.m25717a(rendererArr);
        this.f13817d = rendererArr;
        Assertions.m25717a(trackSelector);
        this.f13818e = trackSelector;
        this.f13827n = mediaSourceFactory;
        this.f13830q = bandwidthMeter;
        this.f13828o = analyticsCollector;
        this.f13826m = z;
        this.f13838y = seekParameters;
        this.f13808A = z2;
        this.f13829p = looper;
        this.f13831r = clock;
        this.f13832s = 0;
        final Player player2 = player != null ? player : this;
        this.f13822i = new ListenerSet<>(looper, clock, new ListenerSet.IterationFinishedEvent() { // from class: c.b.a.a.e
            @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
            /* renamed from: a */
            public final void mo25604a(Object obj, ExoFlags exoFlags) {
                ((Player.EventListener) obj).mo13a(Player.this, new Player.Events(exoFlags));
            }
        });
        this.f13823j = new CopyOnWriteArraySet<>();
        this.f13825l = new ArrayList();
        this.f13839z = new ShuffleOrder.DefaultShuffleOrder(0);
        this.f13815b = new TrackSelectorResult(new RendererConfiguration[rendererArr.length], new ExoTrackSelection[rendererArr.length], null);
        this.f13824k = new Timeline.Period();
        this.f13816c = new Player.Commands.Builder().m30272a(1, 2, 8, 9, 10, 11, 12, 13, 14).m30273a(commands).m30276a();
        this.f13809B = new Player.Commands.Builder().m30273a(this.f13816c).m30275a(3).m30275a(7).m30276a();
        this.f13810C = MediaMetadata.f14056a;
        this.f13812E = -1;
        this.f13819f = clock.mo25417a(looper, null);
        this.f13820g = new ExoPlayerImplInternal.PlaybackInfoUpdateListener() { // from class: c.b.a.a.j
            @Override // com.google.android.exoplayer2.ExoPlayerImplInternal.PlaybackInfoUpdateListener
            /* renamed from: a */
            public final void mo30545a(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
                ExoPlayerImpl.this.m30678c(playbackInfoUpdate);
            }
        };
        this.f13811D = PlaybackInfo.m30290a(this.f13815b);
        if (analyticsCollector != null) {
            analyticsCollector.m30050a(player2, looper);
            mo30182b((Player.Listener) analyticsCollector);
            bandwidthMeter.mo25985a(new Handler(looper), analyticsCollector);
        }
        this.f13821h = new ExoPlayerImplInternal(rendererArr, trackSelector, this.f13815b, loadControl, bandwidthMeter, this.f13832s, this.f13833t, analyticsCollector, seekParameters, livePlaybackSpeedControl, j, z2, looper, clock, this.f13820g);
    }

    /* renamed from: H */
    public final Timeline m30722H() {
        return new PlaylistTimeline(this.f13825l, this.f13839z);
    }

    /* renamed from: I */
    public boolean m30721I() {
        return this.f13811D.f14185q;
    }

    /* renamed from: J */
    public final int m30720J() {
        if (this.f13811D.f14170b.m30081c()) {
            return this.f13812E;
        }
        PlaybackInfo playbackInfo = this.f13811D;
        return playbackInfo.f14170b.mo30083a(playbackInfo.f14171c.f16640a, this.f13824k).f14329d;
    }

    /* renamed from: K */
    public int m30719K() {
        return this.f13817d.length;
    }

    /* renamed from: L */
    public void m30718L() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = Util.f19581e;
        String a = ExoPlayerLibraryInfo.m30544a();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(a).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.14.2");
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(a);
        sb.append("]");
        Log.m25593c("ExoPlayerImpl", sb.toString());
        if (!this.f13821h.m30558y()) {
            this.f13822i.m25606c(11, C0955k.f6877a);
        }
        this.f13822i.m25609b();
        this.f13819f.mo25405a((Object) null);
        AnalyticsCollector analyticsCollector = this.f13828o;
        if (analyticsCollector != null) {
            this.f13830q.mo25984a(analyticsCollector);
        }
        this.f13811D = this.f13811D.m30296a(1);
        PlaybackInfo playbackInfo = this.f13811D;
        this.f13811D = playbackInfo.m30292a(playbackInfo.f14171c);
        PlaybackInfo playbackInfo2 = this.f13811D;
        playbackInfo2.f14186r = playbackInfo2.f14188t;
        this.f13811D.f14187s = 0L;
    }

    /* renamed from: M */
    public final void m30717M() {
        Player.Commands commands = this.f13809B;
        this.f13809B = m30787a(this.f13816c);
        if (!this.f13809B.equals(commands)) {
            this.f13822i.m25608b(14, new ListenerSet.Event() { // from class: c.b.a.a.m
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ExoPlayerImpl.this.m30671e((Player.EventListener) obj);
                }
            });
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30218a(@Nullable SurfaceView surfaceView) {
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30217a(@Nullable TextureView textureView) {
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30185b(@Nullable SurfaceView surfaceView) {
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30184b(@Nullable TextureView textureView) {
    }

    /* renamed from: c */
    public /* synthetic */ void m30678c(final ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.f13819f.mo25404a(new Runnable() { // from class: c.b.a.a.y
            @Override // java.lang.Runnable
            public final void run() {
                ExoPlayerImpl.this.m30684b(playbackInfoUpdate);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: e */
    public List<Metadata> mo30162e() {
        return this.f13811D.f14179k;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: g */
    public int mo30159g() {
        int J = m30720J();
        if (J == -1) {
            return 0;
        }
        return J;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return C2980C.m30773b(m30708a(this.f13811D));
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        if (!mo30189b()) {
            return m30794B();
        }
        PlaybackInfo playbackInfo = this.f13811D;
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f14171c;
        playbackInfo.f14170b.mo30083a(mediaPeriodId.f16640a, this.f13824k);
        return C2980C.m30773b(this.f13824k.m30078a(mediaPeriodId.f16641b, mediaPeriodId.f16642c));
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.f13811D.f14174f;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.f13832s;
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: h */
    public ExoPlaybackException mo30157h() {
        return this.f13811D.f14175g;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: j */
    public int mo30153j() {
        if (mo30189b()) {
            return this.f13811D.f14171c.f16641b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: k */
    public int mo30151k() {
        return this.f13811D.f14182n;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: l */
    public TrackGroupArray mo30149l() {
        return this.f13811D.f14177i;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: m */
    public Timeline mo30147m() {
        return this.f13811D.f14170b;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: n */
    public Looper mo30145n() {
        return this.f13829p;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: o */
    public TrackSelectionArray mo30143o() {
        return new TrackSelectionArray(this.f13811D.f14178j.f18583c);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: p */
    public Player.Commands mo30141p() {
        return this.f13809B;
    }

    @Override // com.google.android.exoplayer2.Player
    public void prepare() {
        PlaybackInfo playbackInfo = this.f13811D;
        if (playbackInfo.f14174f == 1) {
            PlaybackInfo a = playbackInfo.m30295a((ExoPlaybackException) null);
            PlaybackInfo a2 = a.m30296a(a.f14170b.m30081c() ? 4 : 2);
            this.f13834u++;
            this.f13821h.m30560w();
            m30707a(a2, 1, 1, false, false, 5, -9223372036854775807L, -1);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: q */
    public boolean mo30139q() {
        return this.f13811D.f14181m;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: r */
    public int mo30138r() {
        if (this.f13811D.f14170b.m30081c()) {
            return this.f13813F;
        }
        PlaybackInfo playbackInfo = this.f13811D;
        return playbackInfo.f14170b.mo27794a(playbackInfo.f14171c.f16640a);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: s */
    public int mo30137s() {
        if (mo30189b()) {
            return this.f13811D.f14171c.f16642c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(final int i) {
        if (this.f13832s != i) {
            this.f13832s = i;
            this.f13821h.m30653a(i);
            this.f13822i.m25608b(9, new ListenerSet.Event() { // from class: c.b.a.a.o
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).onRepeatModeChanged(i);
                }
            });
            m30717M();
            this.f13822i.m25615a();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: t */
    public long mo30136t() {
        if (!mo30189b()) {
            return getCurrentPosition();
        }
        PlaybackInfo playbackInfo = this.f13811D;
        playbackInfo.f14170b.mo30083a(playbackInfo.f14171c.f16640a, this.f13824k);
        PlaybackInfo playbackInfo2 = this.f13811D;
        if (playbackInfo2.f14172d == -9223372036854775807L) {
            return playbackInfo2.f14170b.m30086a(mo30159g(), this.f13713a).m30061b();
        }
        return this.f13824k.m30065e() + C2980C.m30773b(this.f13811D.f14172d);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: v */
    public long mo30135v() {
        if (!mo30189b()) {
            return mo30133y();
        }
        PlaybackInfo playbackInfo = this.f13811D;
        if (playbackInfo.f14180l.equals(playbackInfo.f14171c)) {
            return C2980C.m30773b(this.f13811D.f14186r);
        }
        return getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: x */
    public boolean mo30134x() {
        return this.f13833t;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: y */
    public long mo30133y() {
        if (this.f13811D.f14170b.m30081c()) {
            return this.f13814G;
        }
        PlaybackInfo playbackInfo = this.f13811D;
        if (playbackInfo.f14180l.f16643d != playbackInfo.f14171c.f16643d) {
            return playbackInfo.f14170b.m30086a(mo30159g(), this.f13713a).m30059d();
        }
        long j = playbackInfo.f14186r;
        if (this.f13811D.f14180l.m28177a()) {
            PlaybackInfo playbackInfo2 = this.f13811D;
            Timeline.Period a = playbackInfo2.f14170b.mo30083a(playbackInfo2.f14180l.f16640a, this.f13824k);
            long b = a.m30072b(this.f13811D.f14180l.f16641b);
            j = b == Long.MIN_VALUE ? a.f14330e : b;
        }
        PlaybackInfo playbackInfo3 = this.f13811D;
        return C2980C.m30773b(m30696a(playbackInfo3.f14170b, playbackInfo3.f14180l, j));
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30214a(Player.Listener listener) {
        mo30215a((Player.EventListener) listener);
    }

    /* renamed from: b */
    public void m30685b(long j) {
        this.f13821h.m30650a(j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public void mo30165c(boolean z) {
        m30689a(z, (ExoPlaybackException) null);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: i */
    public ImmutableList<Cue> mo30155i() {
        return ImmutableList.m18412o();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30215a(Player.EventListener eventListener) {
        this.f13822i.m25607b(eventListener);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30182b(Player.Listener listener) {
        mo30183b((Player.EventListener) listener);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public long mo30169c() {
        return C2980C.m30773b(this.f13811D.f14187s);
    }

    /* renamed from: e */
    public /* synthetic */ void m30671e(Player.EventListener eventListener) {
        eventListener.mo14a(this.f13809B);
    }

    /* renamed from: a */
    public void m30712a(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        this.f13823j.add(audioOffloadListener);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30183b(Player.EventListener eventListener) {
        this.f13822i.m25611a((ListenerSet<Player.EventListener>) eventListener);
    }

    /* renamed from: c */
    public /* synthetic */ void m30675c(Player.EventListener eventListener) {
        eventListener.mo15a(this.f13810C);
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    @Nullable
    /* renamed from: d */
    public TrackSelector mo30164d() {
        return this.f13818e;
    }

    /* renamed from: c */
    public static /* synthetic */ void m30676c(PlaybackInfo playbackInfo, Player.EventListener eventListener) {
        eventListener.mo8a(playbackInfo.f14176h);
        eventListener.onIsLoadingChanged(playbackInfo.f14176h);
    }

    /* renamed from: a */
    public void m30694a(MediaSource mediaSource) {
        m30693a(Collections.singletonList(mediaSource));
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30171b(final boolean z) {
        if (this.f13833t != z) {
            this.f13833t = z;
            this.f13821h.m30579f(z);
            this.f13822i.m25608b(10, new ListenerSet.Event() { // from class: c.b.a.a.q
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).onShuffleModeEnabledChanged(z);
                }
            });
            m30717M();
            this.f13822i.m25615a();
        }
    }

    /* renamed from: a */
    public void m30693a(List<MediaSource> list) {
        m30691a(list, true);
    }

    /* renamed from: a */
    public void m30691a(List<MediaSource> list, boolean z) {
        m30692a(list, -1, -9223372036854775807L, z);
    }

    /* renamed from: c */
    public final Player.PositionInfo m30679c(long j) {
        int i;
        Object obj;
        int g = mo30159g();
        Object obj2 = null;
        if (!this.f13811D.f14170b.m30081c()) {
            PlaybackInfo playbackInfo = this.f13811D;
            Object obj3 = playbackInfo.f14171c.f16640a;
            playbackInfo.f14170b.mo30083a(obj3, this.f13824k);
            i = this.f13811D.f14170b.mo27794a(obj3);
            obj2 = this.f13811D.f14170b.m30086a(g, this.f13713a).f14342e;
            obj = obj3;
        } else {
            obj = null;
            i = -1;
        }
        long b = C2980C.m30773b(j);
        long b2 = this.f13811D.f14171c.m28177a() ? C2980C.m30773b(m30683b(this.f13811D)) : b;
        MediaSource.MediaPeriodId mediaPeriodId = this.f13811D.f14171c;
        return new Player.PositionInfo(obj2, g, obj, i, b, b2, mediaPeriodId.f16641b, mediaPeriodId.f16642c);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30224a(int i, int i2) {
        PlaybackInfo b = m30686b(i, Math.min(i2, this.f13825l.size()));
        m30707a(b, 0, 1, false, !b.f14171c.f16640a.equals(this.f13811D.f14171c.f16640a), 4, m30708a(b), -1);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public boolean mo30189b() {
        return this.f13811D.f14171c.m28177a();
    }

    /* renamed from: b */
    public int m30687b(int i) {
        return this.f13817d[i].getTrackType();
    }

    /* renamed from: b */
    public static /* synthetic */ void m30682b(PlaybackInfo playbackInfo, int i, Player.EventListener eventListener) {
        Object obj;
        if (playbackInfo.f14170b.mo27793b() == 1) {
            obj = playbackInfo.f14170b.m30086a(0, new Timeline.Window()).f14345h;
        } else {
            obj = null;
        }
        eventListener.mo11a(playbackInfo.f14170b, obj, i);
        eventListener.mo12a(playbackInfo.f14170b, i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30192a(boolean z) {
        m30690a(z, 0, 1);
    }

    /* renamed from: a */
    public void m30690a(boolean z, int i, int i2) {
        PlaybackInfo playbackInfo = this.f13811D;
        if (playbackInfo.f14181m != z || playbackInfo.f14182n != i) {
            this.f13834u++;
            PlaybackInfo a = this.f13811D.m30288a(z, i);
            this.f13821h.m30614a(z, i);
            m30707a(a, 0, i2, false, false, 5, -9223372036854775807L, -1);
        }
    }

    /* renamed from: c */
    public final void m30680c(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f13825l.remove(i3);
        }
        this.f13839z = this.f13839z.mo27999a(i, i2);
    }

    /* renamed from: b */
    public static long m30683b(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo.f14170b.mo30083a(playbackInfo.f14171c.f16640a, period);
        if (playbackInfo.f14172d == -9223372036854775807L) {
            return playbackInfo.f14170b.m30086a(period.f14329d, window).m30060c();
        }
        return period.m30064f() + playbackInfo.f14172d;
    }

    /* renamed from: c */
    public static boolean m30677c(PlaybackInfo playbackInfo) {
        return playbackInfo.f14174f == 3 && playbackInfo.f14181m && playbackInfo.f14182n == 0;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30222a(int i, long j) {
        Timeline timeline = this.f13811D.f14170b;
        if (i < 0 || (!timeline.m30081c() && i >= timeline.mo27793b())) {
            throw new IllegalSeekPositionException(timeline, i, j);
        }
        int i2 = 1;
        this.f13834u++;
        if (mo30189b()) {
            Log.m25592d("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.f13811D);
            playbackInfoUpdate.m30550a(1);
            this.f13820g.mo30545a(playbackInfoUpdate);
            return;
        }
        if (getPlaybackState() != 1) {
            i2 = 2;
        }
        int g = mo30159g();
        PlaybackInfo a = m30703a(this.f13811D.m30296a(i2), timeline, m30698a(timeline, i, j));
        this.f13821h.m30632a(timeline, i, C2980C.m30775a(j));
        m30707a(a, 0, 1, true, true, 1, m30708a(a), g);
    }

    /* renamed from: b */
    public final PlaybackInfo m30686b(int i, int i2) {
        boolean z = false;
        Assertions.m25714a(i >= 0 && i2 >= i && i2 <= this.f13825l.size());
        int g = mo30159g();
        Timeline m = mo30147m();
        int size = this.f13825l.size();
        this.f13834u++;
        m30680c(i, i2);
        Timeline H = m30722H();
        PlaybackInfo a = m30703a(this.f13811D, H, m30697a(m, H));
        int i3 = a.f14174f;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && g >= a.f14170b.mo27793b()) {
            z = true;
        }
        if (z) {
            a = a.m30296a(4);
        }
        this.f13821h.m30606b(i, i2, this.f13839z);
        return a;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30216a(PlaybackParameters playbackParameters) {
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.f14189a;
        }
        if (!this.f13811D.f14183o.equals(playbackParameters)) {
            PlaybackInfo a = this.f13811D.m30294a(playbackParameters);
            this.f13834u++;
            this.f13821h.m30640a(playbackParameters);
            m30707a(a, 0, 1, false, false, 5, -9223372036854775807L, -1);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public PlaybackParameters mo30226a() {
        return this.f13811D.f14183o;
    }

    /* renamed from: a */
    public void m30699a(@Nullable SeekParameters seekParameters) {
        if (seekParameters == null) {
            seekParameters = SeekParameters.f14235e;
        }
        if (!this.f13838y.equals(seekParameters)) {
            this.f13838y = seekParameters;
            this.f13821h.m30635a(seekParameters);
        }
    }

    /* renamed from: a */
    public void m30689a(boolean z, @Nullable ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo;
        if (z) {
            playbackInfo = m30686b(0, this.f13825l.size()).m30295a((ExoPlaybackException) null);
        } else {
            PlaybackInfo playbackInfo2 = this.f13811D;
            playbackInfo = playbackInfo2.m30292a(playbackInfo2.f14171c);
            playbackInfo.f14186r = playbackInfo.f14188t;
            playbackInfo.f14187s = 0L;
        }
        PlaybackInfo a = playbackInfo.m30296a(1);
        if (exoPlaybackException != null) {
            a = a.m30295a(exoPlaybackException);
        }
        PlaybackInfo playbackInfo3 = a;
        this.f13834u++;
        this.f13821h.m30659H();
        m30707a(playbackInfo3, 0, 1, false, playbackInfo3.f14170b.m30081c() && !this.f13811D.f14170b.m30081c(), 4, m30708a(playbackInfo3), -1);
    }

    /* renamed from: a */
    public PlayerMessage m30700a(PlayerMessage.Target target) {
        return new PlayerMessage(this.f13821h, target, this.f13811D.f14170b, mo30159g(), this.f13831r, this.f13821h.m30576h());
    }

    /* renamed from: a */
    public void m30695a(Metadata metadata) {
        MediaMetadata a = this.f13810C.m30435a().m30432a(metadata).m30434a();
        if (!a.equals(this.f13810C)) {
            this.f13810C = a;
            this.f13822i.m25606c(15, new ListenerSet.Event() { // from class: c.b.a.a.z
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ExoPlayerImpl.this.m30675c((Player.EventListener) obj);
                }
            });
        }
    }

    /* renamed from: a */
    public final long m30708a(PlaybackInfo playbackInfo) {
        if (playbackInfo.f14170b.m30081c()) {
            return C2980C.m30775a(this.f13814G);
        }
        if (playbackInfo.f14171c.m28177a()) {
            return playbackInfo.f14188t;
        }
        return m30696a(playbackInfo.f14170b, playbackInfo.f14171c, playbackInfo.f14188t);
    }

    /* renamed from: a */
    public final void m30684b(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        long j;
        boolean z;
        this.f13834u -= playbackInfoUpdate.f13897c;
        boolean z2 = true;
        if (playbackInfoUpdate.f13898d) {
            this.f13835v = playbackInfoUpdate.f13899e;
            this.f13836w = true;
        }
        if (playbackInfoUpdate.f13900f) {
            this.f13837x = playbackInfoUpdate.f13901g;
        }
        if (this.f13834u == 0) {
            Timeline timeline = playbackInfoUpdate.f13896b.f14170b;
            if (!this.f13811D.f14170b.m30081c() && timeline.m30081c()) {
                this.f13812E = -1;
                this.f13814G = 0L;
                this.f13813F = 0;
            }
            if (!timeline.m30081c()) {
                List<Timeline> d = ((PlaylistTimeline) timeline).m30254d();
                Assertions.m25710b(d.size() == this.f13825l.size());
                for (int i = 0; i < d.size(); i++) {
                    this.f13825l.get(i).f13841b = d.get(i);
                }
            }
            long j2 = -9223372036854775807L;
            if (this.f13836w) {
                if (playbackInfoUpdate.f13896b.f14171c.equals(this.f13811D.f14171c) && playbackInfoUpdate.f13896b.f14173e == this.f13811D.f14188t) {
                    z2 = false;
                }
                if (z2) {
                    if (timeline.m30081c() || playbackInfoUpdate.f13896b.f14171c.m28177a()) {
                        j2 = playbackInfoUpdate.f13896b.f14173e;
                    } else {
                        PlaybackInfo playbackInfo = playbackInfoUpdate.f13896b;
                        j2 = m30696a(timeline, playbackInfo.f14171c, playbackInfo.f14173e);
                    }
                }
                j = j2;
                z = z2;
            } else {
                j = -9223372036854775807L;
                z = false;
            }
            this.f13836w = false;
            m30707a(playbackInfoUpdate.f13896b, 1, this.f13837x, false, z, this.f13835v, j, -1);
        }
    }

    /* renamed from: a */
    public final void m30707a(final PlaybackInfo playbackInfo, final int i, final int i2, boolean z, boolean z2, final int i3, long j, int i4) {
        PlaybackInfo playbackInfo2 = this.f13811D;
        this.f13811D = playbackInfo;
        Pair<Boolean, Integer> a = m30705a(playbackInfo, playbackInfo2, z2, i3, !playbackInfo2.f14170b.equals(playbackInfo.f14170b));
        boolean booleanValue = ((Boolean) a.first).booleanValue();
        final int intValue = ((Integer) a.second).intValue();
        MediaMetadata mediaMetadata = this.f13810C;
        final MediaItem mediaItem = null;
        if (booleanValue) {
            if (!playbackInfo.f14170b.m30081c()) {
                mediaItem = playbackInfo.f14170b.m30086a(playbackInfo.f14170b.mo30083a(playbackInfo.f14171c.f16640a, this.f13824k).f14329d, this.f13713a).f14344g;
            }
            this.f13810C = mediaItem != null ? mediaItem.f13989e : MediaMetadata.f14056a;
        }
        if (!playbackInfo2.f14179k.equals(playbackInfo.f14179k)) {
            mediaMetadata = mediaMetadata.m30435a().m30429a(playbackInfo.f14179k).m30434a();
        }
        boolean z3 = !mediaMetadata.equals(this.f13810C);
        this.f13810C = mediaMetadata;
        if (!playbackInfo2.f14170b.equals(playbackInfo.f14170b)) {
            this.f13822i.m25608b(0, new ListenerSet.Event() { // from class: c.b.a.a.u
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ExoPlayerImpl.m30682b(PlaybackInfo.this, i, (Player.EventListener) obj);
                }
            });
        }
        if (z2) {
            final Player.PositionInfo a2 = m30716a(i3, playbackInfo2, i4);
            final Player.PositionInfo c = m30679c(j);
            this.f13822i.m25608b(12, new ListenerSet.Event() { // from class: c.b.a.a.g
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ExoPlayerImpl.m30714a(i3, a2, c, (Player.EventListener) obj);
                }
            });
        }
        if (booleanValue) {
            this.f13822i.m25608b(1, new ListenerSet.Event() { // from class: c.b.a.a.r
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).mo16a(MediaItem.this, intValue);
                }
            });
        }
        ExoPlaybackException exoPlaybackException = playbackInfo2.f14175g;
        ExoPlaybackException exoPlaybackException2 = playbackInfo.f14175g;
        if (!(exoPlaybackException == exoPlaybackException2 || exoPlaybackException2 == null)) {
            this.f13822i.m25608b(11, new ListenerSet.Event() { // from class: c.b.a.a.t
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).onPlayerError(PlaybackInfo.this.f14175g);
                }
            });
        }
        TrackSelectorResult trackSelectorResult = playbackInfo2.f14178j;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f14178j;
        if (trackSelectorResult != trackSelectorResult2) {
            this.f13818e.mo26497a(trackSelectorResult2.f18584d);
            final TrackSelectionArray trackSelectionArray = new TrackSelectionArray(playbackInfo.f14178j.f18583c);
            this.f13822i.m25608b(2, new ListenerSet.Event() { // from class: c.b.a.a.i
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    Player.EventListener eventListener = (Player.EventListener) obj;
                    eventListener.onTracksChanged(PlaybackInfo.this.f14177i, trackSelectionArray);
                }
            });
        }
        if (!playbackInfo2.f14179k.equals(playbackInfo.f14179k)) {
            this.f13822i.m25608b(3, new ListenerSet.Event() { // from class: c.b.a.a.w
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).mo9a(PlaybackInfo.this.f14179k);
                }
            });
        }
        if (z3) {
            final MediaMetadata mediaMetadata2 = this.f13810C;
            this.f13822i.m25608b(15, new ListenerSet.Event() { // from class: c.b.a.a.l
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).mo15a(MediaMetadata.this);
                }
            });
        }
        if (playbackInfo2.f14176h != playbackInfo.f14176h) {
            this.f13822i.m25608b(4, new ListenerSet.Event() { // from class: c.b.a.a.f
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ExoPlayerImpl.m30676c(PlaybackInfo.this, (Player.EventListener) obj);
                }
            });
        }
        if (!(playbackInfo2.f14174f == playbackInfo.f14174f && playbackInfo2.f14181m == playbackInfo.f14181m)) {
            this.f13822i.m25608b(-1, new ListenerSet.Event() { // from class: c.b.a.a.x
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).mo7a(r0.f14181m, PlaybackInfo.this.f14174f);
                }
            });
        }
        if (playbackInfo2.f14174f != playbackInfo.f14174f) {
            this.f13822i.m25608b(5, new ListenerSet.Event() { // from class: c.b.a.a.p
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).onPlaybackStateChanged(PlaybackInfo.this.f14174f);
                }
            });
        }
        if (playbackInfo2.f14181m != playbackInfo.f14181m) {
            this.f13822i.m25608b(6, new ListenerSet.Event() { // from class: c.b.a.a.n
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    Player.EventListener eventListener = (Player.EventListener) obj;
                    eventListener.onPlayWhenReadyChanged(PlaybackInfo.this.f14181m, i2);
                }
            });
        }
        if (playbackInfo2.f14182n != playbackInfo.f14182n) {
            this.f13822i.m25608b(7, new ListenerSet.Event() { // from class: c.b.a.a.h
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).mo20a(PlaybackInfo.this.f14182n);
                }
            });
        }
        if (m30677c(playbackInfo2) != m30677c(playbackInfo)) {
            this.f13822i.m25608b(8, new ListenerSet.Event() { // from class: c.b.a.a.v
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).mo4b(ExoPlayerImpl.m30677c(PlaybackInfo.this));
                }
            });
        }
        if (!playbackInfo2.f14183o.equals(playbackInfo.f14183o)) {
            this.f13822i.m25608b(13, new ListenerSet.Event() { // from class: c.b.a.a.s
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                /* renamed from: a */
                public final void mo25605a(Object obj) {
                    ((Player.EventListener) obj).onPlaybackParametersChanged(PlaybackInfo.this.f14183o);
                }
            });
        }
        if (z) {
            this.f13822i.m25608b(-1, C0762D.f6544a);
        }
        m30717M();
        this.f13822i.m25615a();
        if (playbackInfo2.f14184p != playbackInfo.f14184p) {
            Iterator<ExoPlayer.AudioOffloadListener> it = this.f13823j.iterator();
            while (it.hasNext()) {
                it.next().mo30101d(playbackInfo.f14184p);
            }
        }
        if (playbackInfo2.f14185q != playbackInfo.f14185q) {
            Iterator<ExoPlayer.AudioOffloadListener> it2 = this.f13823j.iterator();
            while (it2.hasNext()) {
                it2.next().mo30103c(playbackInfo.f14185q);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m30714a(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.EventListener eventListener) {
        eventListener.mo5b(i);
        eventListener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    /* renamed from: a */
    public final Player.PositionInfo m30716a(int i, PlaybackInfo playbackInfo, int i2) {
        int i3;
        Object obj;
        int i4;
        long j;
        long j2;
        Timeline.Period period = new Timeline.Period();
        Object obj2 = null;
        if (!playbackInfo.f14170b.m30081c()) {
            Object obj3 = playbackInfo.f14171c.f16640a;
            playbackInfo.f14170b.mo30083a(obj3, period);
            int i5 = period.f14329d;
            i3 = playbackInfo.f14170b.mo27794a(obj3);
            obj2 = playbackInfo.f14170b.m30086a(i5, this.f13713a).f14342e;
            obj = obj3;
            i4 = i5;
        } else {
            i4 = i2;
            obj = null;
            i3 = -1;
        }
        if (i == 0) {
            j = period.f14331f + period.f14330e;
            if (playbackInfo.f14171c.m28177a()) {
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f14171c;
                j = period.m30078a(mediaPeriodId.f16641b, mediaPeriodId.f16642c);
                j2 = m30683b(playbackInfo);
            } else {
                if (playbackInfo.f14171c.f16644e != -1 && this.f13811D.f14171c.m28177a()) {
                    j = m30683b(this.f13811D);
                }
                j2 = j;
            }
        } else if (playbackInfo.f14171c.m28177a()) {
            j = playbackInfo.f14188t;
            j2 = m30683b(playbackInfo);
        } else {
            j = period.f14331f + playbackInfo.f14188t;
            j2 = j;
        }
        long b = C2980C.m30773b(j);
        long b2 = C2980C.m30773b(j2);
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f14171c;
        return new Player.PositionInfo(obj2, i4, obj, i3, b, b2, mediaPeriodId2.f16641b, mediaPeriodId2.f16642c);
    }

    /* renamed from: a */
    public final Pair<Boolean, Integer> m30705a(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z, int i, boolean z2) {
        Timeline timeline = playbackInfo2.f14170b;
        Timeline timeline2 = playbackInfo.f14170b;
        if (timeline2.m30081c() && timeline.m30081c()) {
            return new Pair<>(false, -1);
        }
        int i2 = 3;
        if (timeline2.m30081c() != timeline.m30081c()) {
            return new Pair<>(true, 3);
        }
        if (!timeline.m30086a(timeline.mo30083a(playbackInfo2.f14171c.f16640a, this.f13824k).f14329d, this.f13713a).f14342e.equals(timeline2.m30086a(timeline2.mo30083a(playbackInfo.f14171c.f16640a, this.f13824k).f14329d, this.f13713a).f14342e)) {
            if (z && i == 0) {
                i2 = 1;
            } else if (z && i == 1) {
                i2 = 2;
            } else if (!z2) {
                throw new IllegalStateException();
            }
            return new Pair<>(true, Integer.valueOf(i2));
        } else if (!z || i != 0 || playbackInfo2.f14171c.f16643d >= playbackInfo.f14171c.f16643d) {
            return new Pair<>(false, -1);
        } else {
            return new Pair<>(true, 0);
        }
    }

    /* renamed from: a */
    public final void m30692a(List<MediaSource> list, int i, long j, boolean z) {
        int i2;
        long j2;
        int J = m30720J();
        long currentPosition = getCurrentPosition();
        boolean z2 = true;
        this.f13834u++;
        if (!this.f13825l.isEmpty()) {
            m30680c(0, this.f13825l.size());
        }
        List<MediaSourceList.MediaSourceHolder> a = m30713a(0, list);
        Timeline H = m30722H();
        if (H.m30081c() || i < H.mo27793b()) {
            if (z) {
                i2 = H.mo28211a(this.f13833t);
                j2 = -9223372036854775807L;
            } else if (i == -1) {
                i2 = J;
                j2 = currentPosition;
            } else {
                i2 = i;
                j2 = j;
            }
            PlaybackInfo a2 = m30703a(this.f13811D, H, m30698a(H, i2, j2));
            int i3 = a2.f14174f;
            if (!(i2 == -1 || i3 == 1)) {
                i3 = (H.m30081c() || i2 >= H.mo27793b()) ? 4 : 2;
            }
            PlaybackInfo a3 = a2.m30296a(i3);
            this.f13821h.m30616a(a, i2, C2980C.m30775a(j2), this.f13839z);
            if (this.f13811D.f14171c.f16640a.equals(a3.f14171c.f16640a) || this.f13811D.f14170b.m30081c()) {
                z2 = false;
            }
            m30707a(a3, 0, 1, false, z2, 4, m30708a(a3), -1);
            return;
        }
        throw new IllegalSeekPositionException(H, i, j);
    }

    /* renamed from: a */
    public final List<MediaSourceList.MediaSourceHolder> m30713a(int i, List<MediaSource> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaSourceList.MediaSourceHolder mediaSourceHolder = new MediaSourceList.MediaSourceHolder(list.get(i2), this.f13826m);
            arrayList.add(mediaSourceHolder);
            this.f13825l.add(i2 + i, new MediaSourceHolderSnapshot(mediaSourceHolder.f14148b, mediaSourceHolder.f14147a.m28182i()));
        }
        this.f13839z = this.f13839z.mo27996b(i, arrayList.size());
        return arrayList;
    }

    /* renamed from: a */
    public final PlaybackInfo m30703a(PlaybackInfo playbackInfo, Timeline timeline, @Nullable Pair<Object, Long> pair) {
        TrackSelectorResult trackSelectorResult;
        MediaSource.MediaPeriodId mediaPeriodId;
        int i;
        long j;
        boolean z = false;
        Assertions.m25714a(timeline.m30081c() || pair != null);
        Timeline timeline2 = playbackInfo.f14170b;
        PlaybackInfo a = playbackInfo.m30293a(timeline);
        if (timeline.m30081c()) {
            MediaSource.MediaPeriodId a2 = PlaybackInfo.m30297a();
            long a3 = C2980C.m30775a(this.f13814G);
            PlaybackInfo a4 = a.m30291a(a2, a3, a3, a3, 0L, TrackGroupArray.f16880a, this.f13815b, ImmutableList.m18412o()).m30292a(a2);
            a4.f14186r = a4.f14188t;
            return a4;
        }
        Object obj = a.f14171c.f16640a;
        Util.m25335a(pair);
        boolean z2 = !obj.equals(pair.first);
        MediaSource.MediaPeriodId mediaPeriodId2 = z2 ? new MediaSource.MediaPeriodId(pair.first) : a.f14171c;
        long longValue = ((Long) pair.second).longValue();
        long a5 = C2980C.m30775a(mo30136t());
        if (!timeline2.m30081c()) {
            a5 -= timeline2.mo30083a(obj, this.f13824k).m30064f();
        }
        if (z2 || longValue < a5) {
            if (!mediaPeriodId2.m28177a()) {
                z = true;
            }
            Assertions.m25710b(z);
            TrackGroupArray trackGroupArray = z2 ? TrackGroupArray.f16880a : a.f14177i;
            if (z2) {
                mediaPeriodId = mediaPeriodId2;
                trackSelectorResult = this.f13815b;
            } else {
                mediaPeriodId = mediaPeriodId2;
                trackSelectorResult = a.f14178j;
            }
            PlaybackInfo a6 = a.m30291a(mediaPeriodId, longValue, longValue, longValue, 0L, trackGroupArray, trackSelectorResult, z2 ? ImmutableList.m18412o() : a.f14179k).m30292a(mediaPeriodId);
            a6.f14186r = longValue;
            return a6;
        }
        if (i == 0) {
            int a7 = timeline.mo27794a(a.f14180l.f16640a);
            if (a7 == -1 || timeline.m30088a(a7, this.f13824k).f14329d != timeline.mo30083a(mediaPeriodId2.f16640a, this.f13824k).f14329d) {
                timeline.mo30083a(mediaPeriodId2.f16640a, this.f13824k);
                if (mediaPeriodId2.m28177a()) {
                    j = this.f13824k.m30078a(mediaPeriodId2.f16641b, mediaPeriodId2.f16642c);
                } else {
                    j = this.f13824k.f14330e;
                }
                a = a.m30291a(mediaPeriodId2, a.f14188t, a.f14188t, a.f14173e, j - a.f14188t, a.f14177i, a.f14178j, a.f14179k).m30292a(mediaPeriodId2);
                a.f14186r = j;
            }
        } else {
            if (!mediaPeriodId2.m28177a()) {
                z = true;
            }
            Assertions.m25710b(z);
            long max = Math.max(0L, a.f14187s - (longValue - a5));
            long j2 = a.f14186r;
            if (a.f14180l.equals(a.f14171c)) {
                j2 = longValue + max;
            }
            a = a.m30291a(mediaPeriodId2, longValue, longValue, longValue, max, a.f14177i, a.f14178j, a.f14179k);
            a.f14186r = j2;
        }
        return a;
    }

    @Nullable
    /* renamed from: a */
    public final Pair<Object, Long> m30697a(Timeline timeline, Timeline timeline2) {
        long t = mo30136t();
        int i = -1;
        if (timeline.m30081c() || timeline2.m30081c()) {
            boolean z = !timeline.m30081c() && timeline2.m30081c();
            if (!z) {
                i = m30720J();
            }
            if (z) {
                t = -9223372036854775807L;
            }
            return m30698a(timeline2, i, t);
        }
        Pair<Object, Long> a = timeline.m30085a(this.f13713a, this.f13824k, mo30159g(), C2980C.m30775a(t));
        Util.m25335a(a);
        Object obj = a.first;
        if (timeline2.mo27794a(obj) != -1) {
            return a;
        }
        Object a2 = ExoPlayerImplInternal.m30634a(this.f13713a, this.f13824k, this.f13832s, this.f13833t, obj, timeline, timeline2);
        if (a2 == null) {
            return m30698a(timeline2, -1, -9223372036854775807L);
        }
        timeline2.mo30083a(a2, this.f13824k);
        int i2 = this.f13824k.f14329d;
        return m30698a(timeline2, i2, timeline2.m30086a(i2, this.f13713a).m30061b());
    }

    @Nullable
    /* renamed from: a */
    public final Pair<Object, Long> m30698a(Timeline timeline, int i, long j) {
        if (timeline.m30081c()) {
            this.f13812E = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f13814G = j;
            this.f13813F = 0;
            return null;
        }
        if (i == -1 || i >= timeline.mo27793b()) {
            i = timeline.mo28211a(this.f13833t);
            j = timeline.m30086a(i, this.f13713a).m30061b();
        }
        return timeline.m30085a(this.f13713a, this.f13824k, i, C2980C.m30775a(j));
    }

    /* renamed from: a */
    public final long m30696a(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j) {
        timeline.mo30083a(mediaPeriodId.f16640a, this.f13824k);
        return j + this.f13824k.m30064f();
    }
}
