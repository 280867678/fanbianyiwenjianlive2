package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl */
/* loaded from: classes7.dex */
public abstract class BasePluginImpl<T> {
    protected final String TAG = getClass().getSimpleName();
    protected Plugin.Executor executor;

    public abstract void action(IWebFragmentController iWebFragmentController, T t, Plugin.PluginCallback pluginCallback) throws Exception;

    public void setExecutor(Plugin.Executor executor) {
        this.executor = executor;
    }

    public void responseSuccess(Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(hashMap);
    }

    public void responseSuccess(Plugin.PluginCallback pluginCallback, Map map) {
        map.put("success", true);
        map.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(map);
    }

    public void responseFailure(Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("success", false);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(hashMap);
    }

    public void responseFailure(Plugin.PluginCallback pluginCallback, Map map) {
        map.clear();
        map.put("success", false);
        map.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(map);
    }
}
