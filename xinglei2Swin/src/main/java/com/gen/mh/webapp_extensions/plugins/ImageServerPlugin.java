package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapp_extensions.server.ImageServer;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IServerWorker;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.server.worker.ServerWorker;
import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ImageServerPlugin extends ServerPlugin {
    protected void registerServer(Map map, PluginCallback pluginCallback) {
        String str = "src";
        Object obj = map.get(str);
        String str2 = "the path of the server is exist";
        String str3 = "msg";
        Boolean valueOf = Boolean.valueOf(true);
        Boolean valueOf2 = Boolean.valueOf(false);
        String str4 = "success";
        String str5 = "path";
        if (obj != null && map.get(str5) != null) {
            try {
                str = new URL((String) map.get(str)).getPath();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(getWebViewFragment().getWorkPath());
                stringBuilder.append(str);
                File file = new File(stringBuilder.toString());
                if (this.servers.containsKey(map.get(str5))) {
                    map = new HashMap();
                    map.put(str4, valueOf2);
                    map.put(str3, str2);
                    pluginCallback.response(map);
                    return;
                }
                IServerWorker serverWorker = new ServerWorker(getWebViewFragment());
                if (file.exists()) {
                    serverWorker.start(file);
                }
                serverWorker.setProxyPath((String) map.get(str5));
                this.servers.put((String) map.get(str5), serverWorker);
                map = new HashMap();
                map.put(str4, valueOf);
                pluginCallback.response(map);
                return;
            } catch (Map map2) {
                map2.printStackTrace();
            }
        } else if (map2.get(str5) != null) {
            str = "key";
            if (map2.get(str) != null) {
                str = map2.get(str).toString();
                String obj2 = map2.get(str5).toString();
                if (this.servers.containsKey(obj2)) {
                    map2 = new HashMap();
                    map2.put(str4, valueOf2);
                    map2.put(str3, str2);
                    pluginCallback.response(map2);
                    return;
                }
                IServerWorker imageServer = new ImageServer(getWebViewFragment());
                imageServer.setProxyPath(obj2);
                imageServer.setServerType(str);
                this.servers.put((String) map2.get(str5), imageServer);
                map2 = new HashMap();
                map2.put(str4, valueOf);
                pluginCallback.response(map2);
                return;
            }
        }
        map2 = new HashMap();
        map2.put(str4, valueOf2);
        pluginCallback.response(map2);
    }
}
