package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.SessionConfig.ErrorListener;
import androidx.camera.core.impl.SessionConfig.SessionError;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$ImageCapture$vo2FN-NBh2zJowDghO6l4OnBl-M implements ErrorListener {
    private final /* synthetic */ ImageCapture f$0;
    private final /* synthetic */ String f$1;
    private final /* synthetic */ ImageCaptureConfig f$2;
    private final /* synthetic */ Size f$3;

    public /* synthetic */ -$$Lambda$ImageCapture$vo2FN-NBh2zJowDghO6l4OnBl-M(ImageCapture imageCapture, String str, ImageCaptureConfig imageCaptureConfig, Size size) {
        this.f$0 = imageCapture;
        this.f$1 = str;
        this.f$2 = imageCaptureConfig;
        this.f$3 = size;
    }

    public final void onError(SessionConfig sessionConfig, SessionError sessionError) {
        this.f$0.lambda$createPipeline$2$ImageCapture(this.f$1, this.f$2, this.f$3, sessionConfig, sessionError);
    }
}
