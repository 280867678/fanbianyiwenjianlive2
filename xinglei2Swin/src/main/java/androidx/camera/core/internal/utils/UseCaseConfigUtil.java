package androidx.camera.core.internal.utils;

import android.util.Rational;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.UseCaseConfig.Builder;
import androidx.camera.core.impl.utils.CameraOrientationUtil;

public final class UseCaseConfigUtil {
    private UseCaseConfigUtil() {
    }

    public static void updateTargetRotationAndRelatedConfigs(@NonNull Builder<?, ?, ?> builder, int i) {
        ImageOutputConfig imageOutputConfig = (ImageOutputConfig) builder.getUseCaseConfig();
        int targetRotation = imageOutputConfig.getTargetRotation(-1);
        if (targetRotation == -1 || targetRotation != i) {
            ((ImageOutputConfig.Builder) builder).setTargetRotation(i);
        }
        if (targetRotation != -1 && i != -1) {
            if (targetRotation != i) {
                if (Math.abs(CameraOrientationUtil.surfaceRotationToDegrees(i) - CameraOrientationUtil.surfaceRotationToDegrees(targetRotation)) % 180 == 90) {
                    Size targetResolution = imageOutputConfig.getTargetResolution(null);
                    i = imageOutputConfig.getTargetAspectRatioCustom(null);
                    if (targetResolution != null) {
                        ((ImageOutputConfig.Builder) builder).setTargetResolution(new Size(targetResolution.getHeight(), targetResolution.getWidth()));
                    }
                    if (i != 0) {
                        ((ImageOutputConfig.Builder) builder).setTargetAspectRatioCustom(new Rational(i.getDenominator(), i.getNumerator()));
                    }
                }
            }
        }
    }
}
