package com.google.android.exoplayer2.p217ui;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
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
import com.google.android.exoplayer2.AbstractC6039d;
import com.google.android.exoplayer2.AbstractC6872w;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.p217ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p217ui.PlayerControlView;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.AbstractC6667j;
import com.google.android.exoplayer2.text.C6610b;
import com.google.android.exoplayer2.trackselection.AbstractC6687f;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.util.AbstractC6821g;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.video.AbstractC6862e;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes4.dex */
public class PlayerView extends FrameLayout {

    /* renamed from: a */
    private static final int f21980a = 0;

    /* renamed from: b */
    private static final int f21981b = 1;

    /* renamed from: c */
    private static final int f21982c = 2;

    /* renamed from: d */
    private final AspectRatioFrameLayout f21983d;

    /* renamed from: e */
    private final View f21984e;

    /* renamed from: f */
    private final View f21985f;

    /* renamed from: g */
    private final ImageView f21986g;

    /* renamed from: h */
    private final SubtitleView f21987h;
    @AbstractC0209ag

    /* renamed from: i */
    private final View f21988i;
    @AbstractC0209ag

    /* renamed from: j */
    private final TextView f21989j;

    /* renamed from: k */
    private final PlayerControlView f21990k;

    /* renamed from: l */
    private final View$OnLayoutChangeListenerC6708a f21991l;

    /* renamed from: m */
    private final FrameLayout f21992m;

    /* renamed from: n */
    private AbstractC6873x f21993n;

    /* renamed from: o */
    private boolean f21994o;

    /* renamed from: p */
    private boolean f21995p;

    /* renamed from: q */
    private Bitmap f21996q;

    /* renamed from: r */
    private boolean f21997r;

    /* renamed from: s */
    private boolean f21998s;
    @AbstractC0209ag

    /* renamed from: t */
    private AbstractC6821g<? super ExoPlaybackException> f21999t;
    @AbstractC0209ag

    /* renamed from: u */
    private CharSequence f22000u;

    /* renamed from: v */
    private int f22001v;

    /* renamed from: w */
    private boolean f22002w;

    /* renamed from: x */
    private boolean f22003x;

    /* renamed from: y */
    private boolean f22004y;

    /* renamed from: z */
    private int f22005z;

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    private boolean m48226a(int i) {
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
            this.f21983d = null;
            this.f21984e = null;
            this.f21985f = null;
            this.f21986g = null;
            this.f21987h = null;
            this.f21988i = null;
            this.f21989j = null;
            this.f21990k = null;
            this.f21991l = null;
            this.f21992m = null;
            ImageView imageView = new ImageView(context);
            if (C6812ad.f22479a >= 23) {
                m48225a(getResources(), imageView);
            } else {
                m48213b(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i7 = C6709R.C6712layout.exo_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C6709R.styleable.PlayerView, 0, 0);
            try {
                z4 = obtainStyledAttributes.hasValue(C6709R.styleable.PlayerView_shutter_background_color);
                i5 = obtainStyledAttributes.getColor(C6709R.styleable.PlayerView_shutter_background_color, 0);
                i7 = obtainStyledAttributes.getResourceId(C6709R.styleable.PlayerView_player_layout_id, i7);
                z3 = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_use_artwork, true);
                i4 = obtainStyledAttributes.getResourceId(C6709R.styleable.PlayerView_default_artwork, 0);
                z = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_use_controller, true);
                i3 = obtainStyledAttributes.getInt(C6709R.styleable.PlayerView_surface_type, 1);
                i2 = obtainStyledAttributes.getInt(C6709R.styleable.PlayerView_resize_mode, 0);
                int i8 = obtainStyledAttributes.getInt(C6709R.styleable.PlayerView_show_timeout, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_hide_on_touch, true);
                z5 = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_auto_show, true);
                z6 = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_show_buffering, false);
                this.f21998s = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_keep_content_on_player_reset, this.f21998s);
                boolean z10 = obtainStyledAttributes.getBoolean(C6709R.styleable.PlayerView_hide_during_ads, true);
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
        this.f21991l = new View$OnLayoutChangeListenerC6708a();
        setDescendantFocusability(262144);
        this.f21983d = (AspectRatioFrameLayout) findViewById(C6709R.C6711id.exo_content_frame);
        AspectRatioFrameLayout aspectRatioFrameLayout = this.f21983d;
        if (aspectRatioFrameLayout != null) {
            m48220a(aspectRatioFrameLayout, i2);
        }
        this.f21984e = findViewById(C6709R.C6711id.exo_shutter);
        View view = this.f21984e;
        if (view != null && z4) {
            view.setBackgroundColor(i5);
        }
        if (this.f21983d == null || i3 == 0) {
            this.f21985f = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            this.f21985f = i3 == 2 ? new TextureView(context) : new SurfaceView(context);
            this.f21985f.setLayoutParams(layoutParams);
            this.f21983d.addView(this.f21985f, 0);
        }
        this.f21992m = (FrameLayout) findViewById(C6709R.C6711id.exo_overlay);
        this.f21986g = (ImageView) findViewById(C6709R.C6711id.exo_artwork);
        this.f21995p = z3 && this.f21986g != null;
        if (i4 != 0) {
            this.f21996q = BitmapFactory.decodeResource(context.getResources(), i4);
        }
        this.f21987h = (SubtitleView) findViewById(C6709R.C6711id.exo_subtitles);
        SubtitleView subtitleView = this.f21987h;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            this.f21987h.setUserDefaultTextSize();
        }
        this.f21988i = findViewById(C6709R.C6711id.exo_buffering);
        View view2 = this.f21988i;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.f21997r = z6;
        this.f21989j = (TextView) findViewById(C6709R.C6711id.exo_error_message);
        TextView textView = this.f21989j;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(C6709R.C6711id.exo_controller);
        View findViewById = findViewById(C6709R.C6711id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f21990k = playerControlView;
            z8 = false;
        } else if (findViewById != null) {
            z8 = false;
            this.f21990k = new PlayerControlView(context, null, 0, attributeSet);
            this.f21990k.setLayoutParams(findViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById);
            viewGroup.removeView(findViewById);
            viewGroup.addView(this.f21990k, indexOfChild);
        } else {
            z8 = false;
            this.f21990k = null;
        }
        this.f22001v = this.f21990k == null ? 0 : i6;
        this.f22004y = z7;
        this.f22002w = z5;
        this.f22003x = z2;
        if (z && this.f21990k != null) {
            z8 = true;
        }
        this.f21994o = z8;
        m48208c();
    }

    /* renamed from: a */
    public static void m48216a(@AbstractC0208af AbstractC6873x xVar, @AbstractC0209ag PlayerView playerView, @AbstractC0209ag PlayerView playerView2) {
        if (playerView != playerView2) {
            if (playerView2 != null) {
                playerView2.setPlayer(xVar);
            }
            if (playerView != null) {
                playerView.setPlayer(null);
            }
        }
    }

    public AbstractC6873x getPlayer() {
        return this.f21993n;
    }

    public void setPlayer(AbstractC6873x xVar) {
        AbstractC6873x xVar2 = this.f21993n;
        if (xVar2 != xVar) {
            if (xVar2 != null) {
                xVar2.mo47423b(this.f21991l);
                AbstractC6873x.AbstractC6880g b = this.f21993n.mo47425b();
                if (b != null) {
                    b.mo47381b(this.f21991l);
                    View view = this.f21985f;
                    if (view instanceof TextureView) {
                        b.mo47382b((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        b.mo47383b((SurfaceView) view);
                    }
                }
                AbstractC6873x.AbstractC6878e c = this.f21993n.mo47421c();
                if (c != null) {
                    c.mo47393b(this.f21991l);
                }
            }
            this.f21993n = xVar;
            if (this.f21994o) {
                this.f21990k.setPlayer(xVar);
            }
            SubtitleView subtitleView = this.f21987h;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            m48197h();
            m48195i();
            m48206c(true);
            if (xVar != null) {
                AbstractC6873x.AbstractC6880g b2 = xVar.mo47425b();
                if (b2 != null) {
                    View view2 = this.f21985f;
                    if (view2 instanceof TextureView) {
                        b2.mo47387a((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        b2.mo47388a((SurfaceView) view2);
                    }
                    b2.mo47386a(this.f21991l);
                }
                AbstractC6873x.AbstractC6878e c2 = xVar.mo47421c();
                if (c2 != null) {
                    c2.mo47394a(this.f21991l);
                }
                xVar.mo47427a(this.f21991l);
                m48215a(false);
                return;
            }
            m48208c();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f21985f;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public void setResizeMode(int i) {
        C6808a.m47822b(this.f21983d != null);
        this.f21983d.setResizeMode(i);
    }

    public int getResizeMode() {
        C6808a.m47822b(this.f21983d != null);
        return this.f21983d.getResizeMode();
    }

    public boolean getUseArtwork() {
        return this.f21995p;
    }

    public void setUseArtwork(boolean z) {
        C6808a.m47822b(!z || this.f21986g != null);
        if (this.f21995p != z) {
            this.f21995p = z;
            m48206c(false);
        }
    }

    public Bitmap getDefaultArtwork() {
        return this.f21996q;
    }

    public void setDefaultArtwork(Bitmap bitmap) {
        if (this.f21996q != bitmap) {
            this.f21996q = bitmap;
            m48206c(false);
        }
    }

    public boolean getUseController() {
        return this.f21994o;
    }

    public void setUseController(boolean z) {
        C6808a.m47822b(!z || this.f21990k != null);
        if (this.f21994o != z) {
            this.f21994o = z;
            if (z) {
                this.f21990k.setPlayer(this.f21993n);
                return;
            }
            PlayerControlView playerControlView = this.f21990k;
            if (playerControlView != null) {
                playerControlView.m48270b();
                this.f21990k.setPlayer(null);
            }
        }
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f21984e;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f21998s != z) {
            this.f21998s = z;
            m48206c(false);
        }
    }

    public void setShowBuffering(boolean z) {
        if (this.f21997r != z) {
            this.f21997r = z;
            m48197h();
        }
    }

    public void setErrorMessageProvider(@AbstractC0209ag AbstractC6821g<? super ExoPlaybackException> gVar) {
        if (this.f21999t != gVar) {
            this.f21999t = gVar;
            m48195i();
        }
    }

    public void setCustomErrorMessage(@AbstractC0209ag CharSequence charSequence) {
        C6808a.m47822b(this.f21989j != null);
        this.f22000u = charSequence;
        m48195i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC6873x xVar = this.f21993n;
        if (xVar == null || !xVar.mo47397y()) {
            boolean z = m48226a(keyEvent.getKeyCode()) && this.f21994o && !this.f21990k.m48267c();
            m48215a(true);
            return z || m48223a(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }
        this.f21992m.requestFocus();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public boolean m48223a(KeyEvent keyEvent) {
        return this.f21994o && this.f21990k.m48276a(keyEvent);
    }

    /* renamed from: a */
    public boolean m48227a() {
        PlayerControlView playerControlView = this.f21990k;
        return playerControlView != null && playerControlView.m48267c();
    }

    /* renamed from: b */
    public void m48214b() {
        m48209b(m48205d());
    }

    /* renamed from: c */
    public void m48208c() {
        PlayerControlView playerControlView = this.f21990k;
        if (playerControlView != null) {
            playerControlView.m48270b();
        }
    }

    public int getControllerShowTimeoutMs() {
        return this.f22001v;
    }

    public void setControllerShowTimeoutMs(int i) {
        C6808a.m47822b(this.f21990k != null);
        this.f22001v = i;
        if (this.f21990k.m48267c()) {
            m48214b();
        }
    }

    public boolean getControllerHideOnTouch() {
        return this.f22004y;
    }

    public void setControllerHideOnTouch(boolean z) {
        C6808a.m47822b(this.f21990k != null);
        this.f22004y = z;
    }

    public boolean getControllerAutoShow() {
        return this.f22002w;
    }

    public void setControllerAutoShow(boolean z) {
        this.f22002w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f22003x = z;
    }

    public void setControllerVisibilityListener(PlayerControlView.AbstractC6706b bVar) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setVisibilityListener(bVar);
    }

    public void setPlaybackPreparer(@AbstractC0209ag AbstractC6872w wVar) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setPlaybackPreparer(wVar);
    }

    public void setControlDispatcher(@AbstractC0209ag AbstractC6039d dVar) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setControlDispatcher(dVar);
    }

    public void setRewindIncrementMs(int i) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setRewindIncrementMs(i);
    }

    public void setFastForwardIncrementMs(int i) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setFastForwardIncrementMs(i);
    }

    public void setRepeatToggleModes(int i) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setRepeatToggleModes(i);
    }

    public void setShowShuffleButton(boolean z) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setShowShuffleButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setShowMultiWindowTimeBar(z);
    }

    public void setExtraAdGroupMarkers(@AbstractC0209ag long[] jArr, @AbstractC0209ag boolean[] zArr) {
        C6808a.m47822b(this.f21990k != null);
        this.f21990k.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC6695a aVar) {
        C6808a.m47822b(this.f21983d != null);
        this.f21983d.setAspectRatioListener(aVar);
    }

    public View getVideoSurfaceView() {
        return this.f21985f;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f21992m;
    }

    public SubtitleView getSubtitleView() {
        return this.f21987h;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f21994o || this.f21993n == null || motionEvent.getActionMasked() != 0) {
            return false;
        }
        if (!this.f21990k.m48267c()) {
            m48215a(true);
        } else if (this.f22004y) {
            this.f21990k.m48270b();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!this.f21994o || this.f21993n == null) {
            return false;
        }
        m48215a(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m48215a(boolean z) {
        if ((!m48203e() || !this.f22003x) && this.f21994o) {
            boolean z2 = this.f21990k.m48267c() && this.f21990k.getShowTimeoutMs() <= 0;
            boolean d = m48205d();
            if (z || z2 || d) {
                m48209b(d);
            }
        }
    }

    /* renamed from: d */
    private boolean m48205d() {
        AbstractC6873x xVar = this.f21993n;
        if (xVar == null) {
            return true;
        }
        int d = xVar.mo47418d();
        return this.f22002w && (d == 1 || d == 4 || !this.f21993n.mo47416f());
    }

    /* renamed from: b */
    private void m48209b(boolean z) {
        if (this.f21994o) {
            this.f21990k.setShowTimeoutMs(z ? 0 : this.f22001v);
            this.f21990k.m48281a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public boolean m48203e() {
        AbstractC6873x xVar = this.f21993n;
        return xVar != null && xVar.mo47397y() && this.f21993n.mo47416f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m48206c(boolean z) {
        AbstractC6873x xVar = this.f21993n;
        if (xVar != null && !xVar.mo47435D().m49635a()) {
            if (z && !this.f21998s) {
                m48199g();
            }
            C6689g E = this.f21993n.mo47434E();
            for (int i = 0; i < E.f21839a; i++) {
                if (this.f21993n.mo47420c(i) == 2 && E.m48320a(i) != null) {
                    m48201f();
                    return;
                }
            }
            m48199g();
            if (this.f21995p) {
                for (int i2 = 0; i2 < E.f21839a; i2++) {
                    AbstractC6687f a = E.m48320a(i2);
                    if (a != null) {
                        for (int i3 = 0; i3 < a.mo48325g(); i3++) {
                            Metadata metadata = a.mo48337a(i3).f17197f;
                            if (metadata != null && m48221a(metadata)) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                if (m48224a(this.f21996q)) {
                    return;
                }
            }
            m48201f();
        } else if (!this.f21998s) {
            m48201f();
            m48199g();
        }
    }

    /* renamed from: a */
    private boolean m48221a(Metadata metadata) {
        for (int i = 0; i < metadata.m49943a(); i++) {
            Metadata.Entry a = metadata.m49942a(i);
            if (a instanceof ApicFrame) {
                byte[] bArr = ((ApicFrame) a).f19576e;
                return m48224a(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m48224a(Bitmap bitmap) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f21983d;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width / height);
                }
                this.f21986g.setImageBitmap(bitmap);
                this.f21986g.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    private void m48201f() {
        ImageView imageView = this.f21986g;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f21986g.setVisibility(4);
        }
    }

    /* renamed from: g */
    private void m48199g() {
        View view = this.f21984e;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m48197h() {
        AbstractC6873x xVar;
        if (this.f21988i != null) {
            int i = 0;
            boolean z = this.f21997r && (xVar = this.f21993n) != null && xVar.mo47418d() == 2 && this.f21993n.mo47416f();
            View view = this.f21988i;
            if (!z) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void m48195i() {
        TextView textView = this.f21989j;
        if (textView != null) {
            CharSequence charSequence = this.f22000u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f21989j.setVisibility(0);
                return;
            }
            ExoPlaybackException exoPlaybackException = null;
            AbstractC6873x xVar = this.f21993n;
            if (!(xVar == null || xVar.mo47418d() != 1 || this.f21999t == null)) {
                exoPlaybackException = this.f21993n.mo47417e();
            }
            if (exoPlaybackException != null) {
                this.f21989j.setText((CharSequence) this.f21999t.m47690a(exoPlaybackException).second);
                this.f21989j.setVisibility(0);
                return;
            }
            this.f21989j.setVisibility(8);
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    private static void m48225a(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C6709R.C6710drawable.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(C6709R.color.exo_edit_mode_background_color, null));
    }

    /* renamed from: b */
    private static void m48213b(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C6709R.C6710drawable.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(C6709R.color.exo_edit_mode_background_color));
    }

    /* renamed from: a */
    private static void m48220a(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m48212b(TextureView textureView, int i) {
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
    /* loaded from: classes4.dex */
    public final class View$OnLayoutChangeListenerC6708a extends AbstractC6873x.AbstractC6874a implements View.OnLayoutChangeListener, AbstractC6667j, AbstractC6862e {
        private View$OnLayoutChangeListenerC6708a() {
        }

        @Override // com.google.android.exoplayer2.text.AbstractC6667j
        /* renamed from: a */
        public void mo48189a(List<C6610b> list) {
            if (PlayerView.this.f21987h != null) {
                PlayerView.this.f21987h.mo48189a(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6862e
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            if (PlayerView.this.f21983d != null) {
                float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
                if (PlayerView.this.f21985f instanceof TextureView) {
                    if (i3 == 90 || i3 == 270) {
                        f2 = 1.0f / f2;
                    }
                    if (PlayerView.this.f22005z != 0) {
                        PlayerView.this.f21985f.removeOnLayoutChangeListener(this);
                    }
                    PlayerView.this.f22005z = i3;
                    if (PlayerView.this.f22005z != 0) {
                        PlayerView.this.f21985f.addOnLayoutChangeListener(this);
                    }
                    PlayerView.m48212b((TextureView) PlayerView.this.f21985f, PlayerView.this.f22005z);
                }
                PlayerView.this.f21983d.setAspectRatio(f2);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC6862e
        public void onRenderedFirstFrame() {
            if (PlayerView.this.f21984e != null) {
                PlayerView.this.f21984e.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar) {
            PlayerView.this.m48206c(false);
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPlayerStateChanged(boolean z, int i) {
            PlayerView.this.m48197h();
            PlayerView.this.m48195i();
            if (!PlayerView.this.m48203e() || !PlayerView.this.f22003x) {
                PlayerView.this.m48215a(false);
            } else {
                PlayerView.this.m48208c();
            }
        }

        @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6874a, com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
        public void onPositionDiscontinuity(int i) {
            if (PlayerView.this.m48203e() && PlayerView.this.f22003x) {
                PlayerView.this.m48208c();
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m48212b((TextureView) view, PlayerView.this.f22005z);
        }
    }
}
