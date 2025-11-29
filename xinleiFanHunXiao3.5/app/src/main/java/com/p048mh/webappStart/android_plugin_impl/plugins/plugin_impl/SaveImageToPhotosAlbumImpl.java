package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p031mh.webapp_extensions.WebApplication;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.beans.ImagePathParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p048mh.webappStart.util.ImgUtils;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SaveImageToPhotosAlbumImpl */
/* loaded from: classes8.dex */
public class SaveImageToPhotosAlbumImpl extends BasePluginImpl<ImagePathParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ImagePathParamsBean imagePathParamsBean, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("success", Boolean.valueOf(ImgUtils.copyFile2Gallery(WebApplication.getInstance().getApplication(), iWebFragmentController.realPath(imagePathParamsBean.getFilePath()))));
            hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
            pluginCallback.response(hashMap);
        } catch (Exception e) {
            e.printStackTrace();
            hashMap.put("success", false);
            hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
            pluginCallback.response(hashMap);
        }
    }
}
