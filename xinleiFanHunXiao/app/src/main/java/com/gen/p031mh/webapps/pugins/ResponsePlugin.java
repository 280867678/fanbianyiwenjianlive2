package com.gen.p031mh.webapps.pugins;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.JSResponseListener;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.ResponsePlugin */
/* loaded from: classes7.dex */
public class ResponsePlugin extends Plugin {
    private HashMap<String, JSResponseListener> responseListeners = new HashMap<>();

    public HashMap<String, JSResponseListener> getResponseListeners() {
        return this.responseListeners;
    }

    public ResponsePlugin() {
        super("response");
    }

    @Override // com.gen.p031mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("id");
        if (this.responseListeners.containsKey(str2)) {
            JSResponseListener jSResponseListener = this.responseListeners.get(str2);
            if (map.containsKey("res")) {
                jSResponseListener.onResponse(map.get("res"));
            } else {
                jSResponseListener.onResponse(null);
            }
        }
        pluginCallback.response(null);
    }
}
