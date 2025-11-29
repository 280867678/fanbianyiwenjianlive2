package com.gen.p172mh.webapps.pugins;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.modules.AppData;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.SerializableUtils;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.gen.mh.webapps.pugins.i */
/* loaded from: classes4.dex */
public class C5770i extends Plugin {

    /* renamed from: a */
    AppData f16796a;

    public C5770i() {
        super("storage");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void ready() {
        Logger.m51441i("storageOnLoad");
        this.f16796a = AppData.fromAppID(new File(getWebViewFragment().getWorkPath()).getName());
        StringBuilder sb = new StringBuilder();
        sb.append(new File(getWebViewFragment().getWorkPath()).getName());
        sb.append("");
        sb.append(this.f16796a != null);
        Logger.m51441i(sb.toString());
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51440i("StoragePlugin", str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("action");
        if ("set".equals(str2)) {
            Map map2 = (Map) map.get(C16398a.f51310e);
            String str3 = (String) map2.get(TransferTable.f7663g);
            Object obj = map2.get("value");
            if (!(str3 == null || obj == null)) {
                this.f16796a.setStorageBlob(str3, obj);
                this.f16796a.save();
            }
        } else if ("clear".equals(str2)) {
            String str4 = (String) map.get(TransferTable.f7663g);
            if (str4 != null) {
                this.f16796a.clearStorageBlob(str4);
                this.f16796a.save();
            } else {
                this.f16796a.clearStorageBlob();
                this.f16796a.save();
            }
        } else if ("get".equals(str2)) {
            HashMap hashMap = new HashMap();
            Object storageBlob = this.f16796a.getStorageBlob((String) ((Map) map.get(C16398a.f51310e)).get(TransferTable.f7663g));
            if (storageBlob == null) {
                hashMap.put(C16398a.f51290X, false);
            } else {
                hashMap.put("result", storageBlob);
                hashMap.put(C16398a.f51290X, true);
            }
            bVar.response(hashMap);
            return;
        } else if ("info".equals(str2)) {
            Map<String, Object> storageBlobMap = this.f16796a.getStorageBlobMap();
            Set<String> keySet = storageBlobMap == null ? null : storageBlobMap.keySet();
            HashMap hashMap2 = new HashMap();
            hashMap2.put("keys", keySet);
            try {
                if (storageBlobMap != null) {
                    hashMap2.put("currentSize", Integer.valueOf(SerializableUtils.serializableMap(storageBlobMap).length / 1024));
                } else {
                    hashMap2.put("currentSize", 0);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            hashMap2.put("limitSize", 10240L);
            HashMap hashMap3 = new HashMap();
            hashMap3.put(C16398a.f51290X, true);
            hashMap3.put("data", hashMap2);
            bVar.response(hashMap3);
            return;
        }
        HashMap hashMap4 = new HashMap();
        hashMap4.put(C16398a.f51290X, true);
        bVar.response(hashMap4);
    }
}
