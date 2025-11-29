package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import android.content.Context;

class CameraView$1 extends DisplayOrientationDetector {
    final /* synthetic */ CameraView this$0;

    CameraView$1(CameraView cameraView, Context context) {
        this.this$0 = cameraView;
        super(context);
    }

    public void onDisplayOrientationChanged(int i) {
        this.this$0.mImpl.setDisplayOrientation(i);
    }
}
