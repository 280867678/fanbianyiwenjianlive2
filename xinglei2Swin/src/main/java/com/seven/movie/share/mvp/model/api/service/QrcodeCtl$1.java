package com.seven.movie.share.mvp.model.api.service;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.seven.movie.commonservice.cache.session.SessionManager;

class QrcodeCtl$1 extends CustomTarget<Bitmap> {
    final /* synthetic */ QrcodeCtl this$0;
    final /* synthetic */ String val$imgUrl;

    QrcodeCtl$1(QrcodeCtl qrcodeCtl, String str) {
        this.this$0 = qrcodeCtl;
        this.val$imgUrl = str;
    }

    public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
        SessionManager.getDefault().putCommonCache("file_key_img_url", this.val$imgUrl);
        QrcodeCtl.access$000(this.this$0, bitmap);
    }

    public void onLoadCleared(@Nullable Drawable drawable) {
        this.this$0.fetchCacheQrcode();
    }
}
