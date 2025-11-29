package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.NetWorkUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;

public class GetNetworkTypeImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, PluginCallback pluginCallback) {
        iWebFragmentController = new HashMap();
        iWebFragmentController.put(AopConstants.NETWORK_TYPE, NetWorkUtil.getCurrentNetworkType().toString());
        str = Boolean.valueOf(true);
        iWebFragmentController.put("success", str);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, str);
        pluginCallback.response(iWebFragmentController);
    }
}
