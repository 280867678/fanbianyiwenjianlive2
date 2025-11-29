package com.google.android.exoplayer2.ui;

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
import android.support.v4.content.ContextCompat;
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
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView;
import e.j.a.a.g0;
import e.j.a.a.s0.j;
import e.j.a.a.t0.f;
import e.j.a.a.u;
import e.j.a.a.u0.h.g;
import e.j.a.a.v;
import e.j.a.a.w;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.k;
import e.j.a.a.x;
import e.j.a.a.x0.m;
import e.j.a.a.x0.n;
import java.util.List;

/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final AspectRatioFrameLayout f2594b;

    /* renamed from: c  reason: collision with root package name */
    public final View f2595c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public final View f2596d;

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f2597e;

    /* renamed from: f  reason: collision with root package name */
    public final SubtitleView f2598f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public final View f2599g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final TextView f2600h;

    /* renamed from: i  reason: collision with root package name */
    public final PlayerControlView f2601i;
    public final b j;
    public final FrameLayout k;
    public w l;
    public boolean m;
    public boolean n;
    @Nullable
    public Drawable o;
    public int p;
    public boolean q;
    @Nullable
    public k<? super ExoPlaybackException> r;
    @Nullable
    public CharSequence s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;

    public PlayerView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    public final boolean a(int i2) {
        return i2 == 19 || i2 == 270 || i2 == 22 || i2 == 271 || i2 == 20 || i2 == 269 || i2 == 21 || i2 == 268 || i2 == 23;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        w wVar = this.l;
        if (wVar == null || !wVar.c()) {
            boolean z = false;
            if ((a(keyEvent.getKeyCode()) && this.m && !this.f2601i.e()) || a(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                z = true;
            }
            if (z) {
                a(true);
            }
            return z;
        }
        this.k.requestFocus();
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean getControllerAutoShow() {
        return this.u;
    }

    public boolean getControllerHideOnTouch() {
        return this.w;
    }

    public int getControllerShowTimeoutMs() {
        return this.t;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.o;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.k;
    }

    public w getPlayer() {
        return this.l;
    }

    public int getResizeMode() {
        e.b(this.f2594b != null);
        return this.f2594b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f2598f;
    }

    public boolean getUseArtwork() {
        return this.n;
    }

    public boolean getUseController() {
        return this.m;
    }

    public View getVideoSurfaceView() {
        return this.f2596d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        return g();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.m || this.l == null) {
            return false;
        }
        a(true);
        return true;
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        e.b(this.f2594b != null);
        this.f2594b.setAspectRatioListener(bVar);
    }

    public void setControlDispatcher(@Nullable e.j.a.a.e eVar) {
        e.b(this.f2601i != null);
        this.f2601i.setControlDispatcher(eVar);
    }

    public void setControllerAutoShow(boolean z) {
        this.u = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.v = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        e.b(this.f2601i != null);
        this.w = z;
    }

    public void setControllerShowTimeoutMs(int i2) {
        e.b(this.f2601i != null);
        this.t = i2;
        if (this.f2601i.e()) {
            f();
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.c cVar) {
        e.b(this.f2601i != null);
        this.f2601i.setVisibilityListener(cVar);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        e.b(this.f2600h != null);
        this.s = charSequence;
        i();
    }

    @Deprecated
    public void setDefaultArtwork(@Nullable Bitmap bitmap) {
        setDefaultArtwork(bitmap == null ? null : new BitmapDrawable(getResources(), bitmap));
    }

    public void setErrorMessageProvider(@Nullable k<? super ExoPlaybackException> kVar) {
        if (this.r != kVar) {
            this.r = kVar;
            i();
        }
    }

    public void setExtraAdGroupMarkers(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        e.b(this.f2601i != null);
        this.f2601i.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setFastForwardIncrementMs(int i2) {
        e.b(this.f2601i != null);
        this.f2601i.setFastForwardIncrementMs(i2);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.q != z) {
            this.q = z;
            c(false);
        }
    }

    public void setPlaybackPreparer(@Nullable v vVar) {
        e.b(this.f2601i != null);
        this.f2601i.setPlaybackPreparer(vVar);
    }

    public void setPlayer(@Nullable w wVar) {
        e.b(Looper.myLooper() == Looper.getMainLooper());
        e.a(wVar == null || wVar.q() == Looper.getMainLooper());
        w wVar2 = this.l;
        if (wVar2 != wVar) {
            if (wVar2 != null) {
                wVar2.b(this.j);
                w.e i2 = this.l.i();
                if (i2 != null) {
                    i2.b(this.j);
                    View view = this.f2596d;
                    if (view instanceof TextureView) {
                        i2.a((TextureView) view);
                    } else if (view instanceof SphericalSurfaceView) {
                        ((SphericalSurfaceView) view).setVideoComponent(null);
                    } else if (view instanceof SurfaceView) {
                        i2.b((SurfaceView) view);
                    }
                }
                w.d u = this.l.u();
                if (u != null) {
                    u.a(this.j);
                }
            }
            this.l = wVar;
            if (this.m) {
                this.f2601i.setPlayer(wVar);
            }
            SubtitleView subtitleView = this.f2598f;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            h();
            i();
            c(true);
            if (wVar != null) {
                w.e i3 = wVar.i();
                if (i3 != null) {
                    View view2 = this.f2596d;
                    if (view2 instanceof TextureView) {
                        i3.b((TextureView) view2);
                    } else if (view2 instanceof SphericalSurfaceView) {
                        ((SphericalSurfaceView) view2).setVideoComponent(i3);
                    } else if (view2 instanceof SurfaceView) {
                        i3.a((SurfaceView) view2);
                    }
                    i3.a(this.j);
                }
                w.d u2 = wVar.u();
                if (u2 != null) {
                    u2.b(this.j);
                }
                wVar.a(this.j);
                a(false);
                return;
            }
            c();
        }
    }

    public void setRepeatToggleModes(int i2) {
        e.b(this.f2601i != null);
        this.f2601i.setRepeatToggleModes(i2);
    }

    public void setResizeMode(int i2) {
        e.b(this.f2594b != null);
        this.f2594b.setResizeMode(i2);
    }

    public void setRewindIncrementMs(int i2) {
        e.b(this.f2601i != null);
        this.f2601i.setRewindIncrementMs(i2);
    }

    @Deprecated
    public void setShowBuffering(boolean z) {
        setShowBuffering(z ? 1 : 0);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        e.b(this.f2601i != null);
        this.f2601i.setShowMultiWindowTimeBar(z);
    }

    public void setShowShuffleButton(boolean z) {
        e.b(this.f2601i != null);
        this.f2601i.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.f2595c;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    public void setUseArtwork(boolean z) {
        e.b(!z || this.f2597e != null);
        if (this.n != z) {
            this.n = z;
            c(false);
        }
    }

    public void setUseController(boolean z) {
        e.b(!z || this.f2601i != null);
        if (this.m != z) {
            this.m = z;
            if (z) {
                this.f2601i.setPlayer(this.l);
                return;
            }
            PlayerControlView playerControlView = this.f2601i;
            if (playerControlView != null) {
                playerControlView.b();
                this.f2601i.setPlayer(null);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.f2596d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    /* loaded from: classes.dex */
    public final class b implements w.b, j, n, View.OnLayoutChangeListener, SphericalSurfaceView.c, g {
        public b() {
        }

        @Override // e.j.a.a.x0.n
        public void a() {
            if (PlayerView.this.f2595c != null) {
                PlayerView.this.f2595c.setVisibility(4);
            }
        }

        @Override // e.j.a.a.x0.n
        public /* synthetic */ void a(int i2, int i3) {
            m.a(this, i2, i3);
        }

        @Override // e.j.a.a.s0.j
        public void onCues(List<e.j.a.a.s0.b> list) {
            if (PlayerView.this.f2598f != null) {
                PlayerView.this.f2598f.onCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            PlayerView.b((TextureView) view, PlayerView.this.x);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onLoadingChanged(boolean z) {
            x.a(this, z);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onPlaybackParametersChanged(u uVar) {
            x.a(this, uVar);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            x.a(this, exoPlaybackException);
        }

        @Override // e.j.a.a.w.b
        public void onPlayerStateChanged(boolean z, int i2) {
            PlayerView.this.h();
            PlayerView.this.i();
            if (!PlayerView.this.d() || !PlayerView.this.v) {
                PlayerView.this.a(false);
            } else {
                PlayerView.this.c();
            }
        }

        @Override // e.j.a.a.w.b
        public void onPositionDiscontinuity(int i2) {
            if (PlayerView.this.d() && PlayerView.this.v) {
                PlayerView.this.c();
            }
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onRepeatModeChanged(int i2) {
            x.a(this, i2);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onSeekProcessed() {
            x.a(this);
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            x.b(this, z);
        }

        @Override // e.j.a.a.u0.h.g
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return PlayerView.this.g();
        }

        @Override // e.j.a.a.w.b
        public /* synthetic */ void onTimelineChanged(g0 g0Var, @Nullable Object obj, int i2) {
            x.a(this, g0Var, obj, i2);
        }

        @Override // e.j.a.a.w.b
        public void onTracksChanged(TrackGroupArray trackGroupArray, e.j.a.a.t0.g gVar) {
            PlayerView.this.c(false);
        }

        @Override // e.j.a.a.x0.n
        public void onVideoSizeChanged(int i2, int i3, int i4, float f2) {
            float f3 = (i3 == 0 || i2 == 0) ? 1.0f : (i2 * f2) / i3;
            if (PlayerView.this.f2596d instanceof TextureView) {
                if (i4 == 90 || i4 == 270) {
                    f3 = 1.0f / f3;
                }
                if (PlayerView.this.x != 0) {
                    PlayerView.this.f2596d.removeOnLayoutChangeListener(this);
                }
                PlayerView.this.x = i4;
                if (PlayerView.this.x != 0) {
                    PlayerView.this.f2596d.addOnLayoutChangeListener(this);
                }
                PlayerView.b((TextureView) PlayerView.this.f2596d, PlayerView.this.x);
            }
            PlayerView playerView = PlayerView.this;
            playerView.a(f3, playerView.f2594b, PlayerView.this.f2596d);
        }

        @Override // com.google.android.exoplayer2.ui.spherical.SphericalSurfaceView.c
        public void a(@Nullable Surface surface) {
            w.e i2;
            if (PlayerView.this.l != null && (i2 = PlayerView.this.l.i()) != null) {
                i2.a(surface);
            }
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void c() {
        PlayerControlView playerControlView = this.f2601i;
        if (playerControlView != null) {
            playerControlView.b();
        }
    }

    public final boolean d() {
        w wVar = this.l;
        return wVar != null && wVar.c() && this.l.e();
    }

    public final boolean e() {
        w wVar = this.l;
        if (wVar == null) {
            return true;
        }
        int playbackState = wVar.getPlaybackState();
        return this.u && (playbackState == 1 || playbackState == 4 || !this.l.e());
    }

    public void f() {
        b(e());
    }

    public final boolean g() {
        if (!this.m || this.l == null) {
            return false;
        }
        if (!this.f2601i.e()) {
            a(true);
        } else if (this.w) {
            this.f2601i.b();
        }
        return true;
    }

    public final void h() {
        int i2;
        if (this.f2599g != null) {
            w wVar = this.l;
            boolean z = true;
            int i3 = 0;
            if (wVar == null || wVar.getPlaybackState() != 2 || ((i2 = this.p) != 2 && (i2 != 1 || !this.l.e()))) {
                z = false;
            }
            View view = this.f2599g;
            if (!z) {
                i3 = 8;
            }
            view.setVisibility(i3);
        }
    }

    public final void i() {
        TextView textView = this.f2600h;
        if (textView != null) {
            CharSequence charSequence = this.s;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f2600h.setVisibility(0);
                return;
            }
            ExoPlaybackException exoPlaybackException = null;
            w wVar = this.l;
            if (!(wVar == null || wVar.getPlaybackState() != 1 || this.r == null)) {
                exoPlaybackException = this.l.f();
            }
            if (exoPlaybackException != null) {
                this.f2600h.setText((CharSequence) this.r.a(exoPlaybackException).second);
                this.f2600h.setVisibility(0);
                return;
            }
            this.f2600h.setVisibility(8);
        }
    }

    public void setShowBuffering(int i2) {
        if (this.p != i2) {
            this.p = i2;
            h();
        }
    }

    /* JADX WARN: Finally extract failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        boolean z;
        int i3;
        int i4;
        boolean z2;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        boolean z5;
        int i7;
        int i8;
        boolean z6;
        boolean z7;
        if (isInEditMode()) {
            this.f2594b = null;
            this.f2595c = null;
            this.f2596d = null;
            this.f2597e = null;
            this.f2598f = null;
            this.f2599g = null;
            this.f2600h = null;
            this.f2601i = null;
            this.j = null;
            this.k = null;
            ImageView imageView = new ImageView(context);
            if (i0.f10860a >= 23) {
                b(getResources(), imageView);
            } else {
                a(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i9 = R$layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(R$styleable.PlayerView_shutter_background_color);
                i6 = obtainStyledAttributes.getColor(R$styleable.PlayerView_shutter_background_color, 0);
                i9 = obtainStyledAttributes.getResourceId(R$styleable.PlayerView_player_layout_id, i9);
                z3 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_artwork, true);
                i5 = obtainStyledAttributes.getResourceId(R$styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_use_controller, true);
                i4 = obtainStyledAttributes.getInt(R$styleable.PlayerView_surface_type, 1);
                i3 = obtainStyledAttributes.getInt(R$styleable.PlayerView_resize_mode, 0);
                int i10 = obtainStyledAttributes.getInt(R$styleable.PlayerView_show_timeout, 5000);
                boolean z8 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_auto_show, true);
                i8 = obtainStyledAttributes.getInteger(R$styleable.PlayerView_show_buffering, 0);
                this.q = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_keep_content_on_player_reset, this.q);
                boolean z9 = obtainStyledAttributes.getBoolean(R$styleable.PlayerView_hide_during_ads, true);
                obtainStyledAttributes.recycle();
                z2 = z9;
                i7 = i10;
                z6 = z8;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z6 = true;
            i8 = 0;
            i7 = 5000;
            z5 = true;
            z4 = false;
            i6 = 0;
            z3 = true;
            i5 = 0;
            z2 = true;
            i4 = 1;
            i3 = 0;
            z = true;
        }
        LayoutInflater.from(context).inflate(i9, this);
        this.j = new b();
        setDescendantFocusability(262144);
        this.f2594b = (AspectRatioFrameLayout) findViewById(R$id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f2594b;
        if (aspectRatioFrameLayout != null) {
            a(aspectRatioFrameLayout, i3);
        }
        this.f2595c = findViewById(R$id.exo_shutter);
        View view = this.f2595c;
        if (view != null && z4) {
            view.setBackgroundColor(i6);
        }
        if (this.f2594b == null || i4 == 0) {
            this.f2596d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                this.f2596d = new TextureView(context);
            } else if (i4 != 3) {
                this.f2596d = new SurfaceView(context);
            } else {
                e.b(i0.f10860a >= 15);
                SphericalSurfaceView sphericalSurfaceView = new SphericalSurfaceView(context);
                sphericalSurfaceView.setSurfaceListener(this.j);
                sphericalSurfaceView.setSingleTapListener(this.j);
                this.f2596d = sphericalSurfaceView;
            }
            this.f2596d.setLayoutParams(layoutParams);
            this.f2594b.addView(this.f2596d, 0);
        }
        this.k = (FrameLayout) findViewById(R$id.exo_overlay);
        this.f2597e = (ImageView) findViewById(R$id.exo_artwork);
        this.n = z3 && this.f2597e != null;
        if (i5 != 0) {
            this.o = ContextCompat.getDrawable(getContext(), i5);
        }
        this.f2598f = (SubtitleView) findViewById(R$id.exo_subtitles);
        SubtitleView subtitleView = this.f2598f;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            this.f2598f.setUserDefaultTextSize();
        }
        this.f2599g = findViewById(R$id.exo_buffering);
        View view2 = this.f2599g;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.p = i8;
        this.f2600h = (TextView) findViewById(R$id.exo_error_message);
        TextView textView = this.f2600h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R$id.exo_controller);
        View findViewById = findViewById(R$id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f2601i = playerControlView;
            z7 = false;
        } else if (findViewById != null) {
            z7 = false;
            this.f2601i = new PlayerControlView(context, null, 0, attributeSet);
            this.f2601i.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f2601i, indexOfChild);
        } else {
            z7 = false;
            this.f2601i = null;
        }
        this.t = this.f2601i == null ? 0 : i7;
        this.w = z6;
        this.u = z5;
        this.v = z2;
        if (z && this.f2601i != null) {
            z7 = true;
        }
        this.m = z7;
        c();
    }

    public final void b(boolean z) {
        if (this.m) {
            this.f2601i.setShowTimeoutMs(z ? 0 : this.t);
            this.f2601i.j();
        }
    }

    public final void c(boolean z) {
        w wVar = this.l;
        if (wVar != null && !wVar.o().n()) {
            if (z && !this.q) {
                a();
            }
            e.j.a.a.t0.g t = this.l.t();
            for (int i2 = 0; i2 < t.f10612a; i2++) {
                if (this.l.a(i2) == 2 && t.a(i2) != null) {
                    b();
                    return;
                }
            }
            a();
            if (this.n) {
                for (int i3 = 0; i3 < t.f10612a; i3++) {
                    f a2 = t.a(i3);
                    if (a2 != null) {
                        for (int i4 = 0; i4 < a2.length(); i4++) {
                            Metadata metadata = a2.a(i4).f2377f;
                            if (metadata != null && a(metadata)) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                if (a(this.o)) {
                    return;
                }
            }
            b();
        } else if (!this.q) {
            b();
            a();
        }
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.o != drawable) {
            this.o = drawable;
            c(false);
        }
    }

    public boolean a(KeyEvent keyEvent) {
        return this.m && this.f2601i.a(keyEvent);
    }

    public void a(float f2, @Nullable AspectRatioFrameLayout aspectRatioFrameLayout, @Nullable View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalSurfaceView) {
                f2 = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    public final void b() {
        ImageView imageView = this.f2597e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f2597e.setVisibility(4);
        }
    }

    public final void a(boolean z) {
        if ((!d() || !this.v) && this.m) {
            boolean z2 = this.f2601i.e() && this.f2601i.getShowTimeoutMs() <= 0;
            boolean e2 = e();
            if (z || z2 || e2) {
                b(e2);
            }
        }
    }

    @TargetApi(23)
    public static void b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color, null));
    }

    public static void b(TextureView textureView, int i2) {
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width == 0.0f || height == 0.0f || i2 == 0) {
            textureView.setTransform(null);
            return;
        }
        Matrix matrix = new Matrix();
        float f2 = width / 2.0f;
        float f3 = height / 2.0f;
        matrix.postRotate(i2, f2, f3);
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        RectF rectF2 = new RectF();
        matrix.mapRect(rectF2, rectF);
        matrix.postScale(width / rectF2.width(), height / rectF2.height(), f2, f3);
        textureView.setTransform(matrix);
    }

    public final boolean a(Metadata metadata) {
        for (int i2 = 0; i2 < metadata.n(); i2++) {
            Metadata.Entry a2 = metadata.a(i2);
            if (a2 instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) a2).f2445f;
                return a(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
            }
        }
        return false;
    }

    public final boolean a(@Nullable Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                a(intrinsicWidth / intrinsicHeight, this.f2594b, this.f2597e);
                this.f2597e.setImageDrawable(drawable);
                this.f2597e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final void a() {
        View view = this.f2595c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static void a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R$drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R$color.exo_edit_mode_background_color));
    }

    public static void a(AspectRatioFrameLayout aspectRatioFrameLayout, int i2) {
        aspectRatioFrameLayout.setResizeMode(i2);
    }
}
