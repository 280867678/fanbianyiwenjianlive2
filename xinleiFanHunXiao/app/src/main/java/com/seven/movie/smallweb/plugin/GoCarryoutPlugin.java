package com.seven.movie.smallweb.plugin;

import com.gen.mh.webapps.Plugin;
import com.google.gson.Gson;
import com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment;
import java.util.Map;
import timber.log.Timber;

/* loaded from: classes3.dex */
public class GoCarryoutPlugin extends Plugin {
    public GoCarryoutPlugin() {
        super("goCarryout");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Timber.w(getName() + " string======\n" + str, new Object[0]);
        ((BaseWebFragment) getWebViewFragment()).openUrl((String) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("action"));
    }
}
