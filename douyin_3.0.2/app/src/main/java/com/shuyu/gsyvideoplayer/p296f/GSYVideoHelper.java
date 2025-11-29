package com.shuyu.gsyvideoplayer.p296f;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.shuyu.gsyvideoplayer.p291a.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p293c.LockClickListener;
import com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import com.transitionseverywhere.C5806k;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.shuyu.gsyvideoplayer.f.e */
/* loaded from: classes2.dex */
public class GSYVideoHelper {

    /* renamed from: a */
    private String f30135a;

    /* renamed from: b */
    private StandardGSYVideoPlayer f30136b;

    /* renamed from: c */
    private ViewGroup f30137c;

    /* renamed from: d */
    private ViewGroup f30138d;

    /* renamed from: e */
    private ViewGroup f30139e;

    /* renamed from: f */
    private ViewGroup.LayoutParams f30140f;

    /* renamed from: g */
    private OrientationUtils f30141g;

    /* renamed from: h */
    private C5657a f30142h;

    /* renamed from: i */
    private Context f30143i;

    /* renamed from: j */
    private int f30144j;

    /* renamed from: k */
    private int f30145k;

    /* renamed from: l */
    private boolean f30146l;

    /* renamed from: m */
    private boolean f30147m;

    /* renamed from: n */
    private int[] f30148n;

    /* renamed from: o */
    private int[] f30149o;

    /* renamed from: p */
    private Handler f30150p;

    public GSYVideoHelper(Context context) {
        this(context, new StandardGSYVideoPlayer(context));
    }

    public GSYVideoHelper(Context context, StandardGSYVideoPlayer standardGSYVideoPlayer) {
        this.f30135a = "NULL";
        this.f30144j = -1;
        this.f30150p = new Handler();
        this.f30136b = standardGSYVideoPlayer;
        this.f30143i = context;
        this.f30138d = (ViewGroup) CommonUtil.m5589b(context).findViewById(16908290);
    }

    /* renamed from: l */
    private void m5527l() {
        this.f30145k = ((Activity) this.f30143i).getWindow().getDecorView().getSystemUiVisibility();
        CommonUtil.m5592a(this.f30143i, this.f30142h.m5504a(), this.f30142h.m5503b());
        if (this.f30142h.m5493l()) {
            CommonUtil.m5585d(this.f30143i);
        }
        this.f30146l = true;
        ViewGroup viewGroup = (ViewGroup) this.f30136b.getParent();
        this.f30140f = this.f30136b.getLayoutParams();
        if (viewGroup != null) {
            this.f30139e = viewGroup;
            viewGroup.removeView(this.f30136b);
        }
        this.f30136b.setIfCurrentIsFullscreen(true);
        this.f30136b.getFullscreenButton().setImageResource(this.f30136b.getShrinkImageRes());
        this.f30136b.getBackButton().setVisibility(0);
        this.f30141g = new OrientationUtils((Activity) this.f30143i, this.f30136b);
        this.f30141g.m5323a(this.f30142h.m5490o());
        this.f30136b.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GSYVideoHelper eVar = GSYVideoHelper.this;
                eVar.m5550a((GSYVideoPlayer) eVar.f30136b);
            }
        });
        if (!this.f30142h.m5492m()) {
            m5525m();
        } else if (this.f30137c instanceof FrameLayout) {
            m5523n();
        } else {
            m5525m();
        }
    }

    /* renamed from: m */
    private void m5525m() {
        ViewGroup viewGroup;
        if (this.f30142h.m5492m() && (viewGroup = this.f30137c) != null) {
            viewGroup.setBackgroundColor(ViewCompat.f3799s);
        }
        m5563a(0);
        ViewGroup viewGroup2 = this.f30137c;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.f30136b);
        } else {
            this.f30138d.addView(this.f30136b);
        }
    }

    /* renamed from: n */
    private void m5523n() {
        this.f30148n = new int[2];
        this.f30149o = new int[2];
        m5560a(this.f30143i, this.f30142h.m5504a(), this.f30142h.m5503b());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this.f30143i);
        frameLayout.setBackgroundColor(ViewCompat.f3799s);
        int[] iArr = this.f30149o;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iArr[0], iArr[1]);
        int[] iArr2 = this.f30148n;
        layoutParams2.setMargins(iArr2[0], iArr2[1], 0, 0);
        frameLayout.addView(this.f30136b, layoutParams2);
        ViewGroup viewGroup = this.f30137c;
        if (viewGroup != null) {
            viewGroup.addView(frameLayout, layoutParams);
        } else {
            this.f30138d.addView(frameLayout, layoutParams);
        }
        this.f30150p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.2
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoHelper.this.f30137c != null) {
                    C5806k.m4612a(GSYVideoHelper.this.f30137c);
                } else {
                    C5806k.m4612a(GSYVideoHelper.this.f30138d);
                }
                GSYVideoHelper eVar = GSYVideoHelper.this;
                eVar.m5551a((GSYBaseVideoPlayer) eVar.f30136b);
                GSYVideoHelper.this.m5563a((int) IjkMediaCodecInfo.f34386d);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5551a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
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
    public void m5521o() {
        int b = this.f30141g.m5322b();
        if (!this.f30142h.m5492m()) {
            b = 0;
        }
        this.f30150p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.3
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoHelper.this.f30146l = false;
                GSYVideoHelper.this.m5520p();
                if (GSYVideoHelper.this.f30137c != null) {
                    GSYVideoHelper.this.f30137c.removeAllViews();
                }
                if (GSYVideoHelper.this.f30136b.getParent() != null) {
                    ((ViewGroup) GSYVideoHelper.this.f30136b.getParent()).removeView(GSYVideoHelper.this.f30136b);
                }
                GSYVideoHelper.this.f30141g.m5323a(false);
                GSYVideoHelper.this.f30136b.setIfCurrentIsFullscreen(false);
                if (GSYVideoHelper.this.f30137c != null) {
                    GSYVideoHelper.this.f30137c.setBackgroundColor(0);
                }
                GSYVideoHelper.this.f30139e.addView(GSYVideoHelper.this.f30136b, GSYVideoHelper.this.f30140f);
                GSYVideoHelper.this.f30136b.getFullscreenButton().setImageResource(GSYVideoHelper.this.f30136b.getEnlargeImageRes());
                GSYVideoHelper.this.f30136b.getBackButton().setVisibility(8);
                GSYVideoHelper.this.f30136b.setIfCurrentIsFullscreen(false);
                if (GSYVideoHelper.this.f30142h.m5514F() != null) {
                    Debuger.m5578a("onQuitFullscreen");
                    GSYVideoHelper.this.f30142h.m5514F().mo5684e(GSYVideoHelper.this.f30142h.m5518B(), GSYVideoHelper.this.f30142h.m5517C(), GSYVideoHelper.this.f30136b);
                }
                if (GSYVideoHelper.this.f30142h.m5493l()) {
                    CommonUtil.m5593a(GSYVideoHelper.this.f30143i, GSYVideoHelper.this.f30145k);
                }
                CommonUtil.m5587b(GSYVideoHelper.this.f30143i, GSYVideoHelper.this.f30142h.m5504a(), GSYVideoHelper.this.f30142h.m5503b());
            }
        }, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5550a(final GSYVideoPlayer gSYVideoPlayer) {
        if (!this.f30142h.m5492m() || !(this.f30137c instanceof FrameLayout)) {
            m5521o();
            return;
        }
        this.f30150p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.4
            @Override // java.lang.Runnable
            public void run() {
                C5806k.m4612a(GSYVideoHelper.this.f30137c);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gSYVideoPlayer.getLayoutParams();
                layoutParams.setMargins(GSYVideoHelper.this.f30148n[0], GSYVideoHelper.this.f30148n[1], 0, 0);
                layoutParams.width = GSYVideoHelper.this.f30149o[0];
                layoutParams.height = GSYVideoHelper.this.f30149o[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                GSYVideoHelper.this.f30150p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoHelper.this.m5521o();
                    }
                }, 400L);
            }
        }, this.f30141g.m5322b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m5563a(int i) {
        if (this.f30142h.m5489p()) {
            if (i > 0) {
                this.f30150p.postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.f.e.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (GSYVideoHelper.this.f30141g.m5304g() != 1) {
                            if (GSYVideoHelper.this.f30137c != null) {
                                GSYVideoHelper.this.f30137c.setBackgroundColor(ViewCompat.f3799s);
                            }
                            GSYVideoHelper.this.f30141g.m5328a();
                        }
                    }
                }, i);
            } else if (this.f30141g.m5304g() != 1) {
                ViewGroup viewGroup = this.f30137c;
                if (viewGroup != null) {
                    viewGroup.setBackgroundColor(ViewCompat.f3799s);
                }
                this.f30141g.m5328a();
            }
        }
        this.f30136b.setIfCurrentIsFullscreen(true);
        if (this.f30142h.m5514F() != null) {
            Debuger.m5578a("onEnterFullscreen");
            this.f30142h.m5514F().mo5687b(this.f30142h.m5518B(), this.f30142h.m5517C(), this.f30136b);
        }
    }

    /* renamed from: a */
    private void m5560a(Context context, boolean z, boolean z2) {
        this.f30139e.getLocationOnScreen(this.f30148n);
        int c = CommonUtil.m5586c(context);
        int a = CommonUtil.m5596a((Activity) context);
        if (z) {
            int[] iArr = this.f30148n;
            iArr[1] = iArr[1] - c;
        }
        if (z2) {
            int[] iArr2 = this.f30148n;
            iArr2[1] = iArr2[1] - a;
        }
        this.f30149o[0] = this.f30139e.getWidth();
        this.f30149o[1] = this.f30139e.getHeight();
    }

    /* renamed from: b */
    private boolean m5548b(int i, String str) {
        return this.f30144j == i && this.f30135a.equals(str);
    }

    /* renamed from: c */
    private boolean m5545c(int i, String str) {
        return m5548b(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public boolean m5520p() {
        ViewGroup viewGroup = this.f30138d;
        if (viewGroup == null || viewGroup.indexOfChild(this.f30136b) == -1) {
            return false;
        }
        this.f30138d.removeView(this.f30136b);
        return true;
    }

    /* renamed from: a */
    public void m5562a(int i, View view, String str, ViewGroup viewGroup, View view2) {
        viewGroup.removeAllViews();
        if (!m5545c(i, str)) {
            view2.setVisibility(0);
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        } else if (!this.f30146l) {
            ViewGroup viewGroup2 = (ViewGroup) this.f30136b.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            viewGroup.addView(this.f30136b);
            view2.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m5561a(int i, String str) {
        this.f30144j = i;
        this.f30135a = str;
    }

    /* renamed from: a */
    public void m5564a() {
        if (m5531j()) {
            m5541e();
        }
        this.f30136b.mo5118U_();
        C5657a aVar = this.f30142h;
        if (aVar != null) {
            aVar.m5766a(this.f30136b);
            if (this.f30136b.getTitleTextView() != null) {
                this.f30136b.getTitleTextView().setVisibility(8);
            }
            if (this.f30136b.getBackButton() != null) {
                this.f30136b.getBackButton().setVisibility(8);
            }
            if (this.f30136b.getFullscreenButton() != null) {
                this.f30136b.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.f.e.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        GSYVideoHelper.this.m5549b();
                    }
                });
            }
            this.f30136b.mo4441A();
            return;
        }
        throw new NullPointerException("mVideoOptionBuilder can't be null");
    }

    /* renamed from: b */
    public void m5549b() {
        if (!this.f30146l) {
            m5527l();
        } else {
            m5550a((GSYVideoPlayer) this.f30136b);
        }
    }

    /* renamed from: c */
    public boolean m5546c() {
        ViewGroup viewGroup = this.f30137c;
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            ViewGroup viewGroup2 = this.f30138d;
            if (viewGroup2 == null || viewGroup2.indexOfChild(this.f30136b) == -1) {
                return false;
            }
            m5550a((GSYVideoPlayer) this.f30136b);
            return true;
        }
        m5550a((GSYVideoPlayer) this.f30136b);
        return true;
    }

    /* renamed from: d */
    public void m5543d() {
        m5520p();
        ViewGroup viewGroup = (ViewGroup) this.f30136b.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f30144j = -1;
        this.f30135a = "NULL";
        OrientationUtils nVar = this.f30141g;
        if (nVar != null) {
            nVar.m5312d();
        }
    }

    /* renamed from: a */
    public void m5559a(Point point, boolean z, boolean z2) {
        if (this.f30136b.getCurrentState() == 2) {
            this.f30136b.mo5159a(point, z, z2);
            this.f30147m = true;
        }
    }

    /* renamed from: e */
    public void m5541e() {
        this.f30147m = false;
        this.f30136b.m5167V();
    }

    /* renamed from: a */
    public void m5558a(ViewGroup viewGroup) {
        this.f30137c = viewGroup;
    }

    /* renamed from: f */
    public boolean m5539f() {
        return this.f30146l;
    }

    /* renamed from: a */
    public void m5557a(C5657a aVar) {
        this.f30142h = aVar;
    }

    /* renamed from: g */
    public GSYVideoOptionBuilder m5537g() {
        return this.f30142h;
    }

    /* renamed from: h */
    public int m5535h() {
        return this.f30144j;
    }

    /* renamed from: i */
    public String m5533i() {
        return this.f30135a;
    }

    /* renamed from: j */
    public boolean m5531j() {
        return this.f30147m;
    }

    /* renamed from: k */
    public StandardGSYVideoPlayer m5529k() {
        return this.f30136b;
    }

    /* compiled from: GSYVideoHelper.java */
    /* renamed from: com.shuyu.gsyvideoplayer.f.e$a */
    /* loaded from: classes2.dex */
    public static class C5657a extends GSYVideoOptionBuilder {

        /* renamed from: S */
        protected boolean f30159S;

        /* renamed from: T */
        protected boolean f30160T;

        /* renamed from: a */
        public boolean m5504a() {
            return this.f30159S;
        }

        /* renamed from: u */
        public C5657a m5483u(boolean z) {
            this.f30159S = z;
            return this;
        }

        /* renamed from: b */
        public boolean m5503b() {
            return this.f30160T;
        }

        /* renamed from: v */
        public C5657a m5481v(boolean z) {
            this.f30160T = z;
            return this;
        }

        /* renamed from: c */
        public int m5502c() {
            return this.f30003a;
        }

        /* renamed from: d */
        public int m5501d() {
            return this.f30004b;
        }

        /* renamed from: e */
        public int m5500e() {
            return this.f30005c;
        }

        /* renamed from: f */
        public int m5499f() {
            return this.f30006d;
        }

        /* renamed from: g */
        public int m5498g() {
            return this.f30007e;
        }

        /* renamed from: h */
        public int m5497h() {
            return this.f30008f;
        }

        /* renamed from: i */
        public long m5496i() {
            return this.f30009g;
        }

        /* renamed from: j */
        public float m5495j() {
            return this.f30010h;
        }

        /* renamed from: k */
        public float m5494k() {
            return this.f30011i;
        }

        /* renamed from: l */
        public boolean m5493l() {
            return this.f30012j;
        }

        /* renamed from: m */
        public boolean m5492m() {
            return this.f30013k;
        }

        /* renamed from: n */
        public boolean m5491n() {
            return this.f30015m;
        }

        /* renamed from: o */
        public boolean m5490o() {
            return this.f30016n;
        }

        /* renamed from: p */
        public boolean m5489p() {
            return this.f30017o;
        }

        /* renamed from: q */
        public boolean m5488q() {
            return this.f30018p;
        }

        /* renamed from: r */
        public boolean m5487r() {
            return this.f30019q;
        }

        /* renamed from: s */
        public boolean m5486s() {
            return this.f30020r;
        }

        /* renamed from: t */
        public boolean m5485t() {
            return this.f30021s;
        }

        /* renamed from: u */
        public boolean m5484u() {
            return this.f30022t;
        }

        /* renamed from: v */
        public boolean m5482v() {
            return this.f30023u;
        }

        /* renamed from: w */
        public boolean m5480w() {
            return this.f30024v;
        }

        /* renamed from: x */
        public boolean m5479x() {
            return this.f30025w;
        }

        /* renamed from: y */
        public boolean m5478y() {
            return this.f30026x;
        }

        /* renamed from: z */
        public boolean m5477z() {
            return this.f30027y;
        }

        /* renamed from: A */
        public String m5519A() {
            return this.f29988D;
        }

        /* renamed from: B */
        public String m5518B() {
            return this.f29989E;
        }

        /* renamed from: C */
        public String m5517C() {
            return this.f29990F;
        }

        /* renamed from: D */
        public File m5516D() {
            return this.f29991G;
        }

        /* renamed from: E */
        public Map<String, String> m5515E() {
            return this.f29992H;
        }

        /* renamed from: F */
        public VideoAllCallBack m5514F() {
            return this.f29993I;
        }

        /* renamed from: G */
        public LockClickListener m5513G() {
            return this.f29994J;
        }

        /* renamed from: H */
        public View m5512H() {
            return this.f29995K;
        }

        /* renamed from: I */
        public Drawable m5511I() {
            return this.f29996L;
        }

        /* renamed from: J */
        public Drawable m5510J() {
            return this.f29997M;
        }

        /* renamed from: K */
        public Drawable m5509K() {
            return this.f29998N;
        }

        /* renamed from: L */
        public Drawable m5508L() {
            return this.f29999O;
        }

        /* renamed from: M */
        public Drawable m5507M() {
            return this.f30000P;
        }

        /* renamed from: N */
        public GSYVideoGLView.AbstractC5681a m5506N() {
            return this.f30001Q;
        }

        /* renamed from: O */
        public GSYVideoProgressListener m5505O() {
            return this.f30002R;
        }
    }
}
