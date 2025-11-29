package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.google.gson.Gson;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.f */
/* loaded from: classes4.dex */
public class C5767f extends Plugin {

    /* renamed from: a */
    private HashMap<String, JSResponseListener> f16794a = new HashMap<>();

    /* renamed from: a */
    public HashMap<String, JSResponseListener> m51482a() {
        return this.f16794a;
    }

    public C5767f() {
        super("response");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String str2 = (String) map.get("id");
        if (this.f16794a.containsKey(str2)) {
            JSResponseListener jSResponseListener = this.f16794a.get(str2);
            if (map.containsKey(ShareConstants.RES_PATH)) {
                jSResponseListener.onResponse(map.get(ShareConstants.RES_PATH));
            } else {
                jSResponseListener.onResponse(null);
            }
        }
        bVar.response(null);
    }
}
