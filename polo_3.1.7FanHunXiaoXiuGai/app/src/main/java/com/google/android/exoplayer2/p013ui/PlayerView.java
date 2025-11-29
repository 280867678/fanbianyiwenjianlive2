package com.google.android.exoplayer2.p013ui;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.p013ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p013ui.PlayerControlView;
import com.google.android.exoplayer2.p013ui.spherical.SphericalSurfaceView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.util.List;
import p067e.p170j.p171a.p172a.C4650x;
import p067e.p170j.p171a.p172a.ControlDispatcher;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.PlaybackPreparer;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p205s0.Cue;
import p067e.p170j.p171a.p172a.p205s0.TextOutput;
import p067e.p170j.p171a.p172a.p214t0.AbstractC4604f;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import p067e.p170j.p171a.p172a.p215u0.p216h.SingleTapListener;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ErrorMessageProvider;
import p067e.p170j.p171a.p172a.p220x0.AbstractC4663n;
import p067e.p170j.p171a.p172a.p220x0.VideoListener;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {
    @Nullable

    /* renamed from: b */
    public final AspectRatioFrameLayout f3678b;

    /* renamed from: c */
    public final View f3679c;
    @Nullable

    /* renamed from: d */
    public final View f3680d;

    /* renamed from: e */
    public final ImageView f3681e;

    /* renamed from: f */
    public final SubtitleView f3682f;
    @Nullable

    /* renamed from: g */
    public final View f3683g;
    @Nullable

    /* renamed from: h */
    public final TextView f3684h;

    /* renamed from: i */
    public final PlayerControlView f3685i;

    /* renamed from: j */
    public final View$OnLayoutChangeListenerC1500b f3686j;

    /* renamed from: k */
    public final FrameLayout f3687k;

    /* renamed from: l */
    public Player f3688l;

    /* renamed from: m */
    public boolean f3689m;

    /* renamed from: n */
    public boolean f3690n;
    @Nullable

    /* renamed from: o */
    public Drawable f3691o;

    /* renamed from: p */
    public int f3692p;

    /* renamed from: q */
    public boolean f3693q;
    @Nullable

    /* renamed from: r */
    public ErrorMessageProvider<? super ExoPlaybackException> f3694r;
    @Nullable

    /* renamed from: s */
    public CharSequence f3695s;

    /* renamed from: t */
    public int f3696t;

    /* renamed from: u */
    public boolean f3697u;

    /* renamed from: v */
    public boolean f3698v;

    /* renamed from: w */
    public boolean f3699w;

    /* renamed from: x */
    public int f3700x;

    public PlayerView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public final boolean m18956a(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player wVar = this.f3688l;
        if (wVar == null || !wVar.mo6389c()) {
            boolean z = false;
            if ((m18956a(keyEvent.getKeyCode()) && this.f3689m && !this.f3685i.m18993e()) || m18953a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                z = true;
            }
            if (z) {
                m18946a(true);
            }
            return z;
        }
        this.f3687k.requestFocus();
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean getControllerAutoShow() {
        return this.f3697u;
    }

    public boolean getControllerHideOnTouch() {
        return this.f3699w;
    }

    public int getControllerShowTimeoutMs() {
        return this.f3696t;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.f3691o;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f3687k;
    }

    public Player getPlayer() {
        return this.f3688l;
    }

    public int getResizeMode() {
        Assertions.m6341b(this.f3678b != null);
        return this.f3678b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f3682f;
    }

    public boolean getUseArtwork() {
        return this.f3690n;
    }

    public boolean getUseController() {
        return this.f3689m;
    }

    public View getVideoSurfaceView() {
        return this.f3680d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        return m18930g();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.f3689m || this.f3688l == null) {
            return false;
        }
        m18946a(true);
        return true;
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC1491b bVar) {
        Assertions.m6341b(this.f3678b != null);
        this.f3678b.setAspectRatioListener(bVar);
    }

    public void setControlDispatcher(@Nullable ControlDispatcher eVar) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setControlDispatcher(eVar);
    }

    public void setControllerAutoShow(boolean z) {
        this.f3697u = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f3698v = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        Assertions.m6341b(this.f3685i != null);
        this.f3699w = z;
    }

    public void setControllerShowTimeoutMs(int i) {
        Assertions.m6341b(this.f3685i != null);
        this.f3696t = i;
        if (this.f3685i.m18993e()) {
            m18932f();
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.AbstractC1498c cVar) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setVisibilityListener(cVar);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m6341b(this.f3684h != null);
        this.f3695s = charSequence;
        m18926i();
    }

    @Deprecated
    public void setDefaultArtwork(@Nullable Bitmap bitmap) {
        setDefaultArtwork(bitmap == null ? null : new BitmapDrawable(getResources(), bitmap));
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super ExoPlaybackException> kVar) {
        if (this.f3694r != kVar) {
            this.f3694r = kVar;
            m18926i();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setFastForwardIncrementMs(int i) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f3693q != z) {
            this.f3693q = z;
            m18937c(false);
        }
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer vVar) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setPlaybackPreparer(vVar);
    }

    public void setPlayer(@Nullable Player wVar) {
        Assertions.m6341b(Looper.myLooper() == Looper.getMainLooper());
        Assertions.m6343a(wVar == null || wVar.mo6374q() == Looper.getMainLooper());
        Player wVar2 = this.f3688l;
        if (wVar2 != wVar) {
            if (wVar2 != null) {
                wVar2.mo6391b(this.f3686j);
                Player.AbstractC4635e i = this.f3688l.mo6382i();
                if (i != null) {
                    i.mo6357b(this.f3686j);
                    View view = this.f3680d;
                    if (view instanceof TextureView) {
                        i.mo6365a((TextureView) view);
                    } else if (view instanceof SphericalSurfaceView) {
                        ((SphericalSurfaceView) view).setVideoComponent(null);
                    } else if (view instanceof SurfaceView) {
                        i.mo6360b((SurfaceView) view);
                    }
                }
                Player.AbstractC4634d u = this.f3688l.mo6370u();
                if (u != null) {
                    u.mo6369a(this.f3686j);
                }
            }
            this.f3688l = wVar;
            if (this.f3689m) {
                this.f3685i.setPlayer(wVar);
            }
            SubtitleView subtitleView = this.f3682f;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            m18928h();
            m18926i();
            m18937c(true);
            if (wVar != null) {
                Player.AbstractC4635e i2 = wVar.mo6382i();
                if (i2 != null) {
                    View view2 = this.f3680d;
                    if (view2 instanceof TextureView) {
                        i2.mo6359b((TextureView) view2);
                    } else if (view2 instanceof SphericalSurfaceView) {
                        ((SphericalSurfaceView) view2).setVideoComponent(i2);
                    } else if (view2 instanceof SurfaceView) {
                        i2.mo6366a((SurfaceView) view2);
                    }
                    i2.mo6363a(this.f3686j);
                }
                Player.AbstractC4634d u2 = wVar.mo6370u();
                if (u2 != null) {
                    u2.mo6368b(this.f3686j);
                }
                wVar.mo6394a(this.f3686j);
                m18946a(false);
                return;
            }
            m18939c();
        }
    }

    public void setRepeatToggleModes(int i) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        Assertions.m6341b(this.f3678b != null);
        this.f3678b.setResizeMode(i);
    }

    public void setRewindIncrementMs(int i) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setRewindIncrementMs(i);
    }

    @Deprecated
    public void setShowBuffering(boolean z) {
        setShowBuffering(z ? 1 : 0);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setShowMultiWindowTimeBar(z);
    }

    public void setShowShuffleButton(boolean z) {
        Assertions.m6341b(this.f3685i != null);
        this.f3685i.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f3679c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        Assertions.m6341b(!z || this.f3681e != null);
        if (this.f3690n != z) {
            this.f3690n = z;
            m18937c(false);
        }
    }

    public void setUseController(boolean z) {
        Assertions.m6341b(!z || this.f3685i != null);
        if (this.f3689m != z) {
            this.f3689m = z;
            if (z) {
                this.f3685i.setPlayer(this.f3688l);
                return;
            }
            PlayerControlView playerControlView = this.f3685i;
            if (playerControlView != null) {
                playerControlView.m19000b();
                this.f3685i.setPlayer(null);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f3680d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$b */
    /* loaded from: classes.dex */
    public final class View$OnLayoutChangeListenerC1500b implements Player.AbstractC4632b, TextOutput, AbstractC4663n, View.OnLayoutChangeListener, SphericalSurfaceView.AbstractC1505c, SingleTapListener {
        public View$OnLayoutChangeListenerC1500b() {
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.AbstractC4663n
        /* renamed from: a */
        public void mo5997a() {
            if (PlayerView.this.f3679c != null) {
                PlayerView.this.f3679c.setVisibility(4);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.AbstractC4663n
        /* renamed from: a */
        public /* synthetic */ void mo5996a(int i, int i2) {
            VideoListener.m5998a(this, i, i2);
        }

        @Override // p067e.p170j.p171a.p172a.p205s0.TextOutput
        public void onCues(List<Cue> list) {
            if (PlayerView.this.f3682f != null) {
                PlayerView.this.f3682f.onCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m18943b((TextureView) view, PlayerView.this.f3700x);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C4650x.m6070a(this, z);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters uVar) {
            C4650x.m6071a(this, uVar);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            C4650x.m6074a(this, exoPlaybackException);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onPlayerStateChanged(boolean z, int i) {
            PlayerView.this.m18928h();
            PlayerView.this.m18926i();
            if (!PlayerView.this.m18936d() || !PlayerView.this.f3698v) {
                PlayerView.this.m18946a(false);
            } else {
                PlayerView.this.m18939c();
            }
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onPositionDiscontinuity(int i) {
            if (PlayerView.this.m18936d() && PlayerView.this.f3698v) {
                PlayerView.this.m18939c();
            }
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C4650x.m6075a(this, i);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onSeekProcessed() {
            C4650x.m6076a(this);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C4650x.m6069b(this, z);
        }

        @Override // p067e.p170j.p171a.p172a.p215u0.p216h.SingleTapListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return PlayerView.this.m18930g();
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public /* synthetic */ void onTimelineChanged(Timeline g0Var, @Nullable Object obj, int i) {
            C4650x.m6072a(this, g0Var, obj, i);
        }

        @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
        public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
            PlayerView.this.m18937c(false);
        }

        @Override // p067e.p170j.p171a.p172a.p220x0.AbstractC4663n
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (PlayerView.this.f3680d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (PlayerView.this.f3700x != 0) {
                    PlayerView.this.f3680d.removeOnLayoutChangeListener(this);
                }
                PlayerView.this.f3700x = i3;
                if (PlayerView.this.f3700x != 0) {
                    PlayerView.this.f3680d.addOnLayoutChangeListener(this);
                }
                PlayerView.m18943b((TextureView) PlayerView.this.f3680d, PlayerView.this.f3700x);
            }
            PlayerView playerView = PlayerView.this;
            playerView.m18957a(f2, playerView.f3678b, PlayerView.this.f3680d);
        }

        @Override // com.google.android.exoplayer2.p013ui.spherical.SphericalSurfaceView.AbstractC1505c
        /* renamed from: a */
        public void mo18901a(@Nullable Surface surface) {
            Player.AbstractC4635e i;
            if (PlayerView.this.f3688l != null && (i = PlayerView.this.f3688l.mo6382i()) != null) {
                i.mo6367a(surface);
            }
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m18939c() {
        PlayerControlView playerControlView = this.f3685i;
        if (playerControlView != null) {
            playerControlView.m19000b();
        }
    }

    /* renamed from: d */
    public final boolean m18936d() {
        Player wVar = this.f3688l;
        return wVar != null && wVar.mo6389c() && this.f3688l.mo6386e();
    }

    /* renamed from: e */
    public final boolean m18934e() {
        Player wVar = this.f3688l;
        if (wVar == null) {
            return true;
        }
        int playbackState = wVar.getPlaybackState();
        return this.f3697u && (playbackState == 1 || playbackState == 4 || !this.f3688l.mo6386e());
    }

    /* renamed from: f */
    public void m18932f() {
        m18940b(m18934e());
    }

    /* renamed from: g */
    public final boolean m18930g() {
        if (!this.f3689m || this.f3688l == null) {
            return false;
        }
        if (!this.f3685i.m18993e()) {
            m18946a(true);
        } else if (this.f3699w) {
            this.f3685i.m19000b();
        }
        return true;
    }

    /* renamed from: h */
    public final void m18928h() {
        int i;
        if (this.f3683g != null) {
            Player wVar = this.f3688l;
            boolean z = true;
            int i2 = 0;
            if (wVar == null || wVar.getPlaybackState() != 2 || ((i = this.f3692p) != 2 && (i != 1 || !this.f3688l.mo6386e()))) {
                z = false;
            }
            View view = this.f3683g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* renamed from: i */
    public final void m18926i() {
        TextView textView = this.f3684h;
        if (textView != null) {
            CharSequence charSequence = this.f3695s;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f3684h.setVisibility(0);
                return;
            }
            ExoPlaybackException exoPlaybackException = null;
            Player wVar = this.f3688l;
            if (!(wVar == null || wVar.getPlaybackState() != 1 || this.f3694r == null)) {
                exoPlaybackException = this.f3688l.mo6385f();
            }
            if (exoPlaybackException != null) {
                this.f3684h.setText((CharSequence) this.f3694r.m6205a(exoPlaybackException).second);
                this.f3684h.setVisibility(0);
                return;
            }
            this.f3684h.setVisibility(8);
        }
    }

    public void setShowBuffering(int i) {
        if (this.f3692p != i) {
            this.f3692p = i;
            m18928h();
        }
    }

    /* JADX WARN: Finally extract failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i) {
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
        int i7;
        boolean z6;
        boolean z7;
        if (isInEditMode()) {
            this.f3678b = null;
            this.f3679c = null;
            this.f3680d = null;
            this.f3681e = null;
            this.f3682f = null;
            this.f3683g = null;
            this.f3684h = null;
            this.f3685i = null;
            this.f3686j = null;
            this.f3687k = null;
            ImageView imageView = new ImageView(context);
            if (C4643i0.f16423a >= 23) {
                m18944b(getResources(), imageView);
            } else {
                m18955a(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = R$layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(R$styleable.PlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(R$styleable.PlayerView_shutter_background_color, 0);
                i8 = obtainStyledAttributes.getResourceId(R$styleable.PlayerView_player_layout_id, i8);
                z3 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(R$styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(R$styleable.PlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(R$styleable.PlayerView_resize_mode, 0);
                int i9 = obtainStyledAttributes.getInt(R$styleable.PlayerView_show_timeout, 5000);
                boolean z8 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_auto_show, true);
                i7 = obtainStyledAttributes.getInteger(R$styleable.PlayerView_show_buffering, 0);
                this.f3693q = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_keep_content_on_player_reset, this.f3693q);
                boolean z9 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_during_ads, true);
                obtainStyledAttributes.recycle();
                z2 = z9;
                i6 = i9;
                z6 = z8;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z6 = true;
            i7 = 0;
            i6 = 5000;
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
        this.f3686j = new View$OnLayoutChangeListenerC1500b();
        setDescendantFocusability(262144);
        this.f3678b = (AspectRatioFrameLayout) findViewById(R$id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f3678b;
        if (aspectRatioFrameLayout != null) {
            m18950a(aspectRatioFrameLayout, i2);
        }
        this.f3679c = findViewById(R$id.exo_shutter);
        View view = this.f3679c;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.f3678b == null || i3 == 0) {
            this.f3680d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i3 == 2) {
                this.f3680d = new TextureView(context);
            } else if (i3 != 3) {
                this.f3680d = new SurfaceView(context);
            } else {
                Assertions.m6341b(C4643i0.f16423a >= 15);
                SphericalSurfaceView sphericalSurfaceView = new SphericalSurfaceView(context);
                sphericalSurfaceView.setSurfaceListener(this.f3686j);
                sphericalSurfaceView.setSingleTapListener(this.f3686j);
                this.f3680d = sphericalSurfaceView;
            }
            this.f3680d.setLayoutParams(layoutParams);
            this.f3678b.addView(this.f3680d, 0);
        }
        this.f3687k = (FrameLayout) findViewById(R$id.exo_overlay);
        this.f3681e = (ImageView) findViewById(R$id.exo_artwork);
        this.f3690n = z3 && this.f3681e != null;
        if (i4 != 0) {
            this.f3691o = ContextCompat.getDrawable(getContext(), i4);
        }
        this.f3682f = (SubtitleView) findViewById(R$id.exo_subtitles);
        SubtitleView subtitleView = this.f3682f;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            this.f3682f.setUserDefaultTextSize();
        }
        this.f3683g = findViewById(R$id.exo_buffering);
        View view2 = this.f3683g;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f3692p = i7;
        this.f3684h = (TextView) findViewById(R$id.exo_error_message);
        TextView textView = this.f3684h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R$id.exo_controller);
        View findViewById = findViewById(R$id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f3685i = playerControlView;
            z7 = false;
        } else if (findViewById != null) {
            z7 = false;
            this.f3685i = new PlayerControlView(context, null, 0, attributeSet);
            this.f3685i.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f3685i, indexOfChild);
        } else {
            z7 = false;
            this.f3685i = null;
        }
        this.f3696t = this.f3685i == null ? 0 : i6;
        this.f3699w = z6;
        this.f3697u = z5;
        this.f3698v = z2;
        if (z && this.f3685i != null) {
            z7 = true;
        }
        this.f3689m = z7;
        m18939c();
    }

    /* renamed from: b */
    public final void m18940b(boolean z) {
        if (this.f3689m) {
            this.f3685i.setShowTimeoutMs(z ? 0 : this.f3696t);
            this.f3685i.m18983j();
        }
    }

    /* renamed from: c */
    public final void m18937c(boolean z) {
        Player wVar = this.f3688l;
        if (wVar != null && !wVar.mo6376o().m19091n()) {
            if (z && !this.f3693q) {
                m18958a();
            }
            TrackSelectionArray t = this.f3688l.mo6371t();
            for (int i = 0; i < t.f16104a; i++) {
                if (this.f3688l.mo6396a(i) == 2 && t.m6635a(i) != null) {
                    m18945b();
                    return;
                }
            }
            m18958a();
            if (this.f3690n) {
                for (int i2 = 0; i2 < t.f16104a; i2++) {
                    AbstractC4604f a = t.m6635a(i2);
                    if (a != null) {
                        for (int i3 = 0; i3 < a.length(); i3++) {
                            Metadata metadata = a.mo6652a(i3).f3248f;
                            if (metadata != null && m18951a(metadata)) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                if (m18954a(this.f3691o)) {
                    return;
                }
            }
            m18945b();
        } else if (!this.f3693q) {
            m18945b();
            m18958a();
        }
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.f3691o != drawable) {
            this.f3691o = drawable;
            m18937c(false);
        }
    }

    /* renamed from: a */
    public boolean m18953a(KeyEvent keyEvent) {
        return this.f3689m && this.f3685i.m19006a(keyEvent);
    }

    /* renamed from: a */
    public void m18957a(float f, @Nullable AspectRatioFrameLayout aspectRatioFrameLayout, @Nullable View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: b */
    public final void m18945b() {
        ImageView imageView = this.f3681e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f3681e.setVisibility(4);
        }
    }

    /* renamed from: a */
    public final void m18946a(boolean z) {
        if ((!m18936d() || !this.f3698v) && this.f3689m) {
            boolean z2 = this.f3685i.m18993e() && this.f3685i.getShowTimeoutMs() <= 0;
            boolean e = m18934e();
            if (z || z2 || e) {
                m18940b(e);
            }
        }
    }

    @TargetApi(23)
    /* renamed from: b */
    public static void m18944b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    public static void m18943b(TextureView textureView, int i) {
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width == 0.0f || height == 0.0f || i == 0) {
            textureView.setTransform(null);
            return;
        }
        Matrix matrix = new Matrix();
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        matrix.postRotate(i, f, f2);
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        RectF rectF2 = new RectF();
        matrix.mapRect(rectF2, rectF);
        matrix.postScale(width / rectF2.width(), height / rectF2.height(), f, f2);
        textureView.setTransform(matrix);
    }

    /* renamed from: a */
    public final boolean m18951a(Metadata metadata) {
        for (int i = 0; i < metadata.m19121n(); i++) {
            Metadata.Entry a = metadata.m19122a(i);
            if (a instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) a).f3432f;
                return m18954a(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m18954a(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m18957a(intrinsicWidth / intrinsicHeight, this.f3678b, this.f3681e);
                this.f3681e.setImageDrawable(drawable);
                this.f3681e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final void m18958a() {
        View view = this.f3679c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: a */
    public static void m18955a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color));
    }

    /* renamed from: a */
    public static void m18950a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }
}
