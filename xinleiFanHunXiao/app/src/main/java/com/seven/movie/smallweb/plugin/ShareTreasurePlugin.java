package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.google.gson.Gson;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes3.dex */
public class ShareTreasurePlugin extends Plugin {
    public ShareTreasurePlugin() {
        super("shareTreasure");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.w(getName() + " string======\n" + str, new Object[0]);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
    }
}
