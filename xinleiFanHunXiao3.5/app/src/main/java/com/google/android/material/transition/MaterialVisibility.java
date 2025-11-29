package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.VisibilityAnimatorProvider;
import java.util.ArrayList;

@RequiresApi(21)
/* loaded from: classes7.dex */
abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {
    private P primaryAnimatorProvider;
    @Nullable
    private VisibilityAnimatorProvider secondaryAnimatorProvider;

    @NonNull
    abstract P getDefaultPrimaryAnimatorProvider();

    @Nullable
    abstract VisibilityAnimatorProvider getDefaultSecondaryAnimatorProvider();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void initialize() {
        this.primaryAnimatorProvider = getDefaultPrimaryAnimatorProvider();
        this.secondaryAnimatorProvider = getDefaultSecondaryAnimatorProvider();
    }

    @NonNull
    public P getPrimaryAnimatorProvider() {
        if (this.primaryAnimatorProvider == null) {
            this.primaryAnimatorProvider = getDefaultPrimaryAnimatorProvider();
        }
        return this.primaryAnimatorProvider;
    }

    @Nullable
    public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
        return this.secondaryAnimatorProvider;
    }

    public void setSecondaryAnimatorProvider(@Nullable VisibilityAnimatorProvider visibilityAnimatorProvider) {
        this.secondaryAnimatorProvider = visibilityAnimatorProvider;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimator(viewGroup, view, transitionValues, transitionValues2, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimator(viewGroup, view, transitionValues, transitionValues2, false);
    }

    private Animator createAnimator(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2, boolean z) {
        Animator animator;
        Animator animator2;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        if (z) {
            animator = getPrimaryAnimatorProvider().createAppear(viewGroup, view, transitionValues, transitionValues2);
        } else {
            animator = getPrimaryAnimatorProvider().createDisappear(viewGroup, view, transitionValues, transitionValues2);
        }
        if (animator != null) {
            arrayList.add(animator);
        }
        VisibilityAnimatorProvider secondaryAnimatorProvider = getSecondaryAnimatorProvider();
        if (secondaryAnimatorProvider != null) {
            if (z) {
                animator2 = secondaryAnimatorProvider.createAppear(viewGroup, view, transitionValues, transitionValues2);
            } else {
                animator2 = secondaryAnimatorProvider.createDisappear(viewGroup, view, transitionValues, transitionValues2);
            }
            if (animator2 != null) {
                arrayList.add(animator2);
            }
        }
        AnimatorSetCompat.playTogether(animatorSet, arrayList);
        return animatorSet;
    }
}
