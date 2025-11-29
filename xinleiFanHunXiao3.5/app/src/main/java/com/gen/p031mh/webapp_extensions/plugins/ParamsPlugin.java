package com.gen.p031mh.webapp_extensions.plugins;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.ParamsPlugin */
/* loaded from: classes7.dex */
public class ParamsPlugin extends Plugin {
    public ParamsPlugin() {
        super("params");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        HashMap hashMap = new HashMap();
        if (map != null) {
            HashMap initParams = getWebViewFragment().getInitParams();
            Logger.m1535e("params", initParams.toString());
            hashMap.put("success", true);
            hashMap.put("data", initParams);
            pluginCallback.response(hashMap);
            return;
        }
        hashMap.put("success", false);
        pluginCallback.response(hashMap);
    }
}
