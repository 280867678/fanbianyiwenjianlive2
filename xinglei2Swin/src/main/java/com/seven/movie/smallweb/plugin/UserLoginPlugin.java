package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;
import timber.log.Timber;

public class UserLoginPlugin extends Plugin {
    public UserLoginPlugin() {
        super("userLogin");
    }

    public void process(String str, PluginCallback pluginCallback) {
        pluginCallback = new StringBuilder();
        pluginCallback.append(getName());
        pluginCallback.append(" string======\n");
        pluginCallback.append(str);
        Timber.w(pluginCallback.toString(), new Object[null]);
        ((BaseWebFragment) getWebViewFragment()).toLogin();
    }
}
