package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;

@VisibleForTesting
class GifFrameLoader$DelayTarget extends CustomTarget<Bitmap> {
    private final Handler handler;
    final int index;
    private Bitmap resource;
    private final long targetTime;

    GifFrameLoader$DelayTarget(Handler handler, int i, long j) {
        this.handler = handler;
        this.index = i;
        this.targetTime = j;
    }

    Bitmap getResource() {
        return this.resource;
    }

    public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
        this.resource = bitmap;
        this.handler.sendMessageAtTime(this.handler.obtainMessage(1, this), this.targetTime);
    }

    public void onLoadCleared(@Nullable Drawable drawable) {
        this.resource = null;
    }
}
