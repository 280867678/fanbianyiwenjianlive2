package com.gen.p031mh.webapps.pugins;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.WebAppCallBack;
import com.gen.p031mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.WebAppPlugin */
/* loaded from: classes7.dex */
public class WebAppPlugin extends Plugin {
    WebAppCallBack appCallBack;

    public WebAppPlugin(WebAppCallBack webAppCallBack) {
        super("web.app");
        this.appCallBack = webAppCallBack;
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1662e(NodeValue.Application.process, str);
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
