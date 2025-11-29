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
import com.niming.weipa.p292a.AbstractC5211a;
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.p322c.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import com.shuyu.gsyvideoplayer.p325f.NetInfoModule;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public abstract class GSYVideoView extends GSYTextureRenderView implements GSYMediaPlayerListener {

    /* renamed from: aT */
    public static final int f34207aT = 0;

    /* renamed from: aU */
    public static final int f34208aU = 1;

    /* renamed from: aV */
    public static final int f34209aV = 2;

    /* renamed from: aW */
    public static final int f34210aW = 3;

    /* renamed from: aX */
    public static final int f34211aX = 5;

    /* renamed from: aY */
    public static final int f34212aY = 6;

    /* renamed from: aZ */
    public static final int f34213aZ = 7;

    /* renamed from: ba */
    public static final int f34214ba = 2000;

    /* renamed from: bA */
    protected String f34215bA;

    /* renamed from: bB */
    protected String f34216bB;

    /* renamed from: bC */
    protected String f34217bC;

    /* renamed from: bD */
    protected File f34218bD;

    /* renamed from: bE */
    protected VideoAllCallBack f34219bE;

    /* renamed from: bF */
    protected Map<String, String> f34220bF;

    /* renamed from: bG */
    protected NetInfoModule f34221bG;

    /* renamed from: bH */
    protected AudioManager.OnAudioFocusChangeListener f34222bH;

    /* renamed from: bb */
    protected int f34223bb;

    /* renamed from: bc */
    protected int f34224bc;

    /* renamed from: bd */
    protected int f34225bd;

    /* renamed from: be */
    protected int f34226be;

    /* renamed from: bf */
    protected int f34227bf;

    /* renamed from: bg */
    protected int f34228bg;

    /* renamed from: bh */
    protected long f34229bh;

    /* renamed from: bi */
    protected long f34230bi;

    /* renamed from: bj */
    protected long f34231bj;

    /* renamed from: bk */
    protected float f34232bk;

    /* renamed from: bl */
    protected boolean f34233bl;

    /* renamed from: bm */
    protected boolean f34234bm;

    /* renamed from: bn */
    protected boolean f34235bn;

    /* renamed from: bo */
    protected boolean f34236bo;

    /* renamed from: bp */
    protected boolean f34237bp;

    /* renamed from: bq */
    protected boolean f34238bq;

    /* renamed from: br */
    protected boolean f34239br;

    /* renamed from: bs */
    protected boolean f34240bs;

    /* renamed from: bt */
    protected boolean f34241bt;

    /* renamed from: bu */
    protected boolean f34242bu;

    /* renamed from: bv */
    protected boolean f34243bv;

    /* renamed from: bw */
    protected AudioManager f34244bw;

    /* renamed from: bx */
    protected String f34245bx;

    /* renamed from: by */
    protected Context f34246by;

    /* renamed from: bz */
    protected String f34247bz;

    /* renamed from: U_ */
    public abstract void mo4357U_();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract void mo5033a();

    /* renamed from: aC */
    protected void m5026aC() {
    }

    /* renamed from: az */
    protected void m5007az() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract boolean mo5004b(Context context);

    public abstract GSYVideoViewBridge getGSYVideoManager();

    public abstract int getLayoutId();

    protected abstract void setStateAndUi(int i);

    @Override // com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: v */
    public void mo4995v() {
    }

    public GSYVideoView(@NonNull Context context) {
        super(context);
        this.f34223bb = -1;
        this.f34224bc = -22;
        this.f34228bg = -1;
        this.f34229bh = -1L;
        this.f34231bj = 0L;
        this.f34232bk = 1.0f;
        this.f34233bl = false;
        this.f34234bm = false;
        this.f34235bn = false;
        this.f34236bo = false;
        this.f34237bp = false;
        this.f34238bq = false;
        this.f34239br = false;
        this.f34240bs = false;
        this.f34241bt = true;
        this.f34242bu = false;
        this.f34243bv = true;
        this.f34245bx = "";
        this.f34217bC = AbstractC5211a.f29107y;
        this.f34220bF = new HashMap();
        this.f34222bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                if (i != 1) {
                    switch (i) {
                        case -3:
                            GSYVideoView.this.m5026aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5027aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5028aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5007az();
                }
            }
        };
        mo4351a(context);
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34223bb = -1;
        this.f34224bc = -22;
        this.f34228bg = -1;
        this.f34229bh = -1L;
        this.f34231bj = 0L;
        this.f34232bk = 1.0f;
        this.f34233bl = false;
        this.f34234bm = false;
        this.f34235bn = false;
        this.f34236bo = false;
        this.f34237bp = false;
        this.f34238bq = false;
        this.f34239br = false;
        this.f34240bs = false;
        this.f34241bt = true;
        this.f34242bu = false;
        this.f34243bv = true;
        this.f34245bx = "";
        this.f34217bC = AbstractC5211a.f29107y;
        this.f34220bF = new HashMap();
        this.f34222bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i) {
                if (i != 1) {
                    switch (i) {
                        case -3:
                            GSYVideoView.this.m5026aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5027aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5028aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5007az();
                }
            }
        };
        mo4351a(context);
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        this.f34223bb = -1;
        this.f34224bc = -22;
        this.f34228bg = -1;
        this.f34229bh = -1L;
        this.f34231bj = 0L;
        this.f34232bk = 1.0f;
        this.f34233bl = false;
        this.f34234bm = false;
        this.f34235bn = false;
        this.f34236bo = false;
        this.f34237bp = false;
        this.f34238bq = false;
        this.f34239br = false;
        this.f34240bs = false;
        this.f34241bt = true;
        this.f34242bu = false;
        this.f34243bv = true;
        this.f34245bx = "";
        this.f34217bC = AbstractC5211a.f29107y;
        this.f34220bF = new HashMap();
        this.f34222bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                if (i2 != 1) {
                    switch (i2) {
                        case -3:
                            GSYVideoView.this.m5026aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5027aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5028aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5007az();
                }
            }
        };
        mo4351a(context);
    }

    public GSYVideoView(Context context, Boolean bool) {
        super(context);
        this.f34223bb = -1;
        this.f34224bc = -22;
        this.f34228bg = -1;
        this.f34229bh = -1L;
        this.f34231bj = 0L;
        this.f34232bk = 1.0f;
        this.f34233bl = false;
        this.f34234bm = false;
        this.f34235bn = false;
        this.f34236bo = false;
        this.f34237bp = false;
        this.f34238bq = false;
        this.f34239br = false;
        this.f34240bs = false;
        this.f34241bt = true;
        this.f34242bu = false;
        this.f34243bv = true;
        this.f34245bx = "";
        this.f34217bC = AbstractC5211a.f29107y;
        this.f34220bF = new HashMap();
        this.f34222bH = new AudioManager.OnAudioFocusChangeListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.1
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                if (i2 != 1) {
                    switch (i2) {
                        case -3:
                            GSYVideoView.this.m5026aC();
                            return;
                        case -2:
                            GSYVideoView.this.m5027aB();
                            return;
                        case -1:
                            GSYVideoView.this.m5028aA();
                            return;
                        default:
                            return;
                    }
                } else {
                    GSYVideoView.this.m5007az();
                }
            }
        };
        this.f34234bm = bool.booleanValue();
        mo4351a(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: ag */
    protected void mo5011ag() {
        if (this.f34223bb == 5 && this.f34147O != null && !this.f34147O.isRecycled() && this.f34239br && this.f34144L != null && this.f34144L.isValid() && getGSYVideoManager().mo4988E()) {
            try {
                RectF rectF = new RectF(0.0f, 0.0f, this.f34145M.m5198d(), this.f34145M.m5197e());
                Canvas lockCanvas = this.f34144L.lockCanvas(new Rect(0, 0, this.f34145M.m5198d(), this.f34145M.m5197e()));
                if (lockCanvas != null) {
                    lockCanvas.drawBitmap(this.f34147O, (Rect) null, rectF, (Paint) null);
                    this.f34144L.unlockCanvasAndPost(lockCanvas);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: ah */
    public void mo5010ah() {
        try {
            if (this.f34223bb != 5 && this.f34147O != null && !this.f34147O.isRecycled() && this.f34239br) {
                this.f34147O.recycle();
                this.f34147O = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoWidth() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo4957w();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getCurrentVideoHeight() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo4956x();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarNum() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo4991B();
        }
        return 0;
    }

    @Override // com.shuyu.gsyvideoplayer.p325f.MeasureHelper.AbstractC6741a
    public int getVideoSarDen() {
        if (getGSYVideoManager() != null) {
            return getGSYVideoManager().mo4990C();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aw */
    public void m5009aw() {
        if ((this.f34147O == null || this.f34147O.isRecycled()) && this.f34239br) {
            try {
                mo5061j();
            } catch (Exception e) {
                e.printStackTrace();
                this.f34147O = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getActivityContext() {
        return CommonUtil.m5502h(getContext());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4351a(Context context) {
        if (getActivityContext() != null) {
            this.f34246by = getActivityContext();
        } else {
            this.f34246by = context;
        }
        m5002c(this.f34246by);
        this.f34146N = (ViewGroup) findViewById(C6705R.C6707id.surface_container);
        if (!isInEditMode()) {
            this.f34225bd = getActivityContext().getResources().getDisplayMetrics().widthPixels;
            this.f34226be = getActivityContext().getResources().getDisplayMetrics().heightPixels;
            this.f34244bw = (AudioManager) getActivityContext().getApplicationContext().getSystemService("audio");
        }
    }

    /* renamed from: c */
    protected void m5002c(Context context) {
        try {
            View.inflate(context, getLayoutId(), this);
        } catch (InflateException e) {
            if (!e.toString().contains("GSYImageCover")) {
                e.printStackTrace();
                return;
            }
            Debuger.m5492c("********************\n*****   注意   *************************\n*该版本需要清除布局文件中的GSYImageCover\n****  Attention  ***\n*Please remove GSYImageCover from Layout in this Version\n********************\n");
            e.printStackTrace();
            throw new InflateException("该版本需要清除布局文件中的GSYImageCover，please remove GSYImageCover from your layout");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ax */
    public void mo4332ax() {
        if (this.f34219bE != null && this.f34223bb == 0) {
            Debuger.m5499a("onClickStartIcon");
            this.f34219bE.mo5602h(this.f34247bz, this.f34216bB, this);
        } else if (this.f34219bE != null) {
            Debuger.m5499a("onClickStartError");
            this.f34219bE.mo5606d(this.f34247bz, this.f34216bB, this);
        }
        mo5034C();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: C */
    public void mo5034C() {
        m5008ay();
    }

    /* renamed from: ay */
    protected void m5008ay() {
        if (getGSYVideoManager().mo4972h() != null) {
            getGSYVideoManager().mo4972h().mo4996u();
        }
        if (this.f34219bE != null) {
            Debuger.m5499a("onStartPrepared");
            this.f34219bE.mo5604f(this.f34247bz, this.f34216bB, this);
        }
        getGSYVideoManager().mo4983a(this);
        getGSYVideoManager().mo4982a(this.f34245bx);
        getGSYVideoManager().mo4973d(this.f34224bc);
        this.f34244bw.requestAudioFocus(this.f34222bH, 3, 2);
        ((Activity) getActivityContext()).getWindow().addFlags(128);
        this.f34228bg = -1;
        GSYVideoViewBridge gSYVideoManager = getGSYVideoManager();
        String str = this.f34215bA;
        Map<String, String> map = this.f34220bF;
        if (map == null) {
            map = new HashMap<>();
        }
        gSYVideoManager.mo4981a(str, map, this.f34235bn, this.f34232bk, this.f34233bl, this.f34218bD);
        setStateAndUi(1);
    }

    /* renamed from: aA */
    protected void m5028aA() {
        post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.2
            @Override // java.lang.Runnable
            public void run() {
                if (GSYVideoView.this.f34243bv) {
                    GSYVideoView.this.mo5033a();
                } else {
                    GSYVideoView.this.mo4312y();
                }
            }
        });
    }

    /* renamed from: aB */
    protected void m5027aB() {
        try {
            mo4312y();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public boolean mo5029a(String str, boolean z, String str2) {
        return mo5030a(str, z, null, str2);
    }

    /* renamed from: b */
    public boolean m5003b(String str, boolean z, File file, Map<String, String> map, String str2) {
        if (!mo5030a(str, z, file, str2)) {
            return false;
        }
        Map<String, String> map2 = this.f34220bF;
        if (map2 != null) {
            map2.clear();
        } else {
            this.f34220bF = new HashMap();
        }
        if (map == null) {
            return true;
        }
        this.f34220bF.putAll(map);
        return true;
    }

    /* renamed from: a */
    public boolean mo5030a(String str, boolean z, File file, String str2) {
        return mo4340a(str, z, file, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean mo4340a(String str, boolean z, File file, String str2, boolean z2) {
        this.f34233bl = z;
        this.f34218bD = file;
        this.f34247bz = str;
        if (m5021aH() && System.currentTimeMillis() - this.f34231bj < AdaptiveTrackSelection.f19676f) {
            return false;
        }
        this.f34223bb = 0;
        this.f34215bA = str;
        this.f34216bB = str2;
        if (!z2) {
            return true;
        }
        setStateAndUi(0);
        return true;
    }

    /* renamed from: aD */
    public void m5025aD() {
        setStateAndUi(0);
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: y */
    public void mo4312y() {
        if (this.f34223bb == 1) {
            this.f34240bs = true;
        }
        try {
            if (getGSYVideoManager() != null && getGSYVideoManager().mo4955y()) {
                setStateAndUi(5);
                this.f34230bi = getGSYVideoManager().mo4954z();
                if (getGSYVideoManager() != null) {
                    getGSYVideoManager().mo4958v();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: z */
    public void mo4993z() {
        mo5001c(true);
    }

    /* renamed from: c */
    public void mo5001c(boolean z) {
        this.f34240bs = false;
        if (this.f34223bb == 5) {
            try {
                if (this.f34230bi > 0 && getGSYVideoManager() != null) {
                    if (z) {
                        getGSYVideoManager().mo4985a(this.f34230bi);
                    }
                    getGSYVideoManager().mo4960t();
                    setStateAndUi(2);
                    if (this.f34244bw != null && !this.f34243bv) {
                        this.f34244bw.requestAudioFocus(this.f34222bH, 3, 2);
                    }
                    this.f34230bi = 0L;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aE */
    public void m5024aE() {
        final long currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        Debuger.m5492c("******* Net State Changed. renew player to connect *******" + currentPositionWhenPlaying);
        getGSYVideoManager().mo4970j();
        postDelayed(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.3
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoView.this.setSeekOnStart(currentPositionWhenPlaying);
                GSYVideoView.this.mo4357U_();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aF */
    public void m5023aF() {
        m5022aG();
        Debuger.m5492c("Link Or mCache Error, Please Try Again " + this.f34247bz);
        if (this.f34233bl) {
            Debuger.m5492c("mCache Link " + this.f34215bA);
        }
        this.f34215bA = this.f34247bz;
    }

    /* renamed from: s */
    public void mo4998s() {
        if (this.f34223bb == 1) {
            this.f34242bu = true;
            if (this.f34219bE != null && m5021aH()) {
                Debuger.m5499a("onPrepared");
                this.f34219bE.mo5609a(this.f34247bz, this.f34216bB, this);
            }
            if (!this.f34241bt) {
                setStateAndUi(5);
            } else {
                mo4999e();
            }
        }
    }

    /* renamed from: t */
    public void mo4997t() {
        setStateAndUi(6);
        this.f34231bj = 0L;
        this.f34230bi = 0L;
        if (this.f34146N.getChildCount() > 0) {
            this.f34146N.removeAllViews();
        }
        if (!this.f34234bm) {
            getGSYVideoManager().mo4976b((GSYMediaPlayerListener) null);
        }
        this.f34244bw.abandonAudioFocus(this.f34222bH);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        m5018aL();
        if (this.f34219bE != null && m5021aH()) {
            Debuger.m5499a("onAutoComplete");
            this.f34219bE.mo5607c(this.f34247bz, this.f34216bB, this);
        }
    }

    /* renamed from: u */
    public void mo4996u() {
        setStateAndUi(0);
        this.f34231bj = 0L;
        this.f34230bi = 0L;
        if (this.f34146N.getChildCount() > 0) {
            this.f34146N.removeAllViews();
        }
        if (!this.f34234bm) {
            getGSYVideoManager().mo4983a((GSYMediaPlayerListener) null);
            getGSYVideoManager().mo4976b((GSYMediaPlayerListener) null);
        }
        getGSYVideoManager().mo4979b(0);
        getGSYVideoManager().mo4975c(0);
        this.f34244bw.abandonAudioFocus(this.f34222bH);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        m5018aL();
    }

    /* renamed from: a */
    public void mo4353a(int i, int i2) {
        if (this.f34237bp) {
            this.f34237bp = false;
            m5024aE();
            VideoAllCallBack hVar = this.f34219bE;
            if (hVar != null) {
                hVar.mo5603g(this.f34247bz, this.f34216bB, this);
            }
        } else if (i != 38 && i != -38) {
            setStateAndUi(7);
            m5023aF();
            VideoAllCallBack hVar2 = this.f34219bE;
            if (hVar2 != null) {
                hVar2.mo5603g(this.f34247bz, this.f34216bB, this);
            }
        }
    }

    /* renamed from: b */
    public void mo5005b(int i, int i2) {
        int i3;
        if (i == 701) {
            int i4 = this.f34223bb;
            this.f34228bg = i4;
            if (this.f34236bo && i4 != 1 && i4 > 0) {
                setStateAndUi(3);
            }
        } else if (i == 702) {
            int i5 = this.f34228bg;
            if (i5 != -1) {
                if (i5 == 3) {
                    this.f34228bg = 2;
                }
                if (this.f34236bo && (i3 = this.f34223bb) != 1 && i3 > 0) {
                    setStateAndUi(this.f34228bg);
                }
                this.f34228bg = -1;
            }
        } else if (i == getGSYVideoManager().mo4989D()) {
            this.f34151S = i2;
            Debuger.m5499a("Video Rotate Info " + i2);
            if (this.f34145M != null) {
                this.f34145M.m5213a(this.f34151S);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: w */
    public void mo4994w() {
        int l = getGSYVideoManager().mo4968l();
        int m = getGSYVideoManager().mo4967m();
        if (l != 0 && m != 0 && this.f34145M != null) {
            this.f34145M.m5214a();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    protected void setDisplay(Surface surface) {
        getGSYVideoManager().mo4984a(surface);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    /* renamed from: d */
    protected void mo5000d(Surface surface) {
        getGSYVideoManager().mo4977b(surface);
    }

    /* renamed from: aG */
    public void m5022aG() {
        if (getGSYVideoManager().mo4964p() && this.f34233bl) {
            Debuger.m5492c("Play Error " + this.f34215bA);
            this.f34215bA = this.f34247bz;
            getGSYVideoManager().mo4974c(this.f34246by, this.f34218bD, this.f34247bz);
        } else if (this.f34215bA.contains("127.0.0.1")) {
            getGSYVideoManager().mo4974c(getContext(), this.f34218bD, this.f34247bz);
        }
    }

    public int getCurrentPositionWhenPlaying() {
        int i = this.f34223bb;
        int i2 = 0;
        if (i == 2 || i == 5) {
            try {
                i2 = (int) getGSYVideoManager().mo4954z();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        if (i2 == 0) {
            long j = this.f34230bi;
            if (j > 0) {
                return (int) j;
            }
        }
        return i2;
    }

    public int getDuration() {
        try {
            return (int) getGSYVideoManager().mo4992A();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: A */
    public void mo5035A() {
        this.f34231bj = 0L;
        if (m5021aH() && System.currentTimeMillis() - this.f34231bj > AdaptiveTrackSelection.f19676f) {
            mo5033a();
        }
    }

    /* renamed from: e */
    public void mo4999e() {
        if (!this.f34242bu) {
            mo5034C();
        }
        try {
            if (getGSYVideoManager() != null) {
                getGSYVideoManager().mo4960t();
            }
            setStateAndUi(2);
            if (getGSYVideoManager() != null && this.f34229bh > 0) {
                getGSYVideoManager().mo4985a(this.f34229bh);
                this.f34229bh = 0L;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        m5065ae();
        mo4339aI();
        m5020aJ();
        this.f34236bo = true;
        if (this.f34145M != null) {
            this.f34145M.m5192j();
        }
        if (this.f34240bs) {
            mo4312y();
            this.f34240bs = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aH */
    public boolean m5021aH() {
        return getGSYVideoManager().mo4972h() != null && getGSYVideoManager().mo4972h() == this;
    }

    /* renamed from: aI */
    protected void mo4339aI() {
        if (this.f34221bG == null) {
            this.f34221bG = new NetInfoModule(getActivityContext().getApplicationContext(), new NetInfoModule.AbstractC6744b() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoView.4
                @Override // com.shuyu.gsyvideoplayer.p325f.NetInfoModule.AbstractC6744b
                /* renamed from: a */
                public void mo4311a(String str) {
                    if (!GSYVideoView.this.f34217bC.equals(str)) {
                        Debuger.m5492c("******* change network state ******* " + str);
                        GSYVideoView.this.f34237bp = true;
                    }
                    GSYVideoView.this.f34217bC = str;
                }
            });
            this.f34217bC = this.f34221bG.m5275f();
        }
    }

    /* renamed from: aJ */
    protected void m5020aJ() {
        NetInfoModule kVar = this.f34221bG;
        if (kVar != null) {
            kVar.m5281a();
        }
    }

    /* renamed from: aK */
    protected void m5019aK() {
        NetInfoModule kVar = this.f34221bG;
        if (kVar != null) {
            kVar.m5279b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aL */
    public void m5018aL() {
        NetInfoModule kVar = this.f34221bG;
        if (kVar != null) {
            kVar.m5279b();
            this.f34221bG = null;
        }
    }

    public int getCurrentState() {
        return this.f34223bb;
    }

    /* renamed from: aM */
    public boolean m5017aM() {
        int i = this.f34223bb;
        return (i < 0 || i == 0 || i == 6 || i == 7) ? false : true;
    }

    public String getPlayTag() {
        return this.f34245bx;
    }

    public void setPlayTag(String str) {
        this.f34245bx = str;
    }

    public int getPlayPosition() {
        return this.f34224bc;
    }

    public void setPlayPosition(int i) {
        this.f34224bc = i;
    }

    public long getNetSpeed() {
        return getGSYVideoManager().mo4963q();
    }

    public String getNetSpeedText() {
        return CommonUtil.m5518a(getNetSpeed());
    }

    public long getSeekOnStart() {
        return this.f34229bh;
    }

    public void setSeekOnStart(long j) {
        this.f34229bh = j;
    }

    public int getBuffterPoint() {
        return this.f34227bf;
    }

    /* renamed from: aN */
    public boolean m5016aN() {
        return this.f34234bm;
    }

    public void setIfCurrentIsFullscreen(boolean z) {
        this.f34234bm = z;
    }

    /* renamed from: aO */
    public boolean m5015aO() {
        return this.f34235bn;
    }

    public void setLooping(boolean z) {
        this.f34235bn = z;
    }

    public void setVideoAllCallBack(VideoAllCallBack hVar) {
        this.f34219bE = hVar;
    }

    public float getSpeed() {
        return this.f34232bk;
    }

    public void setSpeed(float f) {
        m5032a(f, false);
    }

    /* renamed from: a */
    public void m5032a(float f, boolean z) {
        this.f34232bk = f;
        this.f34238bq = z;
        if (getGSYVideoManager() != null) {
            getGSYVideoManager().mo4987a(f, z);
        }
    }

    /* renamed from: b */
    public void m5006b(float f, boolean z) {
        m5032a(f, z);
        getGSYVideoManager().mo4980b(f, z);
    }

    /* renamed from: aP */
    public boolean m5014aP() {
        return this.f34239br;
    }

    public void setShowPauseCover(boolean z) {
        this.f34239br = z;
    }

    /* renamed from: a */
    public void m5031a(long j) {
        try {
            if (getGSYVideoManager() != null && j > 0) {
                getGSYVideoManager().mo4985a(j);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: aQ */
    public boolean m5013aQ() {
        return this.f34241bt;
    }

    public void setStartAfterPrepared(boolean z) {
        this.f34241bt = z;
    }

    /* renamed from: aR */
    public boolean m5012aR() {
        return this.f34243bv;
    }

    public void setReleaseWhenLossAudio(boolean z) {
        this.f34243bv = z;
    }

    public Map<String, String> getMapHeadData() {
        return this.f34220bF;
    }

    public void setMapHeadData(Map<String, String> map) {
        if (map != null) {
            this.f34220bF = map;
        }
    }
}
