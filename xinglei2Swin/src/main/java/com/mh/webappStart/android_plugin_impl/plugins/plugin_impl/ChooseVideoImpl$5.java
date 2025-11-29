package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.iceteck.silicompressorr.SiliCompressor;
import com.mh.webappStart.util.video_compress.VideoInfo;
import com.mh.webappStart.util.video_compress.VideoUtil;
import java.io.File;
import java.net.URISyntaxException;

class ChooseVideoImpl$5 implements Runnable {
    final /* synthetic */ ChooseVideoImpl this$0;
    final /* synthetic */ String val$destPath;
    final /* synthetic */ PluginCallback val$pluginCallback;
    final /* synthetic */ String val$sourcePath;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    ChooseVideoImpl$5(ChooseVideoImpl chooseVideoImpl, String str, String str2, IWebFragmentController iWebFragmentController, PluginCallback pluginCallback) {
        this.this$0 = chooseVideoImpl;
        this.val$sourcePath = str;
        this.val$destPath = str2;
        this.val$webViewFragment = iWebFragmentController;
        this.val$pluginCallback = pluginCallback;
    }

    public void run() {
        try {
            String compressVideo = SiliCompressor.with(WebApplication.getInstance().getApplication()).compressVideo(this.val$sourcePath, new File(this.val$destPath).getParent());
            ChooseVideoImpl.access$1100(this.this$0).dismiss();
            try {
                VideoInfo videoInfo = VideoUtil.getVideoInfo(this.val$webViewFragment.getContext(), compressVideo);
                String access$1200 = ChooseVideoImpl.access$1200(this.this$0);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("压缩后路径:");
                stringBuilder.append(compressVideo);
                Logger.i(access$1200, stringBuilder.toString());
                access$1200 = ChooseVideoImpl.access$1300(this.this$0);
                stringBuilder = new StringBuilder();
                stringBuilder.append("压缩后 videoInfo: ");
                stringBuilder.append(videoInfo);
                Logger.e(access$1200, stringBuilder.toString());
                ChooseVideoImpl.access$500(this.this$0).clear();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("tmp:///");
                stringBuilder2.append(new File(compressVideo).getAbsolutePath().replace(this.val$webViewFragment.getTempDir().getAbsolutePath(), ""));
                ChooseVideoImpl.access$500(this.this$0).put("tempFilePath", stringBuilder2.toString());
                ChooseVideoImpl.access$500(this.this$0).put("duration", Integer.valueOf(videoInfo.getDuration()));
                ChooseVideoImpl.access$500(this.this$0).put("size", Long.valueOf(videoInfo.getSize()));
                ChooseVideoImpl.access$500(this.this$0).put("height", Integer.valueOf(videoInfo.getHeight()));
                ChooseVideoImpl.access$500(this.this$0).put("width", Integer.valueOf(videoInfo.getWidth()));
                this.this$0.responseSuccess(this.val$pluginCallback, ChooseVideoImpl.access$500(this.this$0));
            } catch (Exception e) {
                e.printStackTrace();
                this.this$0.responseFailure(this.val$pluginCallback);
            }
        } catch (URISyntaxException e2) {
            ChooseVideoImpl.access$1100(this.this$0).dismiss();
            e2.printStackTrace();
            this.this$0.responseFailure(this.val$pluginCallback);
        }
    }
}
