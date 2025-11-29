package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.util.Log;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ImageSrcParamsBean;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.ImgUtils;
import com.mh.webappStart.util.bean.ImageInfo;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

public class GetImageInfoImpl extends BasePluginImpl<ImageSrcParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ImageSrcParamsBean imageSrcParamsBean, final PluginCallback pluginCallback) {
        final Map hashMap = new HashMap();
        if (imageSrcParamsBean.getSrc().startsWith("app")) {
            iWebFragmentController = ImgUtils.getLocalImageInfo(iWebFragmentController.realPath(imageSrcParamsBean.getSrc()));
            imageSrcParamsBean = this.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("imageInfo:");
            stringBuilder.append(iWebFragmentController);
            Log.e(imageSrcParamsBean, stringBuilder.toString());
            hashMap.put("success", Boolean.valueOf(iWebFragmentController == null ? null : true));
            hashMap.put("width", Integer.valueOf(iWebFragmentController.getWidth()));
            hashMap.put("height", Integer.valueOf(iWebFragmentController.getHeight()));
            hashMap.put("orientation", iWebFragmentController.getOrientation());
            hashMap.put("type", iWebFragmentController.getType());
            pluginCallback.response(hashMap);
            return;
        }
        ImgUtils.getNetImageInfo(iWebFragmentController.getContext(), imageSrcParamsBean.getSrc(), new CommonCallBack<ImageInfo>() {
            public void onResult(ImageInfo imageInfo) {
                String access$000 = GetImageInfoImpl.this.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("imageInfo:");
                stringBuilder.append(imageInfo);
                Log.e(access$000, stringBuilder.toString());
                hashMap.put("success", Boolean.valueOf(imageInfo != null));
                hashMap.put("width", Integer.valueOf(imageInfo.getWidth()));
                hashMap.put("height", Integer.valueOf(imageInfo.getHeight()));
                hashMap.put("orientation", imageInfo.getOrientation());
                hashMap.put("type", imageInfo.getType());
                pluginCallback.response(hashMap);
            }

            public void onFailure(Exception exception) {
                hashMap.put("success", Boolean.valueOf(false));
                hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
                pluginCallback.response(hashMap);
            }
        });
    }
}
