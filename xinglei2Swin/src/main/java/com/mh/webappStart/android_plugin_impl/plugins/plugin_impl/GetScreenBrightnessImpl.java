package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.GlobalMagicJavaUtil;
import java.util.HashMap;

public class GetScreenBrightnessImpl extends BasePluginImpl<ScreenBrightnessParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ScreenBrightnessParamsBean screenBrightnessParamsBean, PluginCallback pluginCallback) {
        screenBrightnessParamsBean = new HashMap();
        screenBrightnessParamsBean.put("value", Float.valueOf(GlobalMagicJavaUtil.getWindowBrightnessForWx(iWebFragmentController.getActivity())));
        screenBrightnessParamsBean.put("success", Boolean.valueOf(true));
        pluginCallback.response(screenBrightnessParamsBean);
    }
}
