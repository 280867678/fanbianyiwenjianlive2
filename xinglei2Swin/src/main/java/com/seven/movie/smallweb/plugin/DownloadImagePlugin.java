package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;
import java.util.Map;

public class DownloadImagePlugin extends Plugin {
    public DownloadImagePlugin() {
        super("downloadPicture");
    }

    public void process(String str, PluginCallback pluginCallback) {
        ((BaseWebFragment) getWebViewFragment()).downloadImage((String) ((Map) new Gson().fromJson(str, Map.class)).get("url"));
    }
}
