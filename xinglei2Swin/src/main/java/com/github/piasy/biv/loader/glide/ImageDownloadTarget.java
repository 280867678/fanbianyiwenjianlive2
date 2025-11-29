package com.github.piasy.biv.loader.glide;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import com.github.piasy.biv.loader.glide.GlideProgressSupport.ProgressListener;
import java.io.File;

public abstract class ImageDownloadTarget implements Target<File>, ProgressListener {
    private final int height;
    private final String mUrl;
    private Request request;
    private final int width;

    public void onDestroy() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void removeCallback(@NonNull SizeReadyCallback sizeReadyCallback) {
    }

    protected ImageDownloadTarget(String str) {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE, str);
    }

    private ImageDownloadTarget(int i, int i2, String str) {
        this.width = i;
        this.height = i2;
        this.mUrl = str;
    }

    public void onResourceReady(@NonNull File file, Transition<? super File> transition) {
        GlideProgressSupport.forget(this.mUrl);
    }

    public void onLoadCleared(Drawable drawable) {
        GlideProgressSupport.forget(this.mUrl);
    }

    public void onLoadStarted(Drawable drawable) {
        GlideProgressSupport.expect(this.mUrl, this);
    }

    public void onLoadFailed(Drawable drawable) {
        GlideProgressSupport.forget(this.mUrl);
    }

    public final void getSize(@NonNull SizeReadyCallback sizeReadyCallback) {
        if (Util.isValidDimensions(this.width, this.height)) {
            sizeReadyCallback.onSizeReady(this.width, this.height);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ");
        stringBuilder.append(this.width);
        stringBuilder.append(" and height: ");
        stringBuilder.append(this.height);
        stringBuilder.append(", either provide dimensions in the constructor or call override()");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public void setRequest(@Nullable Request request) {
        this.request = request;
    }

    @Nullable
    public Request getRequest() {
        return this.request;
    }
}
