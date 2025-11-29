package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.niming.weipa.p268a.AbstractC4806a;
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p293c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import com.shuyu.gsyvideoplayer.p296f.NetInfoModule;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class GSYVideoView extends GSYTextureRenderView implements GSYMediaPlayerListener {

    /* renamed from: aT */
    public static final int f30574aT = 0;

    /* renamed from: aU */
    public static final int f30575aU = 1;

    /* renamed from: aV */
    public static final int f30576aV = 2;

    /* renamed from: aW */
    public static final int f30577aW = 3;

    /* renamed from: aX */
    public static final int f30578aX = 5;

    /* renamed from: aY */
    public static final int f30579aY = 6;

    /* renamed from: aZ */
    public static final int f30580aZ = 7;

    /* renamed from: ba */
    public static final int f30581ba = 2000;

    /* renamed from: bA */
    protected String f30582bA;

    /* renamed from: bB */
    protected String f30583bB;

    /* renamed from: bC */
    protected String f30584bC;

    /* renamed from: bD */
    protected File f30585bD;

    /* renamed from: bE */
    protected VideoAllCallBack f30586bE;

    /* renamed from: bF */
    protected Map<String, String> f30587bF;

    /* renamed from: bG */
    protected NetInfoModule f30588bG;

    /* renamed from: bH */
    protected AudioManager.OnAudioFocusChangeListener f30589bH;

    /* renamed from: bb */
    protected int f30590bb;

    /* renamed from: bc */
    protected int f30591bc;

    /* renamed from: bd */
    protected int f30592bd;

    /* renamed from: be */
    protected int f30593be;

    /* renamed from: bf */
    protected int f30594bf;

    /* renamed from: bg */
    protected int f30595bg;

    /* renamed from: bh */
    protected long f30596bh;

    /* renamed from: bi */
    protected long f30597bi;

    /* renamed from: bj */
    protected long f30598bj;

    /* renamed from: bk */
    protected float f30599bk;

    /* renamed from: bl */
    protected boolean f30600bl;

    /* renamed from: bm */
    protected boolean f30601bm;

    /* renamed from: bn */
    protected boolean f30602bn;

    /* renamed from: bo */
    protected boolean f30603bo;

    /* renamed from: bp */
    protected boolean f30604bp;

    /* renamed from: bq */
    protected boolean f30605bq;

    /* renamed from: br */
    protected boolean f30606br;

    /* renamed from: bs */
    protected boolean f30607bs;

    /* renamed from: bt */
    protected boolean f30608bt;

    /* renamed from: bu */
    protected boolean f30609bu;

    /* renamed from: bv */
    protected boolean f30610bv;

    /* renamed from: bw */
    protected AudioManager f30611bw;

    /* renamed from: bx */
    protected String f30612bx;

    /* renamed from: by */
    protected Context f30613by;

    /* renamed from: bz */
    protected String f30614bz;

    /* renamed from: A */
    public abstract void mo4441A();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo4451a();

    /* renamed from: aC */
    protected void m5111aC() {
    }

    /* renamed from: az */
    protected void m5092az() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract boolean mo5089b(Context context);

    public abstract GSYVideoViewBridge getGSYVideoManager();

    public abstract int getLayoutId();

    protected abstract void setStateAndUi(int i);

    @Override // com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: u */
    public void mo5079u() {
    }

    public GSYVideoView(@NonNull Context context) {
        super(context);
        this.f30590bb = -1;
        this.f30591bc = -22;
        this.f30595bg = -1;
        this.f30596bh = -1L;
        this.f30598bj = 0L;
        this.f30599bk = 1.0f;
        this.f30600bl = false;
        this.f30601bm = false;
        this.f30602bn = false;
        this.f30603bo = false;
        this.f30604bp = false;
        this.f30605bq = false;
        this.f30606br = false;
        this.f30607bs = false;
        this.f30608bt = true;
        this.f30609bu = false;
        this.f30610bv = true;
        this.f30612bx = "";
        this.f30584bC = AbstractC4806a.f26868x;
        this.f30587bF = new HashMap();
        this.f30589bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                if (i != 1) {
                    switch (i) {
                        case -3:
                            GSYVideoView.this.m5111aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5112aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5113aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5092az();
                }
            }
        };
        mo4424a(context);
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30590bb = -1;
        this.f30591bc = -22;
        this.f30595bg = -1;
        this.f30596bh = -1L;
        this.f30598bj = 0L;
        this.f30599bk = 1.0f;
        this.f30600bl = false;
        this.f30601bm = false;
        this.f30602bn = false;
        this.f30603bo = false;
        this.f30604bp = false;
        this.f30605bq = false;
        this.f30606br = false;
        this.f30607bs = false;
        this.f30608bt = true;
        this.f30609bu = false;
        this.f30610bv = true;
        this.f30612bx = "";
        this.f30584bC = AbstractC4806a.f26868x;
        this.f30587bF = new HashMap();
        this.f30589bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                if (i != 1) {
                    switch (i) {
                        case -3:
                            GSYVideoView.this.m5111aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5112aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5113aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5092az();
                }
            }
        };
        mo4424a(context);
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.f30590bb = -1;
        this.f30591bc = -22;
        this.f30595bg = -1;
        this.f30596bh = -1L;
        this.f30598bj = 0L;
        this.f30599bk = 1.0f;
        this.f30600bl = false;
        this.f30601bm = false;
        this.f30602bn = false;
        this.f30603bo = false;
        this.f30604bp = false;
        this.f30605bq = false;
        this.f30606br = false;
        this.f30607bs = false;
        this.f30608bt = true;
        this.f30609bu = false;
        this.f30610bv = true;
        this.f30612bx = "";
        this.f30584bC = AbstractC4806a.f26868x;
        this.f30587bF = new HashMap();
        this.f30589bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                if (i2 != 1) {
                    switch (i2) {
                        case -3:
                            GSYVideoView.this.m5111aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5112aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5113aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5092az();
                }
            }
        };
        mo4424a(context);
    }

    public GSYVideoView(Context context, Boolean bool) {
        super(context);
        this.f30590bb = -1;
        this.f30591bc = -22;
        this.f30595bg = -1;
        this.f30596bh = -1L;
        this.f30598bj = 0L;
        this.f30599bk = 1.0f;
        this.f30600bl = false;
        this.f30601bm = false;
        this.f30602bn = false;
        this.f30603bo = false;
        this.f30604bp = false;
        this.f30605bq = false;
        this.f30606br = false;
        this.f30607bs = false;
        this.f30608bt = true;
        this.f30609bu = false;
        this.f30610bv = true;
        this.f30612bx = "";
        this.f30584bC = AbstractC4806a.f26868x;
        this.f30587bF = new HashMap();
        this.f30589bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                if (i2 != 1) {
                    switch (i2) {
                        case -3:
                            GSYVideoView.this.m5111aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5112aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5113aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5092az();
                }
            }
        };
        this.f30601bm = bool.booleanValue();
        mo4424a(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: af */
    protected void mo5096af() {
        if (this.f30590bb == 5 && this.f30514O != null && !this.f30514O.isRecycled() && this.f30606br && this.f30511L != null && this.f30511L.isValid() && getGSYVideoManager().mo5072E()) {
            try {
                RectF rectF = new RectF(0.0f, 0.0f, this.f30512M.m5277d(), this.f30512M.m5276e());
                Canvas lockCanvas = this.f30511L.lockCanvas(new Rect(0, 0, this.f30512M.m5277d(), this.f30512M.m5276e()));
                if (lockCanvas != null) {
                    lockCanvas.drawBitmap(this.f30514O, (Rect) null, rectF, (Paint) null);
                    this.f30511L.unlockCanvasAndPost(lockCanvas);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: ag */
    public void mo5095ag() {
        try {
            if (this.f30590bb != 5 && this.f30514O != null && !this.f30514O.isRecycled() && this.f30606br) {
                this.f30514O.recycle();
                this.f30514O = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoWidth() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo5041w();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getCurrentVideoHeight() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo5040x();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getVideoSarNum() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo5075B();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p296f.MeasureHelper.AbstractC5669a
    public int getVideoSarDen() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo5074C();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aw */
    public void m5094aw() {
        if ((this.f30514O == null || this.f30514O.isRecycled()) && this.f30606br) {
            try {
                mo5142j();
            } catch (Exception e) {
                e.printStackTrace();
                this.f30514O = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getActivityContext() {
        return CommonUtil.m5581h(getContext());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4424a(Context context) {
        if (getActivityContext() != null) {
            this.f30613by = getActivityContext();
        } else {
            this.f30613by = context;
        }
        m5087c(this.f30613by);
        this.f30513N = (ViewGroup) findViewById(C5633R.C5635id.surface_container);
        if (!isInEditMode()) {
            this.f30592bd = getActivityContext().getResources().getDisplayMetrics().widthPixels;
            this.f30593be = getActivityContext().getResources().getDisplayMetrics().heightPixels;
            this.f30611bw = (AudioManager) getActivityContext().getApplicationContext().getSystemService("audio");
        }
    }

    /* renamed from: c */
    protected void m5087c(Context context) {
        try {
            View.inflate(context, getLayoutId(), this);
        } catch (InflateException e) {
            if (!e.toString().contains("GSYImageCover")) {
                e.printStackTrace();
                return;
            }
            Debuger.m5571c("********************\n*****   注意   *************************\n*该版本需要清除布局文件中的GSYImageCover\n****  Attention  ***\n*Please remove GSYImageCover from Layout in this Version\n********************\n");
            e.printStackTrace();
            throw new InflateException("该版本需要清除布局文件中的GSYImageCover，please remove GSYImageCover from your layout");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ax */
    public void mo4404ax() {
        if (this.f30586bE != null && this.f30590bb == 0) {
            Debuger.m5578a("onClickStartIcon");
            this.f30586bE.mo5681h(this.f30614bz, this.f30583bB, this);
        } else if (this.f30586bE != null) {
            Debuger.m5578a("onClickStartError");
            this.f30586bE.mo5685d(this.f30614bz, this.f30583bB, this);
        }
        mo5083o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void mo5083o() {
        m5093ay();
    }

    /* renamed from: ay */
    protected void m5093ay() {
        if (getGSYVideoManager().mo5056h() != null) {
            getGSYVideoManager().mo5056h().mo5080t();
        }
        if (this.f30586bE != null) {
            Debuger.m5578a("onStartPrepared");
            this.f30586bE.mo5683f(this.f30614bz, this.f30583bB, this);
        }
        getGSYVideoManager().mo5067a(this);
        getGSYVideoManager().mo5066a(this.f30612bx);
        getGSYVideoManager().mo5057d(this.f30591bc);
        this.f30611bw.requestAudioFocus(this.f30589bH, 3, 2);
        ((Activity) getActivityContext()).getWindow().addFlags(128);
        this.f30595bg = -1;
        GSYVideoViewBridge gSYVideoManager = getGSYVideoManager();
        String str = this.f30582bA;
        Map<String, String> map = this.f30587bF;
        if (map == null) {
            map = new HashMap<>();
        }
        gSYVideoManager.mo5065a(str, map, this.f30602bn, this.f30599bk, this.f30600bl, this.f30585bD);
        setStateAndUi(1);
    }

    /* renamed from: aA */
    protected void m5113aA() {
        post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.2
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoView.this.f30610bv) {
                    GSYVideoView.this.mo4451a();
                } else {
                    GSYVideoView.this.mo4386x();
                }
            }
        });
    }

    /* renamed from: aB */
    protected void m5112aB() {
        try {
            mo4386x();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public boolean mo5114a(String str, boolean z, String str2) {
        return mo5115a(str, z, null, str2);
    }

    /* renamed from: b */
    public boolean m5088b(String str, boolean z, File file, Map<String, String> map, String str2) {
        if (!mo5115a(str, z, file, str2)) {
            return false;
        }
        Map<String, String> map2 = this.f30587bF;
        if (map2 != null) {
            map2.clear();
        } else {
            this.f30587bF = new HashMap();
        }
        if (map == null) {
            return true;
        }
        this.f30587bF.putAll(map);
        return true;
    }

    /* renamed from: a */
    public boolean mo5115a(String str, boolean z, File file, String str2) {
        return mo4413a(str, z, file, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo4413a(String str, boolean z, File file, String str2, boolean z2) {
        this.f30600bl = z;
        this.f30585bD = file;
        this.f30614bz = str;
        if (m5106aH() && System.currentTimeMillis() - this.f30598bj < AdaptiveTrackSelection.f17650f) {
            return false;
        }
        this.f30590bb = 0;
        this.f30582bA = str;
        this.f30583bB = str2;
        if (!z2) {
            return true;
        }
        setStateAndUi(0);
        return true;
    }

    /* renamed from: aD */
    public void m5110aD() {
        setStateAndUi(0);
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: x */
    public void mo4386x() {
        if (this.f30590bb == 1) {
            this.f30607bs = true;
        }
        try {
            if (getGSYVideoManager() != null && getGSYVideoManager().mo5039y()) {
                setStateAndUi(5);
                this.f30597bi = getGSYVideoManager().mo5038z();
                if (getGSYVideoManager() != null) {
                    getGSYVideoManager().mo5042v();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: y */
    public void mo5077y() {
        mo5086c(true);
    }

    /* renamed from: c */
    public void mo5086c(boolean z) {
        this.f30607bs = false;
        if (this.f30590bb == 5) {
            try {
                if (this.f30597bi > 0 && getGSYVideoManager() != null) {
                    if (z) {
                        getGSYVideoManager().mo5069a(this.f30597bi);
                    }
                    getGSYVideoManager().mo5044t();
                    setStateAndUi(2);
                    if (this.f30611bw != null && !this.f30610bv) {
                        this.f30611bw.requestAudioFocus(this.f30589bH, 3, 2);
                    }
                    this.f30597bi = 0L;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aE */
    public void m5109aE() {
        final long currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        Debuger.m5571c("******* Net State Changed. renew player to connect *******" + currentPositionWhenPlaying);
        getGSYVideoManager().mo5054j();
        postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.3
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoView.this.setSeekOnStart(currentPositionWhenPlaying);
                GSYVideoView.this.mo4441A();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aF */
    public void m5108aF() {
        m5107aG();
        Debuger.m5571c("Link Or mCache Error, Please Try Again " + this.f30614bz);
        if (this.f30600bl) {
            Debuger.m5571c("mCache Link " + this.f30582bA);
        }
        this.f30582bA = this.f30614bz;
    }

    /* renamed from: r */
    public void mo5082r() {
        if (this.f30590bb == 1) {
            this.f30609bu = true;
            if (this.f30586bE != null && m5106aH()) {
                Debuger.m5578a("onPrepared");
                this.f30586bE.mo5688a(this.f30614bz, this.f30583bB, this);
            }
            if (!this.f30608bt) {
                setStateAndUi(5);
            } else {
                mo5084e();
            }
        }
    }

    /* renamed from: s */
    public void mo5081s() {
        setStateAndUi(6);
        this.f30598bj = 0L;
        this.f30597bi = 0L;
        if (this.f30513N.getChildCount() > 0) {
            this.f30513N.removeAllViews();
        }
        if (!this.f30601bm) {
            getGSYVideoManager().mo5060b((GSYMediaPlayerListener) null);
        }
        this.f30611bw.abandonAudioFocus(this.f30589bH);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        m5103aL();
        if (this.f30586bE != null && m5106aH()) {
            Debuger.m5578a("onAutoComplete");
            this.f30586bE.mo5686c(this.f30614bz, this.f30583bB, this);
        }
    }

    /* renamed from: t */
    public void mo5080t() {
        setStateAndUi(0);
        this.f30598bj = 0L;
        this.f30597bi = 0L;
        if (this.f30513N.getChildCount() > 0) {
            this.f30513N.removeAllViews();
        }
        if (!this.f30601bm) {
            getGSYVideoManager().mo5067a((GSYMediaPlayerListener) null);
            getGSYVideoManager().mo5060b((GSYMediaPlayerListener) null);
        }
        getGSYVideoManager().mo5063b(0);
        getGSYVideoManager().mo5059c(0);
        this.f30611bw.abandonAudioFocus(this.f30589bH);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        m5103aL();
    }

    /* renamed from: a */
    public void mo4426a(int i, int i2) {
        if (this.f30604bp) {
            this.f30604bp = false;
            m5109aE();
            VideoAllCallBack hVar = this.f30586bE;
            if (hVar != null) {
                hVar.mo5682g(this.f30614bz, this.f30583bB, this);
            }
        } else if (i != 38 && i != -38) {
            setStateAndUi(7);
            m5108aF();
            VideoAllCallBack hVar2 = this.f30586bE;
            if (hVar2 != null) {
                hVar2.mo5682g(this.f30614bz, this.f30583bB, this);
            }
        }
    }

    /* renamed from: b */
    public void mo5090b(int i, int i2) {
        int i3;
        if (i == 701) {
            int i4 = this.f30590bb;
            this.f30595bg = i4;
            if (this.f30603bo && i4 != 1 && i4 > 0) {
                setStateAndUi(3);
            }
        } else if (i == 702) {
            int i5 = this.f30595bg;
            if (i5 != -1) {
                if (i5 == 3) {
                    this.f30595bg = 2;
                }
                if (this.f30603bo && (i3 = this.f30590bb) != 1 && i3 > 0) {
                    setStateAndUi(this.f30595bg);
                }
                this.f30595bg = -1;
            }
        } else if (i == getGSYVideoManager().mo5073D()) {
            this.f30518S = i2;
            Debuger.m5578a("Video Rotate Info " + i2);
            if (this.f30512M != null) {
                this.f30512M.m5292a(this.f30518S);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: v */
    public void mo5078v() {
        int l = getGSYVideoManager().mo5052l();
        int m = getGSYVideoManager().mo5051m();
        if (l != 0 && m != 0 && this.f30512M != null) {
            this.f30512M.m5293a();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    protected void setDisplay(Surface surface) {
        getGSYVideoManager().mo5068a(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: d */
    protected void mo5085d(Surface surface) {
        getGSYVideoManager().mo5061b(surface);
    }

    /* renamed from: aG */
    public void m5107aG() {
        if (getGSYVideoManager().mo5048p() && this.f30600bl) {
            Debuger.m5571c("Play Error " + this.f30582bA);
            this.f30582bA = this.f30614bz;
            getGSYVideoManager().mo5058c(this.f30613by, this.f30585bD, this.f30614bz);
        } else if (this.f30582bA.contains("127.0.0.1")) {
            getGSYVideoManager().mo5058c(getContext(), this.f30585bD, this.f30614bz);
        }
    }

    public int getCurrentPositionWhenPlaying() {
        int i = this.f30590bb;
        int i2 = 0;
        if (i == 2 || i == 5) {
            try {
                i2 = (int) getGSYVideoManager().mo5038z();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        if (i2 == 0) {
            long j = this.f30597bi;
            if (j > 0) {
                return (int) j;
            }
        }
        return i2;
    }

    public int getDuration() {
        try {
            return (int) getGSYVideoManager().mo5076A();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: U_ */
    public void mo5118U_() {
        this.f30598bj = 0L;
        if (m5106aH() && System.currentTimeMillis() - this.f30598bj > AdaptiveTrackSelection.f17650f) {
            mo4451a();
        }
    }

    /* renamed from: e */
    public void mo5084e() {
        if (!this.f30609bu) {
            mo5083o();
        }
        try {
            if (getGSYVideoManager() != null) {
                getGSYVideoManager().mo5044t();
            }
            setStateAndUi(2);
            if (getGSYVideoManager() != null && this.f30596bh > 0) {
                getGSYVideoManager().mo5069a(this.f30596bh);
                this.f30596bh = 0L;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        m5146ad();
        mo4412aI();
        m5105aJ();
        this.f30603bo = true;
        if (this.f30512M != null) {
            this.f30512M.m5271j();
        }
        if (this.f30607bs) {
            mo4386x();
            this.f30607bs = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aH */
    public boolean m5106aH() {
        return getGSYVideoManager().mo5056h() != null && getGSYVideoManager().mo5056h() == this;
    }

    /* renamed from: aI */
    protected void mo4412aI() {
        if (this.f30588bG == null) {
            this.f30588bG = new NetInfoModule(getActivityContext().getApplicationContext(), new NetInfoModule.AbstractC5672b() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.4
                @Override // com.shuyu.gsyvideoplayer.p296f.NetInfoModule.AbstractC5672b
                /* renamed from: a */
                public void mo4384a(String str) {
                    if (!GSYVideoView.this.f30584bC.equals(str)) {
                        Debuger.m5571c("******* change network state ******* " + str);
                        GSYVideoView.this.f30604bp = true;
                    }
                    GSYVideoView.this.f30584bC = str;
                }
            });
            this.f30584bC = this.f30588bG.m5354f();
        }
    }

    /* renamed from: aJ */
    protected void m5105aJ() {
        NetInfoModule kVar = this.f30588bG;
        if (kVar != null) {
            kVar.m5360a();
        }
    }

    /* renamed from: aK */
    protected void m5104aK() {
        NetInfoModule kVar = this.f30588bG;
        if (kVar != null) {
            kVar.m5358b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aL */
    public void m5103aL() {
        NetInfoModule kVar = this.f30588bG;
        if (kVar != null) {
            kVar.m5358b();
            this.f30588bG = null;
        }
    }

    public int getCurrentState() {
        return this.f30590bb;
    }

    /* renamed from: aM */
    public boolean m5102aM() {
        int i = this.f30590bb;
        return (i < 0 || i == 0 || i == 6 || i == 7) ? false : true;
    }

    public String getPlayTag() {
        return this.f30612bx;
    }

    public void setPlayTag(String str) {
        this.f30612bx = str;
    }

    public int getPlayPosition() {
        return this.f30591bc;
    }

    public void setPlayPosition(int i) {
        this.f30591bc = i;
    }

    public long getNetSpeed() {
        return getGSYVideoManager().mo5047q();
    }

    public String getNetSpeedText() {
        return CommonUtil.m5597a(getNetSpeed());
    }

    public long getSeekOnStart() {
        return this.f30596bh;
    }

    public void setSeekOnStart(long j) {
        this.f30596bh = j;
    }

    public int getBuffterPoint() {
        return this.f30594bf;
    }

    /* renamed from: aN */
    public boolean m5101aN() {
        return this.f30601bm;
    }

    public void setIfCurrentIsFullscreen(boolean z) {
        this.f30601bm = z;
    }

    /* renamed from: aO */
    public boolean m5100aO() {
        return this.f30602bn;
    }

    public void setLooping(boolean z) {
        this.f30602bn = z;
    }

    public void setVideoAllCallBack(VideoAllCallBack hVar) {
        this.f30586bE = hVar;
    }

    public float getSpeed() {
        return this.f30599bk;
    }

    public void setSpeed(float f) {
        m5117a(f, false);
    }

    /* renamed from: a */
    public void m5117a(float f, boolean z) {
        this.f30599bk = f;
        this.f30605bq = z;
        if (getGSYVideoManager() != null) {
            getGSYVideoManager().mo5071a(f, z);
        }
    }

    /* renamed from: b */
    public void m5091b(float f, boolean z) {
        m5117a(f, z);
        getGSYVideoManager().mo5064b(f, z);
    }

    /* renamed from: aP */
    public boolean m5099aP() {
        return this.f30606br;
    }

    public void setShowPauseCover(boolean z) {
        this.f30606br = z;
    }

    /* renamed from: a */
    public void m5116a(long j) {
        try {
            if (getGSYVideoManager() != null && j > 0) {
                getGSYVideoManager().mo5069a(j);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: aQ */
    public boolean m5098aQ() {
        return this.f30608bt;
    }

    public void setStartAfterPrepared(boolean z) {
        this.f30608bt = z;
    }

    /* renamed from: aR */
    public boolean m5097aR() {
        return this.f30610bv;
    }

    public void setReleaseWhenLossAudio(boolean z) {
        this.f30610bv = z;
    }

    public Map<String, String> getMapHeadData() {
        return this.f30587bF;
    }

    public void setMapHeadData(Map<String, String> map) {
        if (map != null) {
            this.f30587bF = map;
        }
    }
}
