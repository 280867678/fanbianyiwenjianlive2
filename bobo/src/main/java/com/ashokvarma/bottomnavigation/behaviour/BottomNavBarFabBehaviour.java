package com.ashokvarma.bottomnavigation.behaviour;

import android.support.design.widget.CoordinatorLayout;
import android.support.design.widget.FloatingActionButton;
import android.support.design.widget.Snackbar;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.ViewPropertyAnimatorCompat;
import android.support.v4.view.animation.FastOutSlowInInterpolator;
import android.view.View;
import android.view.animation.Interpolator;
import com.ashokvarma.bottomnavigation.BottomNavigationBar;
import java.util.List;

public class BottomNavBarFabBehaviour extends CoordinatorLayout.Behavior<FloatingActionButton> {
    static final Interpolator FAST_OUT_SLOW_IN_INTERPOLATOR = new FastOutSlowInInterpolator();
    ViewPropertyAnimatorCompat mFabTranslationYAnimator;

    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        return isDependent(view) || super.layoutDependsOn(coordinatorLayout, floatingActionButton, view);
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
        coordinatorLayout.onLayoutChild(floatingActionButton, i);
        updateFabTranslationForBottomNavigationBar(coordinatorLayout, floatingActionButton, null);
        return super.onLayoutChild(coordinatorLayout, (View) floatingActionButton, i);
    }

    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        if (!isDependent(view)) {
            return super.onDependentViewChanged(coordinatorLayout, (View) floatingActionButton, view);
        }
        updateFabTranslationForBottomNavigationBar(coordinatorLayout, floatingActionButton, view);
        return false;
    }

    public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        if (isDependent(view)) {
            updateFabTranslationForBottomNavigationBar(coordinatorLayout, floatingActionButton, view);
        }
    }

    private boolean isDependent(View view) {
        return (view instanceof BottomNavigationBar) || (view instanceof Snackbar.SnackbarLayout);
    }

    private void updateFabTranslationForBottomNavigationBar(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
        float fabTranslationYForSnackBar = getFabTranslationYForSnackBar(coordinatorLayout, floatingActionButton);
        float[] fabTranslationYForBottomNavigationBar = getFabTranslationYForBottomNavigationBar(coordinatorLayout, floatingActionButton);
        float f = fabTranslationYForBottomNavigationBar[0];
        float f2 = fabTranslationYForBottomNavigationBar[1];
        if (fabTranslationYForSnackBar >= f) {
            fabTranslationYForSnackBar = f;
        }
        float translationY = floatingActionButton.getTranslationY();
        ensureOrCancelAnimator(floatingActionButton);
        if (!floatingActionButton.isShown() || Math.abs(translationY - fabTranslationYForSnackBar) <= ((float) floatingActionButton.getHeight()) * 0.667f) {
            floatingActionButton.setTranslationY(fabTranslationYForSnackBar);
        } else {
            this.mFabTranslationYAnimator.translationY(fabTranslationYForSnackBar).start();
        }
    }

    private float[] getFabTranslationYForBottomNavigationBar(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
        List<View> dependencies = coordinatorLayout.getDependencies(floatingActionButton);
        int size = dependencies.size();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < size; i++) {
            View view = dependencies.get(i);
            if (view instanceof BottomNavigationBar) {
                f2 = (float) view.getHeight();
                f = Math.min(f, view.getTranslationY() - f2);
            }
        }
        return new float[]{f, f2};
    }

    private float getFabTranslationYForSnackBar(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
        List<View> dependencies = coordinatorLayout.getDependencies(floatingActionButton);
        int size = dependencies.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            View view = dependencies.get(i);
            if ((view instanceof Snackbar.SnackbarLayout) && coordinatorLayout.doViewsOverlap(floatingActionButton, view)) {
                f = Math.min(f, view.getTranslationY() - ((float) view.getHeight()));
            }
        }
        return f;
    }

    private void ensureOrCancelAnimator(FloatingActionButton floatingActionButton) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.mFabTranslationYAnimator;
        if (viewPropertyAnimatorCompat == null) {
            this.mFabTranslationYAnimator = ViewCompat.animate(floatingActionButton);
            this.mFabTranslationYAnimator.setDuration(400);
            this.mFabTranslationYAnimator.setInterpolator(FAST_OUT_SLOW_IN_INTERPOLATOR);
            return;
        }
        viewPropertyAnimatorCompat.cancel();
    }
}
