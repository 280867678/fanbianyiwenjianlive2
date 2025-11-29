package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.support.annotation.AbstractC0213ak;
import android.widget.ImageView;

@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.transition.k */
/* loaded from: classes3.dex */
class C0659k implements AbstractC0662m {
    @Override // android.support.transition.AbstractC0662m
    /* renamed from: a */
    public void mo70552a(ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        imageView.setTag(C0568R.C0570id.save_scale_type, scaleType);
        if (scaleType == ImageView.ScaleType.MATRIX) {
            imageView.setTag(C0568R.C0570id.save_image_matrix, imageView.getImageMatrix());
        } else {
            imageView.setScaleType(ImageView.ScaleType.MATRIX);
        }
        imageView.setImageMatrix(C0663n.f2717a);
    }

    @Override // android.support.transition.AbstractC0662m
    /* renamed from: a */
    public void mo70550a(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }

    @Override // android.support.transition.AbstractC0662m
    /* renamed from: a */
    public void mo70551a(final ImageView imageView, Animator animator) {
        animator.addListener(new AnimatorListenerAdapter() { // from class: android.support.transition.k.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                ImageView.ScaleType scaleType = (ImageView.ScaleType) imageView.getTag(C0568R.C0570id.save_scale_type);
                imageView.setScaleType(scaleType);
                imageView.setTag(C0568R.C0570id.save_scale_type, null);
                if (scaleType == ImageView.ScaleType.MATRIX) {
                    ImageView imageView2 = imageView;
                    imageView2.setImageMatrix((Matrix) imageView2.getTag(C0568R.C0570id.save_image_matrix));
                    imageView.setTag(C0568R.C0570id.save_image_matrix, null);
                }
                animator2.removeListener(this);
            }
        });
    }
}
