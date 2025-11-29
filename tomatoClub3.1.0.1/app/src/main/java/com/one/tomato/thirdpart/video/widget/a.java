package com.one.tomato.thirdpart.video.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.one.fq.ad.R;
import java.util.Random;

/* compiled from: TouchFlower.java */
/* loaded from: classes.dex */
public class a {
    private PointF a;
    private PointF b;
    private Drawable[] c;
    private Interpolator[] d;
    private FrameLayout e;
    private Context f;
    float g;
    float h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TouchFlower.java */
    /* renamed from: com.one.tomato.thirdpart.video.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0087a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ImageView a;

        C0087a(a aVar, ImageView imageView) {
            this.a = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PointF pointF = (PointF) valueAnimator.getAnimatedValue();
            this.a.setX(pointF.x);
            this.a.setY(pointF.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TouchFlower.java */
    /* loaded from: classes.dex */
    public class b extends AnimatorListenerAdapter {
        final /* synthetic */ ImageView a;

        b(ImageView imageView) {
            this.a = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            a.this.e.removeView(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TouchFlower.java */
    /* loaded from: classes.dex */
    public class c implements TypeEvaluator<PointF> {
        private PointF a;
        private PointF b;

        public c(a aVar, PointF pointF, PointF pointF2) {
            this.a = pointF;
            this.b = pointF2;
        }

        /* renamed from: a */
        public PointF evaluate(float f, PointF pointF, PointF pointF2) {
            float f2 = 1.0f - f;
            PointF pointF3 = new PointF();
            float f3 = f2 * f2 * f2;
            float f4 = 3.0f * f2;
            float f5 = f2 * f4 * f;
            PointF pointF4 = this.a;
            float f6 = (pointF.x * f3) + (pointF4.x * f5);
            float f7 = f4 * f * f;
            PointF pointF5 = this.b;
            float f8 = f * f * f;
            pointF3.x = f6 + (pointF5.x * f7) + (pointF2.x * f8);
            pointF3.y = (f3 * pointF.y) + (f5 * pointF4.y) + (f7 * pointF5.y) + (f8 * pointF2.y);
            return pointF3;
        }
    }

    public a(FrameLayout frameLayout, float f, float f2, Context context) {
        this.g = f;
        this.h = f2;
        this.e = frameLayout;
        this.f = context;
        a();
    }

    public void a() {
        this.c = new Drawable[8];
        this.c[0] = this.f.getResources().getDrawable(R.drawable.yp_video_like);
        this.c[1] = this.f.getResources().getDrawable(R.drawable.yp_video_like);
        this.c[2] = this.f.getResources().getDrawable(R.drawable.yp_video_like);
        this.d = new Interpolator[4];
        this.d[0] = new AccelerateDecelerateInterpolator();
        this.d[1] = new AccelerateInterpolator();
        this.d[2] = new DecelerateInterpolator();
        this.d[3] = new LinearInterpolator();
    }

    public void a(float f, float f2) {
        this.a = new PointF(f, f2);
        this.b = new PointF(f, f2);
        ImageView imageView = new ImageView(this.f);
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, (int) ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION));
        imageView.setBackground(this.c[new Random().nextInt(this.c.length)]);
        imageView.setX(f);
        imageView.setY(f2);
        this.e.addView(imageView);
        a(imageView);
    }

    private void a(ImageView imageView) {
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(500L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 0.2f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(imageView, "scaleY", 0.2f, 1.0f);
        ofFloat2.setDuration(1000L);
        ofFloat3.setDuration(1000L);
        ValueAnimator ofObject = ValueAnimator.ofObject(new c(this, a(0), a(1)), this.a, this.b);
        ofObject.setDuration(4000L);
        ofObject.setInterpolator(new AccelerateDecelerateInterpolator());
        ofObject.addUpdateListener(new C0087a(this, imageView));
        ofObject.start();
        animatorSet.play(ofObject);
        animatorSet.play(ofFloat2).with(ofFloat3).before(ofFloat);
        animatorSet.addListener(new b(imageView));
        animatorSet.start();
    }

    private PointF a(int i) {
        PointF pointF = new PointF();
        pointF.x = new Random().nextFloat() * this.g;
        if (i == 0) {
            pointF.y = new Random().nextFloat() * 0.5f * this.h;
        } else {
            float f = this.h;
            pointF.y = (new Random().nextFloat() * 0.5f * f) + (f * 0.5f);
        }
        return pointF;
    }
}
