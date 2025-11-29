package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes3.dex */
public interface Target<R> extends LifecycleListener {
    public static final int SIZE_ORIGINAL = Integer.MIN_VALUE;

    @AbstractC0209ag
    Request getRequest();

    void getSize(@AbstractC0208af SizeReadyCallback sizeReadyCallback);

    void onLoadCleared(@AbstractC0209ag Drawable drawable);

    void onLoadFailed(@AbstractC0209ag Drawable drawable);

    void onLoadStarted(@AbstractC0209ag Drawable drawable);

    void onResourceReady(@AbstractC0208af R r, @AbstractC0209ag Transition<? super R> transition);

    void removeCallback(@AbstractC0208af SizeReadyCallback sizeReadyCallback);

    void setRequest(@AbstractC0209ag Request request);
}
