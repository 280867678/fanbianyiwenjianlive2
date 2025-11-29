package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;
import java.util.Map;
import timber.log.Timber;

public class GoCarryoutPlugin extends Plugin {
    public GoCarryoutPlugin() {
        super("goCarryout");
    }

    public void process(String str, PluginCallback pluginCallback) {
        pluginCallback = new StringBuilder();
        pluginCallback.append(getName());
        pluginCallback.append(" string======\n");
        pluginCallback.append(str);
        Timber.w(pluginCallback.toString(), new Object[0]);
        ((BaseWebFragment) getWebViewFragment()).openUrl((String) ((Map) new Gson().fromJson(str, Map.class)).get("action"));
    }
}
