package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.app.Notification;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.gen.mh.webapp_extensions.R;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.util.DensityUtil;
import com.mh.webappStart.util.ImgUtils;
import java.io.File;

class PlayService$2 implements CommonCallBack<File> {
    final /* synthetic */ PlayService this$0;
    final /* synthetic */ Notification val$notification;

    PlayService$2(PlayService playService, Notification notification) {
        this.this$0 = playService;
        this.val$notification = notification;
    }

    public void onResult(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("initNotificationBar333: ");
        stringBuilder.append(file.getAbsolutePath());
        String str = "PlayService";
        Log.e(str, stringBuilder.toString());
        file = ImgUtils.zoomImage(BitmapFactory.decodeFile(file.getAbsolutePath()), (double) DensityUtil.dip2px(50.0f), (double) DensityUtil.dip2px(50.0f));
        PlayService.access$000(this.this$0).setImageViewBitmap(R.id.img, file);
        stringBuilder = new StringBuilder();
        stringBuilder.append("onResult: setImageViewBitmap ");
        stringBuilder.append(file);
        Log.e(str, stringBuilder.toString());
        PlayService.access$200(this.this$0, this.val$notification);
    }

    public void onFailure(Exception exception) {
        Log.e("PlayService", "initNotificationBar444: ");
        exception.printStackTrace();
    }
}
