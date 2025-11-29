package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p048mh.webappStart.util.GlobalMagicJavaUtil;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetScreenBrightnessImpl */
/* loaded from: classes8.dex */
public class GetScreenBrightnessImpl extends BasePluginImpl<ScreenBrightnessParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ScreenBrightnessParamsBean screenBrightnessParamsBean, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("value", Float.valueOf(GlobalMagicJavaUtil.getWindowBrightnessForWx(iWebFragmentController.getActivity())));
        hashMap.put("success", true);
        pluginCallback.response(hashMap);
    }
}
