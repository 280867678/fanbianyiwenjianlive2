package p477jc.cameralibrary.listener;

/* renamed from: jc.cameralibrary.listener.CaptureListener */
/* loaded from: classes.dex */
public interface CaptureListener {
    void recordEnd(long j);

    void recordError();

    void recordShort(long j);

    void recordStart();

    void recordZoom(float f);

    void takePictures();
}
