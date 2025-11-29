package com.gen.mh.webapp_extensions.plugins;

import android.util.Log;
import com.gen.mh.webapps.Plugin;

/* loaded from: classes7.dex */
public class StupidPlugin extends Plugin {
    public StupidPlugin() {
        super("stupid");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Log.e("stupid", "stupid");
    }
}
