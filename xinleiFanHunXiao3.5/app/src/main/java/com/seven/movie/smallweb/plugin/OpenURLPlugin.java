package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class OpenURLPlugin extends Plugin {
    public OpenURLPlugin() {
        super("openURL");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
    }
}
