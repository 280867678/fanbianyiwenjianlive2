package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IServerWorker;
import com.gen.p172mh.webapps.server.worker.ServerWorker;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.AbstractC16744j;
import fi.iki.elonen.NanoHTTPD;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.g */
/* loaded from: classes4.dex */
public class C5768g extends Plugin {

    /* renamed from: a */
    protected Map<String, IServerWorker> f16795a = new HashMap();

    public C5768g() {
        super("server");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51441i(str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        if (!(map == null || map.get("action") == null)) {
            String str2 = (String) map.get("action");
            char c = 65535;
            if (str2.hashCode() == -690213213 && str2.equals(AbstractC16744j.f52627a)) {
                c = 0;
            }
            if (c == 0) {
                mo51480a(map, bVar);
                return;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        hashMap.put("msg", "can not find the action");
        bVar.response(hashMap);
    }

    /* renamed from: a */
    protected void mo51480a(Map map, Plugin.AbstractC5681b bVar) {
        if (!(map.get("src") == null || map.get("path") == null)) {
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
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put(C16398a.f51290X, false);
        bVar.response(hashMap3);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        super.unload();
        for (String str : this.f16795a.keySet()) {
            this.f16795a.get(str).destroyWorker();
        }
    }

    /* renamed from: a */
    public NanoHTTPD.Response m51481a(String str, NanoHTTPD.AbstractC17475k kVar, String str2) {
        String h = kVar.mo18118h();
        for (String str3 : this.f16795a.keySet()) {
            IServerWorker iServerWorker = this.f16795a.get(str3);
            HashMap hashMap = new HashMap();
            hashMap.put("mimeType", str2);
            if (iServerWorker.checkHandle(h, hashMap)) {
                return iServerWorker.startProxy(str, kVar, hashMap);
            }
        }
        return null;
    }
}
