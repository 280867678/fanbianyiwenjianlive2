package androidx.camera.view.preview.transform;

import android.graphics.Point;
import android.util.Pair;
import android.util.Size;
import android.view.Display;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.PreviewCorrectionTransformation;

/* loaded from: classes.dex */
final class PreviewCorrector {
    private PreviewCorrector() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    public static PreviewCorrectionTransformation getCorrectionTransformation(@NonNull View view, @NonNull View view2, @NonNull Size size) {
        Pair<Float, Float> correctionScale = getCorrectionScale(view, view2, size);
        return new PreviewCorrectionTransformation(((Float) correctionScale.first).floatValue(), ((Float) correctionScale.second).floatValue(), -((int) RotationTransform.getRotationDegrees(view2)));
    }

    private static Pair<Float, Float> getCorrectionScale(@NonNull View view, @NonNull View view2, @NonNull Size size) {
        int i;
        int i2;
        if (view.getWidth() == 0 || view.getHeight() == 0 || view2.getWidth() == 0 || view2.getHeight() == 0 || size.getWidth() == 0 || size.getHeight() == 0) {
            return new Pair<>(Float.valueOf(1.0f), Float.valueOf(1.0f));
        }
        if (isNaturalPortrait(view2)) {
            i2 = size.getHeight();
            i = size.getWidth();
        } else {
            i2 = size.getWidth();
            i = size.getHeight();
        }
        return new Pair<>(Float.valueOf(i2 / view2.getWidth()), Float.valueOf(i / view2.getHeight()));
    }

    private static boolean isNaturalPortrait(@NonNull View view) {
        Display display = view.getDisplay();
        if (display == null) {
            return true;
        }
        Point point = new Point();
        display.getRealSize(point);
        int i = point.x;
        int i2 = point.y;
        int rotationDegrees = (int) RotationTransform.getRotationDegrees(view);
        if ((rotationDegrees == 0 || rotationDegrees == 180) && i < i2) {
            return true;
        }
        return (rotationDegrees == 90 || rotationDegrees == 270) && i >= i2;
    }
}
