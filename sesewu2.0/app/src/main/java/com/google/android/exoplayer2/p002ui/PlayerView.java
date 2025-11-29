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
import java.util.Iterator;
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
import tencent.p774y6.C6958m0;
import tencent.p774y6.ErrorMessageProvider;
import tencent.p804z5.TrackGroupArray;

/* renamed from: com.google.android.exoplayer2.ui.PlayerView */
/* loaded from: classes.dex */
public class PlayerView extends FrameLayout {

    /* renamed from: B */
    public static final /* synthetic */ int f1681B = 0;

    /* renamed from: A */
    public boolean f1682A;

    /* renamed from: a */
    public final View$OnLayoutChangeListenerC0311a f1683a;

    /* renamed from: b */
    public final AspectRatioFrameLayout f1684b;

    /* renamed from: c */
    public final View f1685c;

    /* renamed from: d */
    public final View f1686d;

    /* renamed from: e */
    public final boolean f1687e;

    /* renamed from: f */
    public final ImageView f1688f;

    /* renamed from: g */
    public final SubtitleView f1689g;

    /* renamed from: h */
    public final View f1690h;

    /* renamed from: i */
    public final TextView f1691i;

    /* renamed from: j */
    public final PlayerControlView f1692j;

    /* renamed from: k */
    public final FrameLayout f1693k;

    /* renamed from: l */
    public final FrameLayout f1694l;

    /* renamed from: m */
    public Player f1695m;

    /* renamed from: n */
    public boolean f1696n;

    /* renamed from: o */
    public PlayerControlView.AbstractC0310d f1697o;

    /* renamed from: p */
    public boolean f1698p;

    /* renamed from: q */
    public Drawable f1699q;

    /* renamed from: r */
    public int f1700r;

    /* renamed from: s */
    public boolean f1701s;

    /* renamed from: t */
    public ErrorMessageProvider<? super ExoPlaybackException> f1702t;

    /* renamed from: u */
    public CharSequence f1703u;

    /* renamed from: v */
    public int f1704v;

    /* renamed from: w */
    public boolean f1705w;

    /* renamed from: x */
    public boolean f1706x;

    /* renamed from: y */
    public boolean f1707y;

    /* renamed from: z */
    public int f1708z;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerView$a */
    /* loaded from: classes.dex */
    public final class View$OnLayoutChangeListenerC0311a implements Player.AbstractC5753e, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.AbstractC0310d {

        /* renamed from: a */
        public final Timeline.C5790b f1709a = new Timeline.C5790b();

        /* renamed from: b */
        public Object f1710b;

        public View$OnLayoutChangeListenerC0311a() {
        }

        @Override // com.google.android.exoplayer2.p002ui.PlayerControlView.AbstractC0310d
        /* renamed from: a */
        public void mo11967a(int i) {
            PlayerView playerView = PlayerView.this;
            int i2 = PlayerView.f1681B;
            playerView.m11971l();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView playerView = PlayerView.this;
            int i = PlayerView.f1681B;
            playerView.m11973j();
        }

        @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p340k6.TextOutput
        public void onCues(List<Cue> list) {
            SubtitleView subtitleView = PlayerView.this.f1689g;
            if (subtitleView != null) {
                subtitleView.setCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            PlayerView.m11982a((TextureView) view, PlayerView.this.f1708z);
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPlayWhenReadyChanged(boolean z, int i) {
            PlayerView playerView = PlayerView.this;
            int i2 = PlayerView.f1681B;
            playerView.m11972k();
            PlayerView playerView2 = PlayerView.this;
            if (!playerView2.m11978e() || !playerView2.f1706x) {
                playerView2.m11977f(false);
            } else {
                playerView2.m11979d();
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPlaybackStateChanged(int i) {
            PlayerView playerView = PlayerView.this;
            int i2 = PlayerView.f1681B;
            playerView.m11972k();
            PlayerView.this.m11970m();
            PlayerView playerView2 = PlayerView.this;
            if (!playerView2.m11978e() || !playerView2.f1706x) {
                playerView2.m11977f(false);
            } else {
                playerView2.m11979d();
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPositionDiscontinuity(Player.C5754f fVar, Player.C5754f fVar2, int i) {
            PlayerView playerView = PlayerView.this;
            int i2 = PlayerView.f1681B;
            if (playerView.m11978e()) {
                PlayerView playerView2 = PlayerView.this;
                if (playerView2.f1706x) {
                    playerView2.m11979d();
                }
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
        public void onRenderedFirstFrame() {
            View view = PlayerView.this.f1685c;
            if (view != null) {
                view.setVisibility(4);
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onTracksChanged(TrackGroupArray r0Var, TrackSelectionArray kVar) {
            Player o1Var = PlayerView.this.f1695m;
            Objects.requireNonNull(o1Var);
            Timeline J = o1Var.mo2637J();
            if (J.m2566q()) {
                this.f1710b = null;
            } else if (!o1Var.mo2639H().m235b()) {
                this.f1710b = J.mo195g(o1Var.mo2594t(), this.f1709a, true).f22263b;
            } else {
                Object obj = this.f1710b;
                if (obj != null) {
                    int b = J.mo196b(obj);
                    if (b != -1) {
                        if (o1Var.mo2632O() == J.m2571f(b, this.f1709a).f22264c) {
                            return;
                        }
                    }
                    this.f1710b = null;
                }
            }
            PlayerView.this.m11969n(false);
        }

        @Override // tencent.p805z6.VideoListener
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            float f2 = (i2 == 0 || i == 0) ? 1.0f : (i * f) / i2;
            PlayerView playerView = PlayerView.this;
            View view = playerView.f1686d;
            if (view instanceof TextureView) {
                if (i3 == 90 || i3 == 270) {
                    f2 = 1.0f / f2;
                }
                if (playerView.f1708z != 0) {
                    view.removeOnLayoutChangeListener(this);
                }
                PlayerView playerView2 = PlayerView.this;
                playerView2.f1708z = i3;
                if (i3 != 0) {
                    playerView2.f1686d.addOnLayoutChangeListener(this);
                }
                PlayerView playerView3 = PlayerView.this;
                PlayerView.m11982a((TextureView) playerView3.f1686d, playerView3.f1708z);
            }
            PlayerView playerView4 = PlayerView.this;
            AspectRatioFrameLayout aspectRatioFrameLayout = playerView4.f1684b;
            if (playerView4.f1687e) {
                f2 = 0.0f;
            }
            if (aspectRatioFrameLayout != null) {
                aspectRatioFrameLayout.setAspectRatio(f2);
            }
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static void m11982a(TextureView textureView, int i) {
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
    public final void m11981b() {
        View view = this.f1685c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* renamed from: c */
    public final void m11980c() {
        ImageView imageView = this.f1688f;
        if (imageView != null) {
            imageView.setImageResource(17170445);
            this.f1688f.setVisibility(4);
        }
    }

    /* renamed from: d */
    public void m11979d() {
        PlayerControlView playerControlView = this.f1692j;
        if (playerControlView != null) {
            playerControlView.m11996c();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Player o1Var = this.f1695m;
        if (o1Var != null && o1Var.mo2607h()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        if (!z || !m11968o() || this.f1692j.m11994e()) {
            if ((m11968o() && this.f1692j.m11998a(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
                m11977f(true);
            } else if (!z || !m11968o()) {
                return false;
            } else {
                m11977f(true);
                return false;
            }
        } else {
            m11977f(true);
        }
        return true;
    }

    /* renamed from: e */
    public final boolean m11978e() {
        Player o1Var = this.f1695m;
        return o1Var != null && o1Var.mo2607h() && this.f1695m.mo2598p();
    }

    /* renamed from: f */
    public final void m11977f(boolean z) {
        if ((!m11978e() || !this.f1706x) && m11968o()) {
            boolean z2 = this.f1692j.m11994e() && this.f1692j.getShowTimeoutMs() <= 0;
            boolean h = m11975h();
            if (z || z2 || h) {
                m11974i(h);
            }
        }
    }

    @RequiresNonNull({"artworkView"})
    /* renamed from: g */
    public final boolean m11976g(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f = intrinsicWidth / intrinsicHeight;
                AspectRatioFrameLayout aspectRatioFrameLayout = this.f1684b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f);
                }
                this.f1688f.setImageDrawable(drawable);
                this.f1688f.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public List<AdOverlayInfo> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.f1694l;
        if (frameLayout != null) {
            arrayList.add(new AdOverlayInfo(frameLayout, 3, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.f1692j;
        if (playerControlView != null) {
            arrayList.add(new AdOverlayInfo(playerControlView, 0));
        }
        return ImmutableList.m9427r(arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.f1693k;
        C5817h0.m2416w(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.f1705w;
    }

    public boolean getControllerHideOnTouch() {
        return this.f1707y;
    }

    public int getControllerShowTimeoutMs() {
        return this.f1704v;
    }

    public Drawable getDefaultArtwork() {
        return this.f1699q;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.f1694l;
    }

    public Player getPlayer() {
        return this.f1695m;
    }

    public int getResizeMode() {
        C5817h0.m2418v(this.f1684b);
        return this.f1684b.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.f1689g;
    }

    public boolean getUseArtwork() {
        return this.f1698p;
    }

    public boolean getUseController() {
        return this.f1696n;
    }

    public View getVideoSurfaceView() {
        return this.f1686d;
    }

    /* renamed from: h */
    public final boolean m11975h() {
        Player o1Var = this.f1695m;
        if (o1Var == null) {
            return true;
        }
        int r = o1Var.mo2596r();
        return this.f1705w && (r == 1 || r == 4 || !this.f1695m.mo2598p());
    }

    /* renamed from: i */
    public final void m11974i(boolean z) {
        if (m11968o()) {
            this.f1692j.setShowTimeoutMs(z ? 0 : this.f1704v);
            PlayerControlView playerControlView = this.f1692j;
            if (!playerControlView.m11994e()) {
                playerControlView.setVisibility(0);
                Iterator<PlayerControlView.AbstractC0310d> it = playerControlView.f1642b.iterator();
                while (it.hasNext()) {
                    it.next().mo11967a(playerControlView.getVisibility());
                }
                playerControlView.m11991h();
                playerControlView.m11993f();
            }
            playerControlView.m11995d();
        }
    }

    /* renamed from: j */
    public final boolean m11973j() {
        if (!m11968o() || this.f1695m == null) {
            return false;
        }
        if (!this.f1692j.m11994e()) {
            m11977f(true);
        } else if (this.f1707y) {
            this.f1692j.m11996c();
        }
        return true;
    }

    /* renamed from: k */
    public final void m11972k() {
        int i;
        if (this.f1690h != null) {
            Player o1Var = this.f1695m;
            boolean z = true;
            int i2 = 0;
            if (o1Var == null || o1Var.mo2596r() != 2 || ((i = this.f1700r) != 2 && (i != 1 || !this.f1695m.mo2598p()))) {
                z = false;
            }
            View view = this.f1690h;
            if (!z) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* renamed from: l */
    public final void m11971l() {
        PlayerControlView playerControlView = this.f1692j;
        String str = null;
        if (playerControlView == null || !this.f1696n) {
            setContentDescription(null);
        } else if (playerControlView.getVisibility() == 0) {
            if (this.f1707y) {
                str = getResources().getString(R.string.exo_controls_hide);
            }
            setContentDescription(str);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    /* renamed from: m */
    public final void m11970m() {
        ErrorMessageProvider<? super ExoPlaybackException> oVar;
        TextView textView = this.f1691i;
        if (textView != null) {
            CharSequence charSequence = this.f1703u;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.f1691i.setVisibility(0);
                return;
            }
            Player o1Var = this.f1695m;
            ExoPlaybackException f = o1Var != null ? o1Var.mo2611f() : null;
            if (f == null || (oVar = this.f1702t) == null) {
                this.f1691i.setVisibility(8);
                return;
            }
            this.f1691i.setText((CharSequence) oVar.m602a(f).second);
            this.f1691i.setVisibility(0);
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
    public final void m11969n(boolean r10) {
        /*
            r9 = this;
            tencent.v4.o1 r0 = r9.f1695m
            if (r0 == 0) goto L9c
            tencent.z5.r0 r1 = r0.mo2639H()
            boolean r1 = r1.m235b()
            if (r1 == 0) goto L10
            goto L9c
        L10:
            if (r10 == 0) goto L19
            boolean r10 = r9.f1701s
            if (r10 != 0) goto L19
            r9.m11981b()
        L19:
            tencent.u6.k r10 = r0.mo2630Q()
            r1 = 2
            boolean r10 = tencent.p676v1.C5708a.m2902c0(r10, r1)
            if (r10 == 0) goto L28
            r9.m11980c()
            return
        L28:
            r9.m11981b()
            boolean r10 = r9.f1698p
            r1 = 0
            if (r10 == 0) goto L37
            android.widget.ImageView r10 = r9.f1688f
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
            boolean r5 = r9.m11976g(r5)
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
            android.graphics.drawable.Drawable r10 = r9.f1699q
            boolean r10 = r9.m11976g(r10)
            if (r10 == 0) goto L98
            return
        L98:
            r9.m11980c()
            return
        L9c:
            boolean r10 = r9.f1701s
            if (r10 != 0) goto La6
            r9.m11980c()
            r9.m11981b()
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.p002ui.PlayerView.m11969n(boolean):void");
    }

    @EnsuresNonNullIf(expression = {"controller"}, result = true)
    /* renamed from: o */
    public final boolean m11968o() {
        if (!this.f1696n) {
            return false;
        }
        C5817h0.m2418v(this.f1692j);
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m11968o() || this.f1695m == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f1682A = true;
            return true;
        } else if (action != 1 || !this.f1682A) {
            return false;
        } else {
            this.f1682A = false;
            performClick();
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m11968o() || this.f1695m == null) {
            return false;
        }
        m11977f(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return m11973j();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AbstractC0305b bVar) {
        C5817h0.m2418v(this.f1684b);
        this.f1684b.setAspectRatioListener(bVar);
    }

    public void setControlDispatcher(ControlDispatcher l0Var) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setControlDispatcher(l0Var);
    }

    public void setControllerAutoShow(boolean z) {
        this.f1705w = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.f1706x = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1707y = z;
        m11971l();
    }

    public void setControllerShowTimeoutMs(int i) {
        C5817h0.m2418v(this.f1692j);
        this.f1704v = i;
        if (this.f1692j.m11994e()) {
            m11974i(m11975h());
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.AbstractC0310d dVar) {
        C5817h0.m2418v(this.f1692j);
        PlayerControlView.AbstractC0310d dVar2 = this.f1697o;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                this.f1692j.f1642b.remove(dVar2);
            }
            this.f1697o = dVar;
            if (dVar != null) {
                PlayerControlView playerControlView = this.f1692j;
                Objects.requireNonNull(playerControlView);
                playerControlView.f1642b.add(dVar);
            }
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        C5817h0.m2426r(this.f1691i != null);
        this.f1703u = charSequence;
        m11970m();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.f1699q != drawable) {
            this.f1699q = drawable;
            m11969n(false);
        }
    }

    public void setErrorMessageProvider(ErrorMessageProvider<? super ExoPlaybackException> oVar) {
        if (this.f1702t != oVar) {
            this.f1702t = oVar;
            m11970m();
        }
    }

    @Deprecated
    public void setFastForwardIncrementMs(int i) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setFastForwardIncrementMs(i);
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.f1701s != z) {
            this.f1701s = z;
            m11969n(false);
        }
    }

    @Deprecated
    public void setPlaybackPreparer(PlaybackPreparer n1Var) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setPlaybackPreparer(n1Var);
    }

    public void setPlayer(Player o1Var) {
        C5817h0.m2426r(Looper.myLooper() == Looper.getMainLooper());
        C5817h0.m2460f(o1Var == null || o1Var.mo2636K() == Looper.getMainLooper());
        Player o1Var2 = this.f1695m;
        if (o1Var2 != o1Var) {
            if (o1Var2 != null) {
                o1Var2.mo2591x(this.f1683a);
                if (o1Var2.mo2763z(21)) {
                    View view = this.f1686d;
                    if (view instanceof TextureView) {
                        o1Var2.mo2592w((TextureView) view);
                    } else if (view instanceof SurfaceView) {
                        o1Var2.mo2641F((SurfaceView) view);
                    }
                }
            }
            SubtitleView subtitleView = this.f1689g;
            if (subtitleView != null) {
                subtitleView.setCues(null);
            }
            this.f1695m = o1Var;
            if (m11968o()) {
                this.f1692j.setPlayer(o1Var);
            }
            m11972k();
            m11970m();
            m11969n(true);
            if (o1Var != null) {
                if (o1Var.mo2763z(21)) {
                    View view2 = this.f1686d;
                    if (view2 instanceof TextureView) {
                        o1Var.mo2631P((TextureView) view2);
                    } else if (view2 instanceof SurfaceView) {
                        o1Var.mo2642E((SurfaceView) view2);
                    }
                }
                if (this.f1689g != null && o1Var.mo2763z(22)) {
                    this.f1689g.setCues(o1Var.mo2593u());
                }
                o1Var.mo2603j(this.f1683a);
                m11977f(false);
                return;
            }
            m11979d();
        }
    }

    public void setRepeatToggleModes(int i) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setRepeatToggleModes(i);
    }

    public void setResizeMode(int i) {
        C5817h0.m2418v(this.f1684b);
        this.f1684b.setResizeMode(i);
    }

    @Deprecated
    public void setRewindIncrementMs(int i) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setRewindIncrementMs(i);
    }

    public void setShowBuffering(int i) {
        if (this.f1700r != i) {
            this.f1700r = i;
            m11972k();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setShowFastForwardButton(z);
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setShowNextButton(z);
    }

    public void setShowPreviousButton(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        C5817h0.m2418v(this.f1692j);
        this.f1692j.setShowShuffleButton(z);
    }

    public void setShutterBackgroundColor(int i) {
        View view = this.f1685c;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    public void setUseArtwork(boolean z) {
        C5817h0.m2426r(!z || this.f1688f != null);
        if (this.f1698p != z) {
            this.f1698p = z;
            m11969n(false);
        }
    }

    public void setUseController(boolean z) {
        C5817h0.m2426r(!z || this.f1692j != null);
        if (this.f1696n != z) {
            this.f1696n = z;
            if (m11968o()) {
                this.f1692j.setPlayer(this.f1695m);
            } else {
                PlayerControlView playerControlView = this.f1692j;
                if (playerControlView != null) {
                    playerControlView.m11996c();
                    this.f1692j.setPlayer(null);
                }
            }
            m11971l();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        View view = this.f1686d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i);
        }
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        boolean z;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z4;
        boolean z5;
        boolean z6;
        int i8;
        View$OnLayoutChangeListenerC0311a aVar = new View$OnLayoutChangeListenerC0311a();
        this.f1683a = aVar;
        if (isInEditMode()) {
            this.f1684b = null;
            this.f1685c = null;
            this.f1686d = null;
            this.f1687e = false;
            this.f1688f = null;
            this.f1689g = null;
            this.f1690h = null;
            this.f1691i = null;
            this.f1692j = null;
            this.f1693k = null;
            this.f1694l = null;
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
        int i9 = R.layout.exo_player_view;
        boolean z7 = true;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5819i0.f22370d, 0, 0);
            try {
                z3 = obtainStyledAttributes.hasValue(25);
                i4 = obtainStyledAttributes.getColor(25, 0);
                int resourceId = obtainStyledAttributes.getResourceId(13, R.layout.exo_player_view);
                z2 = obtainStyledAttributes.getBoolean(30, true);
                i3 = obtainStyledAttributes.getResourceId(6, 0);
                boolean z8 = obtainStyledAttributes.getBoolean(31, true);
                i7 = obtainStyledAttributes.getInt(26, 1);
                i6 = obtainStyledAttributes.getInt(15, 0);
                int i10 = obtainStyledAttributes.getInt(24, 5000);
                z5 = obtainStyledAttributes.getBoolean(9, true);
                boolean z9 = obtainStyledAttributes.getBoolean(2, true);
                int integer = obtainStyledAttributes.getInteger(22, 0);
                this.f1701s = obtainStyledAttributes.getBoolean(10, this.f1701s);
                boolean z10 = obtainStyledAttributes.getBoolean(8, true);
                obtainStyledAttributes.recycle();
                i9 = resourceId;
                z7 = z9;
                i5 = integer;
                z = z8;
                i2 = i10;
                z4 = z10;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i2 = 5000;
            z5 = true;
            z4 = true;
            i7 = 1;
            z2 = true;
            z = true;
            i6 = 0;
            i5 = 0;
            i4 = 0;
            z3 = false;
            i3 = 0;
        }
        LayoutInflater.from(context).inflate(i9, this);
        setDescendantFocusability(NeuQuant.alpharadbias);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.f1684b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i6);
        }
        View findViewById = findViewById(R.id.exo_shutter);
        this.f1685c = findViewById;
        if (findViewById != null && z3) {
            findViewById.setBackgroundColor(i4);
        }
        if (aspectRatioFrameLayout == null || i7 == 0) {
            this.f1686d = null;
            z6 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i7 == 2) {
                this.f1686d = new TextureView(context);
            } else if (i7 == 3) {
                this.f1686d = new SphericalGLSurfaceView(context);
                z6 = true;
                this.f1686d.setLayoutParams(layoutParams);
                this.f1686d.setOnClickListener(aVar);
                this.f1686d.setClickable(false);
                aspectRatioFrameLayout.addView(this.f1686d, 0);
            } else if (i7 != 4) {
                this.f1686d = new SurfaceView(context);
            } else {
                this.f1686d = new VideoDecoderGLSurfaceView(context);
            }
            z6 = false;
            this.f1686d.setLayoutParams(layoutParams);
            this.f1686d.setOnClickListener(aVar);
            this.f1686d.setClickable(false);
            aspectRatioFrameLayout.addView(this.f1686d, 0);
        }
        this.f1687e = z6;
        this.f1693k = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.f1694l = (FrameLayout) findViewById(R.id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f1688f = imageView2;
        this.f1698p = z2 && imageView2 != null;
        if (i3 != 0) {
            Context context2 = getContext();
            Object obj = ContextCompat.f8603a;
            this.f1699q = context2.getDrawable(i3);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.f1689g = subtitleView;
        if (subtitleView != null) {
            subtitleView.m11923a();
            subtitleView.m11922b();
        }
        View findViewById2 = findViewById(R.id.exo_buffering);
        this.f1690h = findViewById2;
        if (findViewById2 != null) {
            findViewById2.setVisibility(8);
        }
        this.f1700r = i5;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.f1691i = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R.id.exo_controller);
        View findViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.f1692j = playerControlView;
            i8 = 0;
        } else if (findViewById3 != null) {
            i8 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.f1692j = playerControlView2;
            playerControlView2.setId(R.id.exo_controller);
            playerControlView2.setLayoutParams(findViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) findViewById3.getParent();
            int indexOfChild = viewGroup.indexOfChild(findViewById3);
            viewGroup.removeView(findViewById3);
            viewGroup.addView(playerControlView2, indexOfChild);
        } else {
            i8 = 0;
            this.f1692j = null;
        }
        PlayerControlView playerControlView3 = this.f1692j;
        this.f1704v = playerControlView3 != null ? i2 : i8;
        this.f1707y = z5;
        this.f1705w = z7;
        this.f1706x = z4;
        this.f1696n = (!z || playerControlView3 == null) ? i8 : 1;
        m11979d();
        m11971l();
        PlayerControlView playerControlView4 = this.f1692j;
        if (playerControlView4 != null) {
            playerControlView4.f1642b.add(aVar);
        }
    }
}
