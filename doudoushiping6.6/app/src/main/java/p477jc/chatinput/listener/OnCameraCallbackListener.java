package p477jc.chatinput.listener;

/* renamed from: jc.chatinput.listener.OnCameraCallbackListener */
/* loaded from: classes.dex */
public interface OnCameraCallbackListener {
    void onCancelVideoRecord();

    void onFinishVideoRecord(String str);

    void onStartVideoRecord();

    void onTakePictureCompleted(String str);
}
