package com.google.android.exoplayer2.p002ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.RectF;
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

import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p092c9.ImmutableList;
import tencent.p179f0.ContextCompat;
import tencent.p340k6.Cue;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.ControlDispatcher;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.PlaybackPreparer;
import tencent.p679v4.Player;
import tencent.p679v4.Timeline;
import tencent.p681v6.AdOverlayInfo;
import tencent.p681v6.C5817h0;
import tencent.p681v6.C5819i0;
import tencent.p681v6.StyledPlayerControlViewLayoutManager;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ErrorMessageProvider;
import tencent.p804z5.TrackGroupArray;

/* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView */
/* loaded from: classes.dex */
public class StyledPlayerView extends FrameLayout {

    /* renamed from: B */
    public static final /* synthetic */ int f1809B = 0;

    /* renamed from: A */
    public boolean f1810A;

    /* renamed from: a */
    public final View$OnLayoutChangeListenerC0325a f1811a;

    /* renamed from: b */
    public final AspectRatioFrameLayout f1812b;

    /* renamed from: c */
    public final View f1813c;

    /* renamed from: d */
    public final View f1814d;

    /* renamed from: e */
    public final boolean f1815e;

    /* renamed from: f */
    public final ImageView f1816f;

    /* renamed from: g */
    public final SubtitleView f1817g;

    /* renamed from: h */
    public final View f1818h;

    /* renamed from: i */
    public final TextView f1819i;

    /* renamed from: j */
    public final StyledPlayerControlView f1820j;

    /* renamed from: k */
    public final FrameLayout f1821k;

    /* renamed from: l */
    public final FrameLayout f1822l;

    /* renamed from: m */
    public Player f1823m;

    /* renamed from: n */
    public boolean f1824n;

    /* renamed from: o */
    public StyledPlayerControlView.AbstractC0324m f1825o;

    /* renamed from: p */
    public boolean f1826p;

    /* renamed from: q */
    public Drawable f1827q;

    /* renamed from: r */
    public int f1828r;

    /* renamed from: s */
    public boolean f1829s;

    /* renamed from: t */
    public ErrorMessageProvider<? super ExoPlaybackException> f1830t;

    /* renamed from: u */
    public CharSequence f1831u;

    /* renamed from: v */
    public int f1832v;

    /* renamed from: w */
    public boolean f1833w;

    /* renamed from: x */
    public boolean f1834x;

    /* renamed from: y */
    public boolean f1835y;

    /* renamed from: z */
    public int f1836z;

    /* renamed from: com.google.android.exoplayer2.ui.StyledPlayerView$a */
    /* loaded from: classes.dex */
    public final class View$OnLayoutChangeListenerC0325a implements Player.AbstractC5753e, View.OnLayoutChangeListener, View.OnClickListener, StyledPlayerControlView.AbstractC0324m {

        /* renamed from: a */
        public final Timeline.C5790b f1837a = new Timeline.C5790b();

        /* renamed from: b */
        public Object f1838b;

        public View$OnLayoutChangeListenerC0325a() {
        }

        @Override // com.google.android.exoplayer2.p002ui.StyledPlayerControlView.AbstractC0324m
        /* renamed from: a */
        public void mo11924a(int i) {
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            int i2 = StyledPlayerView.f1809B;
            styledPlayerView.m11928l();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            int i = StyledPlayerView.f1809B;
            styledPlayerView.m11930j();
        }

        @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p340k6.TextOutput
        public void onCues(List<Cue> list) {
            SubtitleView subtitleView = StyledPlayerView.this.f1817g;
            if (subtitleView != null) {
                subtitleView.setCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            StyledPlayerView.m11939a((TextureView) view, StyledPlayerView.this.f1836z);
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPlayWhenReadyChanged(boolean z, int i) {
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            int i2 = StyledPlayerView.f1809B;
            styledPlayerView.m11929k();
            StyledPlayerView styledPlayerView2 = StyledPlayerView.this;
            if (!styledPlayerView2.m11935e() || !styledPlayerView2.f1834x) {
                styledPlayerView2.m11934f(false);
            } else {
                styledPlayerView2.m11936d();
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPlaybackStateChanged(int i) {
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            int i2 = StyledPlayerView.f1809B;
            styledPlayerView.m11929k();
            StyledPlayerView.this.m11927m();
            StyledPlayerView styledPlayerView2 = StyledPlayerView.this;
            if (!styledPlayerView2.m11935e() || !styledPlayerView2.f1834x) {
                styledPlayerView2.m11934f(false);
            } else {
                styledPlayerView2.m11936d();
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPositionDiscontinuity(Player.C5754f fVar, Player.C5754f fVar2, int i) {
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            int i2 = StyledPlayerView.f1809B;
            if (styledPlayerView.m11935e()) {
                StyledPlayerView styledPlayerView2 = StyledPlayerView.this;
                if (styledPlayerView2.f1834x) {
                    styledPlayerView2.m11936d();
                }
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
        public void onRenderedFirstFrame() {
            View view = StyledPlayerView.this.f1813c;
            if (view != null) {
                view.setVisibility(4);
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onTracksChanged(TrackGroupArray r0Var, TrackSelectionArray kVar) {
            Player o1Var = StyledPlayerView.this.f1823m;
            Objects.requireNonNull(o1Var);
            Timeline J = o1Var.mo2637J();
            if (J.m2566q()) {
                this.f1838b = null;
            } else if (!o1Var.mo2639H().m235b()) {
                this.f1838b = J.mo195g(o1Var.mo2594t(), this.f1837a, true).f22263b;
            } else {
                Object obj = this.f1838b;
                if (obj != null) {
                    int b = J.mo196b(obj);
                    if (b != -1) {
                        if (o1Var.mo2632O() == J.m2571f(b, this.f1837a).f22264c) {
                            return;
                        }
                    }
                    this.f1838b = null;
                }
            }
            StyledPlayerView.this.m11926n(false);
        }

        @Override // tencent.p805z6.VideoListener
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            StyledPlayerView styledPlayerView = StyledPlayerView.this;
            View view = styledPlayerView.f1814d;
            if (view instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (styledPlayerView.f1836z != 0) {
                    view.removeOnLayoutChangeListener(this);
                }
                StyledPlayerView styledPlayerView2 = StyledPlayerView.this;
                styledPlayerView2.f1836z = i3;
                if (i3 != 0) {
                    styledPlayerView2.f1814d.addOnLayoutChangeListener(this);
                }
                StyledPlayerView styledPlayerView3 = StyledPlayerView.this;
                StyledPlayerView.m11939a((TextureView) styledPlayerView3.f1814d, styledPlayerView3.f1836z);
            }
            StyledPlayerView styledPlayerView4 = StyledPlayerView.this;
            AspectRatioFrameLayout aspectRatioFrameLayout = styledPlayerView4.f1812b;
            if (styledPlayerView4.f1815e) {
                f2 = 0.0f;
            }
            if (aspectRatioFrameLayout != null) {
                aspectRatioFrameLayout.setAspectRatio(f2);
            }
        }
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static void m11939a(TextureView textureView, int i) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (!(width == 0.0f || height == 0.0f || i == 0)) {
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

    /* renamed from: b */
    public final void m11938b() {
        View view = this.f1813c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: c */
    public final void m11937c() {
        ImageView imageView = this.f1816f;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f1816f.setVisibility(4);
        }
    }

    /* renamed from: d */
    public void m11936d() {
        StyledPlayerControlView styledPlayerControlView = this.f1820j;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.m11960g();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player o1Var = this.f1823m;
        if (o1Var != null && o1Var.mo2607h()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        if (!z || !m11925o() || this.f1820j.m11959h()) {
            if ((m11925o() && this.f1820j.m11965b(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
                m11934f(true);
            } else if (!z || !m11925o()) {
                return false;
            } else {
                m11934f(true);
                return false;
            }
        } else {
            m11934f(true);
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m11935e() {
        Player o1Var = this.f1823m;
        return o1Var != null && o1Var.mo2607h() && this.f1823m.mo2598p();
    }

    /* renamed from: f */
    public final void m11934f(boolean z) {
        if ((!m11935e() || !this.f1834x) && m11925o()) {
            boolean z2 = this.f1820j.m11959h() && this.f1820j.getShowTimeoutMs() <= 0;
            boolean h = m11932h();
            if (z || z2 || h) {
                m11931i(h);
            }
        }
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: g */
    public final boolean m11933g(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f = intrinsicWidth / intrinsicHeight;
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f1812b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f);
                }
                this.f1816f.setImageDrawable(drawable);
                this.f1816f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f1822l;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.f1820j;
        if (styledPlayerControlView != null) {
            arrayList.add(new AdOverlayInfo(styledPlayerControlView, 0));
        }
        return ImmutableList.m9427r(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f1821k;
        C5817h0.m2416w(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.f1833w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f1835y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f1832v;
    }

    public Drawable getDefaultArtwork() {
        return this.f1827q;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f1822l;
    }

    public Player getPlayer() {
        return this.f1823m;
    }

    public int getResizeMode() {
        C5817h0.m2418v(this.f1812b);
        return this.f1812b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f1817g;
    }

    public boolean getUseArtwork() {
        return this.f1826p;
    }

    public boolean getUseController() {
        return this.f1824n;
    }

    public View getVideoSurfaceView() {
        return this.f1814d;
    }

    /* renamed from: h */
    public final boolean m11932h() {
        Player o1Var = this.f1823m;
        if (o1Var == null) {
            return true;
        }
        int r = o1Var.mo2596r();
        if (this.f1833w && !this.f1823m.mo2637J().m2566q()) {
            if (r == 1 || r == 4) {
                return true;
            }
            Player o1Var2 = this.f1823m;
            Objects.requireNonNull(o1Var2);
            if (!o1Var2.mo2598p()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m11931i(boolean z) {
        if (m11925o()) {
            this.f1820j.setShowTimeoutMs(z ? 0 : this.f1832v);
            StyledPlayerControlViewLayoutManager k0Var = this.f1820j.f1781v0;
            if (!k0Var.f22387a.m11958i()) {
                k0Var.f22387a.setVisibility(0);
                k0Var.f22387a.m11957j();
                View view = k0Var.f22387a.f1746e;
                if (view != null) {
                    view.requestFocus();
                }
            }
            k0Var.m2396l();
        }
    }

    /* renamed from: j */
    public final boolean m11930j() {
        if (m11925o() && this.f1823m != null) {
            if (!this.f1820j.m11959h()) {
                m11934f(true);
                return true;
            } else if (this.f1835y) {
                this.f1820j.m11960g();
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final void m11929k() {
        int i;
        if (this.f1818h != null) {
            Player o1Var = this.f1823m;
            boolean z = true;
            int i2 = 0;
            if (o1Var == null || o1Var.mo2596r() != 2 || ((i = this.f1828r) != 2 && (i != 1 || !this.f1823m.mo2598p()))) {
                z = false;
            }
            View view = this.f1818h;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* renamed from: l */
    public final void m11928l() {
        StyledPlayerControlView styledPlayerControlView = this.f1820j;
        String str = null;
        if (styledPlayerControlView == null || !this.f1824n) {
            setContentDescription(null);
        } else if (styledPlayerControlView.m11959h()) {
            if (this.f1835y) {
                str = getResources().getString(R.string.exo_controls_hide);
            }
            setContentDescription(str);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    /* renamed from: m */
    public final void m11927m() {
        ErrorMessageProvider<? super ExoPlaybackException> oVar;
        TextView textView = this.f1819i;
        if (textView != null) {
            CharSequence charSequence = this.f1831u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f1819i.setVisibility(0);
                return;
            }
            Player o1Var = this.f1823m;
            ExoPlaybackException f = o1Var != null ? o1Var.mo2611f() : null;
            if (f == null || (oVar = this.f1830t) == null) {
                this.f1819i.setVisibility(8);
                return;
            }
            this.f1819i.setText((CharSequence) oVar.m602a(f).second);
            this.f1819i.setVisibility(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008c, code lost:
        continue;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m11926n(boolean r10) {
        /*
            r9 = this;
            tencent.v4.o1 r0 = r9.f1823m
            if (r0 == 0) goto L9c
            tencent.z5.r0 r1 = r0.mo2639H()
            boolean r1 = r1.m235b()
            if (r1 == 0) goto L10
            goto L9c
        L10:
            if (r10 == 0) goto L19
            boolean r10 = r9.f1829s
            if (r10 != 0) goto L19
            r9.m11938b()
        L19:
            tencent.u6.k r10 = r0.mo2630Q()
            r1 = 2
            boolean r10 = tencent.p676v1.C5708a.m2902c0(r10, r1)
            if (r10 == 0) goto L28
            r9.m11937c()
            return
        L28:
            r9.m11938b()
            boolean r10 = r9.f1826p
            r1 = 0
            if (r10 == 0) goto L37
            android.widget.ImageView r10 = r9.f1816f
            tencent.p681v6.C5817h0.m2418v(r10)
            r10 = 1
            goto L38
        L37:
            r10 = r1
        L38:
            if (r10 == 0) goto L98
            java.util.List r10 = r0.mo2595s()
            java.util.Iterator r10 = r10.iterator()
        L42:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r10.next()
            tencent.q5.a r0 = (tencent.p525q5.Metadata) r0
            r2 = -1
            r3 = r1
            r5 = r3
            r4 = r2
        L52:
            tencent.q5.a$b[] r6 = r0.f17734a
            int r7 = r6.length
            if (r3 >= r7) goto L8c
            r6 = r6[r3]
            boolean r7 = r6 instanceof tencent.p680v5.ApicFrame
            if (r7 == 0) goto L64
            tencent.v5.b r6 = (tencent.p680v5.ApicFrame) r6
            byte[] r7 = r6.f22294e
            int r6 = r6.f22293d
            goto L6e
        L64:
            boolean r7 = r6 instanceof tencent.p618t5.PictureFrame
            if (r7 == 0) goto L89
            tencent.t5.a r6 = (tencent.p618t5.PictureFrame) r6
            byte[] r7 = r6.f20461h
            int r6 = r6.f20454a
        L6e:
            r8 = 3
            if (r4 == r2) goto L73
            if (r6 != r8) goto L89
        L73:
            int r4 = r7.length
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeByteArray(r7, r1, r4)
            android.graphics.drawable.BitmapDrawable r5 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r7 = r9.getResources()
            r5.<init>(r7, r4)
            boolean r5 = r9.m11933g(r5)
            if (r6 != r8) goto L88
            goto L8c
        L88:
            r4 = r6
        L89:
            int r3 = r3 + 1
            goto L52
        L8c:
            if (r5 == 0) goto L42
            return
        L8f:
            android.graphics.drawable.Drawable r10 = r9.f1827q
            boolean r10 = r9.m11933g(r10)
            if (r10 == 0) goto L98
            return
        L98:
            r9.m11937c()
            return
        L9c:
            boolean r10 = r9.f1829s
            if (r10 != 0) goto La6
            r9.m11937c()
            r9.m11938b()
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.StyledPlayerView.m11926n(boolean):void");
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: o */
    public final boolean m11925o() {
        if (!this.f1824n) {
            return false;
        }
        C5817h0.m2418v(this.f1820j);
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m11925o() || this.f1823m == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f1810A = true;
            return true;
        } else if (action != 1 || !this.f1810A) {
            return false;
        } else {
            this.f1810A = false;
            return performClick();
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m11925o() || this.f1823m == null) {
            return false;
        }
        m11934f(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m11930j();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC0305b bVar) {
        C5817h0.m2418v(this.f1812b);
        this.f1812b.setAspectRatioListener(bVar);
    }

    public void setControlDispatcher(ControlDispatcher l0Var) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setControlDispatcher(l0Var);
    }

    public void setControllerAutoShow(boolean z) {
        this.f1833w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f1834x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1835y = z;
        m11928l();
    }

    public void setControllerOnFullScreenModeChangedListener(StyledPlayerControlView.AbstractC0315d dVar) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setOnFullScreenModeChangedListener(dVar);
    }

    public void setControllerShowTimeoutMs(int i) {
        C5817h0.m2418v(this.f1820j);
        this.f1832v = i;
        if (this.f1820j.m11959h()) {
            m11931i(m11932h());
        }
    }

    public void setControllerVisibilityListener(StyledPlayerControlView.AbstractC0324m mVar) {
        C5817h0.m2418v(this.f1820j);
        StyledPlayerControlView.AbstractC0324m mVar2 = this.f1825o;
        if (mVar2 != mVar) {
            if (mVar2 != null) {
                this.f1820j.f1740b.remove(mVar2);
            }
            this.f1825o = mVar;
            if (mVar != null) {
                StyledPlayerControlView styledPlayerControlView = this.f1820j;
                Objects.requireNonNull(styledPlayerControlView);
                styledPlayerControlView.f1740b.add(mVar);
            }
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C5817h0.m2426r(this.f1819i != null);
        this.f1831u = charSequence;
        m11927m();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f1827q != drawable) {
            this.f1827q = drawable;
            m11926n(false);
        }
    }

    public void setErrorMessageProvider(ErrorMessageProvider<? super ExoPlaybackException> oVar) {
        if (this.f1830t != oVar) {
            this.f1830t = oVar;
            m11927m();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f1829s != z) {
            this.f1829s = z;
            m11926n(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(PlaybackPreparer n1Var) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setPlaybackPreparer(n1Var);
    }

    public void setPlayer(Player o1Var) {
        C5817h0.m2426r(Looper.myLooper() == Looper.getMainLooper());
        C5817h0.m2460f(o1Var == null || o1Var.mo2636K() == Looper.getMainLooper());
        Player o1Var2 = this.f1823m;
        if (o1Var2 != o1Var) {
            if (o1Var2 != null) {
                o1Var2.mo2591x(this.f1811a);
                View view = this.f1814d;
                if (view instanceof TextureView) {
                    o1Var2.mo2592w((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    o1Var2.mo2641F((SurfaceView) view);
                }
            }
            SubtitleView subtitleView = this.f1817g;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            this.f1823m = o1Var;
            if (m11925o()) {
                this.f1820j.setPlayer(o1Var);
            }
            m11929k();
            m11927m();
            m11926n(true);
            if (o1Var != null) {
                if (o1Var.mo2763z(21)) {
                    View view2 = this.f1814d;
                    if (view2 instanceof TextureView) {
                        o1Var.mo2631P((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        o1Var.mo2642E((SurfaceView) view2);
                    }
                }
                if (this.f1817g != null && o1Var.mo2763z(22)) {
                    this.f1817g.setCues(o1Var.mo2593u());
                }
                o1Var.mo2603j(this.f1811a);
                m11934f(false);
                return;
            }
            m11936d();
        }
    }

    public void setRepeatToggleModes(int i) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C5817h0.m2418v(this.f1812b);
        this.f1812b.setResizeMode(i);
    }

    public void setShowBuffering(int i) {
        if (this.f1828r != i) {
            this.f1828r = i;
            m11929k();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        C5817h0.m2418v(this.f1820j);
        this.f1820j.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f1813c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C5817h0.m2426r(!z || this.f1816f != null);
        if (this.f1826p != z) {
            this.f1826p = z;
            m11926n(false);
        }
    }

    public void setUseController(boolean z) {
        C5817h0.m2426r(!z || this.f1820j != null);
        if (this.f1824n != z) {
            this.f1824n = z;
            if (m11925o()) {
                this.f1820j.setPlayer(this.f1823m);
            } else {
                StyledPlayerControlView styledPlayerControlView = this.f1820j;
                if (styledPlayerControlView != null) {
                    styledPlayerControlView.m11960g();
                    this.f1820j.setPlayer(null);
                }
            }
            m11928l();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f1814d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public StyledPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        boolean z5;
        int i7;
        boolean z6;
        boolean z7;
        int i8;
        View$OnLayoutChangeListenerC0325a aVar = new View$OnLayoutChangeListenerC0325a();
        this.f1811a = aVar;
        if (isInEditMode()) {
            this.f1812b = null;
            this.f1813c = null;
            this.f1814d = null;
            this.f1815e = false;
            this.f1816f = null;
            this.f1817g = null;
            this.f1818h = null;
            this.f1819i = null;
            this.f1820j = null;
            this.f1821k = null;
            this.f1822l = null;
            ImageView imageView = new ImageView(context);
            if (C6958m0.f26345a >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(resources.getDrawable(R.drawable.exo_edit_mode_logo, null));
                imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(resources2.getDrawable(R.drawable.exo_edit_mode_logo));
                imageView.setBackgroundColor(resources2.getColor(R.color.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        int i9 = R.layout.exo_styled_player_view;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5819i0.f22372f, 0, 0);
            try {
                boolean hasValue = obtainStyledAttributes.hasValue(29);
                int color = obtainStyledAttributes.getColor(29, 0);
                int resourceId = obtainStyledAttributes.getResourceId(15, R.layout.exo_styled_player_view);
                boolean z8 = obtainStyledAttributes.getBoolean(34, true);
                int resourceId2 = obtainStyledAttributes.getResourceId(8, 0);
                boolean z9 = obtainStyledAttributes.getBoolean(35, true);
                int i10 = obtainStyledAttributes.getInt(30, 1);
                int i11 = obtainStyledAttributes.getInt(17, 0);
                int i12 = obtainStyledAttributes.getInt(27, 5000);
                boolean z10 = obtainStyledAttributes.getBoolean(11, true);
                boolean z11 = obtainStyledAttributes.getBoolean(3, true);
                int integer = obtainStyledAttributes.getInteger(24, 0);
                this.f1829s = obtainStyledAttributes.getBoolean(12, this.f1829s);
                boolean z12 = obtainStyledAttributes.getBoolean(10, true);
                obtainStyledAttributes.recycle();
                i5 = i11;
                i6 = resourceId2;
                z2 = z8;
                z3 = hasValue;
                i3 = color;
                i4 = integer;
                z6 = z12;
                i9 = resourceId;
                i2 = i12;
                z5 = z10;
                i7 = i10;
                z = z9;
                z4 = z11;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = 5000;
            z6 = true;
            i7 = 1;
            z5 = true;
            z4 = true;
            z2 = true;
            z = true;
            i6 = 0;
            i5 = 0;
            i4 = 0;
            i3 = 0;
            z3 = false;
        }
        LayoutInflater.from(context).inflate(i9, this);
        setDescendantFocusability(NeuQuant.alpharadbias);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.f1812b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i5);
        }
        View findViewById = findViewById(R.id.exo_shutter);
        this.f1813c = findViewById;
        if (findViewById != null && z3) {
            findViewById.setBackgroundColor(i3);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            this.f1814d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i7 == 2) {
                this.f1814d = new TextureView(context);
            } else if (i7 == 3) {
                this.f1814d = new SphericalGLSurfaceView(context);
                z7 = true;
                this.f1814d.setLayoutParams(layoutParams);
                this.f1814d.setOnClickListener(aVar);
                this.f1814d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f1814d, 0);
            } else if (i7 != 4) {
                this.f1814d = new SurfaceView(context);
            } else {
                this.f1814d = new VideoDecoderGLSurfaceView(context);
            }
            z7 = false;
            this.f1814d.setLayoutParams(layoutParams);
            this.f1814d.setOnClickListener(aVar);
            this.f1814d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f1814d, 0);
        }
        this.f1815e = z7;
        this.f1821k = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.f1822l = (FrameLayout) findViewById(R.id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f1816f = imageView2;
        this.f1826p = z2 && imageView2 != null;
        if (i6 != 0) {
            Context context2 = getContext();
            Object obj = ContextCompat.f8603a;
            this.f1827q = context2.getDrawable(i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.f1817g = subtitleView;
        if (subtitleView != null) {
            subtitleView.m11923a();
            subtitleView.m11922b();
        }
        View findViewById2 = findViewById(R.id.exo_buffering);
        this.f1818h = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f1828r = i4;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.f1819i = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(R.id.exo_controller);
        View findViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (styledPlayerControlView != null) {
            this.f1820j = styledPlayerControlView;
            i8 = 0;
        } else if (findViewById3 != null) {
            i8 = 0;
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.f1820j = styledPlayerControlView2;
            styledPlayerControlView2.setId(R.id.exo_controller);
            styledPlayerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(styledPlayerControlView2, indexOfChild);
        } else {
            i8 = 0;
            this.f1820j = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.f1820j;
        this.f1832v = styledPlayerControlView3 != null ? i2 : i8;
        this.f1835y = z5;
        this.f1833w = z4;
        this.f1834x = z6;
        this.f1824n = (!z || styledPlayerControlView3 == null) ? i8 : 1;
        if (styledPlayerControlView3 != null) {
            StyledPlayerControlViewLayoutManager k0Var = styledPlayerControlView3.f1781v0;
            int i13 = k0Var.f22412z;
            if (!(i13 == 3 || i13 == 2)) {
                k0Var.m2401g();
                k0Var.m2398j(2);
            }
            StyledPlayerControlView styledPlayerControlView4 = this.f1820j;
            Objects.requireNonNull(styledPlayerControlView4);
            styledPlayerControlView4.f1740b.add(aVar);
        }
        m11928l();
    }
}
