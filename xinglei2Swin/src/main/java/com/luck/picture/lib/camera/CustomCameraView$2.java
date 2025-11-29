package com.luck.picture.lib.camera;

import androidx.camera.view.CameraView.CaptureMode;
import com.luck.picture.lib.camera.listener.TypeListener;

class CustomCameraView$2 implements TypeListener {
    final /* synthetic */ CustomCameraView this$0;

    CustomCameraView$2(CustomCameraView customCameraView) {
        this.this$0 = customCameraView;
    }

    public void cancel() {
        CustomCameraView.access$1400(this.this$0);
        CustomCameraView.access$1500(this.this$0);
    }

    public void confirm() {
        if (CustomCameraView.access$200(this.this$0).getCaptureMode() == CaptureMode.VIDEO) {
            if (CustomCameraView.access$900(this.this$0) != null) {
                CustomCameraView.access$1400(this.this$0);
                if (!(CustomCameraView.access$800(this.this$0) == null && CustomCameraView.access$900(this.this$0).exists())) {
                    CustomCameraView.access$800(this.this$0).onRecordSuccess(CustomCameraView.access$900(this.this$0));
                }
            }
        } else if (CustomCameraView.access$300(this.this$0) != null) {
            if (CustomCameraView.access$300(this.this$0).exists()) {
                CustomCameraView.access$500(this.this$0).setVisibility(4);
                if (CustomCameraView.access$800(this.this$0) != null) {
                    CustomCameraView.access$800(this.this$0).onPictureSuccess(CustomCameraView.access$300(this.this$0));
                }
            }
        }
    }
}
