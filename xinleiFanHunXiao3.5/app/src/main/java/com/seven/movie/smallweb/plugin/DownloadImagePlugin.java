package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.google.gson.Gson;
import com.seven.movie.smallweb.mvp.p105ui.fragment.BaseWebFragment;
import java.util.Map;

/* loaded from: classes4.dex */
public class DownloadImagePlugin extends Plugin {
    public DownloadImagePlugin() {
        super("downloadPicture");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        ((BaseWebFragment) getWebViewFragment()).downloadImage((String) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("url"));
    }
}
