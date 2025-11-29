package com.gen.mh.webapps.pugins;

import com.facebook.common.util.UriUtil;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.JSResponseListener;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

public class ResponsePlugin extends Plugin {
    private HashMap<String, JSResponseListener> responseListeners = new HashMap<>();

    public HashMap<String, JSResponseListener> getResponseListeners() {
        return this.responseListeners;
    }

    public ResponsePlugin() {
        super("response");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("id");
        if (this.responseListeners.containsKey(str2)) {
            JSResponseListener jSResponseListener = this.responseListeners.get(str2);
            if (map.containsKey(UriUtil.LOCAL_RESOURCE_SCHEME)) {
                jSResponseListener.onResponse(map.get(UriUtil.LOCAL_RESOURCE_SCHEME));
            } else {
                jSResponseListener.onResponse(null);
            }
        }
        pluginCallback.response(null);
    }
}
