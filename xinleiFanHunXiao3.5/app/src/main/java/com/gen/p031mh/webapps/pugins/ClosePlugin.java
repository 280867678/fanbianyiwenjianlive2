package com.gen.p031mh.webapps.pugins;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.utils.Logger;

/* renamed from: com.gen.mh.webapps.pugins.ClosePlugin */
/* loaded from: classes7.dex */
public class ClosePlugin extends Plugin {
    public ClosePlugin() {
        super("close");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.m1534i("close");
        getWebViewFragment().close();
        pluginCallback.response(null);
    }
}
