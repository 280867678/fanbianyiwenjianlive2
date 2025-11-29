package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;

final class ListPreloader$PreloadTarget implements Target<Object> {
    int photoHeight;
    int photoWidth;
    @Nullable
    private Request request;

    public void onDestroy() {
    }

    public void onLoadCleared(@Nullable Drawable drawable) {
    }

    public void onLoadFailed(@Nullable Drawable drawable) {
    }

    public void onLoadStarted(@Nullable Drawable drawable) {
    }

    public void onResourceReady(@NonNull Object obj, @Nullable Transition<? super Object> transition) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void removeCallback(@NonNull SizeReadyCallback sizeReadyCallback) {
    }

    ListPreloader$PreloadTarget() {
    }

    public void getSize(@NonNull SizeReadyCallback sizeReadyCallback) {
        sizeReadyCallback.onSizeReady(this.photoWidth, this.photoHeight);
    }

    public void setRequest(@Nullable Request request) {
        this.request = request;
    }

    @Nullable
    public Request getRequest() {
        return this.request;
    }
}
