package com.luck.picture.lib.animators;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.Adapter;

public class AlphaInAnimationAdapter extends BaseAnimationAdapter {
    private static final float DEFAULT_ALPHA_FROM = 0.0f;
    private final float mFrom;

    public AlphaInAnimationAdapter(Adapter adapter) {
        this(adapter, 0.0f);
    }

    public AlphaInAnimationAdapter(Adapter adapter, float f) {
        super(adapter);
        this.mFrom = f;
    }

    protected Animator[] getAnimators(View view) {
        Animator[] animatorArr = new Animator[1];
        animatorArr[0] = ObjectAnimator.ofFloat(view, "alpha", new float[]{this.mFrom, 1.0f});
        return animatorArr;
    }
}
