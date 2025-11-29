package com.google.android.exoplayer2.p322ui;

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
import androidx.core.content.C0464b;
import com.google.android.exoplayer2.p322ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p322ui.PlayerControlView;
import com.google.android.exoplayer2.p322ui.spherical.AbstractC4473g;
import com.google.android.exoplayer2.p322ui.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.video.AbstractC4634x;
import com.google.android.exoplayer2.video.C4633w;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2065j0;
import p063c.p118i.p119a.p120a.AbstractC2109k1;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2194l1;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2128a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2138b;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.p152u0.AbstractC2273c;
import p063c.p118i.p119a.p120a.p151m2.p152u0.C2272b;
import p063c.p118i.p119a.p120a.p151m2.p152u0.C2274d;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2326l;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2473o;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout implements AbstractC2273c {

    /* renamed from: A */
    private boolean f16722A;

    /* renamed from: a */
    private final View$OnLayoutChangeListenerC4392a f16723a;

    /* renamed from: b */
    private final AspectRatioFrameLayout f16724b;

    /* renamed from: c */
    private final View f16725c;

    /* renamed from: d */
    private final View f16726d;

    /* renamed from: e */
    private final ImageView f16727e;

    /* renamed from: f */
    private final SubtitleView f16728f;

    /* renamed from: g */
    private final View f16729g;

    /* renamed from: h */
    private final TextView f16730h;

    /* renamed from: i */
    private final PlayerControlView f16731i;

    /* renamed from: j */
    private final FrameLayout f16732j;

    /* renamed from: k */
    private final FrameLayout f16733k;

    /* renamed from: l */
    private AbstractC2201m1 f16734l;

    /* renamed from: m */
    private boolean f16735m;

    /* renamed from: n */
    private PlayerControlView.AbstractC4391d f16736n;

    /* renamed from: o */
    private boolean f16737o;

    /* renamed from: p */
    private Drawable f16738p;

    /* renamed from: q */
    private int f16739q;

    /* renamed from: r */
    private boolean f16740r;

    /* renamed from: s */
    private boolean f16741s;

    /* renamed from: t */
    private AbstractC2473o<? super C2432p0> f16742t;

    /* renamed from: u */
    private CharSequence f16743u;

    /* renamed from: v */
    private int f16744v;

    /* renamed from: w */
    private boolean f16745w;

    /* renamed from: x */
    private boolean f16746x;

    /* renamed from: y */
    private boolean f16747y;

    /* renamed from: z */
    private int f16748z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$a */
    /* loaded from: classes.dex */
    private final class View$OnLayoutChangeListenerC4392a implements AbstractC2201m1.AbstractC2202a, AbstractC2326l, AbstractC4634x, View.OnLayoutChangeListener, AbstractC4473g, PlayerControlView.AbstractC4391d {

        /* renamed from: a */
        private final AbstractC2539y1.C2541b f16749a = new AbstractC2539y1.C2541b();

        /* renamed from: b */
        private Object f16750b;

        public View$OnLayoutChangeListenerC4392a() {
        }

        @Override // com.google.android.exoplayer2.p322ui.PlayerControlView.AbstractC4391d
        /* renamed from: a */
        public void mo11552a(int i) {
            PlayerView.this.m11585J();
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4634x
        /* renamed from: b */
        public void mo10792b() {
            if (PlayerView.this.f16725c != null) {
                PlayerView.this.f16725c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4634x
        /* renamed from: c */
        public /* synthetic */ void mo10791c(int i, int i2) {
            C4633w.m10793a(this, i, i2);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2326l
        public void onCues(List<C2314c> list) {
            if (PlayerView.this.f16728f != null) {
                PlayerView.this.f16728f.onCues(list);
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
            C2194l1.m18510a(this, abstractC2201m1, c2203b);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2194l1.m18509b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo11x87d9a236(boolean z) {
            C2194l1.m18508c(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2194l1.m18507d(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2194l1.m18506e(this, z);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m11563q((TextureView) view, PlayerView.this.f16748z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2194l1.m18505f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onMediaItemTransition(C1603a1 c1603a1, int i) {
            C2194l1.m18504g(this, c1603a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView.this.m11586I();
            PlayerView.this.m11584K();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackParametersChanged(C2066j1 c2066j1) {
            C2194l1.m18502i(this, c2066j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onPlaybackStateChanged(int i) {
            PlayerView.this.m11586I();
            PlayerView.this.m11583L();
            PlayerView.this.m11584K();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2194l1.m18500k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerError(C2432p0 c2432p0) {
            C2194l1.m18499l(this, c2432p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2194l1.m18498m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onPositionDiscontinuity(int i) {
            if (!PlayerView.this.m11554y() || !PlayerView.this.f16746x) {
                return;
            }
            PlayerView.this.m11556w();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2194l1.m18496o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onSeekProcessed() {
            C2194l1.m18495p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2194l1.m18494q(this, z);
        }

        @Override // com.google.android.exoplayer2.p322ui.spherical.AbstractC4473g
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return PlayerView.this.m11587H();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2194l1.m18493r(this, list);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i) {
            C2194l1.m18492s(this, abstractC2539y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
            C2194l1.m18491t(this, abstractC2539y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onTracksChanged(C2265s0 c2265s0, C2424l c2424l) {
            AbstractC2201m1 abstractC2201m1 = (AbstractC2201m1) C2445f.m17560e(PlayerView.this.f16734l);
            AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
            if (!mo16945R.m16822q()) {
                if (!abstractC2201m1.mo16949P().m18259D()) {
                    this.f16750b = mo16945R.mo12225g(abstractC2201m1.mo16897q(), this.f16749a, true).f10805b;
                } else {
                    Object obj = this.f16750b;
                    if (obj != null) {
                        int mo12226b = mo16945R.mo12226b(obj);
                        if (mo12226b != -1) {
                            if (abstractC2201m1.mo16882y() == mo16945R.m16828f(mo12226b, this.f16749a).f10806c) {
                                return;
                            }
                        }
                    }
                }
                PlayerView.this.m11582M(false);
            }
            this.f16750b = null;
            PlayerView.this.m11582M(false);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4634x
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (PlayerView.this.f16726d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (PlayerView.this.f16748z != 0) {
                    PlayerView.this.f16726d.removeOnLayoutChangeListener(this);
                }
                PlayerView.this.f16748z = i3;
                if (PlayerView.this.f16748z != 0) {
                    PlayerView.this.f16726d.addOnLayoutChangeListener(this);
                }
                PlayerView.m11563q((TextureView) PlayerView.this.f16726d, PlayerView.this.f16748z);
            }
            PlayerView playerView = PlayerView.this;
            playerView.m11594A(f2, playerView.f16724b, PlayerView.this.f16726d);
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
        View$OnLayoutChangeListenerC4392a view$OnLayoutChangeListenerC4392a = new View$OnLayoutChangeListenerC4392a();
        this.f16723a = view$OnLayoutChangeListenerC4392a;
        if (isInEditMode()) {
            this.f16724b = null;
            this.f16725c = null;
            this.f16726d = null;
            this.f16727e = null;
            this.f16728f = null;
            this.f16729g = null;
            this.f16730h = null;
            this.f16731i = null;
            this.f16732j = null;
            this.f16733k = null;
            ImageView imageView = new ImageView(context);
            if (C2476p0.f10472a >= 23) {
                m11559t(getResources(), imageView);
            } else {
                m11561s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C4436l0.f17017c;
        this.f16741s = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4444p0.f17070I, 0, 0);
            try {
                int i9 = C4444p0.f17080S;
                boolean hasValue = obtainStyledAttributes.hasValue(i9);
                int color = obtainStyledAttributes.getColor(i9, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C4444p0.f17076O, i8);
                boolean z7 = obtainStyledAttributes.getBoolean(C4444p0.f17082U, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C4444p0.f17072K, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(C4444p0.f17083V, true);
                int i10 = obtainStyledAttributes.getInt(C4444p0.f17081T, 1);
                int i11 = obtainStyledAttributes.getInt(C4444p0.f17077P, 0);
                int i12 = obtainStyledAttributes.getInt(C4444p0.f17079R, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C4444p0.f17074M, true);
                boolean z10 = obtainStyledAttributes.getBoolean(C4444p0.f17071J, true);
                i2 = obtainStyledAttributes.getInteger(C4444p0.f17078Q, 0);
                this.f16740r = obtainStyledAttributes.getBoolean(C4444p0.f17075N, this.f16740r);
                boolean z11 = obtainStyledAttributes.getBoolean(C4444p0.f17073L, true);
                this.f16741s = obtainStyledAttributes.getBoolean(C4444p0.f17084W, this.f16741s);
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
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C4432j0.f16991h);
        this.f16724b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m11591D(aspectRatioFrameLayout, i3);
        }
        View findViewById = findViewById(C4432j0.f16977M);
        this.f16725c = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i5);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.f16726d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                sphericalGLSurfaceView = new TextureView(context);
            } else if (i4 != 3) {
                sphericalGLSurfaceView = i4 != 4 ? new SurfaceView(context) : new VideoDecoderGLSurfaceView(context);
            } else {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = new SphericalGLSurfaceView(context);
                sphericalGLSurfaceView2.setSingleTapListener(view$OnLayoutChangeListenerC4392a);
                sphericalGLSurfaceView2.setUseSensorRotation(this.f16741s);
                sphericalGLSurfaceView = sphericalGLSurfaceView2;
            }
            this.f16726d = sphericalGLSurfaceView;
            this.f16726d.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(this.f16726d, 0);
        }
        this.f16732j = (FrameLayout) findViewById(C4432j0.f16984a);
        this.f16733k = (FrameLayout) findViewById(C4432j0.f17009z);
        ImageView imageView2 = (ImageView) findViewById(C4432j0.f16985b);
        this.f16727e = imageView2;
        this.f16737o = z5 && imageView2 != null;
        if (i6 != 0) {
            this.f16738p = C0464b.m24645d(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4432j0.f16980P);
        this.f16728f = subtitleView;
        if (subtitleView != null) {
            subtitleView.m11390d();
            subtitleView.m11389e();
        }
        View findViewById2 = findViewById(C4432j0.f16988e);
        this.f16729g = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f16739q = i2;
        TextView textView = (TextView) findViewById(C4432j0.f16996m);
        this.f16730h = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i13 = C4432j0.f16992i;
        PlayerControlView playerControlView = (PlayerControlView) findViewById(i13);
        View findViewById3 = findViewById(C4432j0.f16993j);
        if (playerControlView != null) {
            this.f16731i = playerControlView;
        } else if (findViewById3 != null) {
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f16731i = playerControlView2;
            playerControlView2.setId(i13);
            playerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(playerControlView2, indexOfChild);
        } else {
            this.f16731i = null;
        }
        PlayerControlView playerControlView3 = this.f16731i;
        this.f16744v = playerControlView3 != null ? i7 : 0;
        this.f16747y = z3;
        this.f16745w = z;
        this.f16746x = z2;
        this.f16735m = z6 && playerControlView3 != null;
        m11556w();
        m11585J();
        PlayerControlView playerControlView4 = this.f16731i;
        if (playerControlView4 == null) {
            return;
        }
        playerControlView4.m11597y(view$OnLayoutChangeListenerC4392a);
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: B */
    private boolean m11593B(C2110a c2110a) {
        byte[] bArr;
        int i;
        int i2 = -1;
        boolean z = false;
        for (int i3 = 0; i3 < c2110a.m18638E(); i3++) {
            C2110a.AbstractC2112b m18639D = c2110a.m18639D(i3);
            if (m18639D instanceof C2138b) {
                C2138b c2138b = (C2138b) m18639D;
                bArr = c2138b.f9260e;
                i = c2138b.f9259d;
            } else if (m18639D instanceof C2128a) {
                C2128a c2128a = (C2128a) m18639D;
                bArr = c2128a.f9241h;
                i = c2128a.f9234a;
            } else {
                continue;
            }
            if (i2 == -1 || i == 3) {
                z = m11592C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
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
    private boolean m11592C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m11594A(intrinsicWidth / intrinsicHeight, this.f16724b, this.f16727e);
                this.f16727e.setImageDrawable(drawable);
                this.f16727e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private static void m11591D(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* renamed from: E */
    private boolean m11590E() {
        AbstractC2201m1 abstractC2201m1 = this.f16734l;
        if (abstractC2201m1 == null) {
            return true;
        }
        int mo16966G = abstractC2201m1.mo16966G();
        return this.f16745w && (mo16966G == 1 || mo16966G == 4 || !this.f16734l.mo16911j());
    }

    /* renamed from: G */
    private void m11588G(boolean z) {
        if (!m11580O()) {
            return;
        }
        this.f16731i.setShowTimeoutMs(z ? 0 : this.f16744v);
        this.f16731i.m11630P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public boolean m11587H() {
        if (!m11580O() || this.f16734l == null) {
            return false;
        }
        if (!this.f16731i.m11637I()) {
            m11553z(true);
        } else if (this.f16747y) {
            this.f16731i.m11640F();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m11586I() {
        int i;
        if (this.f16729g != null) {
            AbstractC2201m1 abstractC2201m1 = this.f16734l;
            boolean z = true;
            int i2 = 0;
            if (abstractC2201m1 == null || abstractC2201m1.mo16966G() != 2 || ((i = this.f16739q) != 2 && (i != 1 || !this.f16734l.mo16911j()))) {
                z = false;
            }
            View view = this.f16729g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m11585J() {
        PlayerControlView playerControlView = this.f16731i;
        String str = null;
        if (playerControlView != null && this.f16735m) {
            if (playerControlView.getVisibility() != 0) {
                setContentDescription(getResources().getString(C4440n0.f17042l));
                return;
            } else if (this.f16747y) {
                str = getResources().getString(C4440n0.f17035e);
            }
        }
        setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m11584K() {
        if (!m11554y() || !this.f16746x) {
            m11553z(false);
        } else {
            m11556w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m11583L() {
        AbstractC2473o<? super C2432p0> abstractC2473o;
        TextView textView = this.f16730h;
        if (textView != null) {
            CharSequence charSequence = this.f16743u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f16730h.setVisibility(0);
                return;
            }
            AbstractC2201m1 abstractC2201m1 = this.f16734l;
            C2432p0 mo16977A = abstractC2201m1 != null ? abstractC2201m1.mo16977A() : null;
            if (mo16977A == null || (abstractC2473o = this.f16742t) == null) {
                this.f16730h.setVisibility(8);
                return;
            }
            this.f16730h.setText((CharSequence) abstractC2473o.m17463a(mo16977A).second);
            this.f16730h.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m11582M(boolean z) {
        AbstractC2201m1 abstractC2201m1 = this.f16734l;
        if (abstractC2201m1 == null || abstractC2201m1.mo16949P().m18259D()) {
            if (this.f16740r) {
                return;
            }
            m11557v();
            m11562r();
            return;
        }
        if (z && !this.f16740r) {
            m11562r();
        }
        C2424l mo16935W = abstractC2201m1.mo16935W();
        for (int i = 0; i < mo16935W.f10361a; i++) {
            if (abstractC2201m1.mo16933X(i) == 2 && mo16935W.m17664a(i) != null) {
                m11557v();
                return;
            }
        }
        m11562r();
        if (m11581N()) {
            for (C2110a c2110a : abstractC2201m1.mo16901o()) {
                if (m11593B(c2110a)) {
                    return;
                }
            }
            if (m11592C(this.f16738p)) {
                return;
            }
        }
        m11557v();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    /* renamed from: N */
    private boolean m11581N() {
        if (this.f16737o) {
            C2445f.m17557h(this.f16727e);
            return true;
        }
        return false;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: O */
    private boolean m11580O() {
        if (this.f16735m) {
            C2445f.m17557h(this.f16731i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m11563q(TextureView textureView, int i) {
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
    private void m11562r() {
        View view = this.f16725c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: s */
    private static void m11561s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4428h0.f16948f));
        imageView.setBackgroundColor(resources.getColor(C4424f0.f16936a));
    }

    /* renamed from: t */
    private static void m11559t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4428h0.f16948f, null));
        imageView.setBackgroundColor(resources.getColor(C4424f0.f16936a, null));
    }

    /* renamed from: v */
    private void m11557v() {
        ImageView imageView = this.f16727e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f16727e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    private boolean m11555x(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m11554y() {
        AbstractC2201m1 abstractC2201m1 = this.f16734l;
        return abstractC2201m1 != null && abstractC2201m1.mo16919f() && this.f16734l.mo16911j();
    }

    /* renamed from: z */
    private void m11553z(boolean z) {
        if ((!m11554y() || !this.f16746x) && m11580O()) {
            boolean z2 = this.f16731i.m11637I() && this.f16731i.getShowTimeoutMs() <= 0;
            boolean m11590E = m11590E();
            if (!z && !z2 && !m11590E) {
                return;
            }
            m11588G(m11590E);
        }
    }

    /* renamed from: A */
    protected void m11594A(float f, AspectRatioFrameLayout aspectRatioFrameLayout, View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalGLSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: F */
    public void m11589F() {
        m11588G(m11590E());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC2201m1 abstractC2201m1 = this.f16734l;
        if (abstractC2201m1 == null || !abstractC2201m1.mo16919f()) {
            boolean m11555x = m11555x(keyEvent.getKeyCode());
            if ((m11555x && m11580O() && !this.f16731i.m11637I()) || m11558u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                m11553z(true);
                return true;
            } else if (!m11555x || !m11580O()) {
                return false;
            } else {
                m11553z(true);
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public List<C2274d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f16733k;
        if (frameLayout != null) {
            arrayList.add(new C2274d(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f16731i;
        if (playerControlView != null) {
            arrayList.add(new C2274d(playerControlView, 0));
        }
        return AbstractC2734q.m16202m(arrayList);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ View[] getAdOverlayViews() {
        return C2272b.m18249a(this);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C2445f.m17556i(this.f16732j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f16745w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f16747y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f16744v;
    }

    public Drawable getDefaultArtwork() {
        return this.f16738p;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f16733k;
    }

    public AbstractC2201m1 getPlayer() {
        return this.f16734l;
    }

    public int getResizeMode() {
        C2445f.m17557h(this.f16724b);
        return this.f16724b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f16728f;
    }

    public boolean getUseArtwork() {
        return this.f16737o;
    }

    public boolean getUseController() {
        return this.f16735m;
    }

    public View getVideoSurfaceView() {
        return this.f16726d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m11580O() || this.f16734l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16722A = true;
            return true;
        } else if (action != 1 || !this.f16722A) {
            return false;
        } else {
            this.f16722A = false;
            performClick();
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m11580O() || this.f16734l == null) {
            return false;
        }
        m11553z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m11587H();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC4386b abstractC4386b) {
        C2445f.m17557h(this.f16724b);
        this.f16724b.setAspectRatioListener(abstractC4386b);
    }

    public void setControlDispatcher(AbstractC2065j0 abstractC2065j0) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setControlDispatcher(abstractC2065j0);
    }

    public void setControllerAutoShow(boolean z) {
        this.f16745w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f16746x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16747y = z;
        m11585J();
    }

    public void setControllerShowTimeoutMs(int i) {
        C2445f.m17557h(this.f16731i);
        this.f16744v = i;
        if (this.f16731i.m11637I()) {
            m11589F();
        }
    }

    /* renamed from: setControllerVisibilityListener */
    public void m11560x64319424(PlayerControlView.AbstractC4391d abstractC4391d) {
        C2445f.m17557h(this.f16731i);
        PlayerControlView.AbstractC4391d abstractC4391d2 = this.f16736n;
        if (abstractC4391d2 == abstractC4391d) {
            return;
        }
        if (abstractC4391d2 != null) {
            this.f16731i.m11635K(abstractC4391d2);
        }
        this.f16736n = abstractC4391d;
        if (abstractC4391d == null) {
            return;
        }
        this.f16731i.m11597y(abstractC4391d);
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C2445f.m17559f(this.f16730h != null);
        this.f16743u = charSequence;
        m11583L();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f16738p != drawable) {
            this.f16738p = drawable;
            m11582M(false);
        }
    }

    public void setErrorMessageProvider(AbstractC2473o<? super C2432p0> abstractC2473o) {
        if (this.f16742t != abstractC2473o) {
            this.f16742t = abstractC2473o;
            m11583L();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f16740r != z) {
            this.f16740r = z;
            m11582M(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2109k1 abstractC2109k1) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setPlaybackPreparer(abstractC2109k1);
    }

    public void setPlayer(AbstractC2201m1 abstractC2201m1) {
        C2445f.m17559f(Looper.myLooper() == Looper.getMainLooper());
        C2445f.m17564a(abstractC2201m1 == null || abstractC2201m1.mo16943S() == Looper.getMainLooper());
        AbstractC2201m1 abstractC2201m12 = this.f16734l;
        if (abstractC2201m12 == abstractC2201m1) {
            return;
        }
        if (abstractC2201m12 != null) {
            abstractC2201m12.mo16884x(this.f16723a);
            AbstractC2201m1.AbstractC2205d mo16973C = abstractC2201m12.mo16973C();
            if (mo16973C != null) {
                mo16973C.mo16931Y(this.f16723a);
                View view = this.f16726d;
                if (view instanceof TextureView) {
                    mo16973C.mo16894s((TextureView) view);
                } else if (view instanceof SphericalGLSurfaceView) {
                    ((SphericalGLSurfaceView) view).setVideoComponent(null);
                } else if (view instanceof SurfaceView) {
                    mo16973C.mo16955M((SurfaceView) view);
                }
            }
            AbstractC2201m1.AbstractC2204c mo16929Z = abstractC2201m12.mo16929Z();
            if (mo16929Z != null) {
                mo16929Z.mo16886w(this.f16723a);
            }
        }
        SubtitleView subtitleView = this.f16728f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f16734l = abstractC2201m1;
        if (m11580O()) {
            this.f16731i.setPlayer(abstractC2201m1);
        }
        m11586I();
        m11583L();
        m11582M(true);
        if (abstractC2201m1 == null) {
            m11556w();
            return;
        }
        AbstractC2201m1.AbstractC2205d mo16973C2 = abstractC2201m1.mo16973C();
        if (mo16973C2 != null) {
            View view2 = this.f16726d;
            if (view2 instanceof TextureView) {
                mo16973C2.mo16937V((TextureView) view2);
            } else if (view2 instanceof SphericalGLSurfaceView) {
                ((SphericalGLSurfaceView) view2).setVideoComponent(mo16973C2);
            } else if (view2 instanceof SurfaceView) {
                mo16973C2.mo16888v((SurfaceView) view2);
            }
            mo16973C2.mo16880z(this.f16723a);
        }
        AbstractC2201m1.AbstractC2204c mo16929Z2 = abstractC2201m1.mo16929Z();
        if (mo16929Z2 != null) {
            mo16929Z2.mo16953N(this.f16723a);
            SubtitleView subtitleView2 = this.f16728f;
            if (subtitleView2 != null) {
                subtitleView2.setCues(mo16929Z2.mo16964H());
            }
        }
        abstractC2201m1.mo16892t(this.f16723a);
        m11553z(false);
    }

    public void setRepeatToggleModes(int i) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C2445f.m17557h(this.f16724b);
        this.f16724b.setResizeMode(i);
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setRewindIncrementMs(i);
    }

    public void setShowBuffering(int i) {
        if (this.f16739q != i) {
            this.f16739q = i;
            m11586I();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C2445f.m17557h(this.f16731i);
        this.f16731i.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f16725c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C2445f.m17559f(!z || this.f16727e != null);
        if (this.f16737o != z) {
            this.f16737o = z;
            m11582M(false);
        }
    }

    public void setUseController(boolean z) {
        PlayerControlView playerControlView;
        AbstractC2201m1 abstractC2201m1;
        C2445f.m17559f(!z || this.f16731i != null);
        if (this.f16735m == z) {
            return;
        }
        this.f16735m = z;
        if (!m11580O()) {
            PlayerControlView playerControlView2 = this.f16731i;
            if (playerControlView2 != null) {
                playerControlView2.m11640F();
                playerControlView = this.f16731i;
                abstractC2201m1 = null;
            }
            m11585J();
        }
        playerControlView = this.f16731i;
        abstractC2201m1 = this.f16734l;
        playerControlView.setPlayer(abstractC2201m1);
        m11585J();
    }

    public void setUseSensorRotation(boolean z) {
        if (this.f16741s != z) {
            this.f16741s = z;
            View view = this.f16726d;
            if (!(view instanceof SphericalGLSurfaceView)) {
                return;
            }
            ((SphericalGLSurfaceView) view).setUseSensorRotation(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f16726d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: u */
    public boolean m11558u(KeyEvent keyEvent) {
        return m11580O() && this.f16731i.m11645A(keyEvent);
    }

    /* renamed from: w */
    public void m11556w() {
        PlayerControlView playerControlView = this.f16731i;
        if (playerControlView != null) {
            playerControlView.m11640F();
        }
    }
}
