package com.google.android.exoplayer2.p338ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.p338ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p338ui.PlayerControlView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ErrorMessageProvider;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import com.tencent.smtt.sdk.TbsReaderView;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p013c.p017b.p018a.p019a.C0777V;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout implements AdViewProvider {

    /* renamed from: A */
    public boolean f18803A;

    /* renamed from: a */
    public final ComponentListener f18804a;
    @Nullable

    /* renamed from: b */
    public final AspectRatioFrameLayout f18805b;
    @Nullable

    /* renamed from: c */
    public final View f18806c;
    @Nullable

    /* renamed from: d */
    public final View f18807d;

    /* renamed from: e */
    public final boolean f18808e;
    @Nullable

    /* renamed from: f */
    public final ImageView f18809f;
    @Nullable

    /* renamed from: g */
    public final SubtitleView f18810g;
    @Nullable

    /* renamed from: h */
    public final View f18811h;
    @Nullable

    /* renamed from: i */
    public final TextView f18812i;
    @Nullable

    /* renamed from: j */
    public final PlayerControlView f18813j;
    @Nullable

    /* renamed from: k */
    public final FrameLayout f18814k;
    @Nullable

    /* renamed from: l */
    public final FrameLayout f18815l;
    @Nullable

    /* renamed from: m */
    public Player f18816m;

    /* renamed from: n */
    public boolean f18817n;
    @Nullable

    /* renamed from: o */
    public PlayerControlView.VisibilityListener f18818o;

    /* renamed from: p */
    public boolean f18819p;
    @Nullable

    /* renamed from: q */
    public Drawable f18820q;

    /* renamed from: r */
    public int f18821r;

    /* renamed from: s */
    public boolean f18822s;
    @Nullable

    /* renamed from: t */
    public ErrorMessageProvider<? super ExoPlaybackException> f18823t;
    @Nullable

    /* renamed from: u */
    public CharSequence f18824u;

    /* renamed from: v */
    public int f18825v;

    /* renamed from: w */
    public boolean f18826w;

    /* renamed from: x */
    public boolean f18827x;

    /* renamed from: y */
    public boolean f18828y;

    /* renamed from: z */
    public int f18829z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$ComponentListener */
    /* loaded from: classes.dex */
    private final class ComponentListener implements Player.Listener, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.VisibilityListener {

        /* renamed from: a */
        public final Timeline.Period f18830a = new Timeline.Period();
        @Nullable

        /* renamed from: b */
        public Object f18831b;

        public ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo22a() {
            p013c.p017b.p018a.p019a.Player.m36103a(this);
        }

        @Override // com.google.android.exoplayer2.audio.AudioListener
        /* renamed from: a */
        public /* synthetic */ void mo21a(float f) {
            C0777V.m36080a(this, f);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo20a(int i) {
            C0777V.m36079a((Player.Listener) this, i);
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: a */
        public /* synthetic */ void mo19a(int i, int i2) {
            C0777V.m36078a(this, i, i2);
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: a */
        public void mo18a(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (PlayerView.this.f18807d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (PlayerView.this.f18829z != 0) {
                    PlayerView.this.f18807d.removeOnLayoutChangeListener(this);
                }
                PlayerView.this.f18829z = i3;
                if (PlayerView.this.f18829z != 0) {
                    PlayerView.this.f18807d.addOnLayoutChangeListener(this);
                }
                PlayerView.m26306b((TextureView) PlayerView.this.f18807d, PlayerView.this.f18829z);
            }
            PlayerView playerView = PlayerView.this;
            AspectRatioFrameLayout aspectRatioFrameLayout = playerView.f18805b;
            if (PlayerView.this.f18808e) {
                f2 = 0.0f;
            }
            playerView.m26314a(aspectRatioFrameLayout, f2);
        }

        @Override // com.google.android.exoplayer2.device.DeviceListener
        /* renamed from: a */
        public /* synthetic */ void mo17a(int i, boolean z) {
            C0777V.m36077a(this, i, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
            C0777V.m36075a(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
            C0777V.m36074a(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo14a(Player.Commands commands) {
            C0777V.m36072a(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo13a(Player player, Player.Events events) {
            C0777V.m36070a(this, player, events);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo12a(Timeline timeline, int i) {
            C0777V.m36069a(this, timeline, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
            p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
        }

        @Override // com.google.android.exoplayer2.device.DeviceListener
        /* renamed from: a */
        public /* synthetic */ void mo10a(DeviceInfo deviceInfo) {
            C0777V.m36068a(this, deviceInfo);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo9a(List<Metadata> list) {
            C0777V.m36060b(this, list);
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

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: b */
        public void mo6b() {
            if (PlayerView.this.f18806c != null) {
                PlayerView.this.f18806c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo5b(int i) {
            p013c.p017b.p018a.p019a.Player.m36085c(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: b */
        public /* synthetic */ void mo4b(boolean z) {
            C0777V.m36059b(this, z);
        }

        @Override // com.google.android.exoplayer2.p338ui.PlayerControlView.VisibilityListener
        /* renamed from: c */
        public void mo26279c(int i) {
            PlayerView.this.m26290i();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.m26294g();
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(List<Cue> list) {
            if (PlayerView.this.f18810g != null) {
                PlayerView.this.f18810g.onCues(list);
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C0777V.m36063a(this, z);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m26306b((TextureView) view, PlayerView.this.f18829z);
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        public /* synthetic */ void onMetadata(Metadata metadata) {
            C0777V.m36067a(this, metadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView.this.m26292h();
            PlayerView.this.m26288j();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            C0777V.m36073a(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlaybackStateChanged(int i) {
            PlayerView.this.m26292h();
            PlayerView.this.m26286k();
            PlayerView.this.m26288j();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            C0777V.m36076a(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            if (PlayerView.this.m26300d() && PlayerView.this.f18827x) {
                PlayerView.this.m26303c();
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C0777V.m36061b(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C0777V.m36058c(this, z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioListener, com.google.android.exoplayer2.audio.AudioRendererEventListener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            C0777V.m36057d(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            Player player = PlayerView.this.f18816m;
            Assertions.m25717a(player);
            Player player2 = player;
            Timeline m = player2.mo30147m();
            if (m.m30081c()) {
                this.f18831b = null;
            } else if (!player2.mo30149l().m27961a()) {
                this.f18831b = m.mo27152a(player2.mo30138r(), this.f18830a, true).f14328c;
            } else {
                Object obj = this.f18831b;
                if (obj != null) {
                    int a = m.mo27794a(obj);
                    if (a != -1) {
                        if (player2.mo30159g() == m.m30088a(a, this.f18830a).f14329d) {
                            return;
                        }
                    }
                    this.f18831b = null;
                }
            }
            PlayerView.this.m26301c(false);
        }

        @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            C0777V.m36065a(this, videoSize);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$ShowBuffering */
    /* loaded from: classes.dex */
    public @interface ShowBuffering {
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public final boolean m26320a(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f18816m;
        if (player != null && player.mo30189b()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean a = m26320a(keyEvent.getKeyCode());
        if (a && m26282m() && !this.f18813j.m26365c()) {
            m26309a(true);
            return true;
        } else if (m26317a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m26309a(true);
            return true;
        } else {
            if (a && m26282m()) {
                m26309a(true);
            }
            return false;
        }
    }

    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f18815l;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f18813j;
        if (playerControlView != null) {
            arrayList.add(new AdOverlayInfo(playerControlView, 0));
        }
        return ImmutableList.m18421a((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f18814k;
        Assertions.m25711b(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.f18826w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f18828y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f18825v;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f18820q;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f18815l;
    }

    @Nullable
    public Player getPlayer() {
        return this.f18816m;
    }

    public int getResizeMode() {
        Assertions.m25712b(this.f18805b);
        return this.f18805b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f18810g;
    }

    public boolean getUseArtwork() {
        return this.f18819p;
    }

    public boolean getUseController() {
        return this.f18817n;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f18807d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m26282m() || this.f18816m == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f18803A = true;
            return true;
        } else if (action != 1 || !this.f18803A) {
            return false;
        } else {
            this.f18803A = false;
            performClick();
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m26282m() || this.f18816m == null) {
            return false;
        }
        m26309a(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m26294g();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.AspectRatioListener aspectRatioListener) {
        Assertions.m25712b(this.f18805b);
        this.f18805b.setAspectRatioListener(aspectRatioListener);
    }

    public void setControlDispatcher(ControlDispatcher controlDispatcher) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setControlDispatcher(controlDispatcher);
    }

    public void setControllerAutoShow(boolean z) {
        this.f18826w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f18827x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18828y = z;
        m26290i();
    }

    public void setControllerShowTimeoutMs(int i) {
        Assertions.m25712b(this.f18813j);
        this.f18825v = i;
        if (this.f18813j.m26365c()) {
            m26296f();
        }
    }

    public void setControllerVisibilityListener(@Nullable PlayerControlView.VisibilityListener visibilityListener) {
        Assertions.m25712b(this.f18813j);
        PlayerControlView.VisibilityListener visibilityListener2 = this.f18818o;
        if (visibilityListener2 != visibilityListener) {
            if (visibilityListener2 != null) {
                this.f18813j.m26368b(visibilityListener2);
            }
            this.f18818o = visibilityListener;
            if (visibilityListener != null) {
                this.f18813j.m26376a(visibilityListener);
            }
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m25710b(this.f18812i != null);
        this.f18824u = charSequence;
        m26286k();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f18820q != drawable) {
            this.f18820q = drawable;
            m26301c(false);
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider) {
        if (this.f18823t != errorMessageProvider) {
            this.f18823t = errorMessageProvider;
            m26286k();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f18822s != z) {
            this.f18822s = z;
            m26301c(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(@Nullable PlaybackPreparer playbackPreparer) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setPlaybackPreparer(playbackPreparer);
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.m25710b(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m25714a(player == null || player.mo30145n() == Looper.getMainLooper());
        Player player2 = this.f18816m;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo30214a((Player.Listener) this.f18804a);
                if (player2.mo30282a(21)) {
                    View view = this.f18807d;
                    if (view instanceof TextureView) {
                        player2.mo30184b((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        player2.mo30185b((SurfaceView) view);
                    }
                }
            }
            SubtitleView subtitleView = this.f18810g;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            this.f18816m = player;
            if (m26282m()) {
                this.f18813j.setPlayer(player);
            }
            m26292h();
            m26286k();
            m26301c(true);
            if (player != null) {
                if (player.mo30282a(21)) {
                    View view2 = this.f18807d;
                    if (view2 instanceof TextureView) {
                        player.mo30217a((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        player.mo30218a((SurfaceView) view2);
                    }
                }
                if (this.f18810g != null && player.mo30282a(22)) {
                    this.f18810g.setCues(player.mo30155i());
                }
                player.mo30182b((Player.Listener) this.f18804a);
                m26309a(false);
                return;
            }
            m26303c();
        }
    }

    public void setRepeatToggleModes(int i) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        Assertions.m25712b(this.f18805b);
        this.f18805b.setResizeMode(i);
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setRewindIncrementMs(i);
    }

    public void setShowBuffering(int i) {
        if (this.f18821r != i) {
            this.f18821r = i;
            m26292h();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        Assertions.m25712b(this.f18813j);
        this.f18813j.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f18806c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        Assertions.m25710b(!z || this.f18809f != null);
        if (this.f18819p != z) {
            this.f18819p = z;
            m26301c(false);
        }
    }

    public void setUseController(boolean z) {
        Assertions.m25710b(!z || this.f18813j != null);
        if (this.f18817n != z) {
            this.f18817n = z;
            if (m26282m()) {
                this.f18813j.setPlayer(this.f18816m);
            } else {
                PlayerControlView playerControlView = this.f18813j;
                if (playerControlView != null) {
                    playerControlView.m26384a();
                    this.f18813j.setPlayer(null);
                }
            }
            m26290i();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f18807d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public PlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m26304b(boolean z) {
        if (m26282m()) {
            this.f18813j.setShowTimeoutMs(z ? 0 : this.f18825v);
            this.f18813j.m26358f();
        }
    }

    /* renamed from: c */
    public void m26303c() {
        PlayerControlView playerControlView = this.f18813j;
        if (playerControlView != null) {
            playerControlView.m26384a();
        }
    }

    /* renamed from: d */
    public final boolean m26300d() {
        Player player = this.f18816m;
        return player != null && player.mo30189b() && this.f18816m.mo30139q();
    }

    /* renamed from: e */
    public final boolean m26298e() {
        Player player = this.f18816m;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        return this.f18826w && (playbackState == 1 || playbackState == 4 || !this.f18816m.mo30139q());
    }

    /* renamed from: f */
    public void m26296f() {
        m26304b(m26298e());
    }

    /* renamed from: g */
    public final boolean m26294g() {
        if (!m26282m() || this.f18816m == null) {
            return false;
        }
        if (!this.f18813j.m26365c()) {
            m26309a(true);
        } else if (this.f18828y) {
            this.f18813j.m26384a();
        }
        return true;
    }

    /* renamed from: h */
    public final void m26292h() {
        int i;
        if (this.f18811h != null) {
            Player player = this.f18816m;
            boolean z = true;
            int i2 = 0;
            if (player == null || player.getPlaybackState() != 2 || ((i = this.f18821r) != 2 && (i != 1 || !this.f18816m.mo30139q()))) {
                z = false;
            }
            View view = this.f18811h;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* renamed from: i */
    public final void m26290i() {
        PlayerControlView playerControlView = this.f18813j;
        String str = null;
        if (playerControlView == null || !this.f18817n) {
            setContentDescription(null);
        } else if (playerControlView.getVisibility() == 0) {
            if (this.f18828y) {
                str = getResources().getString(C3120R.string.exo_controls_hide);
            }
            setContentDescription(str);
        } else {
            setContentDescription(getResources().getString(C3120R.string.exo_controls_show));
        }
    }

    /* renamed from: j */
    public final void m26288j() {
        if (!m26300d() || !this.f18827x) {
            m26309a(false);
        } else {
            m26303c();
        }
    }

    /* renamed from: k */
    public final void m26286k() {
        ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider;
        TextView textView = this.f18812i;
        if (textView != null) {
            CharSequence charSequence = this.f18824u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f18812i.setVisibility(0);
                return;
            }
            Player player = this.f18816m;
            ExoPlaybackException h = player != null ? player.mo30157h() : null;
            if (h == null || (errorMessageProvider = this.f18823t) == null) {
                this.f18812i.setVisibility(8);
                return;
            }
            this.f18812i.setText((CharSequence) errorMessageProvider.m25664a(h).second);
            this.f18812i.setVisibility(0);
        }
    }

    /* renamed from: l */
    public final boolean m26284l() {
        if (!this.f18819p) {
            return false;
        }
        Assertions.m25712b(this.f18809f);
        return true;
    }

    /* renamed from: m */
    public final boolean m26282m() {
        if (!this.f18817n) {
            return false;
        }
        Assertions.m25712b(this.f18813j);
        return true;
    }

    /* JADX WARN: Finally extract failed */
    public PlayerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        this.f18804a = new ComponentListener();
        if (isInEditMode()) {
            this.f18805b = null;
            this.f18806c = null;
            this.f18807d = null;
            this.f18808e = false;
            this.f18809f = null;
            this.f18810g = null;
            this.f18811h = null;
            this.f18812i = null;
            this.f18813j = null;
            this.f18814k = null;
            this.f18815l = null;
            ImageView imageView = new ImageView(context);
            if (Util.f19577a >= 23) {
                m26307b(getResources(), imageView);
            } else {
                m26319a(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C3120R.C3124layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C3120R.styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(C3120R.styleable.PlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(C3120R.styleable.PlayerView_shutter_background_color, 0);
                i8 = obtainStyledAttributes.getResourceId(C3120R.styleable.PlayerView_player_layout_id, i8);
                z3 = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(C3120R.styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(C3120R.styleable.PlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(C3120R.styleable.PlayerView_resize_mode, 0);
                int i9 = obtainStyledAttributes.getInt(C3120R.styleable.PlayerView_show_timeout, TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
                z6 = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerView_auto_show, true);
                i6 = obtainStyledAttributes.getInteger(C3120R.styleable.PlayerView_show_buffering, 0);
                this.f18822s = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerView_keep_content_on_player_reset, this.f18822s);
                boolean z9 = obtainStyledAttributes.getBoolean(C3120R.styleable.PlayerView_hide_during_ads, true);
                obtainStyledAttributes.recycle();
                i7 = i9;
                z2 = z9;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i7 = TbsReaderView.ReaderCallback.GET_BAR_ANIMATING;
            z6 = true;
            i6 = 0;
            z5 = true;
            z4 = false;
            i5 = 0;
            z3 = true;
            i4 = 0;
            z2 = true;
            i3 = 1;
            i2 = 0;
            z = true;
        }
        LayoutInflater.from(context).inflate(i8, this);
        setDescendantFocusability(262144);
        this.f18805b = (AspectRatioFrameLayout) findViewById(C3120R.C3123id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f18805b;
        if (aspectRatioFrameLayout != null) {
            m26313a(aspectRatioFrameLayout, i2);
        }
        this.f18806c = findViewById(C3120R.C3123id.exo_shutter);
        View view = this.f18806c;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.f18805b == null || i3 == 0) {
            this.f18807d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i3 == 2) {
                this.f18807d = new TextureView(context);
            } else if (i3 == 3) {
                this.f18807d = new SphericalGLSurfaceView(context);
                z7 = true;
                this.f18807d.setLayoutParams(layoutParams);
                this.f18807d.setOnClickListener(this.f18804a);
                this.f18807d.setClickable(false);
                this.f18805b.addView(this.f18807d, 0);
            } else if (i3 != 4) {
                this.f18807d = new SurfaceView(context);
            } else {
                this.f18807d = new VideoDecoderGLSurfaceView(context);
            }
            z7 = false;
            this.f18807d.setLayoutParams(layoutParams);
            this.f18807d.setOnClickListener(this.f18804a);
            this.f18807d.setClickable(false);
            this.f18805b.addView(this.f18807d, 0);
        }
        this.f18808e = z7;
        this.f18814k = (FrameLayout) findViewById(C3120R.C3123id.exo_ad_overlay);
        this.f18815l = (FrameLayout) findViewById(C3120R.C3123id.exo_overlay);
        this.f18809f = (ImageView) findViewById(C3120R.C3123id.exo_artwork);
        this.f18819p = z3 && this.f18809f != null;
        if (i4 != 0) {
            this.f18820q = ContextCompat.m40140c(getContext(), i4);
        }
        this.f18810g = (SubtitleView) findViewById(C3120R.C3123id.exo_subtitles);
        SubtitleView subtitleView = this.f18810g;
        if (subtitleView != null) {
            subtitleView.m26066a();
            this.f18810g.m26062b();
        }
        this.f18811h = findViewById(C3120R.C3123id.exo_buffering);
        View view2 = this.f18811h;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f18821r = i6;
        this.f18812i = (TextView) findViewById(C3120R.C3123id.exo_error_message);
        TextView textView = this.f18812i;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(C3120R.C3123id.exo_controller);
        View findViewById = findViewById(C3120R.C3123id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f18813j = playerControlView;
            z8 = false;
        } else if (findViewById != null) {
            z8 = false;
            this.f18813j = new PlayerControlView(context, null, 0, attributeSet);
            this.f18813j.setId(C3120R.C3123id.exo_controller);
            this.f18813j.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f18813j, indexOfChild);
        } else {
            z8 = false;
            this.f18813j = null;
        }
        this.f18825v = this.f18813j == null ? 0 : i7;
        this.f18828y = z6;
        this.f18826w = z5;
        this.f18827x = z2;
        if (z && this.f18813j != null) {
            z8 = true;
        }
        this.f18817n = z8;
        m26303c();
        m26290i();
        PlayerControlView playerControlView2 = this.f18813j;
        if (playerControlView2 != null) {
            playerControlView2.m26376a(this.f18804a);
        }
    }

    /* renamed from: c */
    public final void m26301c(boolean z) {
        Player player = this.f18816m;
        if (player != null && !player.mo30149l().m27961a()) {
            if (z && !this.f18822s) {
                m26321a();
            }
            if (TrackSelectionUtil.m26502a(player.mo30143o(), 2)) {
                m26308b();
                return;
            }
            m26321a();
            if (m26284l()) {
                for (Metadata metadata : player.mo30162e()) {
                    if (m26315a(metadata)) {
                        return;
                    }
                }
                if (m26318a(this.f18820q)) {
                    return;
                }
            }
            m26308b();
        } else if (!this.f18822s) {
            m26308b();
            m26321a();
        }
    }

    /* renamed from: a */
    public boolean m26317a(KeyEvent keyEvent) {
        return m26282m() && this.f18813j.m26381a(keyEvent);
    }

    /* renamed from: b */
    public final void m26308b() {
        ImageView imageView = this.f18809f;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f18809f.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m26314a(@Nullable AspectRatioFrameLayout aspectRatioFrameLayout, float f) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: a */
    public final void m26309a(boolean z) {
        if ((!m26300d() || !this.f18827x) && m26282m()) {
            boolean z2 = this.f18813j.m26365c() && this.f18813j.getShowTimeoutMs() <= 0;
            boolean e = m26298e();
            if (z || z2 || e) {
                m26304b(e);
            }
        }
    }

    /* renamed from: b */
    public static void m26307b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C3120R.C3122drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C3120R.C3121color.exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    public static void m26306b(TextureView textureView, int i) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (!(width == 0.0f || height == 0.0f || i == 0)) {
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            matrix.postRotate(i, f, f2);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f, f2);
        }
        textureView.setTransform(matrix);
    }

    /* renamed from: a */
    public final boolean m26315a(Metadata metadata) {
        byte[] bArr;
        int i;
        int i2 = -1;
        boolean z = false;
        for (int i3 = 0; i3 < metadata.m28504a(); i3++) {
            Metadata.Entry a = metadata.m28503a(i3);
            if (a instanceof ApicFrame) {
                ApicFrame apicFrame = (ApicFrame) a;
                bArr = apicFrame.f16247e;
                i = apicFrame.f16246d;
            } else if (a instanceof PictureFrame) {
                PictureFrame pictureFrame = (PictureFrame) a;
                bArr = pictureFrame.f16229h;
                i = pictureFrame.f16222a;
            } else {
                continue;
            }
            if (i2 == -1 || i == 3) {
                z = m26318a(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                if (i == 3) {
                    break;
                }
                i2 = i;
            }
        }
        return z;
    }

    /* renamed from: a */
    public final boolean m26318a(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m26314a(this.f18805b, intrinsicWidth / intrinsicHeight);
                this.f18809f.setImageDrawable(drawable);
                this.f18809f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m26321a() {
        View view = this.f18806c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: a */
    public static void m26319a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C3120R.C3122drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C3120R.C3121color.exo_edit_mode_background_color));
    }

    /* renamed from: a */
    public static void m26313a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }
}
