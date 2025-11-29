package com.slzhibo.library.p095ui.interfaces;

import android.graphics.drawable.Drawable;
import android.support.annotation.Nullable;

/* renamed from: com.slzhibo.library.ui.interfaces.OnGlideDownloadCallback */
public interface OnGlideDownloadCallback<T> {
    void onLoadFailed(@Nullable Drawable drawable);

    void onLoadStarted(@Nullable Drawable drawable);

    void onLoadSuccess(T t);
}
