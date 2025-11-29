package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.util.GsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SystemMenuPlugin extends Plugin {
    public SystemMenuPlugin() {
        super("system.menu");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i(str);
        Map map = (Map) GsonUtil.getInstance().fromJson(str, Map.class);
        Map hashMap = new HashMap();
        String str2 = "success";
        if (map == null || map.get("action") == null) {
            hashMap.put(str2, Boolean.valueOf(null));
            pluginCallback.response(hashMap);
            return;
        }
        String str3 = "items";
        if (map.get(str3) != null) {
            getWebViewFragment().setScriptMenuIcons((List) map.get(str3));
        }
        hashMap.put(str2, Boolean.valueOf(true));
        pluginCallback.response(hashMap);
    }
}
