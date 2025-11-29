package com.gen.mh.webapp_extensions.views.camera.smartCamera.api14;

import android.content.Context;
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
        context = this.mSurfaceView.getHolder();
        context.setType(3);
        context.addCallback(new SurfaceViewPreview$1(this));
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.mSurfaceView.getHolder();
    }

    public View getView() {
        return this.mSurfaceView;
    }

    public Class getOutputClass() {
        return SurfaceHolder.class;
    }

    public boolean isReady() {
        return (getWidth() == 0 || getHeight() == 0) ? false : true;
    }
}
