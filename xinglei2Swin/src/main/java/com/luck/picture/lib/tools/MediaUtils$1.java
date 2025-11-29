package com.luck.picture.lib.tools;

import android.content.Context;
import android.net.Uri;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;

class MediaUtils$1 extends PictureThreadUtils$SimpleTask<Integer> {
    final /* synthetic */ Context val$context;
    final /* synthetic */ OnCallbackListener val$listener;
    final /* synthetic */ LocalMedia val$media;

    MediaUtils$1(LocalMedia localMedia, Context context, OnCallbackListener onCallbackListener) {
        this.val$media = localMedia;
        this.val$context = context;
        this.val$listener = onCallbackListener;
    }

    public Integer doInBackground() {
        int imageOrientationForUrl = PictureMimeType.isHasImage(this.val$media.getMimeType()) ? MediaUtils.getImageOrientationForUrl(this.val$context, this.val$media.getPath()) : PictureMimeType.isHasVideo(this.val$media.getMimeType()) ? PictureMimeType.isContent(this.val$media.getPath()) ? MediaUtils.getVideoOrientationForUri(this.val$context, Uri.parse(this.val$media.getPath())) : MediaUtils.getVideoOrientationForUrl(this.val$media.getPath()) : 0;
        return Integer.valueOf(imageOrientationForUrl);
    }

    public void onSuccess(Integer num) {
        if (num.intValue() == 6 || num.intValue() == 8) {
            int width = this.val$media.getWidth();
            this.val$media.setWidth(this.val$media.getHeight());
            this.val$media.setHeight(width);
        }
        this.val$media.setOrientation(num.intValue());
        num = this.val$listener;
        if (num != null) {
            num.onCall(this.val$media);
        }
    }
}
