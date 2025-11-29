package com.mh.webappStart.util;

import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import java.io.File;

class ImgUtils$3 implements CommonCallBack<File> {
    final /* synthetic */ CommonCallBack val$callBack;

    ImgUtils$3(CommonCallBack commonCallBack) {
        this.val$callBack = commonCallBack;
    }

    public void onResult(File file) {
        file = ImgUtils.getLocalImageInfo(file.getAbsolutePath());
        CommonCallBack commonCallBack = this.val$callBack;
        if (commonCallBack != null) {
            commonCallBack.onResult(file);
        }
    }

    public void onFailure(Exception exception) {
        CommonCallBack commonCallBack = this.val$callBack;
        if (commonCallBack != null) {
            commonCallBack.onFailure(exception);
        }
    }
}
