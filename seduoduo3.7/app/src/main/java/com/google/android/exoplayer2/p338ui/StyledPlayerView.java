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
import com.google.android.exoplayer2.p338ui.StyledPlayerControlView;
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

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView */
/* loaded from: classes.dex */
public class StyledPlayerView extends FrameLayout implements AdViewProvider {

    /* renamed from: A */
    public boolean f18972A;

    /* renamed from: a */
    public final ComponentListener f18973a;
    @Nullable

    /* renamed from: b */
    public final AspectRatioFrameLayout f18974b;
    @Nullable

    /* renamed from: c */
    public final View f18975c;
    @Nullable

    /* renamed from: d */
    public final View f18976d;

    /* renamed from: e */
    public final boolean f18977e;
    @Nullable

    /* renamed from: f */
    public final ImageView f18978f;
    @Nullable

    /* renamed from: g */
    public final SubtitleView f18979g;
    @Nullable

    /* renamed from: h */
    public final View f18980h;
    @Nullable

    /* renamed from: i */
    public final TextView f18981i;
    @Nullable

    /* renamed from: j */
    public final StyledPlayerControlView f18982j;
    @Nullable

    /* renamed from: k */
    public final FrameLayout f18983k;
    @Nullable

    /* renamed from: l */
    public final FrameLayout f18984l;
    @Nullable

    /* renamed from: m */
    public Player f18985m;

    /* renamed from: n */
    public boolean f18986n;
    @Nullable

    /* renamed from: o */
    public StyledPlayerControlView.VisibilityListener f18987o;

    /* renamed from: p */
    public boolean f18988p;
    @Nullable

    /* renamed from: q */
    public Drawable f18989q;

    /* renamed from: r */
    public int f18990r;

    /* renamed from: s */
    public boolean f18991s;
    @Nullable

    /* renamed from: t */
    public ErrorMessageProvider<? super ExoPlaybackException> f18992t;
    @Nullable

    /* renamed from: u */
    public CharSequence f18993u;

    /* renamed from: v */
    public int f18994v;

    /* renamed from: w */
    public boolean f18995w;

    /* renamed from: x */
    public boolean f18996x;

    /* renamed from: y */
    public boolean f18997y;

    /* renamed from: z */
    public int f18998z;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$ComponentListener */
    /* loaded from: classes.dex */
    private final class ComponentListener implements Player.Listener, View.OnLayoutChangeListener, View.OnClickListener, StyledPlayerControlView.VisibilityListener {

        /* renamed from: a */
        public final Timeline.Period f18999a = new Timeline.Period();
        @Nullable

        /* renamed from: b */
        public Object f19000b;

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
            if (StyledPlayerView.this.f18976d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (StyledPlayerView.this.f18998z != 0) {
                    StyledPlayerView.this.f18976d.removeOnLayoutChangeListener(this);
                }
                StyledPlayerView.this.f18998z = i3;
                if (StyledPlayerView.this.f18998z != 0) {
                    StyledPlayerView.this.f18976d.addOnLayoutChangeListener(this);
                }
                StyledPlayerView.m26101b((TextureView) StyledPlayerView.this.f18976d, StyledPlayerView.this.f18998z);
            }
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            AspectRatioFrameLayout aspectRatioFrameLayout = styledPlayerView.f18974b;
            if (StyledPlayerView.this.f18977e) {
                f2 = 0.0f;
            }
            styledPlayerView.m26109a(aspectRatioFrameLayout, f2);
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
            if (StyledPlayerView.this.f18975c != null) {
                StyledPlayerView.this.f18975c.setVisibility(4);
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

        @Override // com.google.android.exoplayer2.p338ui.StyledPlayerControlView.VisibilityListener
        /* renamed from: c */
        public void mo26074c(int i) {
            StyledPlayerView.this.m26085i();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerView.this.m26089g();
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(List<Cue> list) {
            if (StyledPlayerView.this.f18979g != null) {
                StyledPlayerView.this.f18979g.onCues(list);
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C0777V.m36063a(this, z);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StyledPlayerView.m26101b((TextureView) view, StyledPlayerView.this.f18998z);
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        public /* synthetic */ void onMetadata(Metadata metadata) {
            C0777V.m36067a(this, metadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            StyledPlayerView.this.m26087h();
            StyledPlayerView.this.m26083j();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            C0777V.m36073a(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlaybackStateChanged(int i) {
            StyledPlayerView.this.m26087h();
            StyledPlayerView.this.m26081k();
            StyledPlayerView.this.m26083j();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            C0777V.m36076a(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            if (StyledPlayerView.this.m26095d() && StyledPlayerView.this.f18996x) {
                StyledPlayerView.this.m26098c();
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
            Player player = StyledPlayerView.this.f18985m;
            Assertions.m25717a(player);
            Player player2 = player;
            Timeline m = player2.mo30147m();
            if (m.m30081c()) {
                this.f19000b = null;
            } else if (!player2.mo30149l().m27961a()) {
                this.f19000b = m.mo27152a(player2.mo30138r(), this.f18999a, true).f14328c;
            } else {
                Object obj = this.f19000b;
                if (obj != null) {
                    int a = m.mo27794a(obj);
                    if (a != -1) {
                        if (player2.mo30159g() == m.m30088a(a, this.f18999a).f14329d) {
                            return;
                        }
                    }
                    this.f19000b = null;
                }
            }
            StyledPlayerView.this.m26096c(false);
        }

        @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            C0777V.m36065a(this, videoSize);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$ShowBuffering */
    /* loaded from: classes.dex */
    public @interface ShowBuffering {
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public final boolean m26115a(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f18985m;
        if (player != null && player.mo30189b()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean a = m26115a(keyEvent.getKeyCode());
        if (a && m26077m() && !this.f18982j.m26221d()) {
            m26104a(true);
            return true;
        } else if (m26112a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            m26104a(true);
            return true;
        } else {
            if (a && m26077m()) {
                m26104a(true);
            }
            return false;
        }
    }

    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f18984l;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f18982j;
        if (styledPlayerControlView != null) {
            arrayList.add(new AdOverlayInfo(styledPlayerControlView, 0));
        }
        return ImmutableList.m18421a((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f18983k;
        Assertions.m25711b(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.f18995w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f18997y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f18994v;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f18989q;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.f18984l;
    }

    @Nullable
    public Player getPlayer() {
        return this.f18985m;
    }

    public int getResizeMode() {
        Assertions.m25712b(this.f18974b);
        return this.f18974b.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f18979g;
    }

    public boolean getUseArtwork() {
        return this.f18988p;
    }

    public boolean getUseController() {
        return this.f18986n;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.f18976d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m26077m() || this.f18985m == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f18972A = true;
            return true;
        } else if (action != 1 || !this.f18972A) {
            return false;
        } else {
            this.f18972A = false;
            return performClick();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m26077m() || this.f18985m == null) {
            return false;
        }
        m26104a(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m26089g();
    }

    public void setAspectRatioListener(@Nullable AspectRatioFrameLayout.AspectRatioListener aspectRatioListener) {
        Assertions.m25712b(this.f18974b);
        this.f18974b.setAspectRatioListener(aspectRatioListener);
    }

    public void setControlDispatcher(ControlDispatcher controlDispatcher) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setControlDispatcher(controlDispatcher);
    }

    public void setControllerAutoShow(boolean z) {
        this.f18995w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f18996x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18997y = z;
        m26085i();
    }

    public void setControllerOnFullScreenModeChangedListener(@Nullable StyledPlayerControlView.OnFullScreenModeChangedListener onFullScreenModeChangedListener) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setOnFullScreenModeChangedListener(onFullScreenModeChangedListener);
    }

    public void setControllerShowTimeoutMs(int i) {
        Assertions.m25712b(this.f18982j);
        this.f18994v = i;
        if (this.f18982j.m26221d()) {
            m26091f();
        }
    }

    public void setControllerVisibilityListener(@Nullable StyledPlayerControlView.VisibilityListener visibilityListener) {
        Assertions.m25712b(this.f18982j);
        StyledPlayerControlView.VisibilityListener visibilityListener2 = this.f18987o;
        if (visibilityListener2 != visibilityListener) {
            if (visibilityListener2 != null) {
                this.f18982j.m26226b(visibilityListener2);
            }
            this.f18987o = visibilityListener;
            if (visibilityListener != null) {
                this.f18982j.m26238a(visibilityListener);
            }
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m25710b(this.f18981i != null);
        this.f18993u = charSequence;
        m26081k();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f18989q != drawable) {
            this.f18989q = drawable;
            m26096c(false);
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider) {
        if (this.f18992t != errorMessageProvider) {
            this.f18992t = errorMessageProvider;
            m26081k();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f18991s != z) {
            this.f18991s = z;
            m26096c(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(@Nullable PlaybackPreparer playbackPreparer) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setPlaybackPreparer(playbackPreparer);
    }

    public void setPlayer(@Nullable Player player) {
        Assertions.m25710b(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m25714a(player == null || player.mo30145n() == Looper.getMainLooper());
        Player player2 = this.f18985m;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo30214a((Player.Listener) this.f18973a);
                View view = this.f18976d;
                if (view instanceof TextureView) {
                    player2.mo30184b((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    player2.mo30185b((SurfaceView) view);
                }
            }
            SubtitleView subtitleView = this.f18979g;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            this.f18985m = player;
            if (m26077m()) {
                this.f18982j.setPlayer(player);
            }
            m26087h();
            m26081k();
            m26096c(true);
            if (player != null) {
                if (player.mo30282a(21)) {
                    View view2 = this.f18976d;
                    if (view2 instanceof TextureView) {
                        player.mo30217a((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        player.mo30218a((SurfaceView) view2);
                    }
                }
                if (this.f18979g != null && player.mo30282a(22)) {
                    this.f18979g.setCues(player.mo30155i());
                }
                player.mo30182b((Player.Listener) this.f18973a);
                m26104a(false);
                return;
            }
            m26098c();
        }
    }

    public void setRepeatToggleModes(int i) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        Assertions.m25712b(this.f18974b);
        this.f18974b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.f18990r != i) {
            this.f18990r = i;
            m26087h();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        Assertions.m25712b(this.f18982j);
        this.f18982j.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f18975c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        Assertions.m25710b(!z || this.f18978f != null);
        if (this.f18988p != z) {
            this.f18988p = z;
            m26096c(false);
        }
    }

    public void setUseController(boolean z) {
        Assertions.m25710b(!z || this.f18982j != null);
        if (this.f18986n != z) {
            this.f18986n = z;
            if (m26077m()) {
                this.f18982j.setPlayer(this.f18985m);
            } else {
                StyledPlayerControlView styledPlayerControlView = this.f18982j;
                if (styledPlayerControlView != null) {
                    styledPlayerControlView.m26253a();
                    this.f18982j.setPlayer(null);
                }
            }
            m26085i();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f18976d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public StyledPlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m26099b(boolean z) {
        if (m26077m()) {
            this.f18982j.setShowTimeoutMs(z ? 0 : this.f18994v);
            this.f18982j.m26211i();
        }
    }

    /* renamed from: c */
    public void m26098c() {
        StyledPlayerControlView styledPlayerControlView = this.f18982j;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.m26253a();
        }
    }

    /* renamed from: d */
    public final boolean m26095d() {
        Player player = this.f18985m;
        return player != null && player.mo30189b() && this.f18985m.mo30139q();
    }

    /* renamed from: e */
    public final boolean m26093e() {
        Player player = this.f18985m;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        if (this.f18995w && !this.f18985m.mo30147m().m30081c()) {
            if (playbackState == 1 || playbackState == 4) {
                return true;
            }
            Player player2 = this.f18985m;
            Assertions.m25717a(player2);
            if (!player2.mo30139q()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public void m26091f() {
        m26099b(m26093e());
    }

    /* renamed from: g */
    public final boolean m26089g() {
        if (m26077m() && this.f18985m != null) {
            if (!this.f18982j.m26221d()) {
                m26104a(true);
                return true;
            } else if (this.f18997y) {
                this.f18982j.m26253a();
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public final void m26087h() {
        int i;
        if (this.f18980h != null) {
            Player player = this.f18985m;
            boolean z = true;
            int i2 = 0;
            if (player == null || player.getPlaybackState() != 2 || ((i = this.f18990r) != 2 && (i != 1 || !this.f18985m.mo30139q()))) {
                z = false;
            }
            View view = this.f18980h;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* renamed from: i */
    public final void m26085i() {
        StyledPlayerControlView styledPlayerControlView = this.f18982j;
        String str = null;
        if (styledPlayerControlView == null || !this.f18986n) {
            setContentDescription(null);
        } else if (styledPlayerControlView.m26221d()) {
            if (this.f18997y) {
                str = getResources().getString(C3120R.string.exo_controls_hide);
            }
            setContentDescription(str);
        } else {
            setContentDescription(getResources().getString(C3120R.string.exo_controls_show));
        }
    }

    /* renamed from: j */
    public final void m26083j() {
        if (!m26095d() || !this.f18996x) {
            m26104a(false);
        } else {
            m26098c();
        }
    }

    /* renamed from: k */
    public final void m26081k() {
        ErrorMessageProvider<? super ExoPlaybackException> errorMessageProvider;
        TextView textView = this.f18981i;
        if (textView != null) {
            CharSequence charSequence = this.f18993u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f18981i.setVisibility(0);
                return;
            }
            Player player = this.f18985m;
            ExoPlaybackException h = player != null ? player.mo30157h() : null;
            if (h == null || (errorMessageProvider = this.f18992t) == null) {
                this.f18981i.setVisibility(8);
                return;
            }
            this.f18981i.setText((CharSequence) errorMessageProvider.m25664a(h).second);
            this.f18981i.setVisibility(0);
        }
    }

    /* renamed from: l */
    public final boolean m26079l() {
        if (!this.f18988p) {
            return false;
        }
        Assertions.m25712b(this.f18978f);
        return true;
    }

    /* renamed from: m */
    public final boolean m26077m() {
        if (!this.f18986n) {
            return false;
        }
        Assertions.m25712b(this.f18982j);
        return true;
    }

    /* JADX WARN: Finally extract failed */
    public StyledPlayerView(Context context, @Nullable AttributeSet attributeSet, int i) {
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
        this.f18973a = new ComponentListener();
        if (isInEditMode()) {
            this.f18974b = null;
            this.f18975c = null;
            this.f18976d = null;
            this.f18977e = false;
            this.f18978f = null;
            this.f18979g = null;
            this.f18980h = null;
            this.f18981i = null;
            this.f18982j = null;
            this.f18983k = null;
            this.f18984l = null;
            ImageView imageView = new ImageView(context);
            if (Util.f19577a >= 23) {
                m26102b(getResources(), imageView);
            } else {
                m26114a(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C3120R.C3124layout.exo_styled_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C3120R.styleable.StyledPlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(C3120R.styleable.StyledPlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(C3120R.styleable.StyledPlayerView_shutter_background_color, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C3120R.styleable.StyledPlayerView_player_layout_id, i8);
                z3 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(C3120R.styleable.StyledPlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerView_resize_mode, 0);
                int i9 = obtainStyledAttributes.getInt(C3120R.styleable.StyledPlayerView_show_timeout, TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
                z6 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerView_hide_on_touch, true);
                boolean z9 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerView_auto_show, true);
                i6 = obtainStyledAttributes.getInteger(C3120R.styleable.StyledPlayerView_show_buffering, 0);
                this.f18991s = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerView_keep_content_on_player_reset, this.f18991s);
                boolean z10 = obtainStyledAttributes.getBoolean(C3120R.styleable.StyledPlayerView_hide_during_ads, true);
                obtainStyledAttributes.recycle();
                z5 = z9;
                i7 = i9;
                z2 = z10;
                i8 = resourceId;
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
        this.f18974b = (AspectRatioFrameLayout) findViewById(C3120R.C3123id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f18974b;
        if (aspectRatioFrameLayout != null) {
            m26108a(aspectRatioFrameLayout, i2);
        }
        this.f18975c = findViewById(C3120R.C3123id.exo_shutter);
        View view = this.f18975c;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.f18974b == null || i3 == 0) {
            this.f18976d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i3 == 2) {
                this.f18976d = new TextureView(context);
            } else if (i3 == 3) {
                this.f18976d = new SphericalGLSurfaceView(context);
                z7 = true;
                this.f18976d.setLayoutParams(layoutParams);
                this.f18976d.setOnClickListener(this.f18973a);
                this.f18976d.setClickable(false);
                this.f18974b.addView(this.f18976d, 0);
            } else if (i3 != 4) {
                this.f18976d = new SurfaceView(context);
            } else {
                this.f18976d = new VideoDecoderGLSurfaceView(context);
            }
            z7 = false;
            this.f18976d.setLayoutParams(layoutParams);
            this.f18976d.setOnClickListener(this.f18973a);
            this.f18976d.setClickable(false);
            this.f18974b.addView(this.f18976d, 0);
        }
        this.f18977e = z7;
        this.f18983k = (FrameLayout) findViewById(C3120R.C3123id.exo_ad_overlay);
        this.f18984l = (FrameLayout) findViewById(C3120R.C3123id.exo_overlay);
        this.f18978f = (ImageView) findViewById(C3120R.C3123id.exo_artwork);
        this.f18988p = z3 && this.f18978f != null;
        if (i4 != 0) {
            this.f18989q = ContextCompat.m40140c(getContext(), i4);
        }
        this.f18979g = (SubtitleView) findViewById(C3120R.C3123id.exo_subtitles);
        SubtitleView subtitleView = this.f18979g;
        if (subtitleView != null) {
            subtitleView.m26066a();
            this.f18979g.m26062b();
        }
        this.f18980h = findViewById(C3120R.C3123id.exo_buffering);
        View view2 = this.f18980h;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f18990r = i6;
        this.f18981i = (TextView) findViewById(C3120R.C3123id.exo_error_message);
        TextView textView = this.f18981i;
        if (textView != null) {
            textView.setVisibility(8);
        }
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(C3120R.C3123id.exo_controller);
        View findViewById = findViewById(C3120R.C3123id.exo_controller_placeholder);
        if (styledPlayerControlView != null) {
            this.f18982j = styledPlayerControlView;
            z8 = false;
        } else if (findViewById != null) {
            z8 = false;
            this.f18982j = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.f18982j.setId(C3120R.C3123id.exo_controller);
            this.f18982j.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f18982j, indexOfChild);
        } else {
            z8 = false;
            this.f18982j = null;
        }
        this.f18994v = this.f18982j == null ? 0 : i7;
        this.f18997y = z6;
        this.f18995w = z5;
        this.f18996x = z2;
        if (z && this.f18982j != null) {
            z8 = true;
        }
        this.f18986n = z8;
        StyledPlayerControlView styledPlayerControlView2 = this.f18982j;
        if (styledPlayerControlView2 != null) {
            styledPlayerControlView2.m26229b();
            this.f18982j.m26238a(this.f18973a);
        }
        m26085i();
    }

    /* renamed from: c */
    public final void m26096c(boolean z) {
        Player player = this.f18985m;
        if (player != null && !player.mo30149l().m27961a()) {
            if (z && !this.f18991s) {
                m26116a();
            }
            if (TrackSelectionUtil.m26502a(player.mo30143o(), 2)) {
                m26103b();
                return;
            }
            m26116a();
            if (m26079l()) {
                for (Metadata metadata : player.mo30162e()) {
                    if (m26110a(metadata)) {
                        return;
                    }
                }
                if (m26113a(this.f18989q)) {
                    return;
                }
            }
            m26103b();
        } else if (!this.f18991s) {
            m26103b();
            m26116a();
        }
    }

    /* renamed from: a */
    public boolean m26112a(KeyEvent keyEvent) {
        return m26077m() && this.f18982j.m26250a(keyEvent);
    }

    /* renamed from: b */
    public final void m26103b() {
        ImageView imageView = this.f18978f;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f18978f.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m26109a(@Nullable AspectRatioFrameLayout aspectRatioFrameLayout, float f) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: a */
    public final void m26104a(boolean z) {
        if ((!m26095d() || !this.f18996x) && m26077m()) {
            boolean z2 = this.f18982j.m26221d() && this.f18982j.getShowTimeoutMs() <= 0;
            boolean e = m26093e();
            if (z || z2 || e) {
                m26099b(e);
            }
        }
    }

    /* renamed from: b */
    public static void m26102b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C3120R.C3122drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C3120R.C3121color.exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    public static void m26101b(TextureView textureView, int i) {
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
    public final boolean m26110a(Metadata metadata) {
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
                z = m26113a(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                if (i == 3) {
                    break;
                }
                i2 = i;
            }
        }
        return z;
    }

    /* renamed from: a */
    public final boolean m26113a(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m26109a(this.f18974b, intrinsicWidth / intrinsicHeight);
                this.f18978f.setImageDrawable(drawable);
                this.f18978f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m26116a() {
        View view = this.f18975c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: a */
    public static void m26114a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C3120R.C3122drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C3120R.C3121color.exo_edit_mode_background_color));
    }

    /* renamed from: a */
    public static void m26108a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }
}
