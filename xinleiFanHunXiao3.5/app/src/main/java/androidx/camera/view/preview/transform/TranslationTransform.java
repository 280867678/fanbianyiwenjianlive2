package androidx.camera.view.preview.transform;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.TranslationTransformation;

/* loaded from: classes.dex */
final class TranslationTransform {
    private TranslationTransform() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TranslationTransformation start(@NonNull View view, @NonNull Pair<Float, Float> pair) {
        int i;
        int i2;
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return new TranslationTransformation(0.0f, 0.0f);
        }
        int width = (int) (view.getWidth() * ((Float) pair.first).floatValue());
        int height = (int) (view.getHeight() * ((Float) pair.second).floatValue());
        int rotationDegrees = (int) RotationTransform.getRotationDegrees(view);
        if (rotationDegrees == 0 || rotationDegrees == 180) {
            int i3 = width / 2;
            i2 = height / 2;
            i = i3;
        } else {
            i = height / 2;
            i2 = width / 2;
        }
        return new TranslationTransformation(i - (view.getWidth() / 2), i2 - (view.getHeight() / 2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TranslationTransformation center(@NonNull View view, @NonNull View view2) {
        if (view2.getWidth() == 0 || view2.getHeight() == 0) {
            return new TranslationTransformation(0.0f, 0.0f);
        }
        return new TranslationTransformation((view.getWidth() / 2) - (view2.getWidth() / 2), (view.getHeight() / 2) - (view2.getHeight() / 2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TranslationTransformation end(@NonNull View view, @NonNull View view2, @NonNull Pair<Float, Float> pair) {
        int i;
        int i2;
        if (view2.getWidth() == 0 || view2.getHeight() == 0) {
            return new TranslationTransformation(0.0f, 0.0f);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int width2 = (int) (view2.getWidth() * ((Float) pair.first).floatValue());
        int height2 = (int) (view2.getHeight() * ((Float) pair.second).floatValue());
        int rotationDegrees = (int) RotationTransform.getRotationDegrees(view2);
        if (rotationDegrees == 0 || rotationDegrees == 180) {
            i2 = width - (width2 / 2);
            i = height - (height2 / 2);
        } else {
            i2 = width - (height2 / 2);
            i = height - (width2 / 2);
        }
        return new TranslationTransformation(i2 - (view2.getWidth() / 2), i - (view2.getHeight() / 2));
    }
}
