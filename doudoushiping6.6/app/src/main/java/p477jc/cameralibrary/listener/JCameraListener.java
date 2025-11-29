package p477jc.cameralibrary.listener;

import android.graphics.Bitmap;

/* renamed from: jc.cameralibrary.listener.JCameraListener */
/* loaded from: classes.dex */
public interface JCameraListener {
    void captureSuccess(Bitmap bitmap);

    void recordSuccess(String str, Bitmap bitmap);
}
