package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;

/* loaded from: classes3.dex */
public class PickImagePlugin extends Plugin {
    public PickImagePlugin() {
        super("pickImage");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        ((BaseWebFragment) getWebViewFragment()).scanMedia(false, true, false, pluginCallback);
    }
}
