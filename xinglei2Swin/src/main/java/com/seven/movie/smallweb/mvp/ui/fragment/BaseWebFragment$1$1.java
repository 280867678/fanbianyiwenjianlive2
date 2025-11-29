package com.seven.movie.smallweb.mvp.ui.fragment;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.seven.movie.commonres.utils.BitmapUtil;

class BaseWebFragment$1$1 extends SimpleTarget<Drawable> {
    final /* synthetic */ BaseWebFragment$1 this$1;

    BaseWebFragment$1$1(BaseWebFragment$1 baseWebFragment$1) {
        this.this$1 = baseWebFragment$1;
    }

    public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
        BitmapUtil.save2Album(BaseWebFragment.scanForActivity(this.this$1.this$0.getContext()), BitmapUtil.drawableToBitmap(drawable));
    }
}
