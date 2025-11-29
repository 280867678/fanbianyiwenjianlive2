package com.gen.p031mh.webapp_extensions.plugins;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.utils.Logger;
import com.p048mh.webappStart.util.GsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.SystemMenuPlugin */
/* loaded from: classes7.dex */
public class SystemMenuPlugin extends Plugin {
    public SystemMenuPlugin() {
        super("system.menu");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1534i(str);
        Map map = (Map) GsonUtil.getInstance().fromJson(str, (Class<Object>) Map.class);
        HashMap hashMap = new HashMap();
        if (map == null || map.get("action") == null) {
            hashMap.put("success", false);
            pluginCallback.response(hashMap);
            return;
        }
        if (map.get("items") != null) {
            getWebViewFragment().setScriptMenuIcons((List) map.get("items"));
        }
        hashMap.put("success", true);
        pluginCallback.response(hashMap);
    }
}
