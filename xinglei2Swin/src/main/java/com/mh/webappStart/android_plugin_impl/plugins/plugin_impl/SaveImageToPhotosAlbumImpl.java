package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ImagePathParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.ImgUtils;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

public class SaveImageToPhotosAlbumImpl extends BasePluginImpl<ImagePathParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ImagePathParamsBean imagePathParamsBean, PluginCallback pluginCallback) {
        String str = PlayRecord.FLOW_TAG_COMPLETE;
        String str2 = "success";
        Map hashMap = new HashMap();
        try {
            hashMap.put(str2, Boolean.valueOf(ImgUtils.copyFile2Gallery(WebApplication.getInstance().getApplication(), iWebFragmentController.realPath(imagePathParamsBean.getFilePath()))));
            hashMap.put(str, Boolean.valueOf(true));
            pluginCallback.response(hashMap);
        } catch (IWebFragmentController iWebFragmentController2) {
            iWebFragmentController2.printStackTrace();
            hashMap.put(str2, Boolean.valueOf(null));
            hashMap.put(str, Boolean.valueOf(true));
            pluginCallback.response(hashMap);
        }
    }
}
