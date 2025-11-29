package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class SetKeepScreenOnImpl extends BasePluginImpl<KeepScreenOnParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, KeepScreenOnParamsBean keepScreenOnParamsBean, PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new SetKeepScreenOnImpl$1(this, iWebFragmentController, keepScreenOnParamsBean));
        iWebFragmentController = new HashMap();
        keepScreenOnParamsBean = Boolean.valueOf(true);
        iWebFragmentController.put("success", keepScreenOnParamsBean);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, keepScreenOnParamsBean);
        pluginCallback.response(iWebFragmentController);
    }
}
