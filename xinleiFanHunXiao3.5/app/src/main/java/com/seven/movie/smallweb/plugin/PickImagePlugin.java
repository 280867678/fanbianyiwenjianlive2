package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.seven.movie.smallweb.mvp.p105ui.fragment.BaseWebFragment;

/* loaded from: classes4.dex */
public class PickImagePlugin extends Plugin {
    public PickImagePlugin() {
        super("pickImage");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        ((BaseWebFragment) getWebViewFragment()).scanMedia(false, true, false, pluginCallback);
    }
}
