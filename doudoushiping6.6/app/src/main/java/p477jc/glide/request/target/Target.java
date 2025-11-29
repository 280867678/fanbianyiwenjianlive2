package p477jc.glide.request.target;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.manager.LifecycleListener;
import p477jc.glide.request.Request;
import p477jc.glide.request.transition.Transition;

/* renamed from: jc.glide.request.target.Target */
/* loaded from: classes.dex */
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
