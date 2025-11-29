package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.utils.Logger;

/* loaded from: classes7.dex */
public class ClosePlugin extends Plugin {
    public ClosePlugin() {
        super("close");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.i("close");
        getWebViewFragment().close();
        pluginCallback.response(null);
    }
}
