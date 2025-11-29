package com.gen.p060mh.webapp_extensions.plugins;

import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.ParamsPlugin */
public class ParamsPlugin extends Plugin {
    public ParamsPlugin() {
        super("params");
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        HashMap hashMap = new HashMap();
        if (map != null) {
            HashMap initParams = getWebViewFragment().getInitParams();
            Logger.m1710e("params", initParams.toString());
            hashMap.put("success", true);
            hashMap.put("data", initParams);
            pluginCallback.response(hashMap);
            return;
        }
        hashMap.put("success", false);
        pluginCallback.response(hashMap);
    }
}
