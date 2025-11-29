package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base;

import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.Map;

public abstract class BasePluginImpl<T> {
    protected final String TAG = getClass().getSimpleName();
    protected Executor executor;

    public abstract void action(IWebFragmentController iWebFragmentController, T t, PluginCallback pluginCallback) throws Exception;

    public void setExecutor(Executor executor) {
        this.executor = executor;
    }

    public void responseSuccess(PluginCallback pluginCallback) {
        Map hashMap = new HashMap();
        Boolean valueOf = Boolean.valueOf(true);
        hashMap.put("success", valueOf);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        pluginCallback.response(hashMap);
    }

    public void responseSuccess(PluginCallback pluginCallback, Map map) {
        Boolean valueOf = Boolean.valueOf(true);
        map.put("success", valueOf);
        map.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        pluginCallback.response(map);
    }

    public void responseFailure(PluginCallback pluginCallback) {
        Map hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(false));
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
        pluginCallback.response(hashMap);
    }

    public void responseFailure(PluginCallback pluginCallback, Map map) {
        map.clear();
        map.put("success", Boolean.valueOf(false));
        map.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
        pluginCallback.response(map);
    }
}
