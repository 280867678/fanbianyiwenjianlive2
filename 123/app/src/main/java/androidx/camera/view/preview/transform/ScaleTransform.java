package androidx.camera.view.preview.transform;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.ScaleTransformation;

/* loaded from: classes.dex */
final class ScaleTransform {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface FloatBiFunction {
        float apply(float f, float f2);
    }

    private ScaleTransform() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ScaleTransformation fill(@NonNull View view, @NonNull View view2) {
        return computeScale(view, view2, $$Lambda$d3P8984_eeiWSAQFGMGoCy9GDSw.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ScaleTransformation fit(@NonNull View view, @NonNull View view2) {
        return computeScale(view, view2, $$Lambda$lwPIhAW7iIqiik5EZ9KZtbZQIA.INSTANCE);
    }

    private static ScaleTransformation computeScale(@NonNull View view, @NonNull View view2, @NonNull FloatBiFunction floatBiFunction) {
        float f;
        float f2;
        float f3;
        if (view.getWidth() == 0 || view.getHeight() == 0 || view2.getWidth() == 0 || view2.getHeight() == 0) {
            return new ScaleTransformation(1.0f);
        }
        int rotationDegrees = (int) RotationTransform.getRotationDegrees(view2);
        if (rotationDegrees == 0 || rotationDegrees == 180) {
            f3 = view2.getWidth() * view2.getScaleX();
            f2 = view2.getHeight();
            f = view2.getScaleY();
        } else {
            f3 = view2.getHeight() * view2.getScaleY();
            f2 = view2.getWidth();
            f = view2.getScaleX();
        }
        return new ScaleTransformation(floatBiFunction.apply(view.getWidth() / f3, view.getHeight() / (f2 * f)));
    }
}
