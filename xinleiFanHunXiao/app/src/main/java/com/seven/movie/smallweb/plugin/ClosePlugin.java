package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import timber.log.Timber;

/* loaded from: classes3.dex */
public class ClosePlugin extends Plugin {
    public ClosePlugin() {
        super("close");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.w(getName() + " string======\n" + str, new Object[0]);
        getWebViewFragment().getActivity().finish();
    }
}
