package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.shuyu.gsyvideoplayer.C6705R;
import com.shuyu.gsyvideoplayer.p322c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p322c.LockClickListener;
import com.shuyu.gsyvideoplayer.p325f.CommonUtil;
import com.shuyu.gsyvideoplayer.p325f.Debuger;
import java.io.File;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public abstract class GSYVideoControlView extends GSYVideoView implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: U */
    protected int f34153U;

    /* renamed from: V */
    protected int f34154V;

    /* renamed from: aA */
    protected View f34156aA;

    /* renamed from: aB */
    protected SeekBar f34157aB;

    /* renamed from: aC */
    protected ImageView f34158aC;

    /* renamed from: aD */
    protected ImageView f34159aD;

    /* renamed from: aE */
    protected ImageView f34160aE;

    /* renamed from: aF */
    protected TextView f34161aF;

    /* renamed from: aG */
    protected TextView f34162aG;

    /* renamed from: aH */
    protected TextView f34163aH;

    /* renamed from: aI */
    protected ViewGroup f34164aI;

    /* renamed from: aJ */
    protected ViewGroup f34165aJ;

    /* renamed from: aK */
    protected RelativeLayout f34166aK;

    /* renamed from: aL */
    protected ProgressBar f34167aL;

    /* renamed from: aM */
    protected Timer f34168aM;

    /* renamed from: aN */
    protected Timer f34169aN;

    /* renamed from: aO */
    protected C6771b f34170aO;

    /* renamed from: aP */
    protected LockClickListener f34171aP;

    /* renamed from: aQ */
    protected C6769a f34172aQ;

    /* renamed from: aR */
    protected GSYVideoProgressListener f34173aR;

    /* renamed from: aa */
    protected int f34175aa;

    /* renamed from: ab */
    protected int f34176ab;

    /* renamed from: af */
    protected float f34180af;

    /* renamed from: ag */
    protected float f34181ag;

    /* renamed from: ah */
    protected float f34182ah;

    /* renamed from: au */
    protected boolean f34195au;

    /* renamed from: av */
    protected boolean f34196av;

    /* renamed from: aw */
    protected boolean f34197aw;

    /* renamed from: ay */
    protected View f34199ay;

    /* renamed from: az */
    protected View f34200az;

    /* renamed from: W */
    protected int f34155W = 80;

    /* renamed from: ac */
    protected int f34177ac = -1;

    /* renamed from: ad */
    protected int f34178ad = -1;

    /* renamed from: ae */
    protected int f34179ae = DefaultLoadControl.f17183c;

    /* renamed from: ai */
    protected float f34183ai = -1.0f;

    /* renamed from: aj */
    protected float f34184aj = 1.0f;

    /* renamed from: ak */
    protected boolean f34185ak = false;

    /* renamed from: al */
    protected boolean f34186al = false;

    /* renamed from: am */
    protected boolean f34187am = false;

    /* renamed from: an */
    protected boolean f34188an = false;

    /* renamed from: ao */
    protected boolean f34189ao = false;

    /* renamed from: ap */
    protected boolean f34190ap = false;

    /* renamed from: aq */
    protected boolean f34191aq = true;

    /* renamed from: ar */
    protected boolean f34192ar = true;

    /* renamed from: as */
    protected boolean f34193as = true;

    /* renamed from: at */
    protected boolean f34194at = true;

    /* renamed from: ax */
    protected boolean f34198ax = false;

    /* renamed from: aS */
    protected GestureDetector f34174aS = new GestureDetector(getContext().getApplicationContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GSYVideoControlView.this.mo5058W_();
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (!GSYVideoControlView.this.f34187am && !GSYVideoControlView.this.f34186al && !GSYVideoControlView.this.f34189ao) {
                GSYVideoControlView.this.mo4313r();
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    });

    /* renamed from: E */
    protected abstract void mo4366E();

    /* renamed from: F */
    protected abstract void mo4365F();

    /* renamed from: G */
    protected abstract void mo4364G();

    /* renamed from: H */
    protected abstract void mo4363H();

    /* renamed from: I */
    protected abstract void mo4362I();

    /* renamed from: a */
    protected abstract void mo4356a(float f);

    /* renamed from: a */
    protected abstract void mo4355a(float f, int i);

    /* renamed from: a */
    protected abstract void mo4354a(float f, String str, int i, String str2, int i2);

    /* renamed from: c */
    protected abstract void mo4329c();

    /* renamed from: d */
    protected abstract void mo4325d();

    /* renamed from: f */
    protected abstract void mo4322f();

    /* renamed from: g */
    protected abstract void mo4320g();

    /* renamed from: h */
    protected abstract void mo4319h();

    /* renamed from: k */
    protected abstract void mo4317k();

    /* renamed from: m */
    protected abstract void mo4315m();

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public abstract void mo4313r();

    public GSYVideoControlView(@NonNull Context context) {
        super(context);
    }

    public GSYVideoControlView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYVideoControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    public GSYVideoControlView(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public void mo4351a(Context context) {
        RelativeLayout relativeLayout;
        super.mo4351a(context);
        this.f34199ay = findViewById(C6705R.C6707id.start);
        this.f34163aH = (TextView) findViewById(C6705R.C6707id.title);
        this.f34159aD = (ImageView) findViewById(C6705R.C6707id.back);
        this.f34158aC = (ImageView) findViewById(C6705R.C6707id.fullscreen);
        this.f34157aB = (SeekBar) findViewById(C6705R.C6707id.progress);
        this.f34161aF = (TextView) findViewById(C6705R.C6707id.current);
        this.f34162aG = (TextView) findViewById(C6705R.C6707id.total);
        this.f34165aJ = (ViewGroup) findViewById(C6705R.C6707id.layout_bottom);
        this.f34164aI = (ViewGroup) findViewById(C6705R.C6707id.layout_top);
        this.f34167aL = (ProgressBar) findViewById(C6705R.C6707id.bottom_progressbar);
        this.f34166aK = (RelativeLayout) findViewById(C6705R.C6707id.thumb);
        this.f34160aE = (ImageView) findViewById(C6705R.C6707id.lock_screen);
        this.f34156aA = findViewById(C6705R.C6707id.loading);
        if (!isInEditMode()) {
            View view = this.f34199ay;
            if (view != null) {
                view.setOnClickListener(this);
            }
            ImageView imageView = this.f34158aC;
            if (imageView != null) {
                imageView.setOnClickListener(this);
                this.f34158aC.setOnTouchListener(this);
            }
            SeekBar seekBar = this.f34157aB;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            ViewGroup viewGroup = this.f34165aJ;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            if (this.f34146N != null) {
                this.f34146N.setOnClickListener(this);
                this.f34146N.setOnTouchListener(this);
            }
            SeekBar seekBar2 = this.f34157aB;
            if (seekBar2 != null) {
                seekBar2.setOnTouchListener(this);
            }
            RelativeLayout relativeLayout2 = this.f34166aK;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
                this.f34166aK.setOnClickListener(this);
            }
            if (!(this.f34200az == null || this.f34234bm || (relativeLayout = this.f34166aK) == null)) {
                relativeLayout.removeAllViews();
                m5055a(this.f34200az);
            }
            ImageView imageView2 = this.f34159aD;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.f34160aE;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
                this.f34160aE.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (GSYVideoControlView.this.f34223bb != 6 && GSYVideoControlView.this.f34223bb != 7) {
                            GSYVideoControlView.this.mo5060O();
                            if (GSYVideoControlView.this.f34171aP != null) {
                                GSYVideoControlView.this.f34171aP.mo5610a(view2, GSYVideoControlView.this.f34196av);
                            }
                        }
                    }
                });
            }
            this.f34176ab = CommonUtil.m5515a(getActivityContext(), 50.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Debuger.m5499a(hashCode() + "------------------------------ dismiss onDetachedFromWindow");
        m5051aj();
        m5047an();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: t */
    public void mo4997t() {
        super.mo4997t();
        if (this.f34196av) {
            mo5060O();
            this.f34160aE.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4353a(int i, int i2) {
        super.mo4353a(i, i2);
        if (this.f34196av) {
            mo5060O();
            this.f34160aE.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        TextView textView;
        this.f34223bb = i;
        if ((i == 0 && m5021aH()) || i == 6 || i == 7) {
            this.f34242bu = false;
        }
        switch (this.f34223bb) {
            case 0:
                if (m5021aH()) {
                    Debuger.m5499a(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                    m5051aj();
                    getGSYVideoManager().mo4970j();
                    mo5010ah();
                    this.f34227bf = 0;
                    this.f34231bj = 0L;
                }
                if (this.f34244bw != null) {
                    this.f34244bw.abandonAudioFocus(this.f34222bH);
                }
                m5018aL();
                break;
            case 1:
                m5050ak();
                break;
            case 2:
                if (m5021aH()) {
                    Debuger.m5499a(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
                    m5052ai();
                    break;
                }
                break;
            case 5:
                Debuger.m5499a(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                m5052ai();
                break;
            case 6:
                Debuger.m5499a(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                m5051aj();
                SeekBar seekBar = this.f34157aB;
                if (seekBar != null) {
                    seekBar.setProgress(100);
                }
                TextView textView2 = this.f34161aF;
                if (!(textView2 == null || (textView = this.f34162aG) == null)) {
                    textView2.setText(textView.getText());
                }
                ProgressBar progressBar = this.f34167aL;
                if (progressBar != null) {
                    progressBar.setProgress(100);
                    break;
                }
                break;
            case 7:
                if (m5021aH()) {
                    getGSYVideoManager().mo4970j();
                    break;
                }
                break;
        }
        mo4328c(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        this.f34166aK.setOnTouchListener(onTouchListener);
    }

    public void onClick(View view) {
        int id = view.getId();
        if (this.f34191aq && this.f34234bm) {
            CommonUtil.m5506d(this.f34246by);
        }
        if (id == C6705R.C6707id.start) {
            mo4314q();
        } else if (id == C6705R.C6707id.surface_container && this.f34223bb == 7) {
            if (this.f34219bE != null) {
                Debuger.m5499a("onClickStartError");
                this.f34219bE.mo5606d(this.f34247bz, this.f34216bB, this);
            }
            mo5034C();
        } else if (id == C6705R.C6707id.thumb) {
            if (this.f34195au) {
                if (TextUtils.isEmpty(this.f34215bA)) {
                    Debuger.m5492c("********" + getResources().getString(C6705R.string.no_url));
                } else if (this.f34223bb == 0) {
                    if (m5046ao()) {
                        mo4366E();
                    } else {
                        mo4357U_();
                    }
                } else if (this.f34223bb == 6) {
                    mo4313r();
                }
            }
        } else if (id == C6705R.C6707id.surface_container) {
            if (this.f34219bE != null && m5021aH()) {
                if (this.f34234bm) {
                    Debuger.m5499a("onClickBlankFullscreen");
                    this.f34219bE.mo5588v(this.f34247bz, this.f34216bB, this);
                } else {
                    Debuger.m5499a("onClickBlank");
                    this.f34219bE.mo5589u(this.f34247bz, this.f34216bB, this);
                }
            }
            m5048am();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e0 A[LOOP:1: B:50:0x00de->B:51:0x00e0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r7 = r7.getId()
            float r0 = r8.getX()
            float r1 = r8.getY()
            boolean r2 = r6.f34234bm
            r3 = 1
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f34196av
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f34197aw
            if (r2 == 0) goto L_0x0020
            r6.mo4313r()
            r6.m5048am()
            return r3
        L_0x0020:
            int r2 = com.shuyu.gsyvideoplayer.C6705R.C6707id.fullscreen
            r4 = 0
            if (r7 != r2) goto L_0x0026
            return r4
        L_0x0026:
            int r2 = com.shuyu.gsyvideoplayer.C6705R.C6707id.surface_container
            if (r7 != r2) goto L_0x0097
            int r7 = r8.getAction()
            switch(r7) {
                case 0: goto L_0x008e;
                case 1: goto L_0x0064;
                case 2: goto L_0x0032;
                default: goto L_0x0031;
            }
        L_0x0031:
            goto L_0x0091
        L_0x0032:
            float r7 = r6.f34180af
            float r0 = r0 - r7
            float r7 = r6.f34181ag
            float r7 = r1 - r7
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r7)
            boolean r5 = r6.f34234bm
            if (r5 == 0) goto L_0x0049
            boolean r5 = r6.f34194at
            if (r5 != 0) goto L_0x0051
        L_0x0049:
            boolean r5 = r6.f34193as
            if (r5 == 0) goto L_0x0060
            boolean r5 = r6.f34234bm
            if (r5 != 0) goto L_0x0060
        L_0x0051:
            boolean r5 = r6.f34187am
            if (r5 != 0) goto L_0x0060
            boolean r5 = r6.f34186al
            if (r5 != 0) goto L_0x0060
            boolean r5 = r6.f34189ao
            if (r5 != 0) goto L_0x0060
            r6.mo5057a(r2, r3)
        L_0x0060:
            r6.mo5056a(r0, r7, r1)
            goto L_0x0091
        L_0x0064:
            r6.m5048am()
            r6.mo5059V_()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r0 = r6.hashCode()
            r7.append(r0)
            java.lang.String r0 = "------------------------------ surface_container ACTION_UP"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p325f.Debuger.m5499a(r7)
            r6.m5052ai()
            boolean r7 = r6.f34191aq
            if (r7 == 0) goto L_0x0091
            boolean r7 = r6.f34188an
            if (r7 == 0) goto L_0x0091
            return r3
        L_0x008e:
            r6.m5037b(r0, r1)
        L_0x0091:
            android.view.GestureDetector r7 = r6.f34174aS
            r7.onTouchEvent(r8)
            goto L_0x00e8
        L_0x0097:
            int r0 = com.shuyu.gsyvideoplayer.C6705R.C6707id.progress
            if (r7 != r0) goto L_0x00e8
            int r7 = r8.getAction()
            switch(r7) {
                case 0: goto L_0x00d4;
                case 1: goto L_0x00a3;
                case 2: goto L_0x00d7;
                default: goto L_0x00a2;
            }
        L_0x00a2:
            goto L_0x00e8
        L_0x00a3:
            r6.m5048am()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r8 = r6.hashCode()
            r7.append(r8)
            java.lang.String r8 = "------------------------------ progress ACTION_UP"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p325f.Debuger.m5499a(r7)
            r6.m5052ai()
            android.view.ViewParent r7 = r6.getParent()
        L_0x00c5:
            if (r7 == 0) goto L_0x00cf
            r7.requestDisallowInterceptTouchEvent(r4)
            android.view.ViewParent r7 = r7.getParent()
            goto L_0x00c5
        L_0x00cf:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.f34183ai = r7
            goto L_0x00e8
        L_0x00d4:
            r6.m5047an()
        L_0x00d7:
            r6.m5051aj()
            android.view.ViewParent r7 = r6.getParent()
        L_0x00de:
            if (r7 == 0) goto L_0x00e8
            r7.requestDisallowInterceptTouchEvent(r3)
            android.view.ViewParent r7 = r7.getParent()
            goto L_0x00de
        L_0x00e8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public boolean mo5029a(String str, boolean z, String str2) {
        return mo5030a(str, z, (File) null, str2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public boolean mo5030a(String str, boolean z, File file, String str2) {
        TextView textView;
        if (!super.mo5030a(str, z, file, str2)) {
            return false;
        }
        if (!(str2 == null || (textView = this.f34163aH) == null)) {
            textView.setText(str2);
        }
        if (this.f34234bm) {
            ImageView imageView = this.f34158aC;
            if (imageView == null) {
                return true;
            }
            imageView.setImageResource(getShrinkImageRes());
            return true;
        }
        ImageView imageView2 = this.f34158aC;
        if (imageView2 == null) {
            return true;
        }
        imageView2.setImageResource(getEnlargeImageRes());
        return true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.f34219bE != null && m5021aH()) {
            if (m5016aN()) {
                Debuger.m5499a("onClickSeekbarFullscreen");
                this.f34219bE.mo5596n(this.f34247bz, this.f34216bB, this);
            } else {
                Debuger.m5499a("onClickSeekbar");
                this.f34219bE.mo5597m(this.f34247bz, this.f34216bB, this);
            }
        }
        if (getGSYVideoManager() != null && this.f34236bo) {
            try {
                getGSYVideoManager().mo4985a((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                Debuger.m5495b(e.toString());
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo4998s() {
        super.mo4998s();
        if (this.f34223bb == 1) {
            m5052ai();
            Debuger.m5499a(hashCode() + "------------------------------ surface_container onPrepared");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p322c.GSYMediaPlayerListener
    /* renamed from: b */
    public void mo5036b(int i) {
        if (this.f34223bb != 0 && this.f34223bb != 1) {
            if (i != 0) {
                setTextAndProgress(i);
                this.f34227bf = i;
                Debuger.m5499a("Net speed: " + getNetSpeedText() + " percent " + i);
            }
            if (this.f34157aB != null && this.f34235bn && this.f34236bo && i == 0 && this.f34157aB.getProgress() >= this.f34157aB.getMax() - 1) {
                m5049al();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: C */
    public void mo5034C() {
        if (this.f34198ax) {
            super.m5003b(this.f34247bz, this.f34233bl, this.f34218bD, this.f34220bF, this.f34216bB);
        }
        super.mo5034C();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m5037b(float f, float f2) {
        this.f34185ak = true;
        this.f34180af = f;
        this.f34181ag = f2;
        this.f34182ah = 0.0f;
        this.f34186al = false;
        this.f34187am = false;
        this.f34188an = false;
        this.f34189ao = false;
        this.f34190ap = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5056a(float f, float f2, float f3) {
        int streamMaxVolume;
        int i = CommonUtil.m5511b((Activity) getActivityContext()) ? this.f34226be : this.f34225bd;
        int i2 = CommonUtil.m5511b((Activity) getActivityContext()) ? this.f34225bd : this.f34226be;
        boolean z = this.f34187am;
        if (z) {
            int duration = getDuration();
            this.f34175aa = (int) (this.f34153U + (((duration * f) / i) / this.f34184aj));
            if (this.f34175aa > duration) {
                this.f34175aa = duration;
            }
            mo4354a(f, CommonUtil.m5519a(this.f34175aa), this.f34175aa, CommonUtil.m5519a(duration), duration);
        } else if (this.f34186al) {
            float f4 = -f2;
            float f5 = i2;
            this.f34244bw.setStreamVolume(3, this.f34154V + ((int) (((this.f34244bw.getStreamMaxVolume(3) * f4) * 3.0f) / f5)), 0);
            mo4355a(-f4, (int) (((this.f34154V * 100) / streamMaxVolume) + (((3.0f * f4) * 100.0f) / f5)));
        } else if (!z && this.f34189ao && Math.abs(f2) > this.f34155W) {
            m5038b((-f2) / i2);
            this.f34181ag = f3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5057a(float f, float f2) {
        int i = CommonUtil.m5511b((Activity) getActivityContext()) ? this.f34226be : this.f34225bd;
        int i2 = this.f34155W;
        if (f > i2 || f2 > i2) {
            m5051aj();
            if (f < this.f34155W) {
                boolean z = Math.abs(((float) CommonUtil.m5503g(getContext())) - this.f34181ag) > ((float) this.f34176ab);
                if (this.f34190ap) {
                    this.f34189ao = this.f34180af < ((float) i) * 0.5f && z;
                    this.f34190ap = false;
                }
                if (!this.f34189ao) {
                    this.f34186al = z;
                    this.f34154V = this.f34244bw.getStreamVolume(3);
                }
                this.f34188an = !z;
            } else if (Math.abs(CommonUtil.m5504f(getContext()) - this.f34180af) > this.f34176ab) {
                this.f34187am = true;
                this.f34153U = getCurrentPositionWhenPlaying();
            } else {
                this.f34188an = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: V_ */
    public void mo5059V_() {
        if (this.f34187am) {
            int duration = getDuration();
            int i = this.f34175aa * 100;
            if (duration == 0) {
                duration = 1;
            }
            int i2 = i / duration;
            ProgressBar progressBar = this.f34167aL;
            if (progressBar != null) {
                progressBar.setProgress(i2);
            }
        }
        this.f34185ak = false;
        mo4365F();
        mo4364G();
        mo4363H();
        if (this.f34187am && getGSYVideoManager() != null && (this.f34223bb == 2 || this.f34223bb == 5)) {
            try {
                getGSYVideoManager().mo4985a(this.f34175aa);
            } catch (Exception e) {
                e.printStackTrace();
            }
            int duration2 = getDuration();
            int i3 = this.f34175aa * 100;
            if (duration2 == 0) {
                duration2 = 1;
            }
            int i4 = i3 / duration2;
            SeekBar seekBar = this.f34157aB;
            if (seekBar != null) {
                seekBar.setProgress(i4);
            }
            if (this.f34219bE != null && m5021aH()) {
                Debuger.m5499a("onTouchScreenSeekPosition");
                this.f34219bE.mo5592r(this.f34247bz, this.f34216bB, this);
            }
        } else if (this.f34189ao) {
            if (this.f34219bE != null && m5021aH()) {
                Debuger.m5499a("onTouchScreenSeekLight");
                this.f34219bE.mo5591s(this.f34247bz, this.f34216bB, this);
            }
        } else if (this.f34186al && this.f34219bE != null && m5021aH()) {
            Debuger.m5499a("onTouchScreenSeekVolume");
            this.f34219bE.mo5593q(this.f34247bz, this.f34216bB, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: W_ */
    public void mo5058W_() {
        if (this.f34236bo) {
            mo4314q();
        }
    }

    /* renamed from: c */
    protected void mo4328c(int i) {
        switch (i) {
            case 0:
                mo4319h();
                m5047an();
                return;
            case 1:
                mo4325d();
                m5048am();
                return;
            case 2:
                mo4317k();
                m5048am();
                return;
            case 3:
                mo4315m();
                return;
            case 4:
            default:
                return;
            case 5:
                mo4322f();
                m5047an();
                return;
            case 6:
                mo4362I();
                m5047an();
                return;
            case 7:
                mo4329c();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public void mo4314q() {
        if (TextUtils.isEmpty(this.f34215bA)) {
            Debuger.m5492c("********" + getResources().getString(C6705R.string.no_url));
        } else if (this.f34223bb == 0 || this.f34223bb == 7) {
            if (m5046ao()) {
                mo4366E();
            } else {
                mo4332ax();
            }
        } else if (this.f34223bb == 2) {
            try {
                mo4312y();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.f34219bE != null && m5021aH()) {
                if (this.f34234bm) {
                    Debuger.m5499a("onClickStopFullscreen");
                    this.f34219bE.mo5600j(this.f34247bz, this.f34216bB, this);
                    return;
                }
                Debuger.m5499a("onClickStop");
                this.f34219bE.mo5601i(this.f34247bz, this.f34216bB, this);
            }
        } else if (this.f34223bb == 5) {
            if (this.f34219bE != null && m5021aH()) {
                if (this.f34234bm) {
                    Debuger.m5499a("onClickResumeFullscreen");
                    this.f34219bE.mo5598l(this.f34247bz, this.f34216bB, this);
                } else {
                    Debuger.m5499a("onClickResume");
                    this.f34219bE.mo5599k(this.f34247bz, this.f34216bB, this);
                }
            }
            try {
                getGSYVideoManager().mo4960t();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (this.f34223bb == 6) {
            mo4332ax();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: O */
    public void mo5060O() {
        if (this.f34196av) {
            this.f34160aE.setImageResource(C6705R.C6706drawable.unlock);
            this.f34196av = false;
            return;
        }
        this.f34160aE.setImageResource(C6705R.C6706drawable.lock);
        this.f34196av = true;
        mo4320g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ai */
    public void m5052ai() {
        m5051aj();
        this.f34168aM = new Timer();
        this.f34170aO = new C6771b();
        this.f34168aM.schedule(this.f34170aO, 0L, 300L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aj */
    public void m5051aj() {
        Timer timer = this.f34168aM;
        if (timer != null) {
            timer.cancel();
            this.f34168aM = null;
        }
        C6771b bVar = this.f34170aO;
        if (bVar != null) {
            bVar.cancel();
            this.f34170aO = null;
        }
    }

    protected void setTextAndProgress(int i) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int duration = getDuration();
        mo4352a((currentPositionWhenPlaying * 100) / (duration == 0 ? 1 : duration), i, currentPositionWhenPlaying, duration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4352a(int i, int i2, int i3, int i4) {
        if (this.f34173aR != null && this.f34223bb == 2) {
            this.f34173aR.mo5611a(i, i2, i3, i4);
        }
        SeekBar seekBar = this.f34157aB;
        if (seekBar != null && this.f34162aG != null && this.f34161aF != null) {
            if (!this.f34185ak && i != 0) {
                seekBar.setProgress(i);
            }
            if (getGSYVideoManager().mo4962r() > 0) {
                i2 = getGSYVideoManager().mo4962r();
            }
            if (i2 > 94) {
                i2 = 100;
            }
            setSecondaryProgress(i2);
            this.f34162aG.setText(CommonUtil.m5519a(i4));
            if (i3 > 0) {
                this.f34161aF.setText(CommonUtil.m5519a(i3));
            }
            ProgressBar progressBar = this.f34167aL;
            if (progressBar != null) {
                if (i != 0) {
                    progressBar.setProgress(i);
                }
                setSecondaryProgress(i2);
            }
        }
    }

    protected void setSecondaryProgress(int i) {
        if (!(this.f34157aB == null || i == 0 || getGSYVideoManager().mo4964p())) {
            this.f34157aB.setSecondaryProgress(i);
        }
        if (this.f34167aL != null && i != 0 && !getGSYVideoManager().mo4964p()) {
            this.f34167aL.setSecondaryProgress(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ak */
    public void m5050ak() {
        SeekBar seekBar = this.f34157aB;
        if (seekBar != null && this.f34162aG != null && this.f34161aF != null) {
            seekBar.setProgress(0);
            this.f34157aB.setSecondaryProgress(0);
            this.f34161aF.setText(CommonUtil.m5519a(0));
            this.f34162aG.setText(CommonUtil.m5519a(0));
            ProgressBar progressBar = this.f34167aL;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.f34167aL.setSecondaryProgress(0);
            }
        }
    }

    /* renamed from: al */
    protected void m5049al() {
        SeekBar seekBar = this.f34157aB;
        if (seekBar != null && this.f34162aG != null && this.f34161aF != null) {
            seekBar.setProgress(0);
            this.f34157aB.setSecondaryProgress(0);
            this.f34161aF.setText(CommonUtil.m5519a(0));
            ProgressBar progressBar = this.f34167aL;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: am */
    public void m5048am() {
        m5047an();
        this.f34169aN = new Timer();
        this.f34172aQ = new C6769a();
        this.f34169aN.schedule(this.f34172aQ, this.f34179ae);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: an */
    public void m5047an() {
        Timer timer = this.f34169aN;
        if (timer != null) {
            timer.cancel();
            this.f34169aN = null;
        }
        C6769a aVar = this.f34172aQ;
        if (aVar != null) {
            aVar.cancel();
            this.f34172aQ = null;
        }
    }

    /* renamed from: a */
    protected void m5055a(View view) {
        RelativeLayout relativeLayout = this.f34166aK;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.f34166aK.addView(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5054a(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    /* renamed from: b */
    protected void m5038b(float f) {
        this.f34183ai = ((Activity) this.f34246by).getWindow().getAttributes().screenBrightness;
        float f2 = this.f34183ai;
        if (f2 <= 0.0f) {
            this.f34183ai = 0.5f;
        } else if (f2 < 0.01f) {
            this.f34183ai = 0.01f;
        }
        WindowManager.LayoutParams attributes = ((Activity) this.f34246by).getWindow().getAttributes();
        attributes.screenBrightness = this.f34183ai + f;
        if (attributes.screenBrightness > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (attributes.screenBrightness < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        mo4356a(attributes.screenBrightness);
        ((Activity) this.f34246by).getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ao */
    public boolean m5046ao() {
        return !this.f34247bz.startsWith("file") && !this.f34247bz.startsWith("android.resource") && !CommonUtil.m5516a(getContext()) && this.f34192ar && !getGSYVideoManager().mo4978b(this.f34246by.getApplicationContext(), this.f34218bD, this.f34247bz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView$b */
    /* loaded from: classes2.dex */
    public class C6771b extends TimerTask {
        private C6771b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GSYVideoControlView.this.f34223bb == 2 || GSYVideoControlView.this.f34223bb == 5) {
                GSYVideoControlView.this.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoControlView.this.setTextAndProgress(0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView$a */
    /* loaded from: classes2.dex */
    public class C6769a extends TimerTask {
        private C6769a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GSYVideoControlView.this.f34223bb != 0 && GSYVideoControlView.this.f34223bb != 7 && GSYVideoControlView.this.f34223bb != 6 && GSYVideoControlView.this.getActivityContext() != null) {
                ((Activity) GSYVideoControlView.this.getActivityContext()).runOnUiThread(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoControlView.this.mo4320g();
                        GSYVideoControlView.this.mo5054a(GSYVideoControlView.this.f34160aE, 8);
                        if (GSYVideoControlView.this.f34191aq && GSYVideoControlView.this.f34234bm && GSYVideoControlView.this.f34188an) {
                            CommonUtil.m5506d(GSYVideoControlView.this.f34246by);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public boolean m5053a(String str, boolean z, File file, Map<String, String> map, String str2) {
        this.f34247bz = str;
        this.f34233bl = z;
        this.f34218bD = file;
        this.f34198ax = true;
        this.f34216bB = str2;
        this.f34220bF = map;
        if (m5021aH() && System.currentTimeMillis() - this.f34231bj < AdaptiveTrackSelection.f19676f) {
            return false;
        }
        this.f34215bA = "waiting";
        this.f34223bb = 0;
        return true;
    }

    /* renamed from: ap */
    public void m5045ap() {
        setStateAndUi(0);
    }

    public RelativeLayout getThumbImageViewLayout() {
        return this.f34166aK;
    }

    public void setThumbImageView(View view) {
        if (this.f34166aK != null) {
            this.f34200az = view;
            m5055a(view);
        }
    }

    /* renamed from: aq */
    public void m5044aq() {
        RelativeLayout relativeLayout = this.f34166aK;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public View getThumbImageView() {
        return this.f34200az;
    }

    public TextView getTitleTextView() {
        return this.f34163aH;
    }

    public View getStartButton() {
        return this.f34199ay;
    }

    public ImageView getFullscreenButton() {
        return this.f34158aC;
    }

    public ImageView getBackButton() {
        return this.f34159aD;
    }

    public int getEnlargeImageRes() {
        int i = this.f34178ad;
        return i == -1 ? C6705R.C6706drawable.video_enlarge : i;
    }

    public void setEnlargeImageRes(int i) {
        this.f34178ad = i;
    }

    public int getShrinkImageRes() {
        int i = this.f34177ac;
        return i == -1 ? C6705R.C6706drawable.video_shrink : i;
    }

    public void setShrinkImageRes(int i) {
        this.f34177ac = i;
    }

    public void setIsTouchWigetFull(boolean z) {
        this.f34194at = z;
    }

    public void setThumbPlay(boolean z) {
        this.f34195au = z;
    }

    /* renamed from: ar */
    public boolean m5043ar() {
        return this.f34191aq;
    }

    public void setHideKey(boolean z) {
        this.f34191aq = z;
    }

    /* renamed from: as */
    public boolean m5042as() {
        return this.f34192ar;
    }

    /* renamed from: at */
    public boolean m5041at() {
        return this.f34193as;
    }

    public void setIsTouchWiget(boolean z) {
        this.f34193as = z;
    }

    /* renamed from: au */
    public boolean m5040au() {
        return this.f34194at;
    }

    public void setNeedShowWifiTip(boolean z) {
        this.f34192ar = z;
    }

    public void setSeekRatio(float f) {
        if (f >= 0.0f) {
            this.f34184aj = f;
        }
    }

    public float getSeekRatio() {
        return this.f34184aj;
    }

    /* renamed from: av */
    public boolean m5039av() {
        return this.f34197aw;
    }

    public void setNeedLockFull(boolean z) {
        this.f34197aw = z;
    }

    public void setLockClickListener(LockClickListener gVar) {
        this.f34171aP = gVar;
    }

    public void setDismissControlTime(int i) {
        this.f34179ae = i;
    }

    public int getDismissControlTime() {
        return this.f34179ae;
    }

    public void setGSYVideoProgressListener(GSYVideoProgressListener dVar) {
        this.f34173aR = dVar;
    }
}
