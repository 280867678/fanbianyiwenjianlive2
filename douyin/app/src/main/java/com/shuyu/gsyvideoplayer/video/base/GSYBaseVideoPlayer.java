package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.k.n;
import com.transitionseverywhere.k;

/* loaded from: classes2.dex */
public abstract class GSYBaseVideoPlayer extends GSYVideoControlView {
    protected int i2;
    protected int[] j2;
    protected int[] k2;
    protected View s2;
    protected n t2;
    protected View.OnClickListener u2;
    protected boolean l2 = false;
    protected boolean m2 = false;
    protected boolean n2 = true;
    protected boolean o2 = true;
    protected boolean p2 = true;
    protected boolean q2 = false;
    protected boolean r2 = false;
    protected Runnable v2 = new e();

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseVideoPlayer.this.y0();
            GSYBaseVideoPlayer.this.I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        final /* synthetic */ boolean o0;
        final /* synthetic */ boolean p0;
        final /* synthetic */ GSYBaseVideoPlayer q0;
        final /* synthetic */ FrameLayout r0;

        b(boolean z, boolean z2, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
            this.o0 = z;
            this.p0 = z2;
            this.q0 = gSYBaseVideoPlayer;
            this.r0 = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.shuyu.gsyvideoplayer.k.c.b("GSYVideoBase resolveFullVideoShow isVerticalFullByVideoSize " + this.o0);
            if (!this.o0 && this.p0 && GSYBaseVideoPlayer.this.t2.b() != 1) {
                GSYBaseVideoPlayer.this.t2.j();
            }
            this.q0.setVisibility(0);
            this.r0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYBaseVideoPlayer.this.u0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        final /* synthetic */ View o0;
        final /* synthetic */ ViewGroup p0;
        final /* synthetic */ GSYVideoPlayer q0;

        d(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
            this.o0 = view;
            this.p0 = viewGroup;
            this.q0 = gSYVideoPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            GSYBaseVideoPlayer.this.a(this.o0, this.p0, this.q0);
        }
    }

    /* loaded from: classes2.dex */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            GSYVideoPlayer fullWindowPlayer = GSYBaseVideoPlayer.this.getFullWindowPlayer();
            if (fullWindowPlayer != null && (i = fullWindowPlayer.x0) != (i2 = GSYBaseVideoPlayer.this.x0) && i == 3 && i2 != 1) {
                fullWindowPlayer.setStateAndUi(i2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = GSYBaseVideoPlayer.this;
            View.OnClickListener onClickListener = gSYBaseVideoPlayer.u2;
            if (onClickListener == null) {
                gSYBaseVideoPlayer.x0();
            } else {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = GSYBaseVideoPlayer.this;
            View.OnClickListener onClickListener = gSYBaseVideoPlayer.u2;
            if (onClickListener == null) {
                gSYBaseVideoPlayer.x0();
            } else {
                onClickListener.onClick(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements Runnable {
        final /* synthetic */ ViewGroup o0;
        final /* synthetic */ Context p0;
        final /* synthetic */ GSYBaseVideoPlayer q0;
        final /* synthetic */ FrameLayout r0;

        h(ViewGroup viewGroup, Context context, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
            this.o0 = viewGroup;
            this.p0 = context;
            this.q0 = gSYBaseVideoPlayer;
            this.r0 = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.b(this.o0);
            GSYBaseVideoPlayer.this.a(this.p0, this.q0, this.r0);
        }
    }

    public GSYBaseVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    private void J0() {
        if (this.x0 == 5 && this.p0 != null) {
            Bitmap bitmap = this.r0;
            if ((bitmap == null || bitmap.isRecycled()) && this.N0) {
                try {
                    k();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.r0 = null;
                }
            }
        }
    }

    private ViewGroup getViewGroup() {
        return (ViewGroup) com.shuyu.gsyvideoplayer.k.b.h(getContext()).findViewById(16908290);
    }

    public boolean A0() {
        return this.l2;
    }

    public boolean B0() {
        return this.m2;
    }

    public boolean C0() {
        return this.q2;
    }

    protected boolean D0() {
        boolean z = this.q2;
        if (z0()) {
            return true;
        }
        return z;
    }

    public boolean E0() {
        if (this.r2) {
            return false;
        }
        return this.o2;
    }

    public boolean F0() {
        return this.p2;
    }

    public boolean G0() {
        return this.n2;
    }

    public boolean H0() {
        return I0() && z0();
    }

    protected boolean I0() {
        int currentVideoHeight = getCurrentVideoHeight();
        int currentVideoWidth = getCurrentVideoWidth();
        com.shuyu.gsyvideoplayer.k.c.b("GSYVideoBase isVerticalVideo  videoHeight " + currentVideoHeight + " videoWidth " + currentVideoWidth);
        StringBuilder sb = new StringBuilder();
        sb.append("GSYVideoBase isVerticalVideo  mRotate ");
        sb.append(this.v0);
        com.shuyu.gsyvideoplayer.k.c.b(sb.toString());
        if (currentVideoHeight <= 0 || currentVideoWidth <= 0) {
            return false;
        }
        int i = this.v0;
        if (i == 90 || i == 270) {
            if (currentVideoWidth <= currentVideoHeight) {
                return false;
            }
        } else if (currentVideoHeight <= currentVideoWidth) {
            return false;
        }
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void a() {
        super.a();
        v0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        super.b(context);
        this.s2 = findViewById(R.id.small_close);
    }

    @Override // com.shuyu.gsyvideoplayer.g.a
    public void e() {
        x0();
    }

    public GSYBaseVideoPlayer getCurrentPlayer() {
        if (getFullWindowPlayer() != null) {
            return getFullWindowPlayer();
        }
        return getSmallWindowPlayer() != null ? getSmallWindowPlayer() : this;
    }

    protected abstract int getFullId();

    public GSYVideoPlayer getFullWindowPlayer() {
        View findViewById = ((ViewGroup) com.shuyu.gsyvideoplayer.k.b.h(getContext()).findViewById(16908290)).findViewById(getFullId());
        if (findViewById != null) {
            return (GSYVideoPlayer) findViewById;
        }
        return null;
    }

    public int getSaveBeforeFullSystemUiVisibility() {
        return this.i2;
    }

    protected abstract int getSmallId();

    public GSYVideoPlayer getSmallWindowPlayer() {
        View findViewById = ((ViewGroup) com.shuyu.gsyvideoplayer.k.b.h(getContext()).findViewById(16908290)).findViewById(getSmallId());
        if (findViewById != null) {
            return (GSYVideoPlayer) findViewById;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void l0() {
        super.l0();
        if (!this.K1) {
            n nVar = this.t2;
            if (nVar != null) {
                nVar.d(E0());
                return;
            }
            return;
        }
        n nVar2 = this.t2;
        if (nVar2 != null) {
            nVar2.d(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    protected void m() {
        SeekBar seekBar = this.Q1;
        if (seekBar != null) {
            seekBar.setOnTouchListener(null);
            this.Q1.setVisibility(4);
        }
        ImageView imageView = this.R1;
        if (imageView != null) {
            imageView.setOnTouchListener(null);
            this.R1.setVisibility(4);
        }
        TextView textView = this.U1;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ViewGroup viewGroup = this.q0;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        View view = this.s2;
        if (view != null) {
            view.setVisibility(0);
            this.s2.setOnClickListener(new a());
        }
    }

    public void setAutoFullWithSize(boolean z) {
        this.r2 = z;
    }

    public void setBackFromFullScreenListener(View.OnClickListener onClickListener) {
        this.u2 = onClickListener;
    }

    public void setFullHideActionBar(boolean z) {
        this.l2 = z;
    }

    public void setFullHideStatusBar(boolean z) {
        this.m2 = z;
    }

    public void setLockLand(boolean z) {
        this.q2 = z;
    }

    public void setRotateViewAuto(boolean z) {
        this.o2 = z;
        n nVar = this.t2;
        if (nVar != null) {
            nVar.d(z);
        }
    }

    public void setRotateWithSystem(boolean z) {
        this.p2 = z;
    }

    public void setSaveBeforeFullSystemUiVisibility(int i) {
        this.i2 = i;
    }

    public void setShowFullAnimation(boolean z) {
        this.n2 = z;
    }

    protected void u0() {
        ViewGroup viewGroup = getViewGroup();
        View findViewById = viewGroup.findViewById(getFullId());
        if (findViewById != null) {
            GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) findViewById;
            a((GSYBaseVideoPlayer) gSYVideoPlayer);
            if (this.n2) {
                k.b(viewGroup);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                int[] iArr = this.j2;
                layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                int[] iArr2 = this.k2;
                layoutParams.width = iArr2[0];
                layoutParams.height = iArr2[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                postDelayed(new d(findViewById, viewGroup, gSYVideoPlayer), 400L);
                return;
            }
            a(findViewById, viewGroup, gSYVideoPlayer);
            return;
        }
        a((View) null, viewGroup, (GSYVideoPlayer) null);
    }

    protected void v0() {
        n nVar;
        if (this.I0) {
            boolean H0 = H0();
            com.shuyu.gsyvideoplayer.k.c.b("GSYVideoBase onPrepared isVerticalFullByVideoSize " + H0);
            if (H0 && (nVar = this.t2) != null) {
                nVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w0() {
        removeCallbacks(this.v2);
        postDelayed(this.v2, 500L);
    }

    protected void x0() {
        int i;
        this.I0 = false;
        n nVar = this.t2;
        if (nVar != null) {
            i = nVar.a();
            this.t2.d(false);
            n nVar2 = this.t2;
            if (nVar2 != null) {
                nVar2.i();
                this.t2 = null;
            }
        } else {
            i = 0;
        }
        if (!this.n2) {
            i = 0;
        }
        View findViewById = getViewGroup().findViewById(getFullId());
        if (findViewById != null) {
            ((GSYVideoPlayer) findViewById).I0 = false;
        }
        postDelayed(new c(), i);
    }

    public void y0() {
        ViewGroup viewGroup = getViewGroup();
        GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) viewGroup.findViewById(getSmallId());
        a(viewGroup, getSmallId());
        this.x0 = getGSYVideoManager().h();
        if (gSYVideoPlayer != null) {
            a(gSYVideoPlayer, this);
        }
        getGSYVideoManager().b(getGSYVideoManager().n());
        getGSYVideoManager().a((com.shuyu.gsyvideoplayer.g.a) null);
        setStateAndUi(this.x0);
        i();
        this.F0 = System.currentTimeMillis();
        if (this.a1 != null) {
            com.shuyu.gsyvideoplayer.k.c.b("onQuitSmallWidget");
            this.a1.q(this.V0, this.X0, this);
        }
    }

    public boolean z0() {
        return this.r2;
    }

    private void b(Context context, boolean z, boolean z2) {
        getLocationOnScreen(this.j2);
        int e2 = com.shuyu.gsyvideoplayer.k.b.e(context);
        int a2 = com.shuyu.gsyvideoplayer.k.b.a((Activity) context);
        if (z) {
            int[] iArr = this.j2;
            iArr[1] = iArr[1] - e2;
        }
        if (z2) {
            int[] iArr2 = this.j2;
            iArr2[1] = iArr2[1] - a2;
        }
        this.k2[0] = getWidth();
        this.k2[1] = getHeight();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void a(int i, int i2) {
        super.a(i, i2);
        if (i == getGSYVideoManager().c()) {
            v0();
        }
    }

    private void a(ViewGroup viewGroup, int i) {
        View findViewById = viewGroup.findViewById(i);
        if (findViewById != null && findViewById.getParent() != null) {
            viewGroup.removeView((ViewGroup) findViewById.getParent());
        }
    }

    public GSYBaseVideoPlayer(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        gSYBaseVideoPlayer2.K0 = gSYBaseVideoPlayer.K0;
        gSYBaseVideoPlayer2.T0 = gSYBaseVideoPlayer.T0;
        gSYBaseVideoPlayer2.y0 = gSYBaseVideoPlayer.y0;
        gSYBaseVideoPlayer2.s0 = gSYBaseVideoPlayer.s0;
        gSYBaseVideoPlayer2.r0 = gSYBaseVideoPlayer.r0;
        gSYBaseVideoPlayer2.G1 = gSYBaseVideoPlayer.G1;
        gSYBaseVideoPlayer2.r1 = gSYBaseVideoPlayer.r1;
        gSYBaseVideoPlayer2.s1 = gSYBaseVideoPlayer.s1;
        gSYBaseVideoPlayer2.v0 = gSYBaseVideoPlayer.v0;
        gSYBaseVideoPlayer2.N0 = gSYBaseVideoPlayer.N0;
        gSYBaseVideoPlayer2.t1 = gSYBaseVideoPlayer.t1;
        gSYBaseVideoPlayer2.y1 = gSYBaseVideoPlayer.y1;
        gSYBaseVideoPlayer2.L0 = gSYBaseVideoPlayer.L0;
        gSYBaseVideoPlayer2.Y0 = gSYBaseVideoPlayer.Y0;
        gSYBaseVideoPlayer2.p2 = gSYBaseVideoPlayer.p2;
        gSYBaseVideoPlayer2.C0 = gSYBaseVideoPlayer.C0;
        gSYBaseVideoPlayer2.t0 = gSYBaseVideoPlayer.t0;
        gSYBaseVideoPlayer2.w0 = gSYBaseVideoPlayer.w0;
        gSYBaseVideoPlayer2.u2 = gSYBaseVideoPlayer.u2;
        gSYBaseVideoPlayer2.g2 = gSYBaseVideoPlayer.g2;
        gSYBaseVideoPlayer2.Q0 = gSYBaseVideoPlayer.Q0;
        gSYBaseVideoPlayer2.P0 = gSYBaseVideoPlayer.P0;
        gSYBaseVideoPlayer2.O0 = gSYBaseVideoPlayer.O0;
        gSYBaseVideoPlayer2.R0 = gSYBaseVideoPlayer.R0;
        gSYBaseVideoPlayer2.a1 = gSYBaseVideoPlayer.a1;
        gSYBaseVideoPlayer2.l2 = gSYBaseVideoPlayer.l2;
        gSYBaseVideoPlayer2.m2 = gSYBaseVideoPlayer.m2;
        gSYBaseVideoPlayer2.r2 = gSYBaseVideoPlayer.r2;
        if (gSYBaseVideoPlayer.M1) {
            gSYBaseVideoPlayer2.b(gSYBaseVideoPlayer.V0, gSYBaseVideoPlayer.H0, gSYBaseVideoPlayer.Z0, gSYBaseVideoPlayer.b1, gSYBaseVideoPlayer.X0);
            gSYBaseVideoPlayer2.W0 = gSYBaseVideoPlayer.W0;
        } else {
            gSYBaseVideoPlayer2.a(gSYBaseVideoPlayer.V0, gSYBaseVideoPlayer.H0, gSYBaseVideoPlayer.Z0, gSYBaseVideoPlayer.b1, gSYBaseVideoPlayer.X0);
        }
        gSYBaseVideoPlayer2.setLooping(gSYBaseVideoPlayer.u());
        gSYBaseVideoPlayer2.setIsTouchWigetFull(gSYBaseVideoPlayer.I1);
        gSYBaseVideoPlayer2.a(gSYBaseVideoPlayer.getSpeed(), gSYBaseVideoPlayer.M0);
        gSYBaseVideoPlayer2.setStateAndUi(gSYBaseVideoPlayer.x0);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    private void a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        if (gSYBaseVideoPlayer.x0 == 5 && gSYBaseVideoPlayer.p0 != null && this.N0) {
            Bitmap bitmap = gSYBaseVideoPlayer.r0;
            if (bitmap != null && !bitmap.isRecycled() && this.N0) {
                this.r0 = gSYBaseVideoPlayer.r0;
            } else if (this.N0) {
                try {
                    k();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.r0 = null;
                }
            }
        }
    }

    protected void a(Context context, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
        this.t2 = new n((Activity) context, gSYBaseVideoPlayer);
        this.t2.d(E0());
        this.t2.e(this.p2);
        gSYBaseVideoPlayer.t2 = this.t2;
        boolean H0 = H0();
        boolean D0 = D0();
        if (G0()) {
            postDelayed(new b(H0, D0, gSYBaseVideoPlayer, frameLayout), 300L);
        } else {
            if (!H0 && D0) {
                this.t2.j();
            }
            gSYBaseVideoPlayer.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        if (this.a1 != null) {
            com.shuyu.gsyvideoplayer.k.c.a("onEnterFullscreen");
            this.a1.m(this.V0, this.X0, gSYBaseVideoPlayer);
        }
        this.I0 = true;
        w0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (!(view == null || view.getParent() == null)) {
            viewGroup.removeView((ViewGroup) view.getParent());
        }
        this.x0 = getGSYVideoManager().h();
        if (gSYVideoPlayer != null) {
            a(gSYVideoPlayer, this);
        }
        getGSYVideoManager().b(getGSYVideoManager().n());
        getGSYVideoManager().a((com.shuyu.gsyvideoplayer.g.a) null);
        setStateAndUi(this.x0);
        i();
        this.F0 = System.currentTimeMillis();
        if (this.a1 != null) {
            com.shuyu.gsyvideoplayer.k.c.a("onQuitFullscreen");
            this.a1.i(this.V0, this.X0, this);
        }
        this.I0 = false;
        if (this.F1) {
            com.shuyu.gsyvideoplayer.k.b.a(this.U0, this.i2);
        }
        com.shuyu.gsyvideoplayer.k.b.b(this.U0, this.l2, this.m2);
        getFullscreenButton().setImageResource(getEnlargeImageRes());
    }

    public void a(Activity activity, Configuration configuration, n nVar) {
        a(activity, configuration, nVar, true, true);
    }

    public void a(Activity activity, Configuration configuration, n nVar, boolean z, boolean z2) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != 2) {
            if (s() && !H0()) {
                a(activity);
            }
            if (nVar != null) {
                nVar.d(true);
            }
        } else if (!s()) {
            a(activity, z, z2);
        }
    }

    public GSYBaseVideoPlayer a(Context context, boolean z, boolean z2) {
        boolean z3;
        this.i2 = ((Activity) context).getWindow().getDecorView().getSystemUiVisibility();
        com.shuyu.gsyvideoplayer.k.b.a(context, z, z2);
        if (this.F1) {
            com.shuyu.gsyvideoplayer.k.b.f(context);
        }
        this.l2 = z;
        this.m2 = z2;
        this.j2 = new int[2];
        this.k2 = new int[2];
        ViewGroup viewGroup = getViewGroup();
        a(viewGroup, getFullId());
        J0();
        if (this.q0.getChildCount() > 0) {
            this.q0.removeAllViews();
        }
        b(context, z2, z);
        Q();
        try {
            getClass().getConstructor(Context.class, Boolean.class);
            z3 = true;
        } catch (Exception unused) {
            z3 = false;
        }
        try {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = !z3 ? (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext()) : (GSYBaseVideoPlayer) getClass().getConstructor(Context.class, Boolean.class).newInstance(getActivityContext(), true);
            gSYBaseVideoPlayer.setId(getFullId());
            gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
            gSYBaseVideoPlayer.setVideoAllCallBack(this.a1);
            a(this, gSYBaseVideoPlayer);
            if (gSYBaseVideoPlayer.getFullscreenButton() != null) {
                gSYBaseVideoPlayer.getFullscreenButton().setImageResource(getShrinkImageRes());
                gSYBaseVideoPlayer.getFullscreenButton().setOnClickListener(new f());
            }
            if (gSYBaseVideoPlayer.getBackButton() != null) {
                gSYBaseVideoPlayer.getBackButton().setVisibility(0);
                gSYBaseVideoPlayer.getBackButton().setOnClickListener(new g());
            }
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setBackgroundColor(ViewCompat.t);
            if (this.n2) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(getWidth(), getHeight());
                layoutParams2.setMargins(this.j2[0], this.j2[1], 0, 0);
                frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
                viewGroup.addView(frameLayout, layoutParams);
                postDelayed(new h(viewGroup, context, gSYBaseVideoPlayer, frameLayout), 300L);
            } else {
                frameLayout.addView(gSYBaseVideoPlayer, new FrameLayout.LayoutParams(getWidth(), getHeight()));
                viewGroup.addView(frameLayout, layoutParams);
                gSYBaseVideoPlayer.setVisibility(4);
                frameLayout.setVisibility(4);
                a(context, gSYBaseVideoPlayer, frameLayout);
            }
            gSYBaseVideoPlayer.i();
            gSYBaseVideoPlayer.r0();
            getGSYVideoManager().a(this);
            getGSYVideoManager().b(gSYBaseVideoPlayer);
            w0();
            return gSYBaseVideoPlayer;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public GSYBaseVideoPlayer a(Point point, boolean z, boolean z2) {
        ViewGroup viewGroup = getViewGroup();
        a(viewGroup, getSmallId());
        if (this.q0.getChildCount() > 0) {
            this.q0.removeAllViews();
        }
        try {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(Context.class).newInstance(getActivityContext());
            gSYBaseVideoPlayer.setId(getSmallId());
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            FrameLayout frameLayout = new FrameLayout(this.U0);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(point.x, point.y);
            int d2 = com.shuyu.gsyvideoplayer.k.b.d(this.U0) - point.x;
            int c2 = com.shuyu.gsyvideoplayer.k.b.c(this.U0) - point.y;
            if (z) {
                c2 -= com.shuyu.gsyvideoplayer.k.b.a((Activity) this.U0);
            }
            if (z2) {
                c2 -= com.shuyu.gsyvideoplayer.k.b.e(this.U0);
            }
            layoutParams2.setMargins(d2, c2, 0, 0);
            frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
            viewGroup.addView(frameLayout, layoutParams);
            a(this, gSYBaseVideoPlayer);
            gSYBaseVideoPlayer.setIsTouchWiget(false);
            gSYBaseVideoPlayer.i();
            gSYBaseVideoPlayer.n0();
            gSYBaseVideoPlayer.setVideoAllCallBack(this.a1);
            gSYBaseVideoPlayer.setSmallVideoTextureView(new com.shuyu.gsyvideoplayer.l.a(gSYBaseVideoPlayer, d2, c2));
            getGSYVideoManager().a(this);
            getGSYVideoManager().b(gSYBaseVideoPlayer);
            if (this.a1 != null) {
                com.shuyu.gsyvideoplayer.k.c.a("onEnterSmallWidget");
                this.a1.a(this.V0, this.X0, gSYBaseVideoPlayer);
            }
            return gSYBaseVideoPlayer;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
