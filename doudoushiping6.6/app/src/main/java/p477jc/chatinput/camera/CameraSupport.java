package p477jc.chatinput.camera;

import p477jc.chatinput.listener.CameraEventListener;
import p477jc.chatinput.listener.OnCameraCallbackListener;

/* renamed from: jc.chatinput.camera.CameraSupport */
/* loaded from: classes.dex */
public interface CameraSupport {
    void cancelRecordingVideo();

    String finishRecordingVideo();

    CameraSupport open(int i, int i2, int i3, boolean z, float f);

    void release();

    void setCameraCallbackListener(OnCameraCallbackListener onCameraCallbackListener);

    void setCameraEventListener(CameraEventListener cameraEventListener);

    void startRecordingVideo();

    void takePicture();
}
