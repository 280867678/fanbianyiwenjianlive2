package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;

public class PickImagePlugin extends Plugin {
    public PickImagePlugin() {
        super("pickImage");
    }

    public void process(String str, PluginCallback pluginCallback) {
        ((BaseWebFragment) getWebViewFragment()).scanMedia(false, true, false, pluginCallback);
    }
}
