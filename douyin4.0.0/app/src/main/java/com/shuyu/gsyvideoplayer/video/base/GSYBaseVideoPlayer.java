package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.OrientationUtils;
import com.shuyu.gsyvideoplayer.p326g.SmallVideoTouch;
import com.transitionseverywhere.C6878k;

/* loaded from: classes2.dex */
public abstract class GSYBaseVideoPlayer extends GSYVideoControlView {

    /* renamed from: H */
    protected View f34118H;

    /* renamed from: I */
    protected OrientationUtils f34119I;

    /* renamed from: J */
    protected View.OnClickListener f34120J;

    /* renamed from: x */
    protected int f34122x;

    /* renamed from: y */
    protected int[] f34123y;

    /* renamed from: z */
    protected int[] f34124z;

    /* renamed from: A */
    protected boolean f34111A = false;

    /* renamed from: B */
    protected boolean f34112B = false;

    /* renamed from: C */
    protected boolean f34113C = true;

    /* renamed from: D */
    protected boolean f34114D = true;

    /* renamed from: E */
    protected boolean f34115E = true;

    /* renamed from: F */
    protected boolean f34116F = false;

    /* renamed from: G */
    protected boolean f34117G = false;

    /* renamed from: K */
    protected Runnable f34121K = new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.5
        @Override // java.lang.Runnable
        public void run() {
            GSYVideoPlayer fullWindowPlayer = GSYBaseVideoPlayer.this.getFullWindowPlayer();
            if (fullWindowPlayer != null && fullWindowPlayer.f34223bb != GSYBaseVideoPlayer.this.f34223bb && fullWindowPlayer.f34223bb == 3 && GSYBaseVideoPlayer.this.f34223bb != 1) {
                fullWindowPlayer.setStateAndUi(GSYBaseVideoPlayer.this.f34223bb);
            }
        }
    };

    protected abstract int getFullId();

    protected abstract int getSmallId();

    public GSYBaseVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public GSYBaseVideoPlayer(Context context) {
        super(context);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        super.mo4351a(context);
        this.f34118H = findViewById(C6705R.C6707id.small_close);
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: x */
    public void mo5070x() {
        m5094P();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: N */
    protected void mo5069N() {
        if (this.f34157aB != null) {
            this.f34157aB.setOnTouchListener(null);
            this.f34157aB.setVisibility(4);
        }
        if (this.f34158aC != null) {
            this.f34158aC.setOnTouchListener(null);
            this.f34158aC.setVisibility(4);
        }
        if (this.f34161aF != null) {
            this.f34161aF.setVisibility(4);
        }
        if (this.f34146N != null) {
            this.f34146N.setOnClickListener(null);
        }
        View view = this.f34118H;
        if (view != null) {
            view.setVisibility(0);
            this.f34118H.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GSYBaseVideoPlayer.this.m5087W();
                    GSYBaseVideoPlayer.this.mo5033a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: O */
    public void mo5060O() {
        super.mo5060O();
        if (!this.f34196av) {
            OrientationUtils nVar = this.f34119I;
            if (nVar != null) {
                nVar.m5244a(m5085Y());
                return;
            }
            return;
        }
        OrientationUtils nVar2 = this.f34119I;
        if (nVar2 != null) {
            nVar2.m5244a(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo4998s() {
        super.mo4998s();
        m5089U();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: b */
    public void mo5005b(int i, int i2) {
        super.mo5005b(i, i2);
        if (i == getGSYVideoManager().mo4989D()) {
            m5089U();
        }
    }

    private ViewGroup getViewGroup() {
        return (ViewGroup) CommonUtil.m5510b(getContext()).findViewById(16908290);
    }

    /* renamed from: a */
    private void m5078a(ViewGroup viewGroup, int i) {
        View findViewById = viewGroup.findViewById(i);
        if (findViewById != null && findViewById.getParent() != null) {
            viewGroup.removeView((ViewGroup) findViewById.getParent());
        }
    }

    /* renamed from: b */
    private void m5071b(Context context, boolean z, boolean z2) {
        getLocationOnScreen(this.f34123y);
        int c = CommonUtil.m5507c(context);
        int a = CommonUtil.m5517a((Activity) context);
        if (z) {
            int[] iArr = this.f34123y;
            iArr[1] = iArr[1] - c;
        }
        if (z2) {
            int[] iArr2 = this.f34123y;
            iArr2[1] = iArr2[1] - a;
        }
        this.f34124z[0] = getWidth();
        this.f34124z[1] = getHeight();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4346a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        gSYBaseVideoPlayer2.f34236bo = gSYBaseVideoPlayer.f34236bo;
        gSYBaseVideoPlayer2.f34245bx = gSYBaseVideoPlayer.f34245bx;
        gSYBaseVideoPlayer2.f34224bc = gSYBaseVideoPlayer.f34224bc;
        gSYBaseVideoPlayer2.f34148P = gSYBaseVideoPlayer.f34148P;
        gSYBaseVideoPlayer2.f34147O = gSYBaseVideoPlayer.f34147O;
        gSYBaseVideoPlayer2.f34192ar = gSYBaseVideoPlayer.f34192ar;
        gSYBaseVideoPlayer2.f34177ac = gSYBaseVideoPlayer.f34177ac;
        gSYBaseVideoPlayer2.f34178ad = gSYBaseVideoPlayer.f34178ad;
        gSYBaseVideoPlayer2.f34151S = gSYBaseVideoPlayer.f34151S;
        gSYBaseVideoPlayer2.f34239br = gSYBaseVideoPlayer.f34239br;
        gSYBaseVideoPlayer2.f34179ae = gSYBaseVideoPlayer.f34179ae;
        gSYBaseVideoPlayer2.f34184aj = gSYBaseVideoPlayer.f34184aj;
        gSYBaseVideoPlayer2.f34237bp = gSYBaseVideoPlayer.f34237bp;
        gSYBaseVideoPlayer2.f34217bC = gSYBaseVideoPlayer.f34217bC;
        gSYBaseVideoPlayer2.f34115E = gSYBaseVideoPlayer.f34115E;
        gSYBaseVideoPlayer2.f34228bg = gSYBaseVideoPlayer.f34228bg;
        gSYBaseVideoPlayer2.f34149Q = gSYBaseVideoPlayer.f34149Q;
        gSYBaseVideoPlayer2.f34152T = gSYBaseVideoPlayer.f34152T;
        gSYBaseVideoPlayer2.f34120J = gSYBaseVideoPlayer.f34120J;
        gSYBaseVideoPlayer2.f34173aR = gSYBaseVideoPlayer.f34173aR;
        gSYBaseVideoPlayer2.f34242bu = gSYBaseVideoPlayer.f34242bu;
        gSYBaseVideoPlayer2.f34241bt = gSYBaseVideoPlayer.f34241bt;
        gSYBaseVideoPlayer2.f34240bs = gSYBaseVideoPlayer.f34240bs;
        gSYBaseVideoPlayer2.f34243bv = gSYBaseVideoPlayer.f34243bv;
        gSYBaseVideoPlayer2.f34219bE = gSYBaseVideoPlayer.f34219bE;
        gSYBaseVideoPlayer2.f34111A = gSYBaseVideoPlayer.f34111A;
        gSYBaseVideoPlayer2.f34112B = gSYBaseVideoPlayer.f34112B;
        gSYBaseVideoPlayer2.f34117G = gSYBaseVideoPlayer.f34117G;
        if (gSYBaseVideoPlayer.f34198ax) {
            gSYBaseVideoPlayer2.m5053a(gSYBaseVideoPlayer.f34247bz, gSYBaseVideoPlayer.f34233bl, gSYBaseVideoPlayer.f34218bD, gSYBaseVideoPlayer.f34220bF, gSYBaseVideoPlayer.f34216bB);
            gSYBaseVideoPlayer2.f34215bA = gSYBaseVideoPlayer.f34215bA;
        } else {
            gSYBaseVideoPlayer2.m5003b(gSYBaseVideoPlayer.f34247bz, gSYBaseVideoPlayer.f34233bl, gSYBaseVideoPlayer.f34218bD, gSYBaseVideoPlayer.f34220bF, gSYBaseVideoPlayer.f34216bB);
        }
        gSYBaseVideoPlayer2.setLooping(gSYBaseVideoPlayer.m5015aO());
        gSYBaseVideoPlayer2.setIsTouchWigetFull(gSYBaseVideoPlayer.f34194at);
        gSYBaseVideoPlayer2.m5032a(gSYBaseVideoPlayer.getSpeed(), gSYBaseVideoPlayer.f34238bq);
        gSYBaseVideoPlayer2.setStateAndUi(gSYBaseVideoPlayer.f34223bb);
    }

    /* renamed from: b */
    private void m5072b() {
        if (this.f34223bb == 5 && this.f34145M != null) {
            if ((this.f34147O == null || this.f34147O.isRecycled()) && this.f34239br) {
                try {
                    mo5061j();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f34147O = null;
                }
            }
        }
    }

    /* renamed from: a */
    private void m5077a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        if (gSYBaseVideoPlayer.f34223bb == 5 && gSYBaseVideoPlayer.f34145M != null && this.f34239br) {
            if (gSYBaseVideoPlayer.f34147O != null && !gSYBaseVideoPlayer.f34147O.isRecycled() && this.f34239br) {
                this.f34147O = gSYBaseVideoPlayer.f34147O;
            } else if (this.f34239br) {
                try {
                    mo5061j();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f34147O = null;
                }
            }
        }
    }

    /* renamed from: a */
    protected void m5081a(Context context, final GSYBaseVideoPlayer gSYBaseVideoPlayer, final FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
        this.f34119I = new OrientationUtils((Activity) context, gSYBaseVideoPlayer);
        this.f34119I.m5244a(m5085Y());
        this.f34119I.m5228e(this.f34115E);
        gSYBaseVideoPlayer.f34119I = this.f34119I;
        final boolean V = m5088V();
        final boolean T = m5090T();
        if (m5086X()) {
            postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    Debuger.m5499a("GSYVideoBase resolveFullVideoShow isVerticalFullByVideoSize " + V);
                    if (!V && T && GSYBaseVideoPlayer.this.f34119I.m5225g() != 1) {
                        GSYBaseVideoPlayer.this.f34119I.m5249a();
                    }
                    gSYBaseVideoPlayer.setVisibility(0);
                    frameLayout.setVisibility(0);
                }
            }, 300L);
        } else {
            if (!V && T) {
                this.f34119I.m5249a();
            }
            gSYBaseVideoPlayer.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        if (this.f34219bE != null) {
            Debuger.m5492c("onEnterFullscreen");
            this.f34219bE.mo5608b(this.f34247bz, this.f34216bB, gSYBaseVideoPlayer);
        }
        this.f34234bm = true;
        m5092R();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5079a(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (!(view == null || view.getParent() == null)) {
            viewGroup.removeView((ViewGroup) view.getParent());
        }
        this.f34223bb = getGSYVideoManager().mo4969k();
        if (gSYVideoPlayer != null) {
            mo4346a(gSYVideoPlayer, this);
        }
        getGSYVideoManager().mo4983a(getGSYVideoManager().mo4971i());
        getGSYVideoManager().mo4976b((GSYMediaPlayerListener) null);
        setStateAndUi(this.f34223bb);
        m5065ae();
        this.f34231bj = System.currentTimeMillis();
        if (this.f34219bE != null) {
            Debuger.m5492c("onQuitFullscreen");
            this.f34219bE.mo5605e(this.f34247bz, this.f34216bB, this);
        }
        this.f34234bm = false;
        if (this.f34191aq) {
            CommonUtil.m5514a(this.f34246by, this.f34122x);
        }
        CommonUtil.m5508b(this.f34246by, this.f34111A, this.f34112B);
        getFullscreenButton().setImageResource(getEnlargeImageRes());
    }

    /* renamed from: P */
    protected void m5094P() {
        int i;
        this.f34234bm = false;
        OrientationUtils nVar = this.f34119I;
        if (nVar != null) {
            i = nVar.m5243b();
            this.f34119I.m5244a(false);
            OrientationUtils nVar2 = this.f34119I;
            if (nVar2 != null) {
                nVar2.m5233d();
                this.f34119I = null;
            }
        } else {
            i = 0;
        }
        if (!this.f34113C) {
            i = 0;
        }
        View findViewById = getViewGroup().findViewById(getFullId());
        if (findViewById != null) {
            ((GSYVideoPlayer) findViewById).f34234bm = false;
        }
        postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.3
            @Override // java.lang.Runnable
            public void run() {
                GSYBaseVideoPlayer.this.m5093Q();
            }
        }, i);
    }

    /* renamed from: Q */
    protected void m5093Q() {
        final ViewGroup viewGroup = getViewGroup();
        final View findViewById = viewGroup.findViewById(getFullId());
        if (findViewById != null) {
            final GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) findViewById;
            m5077a((GSYBaseVideoPlayer) gSYVideoPlayer);
            if (this.f34113C) {
                C6878k.m4528a(viewGroup);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                int[] iArr = this.f34123y;
                layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                int[] iArr2 = this.f34124z;
                layoutParams.width = iArr2[0];
                layoutParams.height = iArr2[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.4
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYBaseVideoPlayer.this.mo5079a(findViewById, viewGroup, gSYVideoPlayer);
                    }
                }, 400L);
                return;
            }
            mo5079a(findViewById, viewGroup, gSYVideoPlayer);
            return;
        }
        mo5079a((View) null, viewGroup, (GSYVideoPlayer) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: R */
    public void m5092R() {
        removeCallbacks(this.f34121K);
        postDelayed(this.f34121K, 500L);
    }

    /* renamed from: S */
    protected boolean m5091S() {
        int currentVideoHeight = getCurrentVideoHeight();
        int currentVideoWidth = getCurrentVideoWidth();
        Debuger.m5499a("GSYVideoBase isVerticalVideo  videoHeight " + currentVideoHeight + " videoWidth " + currentVideoWidth);
        StringBuilder sb = new StringBuilder();
        sb.append("GSYVideoBase isVerticalVideo  mRotate ");
        sb.append(this.f34151S);
        Debuger.m5499a(sb.toString());
        if (currentVideoHeight <= 0 || currentVideoWidth <= 0) {
            return false;
        }
        return (this.f34151S == 90 || this.f34151S == 270) ? currentVideoWidth > currentVideoHeight : currentVideoHeight > currentVideoWidth;
    }

    /* renamed from: T */
    protected boolean m5090T() {
        boolean z = this.f34116F;
        if (m5073ad()) {
            return true;
        }
        return z;
    }

    /* renamed from: U */
    protected void m5089U() {
        OrientationUtils nVar;
        if (this.f34234bm) {
            boolean V = m5088V();
            Debuger.m5499a("GSYVideoBase onPrepared isVerticalFullByVideoSize " + V);
            if (V && (nVar = this.f34119I) != null) {
                nVar.m5243b();
            }
        }
    }

    /* renamed from: V */
    public boolean m5088V() {
        return m5091S() && m5073ad();
    }

    /* renamed from: a */
    public void m5083a(Activity activity, Configuration configuration, OrientationUtils nVar) {
        m5082a(activity, configuration, nVar, true, true);
    }

    /* renamed from: a */
    public void m5082a(Activity activity, Configuration configuration, OrientationUtils nVar, boolean z, boolean z2) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != 2) {
            if (m5016aN() && !m5088V()) {
                mo5004b(activity);
            }
            if (nVar != null) {
                nVar.m5244a(true);
            }
        } else if (!m5016aN()) {
            mo4350a(activity, z, z2);
        }
    }

    /* renamed from: a */
    public GSYBaseVideoPlayer mo4350a(final Context context, boolean z, boolean z2) {
        boolean z3;
        this.f34122x = ((Activity) context).getWindow().getDecorView().getSystemUiVisibility();
        CommonUtil.m5513a(context, z, z2);
        if (this.f34191aq) {
            CommonUtil.m5506d(context);
        }
        this.f34111A = z;
        this.f34112B = z2;
        this.f34123y = new int[2];
        this.f34124z = new int[2];
        final ViewGroup viewGroup = getViewGroup();
        m5078a(viewGroup, getFullId());
        m5072b();
        if (this.f34146N.getChildCount() > 0) {
            this.f34146N.removeAllViews();
        }
        m5071b(context, z2, z);
        m5051aj();
        try {
            getClass().getConstructor(Context.class, Boolean.class);
            z3 = true;
        } catch (Exception unused) {
            z3 = false;
        }
        try {
            final GSYBaseVideoPlayer gSYBaseVideoPlayer = !z3 ? (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext()) : (GSYBaseVideoPlayer) getClass().getConstructor(Context.class, Boolean.class).newInstance(getActivityContext(), true);
            gSYBaseVideoPlayer.setId(getFullId());
            gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
            gSYBaseVideoPlayer.setVideoAllCallBack(this.f34219bE);
            mo4346a(this, gSYBaseVideoPlayer);
            if (gSYBaseVideoPlayer.getFullscreenButton() != null) {
                gSYBaseVideoPlayer.getFullscreenButton().setImageResource(getShrinkImageRes());
                gSYBaseVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (GSYBaseVideoPlayer.this.f34120J == null) {
                            GSYBaseVideoPlayer.this.m5094P();
                        } else {
                            GSYBaseVideoPlayer.this.f34120J.onClick(view);
                        }
                    }
                });
            }
            if (gSYBaseVideoPlayer.getBackButton() != null) {
                gSYBaseVideoPlayer.getBackButton().setVisibility(0);
                gSYBaseVideoPlayer.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (GSYBaseVideoPlayer.this.f34120J == null) {
                            GSYBaseVideoPlayer.this.m5094P();
                        } else {
                            GSYBaseVideoPlayer.this.f34120J.onClick(view);
                        }
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            final FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackgroundColor(ViewCompat.f5179s);
            if (this.f34113C) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(getWidth(), getHeight());
                layoutParams2.setMargins(this.f34123y[0], this.f34123y[1], 0, 0);
                frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
                viewGroup.addView(frameLayout, layoutParams);
                postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C6878k.m4528a(viewGroup);
                        GSYBaseVideoPlayer.this.m5081a(context, gSYBaseVideoPlayer, frameLayout);
                    }
                }, 300L);
            } else {
                frameLayout.addView(gSYBaseVideoPlayer, new FrameLayout.LayoutParams(getWidth(), getHeight()));
                viewGroup.addView(frameLayout, layoutParams);
                gSYBaseVideoPlayer.setVisibility(4);
                frameLayout.setVisibility(4);
                m5081a(context, gSYBaseVideoPlayer, frameLayout);
            }
            gSYBaseVideoPlayer.m5065ae();
            gSYBaseVideoPlayer.m5052ai();
            getGSYVideoManager().mo4976b(this);
            getGSYVideoManager().mo4983a(gSYBaseVideoPlayer);
            m5092R();
            return gSYBaseVideoPlayer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public GSYBaseVideoPlayer mo5080a(Point point, boolean z, boolean z2) {
        ViewGroup viewGroup = getViewGroup();
        m5078a(viewGroup, getSmallId());
        if (this.f34146N.getChildCount() > 0) {
            this.f34146N.removeAllViews();
        }
        try {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext());
            gSYBaseVideoPlayer.setId(getSmallId());
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(this.f34246by);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(point.x, point.y);
            int f = CommonUtil.m5504f(this.f34246by) - point.x;
            int g = CommonUtil.m5503g(this.f34246by) - point.y;
            if (z) {
                g -= CommonUtil.m5517a((Activity) this.f34246by);
            }
            if (z2) {
                g -= CommonUtil.m5507c(this.f34246by);
            }
            layoutParams2.setMargins(f, g, 0, 0);
            frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
            viewGroup.addView(frameLayout, layoutParams);
            mo4346a(this, gSYBaseVideoPlayer);
            gSYBaseVideoPlayer.setIsTouchWiget(false);
            gSYBaseVideoPlayer.m5065ae();
            gSYBaseVideoPlayer.mo4313r();
            gSYBaseVideoPlayer.setVideoAllCallBack(this.f34219bE);
            gSYBaseVideoPlayer.setSmallVideoTextureView(new SmallVideoTouch(gSYBaseVideoPlayer, f, g));
            getGSYVideoManager().mo4976b(this);
            getGSYVideoManager().mo4983a(gSYBaseVideoPlayer);
            if (this.f34219bE != null) {
                Debuger.m5492c("onEnterSmallWidget");
                this.f34219bE.mo5594p(this.f34247bz, this.f34216bB, gSYBaseVideoPlayer);
            }
            return gSYBaseVideoPlayer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: W */
    public void m5087W() {
        ViewGroup viewGroup = getViewGroup();
        GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) viewGroup.findViewById(getSmallId());
        m5078a(viewGroup, getSmallId());
        this.f34223bb = getGSYVideoManager().mo4969k();
        if (gSYVideoPlayer != null) {
            mo4346a(gSYVideoPlayer, this);
        }
        getGSYVideoManager().mo4983a(getGSYVideoManager().mo4971i());
        getGSYVideoManager().mo4976b((GSYMediaPlayerListener) null);
        setStateAndUi(this.f34223bb);
        m5065ae();
        this.f34231bj = System.currentTimeMillis();
        if (this.f34219bE != null) {
            Debuger.m5499a("onQuitSmallWidget");
            this.f34219bE.mo5595o(this.f34247bz, this.f34216bB, this);
        }
    }

    /* renamed from: X */
    public boolean m5086X() {
        return this.f34113C;
    }

    public void setShowFullAnimation(boolean z) {
        this.f34113C = z;
    }

    /* renamed from: Y */
    public boolean m5085Y() {
        if (this.f34117G) {
            return false;
        }
        return this.f34114D;
    }

    public void setRotateViewAuto(boolean z) {
        this.f34114D = z;
        OrientationUtils nVar = this.f34119I;
        if (nVar != null) {
            nVar.m5244a(z);
        }
    }

    /* renamed from: Z */
    public boolean m5084Z() {
        return this.f34116F;
    }

    public void setLockLand(boolean z) {
        this.f34116F = z;
    }

    /* renamed from: aa */
    public boolean m5076aa() {
        return this.f34115E;
    }

    public void setRotateWithSystem(boolean z) {
        this.f34115E = z;
    }

    public GSYVideoPlayer getFullWindowPlayer() {
        View findViewById = ((ViewGroup) CommonUtil.m5510b(getContext()).findViewById(16908290)).findViewById(getFullId());
        if (findViewById != null) {
            return (GSYVideoPlayer) findViewById;
        }
        return null;
    }

    public GSYVideoPlayer getSmallWindowPlayer() {
        View findViewById = ((ViewGroup) CommonUtil.m5510b(getContext()).findViewById(16908290)).findViewById(getSmallId());
        if (findViewById != null) {
            return (GSYVideoPlayer) findViewById;
        }
        return null;
    }

    public GSYBaseVideoPlayer getCurrentPlayer() {
        if (getFullWindowPlayer() != null) {
            return getFullWindowPlayer();
        }
        return getSmallWindowPlayer() != null ? getSmallWindowPlayer() : this;
    }

    public void setBackFromFullScreenListener(View.OnClickListener onClickListener) {
        this.f34120J = onClickListener;
    }

    public void setFullHideActionBar(boolean z) {
        this.f34111A = z;
    }

    public void setFullHideStatusBar(boolean z) {
        this.f34112B = z;
    }

    /* renamed from: ab */
    public boolean m5075ab() {
        return this.f34111A;
    }

    /* renamed from: ac */
    public boolean m5074ac() {
        return this.f34112B;
    }

    public int getSaveBeforeFullSystemUiVisibility() {
        return this.f34122x;
    }

    public void setSaveBeforeFullSystemUiVisibility(int i) {
        this.f34122x = i;
    }

    /* renamed from: ad */
    public boolean m5073ad() {
        return this.f34117G;
    }

    public void setAutoFullWithSize(boolean z) {
        this.f34117G = z;
    }
}
