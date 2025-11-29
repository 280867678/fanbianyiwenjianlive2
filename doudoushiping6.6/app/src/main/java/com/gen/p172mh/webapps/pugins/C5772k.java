package com.gen.p172mh.webapps.pugins;

import android.net.Uri;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.server.worker.Worker;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.k */
/* loaded from: classes4.dex */
public class C5772k extends Plugin {

    /* renamed from: a */
    public static int f16798a = 100001;

    /* renamed from: b */
    public static Map<Integer, C5773a> f16799b = new HashMap();

    /* renamed from: c */
    Worker f16800c;

    /* renamed from: com.gen.mh.webapps.pugins.k$a */
    /* loaded from: classes4.dex */
    public static class C5773a {

        /* renamed from: a */
        public String f16801a;

        /* renamed from: b */
        public Worker f16802b;
    }

    public C5772k() {
        super("worker");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        char c;
        Logger.m51441i(str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String valueOf = String.valueOf(map.get("action"));
        int hashCode = valueOf.hashCode();
        if (hashCode == -1352294148) {
            if (valueOf.equals("create")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 1490029383) {
            if (hashCode == 2035990113 && valueOf.equals("terminate")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (valueOf.equals("postMessage")) {
                c = 2;
            }
            c = 65535;
        }
        if (c == 0) {
            m51478b(map, bVar);
        } else if (c == 1) {
            m51477c(map, bVar);
        } else if (c == 2) {
            m51479a(map, bVar);
        }
    }

    /* renamed from: a */
    private void m51479a(Map map, Plugin.AbstractC5681b bVar) {
        if (map.get("id") != null) {
            int intValue = ((Number) map.get("id")).intValue();
            if (f16799b.containsKey(Integer.valueOf(intValue))) {
                f16799b.get(Integer.valueOf(intValue)).f16802b.postMessage(f16799b.get(Integer.valueOf(intValue)).f16801a, (Map) map.get("data"));
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                bVar.response(hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, false);
            hashMap2.put("msg", "can not find worker with this id");
            bVar.response(hashMap2);
            return;
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put(C16398a.f51290X, false);
        hashMap3.put("msg", "worker_id is empty");
        bVar.response(hashMap3);
    }

    /* renamed from: b */
    private void m51478b(Map map, Plugin.AbstractC5681b bVar) {
        int i = f16798a;
        f16798a = i + 1;
        if (map.get("src") != null) {
            Uri parse = Uri.parse(String.valueOf(map.get("src")));
            File file = new File(getWebViewFragment().getWorkPath() + parse.getPath());
            if (file.exists()) {
                this.f16800c = new Worker(getWebViewFragment());
                this.f16800c.start(file);
                C5773a aVar = new C5773a();
                aVar.f16801a = map.get("handler_key").toString();
                aVar.f16802b = this.f16800c;
                f16799b.put(Integer.valueOf(i), aVar);
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                hashMap.put("id", Integer.valueOf(i));
                bVar.response(hashMap);
                return;
            }
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, false);
        bVar.response(hashMap2);
    }

    /* renamed from: c */
    private void m51477c(Map map, Plugin.AbstractC5681b bVar) {
        if (map.get("worker_id") != null) {
            int intValue = ((Number) map.get("worker_id")).intValue();
            if (f16799b.containsKey(Integer.valueOf(intValue))) {
                f16799b.get(Integer.valueOf(intValue)).f16802b.destroyWorker();
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                bVar.response(hashMap);
                return;
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, false);
            hashMap2.put("msg", "can not find worker with this id");
            bVar.response(hashMap2);
            return;
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put(C16398a.f51290X, false);
        hashMap3.put("msg", "worker_id is empty");
        bVar.response(hashMap3);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        super.unload();
        Worker worker = this.f16800c;
        if (worker != null) {
            worker.destroyWorker();
        }
    }
}
