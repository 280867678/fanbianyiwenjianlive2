package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Preconditions;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.MotionSpec;
import java.util.ArrayList;
import java.util.List;

abstract class BaseMotionStrategy implements MotionStrategy {
    private final Context context;
    @Nullable
    private MotionSpec defaultMotionSpec;
    @NonNull
    private final ExtendedFloatingActionButton fab;
    private final ArrayList<AnimatorListener> listeners = new ArrayList();
    @Nullable
    private MotionSpec motionSpec;
    private final AnimatorTracker tracker;

    BaseMotionStrategy(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton, AnimatorTracker animatorTracker) {
        this.fab = extendedFloatingActionButton;
        this.context = extendedFloatingActionButton.getContext();
        this.tracker = animatorTracker;
    }

    public final void setMotionSpec(@Nullable MotionSpec motionSpec) {
        this.motionSpec = motionSpec;
    }

    public final MotionSpec getCurrentMotionSpec() {
        MotionSpec motionSpec = this.motionSpec;
        if (motionSpec != null) {
            return motionSpec;
        }
        if (this.defaultMotionSpec == null) {
            this.defaultMotionSpec = MotionSpec.createFromResource(this.context, getDefaultMotionSpecResource());
        }
        return (MotionSpec) Preconditions.checkNotNull(this.defaultMotionSpec);
    }

    public final void addAnimationListener(@NonNull AnimatorListener animatorListener) {
        this.listeners.add(animatorListener);
    }

    public final void removeAnimationListener(@NonNull AnimatorListener animatorListener) {
        this.listeners.remove(animatorListener);
    }

    @NonNull
    public final List<AnimatorListener> getListeners() {
        return this.listeners;
    }

    @Nullable
    public MotionSpec getMotionSpec() {
        return this.motionSpec;
    }

    @CallSuper
    public void onAnimationStart(Animator animator) {
        this.tracker.onNextAnimationStart(animator);
    }

    @CallSuper
    public void onAnimationEnd() {
        this.tracker.clear();
    }

    @CallSuper
    public void onAnimationCancel() {
        this.tracker.clear();
    }

    public AnimatorSet createAnimator() {
        return createAnimator(getCurrentMotionSpec());
    }

    @NonNull
    AnimatorSet createAnimator(@NonNull MotionSpec motionSpec) {
        List arrayList = new ArrayList();
        String str = "opacity";
        if (motionSpec.hasPropertyValues(str)) {
            arrayList.add(motionSpec.getAnimator(str, this.fab, View.ALPHA));
        }
        str = "scale";
        if (motionSpec.hasPropertyValues(str)) {
            arrayList.add(motionSpec.getAnimator(str, this.fab, View.SCALE_Y));
            arrayList.add(motionSpec.getAnimator(str, this.fab, View.SCALE_X));
        }
        str = "width";
        if (motionSpec.hasPropertyValues(str)) {
            arrayList.add(motionSpec.getAnimator(str, this.fab, ExtendedFloatingActionButton.WIDTH));
        }
        str = "height";
        if (motionSpec.hasPropertyValues(str)) {
            arrayList.add(motionSpec.getAnimator(str, this.fab, ExtendedFloatingActionButton.HEIGHT));
        }
        motionSpec = new AnimatorSet();
        AnimatorSetCompat.playTogether(motionSpec, arrayList);
        return motionSpec;
    }
}
