package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class ParamsPlugin extends Plugin {
    public ParamsPlugin() {
        super("params");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        Map hashMap = new HashMap();
        String str2 = "success";
        if (map != null) {
            str = getWebViewFragment().getInitParams();
            Logger.e("params", str.toString());
            hashMap.put(str2, Boolean.valueOf(true));
            hashMap.put("data", str);
            pluginCallback.response(hashMap);
            return;
        }
        hashMap.put(str2, Boolean.valueOf(null));
        pluginCallback.response(hashMap);
    }
}
