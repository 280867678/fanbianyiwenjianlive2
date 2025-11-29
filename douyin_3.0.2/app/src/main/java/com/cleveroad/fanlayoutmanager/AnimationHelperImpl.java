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
    private static final float f12673a = 1.5f;

    /* renamed from: b */
    private static final int f12674b = 300;

    /* renamed from: c */
    private static final int f12675c = 300;

    /* renamed from: d */
    private static final int f12676d = 200;

    /* renamed from: e */
    private static final int f12677e = 50;

    /* renamed from: f */
    private static final float f12678f = 0.4f;

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public float mo24106a() {
        return f12673a;
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public void mo24103a(@NonNull final View view, int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 1.9f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.b.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                AnimationHelperImpl.this.m24105a(view, floatValue < 1.2f ? Math.abs(floatValue - 2.0f) : floatValue - AnimationHelperImpl.f12678f);
            }
        });
        ofFloat.setStartDelay(i);
        ofFloat.setDuration(300L);
        ofFloat.addListener(animatorListener);
        ofFloat.start();
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: b */
    public void mo24099b(@NonNull final View view, int i, Animator.AnimatorListener animatorListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f12673a, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.b.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimationHelperImpl.this.m24105a(view, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.setStartDelay(i);
        ofFloat.setDuration(300L);
        ofFloat.addListener(animatorListener);
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24105a(View view, float f) {
        view.setPivotX(view.getWidth() / 2);
        view.setPivotY(view.getHeight());
        view.setScaleX(f);
        view.setScaleY(f);
    }

    @Override // com.cleveroad.fanlayoutmanager.AnimationHelper
    /* renamed from: a */
    public void mo24100a(@NonNull final Collection<ViewAnimationInfo> collection, int i, @NonNull final RecyclerView.AbstractC0811g gVar, @Nullable Animator.AnimatorListener animatorListener, @Nullable final ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.cleveroad.fanlayoutmanager.b.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (ViewAnimationInfo iVar : collection) {
                    gVar.m32795a(iVar.f12718g, (int) (iVar.f12712a + ((iVar.f12713b - iVar.f12712a) * floatValue)), iVar.f12716e, (int) (iVar.f12714c + ((iVar.f12715d - iVar.f12714c) * floatValue)), iVar.f12717f);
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
    public void mo24102a(View view, @Nullable Animator.AnimatorListener animatorListener) {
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
    public void mo24104a(View view, float f, @Nullable Animator.AnimatorListener animatorListener) {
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
