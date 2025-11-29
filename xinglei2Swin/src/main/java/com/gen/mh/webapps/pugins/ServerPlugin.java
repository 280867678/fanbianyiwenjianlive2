package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IServerWorker;
import com.gen.mh.webapps.server.worker.ServerWorker;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import fi.iki.elonen.NanoHTTPD.IHTTPSession;
import fi.iki.elonen.NanoHTTPD.Response;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ServerPlugin extends Plugin {
    protected Map<String, IServerWorker> servers = new HashMap();

    public ServerPlugin() {
        super("server");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i(str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        if (map != null) {
            String str2 = "action";
            if (map.get(str2) != null) {
                str2 = (String) map.get(str2);
                Object obj = -1;
                if (str2.hashCode() == -690213213) {
                    if (str2.equals("register")) {
                        obj = null;
                    }
                }
                if (obj == null) {
                    registerServer(map, pluginCallback);
                    return;
                }
            }
        }
        str = new HashMap();
        str.put("success", Boolean.valueOf(false));
        str.put("msg", "can not find the action");
        pluginCallback.response(str);
    }

    protected void registerServer(Map map, PluginCallback pluginCallback) {
        String str = "src";
        Object obj = map.get(str);
        Boolean valueOf = Boolean.valueOf(false);
        String str2 = "success";
        if (obj != null) {
            String str3 = "path";
            if (map.get(str3) != null) {
                try {
                    str = new URL((String) map.get(str)).getPath();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(getWebViewFragment().getWorkPath());
                    stringBuilder.append(str);
                    File file = new File(stringBuilder.toString());
                    if (this.servers.containsKey(map.get(str3))) {
                        map = new HashMap();
                        map.put(str2, valueOf);
                        map.put("msg", "the path of the server is exist");
                        pluginCallback.response(map);
                        return;
                    }
                    IServerWorker serverWorker = new ServerWorker(getWebViewFragment());
                    if (file.exists()) {
                        serverWorker.start(file);
                    }
                    serverWorker.setProxyPath((String) map.get(str3));
                    this.servers.put((String) map.get(str3), serverWorker);
                    map = new HashMap();
                    map.put(str2, Boolean.valueOf(true));
                    pluginCallback.response(map);
                    return;
                } catch (Map map2) {
                    map2.printStackTrace();
                }
            }
        }
        map2 = new HashMap();
        map2.put(str2, valueOf);
        pluginCallback.response(map2);
    }

    public void unload() {
        super.unload();
        for (Object obj : this.servers.keySet()) {
            ((IServerWorker) this.servers.get(obj)).destroyWorker();
        }
    }

    public Response handleServer(String str, IHTTPSession iHTTPSession, String str2) {
        String uri = iHTTPSession.getUri();
        for (Object obj : this.servers.keySet()) {
            IServerWorker iServerWorker = (IServerWorker) this.servers.get(obj);
            Map hashMap = new HashMap();
            hashMap.put("mimeType", str2);
            if (iServerWorker.checkHandle(uri, hashMap)) {
                return iServerWorker.startProxy(str, iHTTPSession, hashMap);
            }
        }
        return null;
    }
}
