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
import com.google.android.exoplayer2.p323ui.StyledPlayerControlView;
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

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView */
/* loaded from: classes.dex */
public class StyledPlayerView extends FrameLayout implements AbstractC2255c {

    /* renamed from: A */
    private boolean f16847A;

    /* renamed from: a */
    private final View$OnLayoutChangeListenerC4385a f16848a;

    /* renamed from: b */
    private final AspectRatioFrameLayout f16849b;

    /* renamed from: c */
    private final View f16850c;

    /* renamed from: d */
    private final View f16851d;

    /* renamed from: e */
    private final ImageView f16852e;

    /* renamed from: f */
    private final SubtitleView f16853f;

    /* renamed from: g */
    private final View f16854g;

    /* renamed from: h */
    private final TextView f16855h;

    /* renamed from: i */
    private final StyledPlayerControlView f16856i;

    /* renamed from: j */
    private final FrameLayout f16857j;

    /* renamed from: k */
    private final FrameLayout f16858k;

    /* renamed from: l */
    private AbstractC2183m1 f16859l;

    /* renamed from: m */
    private boolean f16860m;

    /* renamed from: n */
    private StyledPlayerControlView.AbstractC4384n f16861n;

    /* renamed from: o */
    private boolean f16862o;

    /* renamed from: p */
    private Drawable f16863p;

    /* renamed from: q */
    private int f16864q;

    /* renamed from: r */
    private boolean f16865r;

    /* renamed from: s */
    private boolean f16866s;

    /* renamed from: t */
    private AbstractC2455o<? super C2414p0> f16867t;

    /* renamed from: u */
    private CharSequence f16868u;

    /* renamed from: v */
    private int f16869v;

    /* renamed from: w */
    private boolean f16870w;

    /* renamed from: x */
    private boolean f16871x;

    /* renamed from: y */
    private boolean f16872y;

    /* renamed from: z */
    private int f16873z;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$a */
    /* loaded from: classes.dex */
    private final class View$OnLayoutChangeListenerC4385a implements AbstractC2183m1.AbstractC2184a, AbstractC2308l, AbstractC4612x, View.OnLayoutChangeListener, AbstractC4451g, StyledPlayerControlView.AbstractC4384n {

        /* renamed from: a */
        private final AbstractC2521y1.C2523b f16874a = new AbstractC2521y1.C2523b();

        /* renamed from: b */
        private Object f16875b;

        public View$OnLayoutChangeListenerC4385a() {
        }

        @Override // com.google.android.exoplayer2.p323ui.StyledPlayerControlView.AbstractC4384n
        /* renamed from: a */
        public void mo15537a(int i) {
            StyledPlayerView.this.m19236J();
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4612x
        /* renamed from: b */
        public void mo15473b() {
            if (StyledPlayerView.this.f16850c != null) {
                StyledPlayerView.this.f16850c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4612x
        /* renamed from: c */
        public /* synthetic */ void mo15474c(int i, int i2) {
            C4611w.m19989a(this, i, i2);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2308l
        public void onCues(List<C2296c> list) {
            if (StyledPlayerView.this.f16853f != null) {
                StyledPlayerView.this.f16853f.onCues(list);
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
            StyledPlayerView.m19258q((TextureView) view, StyledPlayerView.this.f16873z);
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
            StyledPlayerView.this.m19235I();
            StyledPlayerView.this.m19237K();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackParametersChanged(C2048j1 c2048j1) {
            C2176l1.m10380i(this, c2048j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onPlaybackStateChanged(int i) {
            StyledPlayerView.this.m19235I();
            StyledPlayerView.this.m19238L();
            StyledPlayerView.this.m19237K();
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
            if (!StyledPlayerView.this.m19264y() || !StyledPlayerView.this.f16871x) {
                return;
            }
            StyledPlayerView.this.mo15589w();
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
            return StyledPlayerView.this.m19234H();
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
            AbstractC2183m1 abstractC2183m1 = (AbstractC2183m1) C2427f.m11766e(StyledPlayerView.this.f16859l);
            AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
            if (!mo8238R.mo9122q()) {
                if (!abstractC2183m1.mo8236P().mo8464D()) {
                    this.f16875b = mo8238R.mo7338g(abstractC2183m1.mo8257q(), this.f16874a, true).f10799b;
                } else {
                    Object obj = this.f16875b;
                    if (obj != null) {
                        int mo7335b = mo8238R.mo7335b(obj);
                        if (mo7335b != -1) {
                            if (abstractC2183m1.mo8261y() == mo8238R.mo9117f(mo7335b, this.f16874a).f10800c) {
                                return;
                            }
                        }
                    }
                }
                StyledPlayerView.this.m19239M(false);
            }
            this.f16875b = null;
            StyledPlayerView.this.m19239M(false);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4612x
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (StyledPlayerView.this.f16851d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (StyledPlayerView.this.f16873z != 0) {
                    StyledPlayerView.this.f16851d.removeOnLayoutChangeListener(this);
                }
                StyledPlayerView.this.f16873z = i3;
                if (StyledPlayerView.this.f16873z != 0) {
                    StyledPlayerView.this.f16851d.addOnLayoutChangeListener(this);
                }
                StyledPlayerView.m19258q((TextureView) StyledPlayerView.this.f16851d, StyledPlayerView.this.f16873z);
            }
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            styledPlayerView.mo15538A(f2, styledPlayerView.f16849b, StyledPlayerView.this.f16851d);
        }
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }

    public StyledPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StyledPlayerView(Context context, AttributeSet attributeSet, int i) {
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
        View$OnLayoutChangeListenerC4385a view$OnLayoutChangeListenerC4385a = new View$OnLayoutChangeListenerC4385a();
        this.f16848a = view$OnLayoutChangeListenerC4385a;
        if (isInEditMode()) {
            this.f16849b = null;
            this.f16850c = null;
            this.f16851d = null;
            this.f16852e = null;
            this.f16853f = null;
            this.f16854g = null;
            this.f16855h = null;
            this.f16856i = null;
            this.f16857j = null;
            this.f16858k = null;
            ImageView imageView = new ImageView(context);
            if (C2458p0.f10466a >= 23) {
                m19261t(getResources(), imageView);
            } else {
                m19260s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C4414l0.f17006e;
        this.f16866s = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4422p0.f17102n0, 0, 0);
            try {
                int i9 = C4422p0.f17122x0;
                boolean hasValue = obtainStyledAttributes.hasValue(i9);
                int color = obtainStyledAttributes.getColor(i9, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C4422p0.f17114t0, i8);
                boolean z7 = obtainStyledAttributes.getBoolean(C4422p0.f17126z0, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C4422p0.f17106p0, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(C4422p0.f17048A0, true);
                int i10 = obtainStyledAttributes.getInt(C4422p0.f17124y0, 1);
                int i11 = obtainStyledAttributes.getInt(C4422p0.f17116u0, 0);
                int i12 = obtainStyledAttributes.getInt(C4422p0.f17120w0, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C4422p0.f17110r0, true);
                boolean z10 = obtainStyledAttributes.getBoolean(C4422p0.f17104o0, true);
                i2 = obtainStyledAttributes.getInteger(C4422p0.f17118v0, 0);
                this.f16865r = obtainStyledAttributes.getBoolean(C4422p0.f17112s0, this.f16865r);
                boolean z11 = obtainStyledAttributes.getBoolean(C4422p0.f17108q0, true);
                this.f16866s = obtainStyledAttributes.getBoolean(C4422p0.f17050B0, this.f16866s);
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
        this.f16849b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m19231D(aspectRatioFrameLayout, i3);
        }
        View findViewById = findViewById(C4410j0.f16964M);
        this.f16850c = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i5);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.f16851d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                sphericalGLSurfaceView = new TextureView(context);
            } else if (i4 != 3) {
                sphericalGLSurfaceView = i4 != 4 ? new SurfaceView(context) : new VideoDecoderGLSurfaceView(context);
            } else {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = new SphericalGLSurfaceView(context);
                sphericalGLSurfaceView2.setSingleTapListener(view$OnLayoutChangeListenerC4385a);
                sphericalGLSurfaceView2.setUseSensorRotation(this.f16866s);
                sphericalGLSurfaceView = sphericalGLSurfaceView2;
            }
            this.f16851d = sphericalGLSurfaceView;
            this.f16851d.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(this.f16851d, 0);
        }
        this.f16857j = (FrameLayout) findViewById(C4410j0.f16971a);
        this.f16858k = (FrameLayout) findViewById(C4410j0.f16996z);
        ImageView imageView2 = (ImageView) findViewById(C4410j0.f16972b);
        this.f16852e = imageView2;
        this.f16862o = z5 && imageView2 != null;
        if (i6 != 0) {
            this.f16863p = C0453b.m2468d(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4410j0.f16967P);
        this.f16853f = subtitleView;
        if (subtitleView != null) {
            subtitleView.mo15592d();
            subtitleView.mo15593e();
        }
        View findViewById2 = findViewById(C4410j0.f16975e);
        this.f16854g = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f16864q = i2;
        TextView textView = (TextView) findViewById(C4410j0.f16983m);
        this.f16855h = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i13 = C4410j0.f16979i;
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(i13);
        View findViewById3 = findViewById(C4410j0.f16980j);
        if (styledPlayerControlView != null) {
            this.f16856i = styledPlayerControlView;
        } else if (findViewById3 != null) {
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.f16856i = styledPlayerControlView2;
            styledPlayerControlView2.setId(i13);
            styledPlayerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(styledPlayerControlView2, indexOfChild);
        } else {
            this.f16856i = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.f16856i;
        this.f16869v = styledPlayerControlView3 != null ? i7 : 0;
        this.f16872y = z3;
        this.f16870w = z;
        this.f16871x = z2;
        this.f16860m = z6 && styledPlayerControlView3 != null;
        if (styledPlayerControlView3 != null) {
            styledPlayerControlView3.mo15481X();
            this.f16856i.mo15478N(view$OnLayoutChangeListenerC4385a);
        }
        m19236J();
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: B */
    private boolean m19229B(C2092a c2092a) {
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
                z = m19230C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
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
    private boolean m19230C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                mo15538A(intrinsicWidth / intrinsicHeight, this.f16849b, this.f16852e);
                this.f16852e.setImageDrawable(drawable);
                this.f16852e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private static void m19231D(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* renamed from: E */
    private boolean m19232E() {
        AbstractC2183m1 abstractC2183m1 = this.f16859l;
        if (abstractC2183m1 == null) {
            return true;
        }
        int mo8232G = abstractC2183m1.mo8232G();
        return this.f16870w && !this.f16859l.mo8238R().mo9122q() && (mo8232G == 1 || mo8232G == 4 || !((AbstractC2183m1) C2427f.m11766e(this.f16859l)).mo8253j());
    }

    /* renamed from: G */
    private void m19233G(boolean z) {
        if (!m19241O()) {
            return;
        }
        this.f16856i.setShowTimeoutMs(z ? 0 : this.f16869v);
        this.f16856i.mo15496q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public boolean m19234H() {
        if (m19241O() && this.f16859l != null) {
            if (!this.f16856i.mo15482a0()) {
                m19265z(true);
                return true;
            } else if (this.f16872y) {
                this.f16856i.mo15480W();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m19235I() {
        int i;
        if (this.f16854g != null) {
            AbstractC2183m1 abstractC2183m1 = this.f16859l;
            boolean z = true;
            int i2 = 0;
            if (abstractC2183m1 == null || abstractC2183m1.mo8232G() != 2 || ((i = this.f16864q) != 2 && (i != 1 || !this.f16859l.mo8253j()))) {
                z = false;
            }
            View view = this.f16854g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m19236J() {
        StyledPlayerControlView styledPlayerControlView = this.f16856i;
        String str = null;
        if (styledPlayerControlView != null && this.f16860m) {
            if (!styledPlayerControlView.mo15482a0()) {
                setContentDescription(getResources().getString(C4418n0.f17029l));
                return;
            } else if (this.f16872y) {
                str = getResources().getString(C4418n0.f17022e);
            }
        }
        setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m19237K() {
        if (!m19264y() || !this.f16871x) {
            m19265z(false);
        } else {
            mo15589w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m19238L() {
        AbstractC2455o<? super C2414p0> abstractC2455o;
        TextView textView = this.f16855h;
        if (textView != null) {
            CharSequence charSequence = this.f16868u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f16855h.setVisibility(0);
                return;
            }
            AbstractC2183m1 abstractC2183m1 = this.f16859l;
            C2414p0 mo8227A = abstractC2183m1 != null ? abstractC2183m1.mo8227A() : null;
            if (mo8227A == null || (abstractC2455o = this.f16867t) == null) {
                this.f16855h.setVisibility(8);
                return;
            }
            this.f16855h.setText((CharSequence) abstractC2455o.mo8969a(mo8227A).second);
            this.f16855h.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m19239M(boolean z) {
        AbstractC2183m1 abstractC2183m1 = this.f16859l;
        if (abstractC2183m1 == null || abstractC2183m1.mo8236P().mo8464D()) {
            if (this.f16865r) {
                return;
            }
            m19262v();
            m19259r();
            return;
        }
        if (z && !this.f16865r) {
            m19259r();
        }
        C2406l mo8242W = abstractC2183m1.mo8242W();
        for (int i = 0; i < mo8242W.f10355a; i++) {
            if (abstractC2183m1.mo8243X(i) == 2 && mo8242W.mo8815a(i) != null) {
                m19262v();
                return;
            }
        }
        m19259r();
        if (m19240N()) {
            for (C2092a c2092a : abstractC2183m1.mo8256o()) {
                if (m19229B(c2092a)) {
                    return;
                }
            }
            if (m19230C(this.f16863p)) {
                return;
            }
        }
        m19262v();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    /* renamed from: N */
    private boolean m19240N() {
        if (this.f16862o) {
            C2427f.m11769h(this.f16852e);
            return true;
        }
        return false;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: O */
    private boolean m19241O() {
        if (this.f16860m) {
            C2427f.m11769h(this.f16856i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m19258q(TextureView textureView, int i) {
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
    private void m19259r() {
        View view = this.f16850c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: s */
    private static void m19260s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4406h0.f16935f));
        imageView.setBackgroundColor(resources.getColor(C4402f0.f16923a));
    }

    /* renamed from: t */
    private static void m19261t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4406h0.f16935f, null));
        imageView.setBackgroundColor(resources.getColor(C4402f0.f16923a, null));
    }

    /* renamed from: v */
    private void m19262v() {
        ImageView imageView = this.f16852e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f16852e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    private boolean m19263x(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m19264y() {
        AbstractC2183m1 abstractC2183m1 = this.f16859l;
        return abstractC2183m1 != null && abstractC2183m1.mo8248f() && this.f16859l.mo8253j();
    }

    /* renamed from: z */
    private void m19265z(boolean z) {
        if ((!m19264y() || !this.f16871x) && m19241O()) {
            boolean z2 = this.f16856i.mo15482a0() && this.f16856i.getShowTimeoutMs() <= 0;
            boolean m19232E = m19232E();
            if (!z && !z2 && !m19232E) {
                return;
            }
            m19233G(m19232E);
        }
    }

    /* renamed from: A */
    protected void mo15538A(float f, AspectRatioFrameLayout aspectRatioFrameLayout, View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalGLSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: F */
    public void mo15539F() {
        m19233G(m19232E());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC2183m1 abstractC2183m1 = this.f16859l;
        if (abstractC2183m1 == null || !abstractC2183m1.mo8248f()) {
            boolean m19263x = m19263x(keyEvent.getKeyCode());
            if ((m19263x && m19241O() && !this.f16856i.mo15482a0()) || mo15588u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                m19265z(true);
                return true;
            } else if (!m19263x || !m19241O()) {
                return false;
            } else {
                m19265z(true);
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public List<C2256d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f16858k;
        if (frameLayout != null) {
            arrayList.add(new C2256d(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f16856i;
        if (styledPlayerControlView != null) {
            arrayList.add(new C2256d(styledPlayerControlView, 0));
        }
        return AbstractC2716q.m13327m(arrayList);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ View[] getAdOverlayViews() {
        return C2254b.m10849a(this);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C2427f.m11770i(this.f16857j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f16870w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f16872y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f16869v;
    }

    public Drawable getDefaultArtwork() {
        return this.f16863p;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f16858k;
    }

    public AbstractC2183m1 getPlayer() {
        return this.f16859l;
    }

    public int getResizeMode() {
        C2427f.m11769h(this.f16849b);
        return this.f16849b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f16853f;
    }

    public boolean getUseArtwork() {
        return this.f16862o;
    }

    public boolean getUseController() {
        return this.f16860m;
    }

    public View getVideoSurfaceView() {
        return this.f16851d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m19241O() || this.f16859l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16847A = true;
            return true;
        } else if (action != 1 || !this.f16847A) {
            return false;
        } else {
            this.f16847A = false;
            return performClick();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m19241O() || this.f16859l == null) {
            return false;
        }
        m19265z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m19234H();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC4364b abstractC4364b) {
        C2427f.m11769h(this.f16849b);
        this.f16849b.setAspectRatioListener(abstractC4364b);
    }

    public void setControlDispatcher(AbstractC2047j0 abstractC2047j0) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setControlDispatcher(abstractC2047j0);
    }

    public void setControllerAutoShow(boolean z) {
        this.f16870w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f16871x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16872y = z;
        m19236J();
    }

    /* renamed from: setControllerOnFullScreenModeChangedListener */
    public void m32981x1a397c6d(StyledPlayerControlView.AbstractC4374d abstractC4374d) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.m32982xe241d129(abstractC4374d);
    }

    public void setControllerShowTimeoutMs(int i) {
        C2427f.m11769h(this.f16856i);
        this.f16869v = i;
        if (this.f16856i.mo15482a0()) {
            mo15539F();
        }
    }

    /* renamed from: setControllerVisibilityListener */
    public void m32980x64319424(StyledPlayerControlView.AbstractC4384n abstractC4384n) {
        C2427f.m11769h(this.f16856i);
        StyledPlayerControlView.AbstractC4384n abstractC4384n2 = this.f16861n;
        if (abstractC4384n2 == abstractC4384n) {
            return;
        }
        if (abstractC4384n2 != null) {
            this.f16856i.mo15492l0(abstractC4384n2);
        }
        this.f16861n = abstractC4384n;
        if (abstractC4384n == null) {
            return;
        }
        this.f16856i.mo15478N(abstractC4384n);
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C2427f.m11767f(this.f16855h != null);
        this.f16868u = charSequence;
        m19238L();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f16863p != drawable) {
            this.f16863p = drawable;
            m19239M(false);
        }
    }

    public void setErrorMessageProvider(AbstractC2455o<? super C2414p0> abstractC2455o) {
        if (this.f16867t != abstractC2455o) {
            this.f16867t = abstractC2455o;
            m19238L();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f16865r != z) {
            this.f16865r = z;
            m19239M(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2091k1 abstractC2091k1) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setPlaybackPreparer(abstractC2091k1);
    }

    public void setPlayer(AbstractC2183m1 abstractC2183m1) {
        C2427f.m11767f(Looper.myLooper() == Looper.getMainLooper());
        C2427f.m11762a(abstractC2183m1 == null || abstractC2183m1.mo8239S() == Looper.getMainLooper());
        AbstractC2183m1 abstractC2183m12 = this.f16859l;
        if (abstractC2183m12 == abstractC2183m1) {
            return;
        }
        if (abstractC2183m12 != null) {
            abstractC2183m12.mo8260x(this.f16848a);
            AbstractC2183m1.AbstractC2187d mo8229C = abstractC2183m12.mo8229C();
            if (mo8229C != null) {
                mo8229C.mo8269Y(this.f16848a);
                View view = this.f16851d;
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
                mo8244Z.mo8265w(this.f16848a);
            }
        }
        SubtitleView subtitleView = this.f16853f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f16859l = abstractC2183m1;
        if (m19241O()) {
            this.f16856i.setPlayer(abstractC2183m1);
        }
        m19235I();
        m19238L();
        m19239M(true);
        if (abstractC2183m1 == null) {
            mo15589w();
            return;
        }
        AbstractC2183m1.AbstractC2187d mo8229C2 = abstractC2183m1.mo8229C();
        if (mo8229C2 != null) {
            View view2 = this.f16851d;
            if (view2 instanceof TextureView) {
                mo8229C2.mo8268V((TextureView) view2);
            } else if (view2 instanceof SphericalGLSurfaceView) {
                ((SphericalGLSurfaceView) view2).setVideoComponent(mo8229C2);
            } else if (view2 instanceof SurfaceView) {
                mo8229C2.mo8276v((SurfaceView) view2);
            }
            mo8229C2.mo8277z(this.f16848a);
        }
        AbstractC2183m1.AbstractC2186c mo8244Z2 = abstractC2183m1.mo8244Z();
        if (mo8244Z2 != null) {
            mo8244Z2.mo8264N(this.f16848a);
            SubtitleView subtitleView2 = this.f16853f;
            if (subtitleView2 != null) {
                subtitleView2.setCues(mo8244Z2.mo8263H());
            }
        }
        abstractC2183m1.mo8258t(this.f16848a);
        m19265z(false);
    }

    public void setRepeatToggleModes(int i) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C2427f.m11769h(this.f16849b);
        this.f16849b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.f16864q != i) {
            this.f16864q = i;
            m19235I();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        C2427f.m11769h(this.f16856i);
        this.f16856i.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f16850c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C2427f.m11767f(!z || this.f16852e != null);
        if (this.f16862o != z) {
            this.f16862o = z;
            m19239M(false);
        }
    }

    public void setUseController(boolean z) {
        StyledPlayerControlView styledPlayerControlView;
        AbstractC2183m1 abstractC2183m1;
        C2427f.m11767f(!z || this.f16856i != null);
        if (this.f16860m == z) {
            return;
        }
        this.f16860m = z;
        if (!m19241O()) {
            StyledPlayerControlView styledPlayerControlView2 = this.f16856i;
            if (styledPlayerControlView2 != null) {
                styledPlayerControlView2.mo15480W();
                styledPlayerControlView = this.f16856i;
                abstractC2183m1 = null;
            }
            m19236J();
        }
        styledPlayerControlView = this.f16856i;
        abstractC2183m1 = this.f16859l;
        styledPlayerControlView.setPlayer(abstractC2183m1);
        m19236J();
    }

    public void setUseSensorRotation(boolean z) {
        if (this.f16866s != z) {
            this.f16866s = z;
            View view = this.f16851d;
            if (!(view instanceof SphericalGLSurfaceView)) {
                return;
            }
            ((SphericalGLSurfaceView) view).setUseSensorRotation(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f16851d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: u */
    public boolean mo15588u(KeyEvent keyEvent) {
        return m19241O() && this.f16856i.mo15479P(keyEvent);
    }

    /* renamed from: w */
    public void mo15589w() {
        StyledPlayerControlView styledPlayerControlView = this.f16856i;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.mo15480W();
        }
    }
}
