package com.gen.p060mh.webapp_extensions.plugins;

import android.util.Log;
import com.gen.p060mh.webapps.Plugin;

/* renamed from: com.gen.mh.webapp_extensions.plugins.StupidPlugin */
public class StupidPlugin extends Plugin {
    public StupidPlugin() {
        super("stupid");
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Log.e("stupid", "stupid");
    }
}
