package com.seven.movie.smallweb.plugin;

import com.common.use.util.StringUtils;
import com.gen.p031mh.webapps.Plugin;
import com.google.gson.Gson;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class PotatoUrlPlugin extends Plugin {
    public PotatoUrlPlugin() {
        super("potato");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
        StringUtils.isNotEmpty((CharSequence) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("action"));
    }
}
