package com.luck.picture.lib.camera.listener;

import androidx.annotation.NonNull;
import java.io.File;

/* loaded from: classes7.dex */
public interface CameraListener {
    void onError(int i, String str, Throwable th);

    void onPictureSuccess(@NonNull File file);

    void onRecordSuccess(@NonNull File file);
}
