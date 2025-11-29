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
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.OrientationUtils;
import com.shuyu.gsyvideoplayer.p297g.SmallVideoTouch;
import com.transitionseverywhere.C5806k;

/* loaded from: classes2.dex */
public abstract class GSYBaseVideoPlayer extends GSYVideoControlView {

    /* renamed from: H */
    protected View f30485H;

    /* renamed from: I */
    protected OrientationUtils f30486I;

    /* renamed from: J */
    protected View.OnClickListener f30487J;

    /* renamed from: x */
    protected int f30489x;

    /* renamed from: y */
    protected int[] f30490y;

    /* renamed from: z */
    protected int[] f30491z;

    /* renamed from: A */
    protected boolean f30478A = false;

    /* renamed from: B */
    protected boolean f30479B = false;

    /* renamed from: C */
    protected boolean f30480C = true;

    /* renamed from: D */
    protected boolean f30481D = true;

    /* renamed from: E */
    protected boolean f30482E = true;

    /* renamed from: F */
    protected boolean f30483F = false;

    /* renamed from: G */
    protected boolean f30484G = false;

    /* renamed from: K */
    protected Runnable f30488K = new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.5
        @Override // java.lang.Runnable
        public void run() {
            GSYVideoPlayer fullWindowPlayer = GSYBaseVideoPlayer.this.getFullWindowPlayer();
            if (fullWindowPlayer != null && fullWindowPlayer.f30590bb != GSYBaseVideoPlayer.this.f30590bb && fullWindowPlayer.f30590bb == 3 && GSYBaseVideoPlayer.this.f30590bb != 1) {
                fullWindowPlayer.setStateAndUi(GSYBaseVideoPlayer.this.f30590bb);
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
    public void mo4424a(Context context) {
        super.mo4424a(context);
        this.f30485H = findViewById(C5633R.C5635id.small_close);
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: w */
    public void mo5150w() {
        m5174O();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: M */
    protected void mo5149M() {
        if (this.f30524aB != null) {
            this.f30524aB.setOnTouchListener(null);
            this.f30524aB.setVisibility(4);
        }
        if (this.f30525aC != null) {
            this.f30525aC.setOnTouchListener(null);
            this.f30525aC.setVisibility(4);
        }
        if (this.f30528aF != null) {
            this.f30528aF.setVisibility(4);
        }
        if (this.f30513N != null) {
            this.f30513N.setOnClickListener(null);
        }
        View view = this.f30485H;
        if (view != null) {
            view.setVisibility(0);
            this.f30485H.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    GSYBaseVideoPlayer.this.m5167V();
                    GSYBaseVideoPlayer.this.mo4451a();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /* renamed from: N */
    public void mo5141N() {
        super.mo5141N();
        if (!this.f30563av) {
            OrientationUtils nVar = this.f30486I;
            if (nVar != null) {
                nVar.m5323a(m5165X());
                return;
            }
            return;
        }
        OrientationUtils nVar2 = this.f30486I;
        if (nVar2 != null) {
            nVar2.m5323a(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: r */
    public void mo5082r() {
        super.mo5082r();
        m5169T();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: b */
    public void mo5090b(int i, int i2) {
        super.mo5090b(i, i2);
        if (i == getGSYVideoManager().mo5073D()) {
            m5169T();
        }
    }

    private ViewGroup getViewGroup() {
        return (ViewGroup) CommonUtil.m5589b(getContext()).findViewById(16908290);
    }

    /* renamed from: a */
    private void m5157a(ViewGroup viewGroup, int i) {
        View findViewById = viewGroup.findViewById(i);
        if (findViewById != null && findViewById.getParent() != null) {
            viewGroup.removeView((ViewGroup) findViewById.getParent());
        }
    }

    /* renamed from: b */
    private void m5151b(Context context, boolean z, boolean z2) {
        getLocationOnScreen(this.f30490y);
        int c = CommonUtil.m5586c(context);
        int a = CommonUtil.m5596a((Activity) context);
        if (z) {
            int[] iArr = this.f30490y;
            iArr[1] = iArr[1] - c;
        }
        if (z2) {
            int[] iArr2 = this.f30490y;
            iArr2[1] = iArr2[1] - a;
        }
        this.f30491z[0] = getWidth();
        this.f30491z[1] = getHeight();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4419a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        gSYBaseVideoPlayer2.f30603bo = gSYBaseVideoPlayer.f30603bo;
        gSYBaseVideoPlayer2.f30612bx = gSYBaseVideoPlayer.f30612bx;
        gSYBaseVideoPlayer2.f30591bc = gSYBaseVideoPlayer.f30591bc;
        gSYBaseVideoPlayer2.f30515P = gSYBaseVideoPlayer.f30515P;
        gSYBaseVideoPlayer2.f30514O = gSYBaseVideoPlayer.f30514O;
        gSYBaseVideoPlayer2.f30559ar = gSYBaseVideoPlayer.f30559ar;
        gSYBaseVideoPlayer2.f30544ac = gSYBaseVideoPlayer.f30544ac;
        gSYBaseVideoPlayer2.f30545ad = gSYBaseVideoPlayer.f30545ad;
        gSYBaseVideoPlayer2.f30518S = gSYBaseVideoPlayer.f30518S;
        gSYBaseVideoPlayer2.f30606br = gSYBaseVideoPlayer.f30606br;
        gSYBaseVideoPlayer2.f30546ae = gSYBaseVideoPlayer.f30546ae;
        gSYBaseVideoPlayer2.f30551aj = gSYBaseVideoPlayer.f30551aj;
        gSYBaseVideoPlayer2.f30604bp = gSYBaseVideoPlayer.f30604bp;
        gSYBaseVideoPlayer2.f30584bC = gSYBaseVideoPlayer.f30584bC;
        gSYBaseVideoPlayer2.f30482E = gSYBaseVideoPlayer.f30482E;
        gSYBaseVideoPlayer2.f30595bg = gSYBaseVideoPlayer.f30595bg;
        gSYBaseVideoPlayer2.f30516Q = gSYBaseVideoPlayer.f30516Q;
        gSYBaseVideoPlayer2.f30519T = gSYBaseVideoPlayer.f30519T;
        gSYBaseVideoPlayer2.f30487J = gSYBaseVideoPlayer.f30487J;
        gSYBaseVideoPlayer2.f30540aR = gSYBaseVideoPlayer.f30540aR;
        gSYBaseVideoPlayer2.f30609bu = gSYBaseVideoPlayer.f30609bu;
        gSYBaseVideoPlayer2.f30608bt = gSYBaseVideoPlayer.f30608bt;
        gSYBaseVideoPlayer2.f30607bs = gSYBaseVideoPlayer.f30607bs;
        gSYBaseVideoPlayer2.f30610bv = gSYBaseVideoPlayer.f30610bv;
        gSYBaseVideoPlayer2.f30586bE = gSYBaseVideoPlayer.f30586bE;
        gSYBaseVideoPlayer2.f30478A = gSYBaseVideoPlayer.f30478A;
        gSYBaseVideoPlayer2.f30479B = gSYBaseVideoPlayer.f30479B;
        gSYBaseVideoPlayer2.f30484G = gSYBaseVideoPlayer.f30484G;
        if (gSYBaseVideoPlayer.f30565ax) {
            gSYBaseVideoPlayer2.m5135a(gSYBaseVideoPlayer.f30614bz, gSYBaseVideoPlayer.f30600bl, gSYBaseVideoPlayer.f30585bD, gSYBaseVideoPlayer.f30587bF, gSYBaseVideoPlayer.f30583bB);
            gSYBaseVideoPlayer2.f30582bA = gSYBaseVideoPlayer.f30582bA;
        } else {
            gSYBaseVideoPlayer2.m5088b(gSYBaseVideoPlayer.f30614bz, gSYBaseVideoPlayer.f30600bl, gSYBaseVideoPlayer.f30585bD, gSYBaseVideoPlayer.f30587bF, gSYBaseVideoPlayer.f30583bB);
        }
        gSYBaseVideoPlayer2.setLooping(gSYBaseVideoPlayer.m5100aO());
        gSYBaseVideoPlayer2.setIsTouchWigetFull(gSYBaseVideoPlayer.f30561at);
        gSYBaseVideoPlayer2.m5117a(gSYBaseVideoPlayer.getSpeed(), gSYBaseVideoPlayer.f30605bq);
        gSYBaseVideoPlayer2.setStateAndUi(gSYBaseVideoPlayer.f30590bb);
    }

    /* renamed from: b */
    private void m5152b() {
        if (this.f30590bb == 5 && this.f30512M != null) {
            if ((this.f30514O == null || this.f30514O.isRecycled()) && this.f30606br) {
                try {
                    mo5142j();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f30514O = null;
                }
            }
        }
    }

    /* renamed from: a */
    private void m5156a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        if (gSYBaseVideoPlayer.f30590bb == 5 && gSYBaseVideoPlayer.f30512M != null && this.f30606br) {
            if (gSYBaseVideoPlayer.f30514O != null && !gSYBaseVideoPlayer.f30514O.isRecycled() && this.f30606br) {
                this.f30514O = gSYBaseVideoPlayer.f30514O;
            } else if (this.f30606br) {
                try {
                    mo5142j();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.f30514O = null;
                }
            }
        }
    }

    /* renamed from: a */
    protected void m5160a(Context context, final GSYBaseVideoPlayer gSYBaseVideoPlayer, final FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
        this.f30486I = new OrientationUtils((Activity) context, gSYBaseVideoPlayer);
        this.f30486I.m5323a(m5165X());
        this.f30486I.m5307e(this.f30482E);
        gSYBaseVideoPlayer.f30486I = this.f30486I;
        final boolean U = m5168U();
        final boolean S = m5170S();
        if (m5166W()) {
            postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.2
                @Override // java.lang.Runnable
                public void run() {
                    Debuger.m5578a("GSYVideoBase resolveFullVideoShow isVerticalFullByVideoSize " + U);
                    if (!U && S && GSYBaseVideoPlayer.this.f30486I.m5304g() != 1) {
                        GSYBaseVideoPlayer.this.f30486I.m5328a();
                    }
                    gSYBaseVideoPlayer.setVisibility(0);
                    frameLayout.setVisibility(0);
                }
            }, 300L);
        } else {
            if (!U && S) {
                this.f30486I.m5328a();
            }
            gSYBaseVideoPlayer.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        if (this.f30586bE != null) {
            Debuger.m5571c("onEnterFullscreen");
            this.f30586bE.mo5687b(this.f30614bz, this.f30583bB, gSYBaseVideoPlayer);
        }
        this.f30601bm = true;
        m5172Q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5158a(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (!(view == null || view.getParent() == null)) {
            viewGroup.removeView((ViewGroup) view.getParent());
        }
        this.f30590bb = getGSYVideoManager().mo5053k();
        if (gSYVideoPlayer != null) {
            mo4419a(gSYVideoPlayer, this);
        }
        getGSYVideoManager().mo5067a(getGSYVideoManager().mo5055i());
        getGSYVideoManager().mo5060b((GSYMediaPlayerListener) null);
        setStateAndUi(this.f30590bb);
        m5146ad();
        this.f30598bj = System.currentTimeMillis();
        if (this.f30586bE != null) {
            Debuger.m5571c("onQuitFullscreen");
            this.f30586bE.mo5684e(this.f30614bz, this.f30583bB, this);
        }
        this.f30601bm = false;
        if (this.f30558aq) {
            CommonUtil.m5593a(this.f30613by, this.f30489x);
        }
        CommonUtil.m5587b(this.f30613by, this.f30478A, this.f30479B);
        getFullscreenButton().setImageResource(getEnlargeImageRes());
    }

    /* renamed from: O */
    protected void m5174O() {
        int i;
        this.f30601bm = false;
        OrientationUtils nVar = this.f30486I;
        if (nVar != null) {
            i = nVar.m5322b();
            this.f30486I.m5323a(false);
            OrientationUtils nVar2 = this.f30486I;
            if (nVar2 != null) {
                nVar2.m5312d();
                this.f30486I = null;
            }
        } else {
            i = 0;
        }
        if (!this.f30480C) {
            i = 0;
        }
        View findViewById = getViewGroup().findViewById(getFullId());
        if (findViewById != null) {
            ((GSYVideoPlayer) findViewById).f30601bm = false;
        }
        postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.3
            @Override // java.lang.Runnable
            public void run() {
                GSYBaseVideoPlayer.this.m5173P();
            }
        }, i);
    }

    /* renamed from: P */
    protected void m5173P() {
        final ViewGroup viewGroup = getViewGroup();
        final View findViewById = viewGroup.findViewById(getFullId());
        if (findViewById != null) {
            final GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) findViewById;
            m5156a((GSYBaseVideoPlayer) gSYVideoPlayer);
            if (this.f30480C) {
                C5806k.m4612a(viewGroup);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                int[] iArr = this.f30490y;
                layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                int[] iArr2 = this.f30491z;
                layoutParams.width = iArr2[0];
                layoutParams.height = iArr2[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.4
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYBaseVideoPlayer.this.mo5158a(findViewById, viewGroup, gSYVideoPlayer);
                    }
                }, 400L);
                return;
            }
            mo5158a(findViewById, viewGroup, gSYVideoPlayer);
            return;
        }
        mo5158a((View) null, viewGroup, (GSYVideoPlayer) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: Q */
    public void m5172Q() {
        removeCallbacks(this.f30488K);
        postDelayed(this.f30488K, 500L);
    }

    /* renamed from: R */
    protected boolean m5171R() {
        int currentVideoHeight = getCurrentVideoHeight();
        int currentVideoWidth = getCurrentVideoWidth();
        Debuger.m5578a("GSYVideoBase isVerticalVideo  videoHeight " + currentVideoHeight + " videoWidth " + currentVideoWidth);
        StringBuilder sb = new StringBuilder();
        sb.append("GSYVideoBase isVerticalVideo  mRotate ");
        sb.append(this.f30518S);
        Debuger.m5578a(sb.toString());
        if (currentVideoHeight <= 0 || currentVideoWidth <= 0) {
            return false;
        }
        return (this.f30518S == 90 || this.f30518S == 270) ? currentVideoWidth > currentVideoHeight : currentVideoHeight > currentVideoWidth;
    }

    /* renamed from: S */
    protected boolean m5170S() {
        boolean z = this.f30483F;
        if (m5153ac()) {
            return true;
        }
        return z;
    }

    /* renamed from: T */
    protected void m5169T() {
        OrientationUtils nVar;
        if (this.f30601bm) {
            boolean U = m5168U();
            Debuger.m5578a("GSYVideoBase onPrepared isVerticalFullByVideoSize " + U);
            if (U && (nVar = this.f30486I) != null) {
                nVar.m5322b();
            }
        }
    }

    /* renamed from: U */
    public boolean m5168U() {
        return m5171R() && m5153ac();
    }

    /* renamed from: a */
    public void m5162a(Activity activity, Configuration configuration, OrientationUtils nVar) {
        m5161a(activity, configuration, nVar, true, true);
    }

    /* renamed from: a */
    public void m5161a(Activity activity, Configuration configuration, OrientationUtils nVar, boolean z, boolean z2) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != 2) {
            if (m5101aN() && !m5168U()) {
                mo5089b(activity);
            }
            if (nVar != null) {
                nVar.m5323a(true);
            }
        } else if (!m5101aN()) {
            mo4423a(activity, z, z2);
        }
    }

    /* renamed from: a */
    public GSYBaseVideoPlayer mo4423a(final Context context, boolean z, boolean z2) {
        boolean z3;
        this.f30489x = ((Activity) context).getWindow().getDecorView().getSystemUiVisibility();
        CommonUtil.m5592a(context, z, z2);
        if (this.f30558aq) {
            CommonUtil.m5585d(context);
        }
        this.f30478A = z;
        this.f30479B = z2;
        this.f30490y = new int[2];
        this.f30491z = new int[2];
        final ViewGroup viewGroup = getViewGroup();
        m5157a(viewGroup, getFullId());
        m5152b();
        if (this.f30513N.getChildCount() > 0) {
            this.f30513N.removeAllViews();
        }
        m5151b(context, z2, z);
        m5133aj();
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
            gSYBaseVideoPlayer.setVideoAllCallBack(this.f30586bE);
            mo4419a(this, gSYBaseVideoPlayer);
            if (gSYBaseVideoPlayer.getFullscreenButton() != null) {
                gSYBaseVideoPlayer.getFullscreenButton().setImageResource(getShrinkImageRes());
                gSYBaseVideoPlayer.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (GSYBaseVideoPlayer.this.f30487J == null) {
                            GSYBaseVideoPlayer.this.m5174O();
                        } else {
                            GSYBaseVideoPlayer.this.f30487J.onClick(view);
                        }
                    }
                });
            }
            if (gSYBaseVideoPlayer.getBackButton() != null) {
                gSYBaseVideoPlayer.getBackButton().setVisibility(0);
                gSYBaseVideoPlayer.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (GSYBaseVideoPlayer.this.f30487J == null) {
                            GSYBaseVideoPlayer.this.m5174O();
                        } else {
                            GSYBaseVideoPlayer.this.f30487J.onClick(view);
                        }
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            final FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackgroundColor(ViewCompat.f3799s);
            if (this.f30480C) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(getWidth(), getHeight());
                layoutParams2.setMargins(this.f30490y[0], this.f30490y[1], 0, 0);
                frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
                viewGroup.addView(frameLayout, layoutParams);
                postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C5806k.m4612a(viewGroup);
                        GSYBaseVideoPlayer.this.m5160a(context, gSYBaseVideoPlayer, frameLayout);
                    }
                }, 300L);
            } else {
                frameLayout.addView(gSYBaseVideoPlayer, new FrameLayout.LayoutParams(getWidth(), getHeight()));
                viewGroup.addView(frameLayout, layoutParams);
                gSYBaseVideoPlayer.setVisibility(4);
                frameLayout.setVisibility(4);
                m5160a(context, gSYBaseVideoPlayer, frameLayout);
            }
            gSYBaseVideoPlayer.m5146ad();
            gSYBaseVideoPlayer.m5134ai();
            getGSYVideoManager().mo5060b(this);
            getGSYVideoManager().mo5067a(gSYBaseVideoPlayer);
            m5172Q();
            return gSYBaseVideoPlayer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public GSYBaseVideoPlayer mo5159a(Point point, boolean z, boolean z2) {
        ViewGroup viewGroup = getViewGroup();
        m5157a(viewGroup, getSmallId());
        if (this.f30513N.getChildCount() > 0) {
            this.f30513N.removeAllViews();
        }
        try {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext());
            gSYBaseVideoPlayer.setId(getSmallId());
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(this.f30613by);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(point.x, point.y);
            int f = CommonUtil.m5583f(this.f30613by) - point.x;
            int g = CommonUtil.m5582g(this.f30613by) - point.y;
            if (z) {
                g -= CommonUtil.m5596a((Activity) this.f30613by);
            }
            if (z2) {
                g -= CommonUtil.m5586c(this.f30613by);
            }
            layoutParams2.setMargins(f, g, 0, 0);
            frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
            viewGroup.addView(frameLayout, layoutParams);
            mo4419a(this, gSYBaseVideoPlayer);
            gSYBaseVideoPlayer.setIsTouchWiget(false);
            gSYBaseVideoPlayer.m5146ad();
            gSYBaseVideoPlayer.mo4387q();
            gSYBaseVideoPlayer.setVideoAllCallBack(this.f30586bE);
            gSYBaseVideoPlayer.setSmallVideoTextureView(new SmallVideoTouch(gSYBaseVideoPlayer, f, g));
            getGSYVideoManager().mo5060b(this);
            getGSYVideoManager().mo5067a(gSYBaseVideoPlayer);
            if (this.f30586bE != null) {
                Debuger.m5571c("onEnterSmallWidget");
                this.f30586bE.mo5673p(this.f30614bz, this.f30583bB, gSYBaseVideoPlayer);
            }
            return gSYBaseVideoPlayer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: V */
    public void m5167V() {
        ViewGroup viewGroup = getViewGroup();
        GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) viewGroup.findViewById(getSmallId());
        m5157a(viewGroup, getSmallId());
        this.f30590bb = getGSYVideoManager().mo5053k();
        if (gSYVideoPlayer != null) {
            mo4419a(gSYVideoPlayer, this);
        }
        getGSYVideoManager().mo5067a(getGSYVideoManager().mo5055i());
        getGSYVideoManager().mo5060b((GSYMediaPlayerListener) null);
        setStateAndUi(this.f30590bb);
        m5146ad();
        this.f30598bj = System.currentTimeMillis();
        if (this.f30586bE != null) {
            Debuger.m5578a("onQuitSmallWidget");
            this.f30586bE.mo5674o(this.f30614bz, this.f30583bB, this);
        }
    }

    /* renamed from: W */
    public boolean m5166W() {
        return this.f30480C;
    }

    public void setShowFullAnimation(boolean z) {
        this.f30480C = z;
    }

    /* renamed from: X */
    public boolean m5165X() {
        if (this.f30484G) {
            return false;
        }
        return this.f30481D;
    }

    public void setRotateViewAuto(boolean z) {
        this.f30481D = z;
        OrientationUtils nVar = this.f30486I;
        if (nVar != null) {
            nVar.m5323a(z);
        }
    }

    /* renamed from: Y */
    public boolean m5164Y() {
        return this.f30483F;
    }

    public void setLockLand(boolean z) {
        this.f30483F = z;
    }

    /* renamed from: Z */
    public boolean m5163Z() {
        return this.f30482E;
    }

    public void setRotateWithSystem(boolean z) {
        this.f30482E = z;
    }

    public GSYVideoPlayer getFullWindowPlayer() {
        View findViewById = ((ViewGroup) CommonUtil.m5589b(getContext()).findViewById(16908290)).findViewById(getFullId());
        if (findViewById != null) {
            return (GSYVideoPlayer) findViewById;
        }
        return null;
    }

    public GSYVideoPlayer getSmallWindowPlayer() {
        View findViewById = ((ViewGroup) CommonUtil.m5589b(getContext()).findViewById(16908290)).findViewById(getSmallId());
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
        this.f30487J = onClickListener;
    }

    public void setFullHideActionBar(boolean z) {
        this.f30478A = z;
    }

    public void setFullHideStatusBar(boolean z) {
        this.f30479B = z;
    }

    /* renamed from: aa */
    public boolean m5155aa() {
        return this.f30478A;
    }

    /* renamed from: ab */
    public boolean m5154ab() {
        return this.f30479B;
    }

    public int getSaveBeforeFullSystemUiVisibility() {
        return this.f30489x;
    }

    public void setSaveBeforeFullSystemUiVisibility(int i) {
        this.f30489x = i;
    }

    /* renamed from: ac */
    public boolean m5153ac() {
        return this.f30484G;
    }

    public void setAutoFullWithSize(boolean z) {
        this.f30484G = z;
    }
}
