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
import com.google.android.exoplayer2.p322ui.StyledPlayerControlView;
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

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView */
/* loaded from: classes.dex */
public class StyledPlayerView extends FrameLayout implements AbstractC2273c {

    /* renamed from: A */
    private boolean f16860A;

    /* renamed from: a */
    private final View$OnLayoutChangeListenerC4407a f16861a;

    /* renamed from: b */
    private final AspectRatioFrameLayout f16862b;

    /* renamed from: c */
    private final View f16863c;

    /* renamed from: d */
    private final View f16864d;

    /* renamed from: e */
    private final ImageView f16865e;

    /* renamed from: f */
    private final SubtitleView f16866f;

    /* renamed from: g */
    private final View f16867g;

    /* renamed from: h */
    private final TextView f16868h;

    /* renamed from: i */
    private final StyledPlayerControlView f16869i;

    /* renamed from: j */
    private final FrameLayout f16870j;

    /* renamed from: k */
    private final FrameLayout f16871k;

    /* renamed from: l */
    private AbstractC2201m1 f16872l;

    /* renamed from: m */
    private boolean f16873m;

    /* renamed from: n */
    private StyledPlayerControlView.AbstractC4406n f16874n;

    /* renamed from: o */
    private boolean f16875o;

    /* renamed from: p */
    private Drawable f16876p;

    /* renamed from: q */
    private int f16877q;

    /* renamed from: r */
    private boolean f16878r;

    /* renamed from: s */
    private boolean f16879s;

    /* renamed from: t */
    private AbstractC2473o<? super C2432p0> f16880t;

    /* renamed from: u */
    private CharSequence f16881u;

    /* renamed from: v */
    private int f16882v;

    /* renamed from: w */
    private boolean f16883w;

    /* renamed from: x */
    private boolean f16884x;

    /* renamed from: y */
    private boolean f16885y;

    /* renamed from: z */
    private int f16886z;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$a */
    /* loaded from: classes.dex */
    private final class View$OnLayoutChangeListenerC4407a implements AbstractC2201m1.AbstractC2202a, AbstractC2326l, AbstractC4634x, View.OnLayoutChangeListener, AbstractC4473g, StyledPlayerControlView.AbstractC4406n {

        /* renamed from: a */
        private final AbstractC2539y1.C2541b f16887a = new AbstractC2539y1.C2541b();

        /* renamed from: b */
        private Object f16888b;

        public View$OnLayoutChangeListenerC4407a() {
        }

        @Override // com.google.android.exoplayer2.p322ui.StyledPlayerControlView.AbstractC4406n
        /* renamed from: a */
        public void mo11394a(int i) {
            StyledPlayerView.this.m11428J();
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4634x
        /* renamed from: b */
        public void mo10792b() {
            if (StyledPlayerView.this.f16863c != null) {
                StyledPlayerView.this.f16863c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4634x
        /* renamed from: c */
        public /* synthetic */ void mo10791c(int i, int i2) {
            C4633w.m10793a(this, i, i2);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2326l
        public void onCues(List<C2314c> list) {
            if (StyledPlayerView.this.f16866f != null) {
                StyledPlayerView.this.f16866f.onCues(list);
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
            StyledPlayerView.m11406q((TextureView) view, StyledPlayerView.this.f16886z);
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
            StyledPlayerView.this.m11429I();
            StyledPlayerView.this.m11427K();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackParametersChanged(C2066j1 c2066j1) {
            C2194l1.m18502i(this, c2066j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onPlaybackStateChanged(int i) {
            StyledPlayerView.this.m11429I();
            StyledPlayerView.this.m11426L();
            StyledPlayerView.this.m11427K();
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
            if (!StyledPlayerView.this.m11396y() || !StyledPlayerView.this.f16884x) {
                return;
            }
            StyledPlayerView.this.m11398w();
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
            return StyledPlayerView.this.m11430H();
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
            AbstractC2201m1 abstractC2201m1 = (AbstractC2201m1) C2445f.m17560e(StyledPlayerView.this.f16872l);
            AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
            if (!mo16945R.m16822q()) {
                if (!abstractC2201m1.mo16949P().m18259D()) {
                    this.f16888b = mo16945R.mo12225g(abstractC2201m1.mo16897q(), this.f16887a, true).f10805b;
                } else {
                    Object obj = this.f16888b;
                    if (obj != null) {
                        int mo12226b = mo16945R.mo12226b(obj);
                        if (mo12226b != -1) {
                            if (abstractC2201m1.mo16882y() == mo16945R.m16828f(mo12226b, this.f16887a).f10806c) {
                                return;
                            }
                        }
                    }
                }
                StyledPlayerView.this.m11425M(false);
            }
            this.f16888b = null;
            StyledPlayerView.this.m11425M(false);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4634x
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (StyledPlayerView.this.f16864d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (StyledPlayerView.this.f16886z != 0) {
                    StyledPlayerView.this.f16864d.removeOnLayoutChangeListener(this);
                }
                StyledPlayerView.this.f16886z = i3;
                if (StyledPlayerView.this.f16886z != 0) {
                    StyledPlayerView.this.f16864d.addOnLayoutChangeListener(this);
                }
                StyledPlayerView.m11406q((TextureView) StyledPlayerView.this.f16864d, StyledPlayerView.this.f16886z);
            }
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            styledPlayerView.m11437A(f2, styledPlayerView.f16862b, StyledPlayerView.this.f16864d);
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
        View$OnLayoutChangeListenerC4407a view$OnLayoutChangeListenerC4407a = new View$OnLayoutChangeListenerC4407a();
        this.f16861a = view$OnLayoutChangeListenerC4407a;
        if (isInEditMode()) {
            this.f16862b = null;
            this.f16863c = null;
            this.f16864d = null;
            this.f16865e = null;
            this.f16866f = null;
            this.f16867g = null;
            this.f16868h = null;
            this.f16869i = null;
            this.f16870j = null;
            this.f16871k = null;
            ImageView imageView = new ImageView(context);
            if (C2476p0.f10472a >= 23) {
                m11401t(getResources(), imageView);
            } else {
                m11404s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C4436l0.f17019e;
        this.f16879s = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4444p0.f17115n0, 0, 0);
            try {
                int i9 = C4444p0.f17135x0;
                boolean hasValue = obtainStyledAttributes.hasValue(i9);
                int color = obtainStyledAttributes.getColor(i9, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C4444p0.f17127t0, i8);
                boolean z7 = obtainStyledAttributes.getBoolean(C4444p0.f17139z0, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C4444p0.f17119p0, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(C4444p0.f17061A0, true);
                int i10 = obtainStyledAttributes.getInt(C4444p0.f17137y0, 1);
                int i11 = obtainStyledAttributes.getInt(C4444p0.f17129u0, 0);
                int i12 = obtainStyledAttributes.getInt(C4444p0.f17133w0, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C4444p0.f17123r0, true);
                boolean z10 = obtainStyledAttributes.getBoolean(C4444p0.f17117o0, true);
                i2 = obtainStyledAttributes.getInteger(C4444p0.f17131v0, 0);
                this.f16878r = obtainStyledAttributes.getBoolean(C4444p0.f17125s0, this.f16878r);
                boolean z11 = obtainStyledAttributes.getBoolean(C4444p0.f17121q0, true);
                this.f16879s = obtainStyledAttributes.getBoolean(C4444p0.f17063B0, this.f16879s);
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
        this.f16862b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m11434D(aspectRatioFrameLayout, i3);
        }
        View findViewById = findViewById(C4432j0.f16977M);
        this.f16863c = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i5);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.f16864d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                sphericalGLSurfaceView = new TextureView(context);
            } else if (i4 != 3) {
                sphericalGLSurfaceView = i4 != 4 ? new SurfaceView(context) : new VideoDecoderGLSurfaceView(context);
            } else {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = new SphericalGLSurfaceView(context);
                sphericalGLSurfaceView2.setSingleTapListener(view$OnLayoutChangeListenerC4407a);
                sphericalGLSurfaceView2.setUseSensorRotation(this.f16879s);
                sphericalGLSurfaceView = sphericalGLSurfaceView2;
            }
            this.f16864d = sphericalGLSurfaceView;
            this.f16864d.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(this.f16864d, 0);
        }
        this.f16870j = (FrameLayout) findViewById(C4432j0.f16984a);
        this.f16871k = (FrameLayout) findViewById(C4432j0.f17009z);
        ImageView imageView2 = (ImageView) findViewById(C4432j0.f16985b);
        this.f16865e = imageView2;
        this.f16875o = z5 && imageView2 != null;
        if (i6 != 0) {
            this.f16876p = C0464b.m24645d(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4432j0.f16980P);
        this.f16866f = subtitleView;
        if (subtitleView != null) {
            subtitleView.m11390d();
            subtitleView.m11389e();
        }
        View findViewById2 = findViewById(C4432j0.f16988e);
        this.f16867g = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f16877q = i2;
        TextView textView = (TextView) findViewById(C4432j0.f16996m);
        this.f16868h = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i13 = C4432j0.f16992i;
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(i13);
        View findViewById3 = findViewById(C4432j0.f16993j);
        if (styledPlayerControlView != null) {
            this.f16869i = styledPlayerControlView;
        } else if (findViewById3 != null) {
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.f16869i = styledPlayerControlView2;
            styledPlayerControlView2.setId(i13);
            styledPlayerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(styledPlayerControlView2, indexOfChild);
        } else {
            this.f16869i = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.f16869i;
        this.f16882v = styledPlayerControlView3 != null ? i7 : 0;
        this.f16885y = z3;
        this.f16883w = z;
        this.f16884x = z2;
        this.f16873m = z6 && styledPlayerControlView3 != null;
        if (styledPlayerControlView3 != null) {
            styledPlayerControlView3.m11522X();
            this.f16869i.m11532N(view$OnLayoutChangeListenerC4407a);
        }
        m11428J();
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: B */
    private boolean m11436B(C2110a c2110a) {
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
                z = m11435C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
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
    private boolean m11435C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m11437A(intrinsicWidth / intrinsicHeight, this.f16862b, this.f16865e);
                this.f16865e.setImageDrawable(drawable);
                this.f16865e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private static void m11434D(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* renamed from: E */
    private boolean m11433E() {
        AbstractC2201m1 abstractC2201m1 = this.f16872l;
        if (abstractC2201m1 == null) {
            return true;
        }
        int mo16966G = abstractC2201m1.mo16966G();
        return this.f16883w && !this.f16872l.mo16945R().m16822q() && (mo16966G == 1 || mo16966G == 4 || !((AbstractC2201m1) C2445f.m17560e(this.f16872l)).mo16911j());
    }

    /* renamed from: G */
    private void m11431G(boolean z) {
        if (!m11423O()) {
            return;
        }
        this.f16869i.setShowTimeoutMs(z ? 0 : this.f16882v);
        this.f16869i.m11486q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public boolean m11430H() {
        if (m11423O() && this.f16872l != null) {
            if (!this.f16869i.m11518a0()) {
                m11395z(true);
                return true;
            } else if (this.f16885y) {
                this.f16869i.m11523W();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m11429I() {
        int i;
        if (this.f16867g != null) {
            AbstractC2201m1 abstractC2201m1 = this.f16872l;
            boolean z = true;
            int i2 = 0;
            if (abstractC2201m1 == null || abstractC2201m1.mo16966G() != 2 || ((i = this.f16877q) != 2 && (i != 1 || !this.f16872l.mo16911j()))) {
                z = false;
            }
            View view = this.f16867g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m11428J() {
        StyledPlayerControlView styledPlayerControlView = this.f16869i;
        String str = null;
        if (styledPlayerControlView != null && this.f16873m) {
            if (!styledPlayerControlView.m11518a0()) {
                setContentDescription(getResources().getString(C4440n0.f17042l));
                return;
            } else if (this.f16885y) {
                str = getResources().getString(C4440n0.f17035e);
            }
        }
        setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m11427K() {
        if (!m11396y() || !this.f16884x) {
            m11395z(false);
        } else {
            m11398w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m11426L() {
        AbstractC2473o<? super C2432p0> abstractC2473o;
        TextView textView = this.f16868h;
        if (textView != null) {
            CharSequence charSequence = this.f16881u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f16868h.setVisibility(0);
                return;
            }
            AbstractC2201m1 abstractC2201m1 = this.f16872l;
            C2432p0 mo16977A = abstractC2201m1 != null ? abstractC2201m1.mo16977A() : null;
            if (mo16977A == null || (abstractC2473o = this.f16880t) == null) {
                this.f16868h.setVisibility(8);
                return;
            }
            this.f16868h.setText((CharSequence) abstractC2473o.m17463a(mo16977A).second);
            this.f16868h.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m11425M(boolean z) {
        AbstractC2201m1 abstractC2201m1 = this.f16872l;
        if (abstractC2201m1 == null || abstractC2201m1.mo16949P().m18259D()) {
            if (this.f16878r) {
                return;
            }
            m11399v();
            m11405r();
            return;
        }
        if (z && !this.f16878r) {
            m11405r();
        }
        C2424l mo16935W = abstractC2201m1.mo16935W();
        for (int i = 0; i < mo16935W.f10361a; i++) {
            if (abstractC2201m1.mo16933X(i) == 2 && mo16935W.m17664a(i) != null) {
                m11399v();
                return;
            }
        }
        m11405r();
        if (m11424N()) {
            for (C2110a c2110a : abstractC2201m1.mo16901o()) {
                if (m11436B(c2110a)) {
                    return;
                }
            }
            if (m11435C(this.f16876p)) {
                return;
            }
        }
        m11399v();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    /* renamed from: N */
    private boolean m11424N() {
        if (this.f16875o) {
            C2445f.m17557h(this.f16865e);
            return true;
        }
        return false;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: O */
    private boolean m11423O() {
        if (this.f16873m) {
            C2445f.m17557h(this.f16869i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m11406q(TextureView textureView, int i) {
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
    private void m11405r() {
        View view = this.f16863c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: s */
    private static void m11404s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4428h0.f16948f));
        imageView.setBackgroundColor(resources.getColor(C4424f0.f16936a));
    }

    /* renamed from: t */
    private static void m11401t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4428h0.f16948f, null));
        imageView.setBackgroundColor(resources.getColor(C4424f0.f16936a, null));
    }

    /* renamed from: v */
    private void m11399v() {
        ImageView imageView = this.f16865e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f16865e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    private boolean m11397x(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m11396y() {
        AbstractC2201m1 abstractC2201m1 = this.f16872l;
        return abstractC2201m1 != null && abstractC2201m1.mo16919f() && this.f16872l.mo16911j();
    }

    /* renamed from: z */
    private void m11395z(boolean z) {
        if ((!m11396y() || !this.f16884x) && m11423O()) {
            boolean z2 = this.f16869i.m11518a0() && this.f16869i.getShowTimeoutMs() <= 0;
            boolean m11433E = m11433E();
            if (!z && !z2 && !m11433E) {
                return;
            }
            m11431G(m11433E);
        }
    }

    /* renamed from: A */
    protected void m11437A(float f, AspectRatioFrameLayout aspectRatioFrameLayout, View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalGLSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: F */
    public void m11432F() {
        m11431G(m11433E());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC2201m1 abstractC2201m1 = this.f16872l;
        if (abstractC2201m1 == null || !abstractC2201m1.mo16919f()) {
            boolean m11397x = m11397x(keyEvent.getKeyCode());
            if ((m11397x && m11423O() && !this.f16869i.m11518a0()) || m11400u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                m11395z(true);
                return true;
            } else if (!m11397x || !m11423O()) {
                return false;
            } else {
                m11395z(true);
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public List<C2274d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f16871k;
        if (frameLayout != null) {
            arrayList.add(new C2274d(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f16869i;
        if (styledPlayerControlView != null) {
            arrayList.add(new C2274d(styledPlayerControlView, 0));
        }
        return AbstractC2734q.m16202m(arrayList);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ View[] getAdOverlayViews() {
        return C2272b.m18249a(this);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C2445f.m17556i(this.f16870j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f16883w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f16885y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f16882v;
    }

    public Drawable getDefaultArtwork() {
        return this.f16876p;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f16871k;
    }

    public AbstractC2201m1 getPlayer() {
        return this.f16872l;
    }

    public int getResizeMode() {
        C2445f.m17557h(this.f16862b);
        return this.f16862b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f16866f;
    }

    public boolean getUseArtwork() {
        return this.f16875o;
    }

    public boolean getUseController() {
        return this.f16873m;
    }

    public View getVideoSurfaceView() {
        return this.f16864d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m11423O() || this.f16872l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16860A = true;
            return true;
        } else if (action != 1 || !this.f16860A) {
            return false;
        } else {
            this.f16860A = false;
            return performClick();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m11423O() || this.f16872l == null) {
            return false;
        }
        m11395z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m11430H();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC4386b abstractC4386b) {
        C2445f.m17557h(this.f16862b);
        this.f16862b.setAspectRatioListener(abstractC4386b);
    }

    public void setControlDispatcher(AbstractC2065j0 abstractC2065j0) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setControlDispatcher(abstractC2065j0);
    }

    public void setControllerAutoShow(boolean z) {
        this.f16883w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f16884x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16885y = z;
        m11428J();
    }

    /* renamed from: setControllerOnFullScreenModeChangedListener */
    public void m11403x1a397c6d(StyledPlayerControlView.AbstractC4396d abstractC4396d) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.m11481xe241d129(abstractC4396d);
    }

    public void setControllerShowTimeoutMs(int i) {
        C2445f.m17557h(this.f16869i);
        this.f16882v = i;
        if (this.f16869i.m11518a0()) {
            m11432F();
        }
    }

    /* renamed from: setControllerVisibilityListener */
    public void m11402x64319424(StyledPlayerControlView.AbstractC4406n abstractC4406n) {
        C2445f.m17557h(this.f16869i);
        StyledPlayerControlView.AbstractC4406n abstractC4406n2 = this.f16874n;
        if (abstractC4406n2 == abstractC4406n) {
            return;
        }
        if (abstractC4406n2 != null) {
            this.f16869i.m11496l0(abstractC4406n2);
        }
        this.f16874n = abstractC4406n;
        if (abstractC4406n == null) {
            return;
        }
        this.f16869i.m11532N(abstractC4406n);
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C2445f.m17559f(this.f16868h != null);
        this.f16881u = charSequence;
        m11426L();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f16876p != drawable) {
            this.f16876p = drawable;
            m11425M(false);
        }
    }

    public void setErrorMessageProvider(AbstractC2473o<? super C2432p0> abstractC2473o) {
        if (this.f16880t != abstractC2473o) {
            this.f16880t = abstractC2473o;
            m11426L();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f16878r != z) {
            this.f16878r = z;
            m11425M(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2109k1 abstractC2109k1) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setPlaybackPreparer(abstractC2109k1);
    }

    public void setPlayer(AbstractC2201m1 abstractC2201m1) {
        C2445f.m17559f(Looper.myLooper() == Looper.getMainLooper());
        C2445f.m17564a(abstractC2201m1 == null || abstractC2201m1.mo16943S() == Looper.getMainLooper());
        AbstractC2201m1 abstractC2201m12 = this.f16872l;
        if (abstractC2201m12 == abstractC2201m1) {
            return;
        }
        if (abstractC2201m12 != null) {
            abstractC2201m12.mo16884x(this.f16861a);
            AbstractC2201m1.AbstractC2205d mo16973C = abstractC2201m12.mo16973C();
            if (mo16973C != null) {
                mo16973C.mo16931Y(this.f16861a);
                View view = this.f16864d;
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
                mo16929Z.mo16886w(this.f16861a);
            }
        }
        SubtitleView subtitleView = this.f16866f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f16872l = abstractC2201m1;
        if (m11423O()) {
            this.f16869i.setPlayer(abstractC2201m1);
        }
        m11429I();
        m11426L();
        m11425M(true);
        if (abstractC2201m1 == null) {
            m11398w();
            return;
        }
        AbstractC2201m1.AbstractC2205d mo16973C2 = abstractC2201m1.mo16973C();
        if (mo16973C2 != null) {
            View view2 = this.f16864d;
            if (view2 instanceof TextureView) {
                mo16973C2.mo16937V((TextureView) view2);
            } else if (view2 instanceof SphericalGLSurfaceView) {
                ((SphericalGLSurfaceView) view2).setVideoComponent(mo16973C2);
            } else if (view2 instanceof SurfaceView) {
                mo16973C2.mo16888v((SurfaceView) view2);
            }
            mo16973C2.mo16880z(this.f16861a);
        }
        AbstractC2201m1.AbstractC2204c mo16929Z2 = abstractC2201m1.mo16929Z();
        if (mo16929Z2 != null) {
            mo16929Z2.mo16953N(this.f16861a);
            SubtitleView subtitleView2 = this.f16866f;
            if (subtitleView2 != null) {
                subtitleView2.setCues(mo16929Z2.mo16964H());
            }
        }
        abstractC2201m1.mo16892t(this.f16861a);
        m11395z(false);
    }

    public void setRepeatToggleModes(int i) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C2445f.m17557h(this.f16862b);
        this.f16862b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.f16877q != i) {
            this.f16877q = i;
            m11429I();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        C2445f.m17557h(this.f16869i);
        this.f16869i.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f16863c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C2445f.m17559f(!z || this.f16865e != null);
        if (this.f16875o != z) {
            this.f16875o = z;
            m11425M(false);
        }
    }

    public void setUseController(boolean z) {
        StyledPlayerControlView styledPlayerControlView;
        AbstractC2201m1 abstractC2201m1;
        C2445f.m17559f(!z || this.f16869i != null);
        if (this.f16873m == z) {
            return;
        }
        this.f16873m = z;
        if (!m11423O()) {
            StyledPlayerControlView styledPlayerControlView2 = this.f16869i;
            if (styledPlayerControlView2 != null) {
                styledPlayerControlView2.m11523W();
                styledPlayerControlView = this.f16869i;
                abstractC2201m1 = null;
            }
            m11428J();
        }
        styledPlayerControlView = this.f16869i;
        abstractC2201m1 = this.f16872l;
        styledPlayerControlView.setPlayer(abstractC2201m1);
        m11428J();
    }

    public void setUseSensorRotation(boolean z) {
        if (this.f16879s != z) {
            this.f16879s = z;
            View view = this.f16864d;
            if (!(view instanceof SphericalGLSurfaceView)) {
                return;
            }
            ((SphericalGLSurfaceView) view).setUseSensorRotation(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f16864d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: u */
    public boolean m11400u(KeyEvent keyEvent) {
        return m11423O() && this.f16869i.m11530P(keyEvent);
    }

    /* renamed from: w */
    public void m11398w() {
        StyledPlayerControlView styledPlayerControlView = this.f16869i;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.m11523W();
        }
    }
}
