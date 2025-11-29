package com.google.android.exoplayer2.p200ui;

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
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.p200ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p200ui.PlayerControlView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ErrorMessageProvider;
import com.google.android.exoplayer2.video.VideoListener;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {

    /* renamed from: a */
    private static final int f19909a = 0;

    /* renamed from: b */
    private static final int f19910b = 1;

    /* renamed from: c */
    private static final int f19911c = 2;

    /* renamed from: d */
    private final AspectRatioFrameLayout f19912d;

    /* renamed from: e */
    private final View f19913e;

    /* renamed from: f */
    private final View f19914f;

    /* renamed from: g */
    private final ImageView f19915g;

    /* renamed from: h */
    private final SubtitleView f19916h;
    @Nullable

    /* renamed from: i */
    private final View f19917i;
    @Nullable

    /* renamed from: j */
    private final TextView f19918j;

    /* renamed from: k */
    private final PlayerControlView f19919k;

    /* renamed from: l */
    private final View$OnLayoutChangeListenerC2823a f19920l;

    /* renamed from: m */
    private final FrameLayout f19921m;

    /* renamed from: n */
    private Player f19922n;

    /* renamed from: o */
    private boolean f19923o;

    /* renamed from: p */
    private boolean f19924p;

    /* renamed from: q */
    private Bitmap f19925q;

    /* renamed from: r */
    private boolean f19926r;

    /* renamed from: s */
    private boolean f19927s;
    @Nullable

    /* renamed from: t */
    private ErrorMessageProvider<? super ExoPlaybackException> f19928t;
    @Nullable

    /* renamed from: u */
    private CharSequence f19929u;

    /* renamed from: v */
    private int f19930v;

    /* renamed from: w */
    private boolean f19931w;

    /* renamed from: x */
    private boolean f19932x;

    /* renamed from: y */
    private boolean f19933y;

    /* renamed from: z */
    private int f19934z;

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    private boolean m23338a(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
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
            this.f19912d = null;
            this.f19913e = null;
            this.f19914f = null;
            this.f19915g = null;
            this.f19916h = null;
            this.f19917i = null;
            this.f19918j = null;
            this.f19919k = null;
            this.f19920l = null;
            this.f19921m = null;
            ImageView imageView = new ImageView(context);
            if (C2855ab.f20360a >= 23) {
                m23337a(getResources(), imageView);
            } else {
                m23324b(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i7 = C2824R.C2827layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2824R.styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(C2824R.styleable.PlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(C2824R.styleable.PlayerView_shutter_background_color, 0);
                i7 = obtainStyledAttributes.getResourceId(C2824R.styleable.PlayerView_player_layout_id, i7);
                z3 = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(C2824R.styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(C2824R.styleable.PlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(C2824R.styleable.PlayerView_resize_mode, 0);
                int i8 = obtainStyledAttributes.getInt(C2824R.styleable.PlayerView_show_timeout, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_auto_show, true);
                z6 = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_show_buffering, false);
                this.f19927s = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_keep_content_on_player_reset, this.f19927s);
                boolean z10 = obtainStyledAttributes.getBoolean(C2824R.styleable.PlayerView_hide_during_ads, true);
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
        this.f19920l = new View$OnLayoutChangeListenerC2823a();
        setDescendantFocusability(262144);
        this.f19912d = (AspectRatioFrameLayout) findViewById(C2824R.C2826id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f19912d;
        if (aspectRatioFrameLayout != null) {
            m23331a(aspectRatioFrameLayout, i2);
        }
        this.f19913e = findViewById(C2824R.C2826id.exo_shutter);
        View view = this.f19913e;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.f19912d == null || i3 == 0) {
            this.f19914f = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            this.f19914f = i3 == 2 ? new TextureView(context) : new SurfaceView(context);
            this.f19914f.setLayoutParams(layoutParams);
            this.f19912d.addView(this.f19914f, 0);
        }
        this.f19921m = (FrameLayout) findViewById(C2824R.C2826id.exo_overlay);
        this.f19915g = (ImageView) findViewById(C2824R.C2826id.exo_artwork);
        this.f19924p = z3 && this.f19915g != null;
        if (i4 != 0) {
            this.f19925q = BitmapFactory.decodeResource(context.getResources(), i4);
        }
        this.f19916h = (SubtitleView) findViewById(C2824R.C2826id.exo_subtitles);
        SubtitleView subtitleView = this.f19916h;
        if (subtitleView != null) {
            subtitleView.m23297b();
            this.f19916h.m23303a();
        }
        this.f19917i = findViewById(C2824R.C2826id.exo_buffering);
        View view2 = this.f19917i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f19926r = z6;
        this.f19918j = (TextView) findViewById(C2824R.C2826id.exo_error_message);
        TextView textView = this.f19918j;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(C2824R.C2826id.exo_controller);
        View findViewById = findViewById(C2824R.C2826id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f19919k = playerControlView;
            z8 = false;
        } else if (findViewById != null) {
            z8 = false;
            this.f19919k = new PlayerControlView(context, null, 0, attributeSet);
            this.f19919k.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f19919k, indexOfChild);
        } else {
            z8 = false;
            this.f19919k = null;
        }
        this.f19930v = this.f19919k == null ? 0 : i6;
        this.f19933y = z7;
        this.f19931w = z5;
        this.f19932x = z2;
        if (z && this.f19919k != null) {
            z8 = true;
        }
        this.f19923o = z8;
        m23319c();
    }

    /* renamed from: a */
    public static void m23333a(@NonNull Player player, @Nullable PlayerView playerView, @Nullable PlayerView playerView2) {
        if (playerView != playerView2) {
            if (playerView2 != null) {
                playerView2.setPlayer(player);
            }
            if (playerView != null) {
                playerView.setPlayer(null);
            }
        }
    }

    public Player getPlayer() {
        return this.f19922n;
    }

    public void setPlayer(Player player) {
        Player player2 = this.f19922n;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo25314b(this.f19920l);
                Player.AbstractC2428d b = this.f19922n.mo25317b();
                if (b != null) {
                    b.mo26264b(this.f19920l);
                    View view = this.f19914f;
                    if (view instanceof TextureView) {
                        b.mo26273b((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        b.mo26274b((SurfaceView) view);
                    }
                }
                Player.AbstractC2427c c = this.f19922n.mo25311c();
                if (c != null) {
                    c.mo26265b(this.f19920l);
                }
            }
            this.f19922n = player;
            if (this.f19923o) {
                this.f19919k.setPlayer(player);
            }
            SubtitleView subtitleView = this.f19916h;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            m23308h();
            m23306i();
            m23317c(true);
            if (player != null) {
                Player.AbstractC2428d b2 = player.mo25317b();
                if (b2 != null) {
                    View view2 = this.f19914f;
                    if (view2 instanceof TextureView) {
                        b2.mo26292a((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        b2.mo26293a((SurfaceView) view2);
                    }
                    b2.mo26279a(this.f19920l);
                }
                Player.AbstractC2427c c2 = player.mo25311c();
                if (c2 != null) {
                    c2.mo26280a(this.f19920l);
                }
                player.mo25328a(this.f19920l);
                m23327a(false);
                return;
            }
            m23319c();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f19914f;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public void setResizeMode(int i) {
        Assertions.m22985b(this.f19912d != null);
        this.f19912d.setResizeMode(i);
    }

    public int getResizeMode() {
        Assertions.m22985b(this.f19912d != null);
        return this.f19912d.getResizeMode();
    }

    public boolean getUseArtwork() {
        return this.f19924p;
    }

    public void setUseArtwork(boolean z) {
        Assertions.m22985b(!z || this.f19915g != null);
        if (this.f19924p != z) {
            this.f19924p = z;
            m23317c(false);
        }
    }

    public Bitmap getDefaultArtwork() {
        return this.f19925q;
    }

    public void setDefaultArtwork(Bitmap bitmap) {
        if (this.f19925q != bitmap) {
            this.f19925q = bitmap;
            m23317c(false);
        }
    }

    public boolean getUseController() {
        return this.f19923o;
    }

    public void setUseController(boolean z) {
        Assertions.m22985b(!z || this.f19919k != null);
        if (this.f19923o != z) {
            this.f19923o = z;
            if (z) {
                this.f19919k.setPlayer(this.f19922n);
                return;
            }
            PlayerControlView playerControlView = this.f19919k;
            if (playerControlView != null) {
                playerControlView.m23436b();
                this.f19919k.setPlayer(null);
            }
        }
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f19913e;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f19927s != z) {
            this.f19927s = z;
            m23317c(false);
        }
    }

    public void setShowBuffering(boolean z) {
        if (this.f19926r != z) {
            this.f19926r = z;
            m23308h();
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super ExoPlaybackException> gVar) {
        if (this.f19928t != gVar) {
            this.f19928t = gVar;
            m23306i();
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m22985b(this.f19918j != null);
        this.f19929u = charSequence;
        m23306i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f19922n;
        if (player == null || !player.mo25287y()) {
            boolean z = m23338a(keyEvent.getKeyCode()) && this.f19923o && !this.f19919k.m23433c();
            m23327a(true);
            return z || m23335a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }
        this.f19921m.requestFocus();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m23335a(KeyEvent keyEvent) {
        return this.f19923o && this.f19919k.m23443a(keyEvent);
    }

    /* renamed from: a */
    public boolean m23339a() {
        PlayerControlView playerControlView = this.f19919k;
        return playerControlView != null && playerControlView.m23433c();
    }

    /* renamed from: b */
    public void m23325b() {
        m23320b(m23316d());
    }

    /* renamed from: c */
    public void m23319c() {
        PlayerControlView playerControlView = this.f19919k;
        if (playerControlView != null) {
            playerControlView.m23436b();
        }
    }

    public int getControllerShowTimeoutMs() {
        return this.f19930v;
    }

    public void setControllerShowTimeoutMs(int i) {
        Assertions.m22985b(this.f19919k != null);
        this.f19930v = i;
        if (this.f19919k.m23433c()) {
            m23325b();
        }
    }

    public boolean getControllerHideOnTouch() {
        return this.f19933y;
    }

    public void setControllerHideOnTouch(boolean z) {
        Assertions.m22985b(this.f19919k != null);
        this.f19933y = z;
    }

    public boolean getControllerAutoShow() {
        return this.f19931w;
    }

    public void setControllerAutoShow(boolean z) {
        this.f19931w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f19932x = z;
    }

    public void setControllerVisibilityListener(PlayerControlView.AbstractC2813b bVar) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setVisibilityListener(bVar);
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer vVar) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setPlaybackPreparer(vVar);
    }

    public void setControlDispatcher(@Nullable ControlDispatcher dVar) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setControlDispatcher(dVar);
    }

    public void setRewindIncrementMs(int i) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setRewindIncrementMs(i);
    }

    public void setFastForwardIncrementMs(int i) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setFastForwardIncrementMs(i);
    }

    public void setRepeatToggleModes(int i) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setRepeatToggleModes(i);
    }

    public void setShowShuffleButton(boolean z) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setShowShuffleButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.setShowMultiWindowTimeBar(z);
    }

    /* renamed from: a */
    public void m23326a(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        Assertions.m22985b(this.f19919k != null);
        this.f19919k.m23437a(jArr, zArr);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC2803a aVar) {
        Assertions.m22985b(this.f19912d != null);
        this.f19912d.setAspectRatioListener(aVar);
    }

    public View getVideoSurfaceView() {
        return this.f19914f;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f19921m;
    }

    public SubtitleView getSubtitleView() {
        return this.f19916h;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f19923o || this.f19922n == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!this.f19919k.m23433c()) {
            m23327a(true);
        } else if (this.f19933y) {
            this.f19919k.m23436b();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.f19923o || this.f19922n == null) {
            return false;
        }
        m23327a(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m23327a(boolean z) {
        if ((!m23314e() || !this.f19932x) && this.f19923o) {
            boolean z2 = this.f19919k.m23433c() && this.f19919k.getShowTimeoutMs() <= 0;
            boolean d = m23316d();
            if (z || z2 || d) {
                m23320b(d);
            }
        }
    }

    /* renamed from: d */
    private boolean m23316d() {
        Player player = this.f19922n;
        if (player == null) {
            return true;
        }
        int d = player.mo25308d();
        return this.f19931w && (d == 1 || d == 4 || !this.f19922n.mo25306f());
    }

    /* renamed from: b */
    private void m23320b(boolean z) {
        if (this.f19923o) {
            this.f19919k.setShowTimeoutMs(z ? 0 : this.f19930v);
            this.f19919k.m23448a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m23314e() {
        Player player = this.f19922n;
        return player != null && player.mo25287y() && this.f19922n.mo25306f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m23317c(boolean z) {
        Player player = this.f19922n;
        if (player != null && !player.mo25338D().m24796a()) {
            if (z && !this.f19927s) {
                m23310g();
            }
            TrackSelectionArray E = this.f19922n.mo25337E();
            for (int i = 0; i < E.f19722a; i++) {
                if (this.f19922n.mo25310c(i) == 2 && E.m23481a(i) != null) {
                    m23312f();
                    return;
                }
            }
            m23310g();
            if (this.f19924p) {
                for (int i2 = 0; i2 < E.f19722a; i2++) {
                    TrackSelection a = E.m23481a(i2);
                    if (a != null) {
                        for (int i3 = 0; i3 < a.mo23486g(); i3++) {
                            Metadata metadata = a.mo23498a(i3).f15211f;
                            if (metadata != null && m23332a(metadata)) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                if (m23336a(this.f19925q)) {
                    return;
                }
            }
            m23312f();
        } else if (!this.f19927s) {
            m23312f();
            m23310g();
        }
    }

    /* renamed from: a */
    private boolean m23332a(Metadata metadata) {
        for (int i = 0; i < metadata.m25127a(); i++) {
            Metadata.Entry a = metadata.m25126a(i);
            if (a instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) a).f17449e;
                return m23336a(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m23336a(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f19912d;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width / height);
                }
                this.f19915g.setImageBitmap(bitmap);
                this.f19915g.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    private void m23312f() {
        ImageView imageView = this.f19915g;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f19915g.setVisibility(4);
        }
    }

    /* renamed from: g */
    private void m23310g() {
        View view = this.f19913e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m23308h() {
        Player player;
        if (this.f19917i != null) {
            int i = 0;
            boolean z = this.f19926r && (player = this.f19922n) != null && player.mo25308d() == 2 && this.f19922n.mo25306f();
            View view = this.f19917i;
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m23306i() {
        TextView textView = this.f19918j;
        if (textView != null) {
            CharSequence charSequence = this.f19929u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f19918j.setVisibility(0);
                return;
            }
            ExoPlaybackException exoPlaybackException = null;
            Player player = this.f19922n;
            if (!(player == null || player.mo25308d() != 1 || this.f19928t == null)) {
                exoPlaybackException = this.f19922n.mo25307e();
            }
            if (exoPlaybackException != null) {
                this.f19918j.setText((CharSequence) this.f19928t.m22867a(exoPlaybackException).second);
                this.f19918j.setVisibility(0);
                return;
            }
            this.f19918j.setVisibility(8);
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    private static void m23337a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C2824R.C2825drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C2824R.color.exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    private static void m23324b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C2824R.C2825drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C2824R.color.exo_edit_mode_background_color));
    }

    /* renamed from: a */
    private static void m23331a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m23323b(TextureView textureView, int i) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$a */
    /* loaded from: classes.dex */
    public final class View$OnLayoutChangeListenerC2823a extends Player.AbstractC2425a implements View.OnLayoutChangeListener, TextOutput, VideoListener {
        private View$OnLayoutChangeListenerC2823a() {
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        /* renamed from: a */
        public void mo23298a(List<Cue> list) {
            if (PlayerView.this.f19916h != null) {
                PlayerView.this.f19916h.mo23298a(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: a */
        public void mo22613a(int i, int i2, int i3, float f) {
            if (PlayerView.this.f19912d != null) {
                float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
                if (PlayerView.this.f19914f instanceof TextureView) {
                    if (i3 == 90 || i3 == 270) {
                        f2 = 1.0f / f2;
                    }
                    if (PlayerView.this.f19934z != 0) {
                        PlayerView.this.f19914f.removeOnLayoutChangeListener(this);
                    }
                    PlayerView.this.f19934z = i3;
                    if (PlayerView.this.f19934z != 0) {
                        PlayerView.this.f19914f.addOnLayoutChangeListener(this);
                    }
                    PlayerView.m23323b((TextureView) PlayerView.this.f19914f, PlayerView.this.f19934z);
                }
                PlayerView.this.f19912d.setAspectRatio(f2);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: b */
        public void mo22612b() {
            if (PlayerView.this.f19913e != null) {
                PlayerView.this.f19913e.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
            PlayerView.this.m23317c(false);
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
            PlayerView.this.m23308h();
            PlayerView.this.m23306i();
            if (!PlayerView.this.m23314e() || !PlayerView.this.f19932x) {
                PlayerView.this.m23327a(false);
            } else {
                PlayerView.this.m23319c();
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2425a, com.google.android.exoplayer2.Player.AbstractC2426b
        /* renamed from: b */
        public void mo323b(int i) {
            if (PlayerView.this.m23314e() && PlayerView.this.f19932x) {
                PlayerView.this.m23319c();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m23323b((TextureView) view, PlayerView.this.f19934z);
        }
    }
}
