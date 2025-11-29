package com.seven.movie.smallweb.plugin;

import com.gen.p031mh.webapps.Plugin;
import com.google.gson.Gson;
import com.seven.movie.smallweb.mvp.p105ui.fragment.BaseWebFragment;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class GoCarryoutPlugin extends Plugin {
    public GoCarryoutPlugin() {
        super("goCarryout");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.m27w(getName() + " string======\n" + str, new Object[0]);
        ((BaseWebFragment) getWebViewFragment()).openUrl((String) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("action"));
    }
}
