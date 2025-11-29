package androidx.camera.view.preview.transform;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.preview.transform.transformation.TranslationTransformation;

final class TranslationTransform {
    private TranslationTransform() {
    }

    static TranslationTransformation start(@NonNull View view, @NonNull Pair<Float, Float> pair) {
        if (view.getWidth() != 0) {
            if (view.getHeight() != 0) {
                Object obj;
                int i;
                int width = (int) (((float) view.getWidth()) * ((Float) pair.first).floatValue());
                pair = (int) (((float) view.getHeight()) * ((Float) pair.second).floatValue());
                int rotationDegrees = (int) RotationTransform.getRotationDegrees(view);
                if (rotationDegrees != 0) {
                    if (rotationDegrees != 180) {
                        obj = null;
                        if (obj == null) {
                            i = width / 2;
                            width = pair / 2;
                            pair = i;
                        } else {
                            pair /= 2;
                            width /= 2;
                        }
                        return new TranslationTransformation((float) (pair - (view.getWidth() / 2)), (float) (width - (view.getHeight() / 2)));
                    }
                }
                obj = 1;
                if (obj == null) {
                    pair /= 2;
                    width /= 2;
                } else {
                    i = width / 2;
                    width = pair / 2;
                    pair = i;
                }
                return new TranslationTransformation((float) (pair - (view.getWidth() / 2)), (float) (width - (view.getHeight() / 2)));
            }
        }
        return new TranslationTransformation(0.0f, 0.0f);
    }

    static TranslationTransformation center(@NonNull View view, @NonNull View view2) {
        if (view2.getWidth() != 0) {
            if (view2.getHeight() != 0) {
                return new TranslationTransformation((float) ((view.getWidth() / 2) - (view2.getWidth() / 2)), (float) ((view.getHeight() / 2) - (view2.getHeight() / 2)));
            }
        }
        return new TranslationTransformation(0.0f, 0.0f);
    }

    static TranslationTransformation end(@NonNull View view, @NonNull View view2, @NonNull Pair<Float, Float> pair) {
        if (view2.getWidth() != 0) {
            if (view2.getHeight() != 0) {
                Object obj;
                int width = view.getWidth();
                view = view.getHeight();
                int width2 = (int) (((float) view2.getWidth()) * ((Float) pair.first).floatValue());
                pair = (int) (((float) view2.getHeight()) * ((Float) pair.second).floatValue());
                int rotationDegrees = (int) RotationTransform.getRotationDegrees(view2);
                if (rotationDegrees != 0) {
                    if (rotationDegrees != 180) {
                        obj = null;
                        if (obj == null) {
                            width -= width2 / 2;
                            view -= pair / 2;
                        } else {
                            width -= pair / 2;
                            view -= width2 / 2;
                        }
                        return new TranslationTransformation((float) (width - (view2.getWidth() / 2)), (float) (view - (view2.getHeight() / 2)));
                    }
                }
                obj = 1;
                if (obj == null) {
                    width -= pair / 2;
                    view -= width2 / 2;
                } else {
                    width -= width2 / 2;
                    view -= pair / 2;
                }
                return new TranslationTransformation((float) (width - (view2.getWidth() / 2)), (float) (view - (view2.getHeight() / 2)));
            }
        }
        return new TranslationTransformation(0.0f, 0.0f);
    }
}
