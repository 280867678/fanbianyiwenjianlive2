package com.bumptech.glide.util;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.transition.Transition;

final class ViewPreloadSizeProvider$SizeViewTarget extends CustomViewTarget<View, Object> {
    public void onLoadFailed(@Nullable Drawable drawable) {
    }

    protected void onResourceCleared(@Nullable Drawable drawable) {
    }

    public void onResourceReady(@NonNull Object obj, @Nullable Transition<? super Object> transition) {
    }

    ViewPreloadSizeProvider$SizeViewTarget(@NonNull View view) {
        super(view);
    }
}
