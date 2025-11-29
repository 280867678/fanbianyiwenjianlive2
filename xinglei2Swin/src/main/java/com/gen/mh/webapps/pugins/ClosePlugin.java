package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;

public class ClosePlugin extends Plugin {
    public ClosePlugin() {
        super("close");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i("close");
        getWebViewFragment().close();
        pluginCallback.response(null);
    }
}
