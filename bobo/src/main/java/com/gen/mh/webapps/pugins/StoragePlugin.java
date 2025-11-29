package com.gen.mh.webapps.pugins;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.modules.AppData;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.SerializableUtils;
import com.google.gson.Gson;
import com.microsoft.appcenter.ingestion.models.CommonProperties;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class StoragePlugin extends Plugin {
    AppData appData;

    public StoragePlugin() {
        super("storage");
    }

    @Override // com.gen.mh.webapps.Plugin
    public void ready() {
        Logger.i("storageOnLoad");
        this.appData = AppData.fromAppID(new File(getWebViewFragment().getWorkPath()).getName());
        StringBuilder sb = new StringBuilder();
        sb.append(new File(getWebViewFragment().getWorkPath()).getName());
        sb.append("");
        sb.append(this.appData != null);
        Logger.i(sb.toString());
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        Set<String> set;
        Logger.i("StoragePlugin", str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("action");
        if ("set".equals(str2)) {
            Map map2 = (Map) map.get(UriUtil.LOCAL_CONTENT_SCHEME);
            String str3 = (String) map2.get(TransferTable.COLUMN_KEY);
            Object obj = map2.get(CommonProperties.VALUE);
            if (!(str3 == null || obj == null)) {
                this.appData.setStorageBlob(str3, obj);
                this.appData.save();
            }
        } else if ("clear".equals(str2)) {
            String str4 = (String) map.get(TransferTable.COLUMN_KEY);
            if (str4 != null) {
                this.appData.clearStorageBlob(str4);
                this.appData.save();
            } else {
                this.appData.clearStorageBlob();
                this.appData.save();
            }
        } else if ("get".equals(str2)) {
            HashMap hashMap = new HashMap();
            Object storageBlob = this.appData.getStorageBlob((String) ((Map) map.get(UriUtil.LOCAL_CONTENT_SCHEME)).get(TransferTable.COLUMN_KEY));
            if (storageBlob == null) {
                hashMap.put("success", false);
            } else {
                hashMap.put("result", storageBlob);
                hashMap.put("success", true);
            }
            pluginCallback.response(hashMap);
            return;
        } else if ("info".equals(str2)) {
            Map<String, Object> storageBlobMap = this.appData.getStorageBlobMap();
            if (storageBlobMap == null) {
                set = null;
            } else {
                set = storageBlobMap.keySet();
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("keys", set);
            if (storageBlobMap != null) {
                try {
                    hashMap2.put("currentSize", Integer.valueOf(SerializableUtils.serializableMap(storageBlobMap).length / 1024));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                hashMap2.put("currentSize", 0);
            }
            hashMap2.put("limitSize", 10240L);
            HashMap hashMap3 = new HashMap();
            hashMap3.put("success", true);
            hashMap3.put("data", hashMap2);
            pluginCallback.response(hashMap3);
            return;
        }
        HashMap hashMap4 = new HashMap();
        hashMap4.put("success", true);
        pluginCallback.response(hashMap4);
    }
}
