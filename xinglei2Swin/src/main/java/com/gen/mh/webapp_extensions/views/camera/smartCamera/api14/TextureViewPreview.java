package com.gen.mh.webapp_extensions.views.camera.smartCamera.api14;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl;

@TargetApi(14)
public class TextureViewPreview extends PreviewImpl {
    private int mDisplayOrientation;
    private final TextureView mTextureView;

    public TextureViewPreview(Context context, ViewGroup viewGroup) {
        this.mTextureView = (TextureView) View.inflate(context, R.layout.web_sdk_texture_view, viewGroup).findViewById(R.id.texture_view);
        this.mTextureView.setSurfaceTextureListener(new TextureViewPreview$1(this));
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mTextureView.getSurfaceTexture();
    }

    public View getView() {
        return this.mTextureView;
    }

    public Class getOutputClass() {
        return SurfaceTexture.class;
    }

    public boolean isReady() {
        return this.mTextureView.getSurfaceTexture() != null;
    }

    void configureTransform() {
        Matrix matrix = new Matrix();
        int i = this.mDisplayOrientation;
        if (i % 180 == 90) {
            i = getWidth();
            int height = getHeight();
            r6 = new float[8];
            float f = (float) i;
            r6[2] = f;
            r6[3] = 0.0f;
            r6[4] = 0.0f;
            float f2 = (float) height;
            r6[5] = f2;
            r6[6] = f;
            r6[7] = f2;
            matrix.setPolyToPoly(r6, 0, r0.mDisplayOrientation == 90 ? new float[]{0.0f, f2, 0.0f, 0.0f, f, f2, f, 0.0f} : new float[]{f, 0.0f, f, f2, 0.0f, 0.0f, 0.0f, f2}, 0, 4);
        } else if (i == 180) {
            matrix.postRotate(180.0f, (float) (getWidth() / 2), (float) (getHeight() / 2));
        }
        r0.mTextureView.setTransform(matrix);
    }
}
