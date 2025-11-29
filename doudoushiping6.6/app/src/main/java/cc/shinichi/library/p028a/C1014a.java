package cc.shinichi.library.p028a;

import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import java.io.File;

/* renamed from: cc.shinichi.library.a.a */
/* loaded from: classes2.dex */
public class C1014a implements Target<File> {
    /* renamed from: a */
    public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
    }

    @Override // com.bumptech.glide.request.target.Target
    @AbstractC0209ag
    public Request getRequest() {
        return null;
    }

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
    public void removeCallback(@AbstractC0208af SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void setRequest(@AbstractC0209ag Request request) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void getSize(@AbstractC0208af SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.onSizeReady(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
