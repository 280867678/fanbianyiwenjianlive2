package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;

@RequiresApi(21)
public class SlideDistanceProvider implements VisibilityAnimatorProvider {
    private static final int DEFAULT_DISTANCE = -1;
    @Px
    private int slideDistance = -1;
    private int slideEdge;

    public SlideDistanceProvider(int i) {
        this.slideEdge = i;
    }

    public int getSlideEdge() {
        return this.slideEdge;
    }

    public void setSlideEdge(int i) {
        this.slideEdge = i;
    }

    @Px
    public int getSlideDistance() {
        return this.slideDistance;
    }

    public void setSlideDistance(@Px int i) {
        if (i >= 0) {
            this.slideDistance = i;
            return;
        }
        throw new IllegalArgumentException("Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead.");
    }

    @Nullable
    public Animator createAppear(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        return createTranslationAppearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    @Nullable
    public Animator createDisappear(@NonNull ViewGroup viewGroup, @NonNull View view, @Nullable TransitionValues transitionValues, @Nullable TransitionValues transitionValues2) {
        return createTranslationDisappearAnimator(viewGroup, view, this.slideEdge, getSlideDistanceOrDefault(view.getContext()));
    }

    private int getSlideDistanceOrDefault(Context context) {
        int i = this.slideDistance;
        if (i != -1) {
            return i;
        }
        return context.getResources().getDimensionPixelSize(R.dimen.mtrl_transition_shared_axis_slide_distance);
    }

    private static Animator createTranslationAppearAnimator(View view, View view2, int i, @Px int i2) {
        if (i == 3) {
            return createTranslationXAnimator(view2, (float) i2, 0.0f);
        }
        if (i == 5) {
            return createTranslationXAnimator(view2, (float) (-i2), 0.0f);
        }
        if (i == 48) {
            return createTranslationYAnimator(view2, (float) (-i2), 0.0f);
        }
        if (i == 80) {
            return createTranslationYAnimator(view2, (float) i2, 0.0f);
        }
        if (i == GravityCompat.START) {
            return createTranslationXAnimator(view2, isRtl(view) != null ? (float) i2 : (float) (-i2), 0.0f);
        } else if (i == GravityCompat.END) {
            return createTranslationXAnimator(view2, isRtl(view) != null ? (float) (-i2) : (float) i2, 0.0f);
        } else {
            view2 = new StringBuilder();
            view2.append("Invalid slide direction: ");
            view2.append(i);
            throw new IllegalArgumentException(view2.toString());
        }
    }

    private static Animator createTranslationDisappearAnimator(View view, View view2, int i, @Px int i2) {
        if (i == 3) {
            return createTranslationXAnimator(view2, 0.0f, (float) (-i2));
        }
        if (i == 5) {
            return createTranslationXAnimator(view2, 0.0f, (float) i2);
        }
        if (i == 48) {
            return createTranslationYAnimator(view2, 0.0f, (float) i2);
        }
        if (i == 80) {
            return createTranslationYAnimator(view2, 0.0f, (float) (-i2));
        }
        if (i == GravityCompat.START) {
            return createTranslationXAnimator(view2, 0.0f, isRtl(view) != null ? (float) (-i2) : (float) i2);
        } else if (i == GravityCompat.END) {
            return createTranslationXAnimator(view2, 0.0f, isRtl(view) != null ? (float) i2 : (float) (-i2));
        } else {
            view2 = new StringBuilder();
            view2.append("Invalid slide direction: ");
            view2.append(i);
            throw new IllegalArgumentException(view2.toString());
        }
    }

    private static Animator createTranslationXAnimator(View view, float f, float f2) {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[1];
        propertyValuesHolderArr[0] = PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{f, f2});
        return ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderArr);
    }

    private static Animator createTranslationYAnimator(View view, float f, float f2) {
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[1];
        propertyValuesHolderArr[0] = PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{f, f2});
        return ObjectAnimator.ofPropertyValuesHolder(view, propertyValuesHolderArr);
    }

    private static boolean isRtl(View view) {
        return ViewCompat.getLayoutDirection(view) == 1;
    }
}
