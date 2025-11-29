package androidx.camera.view.preview.transform;

import android.view.View;
import androidx.annotation.NonNull;

final class RotationTransform {
    private RotationTransform() {
    }

    static float getRotationDegrees(@NonNull View view) {
        view = view.getDisplay();
        if (view == null) {
            return null;
        }
        return (float) SurfaceRotation.rotationDegreesFromSurfaceRotation(view.getRotation());
    }
}
