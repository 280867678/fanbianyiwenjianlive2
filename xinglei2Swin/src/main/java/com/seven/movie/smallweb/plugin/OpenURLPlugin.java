package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import timber.log.Timber;

public class OpenURLPlugin extends Plugin {
    public OpenURLPlugin() {
        super("openURL");
    }

    public void process(String str, PluginCallback pluginCallback) {
        pluginCallback = new StringBuilder();
        pluginCallback.append(getName());
        pluginCallback.append(" string======\n");
        pluginCallback.append(str);
        Timber.w(pluginCallback.toString(), new Object[null]);
    }
}
