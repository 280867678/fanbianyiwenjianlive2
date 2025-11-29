package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.VibrateParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.VibrateUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class VibrateImpl extends BasePluginImpl<VibrateParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, VibrateParamsBean vibrateParamsBean, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        VibrateUtil.vibrate(WebApplication.getInstance().getApplication(), vibrateParamsBean.getTimeMillis());
        hashMap.put("success", true);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(hashMap);
    }
}
