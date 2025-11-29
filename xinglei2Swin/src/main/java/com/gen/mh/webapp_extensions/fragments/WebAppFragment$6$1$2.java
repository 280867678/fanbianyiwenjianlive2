package com.gen.mh.webapp_extensions.fragments;

import android.content.SharedPreferences;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.gen.mh.webapps.listener.AppResponse.LoadingImgBean;
import com.google.gson.Gson;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

class WebAppFragment$6$1$2 implements CommonCallBack<Drawable> {
    final /* synthetic */ WebAppFragment$6$1 this$2;

    WebAppFragment$6$1$2(WebAppFragment$6$1 webAppFragment$6$1) {
        this.this$2 = webAppFragment$6$1;
    }

    public void onResult(Drawable drawable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.this$2.this$1.this$0.getContext().getFilesDir().toString());
        stringBuilder.append("/webapps/");
        stringBuilder.append(this.this$2.this$1.this$0.appControl.getAppInfo().getAppID());
        stringBuilder.append("/");
        stringBuilder.append(WebAppFragment.fileLoadImg);
        File file = new File(stringBuilder.toString());
        SharedPreferences config = this.this$2.this$1.this$0.getConfig();
        if (config.getString(this.this$2.this$1.this$0.configKey, null) != null) {
            LoadingImgBean loadingImgBean = (LoadingImgBean) new Gson().fromJson(config.getString(this.this$2.this$1.this$0.configKey, null), LoadingImgBean.class);
            if (loadingImgBean != null && loadingImgBean.imgPath.equals(this.this$2.val$response.loadingImg.imgPath) && file.exists()) {
                return;
            }
        }
        try {
            OutputStream fileOutputStream = new FileOutputStream(file);
            ((BitmapDrawable) drawable).getBitmap().compress(CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.close();
        } catch (Drawable drawable2) {
            drawable2.printStackTrace();
        }
        config.edit().putString(this.this$2.this$1.this$0.configKey, new Gson().toJson(this.this$2.val$response.loadingImg)).apply();
    }

    public void onFailure(Exception exception) {
        exception.printStackTrace();
    }
}
