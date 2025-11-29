package androidx.camera.view;

import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Preview.SurfaceProvider;
import androidx.camera.view.preview.transform.PreviewTransform;

abstract class PreviewViewImplementation {
    @Nullable
    FrameLayout mParent;
    @Nullable
    private PreviewTransform mPreviewTransform;
    @Nullable
    Size mResolution;

    @Nullable
    abstract View getPreview();

    @NonNull
    abstract SurfaceProvider getSurfaceProvider();

    abstract void initializePreview();

    PreviewViewImplementation() {
    }

    void init(@NonNull FrameLayout frameLayout, @NonNull PreviewTransform previewTransform) {
        this.mParent = frameLayout;
        this.mPreviewTransform = previewTransform;
    }

    @Nullable
    public Size getResolution() {
        return this.mResolution;
    }

    void redrawPreview() {
        applyCurrentScaleType();
    }

    void onSurfaceProvided() {
        applyCurrentScaleType();
    }

    private void applyCurrentScaleType() {
        View preview = getPreview();
        PreviewTransform previewTransform = this.mPreviewTransform;
        if (previewTransform != null) {
            View view = this.mParent;
            if (view != null && preview != null) {
                Size size = this.mResolution;
                if (size != null) {
                    previewTransform.applyCurrentScaleType(view, preview, size);
                }
            }
        }
    }
}
