package com.luck.picture.lib.camera.view;

import com.luck.picture.lib.camera.listener.CaptureListener;

class CaptureLayout$2 implements CaptureListener {
    final /* synthetic */ CaptureLayout this$0;

    CaptureLayout$2(CaptureLayout captureLayout) {
        this.this$0 = captureLayout;
    }

    public void takePictures() {
        if (CaptureLayout.access$200(this.this$0) != null) {
            CaptureLayout.access$200(this.this$0).takePictures();
        }
        this.this$0.startAlphaAnimation();
    }

    public void recordShort(long j) {
        if (CaptureLayout.access$200(this.this$0) != null) {
            CaptureLayout.access$200(this.this$0).recordShort(j);
        }
    }

    public void recordStart() {
        if (CaptureLayout.access$200(this.this$0) != null) {
            CaptureLayout.access$200(this.this$0).recordStart();
        }
        this.this$0.startAlphaAnimation();
    }

    public void recordEnd(long j) {
        if (CaptureLayout.access$200(this.this$0) != null) {
            CaptureLayout.access$200(this.this$0).recordEnd(j);
        }
        this.this$0.startTypeBtnAnimator();
    }

    public void recordZoom(float f) {
        if (CaptureLayout.access$200(this.this$0) != null) {
            CaptureLayout.access$200(this.this$0).recordZoom(f);
        }
    }

    public void recordError() {
        if (CaptureLayout.access$200(this.this$0) != null) {
            CaptureLayout.access$200(this.this$0).recordError();
        }
    }
}
