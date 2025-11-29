package p477jc.glide.request.target;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.request.Request;

@Deprecated
/* renamed from: jc.glide.request.target.BaseTarget */
/* loaded from: classes.dex */
public abstract class BaseTarget<Z> implements Target<Z> {
    private Request request;

    @Override // p477jc.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // p477jc.glide.request.target.Target
    public void onLoadCleared(@AbstractC0209ag Drawable drawable) {
    }

    @Override // p477jc.glide.request.target.Target
    public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
    }

    @Override // p477jc.glide.request.target.Target
    public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override // p477jc.glide.manager.LifecycleListener
    public void onStop() {
    }

    @Override // p477jc.glide.request.target.Target
    public void setRequest(@AbstractC0209ag Request request) {
        this.request = request;
    }

    @Override // p477jc.glide.request.target.Target
    @AbstractC0209ag
    public Request getRequest() {
        return this.request;
    }
}
