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
import com.shuyu.gsyvideoplayer.C5633R;
import com.shuyu.gsyvideoplayer.p293c.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.p293c.LockClickListener;
import com.shuyu.gsyvideoplayer.p296f.CommonUtil;
import com.shuyu.gsyvideoplayer.p296f.Debuger;
import java.io.File;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public abstract class GSYVideoControlView extends GSYVideoView implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {

    /* renamed from: U */
    protected int f30520U;

    /* renamed from: V */
    protected int f30521V;

    /* renamed from: aA */
    protected View f30523aA;

    /* renamed from: aB */
    protected SeekBar f30524aB;

    /* renamed from: aC */
    protected ImageView f30525aC;

    /* renamed from: aD */
    protected ImageView f30526aD;

    /* renamed from: aE */
    protected ImageView f30527aE;

    /* renamed from: aF */
    protected TextView f30528aF;

    /* renamed from: aG */
    protected TextView f30529aG;

    /* renamed from: aH */
    protected TextView f30530aH;

    /* renamed from: aI */
    protected ViewGroup f30531aI;

    /* renamed from: aJ */
    protected ViewGroup f30532aJ;

    /* renamed from: aK */
    protected RelativeLayout f30533aK;

    /* renamed from: aL */
    protected ProgressBar f30534aL;

    /* renamed from: aM */
    protected Timer f30535aM;

    /* renamed from: aN */
    protected Timer f30536aN;

    /* renamed from: aO */
    protected C5699b f30537aO;

    /* renamed from: aP */
    protected LockClickListener f30538aP;

    /* renamed from: aQ */
    protected C5697a f30539aQ;

    /* renamed from: aR */
    protected GSYVideoProgressListener f30540aR;

    /* renamed from: aa */
    protected int f30542aa;

    /* renamed from: ab */
    protected int f30543ab;

    /* renamed from: af */
    protected float f30547af;

    /* renamed from: ag */
    protected float f30548ag;

    /* renamed from: ah */
    protected float f30549ah;

    /* renamed from: au */
    protected boolean f30562au;

    /* renamed from: av */
    protected boolean f30563av;

    /* renamed from: aw */
    protected boolean f30564aw;

    /* renamed from: ay */
    protected View f30566ay;

    /* renamed from: az */
    protected View f30567az;

    /* renamed from: W */
    protected int f30522W = 80;

    /* renamed from: ac */
    protected int f30544ac = -1;

    /* renamed from: ad */
    protected int f30545ad = -1;

    /* renamed from: ae */
    protected int f30546ae = DefaultLoadControl.f15157c;

    /* renamed from: ai */
    protected float f30550ai = -1.0f;

    /* renamed from: aj */
    protected float f30551aj = 1.0f;

    /* renamed from: ak */
    protected boolean f30552ak = false;

    /* renamed from: al */
    protected boolean f30553al = false;

    /* renamed from: am */
    protected boolean f30554am = false;

    /* renamed from: an */
    protected boolean f30555an = false;

    /* renamed from: ao */
    protected boolean f30556ao = false;

    /* renamed from: ap */
    protected boolean f30557ap = false;

    /* renamed from: aq */
    protected boolean f30558aq = true;

    /* renamed from: ar */
    protected boolean f30559ar = true;

    /* renamed from: as */
    protected boolean f30560as = true;

    /* renamed from: at */
    protected boolean f30561at = true;

    /* renamed from: ax */
    protected boolean f30565ax = false;

    /* renamed from: aS */
    protected GestureDetector f30541aS = new GestureDetector(getContext().getApplicationContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GSYVideoControlView.this.mo4448T_();
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (!GSYVideoControlView.this.f30554am && !GSYVideoControlView.this.f30553al && !GSYVideoControlView.this.f30556ao) {
                GSYVideoControlView.this.mo4387q();
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    });

    /* renamed from: B */
    protected abstract void mo4440B();

    /* renamed from: C */
    protected abstract void mo4439C();

    /* renamed from: D */
    protected abstract void mo4438D();

    /* renamed from: E */
    protected abstract void mo4437E();

    /* renamed from: F */
    protected abstract void mo4436F();

    /* renamed from: G */
    protected abstract void mo4435G();

    /* renamed from: a */
    protected abstract void mo4429a(float f);

    /* renamed from: a */
    protected abstract void mo4428a(float f, int i);

    /* renamed from: a */
    protected abstract void mo4427a(float f, String str, int i, String str2, int i2);

    /* renamed from: d */
    protected abstract void mo4398d();

    /* renamed from: f */
    protected abstract void mo4395f();

    /* renamed from: g */
    protected abstract void mo4393g();

    /* renamed from: k */
    protected abstract void mo4392k();

    /* renamed from: m */
    protected abstract void mo4390m();

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    /* renamed from: p */
    protected abstract void mo4388p();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public abstract void mo4387q();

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
    public void mo4424a(Context context) {
        RelativeLayout relativeLayout;
        super.mo4424a(context);
        this.f30566ay = findViewById(C5633R.C5635id.start);
        this.f30530aH = (TextView) findViewById(C5633R.C5635id.title);
        this.f30526aD = (ImageView) findViewById(C5633R.C5635id.back);
        this.f30525aC = (ImageView) findViewById(C5633R.C5635id.fullscreen);
        this.f30524aB = (SeekBar) findViewById(C5633R.C5635id.progress);
        this.f30528aF = (TextView) findViewById(C5633R.C5635id.current);
        this.f30529aG = (TextView) findViewById(C5633R.C5635id.total);
        this.f30532aJ = (ViewGroup) findViewById(C5633R.C5635id.layout_bottom);
        this.f30531aI = (ViewGroup) findViewById(C5633R.C5635id.layout_top);
        this.f30534aL = (ProgressBar) findViewById(C5633R.C5635id.bottom_progressbar);
        this.f30533aK = (RelativeLayout) findViewById(C5633R.C5635id.thumb);
        this.f30527aE = (ImageView) findViewById(C5633R.C5635id.lock_screen);
        this.f30523aA = findViewById(C5633R.C5635id.loading);
        if (!isInEditMode()) {
            View view = this.f30566ay;
            if (view != null) {
                view.setOnClickListener(this);
            }
            ImageView imageView = this.f30525aC;
            if (imageView != null) {
                imageView.setOnClickListener(this);
                this.f30525aC.setOnTouchListener(this);
            }
            SeekBar seekBar = this.f30524aB;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            ViewGroup viewGroup = this.f30532aJ;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            if (this.f30513N != null) {
                this.f30513N.setOnClickListener(this);
                this.f30513N.setOnTouchListener(this);
            }
            SeekBar seekBar2 = this.f30524aB;
            if (seekBar2 != null) {
                seekBar2.setOnTouchListener(this);
            }
            RelativeLayout relativeLayout2 = this.f30533aK;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
                this.f30533aK.setOnClickListener(this);
            }
            if (!(this.f30567az == null || this.f30601bm || (relativeLayout = this.f30533aK) == null)) {
                relativeLayout.removeAllViews();
                m5136a(this.f30567az);
            }
            ImageView imageView2 = this.f30526aD;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.f30527aE;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
                this.f30527aE.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (GSYVideoControlView.this.f30590bb != 6 && GSYVideoControlView.this.f30590bb != 7) {
                            GSYVideoControlView.this.mo5141N();
                            if (GSYVideoControlView.this.f30538aP != null) {
                                GSYVideoControlView.this.f30538aP.mo5689a(view2, GSYVideoControlView.this.f30563av);
                            }
                        }
                    }
                });
            }
            this.f30543ab = CommonUtil.m5594a(getActivityContext(), 50.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Debuger.m5578a(hashCode() + "------------------------------ dismiss onDetachedFromWindow");
        m5133aj();
        m5129an();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: s */
    public void mo5081s() {
        super.mo5081s();
        if (this.f30563av) {
            mo5141N();
            this.f30527aE.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo4426a(int i, int i2) {
        super.mo4426a(i, i2);
        if (this.f30563av) {
            mo5141N();
            this.f30527aE.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        TextView textView;
        this.f30590bb = i;
        if ((i == 0 && m5106aH()) || i == 6 || i == 7) {
            this.f30609bu = false;
        }
        switch (this.f30590bb) {
            case 0:
                if (m5106aH()) {
                    Debuger.m5578a(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                    m5133aj();
                    getGSYVideoManager().mo5054j();
                    mo5095ag();
                    this.f30594bf = 0;
                    this.f30598bj = 0L;
                }
                if (this.f30611bw != null) {
                    this.f30611bw.abandonAudioFocus(this.f30589bH);
                }
                m5103aL();
                break;
            case 1:
                m5132ak();
                break;
            case 2:
                if (m5106aH()) {
                    Debuger.m5578a(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
                    m5134ai();
                    break;
                }
                break;
            case 5:
                Debuger.m5578a(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                m5134ai();
                break;
            case 6:
                Debuger.m5578a(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                m5133aj();
                SeekBar seekBar = this.f30524aB;
                if (seekBar != null) {
                    seekBar.setProgress(100);
                }
                TextView textView2 = this.f30528aF;
                if (!(textView2 == null || (textView = this.f30529aG) == null)) {
                    textView2.setText(textView.getText());
                }
                ProgressBar progressBar = this.f30534aL;
                if (progressBar != null) {
                    progressBar.setProgress(100);
                    break;
                }
                break;
            case 7:
                if (m5106aH()) {
                    getGSYVideoManager().mo5054j();
                    break;
                }
                break;
        }
        mo4402b(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        this.f30533aK.setOnTouchListener(onTouchListener);
    }

    public void onClick(View view) {
        int id = view.getId();
        if (this.f30558aq && this.f30601bm) {
            CommonUtil.m5585d(this.f30613by);
        }
        if (id == C5633R.C5635id.start) {
            mo4405ah();
        } else if (id == C5633R.C5635id.surface_container && this.f30590bb == 7) {
            if (this.f30586bE != null) {
                Debuger.m5578a("onClickStartError");
                this.f30586bE.mo5685d(this.f30614bz, this.f30583bB, this);
            }
            mo5083o();
        } else if (id == C5633R.C5635id.thumb) {
            if (this.f30562au) {
                if (TextUtils.isEmpty(this.f30582bA)) {
                    Debuger.m5571c("********" + getResources().getString(C5633R.string.no_url));
                } else if (this.f30590bb == 0) {
                    if (m5128ao()) {
                        mo4440B();
                    } else {
                        mo4441A();
                    }
                } else if (this.f30590bb == 6) {
                    mo4387q();
                }
            }
        } else if (id == C5633R.C5635id.surface_container) {
            if (this.f30586bE != null && m5106aH()) {
                if (this.f30601bm) {
                    Debuger.m5578a("onClickBlankFullscreen");
                    this.f30586bE.mo5667v(this.f30614bz, this.f30583bB, this);
                } else {
                    Debuger.m5578a("onClickBlank");
                    this.f30586bE.mo5668u(this.f30614bz, this.f30583bB, this);
                }
            }
            m5130am();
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
            boolean r2 = r6.f30601bm
            r3 = 1
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f30563av
            if (r2 == 0) goto L_0x0020
            boolean r2 = r6.f30564aw
            if (r2 == 0) goto L_0x0020
            r6.mo4387q()
            r6.m5130am()
            return r3
        L_0x0020:
            int r2 = com.shuyu.gsyvideoplayer.C5633R.C5635id.fullscreen
            r4 = 0
            if (r7 != r2) goto L_0x0026
            return r4
        L_0x0026:
            int r2 = com.shuyu.gsyvideoplayer.C5633R.C5635id.surface_container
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
            float r7 = r6.f30547af
            float r0 = r0 - r7
            float r7 = r6.f30548ag
            float r7 = r1 - r7
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r7)
            boolean r5 = r6.f30601bm
            if (r5 == 0) goto L_0x0049
            boolean r5 = r6.f30561at
            if (r5 != 0) goto L_0x0051
        L_0x0049:
            boolean r5 = r6.f30560as
            if (r5 == 0) goto L_0x0060
            boolean r5 = r6.f30601bm
            if (r5 != 0) goto L_0x0060
        L_0x0051:
            boolean r5 = r6.f30554am
            if (r5 != 0) goto L_0x0060
            boolean r5 = r6.f30553al
            if (r5 != 0) goto L_0x0060
            boolean r5 = r6.f30556ao
            if (r5 != 0) goto L_0x0060
            r6.mo5139a(r2, r3)
        L_0x0060:
            r6.mo5138a(r0, r7, r1)
            goto L_0x0091
        L_0x0064:
            r6.m5130am()
            r6.mo5140S_()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r0 = r6.hashCode()
            r7.append(r0)
            java.lang.String r0 = "------------------------------ surface_container ACTION_UP"
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p296f.Debuger.m5578a(r7)
            r6.m5134ai()
            boolean r7 = r6.f30558aq
            if (r7 == 0) goto L_0x0091
            boolean r7 = r6.f30555an
            if (r7 == 0) goto L_0x0091
            return r3
        L_0x008e:
            r6.m5119b(r0, r1)
        L_0x0091:
            android.view.GestureDetector r7 = r6.f30541aS
            r7.onTouchEvent(r8)
            goto L_0x00e8
        L_0x0097:
            int r0 = com.shuyu.gsyvideoplayer.C5633R.C5635id.progress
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
            r6.m5130am()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r8 = r6.hashCode()
            r7.append(r8)
            java.lang.String r8 = "------------------------------ progress ACTION_UP"
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            com.shuyu.gsyvideoplayer.p296f.Debuger.m5578a(r7)
            r6.m5134ai()
            android.view.ViewParent r7 = r6.getParent()
        L_0x00c5:
            if (r7 == 0) goto L_0x00cf
            r7.requestDisallowInterceptTouchEvent(r4)
            android.view.ViewParent r7 = r7.getParent()
            goto L_0x00c5
        L_0x00cf:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.f30550ai = r7
            goto L_0x00e8
        L_0x00d4:
            r6.m5129an()
        L_0x00d7:
            r6.m5133aj()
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
    public boolean mo5114a(String str, boolean z, String str2) {
        return mo5115a(str, z, (File) null, str2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: a */
    public boolean mo5115a(String str, boolean z, File file, String str2) {
        TextView textView;
        if (!super.mo5115a(str, z, file, str2)) {
            return false;
        }
        if (!(str2 == null || (textView = this.f30530aH) == null)) {
            textView.setText(str2);
        }
        if (this.f30601bm) {
            ImageView imageView = this.f30525aC;
            if (imageView == null) {
                return true;
            }
            imageView.setImageResource(getShrinkImageRes());
            return true;
        }
        ImageView imageView2 = this.f30525aC;
        if (imageView2 == null) {
            return true;
        }
        imageView2.setImageResource(getEnlargeImageRes());
        return true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.f30586bE != null && m5106aH()) {
            if (m5101aN()) {
                Debuger.m5578a("onClickSeekbarFullscreen");
                this.f30586bE.mo5675n(this.f30614bz, this.f30583bB, this);
            } else {
                Debuger.m5578a("onClickSeekbar");
                this.f30586bE.mo5676m(this.f30614bz, this.f30583bB, this);
            }
        }
        if (getGSYVideoManager() != null && this.f30603bo) {
            try {
                getGSYVideoManager().mo5069a((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                Debuger.m5574b(e.toString());
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: r */
    public void mo5082r() {
        super.mo5082r();
        if (this.f30590bb == 1) {
            m5134ai();
            Debuger.m5578a(hashCode() + "------------------------------ surface_container onPrepared");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p293c.GSYMediaPlayerListener
    /* renamed from: a */
    public void mo5137a(int i) {
        if (this.f30590bb != 0 && this.f30590bb != 1) {
            if (i != 0) {
                setTextAndProgress(i);
                this.f30594bf = i;
                Debuger.m5578a("Net speed: " + getNetSpeedText() + " percent " + i);
            }
            if (this.f30524aB != null && this.f30602bn && this.f30603bo && i == 0 && this.f30524aB.getProgress() >= this.f30524aB.getMax() - 1) {
                m5131al();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    /* renamed from: o */
    public void mo5083o() {
        if (this.f30565ax) {
            super.m5088b(this.f30614bz, this.f30600bl, this.f30585bD, this.f30587bF, this.f30583bB);
        }
        super.mo5083o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m5119b(float f, float f2) {
        this.f30552ak = true;
        this.f30547af = f;
        this.f30548ag = f2;
        this.f30549ah = 0.0f;
        this.f30553al = false;
        this.f30554am = false;
        this.f30555an = false;
        this.f30556ao = false;
        this.f30557ap = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5138a(float f, float f2, float f3) {
        int streamMaxVolume;
        int i = CommonUtil.m5590b((Activity) getActivityContext()) ? this.f30593be : this.f30592bd;
        int i2 = CommonUtil.m5590b((Activity) getActivityContext()) ? this.f30592bd : this.f30593be;
        boolean z = this.f30554am;
        if (z) {
            int duration = getDuration();
            this.f30542aa = (int) (this.f30520U + (((duration * f) / i) / this.f30551aj));
            if (this.f30542aa > duration) {
                this.f30542aa = duration;
            }
            mo4427a(f, CommonUtil.m5598a(this.f30542aa), this.f30542aa, CommonUtil.m5598a(duration), duration);
        } else if (this.f30553al) {
            float f4 = -f2;
            float f5 = i2;
            this.f30611bw.setStreamVolume(3, this.f30521V + ((int) (((this.f30611bw.getStreamMaxVolume(3) * f4) * 3.0f) / f5)), 0);
            mo4428a(-f4, (int) (((this.f30521V * 100) / streamMaxVolume) + (((3.0f * f4) * 100.0f) / f5)));
        } else if (!z && this.f30556ao && Math.abs(f2) > this.f30522W) {
            m5120b((-f2) / i2);
            this.f30548ag = f3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo5139a(float f, float f2) {
        int i = CommonUtil.m5590b((Activity) getActivityContext()) ? this.f30593be : this.f30592bd;
        int i2 = this.f30522W;
        if (f > i2 || f2 > i2) {
            m5133aj();
            if (f < this.f30522W) {
                boolean z = Math.abs(((float) CommonUtil.m5582g(getContext())) - this.f30548ag) > ((float) this.f30543ab);
                if (this.f30557ap) {
                    this.f30556ao = this.f30547af < ((float) i) * 0.5f && z;
                    this.f30557ap = false;
                }
                if (!this.f30556ao) {
                    this.f30553al = z;
                    this.f30521V = this.f30611bw.getStreamVolume(3);
                }
                this.f30555an = !z;
            } else if (Math.abs(CommonUtil.m5583f(getContext()) - this.f30547af) > this.f30543ab) {
                this.f30554am = true;
                this.f30520U = getCurrentPositionWhenPlaying();
            } else {
                this.f30555an = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: S_ */
    public void mo5140S_() {
        if (this.f30554am) {
            int duration = getDuration();
            int i = this.f30542aa * 100;
            if (duration == 0) {
                duration = 1;
            }
            int i2 = i / duration;
            ProgressBar progressBar = this.f30534aL;
            if (progressBar != null) {
                progressBar.setProgress(i2);
            }
        }
        this.f30552ak = false;
        mo4439C();
        mo4438D();
        mo4437E();
        if (this.f30554am && getGSYVideoManager() != null && (this.f30590bb == 2 || this.f30590bb == 5)) {
            try {
                getGSYVideoManager().mo5069a(this.f30542aa);
            } catch (Exception e) {
                e.printStackTrace();
            }
            int duration2 = getDuration();
            int i3 = this.f30542aa * 100;
            if (duration2 == 0) {
                duration2 = 1;
            }
            int i4 = i3 / duration2;
            SeekBar seekBar = this.f30524aB;
            if (seekBar != null) {
                seekBar.setProgress(i4);
            }
            if (this.f30586bE != null && m5106aH()) {
                Debuger.m5578a("onTouchScreenSeekPosition");
                this.f30586bE.mo5671r(this.f30614bz, this.f30583bB, this);
            }
        } else if (this.f30556ao) {
            if (this.f30586bE != null && m5106aH()) {
                Debuger.m5578a("onTouchScreenSeekLight");
                this.f30586bE.mo5670s(this.f30614bz, this.f30583bB, this);
            }
        } else if (this.f30553al && this.f30586bE != null && m5106aH()) {
            Debuger.m5578a("onTouchScreenSeekVolume");
            this.f30586bE.mo5672q(this.f30614bz, this.f30583bB, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: T_ */
    public void mo4448T_() {
        if (this.f30603bo) {
            mo4405ah();
        }
    }

    /* renamed from: b */
    protected void mo4402b(int i) {
        switch (i) {
            case 0:
                mo4388p();
                m5129an();
                return;
            case 1:
                mo4398d();
                m5130am();
                return;
            case 2:
                mo4392k();
                m5130am();
                return;
            case 3:
                mo4390m();
                return;
            case 4:
            default:
                return;
            case 5:
                mo4395f();
                m5129an();
                return;
            case 6:
                mo4436F();
                m5129an();
                return;
            case 7:
                mo4435G();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ah */
    public void mo4405ah() {
        if (TextUtils.isEmpty(this.f30582bA)) {
            Debuger.m5571c("********" + getResources().getString(C5633R.string.no_url));
        } else if (this.f30590bb == 0 || this.f30590bb == 7) {
            if (m5128ao()) {
                mo4440B();
            } else {
                mo4404ax();
            }
        } else if (this.f30590bb == 2) {
            try {
                mo4386x();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.f30586bE != null && m5106aH()) {
                if (this.f30601bm) {
                    Debuger.m5578a("onClickStopFullscreen");
                    this.f30586bE.mo5679j(this.f30614bz, this.f30583bB, this);
                    return;
                }
                Debuger.m5578a("onClickStop");
                this.f30586bE.mo5680i(this.f30614bz, this.f30583bB, this);
            }
        } else if (this.f30590bb == 5) {
            if (this.f30586bE != null && m5106aH()) {
                if (this.f30601bm) {
                    Debuger.m5578a("onClickResumeFullscreen");
                    this.f30586bE.mo5677l(this.f30614bz, this.f30583bB, this);
                } else {
                    Debuger.m5578a("onClickResume");
                    this.f30586bE.mo5678k(this.f30614bz, this.f30583bB, this);
                }
            }
            try {
                getGSYVideoManager().mo5044t();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (this.f30590bb == 6) {
            mo4404ax();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: N */
    public void mo5141N() {
        if (this.f30563av) {
            this.f30527aE.setImageResource(C5633R.C5634drawable.unlock);
            this.f30563av = false;
            return;
        }
        this.f30527aE.setImageResource(C5633R.C5634drawable.lock);
        this.f30563av = true;
        mo4393g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ai */
    public void m5134ai() {
        m5133aj();
        this.f30535aM = new Timer();
        this.f30537aO = new C5699b();
        this.f30535aM.schedule(this.f30537aO, 0L, 300L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: aj */
    public void m5133aj() {
        Timer timer = this.f30535aM;
        if (timer != null) {
            timer.cancel();
            this.f30535aM = null;
        }
        C5699b bVar = this.f30537aO;
        if (bVar != null) {
            bVar.cancel();
            this.f30537aO = null;
        }
    }

    protected void setTextAndProgress(int i) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int duration = getDuration();
        mo4425a((currentPositionWhenPlaying * 100) / (duration == 0 ? 1 : duration), i, currentPositionWhenPlaying, duration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4425a(int i, int i2, int i3, int i4) {
        if (this.f30540aR != null && this.f30590bb == 2) {
            this.f30540aR.mo5690a(i, i2, i3, i4);
        }
        SeekBar seekBar = this.f30524aB;
        if (seekBar != null && this.f30529aG != null && this.f30528aF != null) {
            if (!this.f30552ak && i != 0) {
                seekBar.setProgress(i);
            }
            if (getGSYVideoManager().mo5046r() > 0) {
                i2 = getGSYVideoManager().mo5046r();
            }
            if (i2 > 94) {
                i2 = 100;
            }
            setSecondaryProgress(i2);
            this.f30529aG.setText(CommonUtil.m5598a(i4));
            if (i3 > 0) {
                this.f30528aF.setText(CommonUtil.m5598a(i3));
            }
            ProgressBar progressBar = this.f30534aL;
            if (progressBar != null) {
                if (i != 0) {
                    progressBar.setProgress(i);
                }
                setSecondaryProgress(i2);
            }
        }
    }

    protected void setSecondaryProgress(int i) {
        if (!(this.f30524aB == null || i == 0 || getGSYVideoManager().mo5048p())) {
            this.f30524aB.setSecondaryProgress(i);
        }
        if (this.f30534aL != null && i != 0 && !getGSYVideoManager().mo5048p()) {
            this.f30534aL.setSecondaryProgress(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ak */
    public void m5132ak() {
        SeekBar seekBar = this.f30524aB;
        if (seekBar != null && this.f30529aG != null && this.f30528aF != null) {
            seekBar.setProgress(0);
            this.f30524aB.setSecondaryProgress(0);
            this.f30528aF.setText(CommonUtil.m5598a(0));
            this.f30529aG.setText(CommonUtil.m5598a(0));
            ProgressBar progressBar = this.f30534aL;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.f30534aL.setSecondaryProgress(0);
            }
        }
    }

    /* renamed from: al */
    protected void m5131al() {
        SeekBar seekBar = this.f30524aB;
        if (seekBar != null && this.f30529aG != null && this.f30528aF != null) {
            seekBar.setProgress(0);
            this.f30524aB.setSecondaryProgress(0);
            this.f30528aF.setText(CommonUtil.m5598a(0));
            ProgressBar progressBar = this.f30534aL;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: am */
    public void m5130am() {
        m5129an();
        this.f30536aN = new Timer();
        this.f30539aQ = new C5697a();
        this.f30536aN.schedule(this.f30539aQ, this.f30546ae);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: an */
    public void m5129an() {
        Timer timer = this.f30536aN;
        if (timer != null) {
            timer.cancel();
            this.f30536aN = null;
        }
        C5697a aVar = this.f30539aQ;
        if (aVar != null) {
            aVar.cancel();
            this.f30539aQ = null;
        }
    }

    /* renamed from: a */
    protected void m5136a(View view) {
        RelativeLayout relativeLayout = this.f30533aK;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.f30533aK.addView(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4446a(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    /* renamed from: b */
    protected void m5120b(float f) {
        this.f30550ai = ((Activity) this.f30613by).getWindow().getAttributes().screenBrightness;
        float f2 = this.f30550ai;
        if (f2 <= 0.0f) {
            this.f30550ai = 0.5f;
        } else if (f2 < 0.01f) {
            this.f30550ai = 0.01f;
        }
        WindowManager.LayoutParams attributes = ((Activity) this.f30613by).getWindow().getAttributes();
        attributes.screenBrightness = this.f30550ai + f;
        if (attributes.screenBrightness > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (attributes.screenBrightness < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        mo4429a(attributes.screenBrightness);
        ((Activity) this.f30613by).getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ao */
    public boolean m5128ao() {
        return !this.f30614bz.startsWith("file") && !this.f30614bz.startsWith("android.resource") && !CommonUtil.m5595a(getContext()) && this.f30559ar && !getGSYVideoManager().mo5062b(this.f30613by.getApplicationContext(), this.f30585bD, this.f30614bz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView$b */
    /* loaded from: classes2.dex */
    public class C5699b extends TimerTask {
        private C5699b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GSYVideoControlView.this.f30590bb == 2 || GSYVideoControlView.this.f30590bb == 5) {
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
    public class C5697a extends TimerTask {
        private C5697a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GSYVideoControlView.this.f30590bb != 0 && GSYVideoControlView.this.f30590bb != 7 && GSYVideoControlView.this.f30590bb != 6 && GSYVideoControlView.this.getActivityContext() != null) {
                ((Activity) GSYVideoControlView.this.getActivityContext()).runOnUiThread(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoControlView.this.mo4393g();
                        GSYVideoControlView.this.mo4446a(GSYVideoControlView.this.f30527aE, 8);
                        if (GSYVideoControlView.this.f30558aq && GSYVideoControlView.this.f30601bm && GSYVideoControlView.this.f30555an) {
                            CommonUtil.m5585d(GSYVideoControlView.this.f30613by);
                        }
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public boolean m5135a(String str, boolean z, File file, Map<String, String> map, String str2) {
        this.f30614bz = str;
        this.f30600bl = z;
        this.f30585bD = file;
        this.f30565ax = true;
        this.f30583bB = str2;
        this.f30587bF = map;
        if (m5106aH() && System.currentTimeMillis() - this.f30598bj < AdaptiveTrackSelection.f17650f) {
            return false;
        }
        this.f30582bA = "waiting";
        this.f30590bb = 0;
        return true;
    }

    /* renamed from: ap */
    public void m5127ap() {
        setStateAndUi(0);
    }

    public RelativeLayout getThumbImageViewLayout() {
        return this.f30533aK;
    }

    public void setThumbImageView(View view) {
        if (this.f30533aK != null) {
            this.f30567az = view;
            m5136a(view);
        }
    }

    /* renamed from: aq */
    public void m5126aq() {
        RelativeLayout relativeLayout = this.f30533aK;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public View getThumbImageView() {
        return this.f30567az;
    }

    public TextView getTitleTextView() {
        return this.f30530aH;
    }

    public View getStartButton() {
        return this.f30566ay;
    }

    public ImageView getFullscreenButton() {
        return this.f30525aC;
    }

    public ImageView getBackButton() {
        return this.f30526aD;
    }

    public int getEnlargeImageRes() {
        int i = this.f30545ad;
        return i == -1 ? C5633R.C5634drawable.video_enlarge : i;
    }

    public void setEnlargeImageRes(int i) {
        this.f30545ad = i;
    }

    public int getShrinkImageRes() {
        int i = this.f30544ac;
        return i == -1 ? C5633R.C5634drawable.video_shrink : i;
    }

    public void setShrinkImageRes(int i) {
        this.f30544ac = i;
    }

    public void setIsTouchWigetFull(boolean z) {
        this.f30561at = z;
    }

    public void setThumbPlay(boolean z) {
        this.f30562au = z;
    }

    /* renamed from: ar */
    public boolean m5125ar() {
        return this.f30558aq;
    }

    public void setHideKey(boolean z) {
        this.f30558aq = z;
    }

    /* renamed from: as */
    public boolean m5124as() {
        return this.f30559ar;
    }

    /* renamed from: at */
    public boolean m5123at() {
        return this.f30560as;
    }

    public void setIsTouchWiget(boolean z) {
        this.f30560as = z;
    }

    /* renamed from: au */
    public boolean m5122au() {
        return this.f30561at;
    }

    public void setNeedShowWifiTip(boolean z) {
        this.f30559ar = z;
    }

    public void setSeekRatio(float f) {
        if (f >= 0.0f) {
            this.f30551aj = f;
        }
    }

    public float getSeekRatio() {
        return this.f30551aj;
    }

    /* renamed from: av */
    public boolean m5121av() {
        return this.f30564aw;
    }

    public void setNeedLockFull(boolean z) {
        this.f30564aw = z;
    }

    public void setLockClickListener(LockClickListener gVar) {
        this.f30538aP = gVar;
    }

    public void setDismissControlTime(int i) {
        this.f30546ae = i;
    }

    public int getDismissControlTime() {
        return this.f30546ae;
    }

    public void setGSYVideoProgressListener(GSYVideoProgressListener dVar) {
        this.f30540aR = dVar;
    }
}
