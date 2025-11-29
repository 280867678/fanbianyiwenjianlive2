package com.gen.mh.webapp_extensions.views.camera.smartCamera.api14;

import android.content.Context;
import android.support.v4.view.ViewCompat;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl;

public class SurfaceViewPreview extends PreviewImpl {
    final SurfaceView mSurfaceView;

    public SurfaceViewPreview(Context context, ViewGroup viewGroup) {
        this.mSurfaceView = (SurfaceView) View.inflate(context, R.layout.web_sdk_surface_view, viewGroup).findViewById(R.id.surface_view);
        SurfaceHolder holder = this.mSurfaceView.getHolder();
        holder.setType(3);
        holder.addCallback(new SurfaceHolder.Callback() {
            /* class com.gen.mh.webapp_extensions.views.camera.smartCamera.api14.SurfaceViewPreview.AnonymousClass1 */

            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                SurfaceViewPreview.this.setSize(i2, i3);
                if (!ViewCompat.isInLayout(SurfaceViewPreview.this.mSurfaceView)) {
                    SurfaceViewPreview.this.dispatchSurfaceChanged();
                }
            }

            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                SurfaceViewPreview.this.setSize(0, 0);
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl
    public SurfaceHolder getSurfaceHolder() {
        return this.mSurfaceView.getHolder();
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl
    public View getView() {
        return this.mSurfaceView;
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl
    public Class getOutputClass() {
        return SurfaceHolder.class;
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.PreviewImpl
    public boolean isReady() {
        return (getWidth() == 0 || getHeight() == 0) ? false : true;
    }
}
