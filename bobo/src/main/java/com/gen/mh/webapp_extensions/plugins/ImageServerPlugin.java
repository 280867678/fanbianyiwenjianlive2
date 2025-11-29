package com.gen.mh.webapp_extensions.plugins;

import com.RNFetchBlob.RNFetchBlobConst;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.gen.mh.webapp_extensions.server.ImageServer;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.pugins.ServerPlugin;
import com.gen.mh.webapps.server.worker.ServerWorker;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ImageServerPlugin extends ServerPlugin {
    /* access modifiers changed from: protected */
    @Override // com.gen.mh.webapps.pugins.ServerPlugin
    public void registerServer(Map map, Plugin.PluginCallback pluginCallback) {
        if (map.get("src") != null && map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH) != null) {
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
        } else if (!(map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH) == null || map.get(TransferTable.COLUMN_KEY) == null)) {
            String obj = map.get(TransferTable.COLUMN_KEY).toString();
            String obj2 = map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH).toString();
            if (this.servers.containsKey(obj2)) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put("success", false);
                pluginCallback.response(hashMap3);
                return;
            }
            ImageServer imageServer = new ImageServer(getWebViewFragment());
            imageServer.setProxyPath(obj2);
            imageServer.setServerType(obj);
            this.servers.put((String) map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH), imageServer);
            HashMap hashMap4 = new HashMap();
            hashMap4.put("success", true);
            pluginCallback.response(hashMap4);
            return;
        }
        HashMap hashMap5 = new HashMap();
        hashMap5.put("success", false);
        pluginCallback.response(hashMap5);
    }
}
