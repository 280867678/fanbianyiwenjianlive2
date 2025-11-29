package com.shuyu.gsyvideoplayer.p291a;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p293c.LockClickListener;
import com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.render.p298a.NoEffect;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.a.a */
/* loaded from: classes2.dex */
public class GSYVideoOptionBuilder {

    /* renamed from: E */
    protected String f29989E;

    /* renamed from: G */
    protected File f29991G;

    /* renamed from: H */
    protected Map<String, String> f29992H;

    /* renamed from: I */
    protected VideoAllCallBack f29993I;

    /* renamed from: J */
    protected LockClickListener f29994J;

    /* renamed from: K */
    protected View f29995K;

    /* renamed from: L */
    protected Drawable f29996L;

    /* renamed from: M */
    protected Drawable f29997M;

    /* renamed from: N */
    protected Drawable f29998N;

    /* renamed from: O */
    protected Drawable f29999O;

    /* renamed from: P */
    protected Drawable f30000P;

    /* renamed from: R */
    protected GSYVideoProgressListener f30002R;

    /* renamed from: u */
    protected boolean f30023u;

    /* renamed from: v */
    protected boolean f30024v;

    /* renamed from: w */
    protected boolean f30025w;

    /* renamed from: x */
    protected boolean f30026x;

    /* renamed from: a */
    protected int f30003a = -1;

    /* renamed from: b */
    protected int f30004b = -1;

    /* renamed from: c */
    protected int f30005c = -22;

    /* renamed from: d */
    protected int f30006d = -11;

    /* renamed from: e */
    protected int f30007e = -11;

    /* renamed from: f */
    protected int f30008f = DefaultLoadControl.f15157c;

    /* renamed from: g */
    protected long f30009g = -1;

    /* renamed from: h */
    protected float f30010h = 1.0f;

    /* renamed from: i */
    protected float f30011i = 1.0f;

    /* renamed from: j */
    protected boolean f30012j = true;

    /* renamed from: k */
    protected boolean f30013k = true;

    /* renamed from: l */
    protected boolean f30014l = false;

    /* renamed from: m */
    protected boolean f30015m = true;

    /* renamed from: n */
    protected boolean f30016n = true;

    /* renamed from: o */
    protected boolean f30017o = false;

    /* renamed from: p */
    protected boolean f30018p = false;

    /* renamed from: q */
    protected boolean f30019q = true;

    /* renamed from: r */
    protected boolean f30020r = true;

    /* renamed from: s */
    protected boolean f30021s = true;

    /* renamed from: t */
    protected boolean f30022t = true;

    /* renamed from: y */
    protected boolean f30027y = false;

    /* renamed from: z */
    protected boolean f30028z = true;

    /* renamed from: A */
    protected boolean f29985A = true;

    /* renamed from: B */
    protected boolean f29986B = false;

    /* renamed from: C */
    protected boolean f29987C = false;

    /* renamed from: D */
    protected String f29988D = "";

    /* renamed from: F */
    protected String f29990F = null;

    /* renamed from: Q */
    protected GSYVideoGLView.AbstractC5681a f30001Q = new NoEffect();

    /* renamed from: a */
    public GSYVideoOptionBuilder m5761a(boolean z) {
        this.f30014l = z;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5756b(boolean z) {
        this.f30013k = z;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5752c(boolean z) {
        this.f30018p = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5768a(VideoAllCallBack hVar) {
        this.f29993I = hVar;
        return this;
    }

    /* renamed from: d */
    public GSYVideoOptionBuilder m5750d(boolean z) {
        this.f30016n = z;
        return this;
    }

    /* renamed from: e */
    public GSYVideoOptionBuilder m5749e(boolean z) {
        this.f30017o = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5777a(float f) {
        this.f30011i = f;
        return this;
    }

    /* renamed from: f */
    public GSYVideoOptionBuilder m5748f(boolean z) {
        this.f30026x = z;
        return this;
    }

    /* renamed from: g */
    public GSYVideoOptionBuilder m5747g(boolean z) {
        this.f30012j = z;
        return this;
    }

    /* renamed from: h */
    public GSYVideoOptionBuilder m5746h(boolean z) {
        this.f30019q = z;
        return this;
    }

    /* renamed from: i */
    public GSYVideoOptionBuilder m5745i(boolean z) {
        this.f30020r = z;
        return this;
    }

    /* renamed from: j */
    public GSYVideoOptionBuilder m5744j(boolean z) {
        this.f30015m = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5776a(int i) {
        this.f30004b = i;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5759b(int i) {
        this.f30003a = i;
        return this;
    }

    /* renamed from: k */
    public GSYVideoOptionBuilder m5743k(boolean z) {
        this.f30021s = z;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5760b(float f) {
        if (f < 0.0f) {
            return this;
        }
        this.f30010h = f;
        return this;
    }

    /* renamed from: l */
    public GSYVideoOptionBuilder m5742l(boolean z) {
        this.f30022t = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5763a(String str) {
        this.f29988D = str;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5755c(int i) {
        this.f30005c = i;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5774a(long j) {
        this.f30009g = j;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5757b(String str) {
        this.f29989E = str;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5753c(String str) {
        this.f29990F = str;
        return this;
    }

    /* renamed from: m */
    public GSYVideoOptionBuilder m5741m(boolean z) {
        this.f30023u = z;
        return this;
    }

    /* renamed from: n */
    public GSYVideoOptionBuilder m5740n(boolean z) {
        this.f30028z = z;
        return this;
    }

    /* renamed from: o */
    public GSYVideoOptionBuilder m5739o(boolean z) {
        this.f29985A = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5764a(File file) {
        this.f29991G = file;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5762a(Map<String, String> map) {
        this.f29992H = map;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5770a(GSYVideoProgressListener dVar) {
        this.f30002R = dVar;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5771a(View view) {
        this.f29995K = view;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5772a(Drawable drawable, Drawable drawable2) {
        this.f29997M = drawable;
        this.f29998N = drawable2;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5773a(Drawable drawable) {
        this.f29996L = drawable;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5758b(Drawable drawable) {
        this.f29999O = drawable;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5754c(Drawable drawable) {
        this.f30000P = drawable;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5775a(int i, int i2) {
        this.f30006d = i;
        this.f30007e = i2;
        return this;
    }

    /* renamed from: p */
    public GSYVideoOptionBuilder m5738p(boolean z) {
        this.f30025w = z;
        return this;
    }

    /* renamed from: q */
    public GSYVideoOptionBuilder m5737q(boolean z) {
        this.f30024v = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5769a(LockClickListener gVar) {
        this.f29994J = gVar;
        return this;
    }

    /* renamed from: d */
    public GSYVideoOptionBuilder m5751d(int i) {
        this.f30008f = i;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5767a(GSYVideoGLView.AbstractC5681a aVar) {
        this.f30001Q = aVar;
        return this;
    }

    /* renamed from: r */
    public GSYVideoOptionBuilder m5736r(boolean z) {
        this.f30027y = z;
        return this;
    }

    /* renamed from: s */
    public GSYVideoOptionBuilder m5735s(boolean z) {
        this.f29986B = z;
        return this;
    }

    /* renamed from: t */
    public GSYVideoOptionBuilder m5734t(boolean z) {
        this.f29987C = z;
        return this;
    }

    /* renamed from: a */
    public void m5766a(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.f29997M;
        if (!(drawable2 == null || (drawable = this.f29998N) == null)) {
            standardGSYVideoPlayer.m5183a(drawable2, drawable);
        }
        Drawable drawable3 = this.f29996L;
        if (drawable3 != null) {
            standardGSYVideoPlayer.setBottomProgressBarDrawable(drawable3);
        }
        Drawable drawable4 = this.f29999O;
        if (drawable4 != null) {
            standardGSYVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.f30000P;
        if (drawable5 != null) {
            standardGSYVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.f30006d;
        if (i2 > 0 && (i = this.f30007e) > 0) {
            standardGSYVideoPlayer.m5176c(i2, i);
        }
        m5765a((GSYBaseVideoPlayer) standardGSYVideoPlayer);
    }

    /* renamed from: a */
    public void m5765a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        gSYBaseVideoPlayer.setPlayTag(this.f29988D);
        gSYBaseVideoPlayer.setPlayPosition(this.f30005c);
        gSYBaseVideoPlayer.setThumbPlay(this.f30025w);
        View view = this.f29995K;
        if (view != null) {
            gSYBaseVideoPlayer.setThumbImageView(view);
        }
        gSYBaseVideoPlayer.setNeedLockFull(this.f30024v);
        LockClickListener gVar = this.f29994J;
        if (gVar != null) {
            gSYBaseVideoPlayer.setLockClickListener(gVar);
        }
        gSYBaseVideoPlayer.setDismissControlTime(this.f30008f);
        long j = this.f30009g;
        if (j > 0) {
            gSYBaseVideoPlayer.setSeekOnStart(j);
        }
        gSYBaseVideoPlayer.setShowFullAnimation(this.f30013k);
        gSYBaseVideoPlayer.setLooping(this.f30018p);
        VideoAllCallBack hVar = this.f29993I;
        if (hVar != null) {
            gSYBaseVideoPlayer.setVideoAllCallBack(hVar);
        }
        GSYVideoProgressListener dVar = this.f30002R;
        if (dVar != null) {
            gSYBaseVideoPlayer.setGSYVideoProgressListener(dVar);
        }
        gSYBaseVideoPlayer.setAutoFullWithSize(this.f30014l);
        gSYBaseVideoPlayer.setRotateViewAuto(this.f30016n);
        gSYBaseVideoPlayer.setLockLand(this.f30017o);
        gSYBaseVideoPlayer.m5117a(this.f30011i, this.f30026x);
        gSYBaseVideoPlayer.setHideKey(this.f30012j);
        gSYBaseVideoPlayer.setIsTouchWiget(this.f30019q);
        gSYBaseVideoPlayer.setIsTouchWigetFull(this.f30020r);
        gSYBaseVideoPlayer.setNeedShowWifiTip(this.f30015m);
        gSYBaseVideoPlayer.setEffectFilter(this.f30001Q);
        gSYBaseVideoPlayer.setStartAfterPrepared(this.f30028z);
        gSYBaseVideoPlayer.setReleaseWhenLossAudio(this.f29985A);
        gSYBaseVideoPlayer.setFullHideActionBar(this.f29986B);
        gSYBaseVideoPlayer.setFullHideStatusBar(this.f29987C);
        int i = this.f30004b;
        if (i > 0) {
            gSYBaseVideoPlayer.setEnlargeImageRes(i);
        }
        int i2 = this.f30003a;
        if (i2 > 0) {
            gSYBaseVideoPlayer.setShrinkImageRes(i2);
        }
        gSYBaseVideoPlayer.setShowPauseCover(this.f30021s);
        gSYBaseVideoPlayer.setSeekRatio(this.f30010h);
        gSYBaseVideoPlayer.setRotateWithSystem(this.f30022t);
        if (this.f30027y) {
            gSYBaseVideoPlayer.m5135a(this.f29989E, this.f30023u, this.f29991G, this.f29992H, this.f29990F);
        } else {
            gSYBaseVideoPlayer.m5088b(this.f29989E, this.f30023u, this.f29991G, this.f29992H, this.f29990F);
        }
    }
}
