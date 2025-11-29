package com.bumptech.glide.integration.webp.decoder;

import android.graphics.Bitmap;
import android.os.Handler;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;

class WebpFrameLoader$DelayTarget extends SimpleTarget<Bitmap> {
    private final Handler handler;
    final int index;
    private Bitmap resource;
    private final long targetTime;

    WebpFrameLoader$DelayTarget(Handler handler, int i, long j) {
        this.handler = handler;
        this.index = i;
        this.targetTime = j;
    }

    Bitmap getResource() {
        return this.resource;
    }

    public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
        this.resource = bitmap;
        this.handler.sendMessageAtTime(this.handler.obtainMessage(1, this), this.targetTime);
    }
}
