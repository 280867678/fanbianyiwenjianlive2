package com.gen.mh.webapp_extensions.fragments;

import android.content.SharedPreferences;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

class WebAppFragment$6$1$1 implements CommonCallBack<Drawable> {
    final /* synthetic */ WebAppFragment$6$1 this$2;

    WebAppFragment$6$1$1(WebAppFragment$6$1 webAppFragment$6$1) {
        this.this$2 = webAppFragment$6$1;
    }

    public void onResult(Drawable drawable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.this$2.this$1.this$0.getContext().getFilesDir().toString());
        stringBuilder.append("/webapps/");
        stringBuilder.append(this.this$2.this$1.this$0.appControl.getAppInfo().getAppID());
        stringBuilder.append("/");
        stringBuilder.append(WebAppFragment.fileLoadBg);
        File file = new File(stringBuilder.toString());
        SharedPreferences config = this.this$2.this$1.this$0.getConfig();
        String str = "loadingBg";
        if (config.getString(str, null) != null) {
            String string = config.getString(str, null);
            if (string != null && string.equals(this.this$2.val$response.loadingBgImg) && file.exists()) {
                return;
            }
        }
        try {
            this.this$2.this$1.this$0.getCoverView().setBackground(drawable);
            OutputStream fileOutputStream = new FileOutputStream(file);
            ((BitmapDrawable) drawable).getBitmap().compress(CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
        } catch (Drawable drawable2) {
            drawable2.printStackTrace();
        }
        config.edit().putString(str, this.this$2.val$response.loadingBgImg).apply();
    }

    public void onFailure(Exception exception) {
        exception.printStackTrace();
    }
}
