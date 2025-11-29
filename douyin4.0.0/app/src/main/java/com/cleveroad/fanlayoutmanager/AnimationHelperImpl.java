package com.cleveroad.fanlayoutmanager;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collection;

/* renamed from: com.cleveroad.fanlayoutmanager.b */
/* loaded from: classes.dex */
class AnimationHelperImpl implements AnimationHelper {

    /* renamed from: a */
    private static final float f14611a = 1.5f;

    /* renamed from: b */
    private static final int f14612b = 300;

    /* renamed from: c */
    private static final int f14613c = 300;

    /* renamed from: d */
    private static final int f14614d = 200;

    /* renamed from: e */
    private static final int f14615e = 50;

    /* renamed from: f */
    private static final float f14616f = 0.4f;

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public float mo26784a() {
        return f14611a;
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public void mo26781a(@NonNull final View view, int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.9f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.b.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AnimationHelperImpl.this.m26783a(view, floatValue < 1.2f ? Math.abs(floatValue - 2.0f) : floatValue - AnimationHelperImpl.f14616f);
            }
        });
        ofFloat.setStartDelay(i);
        ofFloat.setDuration(300L);
        ofFloat.addListener(animatorListener);
        ofFloat.start();
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: b */
    public void mo26777b(@NonNull final View view, int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f14611a, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.b.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationHelperImpl.this.m26783a(view, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.setStartDelay(i);
        ofFloat.setDuration(300L);
        ofFloat.addListener(animatorListener);
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26783a(View view, float f) {
        view.setPivotX(view.getWidth() / 2);
        view.setPivotY(view.getHeight());
        view.setScaleX(f);
        view.setScaleY(f);
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public void mo26778a(@NonNull final Collection<ViewAnimationInfo> collection, int i, @NonNull final RecyclerView.AbstractC0938f fVar, @Nullable Animator.AnimatorListener animatorListener, @Nullable final ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.b.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (ViewAnimationInfo iVar : collection) {
                    fVar.layoutDecorated(iVar.f14656g, (int) (iVar.f14650a + ((iVar.f14651b - iVar.f14650a) * floatValue)), iVar.f14654e, (int) (iVar.f14652c + ((iVar.f14653d - iVar.f14652c) * floatValue)), iVar.f14655f);
                }
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = animatorUpdateListener;
                if (animatorUpdateListener2 != null) {
                    animatorUpdateListener2.onAnimationUpdate(valueAnimator);
                }
            }
        });
        ofFloat.setDuration(200L);
        ofFloat.setStartDelay(i + 50);
        if (animatorListener != null) {
            ofFloat.addListener(animatorListener);
        }
        ofFloat.start();
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public void mo26780a(View view, @Nullable Animator.AnimatorListener animatorListener) {
        if (view != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), 0.0f);
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            if (animatorListener != null) {
                ofFloat.addListener(animatorListener);
            }
            ofFloat.start();
        }
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public void mo26782a(View view, float f, @Nullable Animator.AnimatorListener animatorListener) {
        if (view != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", view.getRotation(), f);
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            if (animatorListener != null) {
                ofFloat.addListener(animatorListener);
            }
            ofFloat.start();
        }
    }
}
