package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.WebAppCallBack;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue;
import java.util.Map;

/* loaded from: classes7.dex */
public class WebAppPlugin extends Plugin {
    WebAppCallBack appCallBack;

    public WebAppPlugin(WebAppCallBack webAppCallBack) {
        super("web.app");
        this.appCallBack = webAppCallBack;
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.e(NodeValue.Application.process, str);
        try {
            Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
            if (map != null && map.get("action") != null) {
                WebAppPlugin.class.getDeclaredMethod(map.get("action").toString(), Map.class, Plugin.PluginCallback.class).invoke(this, map, pluginCallback);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
