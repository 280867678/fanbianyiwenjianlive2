package com.seven.movie.smallweb.plugin;

import com.common.use.util.StringUtils;
import com.gen.mh.webapps.Plugin;
import com.google.gson.Gson;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes3.dex */
public class PotatoUrlPlugin extends Plugin {
    public PotatoUrlPlugin() {
        super("potato");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.w(getName() + " string======\n" + str, new Object[0]);
        StringUtils.isNotEmpty((CharSequence) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("action"));
    }
}
