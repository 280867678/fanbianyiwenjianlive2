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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.t;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.h;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.g;
import com.google.android.exoplayer2.video.e;
import java.util.List;

/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {
    private static final int L0 = 0;
    private static final int M0 = 1;
    private static final int N0 = 2;
    private boolean A0;
    private Bitmap B0;
    private boolean C0;
    private boolean D0;
    @Nullable
    private g<? super ExoPlaybackException> E0;
    @Nullable
    private CharSequence F0;
    private int G0;
    private boolean H0;
    private boolean I0;
    private boolean J0;
    private int K0;
    private final AspectRatioFrameLayout o0;
    private final View p0;
    private final View q0;
    private final ImageView r0;
    private final SubtitleView s0;
    @Nullable
    private final View t0;
    @Nullable
    private final TextView u0;
    private final PlayerControlView v0;
    private final b w0;
    private final FrameLayout x0;
    private Player y0;
    private boolean z0;

    public PlayerView(Context context) {
        this(context, null);
    }

    @SuppressLint({"InlinedApi"})
    private boolean a(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.y0;
        if (player == null || !player.d()) {
            boolean z = a(keyEvent.getKeyCode()) && this.z0 && !this.v0.b();
            a(true);
            return z || a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }
        this.x0.requestFocus();
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean getControllerAutoShow() {
        return this.H0;
    }

    public boolean getControllerHideOnTouch() {
        return this.J0;
    }

    public int getControllerShowTimeoutMs() {
        return this.G0;
    }

    public Bitmap getDefaultArtwork() {
        return this.B0;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.x0;
    }

    public Player getPlayer() {
        return this.y0;
    }

    public int getResizeMode() {
        com.google.android.exoplayer2.util.a.b(this.o0 != null);
        return this.o0.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.s0;
    }

    public boolean getUseArtwork() {
        return this.A0;
    }

    public boolean getUseController() {
        return this.z0;
    }

    public View getVideoSurfaceView() {
        return this.q0;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.z0 || this.y0 == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!this.v0.b()) {
            a(true);
        } else if (this.J0) {
            this.v0.a();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.z0 || this.y0 == null) {
            return false;
        }
        a(true);
        return true;
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.b bVar) {
        com.google.android.exoplayer2.util.a.b(this.o0 != null);
        this.o0.setAspectRatioListener(bVar);
    }

    public void setControlDispatcher(@Nullable ControlDispatcher cVar) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setControlDispatcher(cVar);
    }

    public void setControllerAutoShow(boolean z) {
        this.H0 = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.I0 = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.J0 = z;
    }

    public void setControllerShowTimeoutMs(int i) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.G0 = i;
        if (this.v0.b()) {
            c();
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.d dVar) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setVisibilityListener(dVar);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        com.google.android.exoplayer2.util.a.b(this.u0 != null);
        this.F0 = charSequence;
        i();
    }

    public void setDefaultArtwork(Bitmap bitmap) {
        if (this.B0 != bitmap) {
            this.B0 = bitmap;
            c(false);
        }
    }

    public void setErrorMessageProvider(@Nullable g<? super ExoPlaybackException> gVar) {
        if (this.E0 != gVar) {
            this.E0 = gVar;
            i();
        }
    }

    public void setFastForwardIncrementMs(int i) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            c(false);
        }
    }

    public void setPlaybackPreparer(@Nullable t tVar) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setPlaybackPreparer(tVar);
    }

    public void setPlayer(Player player) {
        Player player2 = this.y0;
        if (player2 != player) {
            if (player2 != null) {
                player2.b(this.w0);
                Player.d o = this.y0.o();
                if (o != null) {
                    o.b(this.w0);
                    View view = this.q0;
                    if (view instanceof TextureView) {
                        o.a((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        o.b((SurfaceView) view);
                    }
                }
                Player.c A = this.y0.A();
                if (A != null) {
                    A.a(this.w0);
                }
            }
            this.y0 = player;
            if (this.z0) {
                this.v0.setPlayer(player);
            }
            SubtitleView subtitleView = this.s0;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            h();
            i();
            c(true);
            if (player != null) {
                Player.d o2 = player.o();
                if (o2 != null) {
                    View view2 = this.q0;
                    if (view2 instanceof TextureView) {
                        o2.b((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        o2.a((SurfaceView) view2);
                    }
                    o2.a(this.w0);
                }
                Player.c A2 = player.A();
                if (A2 != null) {
                    A2.b(this.w0);
                }
                player.a(this.w0);
                a(false);
                return;
            }
            a();
        }
    }

    public void setRepeatToggleModes(int i) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        com.google.android.exoplayer2.util.a.b(this.o0 != null);
        this.o0.setResizeMode(i);
    }

    public void setRewindIncrementMs(int i) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setRewindIncrementMs(i);
    }

    public void setShowBuffering(boolean z) {
        if (this.C0 != z) {
            this.C0 = z;
            h();
        }
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setShowMultiWindowTimeBar(z);
    }

    public void setShowShuffleButton(boolean z) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.p0;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        com.google.android.exoplayer2.util.a.b(!z || this.r0 != null);
        if (this.A0 != z) {
            this.A0 = z;
            c(false);
        }
    }

    public void setUseController(boolean z) {
        com.google.android.exoplayer2.util.a.b(!z || this.v0 != null);
        if (this.z0 != z) {
            this.z0 = z;
            if (z) {
                this.v0.setPlayer(this.y0);
                return;
            }
            PlayerControlView playerControlView = this.v0;
            if (playerControlView != null) {
                playerControlView.a();
                this.v0.setPlayer(null);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.q0;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class b extends Player.a implements h, e, View.OnLayoutChangeListener {
        private b() {
        }

        @Override // com.google.android.exoplayer2.text.h
        public void a(List<Cue> list) {
            if (PlayerView.this.s0 != null) {
                PlayerView.this.s0.a(list);
            }
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void b(int i) {
            if (PlayerView.this.f() && PlayerView.this.I0) {
                PlayerView.this.a();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.b((TextureView) view, PlayerView.this.K0);
        }

        @Override // com.google.android.exoplayer2.video.e
        public void a(int i, int i2, int i3, float f) {
            if (PlayerView.this.o0 != null) {
                float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
                if (PlayerView.this.q0 instanceof TextureView) {
                    if (i3 == 90 || i3 == 270) {
                        f2 = 1.0f / f2;
                    }
                    if (PlayerView.this.K0 != 0) {
                        PlayerView.this.q0.removeOnLayoutChangeListener(this);
                    }
                    PlayerView.this.K0 = i3;
                    if (PlayerView.this.K0 != 0) {
                        PlayerView.this.q0.addOnLayoutChangeListener(this);
                    }
                    PlayerView.b((TextureView) PlayerView.this.q0, PlayerView.this.K0);
                }
                PlayerView.this.o0.setAspectRatio(f2);
            }
        }

        @Override // com.google.android.exoplayer2.video.e
        public void a() {
            if (PlayerView.this.p0 != null) {
                PlayerView.this.p0.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void a(TrackGroupArray trackGroupArray, com.google.android.exoplayer2.trackselection.g gVar) {
            PlayerView.this.c(false);
        }

        @Override // com.google.android.exoplayer2.Player.a, com.google.android.exoplayer2.Player.b
        public void a(boolean z, int i) {
            PlayerView.this.h();
            PlayerView.this.i();
            if (!PlayerView.this.f() || !PlayerView.this.I0) {
                PlayerView.this.a(false);
            } else {
                PlayerView.this.a();
            }
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void d() {
        View view = this.p0;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void e() {
        ImageView imageView = this.r0;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.r0.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        Player player = this.y0;
        return player != null && player.d() && this.y0.e();
    }

    private boolean g() {
        Player player = this.y0;
        if (player == null) {
            return true;
        }
        int playbackState = player.getPlaybackState();
        return this.H0 && (playbackState == 1 || playbackState == 4 || !this.y0.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        Player player;
        if (this.t0 != null) {
            int i = 0;
            boolean z = this.C0 && (player = this.y0) != null && player.getPlaybackState() == 2 && this.y0.e();
            View view = this.t0;
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        TextView textView = this.u0;
        if (textView != null) {
            CharSequence charSequence = this.F0;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.u0.setVisibility(0);
                return;
            }
            ExoPlaybackException exoPlaybackException = null;
            Player player = this.y0;
            if (!(player == null || player.getPlaybackState() != 1 || this.E0 == null)) {
                exoPlaybackException = this.y0.g();
            }
            if (exoPlaybackException != null) {
                this.u0.setText((CharSequence) this.E0.a(exoPlaybackException).second);
                this.u0.setVisibility(0);
                return;
            }
            this.u0.setVisibility(8);
        }
    }

    public void c() {
        b(g());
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
        boolean z6;
        boolean z7;
        boolean z8;
        if (isInEditMode()) {
            this.o0 = null;
            this.p0 = null;
            this.q0 = null;
            this.r0 = null;
            this.s0 = null;
            this.t0 = null;
            this.u0 = null;
            this.v0 = null;
            this.w0 = null;
            this.x0 = null;
            ImageView imageView = new ImageView(context);
            if (b0.f5637a >= 23) {
                b(getResources(), imageView);
            } else {
                a(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i7 = R.layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(R.styleable.PlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(R.styleable.PlayerView_shutter_background_color, 0);
                i7 = obtainStyledAttributes.getResourceId(R.styleable.PlayerView_player_layout_id, i7);
                z3 = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(R.styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(R.styleable.PlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(R.styleable.PlayerView_resize_mode, 0);
                int i8 = obtainStyledAttributes.getInt(R.styleable.PlayerView_show_timeout, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_auto_show, true);
                z6 = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_show_buffering, false);
                this.D0 = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_keep_content_on_player_reset, this.D0);
                boolean z10 = obtainStyledAttributes.getBoolean(R.styleable.PlayerView_hide_during_ads, true);
                obtainStyledAttributes.recycle();
                z2 = z10;
                i6 = i8;
                z7 = z9;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z7 = true;
            z6 = false;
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
        LayoutInflater.from(context).inflate(i7, this);
        this.w0 = new b();
        setDescendantFocusability(262144);
        this.o0 = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.o0;
        if (aspectRatioFrameLayout != null) {
            a(aspectRatioFrameLayout, i2);
        }
        this.p0 = findViewById(R.id.exo_shutter);
        View view = this.p0;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.o0 == null || i3 == 0) {
            this.q0 = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            this.q0 = i3 == 2 ? new TextureView(context) : new SurfaceView(context);
            this.q0.setLayoutParams(layoutParams);
            this.o0.addView(this.q0, 0);
        }
        this.x0 = (FrameLayout) findViewById(R.id.exo_overlay);
        this.r0 = (ImageView) findViewById(R.id.exo_artwork);
        this.A0 = z3 && this.r0 != null;
        if (i4 != 0) {
            this.B0 = BitmapFactory.decodeResource(context.getResources(), i4);
        }
        this.s0 = (SubtitleView) findViewById(R.id.exo_subtitles);
        SubtitleView subtitleView = this.s0;
        if (subtitleView != null) {
            subtitleView.a();
            this.s0.b();
        }
        this.t0 = findViewById(R.id.exo_buffering);
        View view2 = this.t0;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.C0 = z6;
        this.u0 = (TextView) findViewById(R.id.exo_error_message);
        TextView textView = this.u0;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R.id.exo_controller);
        View findViewById = findViewById(R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.v0 = playerControlView;
            z8 = false;
        } else if (findViewById != null) {
            z8 = false;
            this.v0 = new PlayerControlView(context, null, 0, attributeSet);
            this.v0.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.v0, indexOfChild);
        } else {
            z8 = false;
            this.v0 = null;
        }
        this.G0 = this.v0 == null ? 0 : i6;
        this.J0 = z7;
        this.H0 = z5;
        this.I0 = z2;
        if (z && this.v0 != null) {
            z8 = true;
        }
        this.z0 = z8;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        Player player = this.y0;
        if (player != null && !player.w().a()) {
            if (z && !this.D0) {
                d();
            }
            com.google.android.exoplayer2.trackselection.g z2 = this.y0.z();
            for (int i = 0; i < z2.f5464a; i++) {
                if (this.y0.b(i) == 2 && z2.a(i) != null) {
                    e();
                    return;
                }
            }
            d();
            if (this.A0) {
                for (int i2 = 0; i2 < z2.f5464a; i2++) {
                    f a2 = z2.a(i2);
                    if (a2 != null) {
                        for (int i3 = 0; i3 < a2.length(); i3++) {
                            Metadata metadata = a2.a(i3).r0;
                            if (metadata != null && a(metadata)) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                if (a(this.B0)) {
                    return;
                }
            }
            e();
        } else if (!this.D0) {
            e();
            d();
        }
    }

    public boolean b() {
        PlayerControlView playerControlView = this.v0;
        return playerControlView != null && playerControlView.b();
    }

    private void b(boolean z) {
        if (this.z0) {
            this.v0.setShowTimeoutMs(z ? 0 : this.G0);
            this.v0.c();
        }
    }

    public static void a(@NonNull Player player, @Nullable PlayerView playerView, @Nullable PlayerView playerView2) {
        if (playerView != playerView2) {
            if (playerView2 != null) {
                playerView2.setPlayer(player);
            }
            if (playerView != null) {
                playerView.setPlayer(null);
            }
        }
    }

    @TargetApi(23)
    private static void b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
    }

    public boolean a(KeyEvent keyEvent) {
        return this.z0 && this.v0.a(keyEvent);
    }

    public void a() {
        PlayerControlView playerControlView = this.v0;
        if (playerControlView != null) {
            playerControlView.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(TextureView textureView, int i) {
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

    public void a(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        com.google.android.exoplayer2.util.a.b(this.v0 != null);
        this.v0.a(jArr, zArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if ((!f() || !this.I0) && this.z0) {
            boolean z2 = this.v0.b() && this.v0.getShowTimeoutMs() <= 0;
            boolean g = g();
            if (z || z2 || g) {
                b(g);
            }
        }
    }

    private boolean a(Metadata metadata) {
        for (int i = 0; i < metadata.a(); i++) {
            Metadata.Entry a2 = metadata.a(i);
            if (a2 instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) a2).s0;
                return a(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
        return false;
    }

    private boolean a(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                AspectRatioFrameLayout aspectRatioFrameLayout = this.o0;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width / height);
                }
                this.r0.setImageBitmap(bitmap);
                this.r0.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    private static void a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color));
    }

    private static void a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }
}
