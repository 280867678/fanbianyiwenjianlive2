package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.util.GsonUtil;
import com.tomatolive.library.utils.LogConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class SystemMenuPlugin extends Plugin {
    public SystemMenuPlugin() {
        super("system.menu");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.i(str);
        Map map = (Map) GsonUtil.getInstance().fromJson(str, (Class<Object>) Map.class);
        HashMap hashMap = new HashMap();
        if (map == null || map.get(LogConstants.FOLLOW_OPERATION_TYPE) == null) {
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
