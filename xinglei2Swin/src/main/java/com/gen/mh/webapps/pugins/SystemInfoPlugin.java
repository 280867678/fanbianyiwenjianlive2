package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Utils;
import java.util.Map;

public class SystemInfoPlugin extends Plugin {
    Map settingMap;

    public SystemInfoPlugin() {
        super("systeminfo");
    }

    public void process(String str, PluginCallback pluginCallback) {
        if (this.settingMap == null) {
            this.settingMap = Utils.launchSettings(getWebViewFragment().getActivity(), null);
        }
        pluginCallback.response(this.settingMap);
    }

    public void unload() {
        super.unload();
        if (this.settingMap != null) {
            this.settingMap = null;
        }
    }
}
