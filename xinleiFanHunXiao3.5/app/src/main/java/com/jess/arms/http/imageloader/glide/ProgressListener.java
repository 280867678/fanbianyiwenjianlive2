package com.jess.arms.http.imageloader.glide;

/* loaded from: classes7.dex */
public interface ProgressListener {
    void isObtainTotalLength(boolean z, boolean z2);

    void onLoadFailed();

    void onProgress(int i, boolean z);

    void onSuccess();
}
