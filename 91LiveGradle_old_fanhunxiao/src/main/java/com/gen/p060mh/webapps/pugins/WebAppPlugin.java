package com.gen.p060mh.webapps.pugins;

import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.WebAppCallBack;
import com.gen.p060mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.WebAppPlugin */
public class WebAppPlugin extends Plugin {
    public WebAppPlugin(WebAppCallBack webAppCallBack) {
        super("web.app");
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1710e("process", str);
        try {
            Map map = (Map) new Gson().fromJson(str, Map.class);
            if (map != null && map.get("action") != null) {
                WebAppPlugin.class.getDeclaredMethod(map.get("action").toString(), Map.class, Plugin.PluginCallback.class).invoke(this, map, pluginCallback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
