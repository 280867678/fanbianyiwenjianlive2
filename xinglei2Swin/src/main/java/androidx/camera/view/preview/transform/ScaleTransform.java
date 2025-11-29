package androidx.camera.view.preview.transform;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.ScaleTransformation;

final class ScaleTransform {

    private interface FloatBiFunction {
        float apply(float f, float f2);
    }

    private ScaleTransform() {
    }

    static ScaleTransformation fill(@NonNull View view, @NonNull View view2) {
        return computeScale(view, view2, -$$Lambda$d3P8984_eeiWSAQFGMGoCy9GDSw.INSTANCE);
    }

    static ScaleTransformation fit(@NonNull View view, @NonNull View view2) {
        return computeScale(view, view2, -$$Lambda$l-wPIhAW7iIqiik5EZ9KZtbZQIA.INSTANCE);
    }

    private static ScaleTransformation computeScale(@NonNull View view, @NonNull View view2, @NonNull FloatBiFunction floatBiFunction) {
        if (!(view.getWidth() == 0 || view.getHeight() == 0 || view2.getWidth() == 0)) {
            if (view2.getHeight() != 0) {
                float height;
                float width;
                int rotationDegrees = (int) RotationTransform.getRotationDegrees(view2);
                if (rotationDegrees != 0) {
                    if (rotationDegrees != 180) {
                        height = ((float) view2.getHeight()) * view2.getScaleY();
                        width = (float) view2.getWidth();
                        view2 = view2.getScaleX();
                        return new ScaleTransformation(floatBiFunction.apply(((float) view.getWidth()) / height, ((float) view.getHeight()) / (width * view2)));
                    }
                }
                height = ((float) view2.getWidth()) * view2.getScaleX();
                width = (float) view2.getHeight();
                view2 = view2.getScaleY();
                return new ScaleTransformation(floatBiFunction.apply(((float) view.getWidth()) / height, ((float) view.getHeight()) / (width * view2)));
            }
        }
        return new ScaleTransformation(1.0f);
    }
}
