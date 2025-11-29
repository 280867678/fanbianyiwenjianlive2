package com.one.cucumber.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;
import java.util.Random;

/* loaded from: classes4.dex */
public class AnimatorLove extends RelativeLayout {

    /* renamed from: a */
    float[] f36922a;

    /* renamed from: b */
    long[] f36923b;

    /* renamed from: c */
    private Context f36924c;

    /* renamed from: com.one.cucumber.widget.AnimatorLove$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10858a {
        /* renamed from: a */
        void mo35624a();

        /* renamed from: b */
        void mo35623b();
    }

    public AnimatorLove(Context context) {
        super(context);
        this.f36922a = new float[]{-30.0f, -20.0f, 0.0f, 20.0f, 30.0f};
        this.f36923b = new long[2];
        m35634a(context);
    }

    public AnimatorLove(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36922a = new float[]{-30.0f, -20.0f, 0.0f, 20.0f, 30.0f};
        this.f36923b = new long[2];
        m35634a(context);
    }

    public AnimatorLove(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f36922a = new float[]{-30.0f, -20.0f, 0.0f, 20.0f, 30.0f};
        this.f36923b = new long[2];
        m35634a(context);
    }

    /* renamed from: a */
    private void m35634a(Context context) {
        this.f36924c = context;
    }

    public void setCallback(AbstractC10858a aVar) {
        setOnTouchListener(new View$OnTouchListenerC10859b(aVar));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            long[] jArr = this.f36923b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f36923b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (this.f36923b[0] > SystemClock.uptimeMillis() - 500) {
                final ImageView imageView = new ImageView(this.f36924c);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(200, 200);
                layoutParams.leftMargin = ((int) motionEvent.getX()) - 100;
                layoutParams.topMargin = ((int) motionEvent.getY()) - 100;
                imageView.setImageDrawable(getResources().getDrawable(C8607R.C8609drawable.like_select));
                imageView.setLayoutParams(layoutParams);
                addView(imageView);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(m35631a(imageView, "scaleX", 2.0f, 0.9f, 100L, 0L)).with(m35631a(imageView, "scaleY", 2.0f, 0.9f, 100L, 0L)).with(m35632a(imageView, 0L, 0L, this.f36922a[new Random().nextInt(4)])).with(m35629c(imageView, 0.0f, 1.0f, 100L, 0L)).with(m35631a(imageView, "scaleX", 0.9f, 1.0f, 50L, 150L)).with(m35631a(imageView, "scaleY", 0.9f, 1.0f, 50L, 150L)).with(m35630b(imageView, 0.0f, -600.0f, 800L, 400L)).with(m35629c(imageView, 1.0f, 0.0f, 300L, 400L)).with(m35631a(imageView, "scaleX", 1.0f, 3.0f, 700L, 400L)).with(m35631a(imageView, "scaleY", 1.0f, 3.0f, 700L, 400L));
                animatorSet.start();
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.one.cucumber.widget.AnimatorLove.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        AnimatorLove.this.removeViewInLayout(imageView);
                    }
                });
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    public static ObjectAnimator m35631a(View view, String str, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: a */
    public static ObjectAnimator m35633a(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: b */
    public static ObjectAnimator m35630b(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: c */
    public static ObjectAnimator m35629c(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: a */
    public static ObjectAnimator m35632a(View view, long j, long j2, float... fArr) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", fArr);
        ofFloat.setDuration(j);
        ofFloat.setStartDelay(j2);
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: com.one.cucumber.widget.AnimatorLove.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f;
            }
        });
        return ofFloat;
    }

    /* renamed from: com.one.cucumber.widget.AnimatorLove$b */
    /* loaded from: classes4.dex */
    public class View$OnTouchListenerC10859b implements View.OnTouchListener {

        /* renamed from: b */
        private int f36928b = 500;

        /* renamed from: c */
        private int f36929c = 0;

        /* renamed from: d */
        private Handler f36930d;

        /* renamed from: e */
        private AbstractC10858a f36931e;

        View$OnTouchListenerC10859b(AbstractC10858a aVar) {
            this.f36931e = aVar == null ? new AbstractC10858a() { // from class: com.one.cucumber.widget.AnimatorLove.b.1
                @Override // com.one.cucumber.widget.AnimatorLove.AbstractC10858a
                /* renamed from: a */
                public void mo35624a() {
                }

                @Override // com.one.cucumber.widget.AnimatorLove.AbstractC10858a
                /* renamed from: b */
                public void mo35623b() {
                }
            } : aVar;
            this.f36930d = new Handler();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            this.f36929c++;
            this.f36930d.postDelayed(new Runnable() { // from class: com.one.cucumber.widget.AnimatorLove.b.2
                @Override // java.lang.Runnable
                public void run() {
                    if (View$OnTouchListenerC10859b.this.f36929c == 1) {
                        View$OnTouchListenerC10859b.this.f36931e.mo35624a();
                    } else if (View$OnTouchListenerC10859b.this.f36929c == 2) {
                        View$OnTouchListenerC10859b.this.f36931e.mo35623b();
                    }
                    View$OnTouchListenerC10859b.this.f36930d.removeCallbacksAndMessages(null);
                    View$OnTouchListenerC10859b.this.f36929c = 0;
                }
            }, this.f36928b);
            return false;
        }
    }
}
