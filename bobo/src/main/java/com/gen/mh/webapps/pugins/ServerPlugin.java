package com.gen.mh.webapps.pugins;

import android.support.v4.app.NotificationCompat;
import com.RNFetchBlob.RNFetchBlobConst;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IServerWorker;
import com.gen.mh.webapps.server.worker.ServerWorker;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ServerPlugin extends Plugin {
    protected Map<String, IServerWorker> servers = new HashMap();

    public ServerPlugin() {
        super("server");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Logger.i(str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        if (!(map == null || map.get("action") == null)) {
            String str2 = (String) map.get("action");
            char c = 65535;
            if (str2.hashCode() == -690213213 && str2.equals("register")) {
                c = 0;
            }
            if (c == 0) {
                registerServer(map, pluginCallback);
                return;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", false);
        hashMap.put(NotificationCompat.CATEGORY_MESSAGE, "can not find the action");
        pluginCallback.response(hashMap);
    }

    /* access modifiers changed from: protected */
    public void registerServer(Map map, Plugin.PluginCallback pluginCallback) {
        if (!(map.get("src") == null || map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH) == null)) {
            try {
                String path = new URL((String) map.get("src")).getPath();
                File file = new File(getWebViewFragment().getWorkPath() + path);
                if (this.servers.containsKey(map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH))) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("success", false);
                    pluginCallback.response(hashMap);
                    return;
                }
                ServerWorker serverWorker = new ServerWorker(getWebViewFragment());
                if (file.exists()) {
                    serverWorker.start(file);
                }
                serverWorker.setProxyPath((String) map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH));
                this.servers.put((String) map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH), serverWorker);
                HashMap hashMap2 = new HashMap();
                hashMap2.put("success", true);
                pluginCallback.response(hashMap2);
                return;
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("success", false);
        pluginCallback.response(hashMap3);
    }

    @Override // com.gen.mh.webapps.Plugin
    public void unload() {
        super.unload();
        for (String str : this.servers.keySet()) {
            this.servers.get(str).destroyWorker();
        }
    }

    public NanoHTTPD.Response handleServer(String str, NanoHTTPD.IHTTPSession iHTTPSession, String str2) {
        String uri = iHTTPSession.getUri();
        for (String str3 : this.servers.keySet()) {
            IServerWorker iServerWorker = this.servers.get(str3);
            HashMap hashMap = new HashMap();
            hashMap.put("mimeType", str2);
            if (iServerWorker.checkHandle(uri, hashMap)) {
                return iServerWorker.startProxy(str, iHTTPSession, hashMap);
            }
        }
        return null;
    }
}
