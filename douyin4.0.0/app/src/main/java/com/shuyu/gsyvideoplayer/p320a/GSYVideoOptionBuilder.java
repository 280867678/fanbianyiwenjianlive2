package com.shuyu.gsyvideoplayer.p320a;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p322c.LockClickListener;
import com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.render.p327a.NoEffect;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.a.a */
/* loaded from: classes2.dex */
public class GSYVideoOptionBuilder {

    /* renamed from: E */
    protected String f33622E;

    /* renamed from: G */
    protected File f33624G;

    /* renamed from: H */
    protected Map<String, String> f33625H;

    /* renamed from: I */
    protected VideoAllCallBack f33626I;

    /* renamed from: J */
    protected LockClickListener f33627J;

    /* renamed from: K */
    protected View f33628K;

    /* renamed from: L */
    protected Drawable f33629L;

    /* renamed from: M */
    protected Drawable f33630M;

    /* renamed from: N */
    protected Drawable f33631N;

    /* renamed from: O */
    protected Drawable f33632O;

    /* renamed from: P */
    protected Drawable f33633P;

    /* renamed from: R */
    protected GSYVideoProgressListener f33635R;

    /* renamed from: u */
    protected boolean f33656u;

    /* renamed from: v */
    protected boolean f33657v;

    /* renamed from: w */
    protected boolean f33658w;

    /* renamed from: x */
    protected boolean f33659x;

    /* renamed from: a */
    protected int f33636a = -1;

    /* renamed from: b */
    protected int f33637b = -1;

    /* renamed from: c */
    protected int f33638c = -22;

    /* renamed from: d */
    protected int f33639d = -11;

    /* renamed from: e */
    protected int f33640e = -11;

    /* renamed from: f */
    protected int f33641f = DefaultLoadControl.f17183c;

    /* renamed from: g */
    protected long f33642g = -1;

    /* renamed from: h */
    protected float f33643h = 1.0f;

    /* renamed from: i */
    protected float f33644i = 1.0f;

    /* renamed from: j */
    protected boolean f33645j = true;

    /* renamed from: k */
    protected boolean f33646k = true;

    /* renamed from: l */
    protected boolean f33647l = false;

    /* renamed from: m */
    protected boolean f33648m = true;

    /* renamed from: n */
    protected boolean f33649n = true;

    /* renamed from: o */
    protected boolean f33650o = false;

    /* renamed from: p */
    protected boolean f33651p = false;

    /* renamed from: q */
    protected boolean f33652q = true;

    /* renamed from: r */
    protected boolean f33653r = true;

    /* renamed from: s */
    protected boolean f33654s = true;

    /* renamed from: t */
    protected boolean f33655t = true;

    /* renamed from: y */
    protected boolean f33660y = false;

    /* renamed from: z */
    protected boolean f33661z = true;

    /* renamed from: A */
    protected boolean f33618A = true;

    /* renamed from: B */
    protected boolean f33619B = false;

    /* renamed from: C */
    protected boolean f33620C = false;

    /* renamed from: D */
    protected String f33621D = "";

    /* renamed from: F */
    protected String f33623F = null;

    /* renamed from: Q */
    protected GSYVideoGLView.AbstractC6753a f33634Q = new NoEffect();

    /* renamed from: a */
    public GSYVideoOptionBuilder m5682a(boolean z) {
        this.f33647l = z;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5677b(boolean z) {
        this.f33646k = z;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5673c(boolean z) {
        this.f33651p = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5689a(VideoAllCallBack hVar) {
        this.f33626I = hVar;
        return this;
    }

    /* renamed from: d */
    public GSYVideoOptionBuilder m5671d(boolean z) {
        this.f33649n = z;
        return this;
    }

    /* renamed from: e */
    public GSYVideoOptionBuilder m5670e(boolean z) {
        this.f33650o = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5698a(float f) {
        this.f33644i = f;
        return this;
    }

    /* renamed from: f */
    public GSYVideoOptionBuilder m5669f(boolean z) {
        this.f33659x = z;
        return this;
    }

    /* renamed from: g */
    public GSYVideoOptionBuilder m5668g(boolean z) {
        this.f33645j = z;
        return this;
    }

    /* renamed from: h */
    public GSYVideoOptionBuilder m5667h(boolean z) {
        this.f33652q = z;
        return this;
    }

    /* renamed from: i */
    public GSYVideoOptionBuilder m5666i(boolean z) {
        this.f33653r = z;
        return this;
    }

    /* renamed from: j */
    public GSYVideoOptionBuilder m5665j(boolean z) {
        this.f33648m = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5697a(int i) {
        this.f33637b = i;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5680b(int i) {
        this.f33636a = i;
        return this;
    }

    /* renamed from: k */
    public GSYVideoOptionBuilder m5664k(boolean z) {
        this.f33654s = z;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5681b(float f) {
        if (f < 0.0f) {
            return this;
        }
        this.f33643h = f;
        return this;
    }

    /* renamed from: l */
    public GSYVideoOptionBuilder m5663l(boolean z) {
        this.f33655t = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5684a(String str) {
        this.f33621D = str;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5676c(int i) {
        this.f33638c = i;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5695a(long j) {
        this.f33642g = j;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5678b(String str) {
        this.f33622E = str;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5674c(String str) {
        this.f33623F = str;
        return this;
    }

    /* renamed from: m */
    public GSYVideoOptionBuilder m5662m(boolean z) {
        this.f33656u = z;
        return this;
    }

    /* renamed from: n */
    public GSYVideoOptionBuilder m5661n(boolean z) {
        this.f33661z = z;
        return this;
    }

    /* renamed from: o */
    public GSYVideoOptionBuilder m5660o(boolean z) {
        this.f33618A = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5685a(File file) {
        this.f33624G = file;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5683a(Map<String, String> map) {
        this.f33625H = map;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5691a(GSYVideoProgressListener dVar) {
        this.f33635R = dVar;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5692a(View view) {
        this.f33628K = view;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5693a(Drawable drawable, Drawable drawable2) {
        this.f33630M = drawable;
        this.f33631N = drawable2;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5694a(Drawable drawable) {
        this.f33629L = drawable;
        return this;
    }

    /* renamed from: b */
    public GSYVideoOptionBuilder m5679b(Drawable drawable) {
        this.f33632O = drawable;
        return this;
    }

    /* renamed from: c */
    public GSYVideoOptionBuilder m5675c(Drawable drawable) {
        this.f33633P = drawable;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5696a(int i, int i2) {
        this.f33639d = i;
        this.f33640e = i2;
        return this;
    }

    /* renamed from: p */
    public GSYVideoOptionBuilder m5659p(boolean z) {
        this.f33658w = z;
        return this;
    }

    /* renamed from: q */
    public GSYVideoOptionBuilder m5658q(boolean z) {
        this.f33657v = z;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5690a(LockClickListener gVar) {
        this.f33627J = gVar;
        return this;
    }

    /* renamed from: d */
    public GSYVideoOptionBuilder m5672d(int i) {
        this.f33641f = i;
        return this;
    }

    /* renamed from: a */
    public GSYVideoOptionBuilder m5688a(GSYVideoGLView.AbstractC6753a aVar) {
        this.f33634Q = aVar;
        return this;
    }

    /* renamed from: r */
    public GSYVideoOptionBuilder m5657r(boolean z) {
        this.f33660y = z;
        return this;
    }

    /* renamed from: s */
    public GSYVideoOptionBuilder m5656s(boolean z) {
        this.f33619B = z;
        return this;
    }

    /* renamed from: t */
    public GSYVideoOptionBuilder m5655t(boolean z) {
        this.f33620C = z;
        return this;
    }

    /* renamed from: a */
    public void m5687a(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.f33630M;
        if (!(drawable2 == null || (drawable = this.f33631N) == null)) {
            standardGSYVideoPlayer.m5104a(drawable2, drawable);
        }
        Drawable drawable3 = this.f33629L;
        if (drawable3 != null) {
            standardGSYVideoPlayer.setBottomProgressBarDrawable(drawable3);
        }
        Drawable drawable4 = this.f33632O;
        if (drawable4 != null) {
            standardGSYVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.f33633P;
        if (drawable5 != null) {
            standardGSYVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.f33639d;
        if (i2 > 0 && (i = this.f33640e) > 0) {
            standardGSYVideoPlayer.m5097c(i2, i);
        }
        m5686a((GSYBaseVideoPlayer) standardGSYVideoPlayer);
    }

    /* renamed from: a */
    public void m5686a(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        gSYBaseVideoPlayer.setPlayTag(this.f33621D);
        gSYBaseVideoPlayer.setPlayPosition(this.f33638c);
        gSYBaseVideoPlayer.setThumbPlay(this.f33658w);
        View view = this.f33628K;
        if (view != null) {
            gSYBaseVideoPlayer.setThumbImageView(view);
        }
        gSYBaseVideoPlayer.setNeedLockFull(this.f33657v);
        LockClickListener gVar = this.f33627J;
        if (gVar != null) {
            gSYBaseVideoPlayer.setLockClickListener(gVar);
        }
        gSYBaseVideoPlayer.setDismissControlTime(this.f33641f);
        long j = this.f33642g;
        if (j > 0) {
            gSYBaseVideoPlayer.setSeekOnStart(j);
        }
        gSYBaseVideoPlayer.setShowFullAnimation(this.f33646k);
        gSYBaseVideoPlayer.setLooping(this.f33651p);
        VideoAllCallBack hVar = this.f33626I;
        if (hVar != null) {
            gSYBaseVideoPlayer.setVideoAllCallBack(hVar);
        }
        GSYVideoProgressListener dVar = this.f33635R;
        if (dVar != null) {
            gSYBaseVideoPlayer.setGSYVideoProgressListener(dVar);
        }
        gSYBaseVideoPlayer.setAutoFullWithSize(this.f33647l);
        gSYBaseVideoPlayer.setRotateViewAuto(this.f33649n);
        gSYBaseVideoPlayer.setLockLand(this.f33650o);
        gSYBaseVideoPlayer.m5032a(this.f33644i, this.f33659x);
        gSYBaseVideoPlayer.setHideKey(this.f33645j);
        gSYBaseVideoPlayer.setIsTouchWiget(this.f33652q);
        gSYBaseVideoPlayer.setIsTouchWigetFull(this.f33653r);
        gSYBaseVideoPlayer.setNeedShowWifiTip(this.f33648m);
        gSYBaseVideoPlayer.setEffectFilter(this.f33634Q);
        gSYBaseVideoPlayer.setStartAfterPrepared(this.f33661z);
        gSYBaseVideoPlayer.setReleaseWhenLossAudio(this.f33618A);
        gSYBaseVideoPlayer.setFullHideActionBar(this.f33619B);
        gSYBaseVideoPlayer.setFullHideStatusBar(this.f33620C);
        int i = this.f33637b;
        if (i > 0) {
            gSYBaseVideoPlayer.setEnlargeImageRes(i);
        }
        int i2 = this.f33636a;
        if (i2 > 0) {
            gSYBaseVideoPlayer.setShrinkImageRes(i2);
        }
        gSYBaseVideoPlayer.setShowPauseCover(this.f33654s);
        gSYBaseVideoPlayer.setSeekRatio(this.f33643h);
        gSYBaseVideoPlayer.setRotateWithSystem(this.f33655t);
        if (this.f33660y) {
            gSYBaseVideoPlayer.m5053a(this.f33622E, this.f33656u, this.f33624G, this.f33625H, this.f33623F);
        } else {
            gSYBaseVideoPlayer.m5003b(this.f33622E, this.f33656u, this.f33624G, this.f33625H, this.f33623F);
        }
    }
}
