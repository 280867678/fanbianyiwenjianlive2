package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.google.gson.Gson;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;
import java.util.Map;

/* loaded from: classes3.dex */
public class DownloadImagePlugin extends Plugin {
    public DownloadImagePlugin() {
        super("downloadPicture");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        ((BaseWebFragment) getWebViewFragment()).downloadImage((String) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("url"));
    }
}
