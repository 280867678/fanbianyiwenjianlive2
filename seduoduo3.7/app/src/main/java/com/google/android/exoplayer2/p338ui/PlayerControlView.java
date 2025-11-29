package com.google.android.exoplayer2.p338ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p338ui.PlayerControlView;
import com.google.android.exoplayer2.p338ui.TimeBar;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsReaderView;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.exoplayer2.ui.PlayerControlView */
/* loaded from: classes.dex */
public class PlayerControlView extends FrameLayout {

    /* renamed from: A */
    public final Drawable f18736A;

    /* renamed from: B */
    public final Drawable f18737B;

    /* renamed from: C */
    public final float f18738C;

    /* renamed from: D */
    public final float f18739D;

    /* renamed from: E */
    public final String f18740E;

    /* renamed from: F */
    public final String f18741F;
    @Nullable

    /* renamed from: G */
    public Player f18742G;

    /* renamed from: H */
    public ControlDispatcher f18743H;
    @Nullable

    /* renamed from: I */
    public ProgressUpdateListener f18744I;
    @Nullable

    /* renamed from: J */
    public PlaybackPreparer f18745J;

    /* renamed from: K */
    public boolean f18746K;

    /* renamed from: L */
    public boolean f18747L;

    /* renamed from: M */
    public boolean f18748M;

    /* renamed from: N */
    public boolean f18749N;

    /* renamed from: O */
    public int f18750O;

    /* renamed from: P */
    public int f18751P;

    /* renamed from: Q */
    public int f18752Q;

    /* renamed from: R */
    public boolean f18753R;

    /* renamed from: S */
    public boolean f18754S;

    /* renamed from: T */
    public boolean f18755T;

    /* renamed from: U */
    public boolean f18756U;

    /* renamed from: V */
    public boolean f18757V;

    /* renamed from: W */
    public long f18758W;

    /* renamed from: a */
    public final ComponentListener f18759a;

    /* renamed from: aa */
    public long[] f18760aa;

    /* renamed from: b */
    public final CopyOnWriteArrayList<VisibilityListener> f18761b;

    /* renamed from: ba */
    public boolean[] f18762ba;
    @Nullable

    /* renamed from: c */
    public final View f18763c;

    /* renamed from: ca */
    public long[] f18764ca;
    @Nullable

    /* renamed from: d */
    public final View f18765d;

    /* renamed from: da */
    public boolean[] f18766da;
    @Nullable

    /* renamed from: e */
    public final View f18767e;

    /* renamed from: ea */
    public long f18768ea;
    @Nullable

    /* renamed from: f */
    public final View f18769f;
    @Nullable

    /* renamed from: g */
    public final View f18770g;
    @Nullable

    /* renamed from: h */
    public final View f18771h;
    @Nullable

    /* renamed from: i */
    public final ImageView f18772i;
    @Nullable

    /* renamed from: j */
    public final ImageView f18773j;
    @Nullable

    /* renamed from: k */
    public final View f18774k;
    @Nullable

    /* renamed from: l */
    public final TextView f18775l;
    @Nullable

    /* renamed from: m */
    public final TextView f18776m;
    @Nullable

    /* renamed from: n */
    public final TimeBar f18777n;

    /* renamed from: o */
    public final StringBuilder f18778o;

    /* renamed from: p */
    public final Formatter f18779p;

    /* renamed from: q */
    public final Timeline.Period f18780q;

    /* renamed from: r */
    public final Timeline.Window f18781r;

    /* renamed from: s */
    public final Runnable f18782s;

    /* renamed from: t */
    public final Runnable f18783t;

    /* renamed from: u */
    public final Drawable f18784u;

    /* renamed from: v */
    public final Drawable f18785v;

    /* renamed from: w */
    public final Drawable f18786w;

    /* renamed from: x */
    public final String f18787x;

    /* renamed from: y */
    public final String f18788y;

    /* renamed from: z */
    public final String f18789z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$ProgressUpdateListener */
    /* loaded from: classes.dex */
    public interface ProgressUpdateListener {
        /* renamed from: a */
        void m26335a(long j, long j2);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$VisibilityListener */
    /* loaded from: classes.dex */
    public interface VisibilityListener {
        /* renamed from: c */
        void mo26279c(int i);
    }

    static {
        ExoPlayerLibraryInfo.m30543a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static boolean m26383a(int i) {
        return i == 90 || i == 89 || i == 85 || i == 79 || i == 126 || i == 127 || i == 87 || i == 88;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return m26381a(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.f18783t);
        } else if (motionEvent.getAction() == 1) {
            m26370b();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public Player getPlayer() {
        return this.f18742G;
    }

    public int getRepeatToggleModes() {
        return this.f18752Q;
    }

    public boolean getShowShuffleButton() {
        return this.f18757V;
    }

    public int getShowTimeoutMs() {
        return this.f18750O;
    }

    public boolean getShowVrButton() {
        View view = this.f18774k;
        return view != null && view.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18746K = true;
        long j = this.f18758W;
        if (j != -9223372036854775807L) {
            long uptimeMillis = j - SystemClock.uptimeMillis();
            if (uptimeMillis <= 0) {
                m26384a();
            } else {
                postDelayed(this.f18783t, uptimeMillis);
            }
        } else if (m26365c()) {
            m26370b();
        }
        m26356g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18746K = false;
        removeCallbacks(this.f18782s);
        removeCallbacks(this.f18783t);
    }

    public void setControlDispatcher(ControlDispatcher controlDispatcher) {
        if (this.f18743H != controlDispatcher) {
            this.f18743H = controlDispatcher;
            m26354h();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        ControlDispatcher controlDispatcher = this.f18743H;
        if (controlDispatcher instanceof DefaultControlDispatcher) {
            ((DefaultControlDispatcher) controlDispatcher).m30771a(i);
            m26354h();
        }
    }

    @Deprecated
    public void setPlaybackPreparer(@Nullable PlaybackPreparer playbackPreparer) {
        this.f18745J = playbackPreparer;
    }

    public void setPlayer(@Nullable Player player) {
        boolean z = true;
        Assertions.m25710b(Looper.myLooper() == Looper.getMainLooper());
        if (!(player == null || player.mo30145n() == Looper.getMainLooper())) {
            z = false;
        }
        Assertions.m25714a(z);
        Player player2 = this.f18742G;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo30215a(this.f18759a);
            }
            this.f18742G = player;
            if (player != null) {
                player.mo30183b(this.f18759a);
            }
            m26356g();
        }
    }

    public void setProgressUpdateListener(@Nullable ProgressUpdateListener progressUpdateListener) {
        this.f18744I = progressUpdateListener;
    }

    public void setRepeatToggleModes(int i) {
        this.f18752Q = i;
        Player player = this.f18742G;
        if (player != null) {
            int repeatMode = player.getRepeatMode();
            if (i == 0 && repeatMode != 0) {
                this.f18743H.mo30769a(this.f18742G, 0);
            } else if (i == 1 && repeatMode == 2) {
                this.f18743H.mo30769a(this.f18742G, 1);
            } else if (i == 2 && repeatMode == 1) {
                this.f18743H.mo30769a(this.f18742G, 2);
            }
        }
        m26348k();
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        ControlDispatcher controlDispatcher = this.f18743H;
        if (controlDispatcher instanceof DefaultControlDispatcher) {
            ((DefaultControlDispatcher) controlDispatcher).m30763b(i);
            m26354h();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        this.f18754S = z;
        m26354h();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.f18747L = z;
        m26344m();
    }

    public void setShowNextButton(boolean z) {
        this.f18756U = z;
        m26354h();
    }

    public void setShowPreviousButton(boolean z) {
        this.f18755T = z;
        m26354h();
    }

    public void setShowRewindButton(boolean z) {
        this.f18753R = z;
        m26354h();
    }

    public void setShowShuffleButton(boolean z) {
        this.f18757V = z;
        m26346l();
    }

    public void setShowTimeoutMs(int i) {
        this.f18750O = i;
        if (m26365c()) {
            m26370b();
        }
    }

    public void setShowVrButton(boolean z) {
        View view = this.f18774k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.f18751P = Util.m25361a(i, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.f18774k;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m26371a(getShowVrButton(), onClickListener != null, this.f18774k);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerControlView$ComponentListener */
    /* loaded from: classes.dex */
    private final class ComponentListener implements Player.EventListener, TimeBar.OnScrubListener, View.OnClickListener {
        public ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo22a() {
            p013c.p017b.p018a.p019a.Player.m36103a(this);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo20a(int i) {
            p013c.p017b.p018a.p019a.Player.m36088b(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
            p013c.p017b.p018a.p019a.Player.m36100a(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
            p013c.p017b.p018a.p019a.Player.m36099a(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo14a(Player.Commands commands) {
            p013c.p017b.p018a.p019a.Player.m36097a(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo12a(Timeline timeline, int i) {
            p013c.p017b.p018a.p019a.Player.m36094a(this, timeline, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
            p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
        }

        @Override // com.google.android.exoplayer2.p338ui.TimeBar.OnScrubListener
        /* renamed from: a */
        public void mo26052a(TimeBar timeBar, long j) {
            if (PlayerControlView.this.f18776m != null) {
                PlayerControlView.this.f18776m.setText(Util.m25328a(PlayerControlView.this.f18778o, PlayerControlView.this.f18779p, j));
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo9a(List<Metadata> list) {
            p013c.p017b.p018a.p019a.Player.m36091a(this, list);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo8a(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36084c(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo7a(boolean z, int i) {
            p013c.p017b.p018a.p019a.Player.m36086b(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo5b(int i) {
            p013c.p017b.p018a.p019a.Player.m36085c(this, i);
        }

        @Override // com.google.android.exoplayer2.p338ui.TimeBar.OnScrubListener
        /* renamed from: b */
        public void mo26050b(TimeBar timeBar, long j) {
            PlayerControlView.this.f18749N = true;
            if (PlayerControlView.this.f18776m != null) {
                PlayerControlView.this.f18776m.setText(Util.m25328a(PlayerControlView.this.f18778o, PlayerControlView.this.f18779p, j));
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: b */
        public /* synthetic */ void mo4b(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36087b(this, z);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Player player = PlayerControlView.this.f18742G;
            if (player != null) {
                if (PlayerControlView.this.f18765d == view) {
                    PlayerControlView.this.f18743H.mo30755e(player);
                } else if (PlayerControlView.this.f18763c == view) {
                    PlayerControlView.this.f18743H.mo30756d(player);
                } else if (PlayerControlView.this.f18770g == view) {
                    if (player.getPlaybackState() != 4) {
                        PlayerControlView.this.f18743H.mo30762b(player);
                    }
                } else if (PlayerControlView.this.f18771h == view) {
                    PlayerControlView.this.f18743H.mo30770a(player);
                } else if (PlayerControlView.this.f18767e == view) {
                    PlayerControlView.this.m26369b(player);
                } else if (PlayerControlView.this.f18769f == view) {
                    PlayerControlView.this.m26380a(player);
                } else if (PlayerControlView.this.f18772i == view) {
                    PlayerControlView.this.f18743H.mo30769a(player, RepeatModeUtil.m25461a(player.getRepeatMode(), PlayerControlView.this.f18752Q));
                } else if (PlayerControlView.this.f18773j == view) {
                    PlayerControlView.this.f18743H.mo30765a(player, !player.mo30134x());
                }
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36090a(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            p013c.p017b.p018a.p019a.Player.m36089a(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            p013c.p017b.p018a.p019a.Player.m36098a(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36102a(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            p013c.p017b.p018a.p019a.Player.m36101a(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            p013c.p017b.p018a.p019a.Player.m36096a(this, positionInfo, positionInfo2, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36083d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36082d(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            p013c.p017b.p018a.p019a.Player.m36092a(this, trackGroupArray, trackSelectionArray);
        }

        @Override // com.google.android.exoplayer2.p338ui.TimeBar.OnScrubListener
        /* renamed from: a */
        public void mo26051a(TimeBar timeBar, long j, boolean z) {
            PlayerControlView.this.f18749N = false;
            if (!z && PlayerControlView.this.f18742G != null) {
                PlayerControlView playerControlView = PlayerControlView.this;
                playerControlView.m26378a(playerControlView.f18742G, j);
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public void mo13a(Player player, Player.Events events) {
            if (events.m30270a(5, 6)) {
                PlayerControlView.this.m26352i();
            }
            if (events.m30270a(5, 6, 8)) {
                PlayerControlView.this.m26350j();
            }
            if (events.m30271a(9)) {
                PlayerControlView.this.m26348k();
            }
            if (events.m30271a(10)) {
                PlayerControlView.this.m26346l();
            }
            if (events.m30270a(9, 10, 12, 0)) {
                PlayerControlView.this.m26354h();
            }
            if (events.m30270a(12, 0)) {
                PlayerControlView.this.m26344m();
            }
        }
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public boolean m26365c() {
        return getVisibility() == 0;
    }

    /* renamed from: d */
    public final void m26362d() {
        View view;
        View view2;
        boolean e = m26360e();
        if (!e && (view2 = this.f18767e) != null) {
            view2.requestFocus();
        } else if (e && (view = this.f18769f) != null) {
            view.requestFocus();
        }
    }

    /* renamed from: e */
    public final boolean m26360e() {
        Player player = this.f18742G;
        return (player == null || player.getPlaybackState() == 4 || this.f18742G.getPlaybackState() == 1 || !this.f18742G.mo30139q()) ? false : true;
    }

    /* renamed from: f */
    public void m26358f() {
        if (!m26365c()) {
            setVisibility(0);
            Iterator<VisibilityListener> it = this.f18761b.iterator();
            while (it.hasNext()) {
                it.next().mo26279c(getVisibility());
            }
            m26356g();
            m26362d();
        }
        m26370b();
    }

    /* renamed from: g */
    public final void m26356g() {
        m26352i();
        m26354h();
        m26348k();
        m26346l();
        m26344m();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m26354h() {
        /*
            r8 = this;
            boolean r0 = r8.m26365c()
            if (r0 == 0) goto L9f
            boolean r0 = r8.f18746K
            if (r0 != 0) goto Lc
            goto L9f
        Lc:
            com.google.android.exoplayer2.Player r0 = r8.f18742G
            r1 = 0
            if (r0 == 0) goto L78
            com.google.android.exoplayer2.Timeline r2 = r0.mo30147m()
            boolean r3 = r2.m30081c()
            if (r3 != 0) goto L78
            boolean r3 = r0.mo30189b()
            if (r3 != 0) goto L78
            r3 = 4
            boolean r3 = r0.mo30282a(r3)
            int r4 = r0.mo30159g()
            com.google.android.exoplayer2.Timeline$Window r5 = r8.f18781r
            r2.m30086a(r4, r5)
            r2 = 1
            if (r3 != 0) goto L44
            com.google.android.exoplayer2.Timeline$Window r4 = r8.f18781r
            boolean r4 = r4.m30057f()
            if (r4 == 0) goto L44
            r4 = 6
            boolean r4 = r0.mo30282a(r4)
            if (r4 == 0) goto L42
            goto L44
        L42:
            r4 = 0
            goto L45
        L44:
            r4 = 1
        L45:
            if (r3 == 0) goto L51
            com.google.android.exoplayer2.ControlDispatcher r5 = r8.f18743H
            boolean r5 = r5.mo30772a()
            if (r5 == 0) goto L51
            r5 = 1
            goto L52
        L51:
            r5 = 0
        L52:
            if (r3 == 0) goto L5e
            com.google.android.exoplayer2.ControlDispatcher r6 = r8.f18743H
            boolean r6 = r6.mo30764b()
            if (r6 == 0) goto L5e
            r6 = 1
            goto L5f
        L5e:
            r6 = 0
        L5f:
            com.google.android.exoplayer2.Timeline$Window r7 = r8.f18781r
            boolean r7 = r7.m30057f()
            if (r7 == 0) goto L6d
            com.google.android.exoplayer2.Timeline$Window r7 = r8.f18781r
            boolean r7 = r7.f14350m
            if (r7 != 0) goto L74
        L6d:
            r7 = 5
            boolean r0 = r0.mo30282a(r7)
            if (r0 == 0) goto L75
        L74:
            r1 = 1
        L75:
            r0 = r1
            r1 = r4
            goto L7c
        L78:
            r0 = 0
            r3 = 0
            r5 = 0
            r6 = 0
        L7c:
            boolean r2 = r8.f18755T
            android.view.View r4 = r8.f18763c
            r8.m26371a(r2, r1, r4)
            boolean r1 = r8.f18753R
            android.view.View r2 = r8.f18771h
            r8.m26371a(r1, r5, r2)
            boolean r1 = r8.f18754S
            android.view.View r2 = r8.f18770g
            r8.m26371a(r1, r6, r2)
            boolean r1 = r8.f18756U
            android.view.View r2 = r8.f18765d
            r8.m26371a(r1, r0, r2)
            com.google.android.exoplayer2.ui.TimeBar r0 = r8.f18777n
            if (r0 == 0) goto L9f
            r0.setEnabled(r3)
        L9f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p338ui.PlayerControlView.m26354h():void");
    }

    /* renamed from: i */
    public final void m26352i() {
        boolean z;
        if (m26365c() && this.f18746K) {
            boolean e = m26360e();
            View view = this.f18767e;
            int i = 8;
            boolean z2 = true;
            if (view != null) {
                z = (e && view.isFocused()) | false;
                this.f18767e.setVisibility(e ? 8 : 0);
            } else {
                z = false;
            }
            View view2 = this.f18769f;
            if (view2 != null) {
                if (e || !view2.isFocused()) {
                    z2 = false;
                }
                z |= z2;
                View view3 = this.f18769f;
                if (e) {
                    i = 0;
                }
                view3.setVisibility(i);
            }
            if (z) {
                m26362d();
            }
        }
    }

    /* renamed from: j */
    public final void m26350j() {
        long j;
        if (m26365c() && this.f18746K) {
            Player player = this.f18742G;
            long j2 = 0;
            if (player != null) {
                j2 = this.f18768ea + player.mo30136t();
                j = this.f18768ea + player.mo30133y();
            } else {
                j = 0;
            }
            TextView textView = this.f18776m;
            if (textView != null && !this.f18749N) {
                textView.setText(Util.m25328a(this.f18778o, this.f18779p, j2));
            }
            TimeBar timeBar = this.f18777n;
            if (timeBar != null) {
                timeBar.setPosition(j2);
                this.f18777n.setBufferedPosition(j);
            }
            ProgressUpdateListener progressUpdateListener = this.f18744I;
            if (progressUpdateListener != null) {
                progressUpdateListener.m26335a(j2, j);
            }
            removeCallbacks(this.f18782s);
            int playbackState = player == null ? 1 : player.getPlaybackState();
            long j3 = 1000;
            if (player != null && player.isPlaying()) {
                TimeBar timeBar2 = this.f18777n;
                long min = Math.min(timeBar2 != null ? timeBar2.getPreferredUpdateDelay() : 1000L, 1000 - (j2 % 1000));
                float f = player.mo30226a().f14191c;
                if (f > 0.0f) {
                    j3 = ((float) min) / f;
                }
                postDelayed(this.f18782s, Util.m25302b(j3, this.f18751P, 1000L));
            } else if (playbackState != 4 && playbackState != 1) {
                postDelayed(this.f18782s, 1000L);
            }
        }
    }

    /* renamed from: k */
    public final void m26348k() {
        ImageView imageView;
        if (m26365c() && this.f18746K && (imageView = this.f18772i) != null) {
            if (this.f18752Q == 0) {
                m26371a(false, false, (View) imageView);
                return;
            }
            Player player = this.f18742G;
            if (player == null) {
                m26371a(true, false, (View) imageView);
                this.f18772i.setImageDrawable(this.f18784u);
                this.f18772i.setContentDescription(this.f18787x);
                return;
            }
            m26371a(true, true, (View) imageView);
            int repeatMode = player.getRepeatMode();
            if (repeatMode == 0) {
                this.f18772i.setImageDrawable(this.f18784u);
                this.f18772i.setContentDescription(this.f18787x);
            } else if (repeatMode == 1) {
                this.f18772i.setImageDrawable(this.f18785v);
                this.f18772i.setContentDescription(this.f18788y);
            } else if (repeatMode == 2) {
                this.f18772i.setImageDrawable(this.f18786w);
                this.f18772i.setContentDescription(this.f18789z);
            }
            this.f18772i.setVisibility(0);
        }
    }

    /* renamed from: l */
    public final void m26346l() {
        ImageView imageView;
        String str;
        if (m26365c() && this.f18746K && (imageView = this.f18773j) != null) {
            Player player = this.f18742G;
            if (!this.f18757V) {
                m26371a(false, false, (View) imageView);
            } else if (player == null) {
                m26371a(true, false, (View) imageView);
                this.f18773j.setImageDrawable(this.f18737B);
                this.f18773j.setContentDescription(this.f18741F);
            } else {
                m26371a(true, true, (View) imageView);
                this.f18773j.setImageDrawable(player.mo30134x() ? this.f18736A : this.f18737B);
                ImageView imageView2 = this.f18773j;
                if (player.mo30134x()) {
                    str = this.f18740E;
                } else {
                    str = this.f18741F;
                }
                imageView2.setContentDescription(str);
            }
        }
    }

    /* renamed from: m */
    public final void m26344m() {
        int i;
        Timeline.Window window;
        Player player = this.f18742G;
        if (player != null) {
            boolean z = true;
            this.f18748M = this.f18747L && m26377a(player.mo30147m(), this.f18781r);
            long j = 0;
            this.f18768ea = 0L;
            Timeline m = player.mo30147m();
            if (!m.m30081c()) {
                int g = player.mo30159g();
                int i2 = this.f18748M ? 0 : g;
                int b = this.f18748M ? m.mo27793b() - 1 : g;
                long j2 = 0;
                i = 0;
                while (true) {
                    if (i2 > b) {
                        break;
                    }
                    if (i2 == g) {
                        this.f18768ea = C2980C.m30773b(j2);
                    }
                    m.m30086a(i2, this.f18781r);
                    Timeline.Window window2 = this.f18781r;
                    if (window2.f14355r == -9223372036854775807L) {
                        Assertions.m25710b(this.f18748M ^ z);
                        break;
                    }
                    int i3 = window2.f14356s;
                    while (true) {
                        window = this.f18781r;
                        if (i3 <= window.f14357t) {
                            m.m30088a(i3, this.f18780q);
                            int a = this.f18780q.m30080a();
                            int i4 = i;
                            for (int i5 = 0; i5 < a; i5++) {
                                long b2 = this.f18780q.m30072b(i5);
                                if (b2 == Long.MIN_VALUE) {
                                    long j3 = this.f18780q.f14330e;
                                    if (j3 != -9223372036854775807L) {
                                        b2 = j3;
                                    }
                                }
                                long f = b2 + this.f18780q.m30064f();
                                if (f >= 0) {
                                    long[] jArr = this.f18760aa;
                                    if (i4 == jArr.length) {
                                        int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                        this.f18760aa = Arrays.copyOf(this.f18760aa, length);
                                        this.f18762ba = Arrays.copyOf(this.f18762ba, length);
                                    }
                                    this.f18760aa[i4] = C2980C.m30773b(j2 + f);
                                    this.f18762ba[i4] = this.f18780q.m30066d(i5);
                                    i4++;
                                }
                            }
                            i3++;
                            i = i4;
                        }
                    }
                    j2 += window.f14355r;
                    i2++;
                    z = true;
                }
                j = j2;
            } else {
                i = 0;
            }
            long b3 = C2980C.m30773b(j);
            TextView textView = this.f18775l;
            if (textView != null) {
                textView.setText(Util.m25328a(this.f18778o, this.f18779p, b3));
            }
            TimeBar timeBar = this.f18777n;
            if (timeBar != null) {
                timeBar.setDuration(b3);
                int length2 = this.f18764ca.length;
                int i6 = i + length2;
                long[] jArr2 = this.f18760aa;
                if (i6 > jArr2.length) {
                    this.f18760aa = Arrays.copyOf(jArr2, i6);
                    this.f18762ba = Arrays.copyOf(this.f18762ba, i6);
                }
                System.arraycopy(this.f18764ca, 0, this.f18760aa, i, length2);
                System.arraycopy(this.f18766da, 0, this.f18762ba, i, length2);
                this.f18777n.mo26053a(this.f18760aa, this.f18762ba, i6);
            }
            m26350j();
        }
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    /* renamed from: b */
    public void m26368b(VisibilityListener visibilityListener) {
        this.f18761b.remove(visibilityListener);
    }

    /* renamed from: c */
    public final void m26364c(Player player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1 || playbackState == 4 || !player.mo30139q()) {
            m26369b(player);
        } else {
            m26380a(player);
        }
    }

    public PlayerControlView(Context context, @Nullable AttributeSet attributeSet, int i, @Nullable AttributeSet attributeSet2) {
        super(context, attributeSet, i);
        int i2 = C3120R.C3124layout.exo_player_control_view;
        int i3 = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;
        this.f18750O = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;
        this.f18752Q = 0;
        this.f18751P = 200;
        this.f18758W = -9223372036854775807L;
        this.f18753R = true;
        this.f18754S = true;
        this.f18755T = true;
        this.f18756U = true;
        this.f18757V = false;
        int i4 = 15000;
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C3120R.styleable.PlayerControlView, 0, 0);
            try {
                i3 = obtainStyledAttributes.getInt(C3120R.styleable.PlayerControlView_rewind_increment, TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
                i4 = obtainStyledAttributes.getInt(C3120R.styleable.PlayerControlView_fastforward_increment, 15000);
                this.f18750O = obtainStyledAttributes.getInt(C3120R.styleable.PlayerControlView_show_timeout, this.f18750O);
                i2 = obtainStyledAttributes.getResourceId(C3120R.styleable.PlayerControlView_controller_layout_id, i2);
                this.f18752Q = m26382a(obtainStyledAttributes, this.f18752Q);
                this.f18753R = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerControlView_show_rewind_button, this.f18753R);
                this.f18754S = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerControlView_show_fastforward_button, this.f18754S);
                this.f18755T = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerControlView_show_previous_button, this.f18755T);
                this.f18756U = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerControlView_show_next_button, this.f18756U);
                this.f18757V = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerControlView_show_shuffle_button, this.f18757V);
                setTimeBarMinUpdateInterval(obtainStyledAttributes.getInt(C3120R.styleable.PlayerControlView_time_bar_min_update_interval, this.f18751P));
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f18761b = new CopyOnWriteArrayList<>();
        this.f18780q = new Timeline.Period();
        this.f18781r = new Timeline.Window();
        this.f18778o = new StringBuilder();
        this.f18779p = new Formatter(this.f18778o, Locale.getDefault());
        this.f18760aa = new long[0];
        this.f18762ba = new boolean[0];
        this.f18764ca = new long[0];
        this.f18766da = new boolean[0];
        this.f18759a = new ComponentListener();
        this.f18743H = new DefaultControlDispatcher(i4, i3);
        this.f18782s = new Runnable() { // from class: c.b.a.a.n.y
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m26350j();
            }
        };
        this.f18783t = new Runnable() { // from class: c.b.a.a.n.a
            @Override // java.lang.Runnable
            public final void run() {
                PlayerControlView.this.m26384a();
            }
        };
        LayoutInflater.from(context).inflate(i2, this);
        setDescendantFocusability(262144);
        TimeBar timeBar = (TimeBar) findViewById(C3120R.C3123id.exo_progress);
        View findViewById = findViewById(C3120R.C3123id.exo_progress_placeholder);
        if (timeBar != null) {
            this.f18777n = timeBar;
        } else if (findViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar.setId(C3120R.C3123id.exo_progress);
            defaultTimeBar.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(defaultTimeBar, indexOfChild);
            this.f18777n = defaultTimeBar;
        } else {
            this.f18777n = null;
        }
        this.f18775l = (TextView) findViewById(C3120R.C3123id.exo_duration);
        this.f18776m = (TextView) findViewById(C3120R.C3123id.exo_position);
        TimeBar timeBar2 = this.f18777n;
        if (timeBar2 != null) {
            timeBar2.mo26054a(this.f18759a);
        }
        this.f18767e = findViewById(C3120R.C3123id.exo_play);
        View view = this.f18767e;
        if (view != null) {
            view.setOnClickListener(this.f18759a);
        }
        this.f18769f = findViewById(C3120R.C3123id.exo_pause);
        View view2 = this.f18769f;
        if (view2 != null) {
            view2.setOnClickListener(this.f18759a);
        }
        this.f18763c = findViewById(C3120R.C3123id.exo_prev);
        View view3 = this.f18763c;
        if (view3 != null) {
            view3.setOnClickListener(this.f18759a);
        }
        this.f18765d = findViewById(C3120R.C3123id.exo_next);
        View view4 = this.f18765d;
        if (view4 != null) {
            view4.setOnClickListener(this.f18759a);
        }
        this.f18771h = findViewById(C3120R.C3123id.exo_rew);
        View view5 = this.f18771h;
        if (view5 != null) {
            view5.setOnClickListener(this.f18759a);
        }
        this.f18770g = findViewById(C3120R.C3123id.exo_ffwd);
        View view6 = this.f18770g;
        if (view6 != null) {
            view6.setOnClickListener(this.f18759a);
        }
        this.f18772i = (ImageView) findViewById(C3120R.C3123id.exo_repeat_toggle);
        ImageView imageView = this.f18772i;
        if (imageView != null) {
            imageView.setOnClickListener(this.f18759a);
        }
        this.f18773j = (ImageView) findViewById(C3120R.C3123id.exo_shuffle);
        ImageView imageView2 = this.f18773j;
        if (imageView2 != null) {
            imageView2.setOnClickListener(this.f18759a);
        }
        this.f18774k = findViewById(C3120R.C3123id.exo_vr);
        setShowVrButton(false);
        m26371a(false, false, this.f18774k);
        Resources resources = context.getResources();
        this.f18738C = resources.getInteger(C3120R.integer.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.f18739D = resources.getInteger(C3120R.integer.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.f18784u = resources.getDrawable(C3120R.C3122drawable.exo_controls_repeat_off);
        this.f18785v = resources.getDrawable(C3120R.C3122drawable.exo_controls_repeat_one);
        this.f18786w = resources.getDrawable(C3120R.C3122drawable.exo_controls_repeat_all);
        this.f18736A = resources.getDrawable(C3120R.C3122drawable.exo_controls_shuffle_on);
        this.f18737B = resources.getDrawable(C3120R.C3122drawable.exo_controls_shuffle_off);
        this.f18787x = resources.getString(C3120R.string.exo_controls_repeat_off_description);
        this.f18788y = resources.getString(C3120R.string.exo_controls_repeat_one_description);
        this.f18789z = resources.getString(C3120R.string.exo_controls_repeat_all_description);
        this.f18740E = resources.getString(C3120R.string.exo_controls_shuffle_on_description);
        this.f18741F = resources.getString(C3120R.string.exo_controls_shuffle_off_description);
    }

    /* renamed from: b */
    public final void m26370b() {
        removeCallbacks(this.f18783t);
        if (this.f18750O > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = this.f18750O;
            this.f18758W = uptimeMillis + i;
            if (this.f18746K) {
                postDelayed(this.f18783t, i);
                return;
            }
            return;
        }
        this.f18758W = -9223372036854775807L;
    }

    /* renamed from: a */
    public void m26376a(VisibilityListener visibilityListener) {
        Assertions.m25717a(visibilityListener);
        this.f18761b.add(visibilityListener);
    }

    /* renamed from: a */
    public void m26384a() {
        if (m26365c()) {
            setVisibility(8);
            Iterator<VisibilityListener> it = this.f18761b.iterator();
            while (it.hasNext()) {
                it.next().mo26279c(getVisibility());
            }
            removeCallbacks(this.f18782s);
            removeCallbacks(this.f18783t);
            this.f18758W = -9223372036854775807L;
        }
    }

    /* renamed from: b */
    public final void m26369b(Player player) {
        int playbackState = player.getPlaybackState();
        if (playbackState == 1) {
            PlaybackPreparer playbackPreparer = this.f18745J;
            if (playbackPreparer != null) {
                playbackPreparer.m30283a();
            } else {
                this.f18743H.mo30759c(player);
            }
        } else if (playbackState == 4) {
            m26379a(player, player.mo30159g(), -9223372036854775807L);
        }
        this.f18743H.mo30758c(player, true);
    }

    /* renamed from: a */
    public final void m26371a(boolean z, boolean z2, @Nullable View view) {
        if (view != null) {
            view.setEnabled(z2);
            view.setAlpha(z2 ? this.f18738C : this.f18739D);
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* renamed from: a */
    public final void m26378a(Player player, long j) {
        int i;
        Timeline m = player.mo30147m();
        if (this.f18748M && !m.m30081c()) {
            int b = m.mo27793b();
            i = 0;
            while (true) {
                long d = m.m30086a(i, this.f18781r).m30059d();
                if (j < d) {
                    break;
                } else if (i == b - 1) {
                    j = d;
                    break;
                } else {
                    j -= d;
                    i++;
                }
            }
        } else {
            i = player.mo30159g();
        }
        m26379a(player, i, j);
        m26350j();
    }

    /* renamed from: a */
    public final boolean m26379a(Player player, int i, long j) {
        return this.f18743H.mo30768a(player, i, j);
    }

    /* renamed from: a */
    public boolean m26381a(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        Player player = this.f18742G;
        if (player == null || !m26383a(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (player.getPlaybackState() == 4) {
                return true;
            }
            this.f18743H.mo30762b(player);
            return true;
        } else if (keyCode == 89) {
            this.f18743H.mo30770a(player);
            return true;
        } else if (keyEvent.getRepeatCount() != 0) {
            return true;
        } else {
            if (keyCode == 79 || keyCode == 85) {
                m26364c(player);
                return true;
            } else if (keyCode == 87) {
                this.f18743H.mo30755e(player);
                return true;
            } else if (keyCode == 88) {
                this.f18743H.mo30756d(player);
                return true;
            } else if (keyCode == 126) {
                m26369b(player);
                return true;
            } else if (keyCode != 127) {
                return true;
            } else {
                m26380a(player);
                return true;
            }
        }
    }

    /* renamed from: a */
    public final void m26380a(Player player) {
        this.f18743H.mo30758c(player, false);
    }

    /* renamed from: a */
    public static boolean m26377a(Timeline timeline, Timeline.Window window) {
        if (timeline.mo27793b() > 100) {
            return false;
        }
        int b = timeline.mo27793b();
        for (int i = 0; i < b; i++) {
            if (timeline.m30086a(i, window).f14355r == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static int m26382a(TypedArray typedArray, int i) {
        return typedArray.getInt(C3120R.styleable.PlayerControlView_repeat_toggle_modes, i);
    }
}
