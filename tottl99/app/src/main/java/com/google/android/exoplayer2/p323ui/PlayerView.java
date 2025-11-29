package com.google.android.exoplayer2.p323ui;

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
import androidx.core.content.C0453b;
import com.google.android.exoplayer2.p323ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p323ui.PlayerControlView;
import com.google.android.exoplayer2.p323ui.spherical.AbstractC4451g;
import com.google.android.exoplayer2.p323ui.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.video.AbstractC4612x;
import com.google.android.exoplayer2.video.C4611w;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2047j0;
import p063c.p118i.p119a.p120a.AbstractC2091k1;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2176l1;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2120b;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.p152u0.AbstractC2255c;
import p063c.p118i.p119a.p120a.p151m2.p152u0.C2254b;
import p063c.p118i.p119a.p120a.p151m2.p152u0.C2256d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2308l;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2455o;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout implements AbstractC2255c {

    /* renamed from: A */
    private boolean f16709A;

    /* renamed from: a */
    private final View$OnLayoutChangeListenerC4370a f16710a;

    /* renamed from: b */
    private final AspectRatioFrameLayout f16711b;

    /* renamed from: c */
    private final View f16712c;

    /* renamed from: d */
    private final View f16713d;

    /* renamed from: e */
    private final ImageView f16714e;

    /* renamed from: f */
    private final SubtitleView f16715f;

    /* renamed from: g */
    private final View f16716g;

    /* renamed from: h */
    private final TextView f16717h;

    /* renamed from: i */
    private final PlayerControlView f16718i;

    /* renamed from: j */
    private final FrameLayout f16719j;

    /* renamed from: k */
    private final FrameLayout f16720k;

    /* renamed from: l */
    private AbstractC2183m1 f16721l;

    /* renamed from: m */
    private boolean f16722m;

    /* renamed from: n */
    private PlayerControlView.AbstractC4369d f16723n;

    /* renamed from: o */
    private boolean f16724o;

    /* renamed from: p */
    private Drawable f16725p;

    /* renamed from: q */
    private int f16726q;

    /* renamed from: r */
    private boolean f16727r;

    /* renamed from: s */
    private boolean f16728s;

    /* renamed from: t */
    private AbstractC2455o<? super C2414p0> f16729t;

    /* renamed from: u */
    private CharSequence f16730u;

    /* renamed from: v */
    private int f16731v;

    /* renamed from: w */
    private boolean f16732w;

    /* renamed from: x */
    private boolean f16733x;

    /* renamed from: y */
    private boolean f16734y;

    /* renamed from: z */
    private int f16735z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$a */
    /* loaded from: classes.dex */
    private final class View$OnLayoutChangeListenerC4370a implements AbstractC2183m1.AbstractC2184a, AbstractC2308l, AbstractC4612x, View.OnLayoutChangeListener, AbstractC4451g, PlayerControlView.AbstractC4369d {

        /* renamed from: a */
        private final AbstractC2521y1.C2523b f16736a = new AbstractC2521y1.C2523b();

        /* renamed from: b */
        private Object f16737b;

        public View$OnLayoutChangeListenerC4370a() {
        }

        @Override // com.google.android.exoplayer2.p323ui.PlayerControlView.AbstractC4369d
        /* renamed from: a */
        public void mo15421a(int i) {
            PlayerView.this.m19068J();
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4612x
        /* renamed from: b */
        public void mo15473b() {
            if (PlayerView.this.f16712c != null) {
                PlayerView.this.f16712c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4612x
        /* renamed from: c */
        public /* synthetic */ void mo15474c(int i, int i2) {
            C4611w.m19989a(this, i, i2);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2308l
        public void onCues(List<C2296c> list) {
            if (PlayerView.this.f16715f != null) {
                PlayerView.this.f16715f.onCues(list);
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
            C2176l1.m10372a(this, abstractC2183m1, c2185b);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo32896x285eed75(boolean z) {
            C2176l1.m10373b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo32895x87d9a236(boolean z) {
            C2176l1.m10374c(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2176l1.m10375d(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2176l1.m10376e(this, z);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m19090q((TextureView) view, PlayerView.this.f16735z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2176l1.m10377f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onMediaItemTransition(C1585a1 c1585a1, int i) {
            C2176l1.m10378g(this, c1585a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView.this.m19067I();
            PlayerView.this.m19069K();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackParametersChanged(C2048j1 c2048j1) {
            C2176l1.m10380i(this, c2048j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onPlaybackStateChanged(int i) {
            PlayerView.this.m19067I();
            PlayerView.this.m19070L();
            PlayerView.this.m19069K();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo32894x54c8497(int i) {
            C2176l1.m10382k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerError(C2414p0 c2414p0) {
            C2176l1.m10383l(this, c2414p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2176l1.m10384m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onPositionDiscontinuity(int i) {
            if (!PlayerView.this.m19096y() || !PlayerView.this.f16733x) {
                return;
            }
            PlayerView.this.mo15472w();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2176l1.m10386o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onSeekProcessed() {
            C2176l1.m10387p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2176l1.m10388q(this, z);
        }

        @Override // com.google.android.exoplayer2.p323ui.spherical.AbstractC4451g
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return PlayerView.this.m19066H();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2176l1.m10389r(this, list);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i) {
            C2176l1.m10390s(this, abstractC2521y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
            C2176l1.m10391t(this, abstractC2521y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onTracksChanged(C2247s0 c2247s0, C2406l c2406l) {
            AbstractC2183m1 abstractC2183m1 = (AbstractC2183m1) C2427f.m11766e(PlayerView.this.f16721l);
            AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
            if (!mo8238R.mo9122q()) {
                if (!abstractC2183m1.mo8236P().mo8464D()) {
                    this.f16737b = mo8238R.mo7338g(abstractC2183m1.mo8257q(), this.f16736a, true).f10799b;
                } else {
                    Object obj = this.f16737b;
                    if (obj != null) {
                        int mo7335b = mo8238R.mo7335b(obj);
                        if (mo7335b != -1) {
                            if (abstractC2183m1.mo8261y() == mo8238R.mo9117f(mo7335b, this.f16736a).f10800c) {
                                return;
                            }
                        }
                    }
                }
                PlayerView.this.m19071M(false);
            }
            this.f16737b = null;
            PlayerView.this.m19071M(false);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4612x
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (PlayerView.this.f16713d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (PlayerView.this.f16735z != 0) {
                    PlayerView.this.f16713d.removeOnLayoutChangeListener(this);
                }
                PlayerView.this.f16735z = i3;
                if (PlayerView.this.f16735z != 0) {
                    PlayerView.this.f16713d.addOnLayoutChangeListener(this);
                }
                PlayerView.m19090q((TextureView) PlayerView.this.f16713d, PlayerView.this.f16735z);
            }
            PlayerView playerView = PlayerView.this;
            playerView.mo15422A(f2, playerView.f16711b, PlayerView.this.f16713d);
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        SphericalGLSurfaceView sphericalGLSurfaceView;
        View$OnLayoutChangeListenerC4370a view$OnLayoutChangeListenerC4370a = new View$OnLayoutChangeListenerC4370a();
        this.f16710a = view$OnLayoutChangeListenerC4370a;
        if (isInEditMode()) {
            this.f16711b = null;
            this.f16712c = null;
            this.f16713d = null;
            this.f16714e = null;
            this.f16715f = null;
            this.f16716g = null;
            this.f16717h = null;
            this.f16718i = null;
            this.f16719j = null;
            this.f16720k = null;
            ImageView imageView = new ImageView(context);
            if (C2458p0.f10466a >= 23) {
                m19093t(getResources(), imageView);
            } else {
                m19092s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C4414l0.f17004c;
        this.f16728s = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4422p0.f17057I, 0, 0);
            try {
                int i9 = C4422p0.f17067S;
                boolean hasValue = obtainStyledAttributes.hasValue(i9);
                int color = obtainStyledAttributes.getColor(i9, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C4422p0.f17063O, i8);
                boolean z7 = obtainStyledAttributes.getBoolean(C4422p0.f17069U, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C4422p0.f17059K, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(C4422p0.f17070V, true);
                int i10 = obtainStyledAttributes.getInt(C4422p0.f17068T, 1);
                int i11 = obtainStyledAttributes.getInt(C4422p0.f17064P, 0);
                int i12 = obtainStyledAttributes.getInt(C4422p0.f17066R, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C4422p0.f17061M, true);
                boolean z10 = obtainStyledAttributes.getBoolean(C4422p0.f17058J, true);
                i2 = obtainStyledAttributes.getInteger(C4422p0.f17065Q, 0);
                this.f16727r = obtainStyledAttributes.getBoolean(C4422p0.f17062N, this.f16727r);
                boolean z11 = obtainStyledAttributes.getBoolean(C4422p0.f17060L, true);
                this.f16728s = obtainStyledAttributes.getBoolean(C4422p0.f17071W, this.f16728s);
                obtainStyledAttributes.recycle();
                i4 = i10;
                i8 = resourceId;
                z = z10;
                i7 = i12;
                z6 = z8;
                z2 = z11;
                i6 = resourceId2;
                z5 = z7;
                z4 = hasValue;
                i5 = color;
                z3 = z9;
                i3 = i11;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z = true;
            z2 = true;
            i2 = 0;
            i3 = 0;
            i4 = 1;
            z3 = true;
            i5 = 0;
            z4 = false;
            z5 = true;
            i6 = 0;
            i7 = 5000;
            z6 = true;
        }
        LayoutInflater.from(context).inflate(i8, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C4410j0.f16978h);
        this.f16711b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m19063D(aspectRatioFrameLayout, i3);
        }
        View findViewById = findViewById(C4410j0.f16964M);
        this.f16712c = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i5);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.f16713d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                sphericalGLSurfaceView = new TextureView(context);
            } else if (i4 != 3) {
                sphericalGLSurfaceView = i4 != 4 ? new SurfaceView(context) : new VideoDecoderGLSurfaceView(context);
            } else {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = new SphericalGLSurfaceView(context);
                sphericalGLSurfaceView2.setSingleTapListener(view$OnLayoutChangeListenerC4370a);
                sphericalGLSurfaceView2.setUseSensorRotation(this.f16728s);
                sphericalGLSurfaceView = sphericalGLSurfaceView2;
            }
            this.f16713d = sphericalGLSurfaceView;
            this.f16713d.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(this.f16713d, 0);
        }
        this.f16719j = (FrameLayout) findViewById(C4410j0.f16971a);
        this.f16720k = (FrameLayout) findViewById(C4410j0.f16996z);
        ImageView imageView2 = (ImageView) findViewById(C4410j0.f16972b);
        this.f16714e = imageView2;
        this.f16724o = z5 && imageView2 != null;
        if (i6 != 0) {
            this.f16725p = C0453b.m2468d(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4410j0.f16967P);
        this.f16715f = subtitleView;
        if (subtitleView != null) {
            subtitleView.mo15592d();
            subtitleView.mo15593e();
        }
        View findViewById2 = findViewById(C4410j0.f16975e);
        this.f16716g = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f16726q = i2;
        TextView textView = (TextView) findViewById(C4410j0.f16983m);
        this.f16717h = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i13 = C4410j0.f16979i;
        PlayerControlView playerControlView = (PlayerControlView) findViewById(i13);
        View findViewById3 = findViewById(C4410j0.f16980j);
        if (playerControlView != null) {
            this.f16718i = playerControlView;
        } else if (findViewById3 != null) {
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f16718i = playerControlView2;
            playerControlView2.setId(i13);
            playerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(playerControlView2, indexOfChild);
        } else {
            this.f16718i = null;
        }
        PlayerControlView playerControlView3 = this.f16718i;
        this.f16731v = playerControlView3 != null ? i7 : 0;
        this.f16734y = z3;
        this.f16732w = z;
        this.f16733x = z2;
        this.f16722m = z6 && playerControlView3 != null;
        mo15472w();
        m19068J();
        PlayerControlView playerControlView4 = this.f16718i;
        if (playerControlView4 == null) {
            return;
        }
        playerControlView4.mo15415y(view$OnLayoutChangeListenerC4370a);
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: B */
    private boolean m19061B(C2092a c2092a) {
        byte[] bArr;
        int i;
        int i2 = -1;
        boolean z = false;
        for (int i3 = 0; i3 < c2092a.mo7970E(); i3++) {
            C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i3);
            if (mo7969D instanceof C2120b) {
                C2120b c2120b = (C2120b) mo7969D;
                bArr = c2120b.f9254e;
                i = c2120b.f9253d;
            } else if (mo7969D instanceof C2110a) {
                C2110a c2110a = (C2110a) mo7969D;
                bArr = c2110a.f9235h;
                i = c2110a.f9228a;
            } else {
                continue;
            }
            if (i2 == -1 || i == 3) {
                z = m19062C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                if (i == 3) {
                    break;
                }
                i2 = i;
            }
        }
        return z;
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: C */
    private boolean m19062C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                mo15422A(intrinsicWidth / intrinsicHeight, this.f16711b, this.f16714e);
                this.f16714e.setImageDrawable(drawable);
                this.f16714e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private static void m19063D(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* renamed from: E */
    private boolean m19064E() {
        AbstractC2183m1 abstractC2183m1 = this.f16721l;
        if (abstractC2183m1 == null) {
            return true;
        }
        int mo8232G = abstractC2183m1.mo8232G();
        return this.f16732w && (mo8232G == 1 || mo8232G == 4 || !this.f16721l.mo8253j());
    }

    /* renamed from: G */
    private void m19065G(boolean z) {
        if (!m19073O()) {
            return;
        }
        this.f16718i.setShowTimeoutMs(z ? 0 : this.f16731v);
        this.f16718i.mo15388P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public boolean m19066H() {
        if (!m19073O() || this.f16721l == null) {
            return false;
        }
        if (!this.f16718i.mo15386I()) {
            m19097z(true);
        } else if (this.f16734y) {
            this.f16718i.mo15385F();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m19067I() {
        int i;
        if (this.f16716g != null) {
            AbstractC2183m1 abstractC2183m1 = this.f16721l;
            boolean z = true;
            int i2 = 0;
            if (abstractC2183m1 == null || abstractC2183m1.mo8232G() != 2 || ((i = this.f16726q) != 2 && (i != 1 || !this.f16721l.mo8253j()))) {
                z = false;
            }
            View view = this.f16716g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m19068J() {
        PlayerControlView playerControlView = this.f16718i;
        String str = null;
        if (playerControlView != null && this.f16722m) {
            if (playerControlView.getVisibility() != 0) {
                setContentDescription(getResources().getString(C4418n0.f17029l));
                return;
            } else if (this.f16734y) {
                str = getResources().getString(C4418n0.f17022e);
            }
        }
        setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m19069K() {
        if (!m19096y() || !this.f16733x) {
            m19097z(false);
        } else {
            mo15472w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m19070L() {
        AbstractC2455o<? super C2414p0> abstractC2455o;
        TextView textView = this.f16717h;
        if (textView != null) {
            CharSequence charSequence = this.f16730u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f16717h.setVisibility(0);
                return;
            }
            AbstractC2183m1 abstractC2183m1 = this.f16721l;
            C2414p0 mo8227A = abstractC2183m1 != null ? abstractC2183m1.mo8227A() : null;
            if (mo8227A == null || (abstractC2455o = this.f16729t) == null) {
                this.f16717h.setVisibility(8);
                return;
            }
            this.f16717h.setText((CharSequence) abstractC2455o.mo8969a(mo8227A).second);
            this.f16717h.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m19071M(boolean z) {
        AbstractC2183m1 abstractC2183m1 = this.f16721l;
        if (abstractC2183m1 == null || abstractC2183m1.mo8236P().mo8464D()) {
            if (this.f16727r) {
                return;
            }
            m19094v();
            m19091r();
            return;
        }
        if (z && !this.f16727r) {
            m19091r();
        }
        C2406l mo8242W = abstractC2183m1.mo8242W();
        for (int i = 0; i < mo8242W.f10355a; i++) {
            if (abstractC2183m1.mo8243X(i) == 2 && mo8242W.mo8815a(i) != null) {
                m19094v();
                return;
            }
        }
        m19091r();
        if (m19072N()) {
            for (C2092a c2092a : abstractC2183m1.mo8256o()) {
                if (m19061B(c2092a)) {
                    return;
                }
            }
            if (m19062C(this.f16725p)) {
                return;
            }
        }
        m19094v();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    /* renamed from: N */
    private boolean m19072N() {
        if (this.f16724o) {
            C2427f.m11769h(this.f16714e);
            return true;
        }
        return false;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: O */
    private boolean m19073O() {
        if (this.f16722m) {
            C2427f.m11769h(this.f16718i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m19090q(TextureView textureView, int i) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i != 0) {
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

    /* renamed from: r */
    private void m19091r() {
        View view = this.f16712c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: s */
    private static void m19092s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4406h0.f16935f));
        imageView.setBackgroundColor(resources.getColor(C4402f0.f16923a));
    }

    /* renamed from: t */
    private static void m19093t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4406h0.f16935f, null));
        imageView.setBackgroundColor(resources.getColor(C4402f0.f16923a, null));
    }

    /* renamed from: v */
    private void m19094v() {
        ImageView imageView = this.f16714e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f16714e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    private boolean m19095x(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m19096y() {
        AbstractC2183m1 abstractC2183m1 = this.f16721l;
        return abstractC2183m1 != null && abstractC2183m1.mo8248f() && this.f16721l.mo8253j();
    }

    /* renamed from: z */
    private void m19097z(boolean z) {
        if ((!m19096y() || !this.f16733x) && m19073O()) {
            boolean z2 = this.f16718i.mo15386I() && this.f16718i.getShowTimeoutMs() <= 0;
            boolean m19064E = m19064E();
            if (!z && !z2 && !m19064E) {
                return;
            }
            m19065G(m19064E);
        }
    }

    /* renamed from: A */
    protected void mo15422A(float f, AspectRatioFrameLayout aspectRatioFrameLayout, View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalGLSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: F */
    public void mo15423F() {
        m19065G(m19064E());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC2183m1 abstractC2183m1 = this.f16721l;
        if (abstractC2183m1 == null || !abstractC2183m1.mo8248f()) {
            boolean m19095x = m19095x(keyEvent.getKeyCode());
            if ((m19095x && m19073O() && !this.f16718i.mo15386I()) || mo15471u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                m19097z(true);
                return true;
            } else if (!m19095x || !m19073O()) {
                return false;
            } else {
                m19097z(true);
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public List<C2256d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f16720k;
        if (frameLayout != null) {
            arrayList.add(new C2256d(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f16718i;
        if (playerControlView != null) {
            arrayList.add(new C2256d(playerControlView, 0));
        }
        return AbstractC2716q.m13327m(arrayList);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ View[] getAdOverlayViews() {
        return C2254b.m10849a(this);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C2427f.m11770i(this.f16719j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f16732w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f16734y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f16731v;
    }

    public Drawable getDefaultArtwork() {
        return this.f16725p;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f16720k;
    }

    public AbstractC2183m1 getPlayer() {
        return this.f16721l;
    }

    public int getResizeMode() {
        C2427f.m11769h(this.f16711b);
        return this.f16711b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f16715f;
    }

    public boolean getUseArtwork() {
        return this.f16724o;
    }

    public boolean getUseController() {
        return this.f16722m;
    }

    public View getVideoSurfaceView() {
        return this.f16713d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m19073O() || this.f16721l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16709A = true;
            return true;
        } else if (action != 1 || !this.f16709A) {
            return false;
        } else {
            this.f16709A = false;
            performClick();
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m19073O() || this.f16721l == null) {
            return false;
        }
        m19097z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m19066H();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC4364b abstractC4364b) {
        C2427f.m11769h(this.f16711b);
        this.f16711b.setAspectRatioListener(abstractC4364b);
    }

    public void setControlDispatcher(AbstractC2047j0 abstractC2047j0) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setControlDispatcher(abstractC2047j0);
    }

    public void setControllerAutoShow(boolean z) {
        this.f16732w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f16733x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16734y = z;
        m19068J();
    }

    public void setControllerShowTimeoutMs(int i) {
        C2427f.m11769h(this.f16718i);
        this.f16731v = i;
        if (this.f16718i.mo15386I()) {
            mo15423F();
        }
    }

    /* renamed from: setControllerVisibilityListener */
    public void m32983x64319424(PlayerControlView.AbstractC4369d abstractC4369d) {
        C2427f.m11769h(this.f16718i);
        PlayerControlView.AbstractC4369d abstractC4369d2 = this.f16723n;
        if (abstractC4369d2 == abstractC4369d) {
            return;
        }
        if (abstractC4369d2 != null) {
            this.f16718i.mo15387K(abstractC4369d2);
        }
        this.f16723n = abstractC4369d;
        if (abstractC4369d == null) {
            return;
        }
        this.f16718i.mo15415y(abstractC4369d);
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C2427f.m11767f(this.f16717h != null);
        this.f16730u = charSequence;
        m19070L();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f16725p != drawable) {
            this.f16725p = drawable;
            m19071M(false);
        }
    }

    public void setErrorMessageProvider(AbstractC2455o<? super C2414p0> abstractC2455o) {
        if (this.f16729t != abstractC2455o) {
            this.f16729t = abstractC2455o;
            m19070L();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f16727r != z) {
            this.f16727r = z;
            m19071M(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2091k1 abstractC2091k1) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setPlaybackPreparer(abstractC2091k1);
    }

    public void setPlayer(AbstractC2183m1 abstractC2183m1) {
        C2427f.m11767f(Looper.myLooper() == Looper.getMainLooper());
        C2427f.m11762a(abstractC2183m1 == null || abstractC2183m1.mo8239S() == Looper.getMainLooper());
        AbstractC2183m1 abstractC2183m12 = this.f16721l;
        if (abstractC2183m12 == abstractC2183m1) {
            return;
        }
        if (abstractC2183m12 != null) {
            abstractC2183m12.mo8260x(this.f16710a);
            AbstractC2183m1.AbstractC2187d mo8229C = abstractC2183m12.mo8229C();
            if (mo8229C != null) {
                mo8229C.mo8269Y(this.f16710a);
                View view = this.f16713d;
                if (view instanceof TextureView) {
                    mo8229C.mo8275s((TextureView) view);
                } else if (view instanceof SphericalGLSurfaceView) {
                    ((SphericalGLSurfaceView) view).setVideoComponent(null);
                } else if (view instanceof SurfaceView) {
                    mo8229C.mo8267M((SurfaceView) view);
                }
            }
            AbstractC2183m1.AbstractC2186c mo8244Z = abstractC2183m12.mo8244Z();
            if (mo8244Z != null) {
                mo8244Z.mo8265w(this.f16710a);
            }
        }
        SubtitleView subtitleView = this.f16715f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f16721l = abstractC2183m1;
        if (m19073O()) {
            this.f16718i.setPlayer(abstractC2183m1);
        }
        m19067I();
        m19070L();
        m19071M(true);
        if (abstractC2183m1 == null) {
            mo15472w();
            return;
        }
        AbstractC2183m1.AbstractC2187d mo8229C2 = abstractC2183m1.mo8229C();
        if (mo8229C2 != null) {
            View view2 = this.f16713d;
            if (view2 instanceof TextureView) {
                mo8229C2.mo8268V((TextureView) view2);
            } else if (view2 instanceof SphericalGLSurfaceView) {
                ((SphericalGLSurfaceView) view2).setVideoComponent(mo8229C2);
            } else if (view2 instanceof SurfaceView) {
                mo8229C2.mo8276v((SurfaceView) view2);
            }
            mo8229C2.mo8277z(this.f16710a);
        }
        AbstractC2183m1.AbstractC2186c mo8244Z2 = abstractC2183m1.mo8244Z();
        if (mo8244Z2 != null) {
            mo8244Z2.mo8264N(this.f16710a);
            SubtitleView subtitleView2 = this.f16715f;
            if (subtitleView2 != null) {
                subtitleView2.setCues(mo8244Z2.mo8263H());
            }
        }
        abstractC2183m1.mo8258t(this.f16710a);
        m19097z(false);
    }

    public void setRepeatToggleModes(int i) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C2427f.m11769h(this.f16711b);
        this.f16711b.setResizeMode(i);
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setRewindIncrementMs(i);
    }

    public void setShowBuffering(int i) {
        if (this.f16726q != i) {
            this.f16726q = i;
            m19067I();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C2427f.m11769h(this.f16718i);
        this.f16718i.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f16712c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C2427f.m11767f(!z || this.f16714e != null);
        if (this.f16724o != z) {
            this.f16724o = z;
            m19071M(false);
        }
    }

    public void setUseController(boolean z) {
        PlayerControlView playerControlView;
        AbstractC2183m1 abstractC2183m1;
        C2427f.m11767f(!z || this.f16718i != null);
        if (this.f16722m == z) {
            return;
        }
        this.f16722m = z;
        if (!m19073O()) {
            PlayerControlView playerControlView2 = this.f16718i;
            if (playerControlView2 != null) {
                playerControlView2.mo15385F();
                playerControlView = this.f16718i;
                abstractC2183m1 = null;
            }
            m19068J();
        }
        playerControlView = this.f16718i;
        abstractC2183m1 = this.f16721l;
        playerControlView.setPlayer(abstractC2183m1);
        m19068J();
    }

    public void setUseSensorRotation(boolean z) {
        if (this.f16728s != z) {
            this.f16728s = z;
            View view = this.f16713d;
            if (!(view instanceof SphericalGLSurfaceView)) {
                return;
            }
            ((SphericalGLSurfaceView) view).setUseSensorRotation(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f16713d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: u */
    public boolean mo15471u(KeyEvent keyEvent) {
        return m19073O() && this.f16718i.mo15384A(keyEvent);
    }

    /* renamed from: w */
    public void mo15472w() {
        PlayerControlView playerControlView = this.f16718i;
        if (playerControlView != null) {
            playerControlView.mo15385F();
        }
    }
}
