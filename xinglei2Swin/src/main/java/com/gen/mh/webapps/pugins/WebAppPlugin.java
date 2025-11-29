package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.WebAppCallBack;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import java.util.Map;

public class WebAppPlugin extends Plugin {
    WebAppCallBack appCallBack;

    public WebAppPlugin(WebAppCallBack webAppCallBack) {
        super("web.app");
        this.appCallBack = webAppCallBack;
    }

    public void process(String str, PluginCallback pluginCallback) {
        String str2 = "action";
        Logger.e(Application.process, str);
        try {
            Map map = (Map) new Gson().fromJson(str, Map.class);
            if (map != null && map.get(str2) != null) {
                WebAppPlugin.class.getDeclaredMethod(map.get(str2).toString(), new Class[]{Map.class, PluginCallback.class}).invoke(this, new Object[]{map, pluginCallback});
            }
        } catch (String str3) {
            str3.printStackTrace();
        }
    }
}
