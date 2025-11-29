package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.NetWorkUtil;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class GetNetworkTypeImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(AopConstants.NETWORK_TYPE, NetWorkUtil.getCurrentNetworkType().toString());
        hashMap.put("success", true);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(hashMap);
    }
}
