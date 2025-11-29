package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ImagePathParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8249h;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SaveImageToPhotosAlbumImpl */
/* loaded from: classes4.dex */
public class SaveImageToPhotosAlbumImpl extends BasePluginImpl<ImagePathParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ImagePathParamsBean imagePathParamsBean, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(C16398a.f51290X, Boolean.valueOf(C8249h.m43342a(WebApplication.getInstance().getApplication(), iWebFragmentController.realPath(imagePathParamsBean.getFilePath()))));
            hashMap.put("complete", true);
            bVar.response(hashMap);
        } catch (Exception e) {
            e.printStackTrace();
            hashMap.put(C16398a.f51290X, false);
            hashMap.put("complete", true);
            bVar.response(hashMap);
        }
    }
}
