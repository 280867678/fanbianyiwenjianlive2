package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.transition.i */
/* loaded from: classes.dex */
class ImageViewUtils {

    /* renamed from: a */
    private static final String f8810a = "ImageViewUtils";

    /* renamed from: b */
    private static Method f8811b;

    /* renamed from: c */
    private static boolean f8812c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35430a(ImageView imageView) {
        if (Build.VERSION.SDK_INT < 21) {
            ImageView.ScaleType scaleType = imageView.getScaleType();
            imageView.setTag(C1145R.C1147id.save_scale_type, scaleType);
            if (scaleType == ImageView.ScaleType.MATRIX) {
                imageView.setTag(C1145R.C1147id.save_image_matrix, imageView.getImageMatrix());
            } else {
                imageView.setScaleType(ImageView.ScaleType.MATRIX);
            }
            imageView.setImageMatrix(MatrixUtils.f8814a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35428a(ImageView imageView, Matrix matrix) {
        if (Build.VERSION.SDK_INT < 21) {
            imageView.setImageMatrix(matrix);
            return;
        }
        m35431a();
        Method method = f8811b;
        if (method != null) {
            try {
                method.invoke(imageView, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    /* renamed from: a */
    private static void m35431a() {
        if (!f8812c) {
            try {
                f8811b = ImageView.class.getDeclaredMethod("animateTransform", Matrix.class);
                f8811b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8810a, "Failed to retrieve animateTransform method", e);
            }
            f8812c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35429a(final ImageView imageView, Animator animator) {
        if (Build.VERSION.SDK_INT < 21) {
            animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.i.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator2) {
                    ImageView.ScaleType scaleType = (ImageView.ScaleType) imageView.getTag(C1145R.C1147id.save_scale_type);
                    imageView.setScaleType(scaleType);
                    imageView.setTag(C1145R.C1147id.save_scale_type, null);
                    if (scaleType == ImageView.ScaleType.MATRIX) {
                        ImageView imageView2 = imageView;
                        imageView2.setImageMatrix((Matrix) imageView2.getTag(C1145R.C1147id.save_image_matrix));
                        imageView.setTag(C1145R.C1147id.save_image_matrix, null);
                    }
                    animator2.removeListener(this);
                }
            });
        }
    }

    private ImageViewUtils() {
    }
}
