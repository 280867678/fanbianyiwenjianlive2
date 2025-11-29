package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class ClosePlugin extends Plugin {
    public ClosePlugin() {
        super("close");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
        getWebViewFragment().getActivity().finish();
    }
}
