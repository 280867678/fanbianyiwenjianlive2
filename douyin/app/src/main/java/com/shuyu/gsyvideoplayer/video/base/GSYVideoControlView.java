package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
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
import com.google.android.exoplayer2.e;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.g.g;
import java.io.File;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes2.dex */
public abstract class GSYVideoControlView extends GSYVideoView implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {
    protected boolean J1;
    protected boolean K1;
    protected boolean L1;
    protected View N1;
    protected View O1;
    protected View P1;
    protected SeekBar Q1;
    protected ImageView R1;
    protected ImageView S1;
    protected ImageView T1;
    protected TextView U1;
    protected TextView V1;
    protected TextView W1;
    protected ViewGroup X1;
    protected ViewGroup Y1;
    protected RelativeLayout Z1;
    protected ProgressBar a2;
    protected Timer b2;
    protected Timer c2;
    protected d d2;
    protected g e2;
    protected c f2;
    protected com.shuyu.gsyvideoplayer.g.d g2;
    protected int m1;
    protected int n1;
    protected int p1;
    protected int q1;
    protected float u1;
    protected float v1;
    protected float w1;
    protected int o1 = 80;
    protected int r1 = -1;
    protected int s1 = -1;
    protected int t1 = e.m;
    protected float x1 = -1.0f;
    protected float y1 = 1.0f;
    protected boolean z1 = false;
    protected boolean A1 = false;
    protected boolean B1 = false;
    protected boolean C1 = false;
    protected boolean D1 = false;
    protected boolean E1 = false;
    protected boolean F1 = true;
    protected boolean G1 = true;
    protected boolean H1 = true;
    protected boolean I1 = true;
    protected boolean M1 = false;
    protected GestureDetector h2 = new GestureDetector(getContext().getApplicationContext(), new b());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
            int i = gSYVideoControlView.x0;
            if (i != 6 && i != 7) {
                gSYVideoControlView.l0();
                GSYVideoControlView gSYVideoControlView2 = GSYVideoControlView.this;
                g gVar = gSYVideoControlView2.e2;
                if (gVar != null) {
                    gVar.a(view, gSYVideoControlView2.K1);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GSYVideoControlView.this.s0();
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
            if (!gSYVideoControlView.B1 && !gSYVideoControlView.A1 && !gSYVideoControlView.D1) {
                gSYVideoControlView.n0();
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class c extends TimerTask {

        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GSYVideoControlView.this.d0();
                GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
                gSYVideoControlView.a(gSYVideoControlView.T1, 8);
                GSYVideoControlView gSYVideoControlView2 = GSYVideoControlView.this;
                if (gSYVideoControlView2.F1 && gSYVideoControlView2.I0 && gSYVideoControlView2.C1) {
                    com.shuyu.gsyvideoplayer.k.b.f(gSYVideoControlView2.U0);
                }
            }
        }

        private c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
            int i = gSYVideoControlView.x0;
            if (i != 0 && i != 7 && i != 6 && gSYVideoControlView.getActivityContext() != null) {
                ((Activity) GSYVideoControlView.this.getActivityContext()).runOnUiThread(new a());
            }
        }

        /* synthetic */ c(GSYVideoControlView gSYVideoControlView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class d extends TimerTask {

        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GSYVideoControlView.this.setTextAndProgress(0);
            }
        }

        private d() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int i = GSYVideoControlView.this.x0;
            if (i == 2 || i == 5) {
                GSYVideoControlView.this.post(new a());
            }
        }

        /* synthetic */ d(GSYVideoControlView gSYVideoControlView, a aVar) {
            this();
        }
    }

    public GSYVideoControlView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void F() {
        if (this.M1) {
            super.a(this.V0, this.H0, this.Z0, this.b1, this.X0);
        }
        super.F();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void P() {
        Timer timer = this.c2;
        if (timer != null) {
            timer.cancel();
            this.c2 = null;
        }
        c cVar = this.f2;
        if (cVar != null) {
            cVar.cancel();
            this.f2 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Q() {
        Timer timer = this.b2;
        if (timer != null) {
            timer.cancel();
            this.b2 = null;
        }
        d dVar = this.d2;
        if (dVar != null) {
            dVar.cancel();
            this.d2 = null;
        }
    }

    protected abstract void R();

    protected abstract void S();

    protected abstract void T();

    protected abstract void U();

    protected abstract void V();

    protected abstract void W();

    protected abstract void X();

    public void Y() {
        RelativeLayout relativeLayout = this.Z1;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Z() {
        if (TextUtils.isEmpty(this.W0)) {
            com.shuyu.gsyvideoplayer.k.c.a("********" + getResources().getString(R.string.no_url));
            return;
        }
        int i = this.x0;
        if (i == 0 || i == 7) {
            if (i0()) {
                p0();
            } else {
                K();
            }
        } else if (i == 2) {
            try {
                b();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.a1 != null && r()) {
                if (this.I0) {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickStopFullscreen");
                    this.a1.n(this.V0, this.X0, this);
                    return;
                }
                com.shuyu.gsyvideoplayer.k.c.b("onClickStop");
                this.a1.v(this.V0, this.X0, this);
            }
        } else if (i == 5) {
            if (this.a1 != null && r()) {
                if (this.I0) {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickResumeFullscreen");
                    this.a1.r(this.V0, this.X0, this);
                } else {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickResume");
                    this.a1.s(this.V0, this.X0, this);
                }
            }
            try {
                getGSYVideoManager().start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (i == 6) {
            K();
        }
    }

    protected abstract void a(float f, int i);

    protected abstract void a(float f, String str, int i, String str2, int i2);

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean a(String str, boolean z, String str2) {
        return a(str, z, (File) null, str2);
    }

    protected abstract void a0();

    protected abstract void b(float f);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void b(Context context) {
        RelativeLayout relativeLayout;
        super.b(context);
        this.N1 = findViewById(R.id.start);
        this.W1 = (TextView) findViewById(R.id.title);
        this.S1 = (ImageView) findViewById(R.id.back);
        this.R1 = (ImageView) findViewById(R.id.fullscreen);
        this.Q1 = (SeekBar) findViewById(R.id.progress);
        this.U1 = (TextView) findViewById(R.id.current);
        this.V1 = (TextView) findViewById(R.id.total);
        this.Y1 = (ViewGroup) findViewById(R.id.layout_bottom);
        this.X1 = (ViewGroup) findViewById(R.id.layout_top);
        this.a2 = (ProgressBar) findViewById(R.id.bottom_progressbar);
        this.Z1 = (RelativeLayout) findViewById(R.id.thumb);
        this.T1 = (ImageView) findViewById(R.id.lock_screen);
        this.P1 = findViewById(R.id.loading);
        if (!isInEditMode()) {
            View view = this.N1;
            if (view != null) {
                view.setOnClickListener(this);
            }
            ImageView imageView = this.R1;
            if (imageView != null) {
                imageView.setOnClickListener(this);
                this.R1.setOnTouchListener(this);
            }
            SeekBar seekBar = this.Q1;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            ViewGroup viewGroup = this.Y1;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            ViewGroup viewGroup2 = this.q0;
            if (viewGroup2 != null) {
                viewGroup2.setOnClickListener(this);
                this.q0.setOnTouchListener(this);
            }
            SeekBar seekBar2 = this.Q1;
            if (seekBar2 != null) {
                seekBar2.setOnTouchListener(this);
            }
            RelativeLayout relativeLayout2 = this.Z1;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
                this.Z1.setOnClickListener(this);
            }
            if (!(this.O1 == null || this.I0 || (relativeLayout = this.Z1) == null)) {
                relativeLayout.removeAllViews();
                a(this.O1);
            }
            ImageView imageView2 = this.S1;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.T1;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
                this.T1.setOnClickListener(new a());
            }
            this.q1 = com.shuyu.gsyvideoplayer.k.b.a(getActivityContext(), 50.0f);
        }
    }

    protected abstract void b0();

    protected abstract void c0();

    protected abstract void d0();

    public void e0() {
        setStateAndUi(0);
    }

    public boolean f0() {
        return this.F1;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void g() {
        super.g();
        if (this.K1) {
            l0();
            this.T1.setVisibility(8);
        }
    }

    public boolean g0() {
        return this.L1;
    }

    public ImageView getBackButton() {
        return this.S1;
    }

    public int getDismissControlTime() {
        return this.t1;
    }

    public int getEnlargeImageRes() {
        int i = this.s1;
        return i == -1 ? R.drawable.video_enlarge : i;
    }

    public ImageView getFullscreenButton() {
        return this.R1;
    }

    public float getSeekRatio() {
        return this.y1;
    }

    public int getShrinkImageRes() {
        int i = this.r1;
        return i == -1 ? R.drawable.video_shrink : i;
    }

    public View getStartButton() {
        return this.N1;
    }

    public View getThumbImageView() {
        return this.O1;
    }

    public RelativeLayout getThumbImageViewLayout() {
        return this.Z1;
    }

    public TextView getTitleTextView() {
        return this.W1;
    }

    public boolean h0() {
        return this.G1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean i0() {
        return !this.V0.startsWith("file") && !this.V0.startsWith("android.resource") && !com.shuyu.gsyvideoplayer.k.b.g(getContext()) && this.G1 && !getGSYVideoManager().b(this.U0.getApplicationContext(), this.Z0, this.V0);
    }

    public boolean j0() {
        return this.H1;
    }

    public boolean k0() {
        return this.I1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l0() {
        if (this.K1) {
            this.T1.setImageResource(R.drawable.unlock);
            this.K1 = false;
            return;
        }
        this.T1.setImageResource(R.drawable.lock);
        this.K1 = true;
        d0();
    }

    protected void m0() {
        SeekBar seekBar = this.Q1;
        if (seekBar != null && this.V1 != null && this.U1 != null) {
            seekBar.setProgress(0);
            this.Q1.setSecondaryProgress(0);
            this.U1.setText(com.shuyu.gsyvideoplayer.k.b.a(0));
            ProgressBar progressBar = this.a2;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void n0();

    /* JADX INFO: Access modifiers changed from: protected */
    public void o0() {
        SeekBar seekBar = this.Q1;
        if (seekBar != null && this.V1 != null && this.U1 != null) {
            seekBar.setProgress(0);
            this.Q1.setSecondaryProgress(0);
            this.U1.setText(com.shuyu.gsyvideoplayer.k.b.a(0));
            this.V1.setText(com.shuyu.gsyvideoplayer.k.b.a(0));
            ProgressBar progressBar = this.a2;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.a2.setSecondaryProgress(0);
            }
        }
    }

    public void onClick(View view) {
        int id = view.getId();
        if (this.F1 && this.I0) {
            com.shuyu.gsyvideoplayer.k.b.f(this.U0);
        }
        if (id == R.id.start) {
            Z();
        } else if (id == R.id.surface_container && this.x0 == 7) {
            if (this.a1 != null) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickStartError");
                this.a1.h(this.V0, this.X0, this);
            }
            F();
        } else if (id == R.id.thumb) {
            if (this.J1) {
                if (TextUtils.isEmpty(this.W0)) {
                    com.shuyu.gsyvideoplayer.k.c.a("********" + getResources().getString(R.string.no_url));
                    return;
                }
                int i = this.x0;
                if (i == 0) {
                    if (i0()) {
                        p0();
                    } else {
                        L();
                    }
                } else if (i == 6) {
                    n0();
                }
            }
        } else if (id == R.id.surface_container) {
            if (this.a1 != null && r()) {
                if (this.I0) {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickBlankFullscreen");
                    this.a1.b(this.V0, this.X0, this);
                } else {
                    com.shuyu.gsyvideoplayer.k.c.b("onClickBlank");
                    this.a1.u(this.V0, this.X0, this);
                }
            }
            q0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ dismiss onDetachedFromWindow");
        Q();
        P();
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.a1 != null && r()) {
            if (s()) {
                com.shuyu.gsyvideoplayer.k.c.b("onClickSeekbarFullscreen");
                this.a1.o(this.V0, this.X0, this);
            } else {
                com.shuyu.gsyvideoplayer.k.c.b("onClickSeekbar");
                this.a1.c(this.V0, this.X0, this);
            }
        }
        if (getGSYVideoManager() != null && this.K0) {
            try {
                getGSYVideoManager().seekTo((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                com.shuyu.gsyvideoplayer.k.c.c(e.toString());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a7, code lost:
        if (r7 != 2) goto L_0x00ef;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    protected abstract void p0();

    /* JADX INFO: Access modifiers changed from: protected */
    public void q0() {
        P();
        this.c2 = new Timer();
        this.f2 = new c(this, null);
        this.c2.schedule(this.f2, this.t1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void r0() {
        Q();
        this.b2 = new Timer();
        this.d2 = new d(this, null);
        this.b2.schedule(this.d2, 0L, 300L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void s0() {
        if (this.K0) {
            Z();
        }
    }

    public void setDismissControlTime(int i) {
        this.t1 = i;
    }

    public void setEnlargeImageRes(int i) {
        this.s1 = i;
    }

    public void setGSYVideoProgressListener(com.shuyu.gsyvideoplayer.g.d dVar) {
        this.g2 = dVar;
    }

    public void setHideKey(boolean z) {
        this.F1 = z;
    }

    public void setIsTouchWiget(boolean z) {
        this.H1 = z;
    }

    public void setIsTouchWigetFull(boolean z) {
        this.I1 = z;
    }

    public void setLockClickListener(g gVar) {
        this.e2 = gVar;
    }

    public void setNeedLockFull(boolean z) {
        this.L1 = z;
    }

    public void setNeedShowWifiTip(boolean z) {
        this.G1 = z;
    }

    protected void setSecondaryProgress(int i) {
        if (!(this.Q1 == null || i == 0 || getGSYVideoManager().k())) {
            this.Q1.setSecondaryProgress(i);
        }
        if (this.a2 != null && i != 0 && !getGSYVideoManager().k()) {
            this.a2.setSecondaryProgress(i);
        }
    }

    public void setSeekRatio(float f) {
        if (f >= 0.0f) {
            this.y1 = f;
        }
    }

    public void setShrinkImageRes(int i) {
        this.r1 = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        this.Z1.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        TextView textView;
        this.x0 = i;
        if ((i == 0 && r()) || i == 6 || i == 7) {
            this.Q0 = false;
        }
        int i2 = this.x0;
        if (i2 == 0) {
            if (r()) {
                com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                Q();
                getGSYVideoManager().j();
                l();
                this.B0 = 0;
                this.F0 = 0L;
            }
            AudioManager audioManager = this.S0;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(this.d1);
            }
            H();
        } else if (i2 == 1) {
            o0();
        } else if (i2 != 2) {
            if (i2 == 5) {
                com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                r0();
            } else if (i2 == 6) {
                com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                Q();
                SeekBar seekBar = this.Q1;
                if (seekBar != null) {
                    seekBar.setProgress(100);
                }
                TextView textView2 = this.U1;
                if (!(textView2 == null || (textView = this.V1) == null)) {
                    textView2.setText(textView.getText());
                }
                ProgressBar progressBar = this.a2;
                if (progressBar != null) {
                    progressBar.setProgress(100);
                }
            } else if (i2 == 7 && r()) {
                getGSYVideoManager().j();
            }
        } else if (r()) {
            com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
            r0();
        }
        b(i);
    }

    protected void setTextAndProgress(int i) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int duration = getDuration();
        a((currentPositionWhenPlaying * 100) / (duration == 0 ? 1 : duration), i, currentPositionWhenPlaying, duration);
    }

    public void setThumbImageView(View view) {
        if (this.Z1 != null) {
            this.O1 = view;
            a(view);
        }
    }

    public void setThumbPlay(boolean z) {
        this.J1 = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void t0() {
        int i;
        if (this.B1) {
            int duration = getDuration();
            int i2 = this.p1 * 100;
            if (duration == 0) {
                duration = 1;
            }
            int i3 = i2 / duration;
            ProgressBar progressBar = this.a2;
            if (progressBar != null) {
                progressBar.setProgress(i3);
            }
        }
        this.z1 = false;
        b0();
        c0();
        a0();
        if (this.B1 && getGSYVideoManager() != null && ((i = this.x0) == 2 || i == 5)) {
            try {
                getGSYVideoManager().seekTo(this.p1);
            } catch (Exception e) {
                e.printStackTrace();
            }
            int duration2 = getDuration();
            int i4 = this.p1 * 100;
            if (duration2 == 0) {
                duration2 = 1;
            }
            int i5 = i4 / duration2;
            SeekBar seekBar = this.Q1;
            if (seekBar != null) {
                seekBar.setProgress(i5);
            }
            if (this.a1 != null && r()) {
                com.shuyu.gsyvideoplayer.k.c.b("onTouchScreenSeekPosition");
                this.a1.k(this.V0, this.X0, this);
            }
        } else if (this.D1) {
            if (this.a1 != null && r()) {
                com.shuyu.gsyvideoplayer.k.c.b("onTouchScreenSeekLight");
                this.a1.j(this.V0, this.X0, this);
            }
        } else if (this.A1 && this.a1 != null && r()) {
            com.shuyu.gsyvideoplayer.k.c.b("onTouchScreenSeekVolume");
            this.a1.t(this.V0, this.X0, this);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean a(String str, boolean z, File file, String str2) {
        TextView textView;
        if (!super.a(str, z, file, str2)) {
            return false;
        }
        if (!(str2 == null || (textView = this.W1) == null)) {
            textView.setText(str2);
        }
        if (this.I0) {
            ImageView imageView = this.R1;
            if (imageView == null) {
                return true;
            }
            imageView.setImageResource(getShrinkImageRes());
            return true;
        }
        ImageView imageView2 = this.R1;
        if (imageView2 == null) {
            return true;
        }
        imageView2.setImageResource(getEnlargeImageRes());
        return true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void a() {
        super.a();
        if (this.x0 == 1) {
            r0();
            com.shuyu.gsyvideoplayer.k.c.b(hashCode() + "------------------------------ surface_container onPrepared");
        }
    }

    @Override // com.shuyu.gsyvideoplayer.g.a
    public void a(int i) {
        int i2 = this.x0;
        if (i2 != 0 && i2 != 1) {
            if (i != 0) {
                setTextAndProgress(i);
                this.B0 = i;
                com.shuyu.gsyvideoplayer.k.c.b("Net speed: " + getNetSpeedText() + " percent " + i);
            }
            SeekBar seekBar = this.Q1;
            if (seekBar != null && this.J0 && this.K0 && i == 0 && seekBar.getProgress() >= this.Q1.getMax() - 1) {
                m0();
            }
        }
    }

    public GSYVideoControlView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(float f, float f2) {
        this.z1 = true;
        this.u1 = f;
        this.v1 = f2;
        this.w1 = 0.0f;
        this.A1 = false;
        this.B1 = false;
        this.C1 = false;
        this.D1 = false;
        this.E1 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(float f, float f2, float f3) {
        int streamMaxVolume;
        int i = com.shuyu.gsyvideoplayer.k.b.b((Activity) getActivityContext()) ? this.A0 : this.z0;
        int i2 = com.shuyu.gsyvideoplayer.k.b.b((Activity) getActivityContext()) ? this.z0 : this.A0;
        boolean z = this.B1;
        if (z) {
            int duration = getDuration();
            this.p1 = (int) (this.m1 + (((duration * f) / i) / this.y1));
            if (this.p1 > duration) {
                this.p1 = duration;
            }
            a(f, com.shuyu.gsyvideoplayer.k.b.a(this.p1), this.p1, com.shuyu.gsyvideoplayer.k.b.a(duration), duration);
        } else if (this.A1) {
            float f4 = -f2;
            float f5 = i2;
            this.S0.setStreamVolume(3, this.n1 + ((int) (((this.S0.getStreamMaxVolume(3) * f4) * 3.0f) / f5)), 0);
            a(-f4, (int) (((this.n1 * 100) / streamMaxVolume) + (((3.0f * f4) * 100.0f) / f5)));
        } else if (!z && this.D1 && Math.abs(f2) > this.o1) {
            a((-f2) / i2);
            this.v1 = f3;
        }
    }

    public GSYVideoControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.g.a
    public void b(int i, int i2) {
        super.b(i, i2);
        if (this.K1) {
            l0();
            this.T1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(float f, float f2) {
        int i = com.shuyu.gsyvideoplayer.k.b.b((Activity) getActivityContext()) ? this.A0 : this.z0;
        int i2 = this.o1;
        if (f > i2 || f2 > i2) {
            Q();
            if (f < this.o1) {
                boolean z = Math.abs(((float) com.shuyu.gsyvideoplayer.k.b.c(getContext())) - this.v1) > ((float) this.q1);
                if (this.E1) {
                    this.D1 = this.u1 < ((float) i) * 0.5f && z;
                    this.E1 = false;
                }
                if (!this.D1) {
                    this.A1 = z;
                    this.n1 = this.S0.getStreamVolume(3);
                }
                this.C1 = !z;
            } else if (Math.abs(com.shuyu.gsyvideoplayer.k.b.d(getContext()) - this.u1) > this.q1) {
                this.B1 = true;
                this.m1 = getCurrentPositionWhenPlaying();
            } else {
                this.C1 = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i, int i2, int i3, int i4) {
        com.shuyu.gsyvideoplayer.g.d dVar = this.g2;
        if (dVar != null && this.x0 == 2) {
            dVar.a(i, i2, i3, i4);
        }
        SeekBar seekBar = this.Q1;
        if (seekBar != null && this.V1 != null && this.U1 != null) {
            if (!this.z1 && i != 0) {
                seekBar.setProgress(i);
            }
            if (getGSYVideoManager().a() > 0) {
                i2 = getGSYVideoManager().a();
            }
            if (i2 > 94) {
                i2 = 100;
            }
            setSecondaryProgress(i2);
            this.V1.setText(com.shuyu.gsyvideoplayer.k.b.a(i4));
            if (i3 > 0) {
                this.U1.setText(com.shuyu.gsyvideoplayer.k.b.a(i3));
            }
            ProgressBar progressBar = this.a2;
            if (progressBar != null) {
                if (i != 0) {
                    progressBar.setProgress(i);
                }
                setSecondaryProgress(i2);
            }
        }
    }

    public GSYVideoControlView(Context context, Boolean bool) {
        super(context, bool);
    }

    protected void a(View view) {
        RelativeLayout relativeLayout = this.Z1;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.Z1.addView(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    protected void b(int i) {
        if (i == 0) {
            T();
            P();
        } else if (i == 1) {
            X();
            q0();
        } else if (i == 2) {
            W();
            q0();
        } else if (i == 3) {
            V();
        } else if (i == 5) {
            U();
            P();
        } else if (i == 6) {
            R();
            P();
        } else if (i == 7) {
            S();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    protected void a(float f) {
        this.x1 = ((Activity) this.U0).getWindow().getAttributes().screenBrightness;
        float f2 = this.x1;
        if (f2 <= 0.0f) {
            this.x1 = 0.5f;
        } else if (f2 < 0.01f) {
            this.x1 = 0.01f;
        }
        WindowManager.LayoutParams attributes = ((Activity) this.U0).getWindow().getAttributes();
        attributes.screenBrightness = this.x1 + f;
        float f3 = attributes.screenBrightness;
        if (f3 > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f3 < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        b(attributes.screenBrightness);
        ((Activity) this.U0).getWindow().setAttributes(attributes);
    }

    public boolean b(String str, boolean z, File file, Map<String, String> map, String str2) {
        this.V0 = str;
        this.H0 = z;
        this.Z0 = file;
        this.M1 = true;
        this.X0 = str2;
        this.b1 = map;
        if (r() && System.currentTimeMillis() - this.F0 < com.google.android.exoplayer2.trackselection.a.x) {
            return false;
        }
        this.W0 = "waiting";
        this.x0 = 0;
        return true;
    }
}
