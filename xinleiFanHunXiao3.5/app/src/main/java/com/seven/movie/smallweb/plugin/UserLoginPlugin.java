package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.seven.movie.smallweb.mvp.p105ui.fragment.BaseWebFragment;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class UserLoginPlugin extends Plugin {
    public UserLoginPlugin() {
        super("userLogin");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
        ((BaseWebFragment) getWebViewFragment()).toLogin();
    }
}
