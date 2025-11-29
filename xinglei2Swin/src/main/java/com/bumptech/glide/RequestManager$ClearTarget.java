package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.transition.Transition;

class RequestManager$ClearTarget extends CustomViewTarget<View, Object> {
    public void onLoadFailed(@Nullable Drawable drawable) {
    }

    protected void onResourceCleared(@Nullable Drawable drawable) {
    }

    public void onResourceReady(@NonNull Object obj, @Nullable Transition<? super Object> transition) {
    }

    RequestManager$ClearTarget(@NonNull View view) {
        super(view);
    }
}
