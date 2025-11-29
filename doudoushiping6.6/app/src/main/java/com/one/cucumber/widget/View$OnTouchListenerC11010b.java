package com.one.cucumber.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;
import java.util.Random;
import org.xutils.common.util.DensityUtil;

/* renamed from: com.one.cucumber.widget.b */
/* loaded from: classes4.dex */
public class View$OnTouchListenerC11010b implements View.OnTouchListener {

    /* renamed from: a */
    float[] f37675a = {-30.0f, -20.0f, 0.0f, 20.0f, 30.0f};

    /* renamed from: b */
    long[] f37676b = new long[2];

    /* renamed from: c */
    private Context f37677c;

    /* renamed from: d */
    private ViewGroup f37678d;

    public View$OnTouchListenerC11010b(Context context, ViewGroup viewGroup) {
        this.f37677c = context;
        this.f37678d = viewGroup;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            long[] jArr = this.f37676b;
            System.arraycopy(jArr, 1, jArr, 0, jArr.length - 1);
            long[] jArr2 = this.f37676b;
            jArr2[jArr2.length - 1] = SystemClock.uptimeMillis();
            if (this.f37676b[0] > SystemClock.uptimeMillis() - 500) {
                final ImageView imageView = new ImageView(this.f37677c);
                int dip2px = DensityUtil.dip2px(120.0f);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dip2px, dip2px);
                layoutParams.leftMargin = ((int) motionEvent.getX()) - (dip2px / 2);
                layoutParams.topMargin = ((int) motionEvent.getY()) - ((dip2px * 9) / 10);
                imageView.setImageDrawable(this.f37677c.getResources().getDrawable(C8607R.C8609drawable.like_video_selected));
                imageView.setLayoutParams(layoutParams);
                this.f37678d.addView(imageView);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(m35050a(imageView, "scaleX", 2.0f, 0.9f, 100L, 0L)).with(m35050a(imageView, "scaleY", 2.0f, 0.9f, 100L, 0L)).with(m35051a(imageView, 0L, 0L, this.f37675a[new Random().nextInt(4)])).with(m35047c(imageView, 0.0f, 1.0f, 100L, 0L)).with(m35050a(imageView, "scaleX", 0.9f, 1.0f, 50L, 150L)).with(m35050a(imageView, "scaleY", 0.9f, 1.0f, 50L, 150L)).with(m35048b(imageView, 0.0f, -600.0f, 800L, 400L)).with(m35047c(imageView, 1.0f, 0.0f, 300L, 400L)).with(m35050a(imageView, "scaleX", 1.0f, 3.0f, 700L, 400L)).with(m35050a(imageView, "scaleY", 1.0f, 3.0f, 700L, 400L));
                animatorSet.start();
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.one.cucumber.widget.b.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        View$OnTouchListenerC11010b.this.f37678d.removeViewInLayout(imageView);
                    }
                });
            }
        }
        return false;
    }

    /* renamed from: a */
    public static ObjectAnimator m35050a(View view, String str, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, str, f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: a */
    public static ObjectAnimator m35052a(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: b */
    public static ObjectAnimator m35048b(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: c */
    public static ObjectAnimator m35047c(View view, float f, float f2, long j, long j2) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(j2);
        ofFloat.setDuration(j);
        return ofFloat;
    }

    /* renamed from: a */
    public static ObjectAnimator m35051a(View view, long j, long j2, float... fArr) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", fArr);
        ofFloat.setDuration(j);
        ofFloat.setStartDelay(j2);
        ofFloat.setInterpolator(new TimeInterpolator() { // from class: com.one.cucumber.widget.b.2
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                return f;
            }
        });
        return ofFloat;
    }
}
