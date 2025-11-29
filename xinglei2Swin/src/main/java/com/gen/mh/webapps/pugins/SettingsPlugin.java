package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import java.util.HashMap;

public class SettingsPlugin extends Plugin {
    public SettingsPlugin() {
        super("getSetting");
    }

    public void process(String str, PluginCallback pluginCallback) {
        str = new HashMap();
        Boolean valueOf = Boolean.valueOf(true);
        str.put("scope.userInfo", valueOf);
        Boolean valueOf2 = Boolean.valueOf(false);
        str.put("scope.invoice", valueOf2);
        str.put("scope.invoiceTitle", valueOf2);
        str.put("scope.werun", valueOf2);
        str.put("scope.userLocation", valueOf);
        str.put("scope.address", valueOf);
        str.put("scope.record", valueOf);
        str.put("scope.writePhotosAlbum", valueOf);
        str.put("scope.camera", valueOf);
        HashMap hashMap = new HashMap();
        hashMap.put("authSetting", str);
        pluginCallback.response(hashMap);
    }
}
