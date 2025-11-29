package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.MakePhoneCallParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class MakePhoneCallImpl extends BasePluginImpl<MakePhoneCallParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, MakePhoneCallParamsBean makePhoneCallParamsBean, PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new MakePhoneCallImpl$1(this, makePhoneCallParamsBean, iWebFragmentController));
        iWebFragmentController = new HashMap();
        makePhoneCallParamsBean = Boolean.valueOf(true);
        iWebFragmentController.put("success", makePhoneCallParamsBean);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, makePhoneCallParamsBean);
        pluginCallback.response(iWebFragmentController);
    }
}
