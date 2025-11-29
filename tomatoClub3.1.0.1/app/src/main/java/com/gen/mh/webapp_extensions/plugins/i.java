package com.gen.mh.webapp_extensions.plugins;

import android.util.Log;
import com.gen.mh.webapps.Plugin;

/* loaded from: classes.dex */
public class i extends Plugin {
    public i() {
        super("stupid");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.a aVar) {
        Log.e("stupid", "stupid");
    }
}
