package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.VibrateParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.VibrateUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class VibrateImpl extends BasePluginImpl<VibrateParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, VibrateParamsBean vibrateParamsBean, PluginCallback pluginCallback) {
        iWebFragmentController = new HashMap();
        VibrateUtil.vibrate(WebApplication.getInstance().getApplication(), (long) vibrateParamsBean.getTimeMillis());
        vibrateParamsBean = Boolean.valueOf(true);
        iWebFragmentController.put("success", vibrateParamsBean);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, vibrateParamsBean);
        pluginCallback.response(iWebFragmentController);
    }
}
