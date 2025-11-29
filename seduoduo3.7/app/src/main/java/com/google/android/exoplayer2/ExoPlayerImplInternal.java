package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultMediaClock;
import com.google.android.exoplayer2.ExoPlayerImplInternal;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSourceList.MediaSourceListInfoRefreshListener, DefaultMediaClock.PlaybackParametersListener, PlayerMessage.Sender {

    /* renamed from: A */
    public boolean f13842A;

    /* renamed from: B */
    public boolean f13843B;

    /* renamed from: C */
    public boolean f13844C;

    /* renamed from: D */
    public int f13845D;

    /* renamed from: E */
    public boolean f13846E;

    /* renamed from: F */
    public boolean f13847F;

    /* renamed from: G */
    public boolean f13848G;

    /* renamed from: H */
    public boolean f13849H;

    /* renamed from: I */
    public int f13850I;
    @Nullable

    /* renamed from: J */
    public SeekPosition f13851J;

    /* renamed from: K */
    public long f13852K;

    /* renamed from: L */
    public int f13853L;

    /* renamed from: M */
    public boolean f13854M;
    @Nullable

    /* renamed from: N */
    public ExoPlaybackException f13855N;

    /* renamed from: O */
    public long f13856O;

    /* renamed from: a */
    public final Renderer[] f13857a;

    /* renamed from: b */
    public final RendererCapabilities[] f13858b;

    /* renamed from: c */
    public final TrackSelector f13859c;

    /* renamed from: d */
    public final TrackSelectorResult f13860d;

    /* renamed from: e */
    public final LoadControl f13861e;

    /* renamed from: f */
    public final BandwidthMeter f13862f;

    /* renamed from: g */
    public final HandlerWrapper f13863g;

    /* renamed from: h */
    public final HandlerThread f13864h;

    /* renamed from: i */
    public final Looper f13865i;

    /* renamed from: j */
    public final Timeline.Window f13866j;

    /* renamed from: k */
    public final Timeline.Period f13867k;

    /* renamed from: l */
    public final long f13868l;

    /* renamed from: m */
    public final boolean f13869m;

    /* renamed from: n */
    public final DefaultMediaClock f13870n;

    /* renamed from: o */
    public final ArrayList<PendingMessageInfo> f13871o;

    /* renamed from: p */
    public final Clock f13872p;

    /* renamed from: q */
    public final PlaybackInfoUpdateListener f13873q;

    /* renamed from: r */
    public final MediaPeriodQueue f13874r;

    /* renamed from: s */
    public final MediaSourceList f13875s;

    /* renamed from: t */
    public final LivePlaybackSpeedControl f13876t;

    /* renamed from: u */
    public final long f13877u;

    /* renamed from: v */
    public SeekParameters f13878v;

    /* renamed from: w */
    public PlaybackInfo f13879w;

    /* renamed from: x */
    public PlaybackInfoUpdate f13880x;

    /* renamed from: y */
    public boolean f13881y;

    /* renamed from: z */
    public boolean f13882z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MediaSourceListUpdateMessage {

        /* renamed from: a */
        public final List<MediaSourceList.MediaSourceHolder> f13883a;

        /* renamed from: b */
        public final ShuffleOrder f13884b;

        /* renamed from: c */
        public final int f13885c;

        /* renamed from: d */
        public final long f13886d;

        public MediaSourceListUpdateMessage(List<MediaSourceList.MediaSourceHolder> list, ShuffleOrder shuffleOrder, int i, long j) {
            this.f13883a = list;
            this.f13884b = shuffleOrder;
            this.f13885c = i;
            this.f13886d = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class MoveMediaItemsMessage {

        /* renamed from: a */
        public final int f13887a;

        /* renamed from: b */
        public final int f13888b;

        /* renamed from: c */
        public final int f13889c;

        /* renamed from: d */
        public final ShuffleOrder f13890d;
    }

    /* loaded from: classes.dex */
    public static final class PlaybackInfoUpdate {

        /* renamed from: a */
        public boolean f13895a;

        /* renamed from: b */
        public PlaybackInfo f13896b;

        /* renamed from: c */
        public int f13897c;

        /* renamed from: d */
        public boolean f13898d;

        /* renamed from: e */
        public int f13899e;

        /* renamed from: f */
        public boolean f13900f;

        /* renamed from: g */
        public int f13901g;

        public PlaybackInfoUpdate(PlaybackInfo playbackInfo) {
            this.f13896b = playbackInfo;
        }

        /* renamed from: b */
        public void m30547b(int i) {
            this.f13895a = true;
            this.f13900f = true;
            this.f13901g = i;
        }

        /* renamed from: c */
        public void m30546c(int i) {
            boolean z = true;
            if (!this.f13898d || this.f13899e == 5) {
                this.f13895a = true;
                this.f13898d = true;
                this.f13899e = i;
                return;
            }
            if (i != 5) {
                z = false;
            }
            Assertions.m25714a(z);
        }

        /* renamed from: a */
        public void m30550a(int i) {
            this.f13895a |= i > 0;
            this.f13897c += i;
        }

        /* renamed from: a */
        public void m30548a(PlaybackInfo playbackInfo) {
            this.f13895a |= this.f13896b != playbackInfo;
            this.f13896b = playbackInfo;
        }
    }

    /* loaded from: classes.dex */
    public interface PlaybackInfoUpdateListener {
        /* renamed from: a */
        void mo30545a(PlaybackInfoUpdate playbackInfoUpdate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PositionUpdateForPlaylistChange {

        /* renamed from: a */
        public final MediaSource.MediaPeriodId f13902a;

        /* renamed from: b */
        public final long f13903b;

        /* renamed from: c */
        public final long f13904c;

        /* renamed from: d */
        public final boolean f13905d;

        /* renamed from: e */
        public final boolean f13906e;

        /* renamed from: f */
        public final boolean f13907f;

        public PositionUpdateForPlaylistChange(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f13902a = mediaPeriodId;
            this.f13903b = j;
            this.f13904c = j2;
            this.f13905d = z;
            this.f13906e = z2;
            this.f13907f = z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class SeekPosition {

        /* renamed from: a */
        public final Timeline f13908a;

        /* renamed from: b */
        public final int f13909b;

        /* renamed from: c */
        public final long f13910c;

        public SeekPosition(Timeline timeline, int i, long j) {
            this.f13908a = timeline;
            this.f13909b = i;
            this.f13910c = j;
        }
    }

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, BandwidthMeter bandwidthMeter, int i, boolean z, @Nullable AnalyticsCollector analyticsCollector, SeekParameters seekParameters, LivePlaybackSpeedControl livePlaybackSpeedControl, long j, boolean z2, Looper looper, Clock clock, PlaybackInfoUpdateListener playbackInfoUpdateListener) {
        this.f13873q = playbackInfoUpdateListener;
        this.f13857a = rendererArr;
        this.f13859c = trackSelector;
        this.f13860d = trackSelectorResult;
        this.f13861e = loadControl;
        this.f13862f = bandwidthMeter;
        this.f13845D = i;
        this.f13846E = z;
        this.f13878v = seekParameters;
        this.f13876t = livePlaybackSpeedControl;
        this.f13877u = j;
        this.f13856O = j;
        this.f13882z = z2;
        this.f13872p = clock;
        this.f13868l = loadControl.mo30463b();
        this.f13869m = loadControl.mo30467a();
        this.f13879w = PlaybackInfo.m30290a(trackSelectorResult);
        this.f13880x = new PlaybackInfoUpdate(this.f13879w);
        this.f13858b = new RendererCapabilities[rendererArr.length];
        for (int i2 = 0; i2 < rendererArr.length; i2++) {
            rendererArr[i2].setIndex(i2);
            this.f13858b[i2] = rendererArr[i2].mo30244j();
        }
        this.f13870n = new DefaultMediaClock(this, clock);
        this.f13871o = new ArrayList<>();
        this.f13866j = new Timeline.Window();
        this.f13867k = new Timeline.Period();
        trackSelector.m26498a(this, bandwidthMeter);
        this.f13854M = true;
        Handler handler = new Handler(looper);
        this.f13874r = new MediaPeriodQueue(analyticsCollector, handler);
        this.f13875s = new MediaSourceList(this, analyticsCollector, handler);
        this.f13864h = new HandlerThread("ExoPlayer:Playback", -16);
        this.f13864h.start();
        this.f13865i = this.f13864h.getLooper();
        this.f13863g = clock.mo25417a(this.f13865i, this);
    }

    /* renamed from: A */
    public final boolean m30666A() throws ExoPlaybackException {
        MediaPeriodHolder f = this.f13874r.m30348f();
        TrackSelectorResult i = f.m30383i();
        int i2 = 0;
        boolean z = false;
        while (true) {
            Renderer[] rendererArr = this.f13857a;
            if (i2 >= rendererArr.length) {
                return !z;
            }
            Renderer renderer = rendererArr[i2];
            if (m30592c(renderer)) {
                boolean z2 = renderer.mo30249e() != f.f14096c[i2];
                if (!i.m26493a(i2) || z2) {
                    if (!renderer.mo30245i()) {
                        renderer.mo30251a(m30618a(i.f18583c[i2]), f.f14096c[i2], f.m30385g(), f.m30386f());
                    } else if (renderer.mo25063c()) {
                        m30637a(renderer);
                    } else {
                        z = true;
                    }
                }
            }
            i2++;
        }
    }

    /* renamed from: B */
    public final void m30665B() throws ExoPlaybackException {
        float f = this.f13870n.mo25424a().f14191c;
        MediaPeriodHolder f2 = this.f13874r.m30348f();
        boolean z = true;
        for (MediaPeriodHolder e = this.f13874r.m30349e(); e != null && e.f14097d; e = e.m30390d()) {
            TrackSelectorResult b = e.m30395b(f, this.f13879w.f14170b);
            if (!b.m26492a(e.m30383i())) {
                if (z) {
                    MediaPeriodHolder e2 = this.f13874r.m30349e();
                    boolean a = this.f13874r.m30373a(e2);
                    boolean[] zArr = new boolean[this.f13857a.length];
                    long a2 = e2.m30398a(b, this.f13879w.f14188t, a, zArr);
                    PlaybackInfo playbackInfo = this.f13879w;
                    boolean z2 = (playbackInfo.f14174f == 4 || a2 == playbackInfo.f14188t) ? false : true;
                    PlaybackInfo playbackInfo2 = this.f13879w;
                    this.f13879w = m30623a(playbackInfo2.f14171c, a2, playbackInfo2.f14172d, playbackInfo2.f14173e, z2, 5);
                    if (z2) {
                        m30595c(a2);
                    }
                    boolean[] zArr2 = new boolean[this.f13857a.length];
                    int i = 0;
                    while (true) {
                        Renderer[] rendererArr = this.f13857a;
                        if (i >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i];
                        zArr2[i] = m30592c(renderer);
                        SampleStream sampleStream = e2.f14096c[i];
                        if (zArr2[i]) {
                            if (sampleStream != renderer.mo30249e()) {
                                m30637a(renderer);
                            } else if (zArr[i]) {
                                renderer.mo30253a(this.f13852K);
                            }
                        }
                        i++;
                    }
                    m30608a(zArr2);
                } else {
                    this.f13874r.m30373a(e);
                    if (e.f14097d) {
                        e.m30399a(b, Math.max(e.f14099f.f14110b, e.m30389d(this.f13852K)), false);
                    }
                }
                m30615a(true);
                if (this.f13879w.f14174f != 4) {
                    m30569n();
                    m30655L();
                    this.f13863g.mo25401c(2);
                    return;
                }
                return;
            }
            if (e == f2) {
                z = false;
            }
        }
    }

    /* renamed from: C */
    public final void m30664C() {
        MediaPeriodHolder e = this.f13874r.m30349e();
        this.f13842A = e != null && e.f14099f.f14115g && this.f13882z;
    }

    /* renamed from: D */
    public final boolean m30663D() {
        MediaPeriodHolder e;
        MediaPeriodHolder d;
        return m30661F() && !this.f13842A && (e = this.f13874r.m30349e()) != null && (d = e.m30390d()) != null && this.f13852K >= d.m30385g() && d.f14100g;
    }

    /* renamed from: E */
    public final boolean m30662E() {
        long j;
        if (!m30572k()) {
            return false;
        }
        MediaPeriodHolder d = this.f13874r.m30350d();
        long b = m30605b(d.m30388e());
        if (d == this.f13874r.m30349e()) {
            j = d.m30389d(this.f13852K);
        } else {
            j = d.m30389d(this.f13852K) - d.f14099f.f14110b;
        }
        return this.f13861e.mo30465a(j, b, this.f13870n.mo25424a().f14191c);
    }

    /* renamed from: F */
    public final boolean m30661F() {
        PlaybackInfo playbackInfo = this.f13879w;
        return playbackInfo.f14181m && playbackInfo.f14182n == 0;
    }

    /* renamed from: G */
    public final void m30660G() throws ExoPlaybackException {
        Renderer[] rendererArr;
        this.f13843B = false;
        this.f13870n.m30742b();
        for (Renderer renderer : this.f13857a) {
            if (m30592c(renderer)) {
                renderer.start();
            }
        }
    }

    /* renamed from: H */
    public void m30659H() {
        this.f13863g.mo25413a(6).mo25399a();
    }

    /* renamed from: I */
    public final void m30658I() throws ExoPlaybackException {
        Renderer[] rendererArr;
        this.f13870n.m30739c();
        for (Renderer renderer : this.f13857a) {
            if (m30592c(renderer)) {
                m30601b(renderer);
            }
        }
    }

    /* renamed from: J */
    public final void m30657J() {
        MediaPeriodHolder d = this.f13874r.m30350d();
        boolean z = this.f13844C || (d != null && d.f14094a.isLoading());
        PlaybackInfo playbackInfo = this.f13879w;
        if (z != playbackInfo.f14176h) {
            this.f13879w = playbackInfo.m30289a(z);
        }
    }

    /* renamed from: K */
    public final void m30656K() throws ExoPlaybackException, IOException {
        if (!this.f13879w.f14170b.m30081c() && this.f13875s.m30319d()) {
            m30567p();
            m30565r();
            m30564s();
            m30566q();
        }
    }

    /* renamed from: L */
    public final void m30655L() throws ExoPlaybackException {
        MediaPeriodHolder e = this.f13874r.m30349e();
        if (e != null) {
            long d = e.f14097d ? e.f14094a.mo27020d() : -9223372036854775807L;
            if (d != -9223372036854775807L) {
                m30595c(d);
                if (d != this.f13879w.f14188t) {
                    PlaybackInfo playbackInfo = this.f13879w;
                    this.f13879w = m30623a(playbackInfo.f14171c, d, playbackInfo.f14172d, d, true, 5);
                }
            } else {
                this.f13852K = this.f13870n.m30740b(e != this.f13874r.m30348f());
                long d2 = e.m30389d(this.f13852K);
                m30604b(this.f13879w.f14188t, d2);
                this.f13879w.f14188t = d2;
            }
            this.f13879w.f14186r = this.f13874r.m30350d().m30392c();
            this.f13879w.f14187s = m30574i();
            PlaybackInfo playbackInfo2 = this.f13879w;
            if (playbackInfo2.f14181m && playbackInfo2.f14174f == 3 && m30627a(playbackInfo2.f14170b, playbackInfo2.f14171c) && this.f13879w.f14183o.f14191c == 1.0f) {
                float a = this.f13876t.mo30470a(m30581f(), m30574i());
                if (this.f13870n.mo25424a().f14191c != a) {
                    this.f13870n.mo25422a(this.f13879w.f14183o.m30285a(a));
                    m30639a(this.f13879w.f14183o, this.f13870n.mo25424a().f14191c, false, false);
                }
            }
        }
    }

    /* renamed from: b */
    public void m30606b(int i, int i2, ShuffleOrder shuffleOrder) {
        this.f13863g.mo25410a(20, i, i2, shuffleOrder).mo25399a();
    }

    /* renamed from: c */
    public final void m30596c(int i) {
        PlaybackInfo playbackInfo = this.f13879w;
        if (playbackInfo.f14174f != i) {
            this.f13879w = playbackInfo.m30296a(i);
        }
    }

    /* renamed from: d */
    public void mo27029a(MediaPeriod mediaPeriod) {
        this.f13863g.mo25408a(9, mediaPeriod).mo25399a();
    }

    /* renamed from: e */
    public final void m30582e(boolean z) throws ExoPlaybackException {
        this.f13882z = z;
        m30664C();
        if (this.f13842A && this.f13874r.m30348f() != this.f13874r.m30349e()) {
            m30590c(true);
            m30615a(false);
        }
    }

    /* renamed from: f */
    public void m30579f(boolean z) {
        this.f13863g.mo25411a(12, z ? 1 : 0, 0).mo25399a();
    }

    /* renamed from: g */
    public final void m30577g(boolean z) throws ExoPlaybackException {
        this.f13846E = z;
        if (!this.f13874r.m30357a(this.f13879w.f14170b, z)) {
            m30590c(true);
        }
        m30615a(false);
    }

    /* renamed from: h */
    public Looper m30576h() {
        return this.f13865i;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        MediaPeriodHolder f;
        try {
            switch (message.what) {
                case 0:
                    m30559x();
                    break;
                case 1:
                    m30613a(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m30589d();
                    break;
                case 3:
                    m30644a((SeekPosition) message.obj);
                    break;
                case 4:
                    m30603b((PlaybackParameters) message.obj);
                    break;
                case 5:
                    m30600b((SeekParameters) message.obj);
                    break;
                case 6:
                    m30611a(false, true);
                    break;
                case 7:
                    m30557z();
                    return true;
                case 8:
                    m30591c((MediaPeriod) message.obj);
                    break;
                case 9:
                    m30599b((MediaPeriod) message.obj);
                    break;
                case 10:
                    m30665B();
                    break;
                case 11:
                    m30607b(message.arg1);
                    break;
                case 12:
                    m30577g(message.arg1 != 0);
                    break;
                case 13:
                    m30612a(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m30587d((PlayerMessage) message.obj);
                    break;
                case 15:
                    m30580f((PlayerMessage) message.obj);
                    break;
                case 16:
                    m30638a((PlaybackParameters) message.obj, false);
                    break;
                case 17:
                    m30648a((MediaSourceListUpdateMessage) message.obj);
                    break;
                case 18:
                    m30647a((MediaSourceListUpdateMessage) message.obj, message.arg1);
                    break;
                case 19:
                    m30646a((MoveMediaItemsMessage) message.obj);
                    break;
                case 20:
                    m30652a(message.arg1, message.arg2, (ShuffleOrder) message.obj);
                    break;
                case 21:
                    m30620a((ShuffleOrder) message.obj);
                    break;
                case 22:
                    m30563t();
                    break;
                case 23:
                    m30582e(message.arg1 != 0);
                    break;
                case 24:
                    m30585d(message.arg1 == 1);
                    break;
                case 25:
                    m30597c();
                    break;
                default:
                    return false;
            }
            m30568o();
        } catch (ExoPlaybackException e) {
            e = e;
            if (e.f13799b == 1 && (f = this.f13874r.m30348f()) != null) {
                e = e.m30728a(f.f14099f.f14109a);
            }
            if (!e.f13806i || this.f13855N != null) {
                ExoPlaybackException exoPlaybackException = this.f13855N;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f13855N;
                }
                Log.m25599a("ExoPlayerImplInternal", "Playback error", e);
                m30611a(true, false);
                this.f13879w = this.f13879w.m30295a(e);
            } else {
                Log.m25595b("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.f13855N = e;
                HandlerWrapper handlerWrapper = this.f13863g;
                handlerWrapper.mo25407a(handlerWrapper.mo25408a(25, e));
            }
            m30568o();
        } catch (IOException e2) {
            ExoPlaybackException a = ExoPlaybackException.m30727a(e2);
            MediaPeriodHolder e3 = this.f13874r.m30349e();
            if (e3 != null) {
                a = a.m30728a(e3.f14099f.f14109a);
            }
            Log.m25599a("ExoPlayerImplInternal", "Playback error", a);
            m30611a(false, false);
            this.f13879w = this.f13879w.m30295a(a);
            m30568o();
        } catch (RuntimeException e4) {
            ExoPlaybackException a2 = ExoPlaybackException.m30725a(e4);
            Log.m25599a("ExoPlayerImplInternal", "Playback error", a2);
            m30611a(true, false);
            this.f13879w = this.f13879w.m30295a(a2);
            m30568o();
        }
        return true;
    }

    /* renamed from: i */
    public final long m30574i() {
        return m30605b(this.f13879w.f14186r);
    }

    /* renamed from: j */
    public final boolean m30573j() {
        MediaPeriodHolder f = this.f13874r.m30348f();
        if (!f.f14097d) {
            return false;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.f13857a;
            if (i >= rendererArr.length) {
                return true;
            }
            Renderer renderer = rendererArr[i];
            SampleStream sampleStream = f.f14096c[i];
            if (renderer.mo30249e() != sampleStream || (sampleStream != null && !renderer.mo30248f())) {
                break;
            }
            i++;
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m30572k() {
        MediaPeriodHolder d = this.f13874r.m30350d();
        return (d == null || d.m30388e() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: l */
    public final boolean m30571l() {
        MediaPeriodHolder e = this.f13874r.m30349e();
        long j = e.f14099f.f14113e;
        return e.f14097d && (j == -9223372036854775807L || this.f13879w.f14188t < j || !m30661F());
    }

    /* renamed from: m */
    public /* synthetic */ Boolean m30570m() {
        return Boolean.valueOf(this.f13881y);
    }

    /* renamed from: n */
    public final void m30569n() {
        this.f13844C = m30662E();
        if (this.f13844C) {
            this.f13874r.m30350d().m30403a(this.f13852K);
        }
        m30657J();
    }

    /* renamed from: o */
    public final void m30568o() {
        this.f13880x.m30548a(this.f13879w);
        if (this.f13880x.f13895a) {
            this.f13873q.mo30545a(this.f13880x);
            this.f13880x = new PlaybackInfoUpdate(this.f13879w);
        }
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.PlaybackParametersListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.f13863g.mo25408a(16, playbackParameters).mo25399a();
    }

    /* renamed from: p */
    public final void m30567p() throws ExoPlaybackException {
        MediaPeriodInfo a;
        this.f13874r.m30376a(this.f13852K);
        if (this.f13874r.m30346h() && (a = this.f13874r.m30374a(this.f13852K, this.f13879w)) != null) {
            MediaPeriodHolder a2 = this.f13874r.m30353a(this.f13858b, this.f13859c, this.f13861e.mo30462c(), this.f13875s, a, this.f13860d);
            a2.f14094a.mo27030a(this, a.f14110b);
            if (this.f13874r.m30349e() == a2) {
                m30595c(a2.m30385g());
            }
            m30615a(false);
        }
        if (this.f13844C) {
            this.f13844C = m30572k();
            m30657J();
            return;
        }
        m30569n();
    }

    /* renamed from: q */
    public final void m30566q() throws ExoPlaybackException {
        boolean z = false;
        while (m30663D()) {
            if (z) {
                m30568o();
            }
            MediaPeriodHolder e = this.f13874r.m30349e();
            MediaPeriodHolder a = this.f13874r.m30377a();
            MediaPeriodInfo mediaPeriodInfo = a.f14099f;
            MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f14109a;
            long j = mediaPeriodInfo.f14110b;
            this.f13879w = m30623a(mediaPeriodId, j, mediaPeriodInfo.f14111c, j, true, 0);
            Timeline timeline = this.f13879w.f14170b;
            m30626a(timeline, a.f14099f.f14109a, timeline, e.f14099f.f14109a, -9223372036854775807L);
            m30664C();
            m30655L();
            z = true;
        }
    }

    /* renamed from: r */
    public final void m30565r() {
        MediaPeriodHolder f = this.f13874r.m30348f();
        if (f != null) {
            int i = 0;
            if (f.m30390d() == null || this.f13842A) {
                if (f.f14099f.f14116h || this.f13842A) {
                    while (true) {
                        Renderer[] rendererArr = this.f13857a;
                        if (i < rendererArr.length) {
                            Renderer renderer = rendererArr[i];
                            SampleStream sampleStream = f.f14096c[i];
                            if (sampleStream != null && renderer.mo30249e() == sampleStream && renderer.mo30248f()) {
                                long j = f.f14099f.f14113e;
                                m30636a(renderer, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : f.m30386f() + f.f14099f.f14113e);
                            }
                            i++;
                        } else {
                            return;
                        }
                    }
                }
            } else if (m30573j()) {
                if (f.m30390d().f14097d || this.f13852K >= f.m30390d().m30385g()) {
                    TrackSelectorResult i2 = f.m30383i();
                    MediaPeriodHolder b = this.f13874r.m30352b();
                    TrackSelectorResult i3 = b.m30383i();
                    if (!b.f14097d || b.f14094a.mo27020d() == -9223372036854775807L) {
                        for (int i4 = 0; i4 < this.f13857a.length; i4++) {
                            boolean a = i2.m26493a(i4);
                            boolean a2 = i3.m26493a(i4);
                            if (a && !this.f13857a[i4].mo30245i()) {
                                boolean z = this.f13858b[i4].getTrackType() == 7;
                                RendererConfiguration rendererConfiguration = i2.f18582b[i4];
                                RendererConfiguration rendererConfiguration2 = i3.f18582b[i4];
                                if (!a2 || !rendererConfiguration2.equals(rendererConfiguration) || z) {
                                    m30636a(this.f13857a[i4], b.m30385g());
                                }
                            }
                        }
                        return;
                    }
                    m30588d(b.m30385g());
                }
            }
        }
    }

    /* renamed from: s */
    public final void m30564s() throws ExoPlaybackException {
        MediaPeriodHolder f = this.f13874r.m30348f();
        if (f != null && this.f13874r.m30349e() != f && !f.f14100g && m30666A()) {
            m30584e();
        }
    }

    /* renamed from: t */
    public final void m30563t() throws ExoPlaybackException {
        m30624a(this.f13875s.m30345a(), true);
    }

    /* renamed from: u */
    public final void m30562u() {
        ExoTrackSelection[] exoTrackSelectionArr;
        for (MediaPeriodHolder e = this.f13874r.m30349e(); e != null; e = e.m30390d()) {
            for (ExoTrackSelection exoTrackSelection : e.m30383i().f18583c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo26537c();
                }
            }
        }
    }

    /* renamed from: v */
    public final void m30561v() {
        ExoTrackSelection[] exoTrackSelectionArr;
        for (MediaPeriodHolder e = this.f13874r.m30349e(); e != null; e = e.m30390d()) {
            for (ExoTrackSelection exoTrackSelection : e.m30383i().f18583c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo26532j();
                }
            }
        }
    }

    /* renamed from: w */
    public void m30560w() {
        this.f13863g.mo25413a(0).mo25399a();
    }

    /* renamed from: x */
    public final void m30559x() {
        this.f13880x.m30550a(1);
        m30610a(false, false, false, true);
        this.f13861e.onPrepared();
        m30596c(this.f13879w.f14170b.m30081c() ? 4 : 2);
        this.f13875s.m30331a(this.f13862f.mo25982b());
        this.f13863g.mo25401c(2);
    }

    /* renamed from: y */
    public synchronized boolean m30558y() {
        if (!this.f13881y && this.f13864h.isAlive()) {
            this.f13863g.mo25401c(7);
            m30617a(new Supplier() { // from class: c.b.a.a.A
                @Override // com.google.common.base.Supplier
                public final Object get() {
                    return ExoPlayerImplInternal.this.m30570m();
                }
            }, this.f13877u);
            return this.f13881y;
        }
        return true;
    }

    /* renamed from: z */
    public final void m30557z() {
        m30610a(true, false, true, false);
        this.f13861e.mo30460e();
        m30596c(1);
        this.f13864h.quit();
        synchronized (this) {
            this.f13881y = true;
            notifyAll();
        }
    }

    /* renamed from: d */
    public final void m30585d(boolean z) {
        if (z != this.f13849H) {
            this.f13849H = z;
            int i = this.f13879w.f14174f;
            if (z || i == 4 || i == 1) {
                this.f13879w = this.f13879w.m30287b(z);
            } else {
                this.f13863g.mo25401c(2);
            }
        }
    }

    /* renamed from: f */
    public final long m30581f() {
        PlaybackInfo playbackInfo = this.f13879w;
        return m30625a(playbackInfo.f14170b, playbackInfo.f14171c.f16640a, playbackInfo.f14188t);
    }

    /* renamed from: h */
    public final boolean m30575h(boolean z) {
        if (this.f13850I == 0) {
            return m30571l();
        }
        if (!z) {
            return false;
        }
        PlaybackInfo playbackInfo = this.f13879w;
        if (!playbackInfo.f14176h) {
            return true;
        }
        long a = m30627a(playbackInfo.f14170b, this.f13874r.m30349e().f14099f.f14109a) ? this.f13876t.mo30472a() : -9223372036854775807L;
        MediaPeriodHolder d = this.f13874r.m30350d();
        return (d.m30382j() && d.f14099f.f14116h) || (d.f14099f.f14109a.m28177a() && !d.f14097d) || this.f13861e.mo30466a(m30574i(), this.f13870n.mo25424a().f14191c, this.f13843B, a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {

        /* renamed from: a */
        public final PlayerMessage f13891a;

        /* renamed from: b */
        public int f13892b;

        /* renamed from: c */
        public long f13893c;
        @Nullable

        /* renamed from: d */
        public Object f13894d;

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.f13891a = playerMessage;
        }

        /* renamed from: a */
        public void m30552a(int i, long j, Object obj) {
            this.f13892b = i;
            this.f13893c = j;
            this.f13894d = obj;
        }

        /* renamed from: a */
        public int compareTo(PendingMessageInfo pendingMessageInfo) {
            if ((this.f13894d == null) != (pendingMessageInfo.f13894d == null)) {
                return this.f13894d != null ? -1 : 1;
            }
            if (this.f13894d == null) {
                return 0;
            }
            int i = this.f13892b - pendingMessageInfo.f13892b;
            return i != 0 ? i : Util.m25303b(this.f13893c, pendingMessageInfo.f13893c);
        }
    }

    /* renamed from: c */
    public final void m30590c(boolean z) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.f13874r.m30349e().f14099f.f14109a;
        long a = m30621a(mediaPeriodId, this.f13879w.f14188t, true, false);
        if (a != this.f13879w.f14188t) {
            PlaybackInfo playbackInfo = this.f13879w;
            this.f13879w = m30623a(mediaPeriodId, a, playbackInfo.f14172d, playbackInfo.f14173e, z, 5);
        }
    }

    /* renamed from: f */
    public final void m30580f(final PlayerMessage playerMessage) {
        Looper b = playerMessage.m30264b();
        if (!b.getThread().isAlive()) {
            Log.m25592d("TAG", "Trying to send message on a dead thread.");
            playerMessage.m30265a(false);
            return;
        }
        this.f13872p.mo25417a(b, null).mo25404a(new Runnable() { // from class: c.b.a.a.B
            @Override // java.lang.Runnable
            public final void run() {
                ExoPlayerImplInternal.this.m30593c(playerMessage);
            }
        });
    }

    /* renamed from: a */
    public void m30650a(long j) {
        this.f13856O = j;
    }

    @Override // com.google.android.exoplayer2.MediaSourceList.MediaSourceListInfoRefreshListener
    /* renamed from: b */
    public void mo30312b() {
        this.f13863g.mo25401c(22);
    }

    /* renamed from: a */
    public void m30614a(boolean z, int i) {
        this.f13863g.mo25411a(1, z ? 1 : 0, i).mo25399a();
    }

    /* renamed from: b */
    public final void m30598b(boolean z) {
        ExoTrackSelection[] exoTrackSelectionArr;
        for (MediaPeriodHolder e = this.f13874r.m30349e(); e != null; e = e.m30390d()) {
            for (ExoTrackSelection exoTrackSelection : e.m30383i().f18583c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo26538a(z);
                }
            }
        }
    }

    /* renamed from: g */
    public final long m30578g() {
        MediaPeriodHolder f = this.f13874r.m30348f();
        if (f == null) {
            return 0L;
        }
        long f2 = f.m30386f();
        if (!f.f14097d) {
            return f2;
        }
        int i = 0;
        while (true) {
            Renderer[] rendererArr = this.f13857a;
            if (i >= rendererArr.length) {
                return f2;
            }
            if (m30592c(rendererArr[i]) && this.f13857a[i].mo30249e() == f.f14096c[i]) {
                long l = this.f13857a[i].mo30243l();
                if (l == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                f2 = Math.max(l, f2);
            }
            i++;
        }
    }

    /* renamed from: e */
    public final void m30583e(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.m30264b() == this.f13865i) {
            m30602b(playerMessage);
            int i = this.f13879w.f14174f;
            if (i == 3 || i == 2) {
                this.f13863g.mo25401c(2);
                return;
            }
            return;
        }
        this.f13863g.mo25408a(15, playerMessage).mo25399a();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01c3  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m30589d() throws com.google.android.exoplayer2.ExoPlaybackException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m30589d():void");
    }

    /* renamed from: a */
    public void m30653a(int i) {
        this.f13863g.mo25411a(11, i, 0).mo25399a();
    }

    /* renamed from: a */
    public void m30632a(Timeline timeline, int i, long j) {
        this.f13863g.mo25408a(3, new SeekPosition(timeline, i, j)).mo25399a();
    }

    /* renamed from: b */
    public final void m30607b(int i) throws ExoPlaybackException {
        this.f13845D = i;
        if (!this.f13874r.m30369a(this.f13879w.f14170b, i)) {
            m30590c(true);
        }
        m30615a(false);
    }

    /* renamed from: c */
    public final void m30597c() throws ExoPlaybackException {
        m30590c(true);
    }

    /* renamed from: c */
    public final void m30594c(long j, long j2) {
        this.f13863g.mo25400d(2);
        this.f13863g.mo25409a(2, j + j2);
    }

    /* renamed from: e */
    public final void m30584e() throws ExoPlaybackException {
        m30608a(new boolean[this.f13857a.length]);
    }

    /* renamed from: a */
    public void m30640a(PlaybackParameters playbackParameters) {
        this.f13863g.mo25408a(4, playbackParameters).mo25399a();
    }

    /* renamed from: c */
    public final void m30595c(long j) throws ExoPlaybackException {
        Renderer[] rendererArr;
        MediaPeriodHolder e = this.f13874r.m30349e();
        if (e != null) {
            j = e.m30387e(j);
        }
        this.f13852K = j;
        this.f13870n.m30745a(this.f13852K);
        for (Renderer renderer : this.f13857a) {
            if (m30592c(renderer)) {
                renderer.mo30253a(this.f13852K);
            }
        }
        m30562u();
    }

    /* renamed from: a */
    public void m30635a(SeekParameters seekParameters) {
        this.f13863g.mo25408a(5, seekParameters).mo25399a();
    }

    /* renamed from: b */
    public final void m30603b(PlaybackParameters playbackParameters) throws ExoPlaybackException {
        this.f13870n.mo25422a(playbackParameters);
        m30638a(this.f13870n.mo25424a(), true);
    }

    /* renamed from: a */
    public void m30616a(List<MediaSourceList.MediaSourceHolder> list, int i, long j, ShuffleOrder shuffleOrder) {
        this.f13863g.mo25408a(17, new MediaSourceListUpdateMessage(list, shuffleOrder, i, j)).mo25399a();
    }

    /* renamed from: b */
    public final void m30600b(SeekParameters seekParameters) {
        this.f13878v = seekParameters;
    }

    /* renamed from: b */
    public final void m30602b(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (!playerMessage.m30257i()) {
            try {
                playerMessage.m30261e().mo25070a(playerMessage.m30259g(), playerMessage.m30263c());
            } finally {
                playerMessage.m30265a(true);
            }
        }
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Sender
    /* renamed from: a */
    public synchronized void mo30255a(PlayerMessage playerMessage) {
        if (!this.f13881y && this.f13864h.isAlive()) {
            this.f13863g.mo25408a(14, playerMessage).mo25399a();
            return;
        }
        Log.m25592d("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        playerMessage.m30265a(false);
    }

    /* renamed from: c */
    public /* synthetic */ void m30593c(PlayerMessage playerMessage) {
        try {
            m30602b(playerMessage);
        } catch (ExoPlaybackException e) {
            Log.m25599a("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[LOOP:1: B:26:0x0074->B:36:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0044 -> B:13:0x0045). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0073 -> B:26:0x0074). Please submit an issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m30604b(long r8, long r10) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m30604b(long, long):void");
    }

    /* renamed from: c */
    public final void m30591c(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        if (this.f13874r.m30356a(mediaPeriod)) {
            MediaPeriodHolder d = this.f13874r.m30350d();
            d.m30404a(this.f13870n.mo25424a().f14191c, this.f13879w.f14170b);
            m30619a(d.m30384h(), d.m30383i());
            if (d == this.f13874r.m30349e()) {
                m30595c(d.f14099f.f14110b);
                m30584e();
                PlaybackInfo playbackInfo = this.f13879w;
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f14171c;
                long j = d.f14099f.f14110b;
                this.f13879w = m30623a(mediaPeriodId, j, playbackInfo.f14172d, j, false, 5);
            }
            m30569n();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    /* renamed from: a */
    public void mo28136a(MediaPeriod mediaPeriod) {
        this.f13863g.mo25408a(8, mediaPeriod).mo25399a();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    /* renamed from: a */
    public void mo26494a() {
        this.f13863g.mo25401c(10);
    }

    /* renamed from: a */
    public final synchronized void m30617a(Supplier<Boolean> supplier, long j) {
        long a = this.f13872p.mo25418a() + j;
        boolean z = false;
        while (!supplier.get().booleanValue() && j > 0) {
            try {
                this.f13872p.mo25415c();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = a - this.f13872p.mo25418a();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: a */
    public final void m30648a(MediaSourceListUpdateMessage mediaSourceListUpdateMessage) throws ExoPlaybackException {
        this.f13880x.m30550a(1);
        if (mediaSourceListUpdateMessage.f13885c != -1) {
            this.f13851J = new SeekPosition(new PlaylistTimeline(mediaSourceListUpdateMessage.f13883a, mediaSourceListUpdateMessage.f13884b), mediaSourceListUpdateMessage.f13885c, mediaSourceListUpdateMessage.f13886d);
        }
        m30624a(this.f13875s.m30329a(mediaSourceListUpdateMessage.f13883a, mediaSourceListUpdateMessage.f13884b), false);
    }

    /* renamed from: c */
    public static boolean m30592c(Renderer renderer) {
        return renderer.getState() != 0;
    }

    /* renamed from: a */
    public final void m30647a(MediaSourceListUpdateMessage mediaSourceListUpdateMessage, int i) throws ExoPlaybackException {
        this.f13880x.m30550a(1);
        MediaSourceList mediaSourceList = this.f13875s;
        if (i == -1) {
            i = mediaSourceList.m30321c();
        }
        m30624a(mediaSourceList.m30341a(i, mediaSourceListUpdateMessage.f13883a, mediaSourceListUpdateMessage.f13884b), false);
    }

    /* renamed from: b */
    public final void m30601b(Renderer renderer) throws ExoPlaybackException {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    /* renamed from: b */
    public final void m30599b(MediaPeriod mediaPeriod) {
        if (this.f13874r.m30356a(mediaPeriod)) {
            this.f13874r.m30376a(this.f13852K);
            m30569n();
        }
    }

    /* renamed from: b */
    public final long m30605b(long j) {
        MediaPeriodHolder d = this.f13874r.m30350d();
        if (d == null) {
            return 0L;
        }
        return Math.max(0L, j - d.m30389d(this.f13852K));
    }

    /* renamed from: a */
    public final void m30646a(MoveMediaItemsMessage moveMediaItemsMessage) throws ExoPlaybackException {
        this.f13880x.m30550a(1);
        m30624a(this.f13875s.m30343a(moveMediaItemsMessage.f13887a, moveMediaItemsMessage.f13888b, moveMediaItemsMessage.f13889c, moveMediaItemsMessage.f13890d), false);
    }

    /* renamed from: a */
    public final void m30652a(int i, int i2, ShuffleOrder shuffleOrder) throws ExoPlaybackException {
        this.f13880x.m30550a(1);
        m30624a(this.f13875s.m30342a(i, i2, shuffleOrder), false);
    }

    /* renamed from: a */
    public final void m30620a(ShuffleOrder shuffleOrder) throws ExoPlaybackException {
        this.f13880x.m30550a(1);
        m30624a(this.f13875s.m30332a(shuffleOrder), false);
    }

    /* renamed from: a */
    public final void m30613a(boolean z, int i, boolean z2, int i2) throws ExoPlaybackException {
        this.f13880x.m30550a(z2 ? 1 : 0);
        this.f13880x.m30547b(i2);
        this.f13879w = this.f13879w.m30288a(z, i);
        this.f13843B = false;
        m30598b(z);
        if (!m30661F()) {
            m30658I();
            m30655L();
            return;
        }
        int i3 = this.f13879w.f14174f;
        if (i3 == 3) {
            m30660G();
            this.f13863g.mo25401c(2);
        } else if (i3 == 2) {
            this.f13863g.mo25401c(2);
        }
    }

    /* renamed from: d */
    public final void m30587d(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.m30262d() == -9223372036854775807L) {
            m30583e(playerMessage);
        } else if (this.f13879w.f14170b.m30081c()) {
            this.f13871o.add(new PendingMessageInfo(playerMessage));
        } else {
            PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
            Timeline timeline = this.f13879w.f14170b;
            if (m30645a(pendingMessageInfo, timeline, timeline, this.f13845D, this.f13846E, this.f13866j, this.f13867k)) {
                this.f13871o.add(pendingMessageInfo);
                Collections.sort(this.f13871o);
                return;
            }
            playerMessage.m30265a(false);
        }
    }

    /* renamed from: a */
    public final long m30625a(Timeline timeline, Object obj, long j) {
        timeline.m30086a(timeline.mo30083a(obj, this.f13867k).f14329d, this.f13866j);
        Timeline.Window window = this.f13866j;
        if (window.f14347j != -9223372036854775807L && window.m30057f()) {
            Timeline.Window window2 = this.f13866j;
            if (window2.f14350m) {
                return C2980C.m30775a(window2.m30063a() - this.f13866j.f14347j) - (j + this.f13867k.m30064f());
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final boolean m30627a(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (mediaPeriodId.m28177a() || timeline.m30081c()) {
            return false;
        }
        timeline.m30086a(timeline.mo30083a(mediaPeriodId.f16640a, this.f13867k).f14329d, this.f13866j);
        if (!this.f13866j.m30057f()) {
            return false;
        }
        Timeline.Window window = this.f13866j;
        return window.f14350m && window.f14347j != -9223372036854775807L;
    }

    /* renamed from: d */
    public final void m30588d(long j) {
        Renderer[] rendererArr;
        for (Renderer renderer : this.f13857a) {
            if (renderer.mo30249e() != null) {
                m30636a(renderer, j);
            }
        }
    }

    /* renamed from: a */
    public final boolean m30649a(long j, long j2) {
        if (this.f13849H && this.f13848G) {
            return false;
        }
        m30594c(j, j2);
        return true;
    }

    /* renamed from: a */
    public final void m30644a(SeekPosition seekPosition) throws ExoPlaybackException {
        long j;
        boolean z;
        MediaSource.MediaPeriodId mediaPeriodId;
        long j2;
        long j3;
        Throwable th;
        long j4;
        long j5;
        this.f13880x.m30550a(1);
        Pair<Object, Long> a = m30630a(this.f13879w.f14170b, seekPosition, true, this.f13845D, this.f13846E, this.f13866j, this.f13867k);
        if (a == null) {
            Pair<MediaSource.MediaPeriodId, Long> a2 = m30633a(this.f13879w.f14170b);
            mediaPeriodId = (MediaSource.MediaPeriodId) a2.first;
            j2 = ((Long) a2.second).longValue();
            z = !this.f13879w.f14170b.m30081c();
            j = -9223372036854775807L;
        } else {
            Object obj = a.first;
            long longValue = ((Long) a.second).longValue();
            j = seekPosition.f13910c == -9223372036854775807L ? -9223372036854775807L : longValue;
            MediaSource.MediaPeriodId a3 = this.f13874r.m30360a(this.f13879w.f14170b, obj, longValue);
            if (a3.m28177a()) {
                this.f13879w.f14170b.mo30083a(a3.f16640a, this.f13867k);
                j2 = this.f13867k.m30068c(a3.f16641b) == a3.f16642c ? this.f13867k.m30073b() : 0L;
                mediaPeriodId = a3;
                z = true;
            } else {
                z = seekPosition.f13910c == -9223372036854775807L;
                mediaPeriodId = a3;
                j2 = longValue;
            }
        }
        try {
            if (this.f13879w.f14170b.m30081c()) {
                this.f13851J = seekPosition;
            } else if (a == null) {
                if (this.f13879w.f14174f != 1) {
                    m30596c(4);
                }
                m30610a(false, true, false, true);
            } else {
                if (mediaPeriodId.equals(this.f13879w.f14171c)) {
                    MediaPeriodHolder e = this.f13874r.m30349e();
                    j5 = (e == null || !e.f14097d || j2 == 0) ? j2 : e.f14094a.mo27032a(j2, this.f13878v);
                    if (C2980C.m30773b(j5) == C2980C.m30773b(this.f13879w.f14188t) && (this.f13879w.f14174f == 2 || this.f13879w.f14174f == 3)) {
                        long j6 = this.f13879w.f14188t;
                        this.f13879w = m30623a(mediaPeriodId, j6, j, j6, z, 2);
                        return;
                    }
                } else {
                    j5 = j2;
                }
                long a4 = m30622a(mediaPeriodId, j5, this.f13879w.f14174f == 4);
                boolean z2 = z | (j2 != a4);
                try {
                    m30626a(this.f13879w.f14170b, mediaPeriodId, this.f13879w.f14170b, this.f13879w.f14171c, j);
                    z = z2;
                    j4 = a4;
                    this.f13879w = m30623a(mediaPeriodId, j4, j, j4, z, 2);
                } catch (Throwable th2) {
                    th = th2;
                    z = z2;
                    j3 = a4;
                    this.f13879w = m30623a(mediaPeriodId, j3, j, j3, z, 2);
                    throw th;
                }
            }
            j4 = j2;
            this.f13879w = m30623a(mediaPeriodId, j4, j, j4, z, 2);
        } catch (Throwable th3) {
            th = th3;
            j3 = j2;
        }
    }

    /* renamed from: a */
    public final long m30622a(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z) throws ExoPlaybackException {
        return m30621a(mediaPeriodId, j, this.f13874r.m30349e() != this.f13874r.m30348f(), z);
    }

    /* renamed from: a */
    public final long m30621a(MediaSource.MediaPeriodId mediaPeriodId, long j, boolean z, boolean z2) throws ExoPlaybackException {
        m30658I();
        this.f13843B = false;
        if (z2 || this.f13879w.f14174f == 3) {
            m30596c(2);
        }
        MediaPeriodHolder e = this.f13874r.m30349e();
        MediaPeriodHolder mediaPeriodHolder = e;
        while (mediaPeriodHolder != null && !mediaPeriodId.equals(mediaPeriodHolder.f14099f.f14109a)) {
            mediaPeriodHolder = mediaPeriodHolder.m30390d();
        }
        if (z || e != mediaPeriodHolder || (mediaPeriodHolder != null && mediaPeriodHolder.m30387e(j) < 0)) {
            for (Renderer renderer : this.f13857a) {
                m30637a(renderer);
            }
            if (mediaPeriodHolder != null) {
                while (this.f13874r.m30349e() != mediaPeriodHolder) {
                    this.f13874r.m30377a();
                }
                this.f13874r.m30373a(mediaPeriodHolder);
                mediaPeriodHolder.m30391c(0L);
                m30584e();
            }
        }
        if (mediaPeriodHolder != null) {
            this.f13874r.m30373a(mediaPeriodHolder);
            if (!mediaPeriodHolder.f14097d) {
                mediaPeriodHolder.f14099f = mediaPeriodHolder.f14099f.m30378b(j);
            } else {
                long j2 = mediaPeriodHolder.f14099f.f14113e;
                if (j2 != -9223372036854775807L && j >= j2) {
                    j = Math.max(0L, j2 - 1);
                }
                if (mediaPeriodHolder.f14098e) {
                    long a = mediaPeriodHolder.f14094a.mo27033a(j);
                    mediaPeriodHolder.f14094a.mo27031a(a - this.f13868l, this.f13869m);
                    j = a;
                }
            }
            m30595c(j);
            m30569n();
        } else {
            this.f13874r.m30351c();
            m30595c(j);
        }
        m30615a(false);
        this.f13863g.mo25401c(2);
        return j;
    }

    /* renamed from: a */
    public final void m30612a(boolean z, @Nullable AtomicBoolean atomicBoolean) {
        Renderer[] rendererArr;
        if (this.f13847F != z) {
            this.f13847F = z;
            if (!z) {
                for (Renderer renderer : this.f13857a) {
                    if (!m30592c(renderer)) {
                        renderer.reset();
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

    /* renamed from: a */
    public final void m30611a(boolean z, boolean z2) {
        m30610a(z || !this.f13847F, false, true, false);
        this.f13880x.m30550a(z2 ? 1 : 0);
        this.f13861e.mo30461d();
        m30596c(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m30610a(boolean r35, boolean r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ExoPlayerImplInternal.m30610a(boolean, boolean, boolean, boolean):void");
    }

    /* renamed from: a */
    public final Pair<MediaSource.MediaPeriodId, Long> m30633a(Timeline timeline) {
        long j = 0;
        if (timeline.m30081c()) {
            return Pair.create(PlaybackInfo.m30297a(), 0L);
        }
        Pair<Object, Long> a = timeline.m30085a(this.f13866j, this.f13867k, timeline.mo28211a(this.f13846E), -9223372036854775807L);
        MediaSource.MediaPeriodId a2 = this.f13874r.m30360a(timeline, a.first, 0L);
        long longValue = ((Long) a.second).longValue();
        if (a2.m28177a()) {
            timeline.mo30083a(a2.f16640a, this.f13867k);
            if (a2.f16642c == this.f13867k.m30068c(a2.f16641b)) {
                j = this.f13867k.m30073b();
            }
            longValue = j;
        }
        return Pair.create(a2, Long.valueOf(longValue));
    }

    /* renamed from: a */
    public final void m30628a(Timeline timeline, Timeline timeline2) {
        if (!timeline.m30081c() || !timeline2.m30081c()) {
            for (int size = this.f13871o.size() - 1; size >= 0; size--) {
                if (!m30645a(this.f13871o.get(size), timeline, timeline2, this.f13845D, this.f13846E, this.f13866j, this.f13867k)) {
                    this.f13871o.get(size).f13891a.m30265a(false);
                    this.f13871o.remove(size);
                }
            }
            Collections.sort(this.f13871o);
        }
    }

    /* renamed from: a */
    public final void m30637a(Renderer renderer) throws ExoPlaybackException {
        if (m30592c(renderer)) {
            this.f13870n.m30744a(renderer);
            m30601b(renderer);
            renderer.mo30250d();
            this.f13850I--;
        }
    }

    /* renamed from: a */
    public final void m30654a(float f) {
        ExoTrackSelection[] exoTrackSelectionArr;
        for (MediaPeriodHolder e = this.f13874r.m30349e(); e != null; e = e.m30390d()) {
            for (ExoTrackSelection exoTrackSelection : e.m30383i().f18583c) {
                if (exoTrackSelection != null) {
                    exoTrackSelection.mo26542a(f);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m30624a(Timeline timeline, boolean z) throws ExoPlaybackException {
        Throwable th;
        boolean z2;
        PositionUpdateForPlaylistChange a = m30629a(timeline, this.f13879w, this.f13851J, this.f13874r, this.f13845D, this.f13846E, this.f13866j, this.f13867k);
        MediaSource.MediaPeriodId mediaPeriodId = a.f13902a;
        long j = a.f13904c;
        boolean z3 = a.f13905d;
        long j2 = a.f13903b;
        boolean z4 = !this.f13879w.f14171c.equals(mediaPeriodId) || j2 != this.f13879w.f14188t;
        int i = 3;
        SeekPosition seekPosition = null;
        long j3 = -9223372036854775807L;
        try {
            if (a.f13906e) {
                if (this.f13879w.f14174f != 1) {
                    m30596c(4);
                }
                m30610a(false, false, false, true);
            }
            try {
                if (!z4) {
                    z2 = false;
                    if (!this.f13874r.m30368a(timeline, this.f13852K, m30578g())) {
                        m30590c(false);
                    }
                } else {
                    z2 = false;
                    if (!timeline.m30081c()) {
                        for (MediaPeriodHolder e = this.f13874r.m30349e(); e != null; e = e.m30390d()) {
                            if (e.f14099f.f14109a.equals(mediaPeriodId)) {
                                e.f14099f = this.f13874r.m30366a(timeline, e.f14099f);
                            }
                        }
                        j2 = m30622a(mediaPeriodId, j2, z3);
                    }
                }
                PlaybackInfo playbackInfo = this.f13879w;
                m30626a(timeline, mediaPeriodId, playbackInfo.f14170b, playbackInfo.f14171c, a.f13907f ? j2 : -9223372036854775807L);
                if (z4 || j != this.f13879w.f14172d) {
                    PlaybackInfo playbackInfo2 = this.f13879w;
                    Object obj = playbackInfo2.f14171c.f16640a;
                    Timeline timeline2 = playbackInfo2.f14170b;
                    boolean z5 = z4 && z && !timeline2.m30081c() && !timeline2.mo30083a(obj, this.f13867k).f14332g;
                    long j4 = this.f13879w.f14173e;
                    if (timeline.mo27794a(obj) == -1) {
                        i = 4;
                    }
                    this.f13879w = m30623a(mediaPeriodId, j2, j, j4, z5, i);
                }
                m30664C();
                m30628a(timeline, this.f13879w.f14170b);
                this.f13879w = this.f13879w.m30293a(timeline);
                if (!timeline.m30081c()) {
                    this.f13851J = null;
                }
                m30615a(z2);
            } catch (Throwable th2) {
                th = th2;
                seekPosition = null;
                PlaybackInfo playbackInfo3 = this.f13879w;
                Timeline timeline3 = playbackInfo3.f14170b;
                MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo3.f14171c;
                if (a.f13907f) {
                    j3 = j2;
                }
                SeekPosition seekPosition2 = seekPosition;
                m30626a(timeline, mediaPeriodId, timeline3, mediaPeriodId2, j3);
                if (z4 || j != this.f13879w.f14172d) {
                    PlaybackInfo playbackInfo4 = this.f13879w;
                    Object obj2 = playbackInfo4.f14171c.f16640a;
                    Timeline timeline4 = playbackInfo4.f14170b;
                    boolean z6 = z4 && z && !timeline4.m30081c() && !timeline4.mo30083a(obj2, this.f13867k).f14332g;
                    long j5 = this.f13879w.f14173e;
                    if (timeline.mo27794a(obj2) == -1) {
                        i = 4;
                    }
                    this.f13879w = m30623a(mediaPeriodId, j2, j, j5, z6, i);
                }
                m30664C();
                m30628a(timeline, this.f13879w.f14170b);
                this.f13879w = this.f13879w.m30293a(timeline);
                if (!timeline.m30081c()) {
                    this.f13851J = seekPosition2;
                }
                m30615a(false);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public final void m30626a(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline2, MediaSource.MediaPeriodId mediaPeriodId2, long j) {
        if (timeline.m30081c() || !m30627a(timeline, mediaPeriodId)) {
            float f = this.f13870n.mo25424a().f14191c;
            PlaybackParameters playbackParameters = this.f13879w.f14183o;
            if (f != playbackParameters.f14191c) {
                this.f13870n.mo25422a(playbackParameters);
                return;
            }
            return;
        }
        timeline.m30086a(timeline.mo30083a(mediaPeriodId.f16640a, this.f13867k).f14329d, this.f13866j);
        LivePlaybackSpeedControl livePlaybackSpeedControl = this.f13876t;
        MediaItem.LiveConfiguration liveConfiguration = this.f13866j.f14352o;
        Util.m25335a(liveConfiguration);
        livePlaybackSpeedControl.mo30469a(liveConfiguration);
        if (j != -9223372036854775807L) {
            this.f13876t.mo30471a(m30625a(timeline, mediaPeriodId.f16640a, j));
            return;
        }
        Object obj = this.f13866j.f14342e;
        Object obj2 = null;
        if (!timeline2.m30081c()) {
            obj2 = timeline2.m30086a(timeline2.mo30083a(mediaPeriodId2.f16640a, this.f13867k).f14329d, this.f13866j).f14342e;
        }
        if (!Util.m25334a(obj2, obj)) {
            this.f13876t.mo30471a(-9223372036854775807L);
        }
    }

    /* renamed from: a */
    public final void m30636a(Renderer renderer, long j) {
        renderer.mo30247g();
        if (renderer instanceof TextRenderer) {
            ((TextRenderer) renderer).m26942c(j);
        }
    }

    /* renamed from: a */
    public final void m30638a(PlaybackParameters playbackParameters, boolean z) throws ExoPlaybackException {
        m30639a(playbackParameters, playbackParameters.f14191c, true, z);
    }

    /* renamed from: a */
    public final void m30639a(PlaybackParameters playbackParameters, float f, boolean z, boolean z2) throws ExoPlaybackException {
        Renderer[] rendererArr;
        if (z) {
            if (z2) {
                this.f13880x.m30550a(1);
            }
            this.f13879w = this.f13879w.m30294a(playbackParameters);
        }
        m30654a(playbackParameters.f14191c);
        for (Renderer renderer : this.f13857a) {
            if (renderer != null) {
                renderer.mo25187a(f, playbackParameters.f14191c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckResult
    /* renamed from: a */
    public final PlaybackInfo m30623a(MediaSource.MediaPeriodId mediaPeriodId, long j, long j2, long j3, boolean z, int i) {
        List list;
        TrackSelectorResult trackSelectorResult;
        TrackGroupArray trackGroupArray;
        TrackSelectorResult trackSelectorResult2;
        this.f13854M = this.f13854M || j != this.f13879w.f14188t || !mediaPeriodId.equals(this.f13879w.f14171c);
        m30664C();
        PlaybackInfo playbackInfo = this.f13879w;
        TrackGroupArray trackGroupArray2 = playbackInfo.f14177i;
        TrackSelectorResult trackSelectorResult3 = playbackInfo.f14178j;
        List list2 = playbackInfo.f14179k;
        if (this.f13875s.m30319d()) {
            MediaPeriodHolder e = this.f13874r.m30349e();
            if (e == null) {
                trackGroupArray = TrackGroupArray.f16880a;
            } else {
                trackGroupArray = e.m30384h();
            }
            if (e == null) {
                trackSelectorResult2 = this.f13860d;
            } else {
                trackSelectorResult2 = e.m30383i();
            }
            list = m30609a(trackSelectorResult2.f18583c);
            if (e != null) {
                MediaPeriodInfo mediaPeriodInfo = e.f14099f;
                if (mediaPeriodInfo.f14111c != j2) {
                    e.f14099f = mediaPeriodInfo.m30379a(j2);
                }
            }
            trackGroupArray2 = trackGroupArray;
            trackSelectorResult = trackSelectorResult2;
        } else if (!mediaPeriodId.equals(this.f13879w.f14171c)) {
            trackGroupArray2 = TrackGroupArray.f16880a;
            trackSelectorResult = this.f13860d;
            list = ImmutableList.m18412o();
        } else {
            list = list2;
            trackSelectorResult = trackSelectorResult3;
        }
        if (z) {
            this.f13880x.m30546c(i);
        }
        return this.f13879w.m30291a(mediaPeriodId, j, j2, j3, m30574i(), trackGroupArray2, trackSelectorResult, list);
    }

    /* renamed from: a */
    public final ImmutableList<Metadata> m30609a(ExoTrackSelection[] exoTrackSelectionArr) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        boolean z = false;
        for (ExoTrackSelection exoTrackSelection : exoTrackSelectionArr) {
            if (exoTrackSelection != null) {
                Metadata metadata = exoTrackSelection.mo26512a(0).f13930j;
                if (metadata == null) {
                    builder.mo18319a((ImmutableList.Builder) new Metadata(new Metadata.Entry[0]));
                } else {
                    builder.mo18319a((ImmutableList.Builder) metadata);
                    z = true;
                }
            }
        }
        return z ? builder.m18411a() : ImmutableList.m18412o();
    }

    /* renamed from: a */
    public final void m30608a(boolean[] zArr) throws ExoPlaybackException {
        MediaPeriodHolder f = this.f13874r.m30348f();
        TrackSelectorResult i = f.m30383i();
        for (int i2 = 0; i2 < this.f13857a.length; i2++) {
            if (!i.m26493a(i2)) {
                this.f13857a[i2].reset();
            }
        }
        for (int i3 = 0; i3 < this.f13857a.length; i3++) {
            if (i.m26493a(i3)) {
                m30651a(i3, zArr[i3]);
            }
        }
        f.f14100g = true;
    }

    /* renamed from: a */
    public final void m30651a(int i, boolean z) throws ExoPlaybackException {
        Renderer renderer = this.f13857a[i];
        if (!m30592c(renderer)) {
            MediaPeriodHolder f = this.f13874r.m30348f();
            boolean z2 = f == this.f13874r.m30349e();
            TrackSelectorResult i2 = f.m30383i();
            RendererConfiguration rendererConfiguration = i2.f18582b[i];
            Format[] a = m30618a(i2.f18583c[i]);
            boolean z3 = m30661F() && this.f13879w.f14174f == 3;
            boolean z4 = !z && z3;
            this.f13850I++;
            renderer.mo30252a(rendererConfiguration, a, f.f14096c[i], this.f13852K, z4, z2, f.m30385g(), f.m30386f());
            renderer.mo25070a(103, new Renderer.WakeupListener() { // from class: com.google.android.exoplayer2.ExoPlayerImplInternal.1
                @Override // com.google.android.exoplayer2.Renderer.WakeupListener
                /* renamed from: a */
                public void mo30241a(long j) {
                    if (j >= 2000) {
                        ExoPlayerImplInternal.this.f13848G = true;
                    }
                }

                @Override // com.google.android.exoplayer2.Renderer.WakeupListener
                /* renamed from: a */
                public void mo30242a() {
                    ExoPlayerImplInternal.this.f13863g.mo25401c(2);
                }
            });
            this.f13870n.m30741b(renderer);
            if (z3) {
                renderer.start();
            }
        }
    }

    /* renamed from: a */
    public final void m30615a(boolean z) {
        long j;
        MediaPeriodHolder d = this.f13874r.m30350d();
        MediaSource.MediaPeriodId mediaPeriodId = d == null ? this.f13879w.f14171c : d.f14099f.f14109a;
        boolean z2 = !this.f13879w.f14180l.equals(mediaPeriodId);
        if (z2) {
            this.f13879w = this.f13879w.m30292a(mediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.f13879w;
        if (d == null) {
            j = playbackInfo.f14188t;
        } else {
            j = d.m30392c();
        }
        playbackInfo.f14186r = j;
        this.f13879w.f14187s = m30574i();
        if ((z2 || z) && d != null && d.f14097d) {
            m30619a(d.m30384h(), d.m30383i());
        }
    }

    /* renamed from: a */
    public final void m30619a(TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.f13861e.mo30464a(this.f13857a, trackGroupArray, trackSelectorResult.f18583c);
    }

    /* renamed from: a */
    public static PositionUpdateForPlaylistChange m30629a(Timeline timeline, PlaybackInfo playbackInfo, @Nullable SeekPosition seekPosition, MediaPeriodQueue mediaPeriodQueue, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        long j;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        MediaSource.MediaPeriodId mediaPeriodId;
        int i3;
        long j2;
        MediaPeriodQueue mediaPeriodQueue2;
        long j3;
        long b;
        int i4;
        int i5;
        boolean z5;
        int i6;
        boolean z6;
        boolean z7;
        boolean z8;
        int i7;
        boolean z9;
        if (timeline.m30081c()) {
            return new PositionUpdateForPlaylistChange(PlaybackInfo.m30297a(), 0L, -9223372036854775807L, false, true, false);
        }
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f14171c;
        Object obj = mediaPeriodId2.f16640a;
        boolean a = m30641a(playbackInfo, period);
        if (a) {
            j = playbackInfo.f14172d;
        } else {
            j = playbackInfo.f14188t;
        }
        long j4 = j;
        boolean z10 = false;
        if (seekPosition != null) {
            i2 = -1;
            Pair<Object, Long> a2 = m30630a(timeline, seekPosition, true, i, z, window, period);
            if (a2 == null) {
                i7 = timeline.mo28211a(z);
                z8 = true;
                z7 = false;
                z6 = false;
            } else {
                if (seekPosition.f13910c == -9223372036854775807L) {
                    i7 = timeline.mo30083a(a2.first, period).f14329d;
                    z9 = false;
                } else {
                    obj = a2.first;
                    j4 = ((Long) a2.second).longValue();
                    i7 = -1;
                    z9 = true;
                }
                z7 = playbackInfo.f14174f == 4;
                z6 = z9;
                z8 = false;
            }
            z3 = z8;
            z4 = z7;
            z2 = z6;
            mediaPeriodId = mediaPeriodId2;
            i3 = i7;
        } else {
            i2 = -1;
            if (playbackInfo.f14170b.m30081c()) {
                i5 = timeline.mo28211a(z);
            } else if (timeline.mo27794a(obj) == -1) {
                Object a3 = m30634a(window, period, i, z, obj, playbackInfo.f14170b, timeline);
                if (a3 == null) {
                    i6 = timeline.mo28211a(z);
                    z5 = true;
                } else {
                    i6 = timeline.mo30083a(a3, period).f14329d;
                    z5 = false;
                }
                i3 = i6;
                z3 = z5;
                mediaPeriodId = mediaPeriodId2;
                z4 = false;
                z2 = false;
            } else if (!a) {
                mediaPeriodId = mediaPeriodId2;
                i3 = -1;
                z4 = false;
                z3 = false;
                z2 = false;
            } else if (j4 == -9223372036854775807L) {
                i5 = timeline.mo30083a(obj, period).f14329d;
            } else {
                mediaPeriodId = mediaPeriodId2;
                playbackInfo.f14170b.mo30083a(mediaPeriodId.f16640a, period);
                if (playbackInfo.f14170b.m30086a(period.f14329d, window).f14356s == playbackInfo.f14170b.mo27794a(mediaPeriodId.f16640a)) {
                    Pair<Object, Long> a4 = timeline.m30085a(window, period, timeline.mo30083a(obj, period).f14329d, j4 + period.m30064f());
                    Object obj2 = a4.first;
                    j4 = ((Long) a4.second).longValue();
                    obj = obj2;
                }
                i3 = -1;
                z4 = false;
                z3 = false;
                z2 = true;
            }
            i3 = i5;
            mediaPeriodId = mediaPeriodId2;
            z4 = false;
            z3 = false;
            z2 = false;
        }
        if (i3 != i2) {
            Pair<Object, Long> a5 = timeline.m30085a(window, period, i3, -9223372036854775807L);
            obj = a5.first;
            j4 = ((Long) a5.second).longValue();
            mediaPeriodQueue2 = mediaPeriodQueue;
            j2 = -9223372036854775807L;
        } else {
            mediaPeriodQueue2 = mediaPeriodQueue;
            j2 = j4;
        }
        MediaSource.MediaPeriodId a6 = mediaPeriodQueue2.m30360a(timeline, obj, j4);
        boolean z11 = a6.f16644e == i2 || ((i4 = mediaPeriodId.f16644e) != i2 && a6.f16641b >= i4);
        if (mediaPeriodId.f16640a.equals(obj) && !mediaPeriodId.m28177a() && !a6.m28177a() && z11) {
            z10 = true;
        }
        if (z10) {
            a6 = mediaPeriodId;
        }
        if (a6.m28177a()) {
            if (a6.equals(mediaPeriodId)) {
                b = playbackInfo.f14188t;
            } else {
                timeline.mo30083a(a6.f16640a, period);
                b = a6.f16642c == period.m30068c(a6.f16641b) ? period.m30073b() : 0L;
            }
            j3 = b;
        } else {
            j3 = j4;
        }
        return new PositionUpdateForPlaylistChange(a6, j3, j2, z4, z3, z2);
    }

    /* renamed from: a */
    public static boolean m30641a(PlaybackInfo playbackInfo, Timeline.Period period) {
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f14171c;
        Timeline timeline = playbackInfo.f14170b;
        return mediaPeriodId.m28177a() || timeline.m30081c() || timeline.mo30083a(mediaPeriodId.f16640a, period).f14332g;
    }

    /* renamed from: a */
    public static boolean m30645a(PendingMessageInfo pendingMessageInfo, Timeline timeline, Timeline timeline2, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        Object obj = pendingMessageInfo.f13894d;
        if (obj == null) {
            Pair<Object, Long> a = m30630a(timeline, new SeekPosition(pendingMessageInfo.f13891a.m30260f(), pendingMessageInfo.f13891a.m30258h(), pendingMessageInfo.f13891a.m30262d() == Long.MIN_VALUE ? -9223372036854775807L : C2980C.m30775a(pendingMessageInfo.f13891a.m30262d())), false, i, z, window, period);
            if (a == null) {
                return false;
            }
            pendingMessageInfo.m30552a(timeline.mo27794a(a.first), ((Long) a.second).longValue(), a.first);
            if (pendingMessageInfo.f13891a.m30262d() == Long.MIN_VALUE) {
                m30631a(timeline, pendingMessageInfo, window, period);
            }
            return true;
        }
        int a2 = timeline.mo27794a(obj);
        if (a2 == -1) {
            return false;
        }
        if (pendingMessageInfo.f13891a.m30262d() == Long.MIN_VALUE) {
            m30631a(timeline, pendingMessageInfo, window, period);
            return true;
        }
        pendingMessageInfo.f13892b = a2;
        timeline2.mo30083a(pendingMessageInfo.f13894d, period);
        if (period.f14332g && timeline2.m30086a(period.f14329d, window).f14356s == timeline2.mo27794a(pendingMessageInfo.f13894d)) {
            Pair<Object, Long> a3 = timeline.m30085a(window, period, timeline.mo30083a(pendingMessageInfo.f13894d, period).f14329d, pendingMessageInfo.f13893c + period.m30064f());
            pendingMessageInfo.m30552a(timeline.mo27794a(a3.first), ((Long) a3.second).longValue(), a3.first);
        }
        return true;
    }

    /* renamed from: a */
    public static void m30631a(Timeline timeline, PendingMessageInfo pendingMessageInfo, Timeline.Window window, Timeline.Period period) {
        int i = timeline.m30086a(timeline.mo30083a(pendingMessageInfo.f13894d, period).f14329d, window).f14357t;
        Object obj = timeline.mo27152a(i, period, true).f14328c;
        long j = period.f14330e;
        pendingMessageInfo.m30552a(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    @Nullable
    /* renamed from: a */
    public static Pair<Object, Long> m30630a(Timeline timeline, SeekPosition seekPosition, boolean z, int i, boolean z2, Timeline.Window window, Timeline.Period period) {
        Pair<Object, Long> a;
        Object a2;
        Timeline timeline2 = seekPosition.f13908a;
        if (timeline.m30081c()) {
            return null;
        }
        Timeline timeline3 = timeline2.m30081c() ? timeline : timeline2;
        try {
            a = timeline3.m30085a(window, period, seekPosition.f13909b, seekPosition.f13910c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(timeline3)) {
            return a;
        }
        if (timeline.mo27794a(a.first) != -1) {
            return (!timeline3.mo30083a(a.first, period).f14332g || timeline3.m30086a(period.f14329d, window).f14356s != timeline3.mo27794a(a.first)) ? a : timeline.m30085a(window, period, timeline.mo30083a(a.first, period).f14329d, seekPosition.f13910c);
        }
        if (z && (a2 = m30634a(window, period, i, z2, a.first, timeline3, timeline)) != null) {
            return timeline.m30085a(window, period, timeline.mo30083a(a2, period).f14329d, -9223372036854775807L);
        }
        return null;
    }

    @Nullable
    /* renamed from: a */
    public static Object m30634a(Timeline.Window window, Timeline.Period period, int i, boolean z, Object obj, Timeline timeline, Timeline timeline2) {
        int a = timeline.mo27794a(obj);
        int a2 = timeline.mo27798a();
        int i2 = a;
        int i3 = -1;
        for (int i4 = 0; i4 < a2 && i3 == -1; i4++) {
            i2 = timeline.m30087a(i2, period, window, i, z);
            if (i2 == -1) {
                break;
            }
            i3 = timeline2.mo27794a(timeline.mo27797a(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return timeline2.mo27797a(i3);
    }

    /* renamed from: a */
    public static Format[] m30618a(ExoTrackSelection exoTrackSelection) {
        int length = exoTrackSelection != null ? exoTrackSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = exoTrackSelection.mo26512a(i);
        }
        return formatArr;
    }
}
