package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import timber.log.Timber;

/* loaded from: classes3.dex */
public class ProMarkPlugin extends Plugin {
    public ProMarkPlugin() {
        super("proMark");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.w(getName() + " string======\n" + str, new Object[0]);
    }
}
