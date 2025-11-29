package com.gen.mh.webapp_extensions.plugins;

import android.util.Log;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;

public class StupidPlugin extends Plugin {
    public StupidPlugin() {
        super("stupid");
    }

    public void process(String str, PluginCallback pluginCallback) {
        str = "stupid";
        Log.e(str, str);
    }
}
