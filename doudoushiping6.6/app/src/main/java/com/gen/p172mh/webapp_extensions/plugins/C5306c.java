package com.gen.p172mh.webapp_extensions.plugins;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapp_extensions.p174b.C5237a;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.pugins.C5768g;
import com.gen.p172mh.webapps.server.worker.ServerWorker;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.c */
/* loaded from: classes4.dex */
public class C5306c extends C5768g {
    @Override // com.gen.p172mh.webapps.pugins.C5768g
    /* renamed from: a */
    protected void mo51480a(Map map, Plugin.AbstractC5681b bVar) {
        if (map.get("src") != null && map.get("path") != null) {
            try {
                String path = new URL((String) map.get("src")).getPath();
                File file = new File(getWebViewFragment().getWorkPath() + path);
                if (this.f16795a.containsKey(map.get("path"))) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(C16398a.f51290X, false);
                    bVar.response(hashMap);
                    return;
                }
                ServerWorker serverWorker = new ServerWorker(getWebViewFragment());
                if (file.exists()) {
                    serverWorker.start(file);
                }
                serverWorker.setProxyPath((String) map.get("path"));
                this.f16795a.put((String) map.get("path"), serverWorker);
                HashMap hashMap2 = new HashMap();
                hashMap2.put(C16398a.f51290X, true);
                bVar.response(hashMap2);
                return;
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        } else if (!(map.get("path") == null || map.get(TransferTable.f7663g) == null)) {
            String obj = map.get(TransferTable.f7663g).toString();
            String obj2 = map.get("path").toString();
            if (this.f16795a.containsKey(obj2)) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put(C16398a.f51290X, false);
                bVar.response(hashMap3);
                return;
            }
            C5237a aVar = new C5237a(getWebViewFragment());
            aVar.setProxyPath(obj2);
            aVar.setServerType(obj);
            this.f16795a.put((String) map.get("path"), aVar);
            HashMap hashMap4 = new HashMap();
            hashMap4.put(C16398a.f51290X, true);
            bVar.response(hashMap4);
            return;
        }
        HashMap hashMap5 = new HashMap();
        hashMap5.put(C16398a.f51290X, false);
        bVar.response(hashMap5);
    }
}
