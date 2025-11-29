package com.gen.p060mh.webapps.pugins;

import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.utils.Logger;

/* renamed from: com.gen.mh.webapps.pugins.ClosePlugin */
public class ClosePlugin extends Plugin {
    public ClosePlugin() {
        super(MainFragment.CLOSE_EVENT);
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1711i(MainFragment.CLOSE_EVENT);
        getWebViewFragment().close();
        pluginCallback.response(null);
    }
}
