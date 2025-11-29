package com.cjt2325.cameralibrary;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.cjt2325.cameralibrary.p261a.CaptureListener;
import com.cjt2325.cameralibrary.p263c.CheckPermission;
import com.cjt2325.cameralibrary.p263c.LogUtil;

/* renamed from: com.cjt2325.cameralibrary.b */
/* loaded from: classes.dex */
public class CaptureButton extends View {

    /* renamed from: f */
    private float f14504f;

    /* renamed from: h */
    private float f14506h;

    /* renamed from: i */
    private int f14507i;

    /* renamed from: j */
    private int f14508j;

    /* renamed from: k */
    private float f14509k;

    /* renamed from: l */
    private float f14510l;

    /* renamed from: m */
    private float f14511m;

    /* renamed from: n */
    private float f14512n;

    /* renamed from: o */
    private float f14513o;

    /* renamed from: p */
    private int f14514p;

    /* renamed from: t */
    private int f14518t;

    /* renamed from: u */
    private RectF f14519u;

    /* renamed from: w */
    private CaptureListener f14521w;

    /* renamed from: x */
    private CountDownTimerC2945b f14522x;

    /* renamed from: c */
    private int f14501c = -300503530;

    /* renamed from: d */
    private int f14502d = -287515428;

    /* renamed from: e */
    private int f14503e = -1;

    /* renamed from: g */
    private Paint f14505g = new Paint();

    /* renamed from: q */
    private float f14515q = 0.0f;

    /* renamed from: v */
    private RunnableC2944a f14520v = new RunnableC2944a();

    /* renamed from: a */
    private int f14499a = 1;

    /* renamed from: b */
    private int f14500b = 259;

    /* renamed from: r */
    private int f14516r = 10000;

    /* renamed from: s */
    private int f14517s = 1500;

    public CaptureButton(Context context, int i) {
        super(context);
        this.f14514p = i;
        this.f14511m = i / 2.0f;
        float f = this.f14511m;
        this.f14512n = f;
        this.f14513o = f * 0.75f;
        this.f14506h = i / 15;
        this.f14507i = i / 5;
        this.f14508j = i / 8;
        this.f14505g.setAntiAlias(true);
        LogUtil.m10272a("CaptureButtom start");
        LogUtil.m10272a("CaptureButtom end");
        int i2 = this.f14514p;
        int i3 = this.f14507i;
        this.f14509k = ((i3 * 2) + i2) / 2;
        this.f14510l = (i2 + (i3 * 2)) / 2;
        float f2 = this.f14509k;
        float f3 = this.f14511m;
        float f4 = this.f14506h;
        float f5 = this.f14510l;
        this.f14519u = new RectF(f2 - ((i3 + f3) - (f4 / 2.0f)), f5 - ((i3 + f3) - (f4 / 2.0f)), f2 + ((i3 + f3) - (f4 / 2.0f)), f5 + ((f3 + i3) - (f4 / 2.0f)));
        int i4 = this.f14516r;
        this.f14522x = new CountDownTimerC2945b(i4, i4 / SpatialRelationUtil.A_CIRCLE_DEGREE);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f14514p;
        int i4 = this.f14507i;
        setMeasuredDimension((i4 * 2) + i3, i3 + (i4 * 2));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f14505g.setStyle(Paint.Style.FILL);
        this.f14505g.setColor(this.f14502d);
        canvas.drawCircle(this.f14509k, this.f14510l, this.f14512n, this.f14505g);
        this.f14505g.setColor(this.f14503e);
        canvas.drawCircle(this.f14509k, this.f14510l, this.f14513o, this.f14505g);
        if (this.f14499a == 4) {
            this.f14505g.setColor(this.f14501c);
            this.f14505g.setStyle(Paint.Style.STROKE);
            this.f14505g.setStrokeWidth(this.f14506h);
            canvas.drawArc(this.f14519u, -90.0f, this.f14515q, false, this.f14505g);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        switch (motionEvent.getAction()) {
            case 0:
                LogUtil.m10272a("state = " + this.f14499a);
                if (motionEvent.getPointerCount() <= 1 && this.f14499a == 1) {
                    this.f14504f = motionEvent.getY();
                    this.f14499a = 2;
                    int i2 = this.f14500b;
                    if (i2 == 258 || i2 == 259) {
                        postDelayed(this.f14520v, 500L);
                        break;
                    }
                }
                break;
            case 1:
                m10317b();
                break;
            case 2:
                if (this.f14521w != null && this.f14499a == 4 && ((i = this.f14500b) == 258 || i == 259)) {
                    this.f14521w.mo10333a(this.f14504f - motionEvent.getY());
                    break;
                }
                break;
        }
        return true;
    }

    /* renamed from: b */
    private void m10317b() {
        int i;
        removeCallbacks(this.f14520v);
        int i2 = this.f14499a;
        if (i2 != 2) {
            if (i2 == 4) {
                this.f14522x.cancel();
                m10314c();
            }
        } else if (this.f14521w == null || !((i = this.f14500b) == 257 || i == 259)) {
            this.f14499a = 1;
        } else {
            m10325a(this.f14513o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m10314c() {
        CaptureListener aVar = this.f14521w;
        if (aVar != null) {
            int i = this.f14518t;
            int i2 = this.f14517s;
            if (i < i2) {
                aVar.mo10331a(i, i2);
            } else {
                aVar.mo10332a(i);
            }
        }
        m10312d();
    }

    /* renamed from: d */
    private void m10312d() {
        this.f14499a = 5;
        this.f14515q = 0.0f;
        invalidate();
        float f = this.f14512n;
        float f2 = this.f14511m;
        m10324a(f, f2, this.f14513o, 0.75f * f2);
    }

    /* renamed from: a */
    private void m10325a(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.75f * f, f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cjt2325.cameralibrary.b.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CaptureButton.this.f14513o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CaptureButton.this.invalidate();
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.cjt2325.cameralibrary.b.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CaptureButton.this.f14521w.mo10366a();
                CaptureButton.this.f14499a = 5;
            }
        });
        ofFloat.setDuration(100L);
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10324a(float f, float f2, float f3, float f4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f3, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cjt2325.cameralibrary.b.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CaptureButton.this.f14512n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CaptureButton.this.invalidate();
            }
        });
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cjt2325.cameralibrary.b.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CaptureButton.this.f14513o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CaptureButton.this.invalidate();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.cjt2325.cameralibrary.b.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (CaptureButton.this.f14499a == 3) {
                    if (CaptureButton.this.f14521w != null) {
                        CaptureButton.this.f14521w.mo10330b();
                    }
                    CaptureButton.this.f14499a = 4;
                    CaptureButton.this.f14522x.start();
                }
            }
        });
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.setDuration(100L);
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10323a(long j) {
        int i = this.f14516r;
        this.f14518t = (int) (i - j);
        this.f14515q = 360.0f - ((((float) j) / i) * 360.0f);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CaptureButton.java */
    /* renamed from: com.cjt2325.cameralibrary.b$b */
    /* loaded from: classes.dex */
    public class CountDownTimerC2945b extends CountDownTimer {
        CountDownTimerC2945b(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            CaptureButton.this.m10323a(j);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            CaptureButton.this.m10323a(0L);
            CaptureButton.this.m10314c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CaptureButton.java */
    /* renamed from: com.cjt2325.cameralibrary.b$a */
    /* loaded from: classes.dex */
    public class RunnableC2944a implements Runnable {
        private RunnableC2944a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CaptureButton.this.f14499a = 3;
            if (CheckPermission.m10277a() != 1) {
                CaptureButton.this.f14499a = 1;
                if (CaptureButton.this.f14521w != null) {
                    CaptureButton.this.f14521w.mo10329c();
                    return;
                }
            }
            CaptureButton bVar = CaptureButton.this;
            bVar.m10324a(bVar.f14512n, CaptureButton.this.f14512n + CaptureButton.this.f14507i, CaptureButton.this.f14513o, CaptureButton.this.f14513o - CaptureButton.this.f14508j);
        }
    }

    public void setDuration(int i) {
        this.f14516r = i;
        this.f14522x = new CountDownTimerC2945b(i, i / SpatialRelationUtil.A_CIRCLE_DEGREE);
    }

    public void setMinDuration(int i) {
        this.f14517s = i;
    }

    public void setCaptureLisenter(CaptureListener aVar) {
        this.f14521w = aVar;
    }

    public void setButtonFeatures(int i) {
        this.f14500b = i;
    }

    /* renamed from: a */
    public void m10326a() {
        this.f14499a = 1;
    }
}
