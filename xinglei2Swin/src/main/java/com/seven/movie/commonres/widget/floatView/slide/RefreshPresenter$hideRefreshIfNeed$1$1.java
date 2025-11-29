package com.seven.movie.commonres.widget.floatView.slide;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import com.seven.movie.commonres.widget.floatView.refresh.RefreshViewLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/commonres/widget/floatView/slide/RefreshPresenter$hideRefreshIfNeed$1$1", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class RefreshPresenter$hideRefreshIfNeed$1$1 implements AnimatorListener {
    final /* synthetic */ RefreshViewLayout $refresh;

    public void onAnimationCancel(@Nullable Animator animator) {
    }

    public void onAnimationRepeat(@Nullable Animator animator) {
    }

    RefreshPresenter$hideRefreshIfNeed$1$1(RefreshViewLayout refreshViewLayout) {
        this.$refresh = refreshViewLayout;
    }

    public void onAnimationStart(@NotNull Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.$refresh.restore();
    }

    public void onAnimationEnd(@NotNull Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "animation");
        this.$refresh.reset();
    }
}
