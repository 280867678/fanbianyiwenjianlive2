package androidx.camera.view.preview.transform;

import android.graphics.Point;
import android.util.Pair;
import android.util.Size;
import android.view.Display;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.PreviewCorrectionTransformation;

final class PreviewCorrector {
    private PreviewCorrector() {
    }

    @NonNull
    static PreviewCorrectionTransformation getCorrectionTransformation(@NonNull View view, @NonNull View view2, @NonNull Size size) {
        int rotationDegrees = (int) RotationTransform.getRotationDegrees(view2);
        view = getCorrectionScale(view, view2, size);
        return new PreviewCorrectionTransformation(((Float) view.first).floatValue(), ((Float) view.second).floatValue(), (float) (-rotationDegrees));
    }

    private static Pair<Float, Float> getCorrectionScale(@NonNull View view, @NonNull View view2, @NonNull Size size) {
        if (!(view.getWidth() == 0 || view.getHeight() == null || view2.getWidth() == null || view2.getHeight() == null || size.getWidth() == null)) {
            if (size.getHeight() != null) {
                if (isNaturalPortrait(view2) != null) {
                    view = size.getHeight();
                    size = size.getWidth();
                } else {
                    view = size.getWidth();
                    size = size.getHeight();
                }
                return new Pair(Float.valueOf(((float) view) / ((float) view2.getWidth())), Float.valueOf(((float) size) / ((float) view2.getHeight())));
            }
        }
        return new Pair(Float.valueOf(1.0f), Float.valueOf(1.0f));
    }

    private static boolean isNaturalPortrait(@NonNull View view) {
        Display display = view.getDisplay();
        boolean z = true;
        if (display == null) {
            return true;
        }
        Point point = new Point();
        display.getRealSize(point);
        int i = point.x;
        int i2 = point.y;
        view = (int) RotationTransform.getRotationDegrees(view);
        if (!(view == null || view == 180) || i >= i2) {
            if ((view != 90 && view != 270) || i < i2) {
                z = false;
            }
        }
        return z;
    }
}
