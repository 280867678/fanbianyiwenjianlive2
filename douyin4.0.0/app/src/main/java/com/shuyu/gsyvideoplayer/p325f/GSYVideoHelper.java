package com.shuyu.gsyvideoplayer.p325f;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.p320a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p322c.LockClickListener;
import com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.transitionseverywhere.C6878k;
import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.f.e */
/* loaded from: classes2.dex */
public class GSYVideoHelper {

    /* renamed from: a */
    private String f33768a;

    /* renamed from: b */
    private StandardGSYVideoPlayer f33769b;

    /* renamed from: c */
    private ViewGroup f33770c;

    /* renamed from: d */
    private ViewGroup f33771d;

    /* renamed from: e */
    private ViewGroup f33772e;

    /* renamed from: f */
    private ViewGroup.LayoutParams f33773f;

    /* renamed from: g */
    private OrientationUtils f33774g;

    /* renamed from: h */
    private C6729a f33775h;

    /* renamed from: i */
    private Context f33776i;

    /* renamed from: j */
    private int f33777j;

    /* renamed from: k */
    private int f33778k;

    /* renamed from: l */
    private boolean f33779l;

    /* renamed from: m */
    private boolean f33780m;

    /* renamed from: n */
    private int[] f33781n;

    /* renamed from: o */
    private int[] f33782o;

    /* renamed from: p */
    private Handler f33783p;

    public GSYVideoHelper(Context context) {
        this(context, new StandardGSYVideoPlayer(context));
    }

    public GSYVideoHelper(Context context, StandardGSYVideoPlayer standardGSYVideoPlayer) {
        this.f33768a = "NULL";
        this.f33777j = -1;
        this.f33783p = new Handler();
        this.f33769b = standardGSYVideoPlayer;
        this.f33776i = context;
        this.f33771d = (ViewGroup) CommonUtil.m5510b(context).findViewById(16908290);
    }

    /* renamed from: l */
    private void m5448l() {
        this.f33778k = ((Activity) this.f33776i).getWindow().getDecorView().getSystemUiVisibility();
        CommonUtil.m5513a(this.f33776i, this.f33775h.m5425a(), this.f33775h.m5424b());
        if (this.f33775h.m5414l()) {
            CommonUtil.m5506d(this.f33776i);
        }
        this.f33779l = true;
        ViewGroup viewGroup = (ViewGroup) this.f33769b.getParent();
        this.f33773f = this.f33769b.getLayoutParams();
        if (viewGroup != null) {
            this.f33772e = viewGroup;
            viewGroup.removeView(this.f33769b);
        }
        this.f33769b.setIfCurrentIsFullscreen(true);
        this.f33769b.getFullscreenButton().setImageResource(this.f33769b.getShrinkImageRes());
        this.f33769b.getBackButton().setVisibility(0);
        this.f33774g = new OrientationUtils((Activity) this.f33776i, this.f33769b);
        this.f33774g.m5244a(this.f33775h.m5411o());
        this.f33769b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GSYVideoHelper eVar = GSYVideoHelper.this;
                eVar.m5471a((GSYVideoPlayer) eVar.f33769b);
            }
        });
        if (!this.f33775h.m5413m()) {
            m5446m();
        } else if (this.f33770c instanceof FrameLayout) {
            m5444n();
        } else {
            m5446m();
        }
    }

    /* renamed from: m */
    private void m5446m() {
        ViewGroup viewGroup;
        if (this.f33775h.m5413m() && (viewGroup = this.f33770c) != null) {
            viewGroup.setBackgroundColor(ViewCompat.f5179s);
        }
        m5484a(0);
        ViewGroup viewGroup2 = this.f33770c;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.f33769b);
        } else {
            this.f33771d.addView(this.f33769b);
        }
    }

    /* renamed from: n */
    private void m5444n() {
        this.f33781n = new int[2];
        this.f33782o = new int[2];
        m5481a(this.f33776i, this.f33775h.m5425a(), this.f33775h.m5424b());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this.f33776i);
        frameLayout.setBackgroundColor(ViewCompat.f5179s);
        int[] iArr = this.f33782o;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
        int[] iArr2 = this.f33781n;
        layoutParams2.setMargins(iArr2[0], iArr2[1], 0, 0);
        frameLayout.addView(this.f33769b, layoutParams2);
        ViewGroup viewGroup = this.f33770c;
        if (viewGroup != null) {
            viewGroup.addView(frameLayout, layoutParams);
        } else {
            this.f33771d.addView(frameLayout, layoutParams);
        }
        this.f33783p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.2
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoHelper.this.f33770c != null) {
                    C6878k.m4528a(GSYVideoHelper.this.f33770c);
                } else {
                    C6878k.m4528a(GSYVideoHelper.this.f33771d);
                }
                GSYVideoHelper eVar = GSYVideoHelper.this;
                eVar.m5472a((GSYBaseVideoPlayer) eVar.f33769b);
                GSYVideoHelper.this.m5484a(600);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5472a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m5442o() {
        int b = this.f33774g.m5243b();
        if (!this.f33775h.m5413m()) {
            b = 0;
        }
        this.f33783p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.3
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoHelper.this.f33779l = false;
                GSYVideoHelper.this.m5441p();
                if (GSYVideoHelper.this.f33770c != null) {
                    GSYVideoHelper.this.f33770c.removeAllViews();
                }
                if (GSYVideoHelper.this.f33769b.getParent() != null) {
                    ((ViewGroup) GSYVideoHelper.this.f33769b.getParent()).removeView(GSYVideoHelper.this.f33769b);
                }
                GSYVideoHelper.this.f33774g.m5244a(false);
                GSYVideoHelper.this.f33769b.setIfCurrentIsFullscreen(false);
                if (GSYVideoHelper.this.f33770c != null) {
                    GSYVideoHelper.this.f33770c.setBackgroundColor(0);
                }
                GSYVideoHelper.this.f33772e.addView(GSYVideoHelper.this.f33769b, GSYVideoHelper.this.f33773f);
                GSYVideoHelper.this.f33769b.getFullscreenButton().setImageResource(GSYVideoHelper.this.f33769b.getEnlargeImageRes());
                GSYVideoHelper.this.f33769b.getBackButton().setVisibility(8);
                GSYVideoHelper.this.f33769b.setIfCurrentIsFullscreen(false);
                if (GSYVideoHelper.this.f33775h.m5435F() != null) {
                    Debuger.m5499a("onQuitFullscreen");
                    GSYVideoHelper.this.f33775h.m5435F().mo5605e(GSYVideoHelper.this.f33775h.m5439B(), GSYVideoHelper.this.f33775h.m5438C(), GSYVideoHelper.this.f33769b);
                }
                if (GSYVideoHelper.this.f33775h.m5414l()) {
                    CommonUtil.m5514a(GSYVideoHelper.this.f33776i, GSYVideoHelper.this.f33778k);
                }
                CommonUtil.m5508b(GSYVideoHelper.this.f33776i, GSYVideoHelper.this.f33775h.m5425a(), GSYVideoHelper.this.f33775h.m5424b());
            }
        }, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5471a(final GSYVideoPlayer gSYVideoPlayer) {
        if (!this.f33775h.m5413m() || !(this.f33770c instanceof FrameLayout)) {
            m5442o();
            return;
        }
        this.f33783p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.4
            @Override // java.lang.Runnable
            public void run() {
                C6878k.m4528a(GSYVideoHelper.this.f33770c);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                layoutParams.setMargins(GSYVideoHelper.this.f33781n[0], GSYVideoHelper.this.f33781n[1], 0, 0);
                layoutParams.width = GSYVideoHelper.this.f33782o[0];
                layoutParams.height = GSYVideoHelper.this.f33782o[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                GSYVideoHelper.this.f33783p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoHelper.this.m5442o();
                    }
                }, 400L);
            }
        }, this.f33774g.m5243b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5484a(int i) {
        if (this.f33775h.m5410p()) {
            if (i > 0) {
                this.f33783p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (GSYVideoHelper.this.f33774g.m5225g() != 1) {
                            if (GSYVideoHelper.this.f33770c != null) {
                                GSYVideoHelper.this.f33770c.setBackgroundColor(ViewCompat.f5179s);
                            }
                            GSYVideoHelper.this.f33774g.m5249a();
                        }
                    }
                }, i);
            } else if (this.f33774g.m5225g() != 1) {
                ViewGroup viewGroup = this.f33770c;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(ViewCompat.f5179s);
                }
                this.f33774g.m5249a();
            }
        }
        this.f33769b.setIfCurrentIsFullscreen(true);
        if (this.f33775h.m5435F() != null) {
            Debuger.m5499a("onEnterFullscreen");
            this.f33775h.m5435F().mo5608b(this.f33775h.m5439B(), this.f33775h.m5438C(), this.f33769b);
        }
    }

    /* renamed from: a */
    private void m5481a(Context context, boolean z, boolean z2) {
        this.f33772e.getLocationOnScreen(this.f33781n);
        int c = CommonUtil.m5507c(context);
        int a = CommonUtil.m5517a((Activity) context);
        if (z) {
            int[] iArr = this.f33781n;
            iArr[1] = iArr[1] - c;
        }
        if (z2) {
            int[] iArr2 = this.f33781n;
            iArr2[1] = iArr2[1] - a;
        }
        this.f33782o[0] = this.f33772e.getWidth();
        this.f33782o[1] = this.f33772e.getHeight();
    }

    /* renamed from: b */
    private boolean m5469b(int i, String str) {
        return this.f33777j == i && this.f33768a.equals(str);
    }

    /* renamed from: c */
    private boolean m5466c(int i, String str) {
        return m5469b(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m5441p() {
        ViewGroup viewGroup = this.f33771d;
        if (viewGroup == null || viewGroup.indexOfChild(this.f33769b) == -1) {
            return false;
        }
        this.f33771d.removeView(this.f33769b);
        return true;
    }

    /* renamed from: a */
    public void m5483a(int i, View view, String str, ViewGroup viewGroup, View view2) {
        viewGroup.removeAllViews();
        if (!m5466c(i, str)) {
            view2.setVisibility(0);
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        } else if (!this.f33779l) {
            ViewGroup viewGroup2 = (ViewGroup) this.f33769b.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(this.f33769b);
            view2.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m5482a(int i, String str) {
        this.f33777j = i;
        this.f33768a = str;
    }

    /* renamed from: a */
    public void m5485a() {
        if (m5452j()) {
            m5462e();
        }
        this.f33769b.mo5035A();
        C6729a aVar = this.f33775h;
        if (aVar != null) {
            aVar.m5687a(this.f33769b);
            if (this.f33769b.getTitleTextView() != null) {
                this.f33769b.getTitleTextView().setVisibility(8);
            }
            if (this.f33769b.getBackButton() != null) {
                this.f33769b.getBackButton().setVisibility(8);
            }
            if (this.f33769b.getFullscreenButton() != null) {
                this.f33769b.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.e.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        GSYVideoHelper.this.m5470b();
                    }
                });
            }
            this.f33769b.mo4357U_();
            return;
        }
        throw new NullPointerException("mVideoOptionBuilder can't be null");
    }

    /* renamed from: b */
    public void m5470b() {
        if (!this.f33779l) {
            m5448l();
        } else {
            m5471a((GSYVideoPlayer) this.f33769b);
        }
    }

    /* renamed from: c */
    public boolean m5467c() {
        ViewGroup viewGroup = this.f33770c;
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            ViewGroup viewGroup2 = this.f33771d;
            if (viewGroup2 == null || viewGroup2.indexOfChild(this.f33769b) == -1) {
                return false;
            }
            m5471a((GSYVideoPlayer) this.f33769b);
            return true;
        }
        m5471a((GSYVideoPlayer) this.f33769b);
        return true;
    }

    /* renamed from: d */
    public void m5464d() {
        m5441p();
        ViewGroup viewGroup = (ViewGroup) this.f33769b.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f33777j = -1;
        this.f33768a = "NULL";
        OrientationUtils nVar = this.f33774g;
        if (nVar != null) {
            nVar.m5233d();
        }
    }

    /* renamed from: a */
    public void m5480a(Point point, boolean z, boolean z2) {
        if (this.f33769b.getCurrentState() == 2) {
            this.f33769b.mo5080a(point, z, z2);
            this.f33780m = true;
        }
    }

    /* renamed from: e */
    public void m5462e() {
        this.f33780m = false;
        this.f33769b.m5087W();
    }

    /* renamed from: a */
    public void m5479a(ViewGroup viewGroup) {
        this.f33770c = viewGroup;
    }

    /* renamed from: f */
    public boolean m5460f() {
        return this.f33779l;
    }

    /* renamed from: a */
    public void m5478a(C6729a aVar) {
        this.f33775h = aVar;
    }

    /* renamed from: g */
    public GSYVideoOptionBuilder m5458g() {
        return this.f33775h;
    }

    /* renamed from: h */
    public int m5456h() {
        return this.f33777j;
    }

    /* renamed from: i */
    public String m5454i() {
        return this.f33768a;
    }

    /* renamed from: j */
    public boolean m5452j() {
        return this.f33780m;
    }

    /* renamed from: k */
    public StandardGSYVideoPlayer m5450k() {
        return this.f33769b;
    }

    /* compiled from: GSYVideoHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.e$a */
    /* loaded from: classes2.dex */
    public static class C6729a extends GSYVideoOptionBuilder {

        /* renamed from: S */
        protected boolean f33792S;

        /* renamed from: T */
        protected boolean f33793T;

        /* renamed from: a */
        public boolean m5425a() {
            return this.f33792S;
        }

        /* renamed from: u */
        public C6729a m5404u(boolean z) {
            this.f33792S = z;
            return this;
        }

        /* renamed from: b */
        public boolean m5424b() {
            return this.f33793T;
        }

        /* renamed from: v */
        public C6729a m5402v(boolean z) {
            this.f33793T = z;
            return this;
        }

        /* renamed from: c */
        public int m5423c() {
            return this.f33636a;
        }

        /* renamed from: d */
        public int m5422d() {
            return this.f33637b;
        }

        /* renamed from: e */
        public int m5421e() {
            return this.f33638c;
        }

        /* renamed from: f */
        public int m5420f() {
            return this.f33639d;
        }

        /* renamed from: g */
        public int m5419g() {
            return this.f33640e;
        }

        /* renamed from: h */
        public int m5418h() {
            return this.f33641f;
        }

        /* renamed from: i */
        public long m5417i() {
            return this.f33642g;
        }

        /* renamed from: j */
        public float m5416j() {
            return this.f33643h;
        }

        /* renamed from: k */
        public float m5415k() {
            return this.f33644i;
        }

        /* renamed from: l */
        public boolean m5414l() {
            return this.f33645j;
        }

        /* renamed from: m */
        public boolean m5413m() {
            return this.f33646k;
        }

        /* renamed from: n */
        public boolean m5412n() {
            return this.f33648m;
        }

        /* renamed from: o */
        public boolean m5411o() {
            return this.f33649n;
        }

        /* renamed from: p */
        public boolean m5410p() {
            return this.f33650o;
        }

        /* renamed from: q */
        public boolean m5409q() {
            return this.f33651p;
        }

        /* renamed from: r */
        public boolean m5408r() {
            return this.f33652q;
        }

        /* renamed from: s */
        public boolean m5407s() {
            return this.f33653r;
        }

        /* renamed from: t */
        public boolean m5406t() {
            return this.f33654s;
        }

        /* renamed from: u */
        public boolean m5405u() {
            return this.f33655t;
        }

        /* renamed from: v */
        public boolean m5403v() {
            return this.f33656u;
        }

        /* renamed from: w */
        public boolean m5401w() {
            return this.f33657v;
        }

        /* renamed from: x */
        public boolean m5400x() {
            return this.f33658w;
        }

        /* renamed from: y */
        public boolean m5399y() {
            return this.f33659x;
        }

        /* renamed from: z */
        public boolean m5398z() {
            return this.f33660y;
        }

        /* renamed from: A */
        public String m5440A() {
            return this.f33621D;
        }

        /* renamed from: B */
        public String m5439B() {
            return this.f33622E;
        }

        /* renamed from: C */
        public String m5438C() {
            return this.f33623F;
        }

        /* renamed from: D */
        public File m5437D() {
            return this.f33624G;
        }

        /* renamed from: E */
        public Map<String, String> m5436E() {
            return this.f33625H;
        }

        /* renamed from: F */
        public VideoAllCallBack m5435F() {
            return this.f33626I;
        }

        /* renamed from: G */
        public LockClickListener m5434G() {
            return this.f33627J;
        }

        /* renamed from: H */
        public View m5433H() {
            return this.f33628K;
        }

        /* renamed from: I */
        public Drawable m5432I() {
            return this.f33629L;
        }

        /* renamed from: J */
        public Drawable m5431J() {
            return this.f33630M;
        }

        /* renamed from: K */
        public Drawable m5430K() {
            return this.f33631N;
        }

        /* renamed from: L */
        public Drawable m5429L() {
            return this.f33632O;
        }

        /* renamed from: M */
        public Drawable m5428M() {
            return this.f33633P;
        }

        /* renamed from: N */
        public GSYVideoGLView.AbstractC6753a m5427N() {
            return this.f33634Q;
        }

        /* renamed from: O */
        public GSYVideoProgressListener m5426O() {
            return this.f33635R;
        }
    }
}
