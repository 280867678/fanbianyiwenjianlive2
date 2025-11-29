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
import com.google.android.exoplayer2.p327ui.PlayerControlView;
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

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout implements AbstractC2297c {

    /* renamed from: A */
    private boolean f16895A;

    /* renamed from: a */
    private final View$OnLayoutChangeListenerC4465a f16896a;

    /* renamed from: b */
    private final AspectRatioFrameLayout f16897b;

    /* renamed from: c */
    private final View f16898c;

    /* renamed from: d */
    private final View f16899d;

    /* renamed from: e */
    private final ImageView f16900e;

    /* renamed from: f */
    private final SubtitleView f16901f;

    /* renamed from: g */
    private final View f16902g;

    /* renamed from: h */
    private final TextView f16903h;

    /* renamed from: i */
    private final PlayerControlView f16904i;

    /* renamed from: j */
    private final FrameLayout f16905j;

    /* renamed from: k */
    private final FrameLayout f16906k;

    /* renamed from: l */
    private AbstractC2225m1 f16907l;

    /* renamed from: m */
    private boolean f16908m;

    /* renamed from: n */
    private PlayerControlView.AbstractC4464d f16909n;

    /* renamed from: o */
    private boolean f16910o;

    /* renamed from: p */
    private Drawable f16911p;

    /* renamed from: q */
    private int f16912q;

    /* renamed from: r */
    private boolean f16913r;

    /* renamed from: s */
    private boolean f16914s;

    /* renamed from: t */
    private AbstractC2497o<? super C2456p0> f16915t;

    /* renamed from: u */
    private CharSequence f16916u;

    /* renamed from: v */
    private int f16917v;

    /* renamed from: w */
    private boolean f16918w;

    /* renamed from: x */
    private boolean f16919x;

    /* renamed from: y */
    private boolean f16920y;

    /* renamed from: z */
    private int f16921z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$a */
    /* loaded from: classes.dex */
    private final class View$OnLayoutChangeListenerC4465a implements AbstractC2225m1.AbstractC2226a, AbstractC2350l, AbstractC4707x, View.OnLayoutChangeListener, AbstractC4546g, PlayerControlView.AbstractC4464d {

        /* renamed from: a */
        private final AbstractC2563y1.C2565b f16922a = new AbstractC2563y1.C2565b();

        /* renamed from: b */
        private Object f16923b;

        public View$OnLayoutChangeListenerC4465a() {
        }

        @Override // com.google.android.exoplayer2.p327ui.PlayerControlView.AbstractC4464d
        /* renamed from: a */
        public void mo12462a(int i) {
            PlayerView.this.m12495J();
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4707x
        /* renamed from: b */
        public void mo11702b() {
            if (PlayerView.this.f16898c != null) {
                PlayerView.this.f16898c.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4707x
        /* renamed from: c */
        public /* synthetic */ void mo11701c(int i, int i2) {
            C4706w.m11703a(this, i, i2);
        }

        @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2350l
        public void onCues(List<C2338c> list) {
            if (PlayerView.this.f16901f != null) {
                PlayerView.this.f16901f.onCues(list);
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
            PlayerView.m12473q((TextureView) view, PlayerView.this.f16921z);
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
            PlayerView.this.m12496I();
            PlayerView.this.m12494K();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackParametersChanged(C2090j1 c2090j1) {
            C2218l1.m19509i(this, c2090j1);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onPlaybackStateChanged(int i) {
            PlayerView.this.m12496I();
            PlayerView.this.m12493L();
            PlayerView.this.m12494K();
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
            if (!PlayerView.this.m12464y() || !PlayerView.this.f16919x) {
                return;
            }
            PlayerView.this.m12466w();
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
            return PlayerView.this.m12497H();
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
            AbstractC2225m1 abstractC2225m1 = (AbstractC2225m1) C2469f.m18567e(PlayerView.this.f16907l);
            AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
            if (!mo17952R.m17829q()) {
                if (!abstractC2225m1.mo17956P().m19266D()) {
                    this.f16923b = mo17952R.mo13135g(abstractC2225m1.mo17904q(), this.f16922a, true).f10833b;
                } else {
                    Object obj = this.f16923b;
                    if (obj != null) {
                        int mo13136b = mo17952R.mo13136b(obj);
                        if (mo13136b != -1) {
                            if (abstractC2225m1.mo17889y() == mo17952R.m17835f(mo13136b, this.f16922a).f10834c) {
                                return;
                            }
                        }
                    }
                }
                PlayerView.this.m12492M(false);
            }
            this.f16923b = null;
            PlayerView.this.m12492M(false);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4707x
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            if (PlayerView.this.f16899d instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (PlayerView.this.f16921z != 0) {
                    PlayerView.this.f16899d.removeOnLayoutChangeListener(this);
                }
                PlayerView.this.f16921z = i3;
                if (PlayerView.this.f16921z != 0) {
                    PlayerView.this.f16899d.addOnLayoutChangeListener(this);
                }
                PlayerView.m12473q((TextureView) PlayerView.this.f16899d, PlayerView.this.f16921z);
            }
            PlayerView playerView = PlayerView.this;
            playerView.m12504A(f2, playerView.f16897b, PlayerView.this.f16899d);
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
        View$OnLayoutChangeListenerC4465a view$OnLayoutChangeListenerC4465a = new View$OnLayoutChangeListenerC4465a();
        this.f16896a = view$OnLayoutChangeListenerC4465a;
        if (isInEditMode()) {
            this.f16897b = null;
            this.f16898c = null;
            this.f16899d = null;
            this.f16900e = null;
            this.f16901f = null;
            this.f16902g = null;
            this.f16903h = null;
            this.f16904i = null;
            this.f16905j = null;
            this.f16906k = null;
            ImageView imageView = new ImageView(context);
            if (C2500p0.f10500a >= 23) {
                m12469t(getResources(), imageView);
            } else {
                m12471s(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i8 = C4509l0.f17190c;
        this.f16914s = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4517p0.f17243I, 0, 0);
            try {
                int i9 = C4517p0.f17253S;
                boolean hasValue = obtainStyledAttributes.hasValue(i9);
                int color = obtainStyledAttributes.getColor(i9, 0);
                int resourceId = obtainStyledAttributes.getResourceId(C4517p0.f17249O, i8);
                boolean z7 = obtainStyledAttributes.getBoolean(C4517p0.f17255U, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(C4517p0.f17245K, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(C4517p0.f17256V, true);
                int i10 = obtainStyledAttributes.getInt(C4517p0.f17254T, 1);
                int i11 = obtainStyledAttributes.getInt(C4517p0.f17250P, 0);
                int i12 = obtainStyledAttributes.getInt(C4517p0.f17252R, 5000);
                boolean z9 = obtainStyledAttributes.getBoolean(C4517p0.f17247M, true);
                boolean z10 = obtainStyledAttributes.getBoolean(C4517p0.f17244J, true);
                i2 = obtainStyledAttributes.getInteger(C4517p0.f17251Q, 0);
                this.f16913r = obtainStyledAttributes.getBoolean(C4517p0.f17248N, this.f16913r);
                boolean z11 = obtainStyledAttributes.getBoolean(C4517p0.f17246L, true);
                this.f16914s = obtainStyledAttributes.getBoolean(C4517p0.f17257W, this.f16914s);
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
        this.f16897b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            m12501D(aspectRatioFrameLayout, i3);
        }
        View findViewById = findViewById(C4505j0.f17150M);
        this.f16898c = findViewById;
        if (findViewById != null && z4) {
            findViewById.setBackgroundColor(i5);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.f16899d = null;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 == 2) {
                sphericalGLSurfaceView = new TextureView(context);
            } else if (i4 != 3) {
                sphericalGLSurfaceView = i4 != 4 ? new SurfaceView(context) : new VideoDecoderGLSurfaceView(context);
            } else {
                SphericalGLSurfaceView sphericalGLSurfaceView2 = new SphericalGLSurfaceView(context);
                sphericalGLSurfaceView2.setSingleTapListener(view$OnLayoutChangeListenerC4465a);
                sphericalGLSurfaceView2.setUseSensorRotation(this.f16914s);
                sphericalGLSurfaceView = sphericalGLSurfaceView2;
            }
            this.f16899d = sphericalGLSurfaceView;
            this.f16899d.setLayoutParams(layoutParams);
            aspectRatioFrameLayout.addView(this.f16899d, 0);
        }
        this.f16905j = (FrameLayout) findViewById(C4505j0.f17157a);
        this.f16906k = (FrameLayout) findViewById(C4505j0.f17182z);
        ImageView imageView2 = (ImageView) findViewById(C4505j0.f17158b);
        this.f16900e = imageView2;
        this.f16910o = z5 && imageView2 != null;
        if (i6 != 0) {
            this.f16911p = C0464b.m25680d(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(C4505j0.f17153P);
        this.f16901f = subtitleView;
        if (subtitleView != null) {
            subtitleView.m12300d();
            subtitleView.m12299e();
        }
        View findViewById2 = findViewById(C4505j0.f17161e);
        this.f16902g = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f16912q = i2;
        TextView textView = (TextView) findViewById(C4505j0.f17169m);
        this.f16903h = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i13 = C4505j0.f17165i;
        PlayerControlView playerControlView = (PlayerControlView) findViewById(i13);
        View findViewById3 = findViewById(C4505j0.f17166j);
        if (playerControlView != null) {
            this.f16904i = playerControlView;
        } else if (findViewById3 != null) {
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f16904i = playerControlView2;
            playerControlView2.setId(i13);
            playerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(playerControlView2, indexOfChild);
        } else {
            this.f16904i = null;
        }
        PlayerControlView playerControlView3 = this.f16904i;
        this.f16917v = playerControlView3 != null ? i7 : 0;
        this.f16920y = z3;
        this.f16918w = z;
        this.f16919x = z2;
        this.f16908m = z6 && playerControlView3 != null;
        m12466w();
        m12495J();
        PlayerControlView playerControlView4 = this.f16904i;
        if (playerControlView4 == null) {
            return;
        }
        playerControlView4.m12507y(view$OnLayoutChangeListenerC4465a);
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: B */
    private boolean m12503B(C2134a c2134a) {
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
                z = m12502C(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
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
    private boolean m12502C(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                m12504A(intrinsicWidth / intrinsicHeight, this.f16897b, this.f16900e);
                this.f16900e.setImageDrawable(drawable);
                this.f16900e.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    private static void m12501D(AspectRatioFrameLayout aspectRatioFrameLayout, int i) {
        aspectRatioFrameLayout.setResizeMode(i);
    }

    /* renamed from: E */
    private boolean m12500E() {
        AbstractC2225m1 abstractC2225m1 = this.f16907l;
        if (abstractC2225m1 == null) {
            return true;
        }
        int mo17973G = abstractC2225m1.mo17973G();
        return this.f16918w && (mo17973G == 1 || mo17973G == 4 || !this.f16907l.mo17918j());
    }

    /* renamed from: G */
    private void m12498G(boolean z) {
        if (!m12490O()) {
            return;
        }
        this.f16904i.setShowTimeoutMs(z ? 0 : this.f16917v);
        this.f16904i.m12540P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public boolean m12497H() {
        if (!m12490O() || this.f16907l == null) {
            return false;
        }
        if (!this.f16904i.m12547I()) {
            m12463z(true);
        } else if (this.f16920y) {
            this.f16904i.m12550F();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m12496I() {
        int i;
        if (this.f16902g != null) {
            AbstractC2225m1 abstractC2225m1 = this.f16907l;
            boolean z = true;
            int i2 = 0;
            if (abstractC2225m1 == null || abstractC2225m1.mo17973G() != 2 || ((i = this.f16912q) != 2 && (i != 1 || !this.f16907l.mo17918j()))) {
                z = false;
            }
            View view = this.f16902g;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m12495J() {
        PlayerControlView playerControlView = this.f16904i;
        String str = null;
        if (playerControlView != null && this.f16908m) {
            if (playerControlView.getVisibility() != 0) {
                setContentDescription(getResources().getString(C4513n0.f17215l));
                return;
            } else if (this.f16920y) {
                str = getResources().getString(C4513n0.f17208e);
            }
        }
        setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m12494K() {
        if (!m12464y() || !this.f16919x) {
            m12463z(false);
        } else {
            m12466w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m12493L() {
        AbstractC2497o<? super C2456p0> abstractC2497o;
        TextView textView = this.f16903h;
        if (textView != null) {
            CharSequence charSequence = this.f16916u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f16903h.setVisibility(0);
                return;
            }
            AbstractC2225m1 abstractC2225m1 = this.f16907l;
            C2456p0 mo17984A = abstractC2225m1 != null ? abstractC2225m1.mo17984A() : null;
            if (mo17984A == null || (abstractC2497o = this.f16915t) == null) {
                this.f16903h.setVisibility(8);
                return;
            }
            this.f16903h.setText((CharSequence) abstractC2497o.m18470a(mo17984A).second);
            this.f16903h.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m12492M(boolean z) {
        AbstractC2225m1 abstractC2225m1 = this.f16907l;
        if (abstractC2225m1 == null || abstractC2225m1.mo17956P().m19266D()) {
            if (this.f16913r) {
                return;
            }
            m12467v();
            m12472r();
            return;
        }
        if (z && !this.f16913r) {
            m12472r();
        }
        C2448l mo17942W = abstractC2225m1.mo17942W();
        for (int i = 0; i < mo17942W.f10389a; i++) {
            if (abstractC2225m1.mo17940X(i) == 2 && mo17942W.m18671a(i) != null) {
                m12467v();
                return;
            }
        }
        m12472r();
        if (m12491N()) {
            for (C2134a c2134a : abstractC2225m1.mo17908o()) {
                if (m12503B(c2134a)) {
                    return;
                }
            }
            if (m12502C(this.f16911p)) {
                return;
            }
        }
        m12467v();
    }

    @EnsuresNonNullIf(expression = {"artworkView"}, result = true)
    /* renamed from: N */
    private boolean m12491N() {
        if (this.f16910o) {
            C2469f.m18564h(this.f16900e);
            return true;
        }
        return false;
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: O */
    private boolean m12490O() {
        if (this.f16908m) {
            C2469f.m18564h(this.f16904i);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m12473q(TextureView textureView, int i) {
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
    private void m12472r() {
        View view = this.f16898c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: s */
    private static void m12471s(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4501h0.f17121f));
        imageView.setBackgroundColor(resources.getColor(C4497f0.f17109a));
    }

    /* renamed from: t */
    private static void m12469t(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(C4501h0.f17121f, null));
        imageView.setBackgroundColor(resources.getColor(C4497f0.f17109a, null));
    }

    /* renamed from: v */
    private void m12467v() {
        ImageView imageView = this.f16900e;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f16900e.setVisibility(4);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: x */
    private boolean m12465x(int i) {
        return i == 19 || i == 270 || i == 22 || i == 271 || i == 20 || i == 269 || i == 21 || i == 268 || i == 23;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public boolean m12464y() {
        AbstractC2225m1 abstractC2225m1 = this.f16907l;
        return abstractC2225m1 != null && abstractC2225m1.mo17926f() && this.f16907l.mo17918j();
    }

    /* renamed from: z */
    private void m12463z(boolean z) {
        if ((!m12464y() || !this.f16919x) && m12490O()) {
            boolean z2 = this.f16904i.m12547I() && this.f16904i.getShowTimeoutMs() <= 0;
            boolean m12500E = m12500E();
            if (!z && !z2 && !m12500E) {
                return;
            }
            m12498G(m12500E);
        }
    }

    /* renamed from: A */
    protected void m12504A(float f, AspectRatioFrameLayout aspectRatioFrameLayout, View view) {
        if (aspectRatioFrameLayout != null) {
            if (view instanceof SphericalGLSurfaceView) {
                f = 0.0f;
            }
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* renamed from: F */
    public void m12499F() {
        m12498G(m12500E());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AbstractC2225m1 abstractC2225m1 = this.f16907l;
        if (abstractC2225m1 == null || !abstractC2225m1.mo17926f()) {
            boolean m12465x = m12465x(keyEvent.getKeyCode());
            if ((m12465x && m12490O() && !this.f16904i.m12547I()) || m12468u(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
                m12463z(true);
                return true;
            } else if (!m12465x || !m12490O()) {
                return false;
            } else {
                m12463z(true);
                return false;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public List<C2298d> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f16906k;
        if (frameLayout != null) {
            arrayList.add(new C2298d(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f16904i;
        if (playerControlView != null) {
            arrayList.add(new C2298d(playerControlView, 0));
        }
        return AbstractC2758q.m17209m(arrayList);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ View[] getAdOverlayViews() {
        return C2296b.m19256a(this);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) C2469f.m18563i(this.f16905j, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.f16918w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f16920y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f16917v;
    }

    public Drawable getDefaultArtwork() {
        return this.f16911p;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f16906k;
    }

    public AbstractC2225m1 getPlayer() {
        return this.f16907l;
    }

    public int getResizeMode() {
        C2469f.m18564h(this.f16897b);
        return this.f16897b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f16901f;
    }

    public boolean getUseArtwork() {
        return this.f16910o;
    }

    public boolean getUseController() {
        return this.f16908m;
    }

    public View getVideoSurfaceView() {
        return this.f16899d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m12490O() || this.f16907l == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16895A = true;
            return true;
        } else if (action != 1 || !this.f16895A) {
            return false;
        } else {
            this.f16895A = false;
            performClick();
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m12490O() || this.f16907l == null) {
            return false;
        }
        m12463z(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m12497H();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC4459b abstractC4459b) {
        C2469f.m18564h(this.f16897b);
        this.f16897b.setAspectRatioListener(abstractC4459b);
    }

    public void setControlDispatcher(AbstractC2089j0 abstractC2089j0) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setControlDispatcher(abstractC2089j0);
    }

    public void setControllerAutoShow(boolean z) {
        this.f16918w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f16919x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16920y = z;
        m12495J();
    }

    public void setControllerShowTimeoutMs(int i) {
        C2469f.m18564h(this.f16904i);
        this.f16917v = i;
        if (this.f16904i.m12547I()) {
            m12499F();
        }
    }

    /* renamed from: setControllerVisibilityListener */
    public void m12470x64319424(PlayerControlView.AbstractC4464d abstractC4464d) {
        C2469f.m18564h(this.f16904i);
        PlayerControlView.AbstractC4464d abstractC4464d2 = this.f16909n;
        if (abstractC4464d2 == abstractC4464d) {
            return;
        }
        if (abstractC4464d2 != null) {
            this.f16904i.m12545K(abstractC4464d2);
        }
        this.f16909n = abstractC4464d;
        if (abstractC4464d == null) {
            return;
        }
        this.f16904i.m12507y(abstractC4464d);
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C2469f.m18566f(this.f16903h != null);
        this.f16916u = charSequence;
        m12493L();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f16911p != drawable) {
            this.f16911p = drawable;
            m12492M(false);
        }
    }

    public void setErrorMessageProvider(AbstractC2497o<? super C2456p0> abstractC2497o) {
        if (this.f16915t != abstractC2497o) {
            this.f16915t = abstractC2497o;
            m12493L();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f16913r != z) {
            this.f16913r = z;
            m12492M(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(AbstractC2133k1 abstractC2133k1) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setPlaybackPreparer(abstractC2133k1);
    }

    public void setPlayer(AbstractC2225m1 abstractC2225m1) {
        C2469f.m18566f(Looper.myLooper() == Looper.getMainLooper());
        C2469f.m18571a(abstractC2225m1 == null || abstractC2225m1.mo17950S() == Looper.getMainLooper());
        AbstractC2225m1 abstractC2225m12 = this.f16907l;
        if (abstractC2225m12 == abstractC2225m1) {
            return;
        }
        if (abstractC2225m12 != null) {
            abstractC2225m12.mo17891x(this.f16896a);
            AbstractC2225m1.AbstractC2229d mo17980C = abstractC2225m12.mo17980C();
            if (mo17980C != null) {
                mo17980C.mo17938Y(this.f16896a);
                View view = this.f16899d;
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
                mo17936Z.mo17893w(this.f16896a);
            }
        }
        SubtitleView subtitleView = this.f16901f;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.f16907l = abstractC2225m1;
        if (m12490O()) {
            this.f16904i.setPlayer(abstractC2225m1);
        }
        m12496I();
        m12493L();
        m12492M(true);
        if (abstractC2225m1 == null) {
            m12466w();
            return;
        }
        AbstractC2225m1.AbstractC2229d mo17980C2 = abstractC2225m1.mo17980C();
        if (mo17980C2 != null) {
            View view2 = this.f16899d;
            if (view2 instanceof TextureView) {
                mo17980C2.mo17944V((TextureView) view2);
            } else if (view2 instanceof SphericalGLSurfaceView) {
                ((SphericalGLSurfaceView) view2).setVideoComponent(mo17980C2);
            } else if (view2 instanceof SurfaceView) {
                mo17980C2.mo17895v((SurfaceView) view2);
            }
            mo17980C2.mo17887z(this.f16896a);
        }
        AbstractC2225m1.AbstractC2228c mo17936Z2 = abstractC2225m1.mo17936Z();
        if (mo17936Z2 != null) {
            mo17936Z2.mo17960N(this.f16896a);
            SubtitleView subtitleView2 = this.f16901f;
            if (subtitleView2 != null) {
                subtitleView2.setCues(mo17936Z2.mo17971H());
            }
        }
        abstractC2225m1.mo17899t(this.f16896a);
        m12463z(false);
    }

    public void setRepeatToggleModes(int i) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C2469f.m18564h(this.f16897b);
        this.f16897b.setResizeMode(i);
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setRewindIncrementMs(i);
    }

    public void setShowBuffering(int i) {
        if (this.f16912q != i) {
            this.f16912q = i;
            m12496I();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C2469f.m18564h(this.f16904i);
        this.f16904i.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f16898c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C2469f.m18566f(!z || this.f16900e != null);
        if (this.f16910o != z) {
            this.f16910o = z;
            m12492M(false);
        }
    }

    public void setUseController(boolean z) {
        PlayerControlView playerControlView;
        AbstractC2225m1 abstractC2225m1;
        C2469f.m18566f(!z || this.f16904i != null);
        if (this.f16908m == z) {
            return;
        }
        this.f16908m = z;
        if (!m12490O()) {
            PlayerControlView playerControlView2 = this.f16904i;
            if (playerControlView2 != null) {
                playerControlView2.m12550F();
                playerControlView = this.f16904i;
                abstractC2225m1 = null;
            }
            m12495J();
        }
        playerControlView = this.f16904i;
        abstractC2225m1 = this.f16907l;
        playerControlView.setPlayer(abstractC2225m1);
        m12495J();
    }

    public void setUseSensorRotation(boolean z) {
        if (this.f16914s != z) {
            this.f16914s = z;
            View view = this.f16899d;
            if (!(view instanceof SphericalGLSurfaceView)) {
                return;
            }
            ((SphericalGLSurfaceView) view).setUseSensorRotation(z);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f16899d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    /* renamed from: u */
    public boolean m12468u(KeyEvent keyEvent) {
        return m12490O() && this.f16904i.m12555A(keyEvent);
    }

    /* renamed from: w */
    public void m12466w() {
        PlayerControlView playerControlView = this.f16904i;
        if (playerControlView != null) {
            playerControlView.m12550F();
        }
    }
}
