package com.squareup.picasso;

import android.graphics.Bitmap;
import com.squareup.picasso.Picasso.LoadedFrom;

class FetchAction extends Action<Object> {
    private Callback callback;
    private final Object target = new Object();

    FetchAction(Picasso picasso, Request request, int i, int i2, Object obj, String str, Callback callback) {
        super(picasso, null, request, i, i2, 0, null, str, obj, false);
        this.callback = callback;
    }

    void complete(Bitmap bitmap, LoadedFrom loadedFrom) {
        bitmap = this.callback;
        if (bitmap != null) {
            bitmap.onSuccess();
        }
    }

    void error(Exception exception) {
        Callback callback = this.callback;
        if (callback != null) {
            callback.onError(exception);
        }
    }

    void cancel() {
        super.cancel();
        this.callback = null;
    }

    Object getTarget() {
        return this.target;
    }
}
