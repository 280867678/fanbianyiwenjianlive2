package com.gen.mh.webapp_extensions.views.camera.smartCamera;

import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraViewImpl.Callback;
import java.util.ArrayList;
import java.util.Iterator;

class CameraView$CallbackBridge implements Callback {
    private final ArrayList<CameraView.Callback> mCallbacks = new ArrayList();
    private boolean mRequestLayoutOnOpen;
    final /* synthetic */ CameraView this$0;

    CameraView$CallbackBridge(CameraView cameraView) {
        this.this$0 = cameraView;
    }

    public void add(CameraView.Callback callback) {
        this.mCallbacks.add(callback);
    }

    public void onCameraOpened() {
        if (this.mRequestLayoutOnOpen) {
            this.mRequestLayoutOnOpen = false;
            this.this$0.requestLayout();
        }
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            ((CameraView.Callback) it.next()).onCameraOpened(this.this$0);
        }
    }

    public void onCameraClosed() {
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            ((CameraView.Callback) it.next()).onCameraClosed(this.this$0);
        }
    }

    public void onPictureTaken(byte[] bArr) {
        Iterator it = this.mCallbacks.iterator();
        while (it.hasNext()) {
            ((CameraView.Callback) it.next()).onPictureTaken(this.this$0, bArr);
        }
    }

    public void reserveRequestLayoutOnOpen() {
        this.mRequestLayoutOnOpen = true;
    }
}
