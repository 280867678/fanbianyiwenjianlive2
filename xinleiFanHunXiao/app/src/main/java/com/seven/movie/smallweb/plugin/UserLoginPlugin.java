package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;
import timber.log.Timber;

/* loaded from: classes3.dex */
public class UserLoginPlugin extends Plugin {
    public UserLoginPlugin() {
        super("userLogin");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.w(getName() + " string======\n" + str, new Object[0]);
        ((BaseWebFragment) getWebViewFragment()).toLogin();
    }
}
