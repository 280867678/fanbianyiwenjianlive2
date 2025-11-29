package com.kwad.components.ad.reward.i;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class t {
    private static Animator a(View view) {
        if (view == null || view.getHeight() == 0) {
            return null;
        }
        return ObjectAnimator.ofFloat(view, "translationY", view.getContext().getResources().getDimension(R.dimen.ksad_play_again_end_animate_margin));
    }

    public static Animator a(AdTemplate adTemplate, View view, DetailVideoView detailVideoView) {
        ValueAnimator a2;
        if (detailVideoView == null || (a2 = detailVideoView.a(adTemplate, (int) (detailVideoView.getHeight() - detailVideoView.getContext().getResources().getDimension(R.dimen.ksad_play_again_end_height)), (ValueAnimator.AnimatorUpdateListener) null)) == null) {
            return null;
        }
        Animator a3 = a(view);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(a2.getDuration());
        animatorSet.setInterpolator(a2.getInterpolator());
        animatorSet.playTogether(a2, a3);
        return animatorSet;
    }

    public static Animator a(AdTemplate adTemplate, DetailVideoView detailVideoView, View view) {
        int width;
        if (view == null || view.getLayoutParams() == null || (width = view.getWidth()) == 0) {
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", -width).setDuration(300L);
        duration.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f));
        if (com.kwad.sdk.core.response.a.a.R(com.kwad.sdk.core.response.a.d.i(adTemplate)) || detailVideoView == null) {
            return duration;
        }
        ValueAnimator b2 = detailVideoView.b(width);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, b2);
        return animatorSet;
    }
}
