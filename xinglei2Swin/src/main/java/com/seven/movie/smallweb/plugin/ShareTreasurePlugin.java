package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import java.util.Map;
import timber.log.Timber;

public class ShareTreasurePlugin extends Plugin {
    public ShareTreasurePlugin() {
        super("shareTreasure");
    }

    public void process(String str, PluginCallback pluginCallback) {
        pluginCallback = new StringBuilder();
        pluginCallback.append(getName());
        pluginCallback.append(" string======\n");
        pluginCallback.append(str);
        Timber.w(pluginCallback.toString(), new Object[0]);
        Map map = (Map) new Gson().fromJson(str, Map.class);
    }
}
