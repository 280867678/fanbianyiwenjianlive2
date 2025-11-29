package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.request.Request;

@Deprecated
/* loaded from: classes3.dex */
public abstract class BaseTarget<Z> implements Target<Z> {
    private Request request;

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(@AbstractC0209ag Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void setRequest(@AbstractC0209ag Request request) {
        this.request = request;
    }

    @Override // com.bumptech.glide.request.target.Target
    @AbstractC0209ag
    public Request getRequest() {
        return this.request;
    }
}
