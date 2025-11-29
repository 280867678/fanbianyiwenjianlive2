package com.gen.mh.webapps.pugins;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.alipay.sdk.util.l;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.modules.AppData;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.SerializableUtils;
import com.google.gson.Gson;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class StoragePlugin extends Plugin {
    AppData appData;

    public StoragePlugin() {
        super("storage");
    }

    public void ready() {
        Logger.i("storageOnLoad");
        this.appData = AppData.fromAppID(new File(getWebViewFragment().getWorkPath()).getName());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(new File(getWebViewFragment().getWorkPath()).getName());
        stringBuilder.append("");
        stringBuilder.append(this.appData != null);
        Logger.i(stringBuilder.toString());
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i("StoragePlugin", str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = (String) map.get("action");
        boolean equals = "set".equals(str2);
        String str3 = "key";
        Boolean valueOf = Boolean.valueOf(true);
        String str4 = UriUtil.LOCAL_CONTENT_SCHEME;
        String str5 = "success";
        if (equals) {
            map = (Map) map.get(str4);
            str2 = (String) map.get(str3);
            str = map.get("value");
            if (!(str2 == null || str == null)) {
                this.appData.setStorageBlob(str2, str);
                this.appData.save();
            }
        } else if ("clear".equals(str2)) {
            str = (String) map.get(str3);
            if (str != null) {
                this.appData.clearStorageBlob(str);
                this.appData.save();
            } else {
                this.appData.clearStorageBlob();
                this.appData.save();
            }
        } else {
            equals = "get".equals(str2);
            String str6 = l.c;
            Map hashMap;
            if (equals) {
                str = (String) ((Map) map.get(str4)).get(str3);
                hashMap = new HashMap();
                str = this.appData.getStorageBlob(str);
                if (str == null) {
                    hashMap.put(str5, Boolean.valueOf(false));
                } else {
                    hashMap.put(str6, str);
                    hashMap.put(str5, valueOf);
                }
                pluginCallback.response(hashMap);
                return;
            }
            Object obj = null;
            if ("info".equals(str2)) {
                str = this.appData.getStorageBlobMap();
                if (str != null) {
                    obj = str.keySet();
                }
                hashMap = new HashMap();
                hashMap.put("keys", obj);
                String str7 = "currentSize";
                if (str != null) {
                    try {
                        hashMap.put(str7, Integer.valueOf(SerializableUtils.serializableMap(str).length / 1024));
                    } catch (String str8) {
                        str8.printStackTrace();
                    }
                } else {
                    hashMap.put(str7, Integer.valueOf(0));
                }
                hashMap.put("limitSize", Long.valueOf(10240));
                str8 = new HashMap();
                str8.put(str5, valueOf);
                str8.put("data", hashMap);
                pluginCallback.response(str8);
                return;
            }
            String str9 = "clipboard";
            if ("pasteboard.set".equals(str2)) {
                hashMap = new HashMap();
                if (map.containsKey(str4)) {
                    str8 = (String) map.get(str4);
                    if (getWebViewFragment().getContext() != null) {
                        ((ClipboardManager) getWebViewFragment().getContext().getSystemService(str9)).setPrimaryClip(ClipData.newPlainText(null, str8));
                        hashMap.put(str5, valueOf);
                    } else {
                        hashMap.put(str5, Boolean.valueOf(false));
                    }
                } else {
                    hashMap.put(str5, Boolean.valueOf(false));
                }
                pluginCallback.response(hashMap);
                return;
            } else if ("pasteboard.get".equals(str2) != null) {
                str8 = new HashMap();
                if (getWebViewFragment().getContext() != null) {
                    ClipboardManager clipboardManager = (ClipboardManager) getWebViewFragment().getContext().getSystemService(str9);
                    equals = clipboardManager.hasPrimaryClip();
                    if (equals) {
                        str8.put(str6, (String) clipboardManager.getPrimaryClip().getItemAt(0).getText());
                    }
                    str8.put(str5, Boolean.valueOf(equals));
                } else {
                    str8.put(str5, Boolean.valueOf(false));
                }
                pluginCallback.response(str8);
                return;
            }
        }
        str8 = new HashMap();
        str8.put(str5, valueOf);
        pluginCallback.response(str8);
    }
}
