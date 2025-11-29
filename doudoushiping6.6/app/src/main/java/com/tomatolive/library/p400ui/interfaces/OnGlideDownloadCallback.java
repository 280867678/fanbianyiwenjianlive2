package com.tomatolive.library.p400ui.interfaces;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.tomatolive.library.ui.interfaces.OnGlideDownloadCallback */
/* loaded from: classes5.dex */
public interface OnGlideDownloadCallback<T> {
    void onLoadFailed(@AbstractC0209ag Drawable drawable);

    void onLoadStarted(@AbstractC0209ag Drawable drawable);

    void onLoadSuccess(T t);
}
