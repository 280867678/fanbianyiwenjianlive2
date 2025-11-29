package com.slzhibo.library.ui.view.widget.svga;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView$AnimatorUpdateListener;", "Landroid/animation/ValueAnimator$AnimatorUpdateListener;", "view", "Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;", "(Lcom/slzhibo/library/ui/view/widget/svga/SVGAImageView;)V", "weakReference", "Ljava/lang/ref/WeakReference;", "onAnimationUpdate", "", "animation", "Landroid/animation/ValueAnimator;", "TomatoLiveLibrary_zmRelease"}, k = 1, mv = {1, 4, 0})
final class SVGAImageView$AnimatorUpdateListener implements AnimatorUpdateListener {
    private final WeakReference<SVGAImageView> weakReference;

    public SVGAImageView$AnimatorUpdateListener(@NotNull SVGAImageView sVGAImageView) {
        Intrinsics.checkNotNullParameter(sVGAImageView, "view");
        this.weakReference = new WeakReference(sVGAImageView);
    }

    public void onAnimationUpdate(@Nullable ValueAnimator valueAnimator) {
        SVGAImageView sVGAImageView = (SVGAImageView) this.weakReference.get();
        if (sVGAImageView != null) {
            SVGAImageView.access$onAnimatorUpdate(sVGAImageView, valueAnimator);
        }
    }
}
