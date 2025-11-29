package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

public class SetScreenBrightnessImpl extends BasePluginImpl<ScreenBrightnessParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ScreenBrightnessParamsBean screenBrightnessParamsBean, PluginCallback pluginCallback) {
        Map hashMap = new HashMap();
        MainHandler.getInstance().post(new SetScreenBrightnessImpl$1(this, iWebFragmentController, screenBrightnessParamsBean));
        iWebFragmentController = Boolean.valueOf(true);
        hashMap.put("success", iWebFragmentController);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, iWebFragmentController);
        pluginCallback.response(hashMap);
    }
}
