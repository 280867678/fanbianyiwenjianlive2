package com.google.android.exoplayer2.p327ui;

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
import com.google.android.exoplayer2.p327ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.p327ui.StyledPlayerControlView;
import com.google.android.exoplayer2.p327ui.spherical.AbstractC4546g;
import com.google.android.exoplayer2.p327ui.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.video.AbstractC4707x;
import com.google.android.exoplayer2.video.C4706w;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import java.util.ArrayList;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.AbstractC2089j0;
import p063c.p120j.p121a.p122a.AbstractC2133k1;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2218l1;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p147k.C2152a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2162b;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.p154u0.AbstractC2297c;
import p063c.p120j.p121a.p122a.p153m2.p154u0.C2296b;
import p063c.p120j.p121a.p122a.p153m2.p154u0.C2298d;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2350l;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2497o;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView */
/* loaded from: classes.dex */
public class StyledPlayerView extends FrameLayout implements AbstractC2297c {

    /* renamed from: A */
    private boolean f17033A;

    /* renamed from: a */
    private final View$OnLayoutChangeListenerC4480a f17034a;

    /* renamed from: b */
    private final AspectRatioFrameLayout f17035b;

    /* renamed from: c */
    private final View f17036c;

    /* renamed from: d */
    private final View f17037d;

    /* renamed from: e */
    private final ImageView f17038e;

    /* renamed from: f */
    private final SubtitleView f17039f;

    /* renamed from: g */
    private final View f17040g;

    /* renamed from: h */
    private final TextView f17041h;

    /* renamed from: i */
    private final StyledPlayerControlView f17042i;

    /* renamed from: j */
    private final FrameLayout f17043j;

    /* renamed from: k */
    private final FrameLayout f17044k;

    /* renamed from: l */
    private AbstractC2225m1 f17045l;

    /* renamed from: m */
    private boolean f17046m;

    /* renamed from: n */
    private StyledPlayerControlView.AbstractC4479n f17047n;

    /* renamed from: o */
    private boolean f17048o;

    /* renamed from: p */
    private Drawable f17049p;

    /* renamed from: q */
    private int f17050q;

    /* renamed from: r */
    private boolean f17051r;

    /* renamed from: s */
    private boolean f17052s;

    /* renamed from: t */
    private AbstractC2497o<? super C2456p0> f17053t;

    /* renamed from: u */
    private CharSequence f17054u;

    /* renamed from: v */
    private int f17055v;

    /* renamed from: w */
    private boolean f17056w;

    /* renamed from: x */
    private boolean f17057x;

    /* renamed from: y */
    private boolean f17058y;

    /* renamed from: z */
    private int f17059z;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$a */
    /* loaded from: classes.dex */
    private final class View$OnLayoutChangeListenerC4480a implements AbstractC2225m1.AbstractC2226a, AbstractC2350l, AbstractC4707x, View.OnLayoutChangeListener, AbstractC4546g, StyledPlayerControlView.AbstractC4479n {

        /* renamed from: a */
        private final AbstractC2563y1.C2565b f17060a = new AbstractC2563y1.C2565b();

        /* renamed from: b */
        private Object f17061b;

        public View$OnLayoutChangeListenerC4480a() {
        }

        @Override // com.google.android.exoplayer2.p327ui.StyledPlayerControlView.AbstractC4479n
        /* renamed from: a */
        public void mo12304a(int i) {
            StyledPlayerView.this.m12338J();
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4707x
        /* renamed from: b */
        public void mo11702b() {
            if (StyledPlayerView.this.f17036c != null) {
                StyledPlayerView.this.f17036c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4707x
        /* renamed from: c */
        public /* synthetic */ void mo11701c(int i, int i2) {
            C4706w.m11703a(this, i, i2);
        }

        @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2350l
        public void onCues(List<C2338c> list) {
            if (StyledPlayerView.this.f17039f != null) {
                StyledPlayerView.this.f17039f.onCues(list);
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
            C2218l1.m19517a(this, abstractC2225m1, c2227b);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2218l1.m19516b(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public /* synthetic */ void mo11x87d9a236(boolean z) {
            C2218l1.m19515c(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            C2218l1.m19514d(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2218l1.m19513e(this, z);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StyledPlayerView.m12316q((TextureView) view, StyledPlayerView.this.f17059z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2218l1.m19512f(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onMediaItemTransition(C1627a1 c1627a1, int i) {
            C2218l1.m19511g(this, c1627a1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onPlayWhenReadyChanged(boolean z, int i) {
            StyledPlayerView.this.m12339I();
            StyledPlayerView.this.m12337K();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackParametersChanged(C2090j1 c2090j1) {
            C2218l1.m19509i(this, c2090j1);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onPlaybackStateChanged(int i) {
            StyledPlayerView.this.m12339I();
            StyledPlayerView.this.m12336L();
            StyledPlayerView.this.m12337K();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2218l1.m19507k(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerError(C2456p0 c2456p0) {
            C2218l1.m19506l(this, c2456p0);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2218l1.m19505m(this, z, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onPositionDiscontinuity(int i) {
            if (!StyledPlayerView.this.m12306y() || !StyledPlayerView.this.f17057x) {
                return;
            }
            StyledPlayerView.this.m12308w();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2218l1.m19503o(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onSeekProcessed() {
            C2218l1.m19502p(this);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2218l1.m19501q(this, z);
        }

        @Override // com.google.android.exoplayer2.p327ui.spherical.AbstractC4546g
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return StyledPlayerView.this.m12340H();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2218l1.m19500r(this, list);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i) {
            C2218l1.m19499s(this, abstractC2563y1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
            C2218l1.m19498t(this, abstractC2563y1, obj, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onTracksChanged(C2289s0 c2289s0, C2448l c2448l) {
            AbstractC2225m1 abstractC2225m1 = (AbstractC2225m1) C2469f.m18567e(StyledPlayerView.this.f17045l);
            AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
            if (!mo17952R.m17829q()) {
                if (!abstractC2225m1.mo17956P().m19266D()) {
                    this.f17061b = mo17952R.mo13135g(abstractC2225m1.mo17904q(), this.f17060a, true).f10833b;
                } else {
                    Object obj = this.f17061b;
                    if (obj != null) {
                        int mo13136b = mo17952R.mo13136b(obj);
                        if (mo13136b != -1) {
                            if (abstractC2225m1.mo17889y() == mo17952R.m17835f(mo13136b, this.f17060a).f10834c) {
                                return;
                            }
                        }
                    }
                }
                StyledPlayerView.this.m12335M(false);
            }
            this.f17061b = null;
            StyledPlayerView.this.m12335M(false);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4707x
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (StyledPlayerView.this.f17037d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (StyledPlayerView.this.f17059z != 0) {
                    StyledPlayerView.this.f17037d.removeOnLayoutChangeListener(this);
                }
                StyledPlayerView.this.f17059z = i3;
                if (StyledPlayerView.this.f17059z != 0) {
                    StyledPlayerView.this.f17037d.addOnLayoutChangeListener(this);
                }
                StyledPlayerView.m12316q((TextureView) StyledPlayerView.this.f17037d, StyledPlayerView.this.f17059z);
            }
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            styledPlayerView.m12347A(f2, styledPlayerView.f17035b, StyledPlayerView.this.f17037d);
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
        View$OnLayoutChangeListenerC4480a view$OnLayoutChangeListenerC4480a = new View$OnLayoutChangeListenerC4480a();
        this.f17034a = view$OnLayoutChangeListenerC4480a;
        if (isInEditMode()) {
            this.f17035b = null;
            this.f17036c = null;
            this.f17037d = null;
            this.f17038e = null;
            this.f17039f = null;
            this.f17040g = null;
            this.f17041h = null;
            this.f17042i = null;
            this.f17043j = null;
            this.f17044k = null;
            ImageView imageView = new ImageView(context);
            if (C2500p0.f10500a >= 23) {
                m12311t(getResources(), imageView);
            } else {
                m12314s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C4509l0.f17192e;
        this.f17052s = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4517p0.f17288n0, 0, 0);
            try {
                int i9 = C4517p0.f17308x0;
                boolean hasValue = obtainStyledAttributes.hasValue(i9);
                int color = obtainStyledAttributes.getColor(i9, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C4517p0.f17300t0, i8);
                boolean z7 = obtainStyledAttributes.getBoolean(C4517p0.f17312z0, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C4517p0.f17292p0, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(C4517p0.f17234A0, true);
                int i10 = obtainStyledAttributes.getInt(C4517p0.f17310y0, 1);
                int i11 = obtainStyledAttributes.getInt(C4517p0.f17302u0, 0);
                int i12 = obtainStyledAttributes.getInt(C4517p0.f17306w0, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C4517p0.f17296r0, true);
                boolean z10 = obtainStyledAttributes.getBoolean(C4517p0.f17290o0, true);
                i2 = obtainStyledAttributes.getInteger(C4517p0.f17304v0, 0);
                this.f17051r = obtainStyledAttributes.getBoolean(C4517p0.f17298s0, this.f17051r);
                boolean z11 = obtainStyledAttributes.getBoolean(C4517p0.f17294q0, true);
                this.f17052s = obtainStyledAttributes.getBoolean(C4517p0.f17236B0, this.f17052s);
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
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(C4505j0.f17164h);
        this.f17035b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m12344D(aspectRatioFrameLayout, i3);
        }
        View findViewById = findViewById(C4505j0.f17150M);
        this.f17036c = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i5);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.f17037d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                sphericalGLSurfaceView = new TextureView(context);
            } else if (i4 != 3) {
                sphericalGLSurfaceView = i4 != 4 ? new SurfaceView(context) : new VideoDecoderGLSurfaceView(context);
            } else {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = new SphericalGLSurfaceView(context);
                sphericalGLSurfaceView2.setSingleTapListener(view$OnLayoutChangeListenerC4480a);
                sphericalGLSurfaceView2.setUseSensorRotation(this.f17052s);
                sphericalGLSurfaceView = sphericalGLSurfaceView2;
            }
            this.f17037d = sphericalGLSurfaceView;
            this.f17037d.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(this.f17037d, 0);
        }
        this.f17043j = (FrameLayout) findViewById(C4505j0.f17157a);
        this.f17044k = (FrameLayout) findViewById(C4505j0.f17182z);
        ImageView imageView2 = (ImageView) findViewById(C4505j0.f17158b);
        this.f17038e = imageView2;
        this.f17048o = z5 && imageView2 != null;
        if (i6 != 0) {
            this.f17049p = C0464b.m25680d(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4505j0.f17153P);
        this.f17039f = subtitleView;
        if (subtitleView != null) {
            subtitleView.m12300d();
            subtitleView.m12299e();
        }
        View findViewById2 = findViewById(C4505j0.f17161e);
        this.f17040g = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f17050q = i2;
        TextView textView = (TextView) findViewById(C4505j0.f17169m);
        this.f17041h = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i13 = C4505j0.f17165i;
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(i13);
        View findViewById3 = findViewById(C4505j0.f17166j);
        if (styledPlayerControlView != null) {
            this.f17042i = styledPlayerControlView;
        } else if (findViewById3 != null) {
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.f17042i = styledPlayerControlView2;
            styledPlayerControlView2.setId(i13);
            styledPlayerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(styledPlayerControlView2, indexOfChild);
        } else {
            this.f17042i = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.f17042i;
        this.f17055v = styledPlayerControlView3 != null ? i7 : 0;
        this.f17058y = z3;
        this.f17056w = z;
        this.f17057x = z2;
        this.f17046m = z6 && styledPlayerControlView3 != null;
        if (styledPlayerControlView3 != null) {
            styledPlayerControlView3.m12432X();
            this.f17042i.m12442N(view$OnLayoutChangeListenerC4480a);
        }
        m12338J();
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: B */
    private boolean m12346B(C2134a c2134a) {
        byte[] bArr;
        int i;
        int i2 = -1;
        boolean z = false;
        for (int i3 = 0; i3 < c2134a.m19645E(); i3++) {
            C2134a.AbstractC2136b m19646D = c2134a.m19646D(i3);
            if (m19646D instanceof C2162b) {
                C2162b c2162b = (C2162b) m19646D;
                bArr = c2162b.f9288e;
                i = c2162b.f9287d;
            } else if (m19646D instanceof C2152a) {
                C2152a c2152a = (C2152a) m19646D;
                bArr = c2152a.f9269h;
                i = c2152a.f9262a;
            } else {
                continue;
            }
            if (i2 == -1 || i == 3) {
                z = m12345C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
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
    private boolean m12345C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m12347A(intrinsicWidth / intrinsicHeight, this.f17035b, this.f17038e);
                this.f17038e.setImageDrawable(drawable);
                this.f17038e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private static void m12344D(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* renamed from: E */
    private boolean m12343E() {
        AbstractC2225m1 abstractC2225m1 = this.f17045l;
        if (abstractC2225m1 == null) {
            return true;
        }
        int mo17973G = abstractC2225m1.mo17973G();
        return this.f17056w && !this.f17045l.mo17952R().m17829q() && (mo17973G == 1 || mo17973G == 4 || !((AbstractC2225m1) C2469f.m18567e(this.f17045l)).mo17918j());
    }

    /* renamed from: G */
    private void m12341G(boolean z) {
        if (!m12333O()) {
            return;
        }
        this.f17042i.setShowTimeoutMs(z ? 0 : this.f17055v);
        this.f17042i.m12396q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public boolean m12340H() {
        if (m12333O() && this.f17045l != null) {
            if (!this.f17042i.m12428a0()) {
                m12305z(true);
                return true;
            } else if (this.f17058y) {
                this.f17042i.m12433W();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m12339I() {
        int i;
        if (this.f17040g != null) {
            AbstractC2225m1 abstractC2225m1 = this.f17045l;
            boolean z = true;
            int i2 = 0;
            if (abstractC2225m1 == null || abstractC2225m1.mo17973G() != 2 || ((i = this.f17050q) != 2 && (i != 1 || !this.f17045l.mo17918j()))) {
                z = false;
            }
            View view = this.f17040g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m12338J() {
        StyledPlayerControlView styledPlayerControlView = this.f17042i;
        String str = null;
        if (styledPlayerControlView != null && this.f17046m) {
            if (!styledPlayerControlView.m12428a0()) {
                setContentDescription(getResources().getString(C4513n0.f17215l));
                return;
            } else if (this.f17058y) {
                str = getResources().getString(C4513n0.f17208e);
            }
        }
        setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m12337K() {
        if (!m12306y() || !this.f17057x) {
            m12305z(false);
        } else {
            m12308w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m12336L() {
        AbstractC2497o<? super C2456p0> abstractC2497o;
        TextView textView = this.f17041h;
        if (textView != null) {
            CharSequence charSequence = this.f17054u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f17041h.setVisibility(0);
                return;
            }
            AbstractC2225m1 abstractC2225m1 = this.f17045l;
            C2456p0 mo17984A = abstractC2225m1 != null ? abstractC2225m1.mo17984A() : null;
            if (mo17984A == null || (abstractC2497o = this.f17053t) == null) {
                this.f17041h.setVisibility(8);
                return;
            }
            this.f17041h.setText((CharSequence) abstractC2497o.m18470a(mo17984A).second);
            this.f17041h.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m12335M(boolean z) {
        AbstractC2225m1 abstractC2225m1 = this.f17045l;
        if (abstractC2225m1 == null || abstractC2225m1.mo17956P().m19266D()) {
            if (this.f17051r) {
                return;
            }
            m12309v();
            m12315r();
            return;
        }
        if (z && !this.f17051r) {
            m12315r();
        }
        C2448l mo17942W = abstractC2225m1.mo17942W();
        for (int i = 0; i < mo17942W.f10389a; i++) {
            if (abstractC2225m1.mo17940X(i) == 2 && mo17942W.m18671a(i) != null) {
                m12309v();
                return;
            }
        }
        m12315r();
        if (m12334N()) {
            for (C2134a c2134a : abstractC2225m1.mo17908o()) {
                if (m12346B(c2134a)) {
                    return;
                }
            }
            if (m12345C(this.f17049p)) {
                return;
            }
        }
        m12309v();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    /* renamed from: N */
    private boolean m12334N() {
        if (this.f17048o) {
            C2469f.m18564h(this.f17038e);
            return true;
        }
        return false;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: O */
    private boolean m12333O() {
        if (this.f17046m) {
            C2469f.m18564h(this.f17042i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m12316q(TextureView textureView, int i) {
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
    private void m12315r() {
        View view = this.f17036c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: s */
    private static void m12314s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4501h0.f17121f));
        imageView.setBackgroundColor(resources.getColor(C4497f0.f17109a));
    }

    /* renamed from: t */
    private static void m12311t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4501h0.f17121f, null));
        imageView.setBackgroundColor(resources.getColor(C4497f0.f17109a, null));
    }

    /* renamed from: v */
    private void m12309v() {
        ImageView imageView = this.f17038e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f17038e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    private boolean m12307x(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m12306y() {
        AbstractC2225m1 abstractC2225m1 = this.f17045l;
        return abstractC2225m1 != null && abstractC2225m1.mo17926f() && this.f17045l.mo17918j();
    }

    /* renamed from: z */
    private void m12305z(boolean z) {
        if ((!m12306y() || !this.f17057x) && m12333O()) {
            boolean z2 = this.f17042i.m12428a0() && this.f17042i.getShowTimeoutMs() <= 0;
            boolean m12343E = m12343E();
            if (!z && !z2 && !m12343E) {
                return;
            }
            m12341G(m12343E);
        }
    }

    /* renamed from: A */
    protected void m12347A(float f, AspectRatioFrameLayout aspectRatioFrameLayout, View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalGLSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: F */
    public void m12342F() {
        m12341G(m12343E());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC2225m1 abstractC2225m1 = this.f17045l;
        if (abstractC2225m1 == null || !abstractC2225m1.mo17926f()) {
            boolean m12307x = m12307x(keyEvent.getKeyCode());
            if ((m12307x && m12333O() && !this.f17042i.m12428a0()) || m12310u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                m12305z(true);
                return true;
            } else if (!m12307x || !m12333O()) {
                return false;
            } else {
                m12305z(true);
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public List<C2298d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f17044k;
        if (frameLayout != null) {
            arrayList.add(new C2298d(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f17042i;
        if (styledPlayerControlView != null) {
            arrayList.add(new C2298d(styledPlayerControlView, 0));
        }
        return AbstractC2758q.m17209m(arrayList);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ View[] getAdOverlayViews() {
        return C2296b.m19256a(this);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C2469f.m18563i(this.f17043j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f17056w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f17058y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f17055v;
    }

    public Drawable getDefaultArtwork() {
        return this.f17049p;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f17044k;
    }

    public AbstractC2225m1 getPlayer() {
        return this.f17045l;
    }

    public int getResizeMode() {
        C2469f.m18564h(this.f17035b);
        return this.f17035b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f17039f;
    }

    public boolean getUseArtwork() {
        return this.f17048o;
    }

    public boolean getUseController() {
        return this.f17046m;
    }

    public View getVideoSurfaceView() {
        return this.f17037d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m12333O() || this.f17045l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f17033A = true;
            return true;
        } else if (action != 1 || !this.f17033A) {
            return false;
        } else {
            this.f17033A = false;
            return performClick();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m12333O() || this.f17045l == null) {
            return false;
        }
        m12305z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m12340H();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC4459b abstractC4459b) {
        C2469f.m18564h(this.f17035b);
        this.f17035b.setAspectRatioListener(abstractC4459b);
    }

    public void setControlDispatcher(AbstractC2089j0 abstractC2089j0) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setControlDispatcher(abstractC2089j0);
    }

    public void setControllerAutoShow(boolean z) {
        this.f17056w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f17057x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17058y = z;
        m12338J();
    }

    /* renamed from: setControllerOnFullScreenModeChangedListener */
    public void m12313x1a397c6d(StyledPlayerControlView.AbstractC4469d abstractC4469d) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.m12391xe241d129(abstractC4469d);
    }

    public void setControllerShowTimeoutMs(int i) {
        C2469f.m18564h(this.f17042i);
        this.f17055v = i;
        if (this.f17042i.m12428a0()) {
            m12342F();
        }
    }

    /* renamed from: setControllerVisibilityListener */
    public void m12312x64319424(StyledPlayerControlView.AbstractC4479n abstractC4479n) {
        C2469f.m18564h(this.f17042i);
        StyledPlayerControlView.AbstractC4479n abstractC4479n2 = this.f17047n;
        if (abstractC4479n2 == abstractC4479n) {
            return;
        }
        if (abstractC4479n2 != null) {
            this.f17042i.m12406l0(abstractC4479n2);
        }
        this.f17047n = abstractC4479n;
        if (abstractC4479n == null) {
            return;
        }
        this.f17042i.m12442N(abstractC4479n);
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C2469f.m18566f(this.f17041h != null);
        this.f17054u = charSequence;
        m12336L();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f17049p != drawable) {
            this.f17049p = drawable;
            m12335M(false);
        }
    }

    public void setErrorMessageProvider(AbstractC2497o<? super C2456p0> abstractC2497o) {
        if (this.f17053t != abstractC2497o) {
            this.f17053t = abstractC2497o;
            m12336L();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f17051r != z) {
            this.f17051r = z;
            m12335M(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2133k1 abstractC2133k1) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setPlaybackPreparer(abstractC2133k1);
    }

    public void setPlayer(AbstractC2225m1 abstractC2225m1) {
        C2469f.m18566f(Looper.myLooper() == Looper.getMainLooper());
        C2469f.m18571a(abstractC2225m1 == null || abstractC2225m1.mo17950S() == Looper.getMainLooper());
        AbstractC2225m1 abstractC2225m12 = this.f17045l;
        if (abstractC2225m12 == abstractC2225m1) {
            return;
        }
        if (abstractC2225m12 != null) {
            abstractC2225m12.mo17891x(this.f17034a);
            AbstractC2225m1.AbstractC2229d mo17980C = abstractC2225m12.mo17980C();
            if (mo17980C != null) {
                mo17980C.mo17938Y(this.f17034a);
                View view = this.f17037d;
                if (view instanceof TextureView) {
                    mo17980C.mo17901s((TextureView) view);
                } else if (view instanceof SphericalGLSurfaceView) {
                    ((SphericalGLSurfaceView) view).setVideoComponent(null);
                } else if (view instanceof SurfaceView) {
                    mo17980C.mo17962M((SurfaceView) view);
                }
            }
            AbstractC2225m1.AbstractC2228c mo17936Z = abstractC2225m12.mo17936Z();
            if (mo17936Z != null) {
                mo17936Z.mo17893w(this.f17034a);
            }
        }
        SubtitleView subtitleView = this.f17039f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f17045l = abstractC2225m1;
        if (m12333O()) {
            this.f17042i.setPlayer(abstractC2225m1);
        }
        m12339I();
        m12336L();
        m12335M(true);
        if (abstractC2225m1 == null) {
            m12308w();
            return;
        }
        AbstractC2225m1.AbstractC2229d mo17980C2 = abstractC2225m1.mo17980C();
        if (mo17980C2 != null) {
            View view2 = this.f17037d;
            if (view2 instanceof TextureView) {
                mo17980C2.mo17944V((TextureView) view2);
            } else if (view2 instanceof SphericalGLSurfaceView) {
                ((SphericalGLSurfaceView) view2).setVideoComponent(mo17980C2);
            } else if (view2 instanceof SurfaceView) {
                mo17980C2.mo17895v((SurfaceView) view2);
            }
            mo17980C2.mo17887z(this.f17034a);
        }
        AbstractC2225m1.AbstractC2228c mo17936Z2 = abstractC2225m1.mo17936Z();
        if (mo17936Z2 != null) {
            mo17936Z2.mo17960N(this.f17034a);
            SubtitleView subtitleView2 = this.f17039f;
            if (subtitleView2 != null) {
                subtitleView2.setCues(mo17936Z2.mo17971H());
            }
        }
        abstractC2225m1.mo17899t(this.f17034a);
        m12305z(false);
    }

    public void setRepeatToggleModes(int i) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C2469f.m18564h(this.f17035b);
        this.f17035b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.f17050q != i) {
            this.f17050q = i;
            m12339I();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        C2469f.m18564h(this.f17042i);
        this.f17042i.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f17036c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C2469f.m18566f(!z || this.f17038e != null);
        if (this.f17048o != z) {
            this.f17048o = z;
            m12335M(false);
        }
    }

    public void setUseController(boolean z) {
        StyledPlayerControlView styledPlayerControlView;
        AbstractC2225m1 abstractC2225m1;
        C2469f.m18566f(!z || this.f17042i != null);
        if (this.f17046m == z) {
            return;
        }
        this.f17046m = z;
        if (!m12333O()) {
            StyledPlayerControlView styledPlayerControlView2 = this.f17042i;
            if (styledPlayerControlView2 != null) {
                styledPlayerControlView2.m12433W();
                styledPlayerControlView = this.f17042i;
                abstractC2225m1 = null;
            }
            m12338J();
        }
        styledPlayerControlView = this.f17042i;
        abstractC2225m1 = this.f17045l;
        styledPlayerControlView.setPlayer(abstractC2225m1);
        m12338J();
    }

    public void setUseSensorRotation(boolean z) {
        if (this.f17052s != z) {
            this.f17052s = z;
            View view = this.f17037d;
            if (!(view instanceof SphericalGLSurfaceView)) {
                return;
            }
            ((SphericalGLSurfaceView) view).setUseSensorRotation(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f17037d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: u */
    public boolean m12310u(KeyEvent keyEvent) {
        return m12333O() && this.f17042i.m12440P(keyEvent);
    }

    /* renamed from: w */
    public void m12308w() {
        StyledPlayerControlView styledPlayerControlView = this.f17042i;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.m12433W();
        }
    }
}
