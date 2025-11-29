package com.google.android.exoplayer2.p180ui;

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
import com.google.android.exoplayer2.p180ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p180ui.PlayerControlView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ErrorMessageProvider;
import com.google.android.exoplayer2.video.VideoListener;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {

    /* renamed from: a */
    private static final int f17883a = 0;

    /* renamed from: b */
    private static final int f17884b = 1;

    /* renamed from: c */
    private static final int f17885c = 2;

    /* renamed from: d */
    private final AspectRatioFrameLayout f17886d;

    /* renamed from: e */
    private final View f17887e;

    /* renamed from: f */
    private final View f17888f;

    /* renamed from: g */
    private final ImageView f17889g;

    /* renamed from: h */
    private final SubtitleView f17890h;
    @Nullable

    /* renamed from: i */
    private final View f17891i;
    @Nullable

    /* renamed from: j */
    private final TextView f17892j;

    /* renamed from: k */
    private final PlayerControlView f17893k;

    /* renamed from: l */
    private final View$OnLayoutChangeListenerC2461a f17894l;

    /* renamed from: m */
    private final FrameLayout f17895m;

    /* renamed from: n */
    private Player f17896n;

    /* renamed from: o */
    private boolean f17897o;

    /* renamed from: p */
    private boolean f17898p;

    /* renamed from: q */
    private Bitmap f17899q;

    /* renamed from: r */
    private boolean f17900r;

    /* renamed from: s */
    private boolean f17901s;
    @Nullable

    /* renamed from: t */
    private ErrorMessageProvider<? super ExoPlaybackException> f17902t;
    @Nullable

    /* renamed from: u */
    private CharSequence f17903u;

    /* renamed from: v */
    private int f17904v;

    /* renamed from: w */
    private boolean f17905w;

    /* renamed from: x */
    private boolean f17906x;

    /* renamed from: y */
    private boolean f17907y;

    /* renamed from: z */
    private int f17908z;

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    private boolean m20753a(int i) {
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
            this.f17886d = null;
            this.f17887e = null;
            this.f17888f = null;
            this.f17889g = null;
            this.f17890h = null;
            this.f17891i = null;
            this.f17892j = null;
            this.f17893k = null;
            this.f17894l = null;
            this.f17895m = null;
            ImageView imageView = new ImageView(context);
            if (C2493ab.f18334a >= 23) {
                m20752a(getResources(), imageView);
            } else {
                m20739b(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i7 = C2462R.C2465layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2462R.styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(C2462R.styleable.PlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(C2462R.styleable.PlayerView_shutter_background_color, 0);
                i7 = obtainStyledAttributes.getResourceId(C2462R.styleable.PlayerView_player_layout_id, i7);
                z3 = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(C2462R.styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(C2462R.styleable.PlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(C2462R.styleable.PlayerView_resize_mode, 0);
                int i8 = obtainStyledAttributes.getInt(C2462R.styleable.PlayerView_show_timeout, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_auto_show, true);
                z6 = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_show_buffering, false);
                this.f17901s = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_keep_content_on_player_reset, this.f17901s);
                boolean z10 = obtainStyledAttributes.getBoolean(C2462R.styleable.PlayerView_hide_during_ads, true);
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
        this.f17894l = new View$OnLayoutChangeListenerC2461a();
        setDescendantFocusability(262144);
        this.f17886d = (AspectRatioFrameLayout) findViewById(C2462R.C2464id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f17886d;
        if (aspectRatioFrameLayout != null) {
            m20746a(aspectRatioFrameLayout, i2);
        }
        this.f17887e = findViewById(C2462R.C2464id.exo_shutter);
        View view = this.f17887e;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.f17886d == null || i3 == 0) {
            this.f17888f = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            this.f17888f = i3 == 2 ? new TextureView(context) : new SurfaceView(context);
            this.f17888f.setLayoutParams(layoutParams);
            this.f17886d.addView(this.f17888f, 0);
        }
        this.f17895m = (FrameLayout) findViewById(C2462R.C2464id.exo_overlay);
        this.f17889g = (ImageView) findViewById(C2462R.C2464id.exo_artwork);
        this.f17898p = z3 && this.f17889g != null;
        if (i4 != 0) {
            this.f17899q = BitmapFactory.decodeResource(context.getResources(), i4);
        }
        this.f17890h = (SubtitleView) findViewById(C2462R.C2464id.exo_subtitles);
        SubtitleView subtitleView = this.f17890h;
        if (subtitleView != null) {
            subtitleView.m20712b();
            this.f17890h.m20718a();
        }
        this.f17891i = findViewById(C2462R.C2464id.exo_buffering);
        View view2 = this.f17891i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f17900r = z6;
        this.f17892j = (TextView) findViewById(C2462R.C2464id.exo_error_message);
        TextView textView = this.f17892j;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(C2462R.C2464id.exo_controller);
        View findViewById = findViewById(C2462R.C2464id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f17893k = playerControlView;
            z8 = false;
        } else if (findViewById != null) {
            z8 = false;
            this.f17893k = new PlayerControlView(context, null, 0, attributeSet);
            this.f17893k.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f17893k, indexOfChild);
        } else {
            z8 = false;
            this.f17893k = null;
        }
        this.f17904v = this.f17893k == null ? 0 : i6;
        this.f17907y = z7;
        this.f17905w = z5;
        this.f17906x = z2;
        if (z && this.f17893k != null) {
            z8 = true;
        }
        this.f17897o = z8;
        m20734c();
    }

    /* renamed from: a */
    public static void m20748a(@NonNull Player player, @Nullable PlayerView playerView, @Nullable PlayerView playerView2) {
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
        return this.f17896n;
    }

    public void setPlayer(Player player) {
        Player player2 = this.f17896n;
        if (player2 != player) {
            if (player2 != null) {
                player2.mo22729b(this.f17894l);
                Player.AbstractC2066d b = this.f17896n.mo22732b();
                if (b != null) {
                    b.mo23679b(this.f17894l);
                    View view = this.f17888f;
                    if (view instanceof TextureView) {
                        b.mo23688b((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        b.mo23689b((SurfaceView) view);
                    }
                }
                Player.AbstractC2065c c = this.f17896n.mo22726c();
                if (c != null) {
                    c.mo23680b(this.f17894l);
                }
            }
            this.f17896n = player;
            if (this.f17897o) {
                this.f17893k.setPlayer(player);
            }
            SubtitleView subtitleView = this.f17890h;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            m20723h();
            m20721i();
            m20732c(true);
            if (player != null) {
                Player.AbstractC2066d b2 = player.mo22732b();
                if (b2 != null) {
                    View view2 = this.f17888f;
                    if (view2 instanceof TextureView) {
                        b2.mo23707a((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        b2.mo23708a((SurfaceView) view2);
                    }
                    b2.mo23694a(this.f17894l);
                }
                Player.AbstractC2065c c2 = player.mo22726c();
                if (c2 != null) {
                    c2.mo23695a(this.f17894l);
                }
                player.mo22743a(this.f17894l);
                m20742a(false);
                return;
            }
            m20734c();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f17888f;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public void setResizeMode(int i) {
        Assertions.m20400b(this.f17886d != null);
        this.f17886d.setResizeMode(i);
    }

    public int getResizeMode() {
        Assertions.m20400b(this.f17886d != null);
        return this.f17886d.getResizeMode();
    }

    public boolean getUseArtwork() {
        return this.f17898p;
    }

    public void setUseArtwork(boolean z) {
        Assertions.m20400b(!z || this.f17889g != null);
        if (this.f17898p != z) {
            this.f17898p = z;
            m20732c(false);
        }
    }

    public Bitmap getDefaultArtwork() {
        return this.f17899q;
    }

    public void setDefaultArtwork(Bitmap bitmap) {
        if (this.f17899q != bitmap) {
            this.f17899q = bitmap;
            m20732c(false);
        }
    }

    public boolean getUseController() {
        return this.f17897o;
    }

    public void setUseController(boolean z) {
        Assertions.m20400b(!z || this.f17893k != null);
        if (this.f17897o != z) {
            this.f17897o = z;
            if (z) {
                this.f17893k.setPlayer(this.f17896n);
                return;
            }
            PlayerControlView playerControlView = this.f17893k;
            if (playerControlView != null) {
                playerControlView.m20851b();
                this.f17893k.setPlayer(null);
            }
        }
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f17887e;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f17901s != z) {
            this.f17901s = z;
            m20732c(false);
        }
    }

    public void setShowBuffering(boolean z) {
        if (this.f17900r != z) {
            this.f17900r = z;
            m20723h();
        }
    }

    public void setErrorMessageProvider(@Nullable ErrorMessageProvider<? super ExoPlaybackException> gVar) {
        if (this.f17902t != gVar) {
            this.f17902t = gVar;
            m20721i();
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        Assertions.m20400b(this.f17892j != null);
        this.f17903u = charSequence;
        m20721i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player player = this.f17896n;
        if (player == null || !player.mo22702y()) {
            boolean z = m20753a(keyEvent.getKeyCode()) && this.f17897o && !this.f17893k.m20848c();
            m20742a(true);
            return z || m20750a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }
        this.f17895m.requestFocus();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m20750a(KeyEvent keyEvent) {
        return this.f17897o && this.f17893k.m20858a(keyEvent);
    }

    /* renamed from: a */
    public boolean m20754a() {
        PlayerControlView playerControlView = this.f17893k;
        return playerControlView != null && playerControlView.m20848c();
    }

    /* renamed from: b */
    public void m20740b() {
        m20735b(m20731d());
    }

    /* renamed from: c */
    public void m20734c() {
        PlayerControlView playerControlView = this.f17893k;
        if (playerControlView != null) {
            playerControlView.m20851b();
        }
    }

    public int getControllerShowTimeoutMs() {
        return this.f17904v;
    }

    public void setControllerShowTimeoutMs(int i) {
        Assertions.m20400b(this.f17893k != null);
        this.f17904v = i;
        if (this.f17893k.m20848c()) {
            m20740b();
        }
    }

    public boolean getControllerHideOnTouch() {
        return this.f17907y;
    }

    public void setControllerHideOnTouch(boolean z) {
        Assertions.m20400b(this.f17893k != null);
        this.f17907y = z;
    }

    public boolean getControllerAutoShow() {
        return this.f17905w;
    }

    public void setControllerAutoShow(boolean z) {
        this.f17905w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f17906x = z;
    }

    public void setControllerVisibilityListener(PlayerControlView.AbstractC2451b bVar) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setVisibilityListener(bVar);
    }

    public void setPlaybackPreparer(@Nullable PlaybackPreparer vVar) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setPlaybackPreparer(vVar);
    }

    public void setControlDispatcher(@Nullable ControlDispatcher dVar) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setControlDispatcher(dVar);
    }

    public void setRewindIncrementMs(int i) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setRewindIncrementMs(i);
    }

    public void setFastForwardIncrementMs(int i) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setFastForwardIncrementMs(i);
    }

    public void setRepeatToggleModes(int i) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setRepeatToggleModes(i);
    }

    public void setShowShuffleButton(boolean z) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setShowShuffleButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.setShowMultiWindowTimeBar(z);
    }

    /* renamed from: a */
    public void m20741a(@Nullable long[] jArr, @Nullable boolean[] zArr) {
        Assertions.m20400b(this.f17893k != null);
        this.f17893k.m20852a(jArr, zArr);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC2441a aVar) {
        Assertions.m20400b(this.f17886d != null);
        this.f17886d.setAspectRatioListener(aVar);
    }

    public View getVideoSurfaceView() {
        return this.f17888f;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f17895m;
    }

    public SubtitleView getSubtitleView() {
        return this.f17890h;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f17897o || this.f17896n == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!this.f17893k.m20848c()) {
            m20742a(true);
        } else if (this.f17907y) {
            this.f17893k.m20851b();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.f17897o || this.f17896n == null) {
            return false;
        }
        m20742a(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20742a(boolean z) {
        if ((!m20729e() || !this.f17906x) && this.f17897o) {
            boolean z2 = this.f17893k.m20848c() && this.f17893k.getShowTimeoutMs() <= 0;
            boolean d = m20731d();
            if (z || z2 || d) {
                m20735b(d);
            }
        }
    }

    /* renamed from: d */
    private boolean m20731d() {
        Player player = this.f17896n;
        if (player == null) {
            return true;
        }
        int d = player.mo22723d();
        return this.f17905w && (d == 1 || d == 4 || !this.f17896n.mo22721f());
    }

    /* renamed from: b */
    private void m20735b(boolean z) {
        if (this.f17897o) {
            this.f17893k.setShowTimeoutMs(z ? 0 : this.f17904v);
            this.f17893k.m20863a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m20729e() {
        Player player = this.f17896n;
        return player != null && player.mo22702y() && this.f17896n.mo22721f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m20732c(boolean z) {
        Player player = this.f17896n;
        if (player != null && !player.mo22753D().m22211a()) {
            if (z && !this.f17901s) {
                m20725g();
            }
            TrackSelectionArray E = this.f17896n.mo22752E();
            for (int i = 0; i < E.f17696a; i++) {
                if (this.f17896n.mo22725c(i) == 2 && E.m20896a(i) != null) {
                    m20727f();
                    return;
                }
            }
            m20725g();
            if (this.f17898p) {
                for (int i2 = 0; i2 < E.f17696a; i2++) {
                    TrackSelection a = E.m20896a(i2);
                    if (a != null) {
                        for (int i3 = 0; i3 < a.mo20901g(); i3++) {
                            Metadata metadata = a.mo20913a(i3).f13185f;
                            if (metadata != null && m20747a(metadata)) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                if (m20751a(this.f17899q)) {
                    return;
                }
            }
            m20727f();
        } else if (!this.f17901s) {
            m20727f();
            m20725g();
        }
    }

    /* renamed from: a */
    private boolean m20747a(Metadata metadata) {
        for (int i = 0; i < metadata.m22542a(); i++) {
            Metadata.Entry a = metadata.m22541a(i);
            if (a instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) a).f15423e;
                return m20751a(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m20751a(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f17886d;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width / height);
                }
                this.f17889g.setImageBitmap(bitmap);
                this.f17889g.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    private void m20727f() {
        ImageView imageView = this.f17889g;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f17889g.setVisibility(4);
        }
    }

    /* renamed from: g */
    private void m20725g() {
        View view = this.f17887e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m20723h() {
        Player player;
        if (this.f17891i != null) {
            int i = 0;
            boolean z = this.f17900r && (player = this.f17896n) != null && player.mo22723d() == 2 && this.f17896n.mo22721f();
            View view = this.f17891i;
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m20721i() {
        TextView textView = this.f17892j;
        if (textView != null) {
            CharSequence charSequence = this.f17903u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f17892j.setVisibility(0);
                return;
            }
            ExoPlaybackException exoPlaybackException = null;
            Player player = this.f17896n;
            if (!(player == null || player.mo22723d() != 1 || this.f17902t == null)) {
                exoPlaybackException = this.f17896n.mo22722e();
            }
            if (exoPlaybackException != null) {
                this.f17892j.setText((CharSequence) this.f17902t.m20282a(exoPlaybackException).second);
                this.f17892j.setVisibility(0);
                return;
            }
            this.f17892j.setVisibility(8);
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    private static void m20752a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C2462R.C2463drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C2462R.color.exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    private static void m20739b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C2462R.C2463drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C2462R.color.exo_edit_mode_background_color));
    }

    /* renamed from: a */
    private static void m20746a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m20738b(TextureView textureView, int i) {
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
    public final class View$OnLayoutChangeListenerC2461a extends Player.AbstractC2063a implements View.OnLayoutChangeListener, TextOutput, VideoListener {
        private View$OnLayoutChangeListenerC2461a() {
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        /* renamed from: a */
        public void mo20713a(List<Cue> list) {
            if (PlayerView.this.f17890h != null) {
                PlayerView.this.f17890h.mo20713a(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: a */
        public void mo20028a(int i, int i2, int i3, float f) {
            if (PlayerView.this.f17886d != null) {
                float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
                if (PlayerView.this.f17888f instanceof TextureView) {
                    if (i3 == 90 || i3 == 270) {
                        f2 = 1.0f / f2;
                    }
                    if (PlayerView.this.f17908z != 0) {
                        PlayerView.this.f17888f.removeOnLayoutChangeListener(this);
                    }
                    PlayerView.this.f17908z = i3;
                    if (PlayerView.this.f17908z != 0) {
                        PlayerView.this.f17888f.addOnLayoutChangeListener(this);
                    }
                    PlayerView.m20738b((TextureView) PlayerView.this.f17888f, PlayerView.this.f17908z);
                }
                PlayerView.this.f17886d.setAspectRatio(f2);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoListener
        /* renamed from: b */
        public void mo20027b() {
            if (PlayerView.this.f17887e != null) {
                PlayerView.this.f17887e.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo329a(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
            PlayerView.this.m20732c(false);
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: a */
        public void mo324a(boolean z, int i) {
            PlayerView.this.m20723h();
            PlayerView.this.m20721i();
            if (!PlayerView.this.m20729e() || !PlayerView.this.f17906x) {
                PlayerView.this.m20742a(false);
            } else {
                PlayerView.this.m20734c();
            }
        }

        @Override // com.google.android.exoplayer2.Player.AbstractC2063a, com.google.android.exoplayer2.Player.AbstractC2064b
        /* renamed from: b */
        public void mo322b(int i) {
            if (PlayerView.this.m20729e() && PlayerView.this.f17906x) {
                PlayerView.this.m20734c();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m20738b((TextureView) view, PlayerView.this.f17908z);
        }
    }
}
