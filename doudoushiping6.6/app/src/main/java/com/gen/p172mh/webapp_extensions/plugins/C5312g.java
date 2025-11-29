package com.gen.p172mh.webapp_extensions.plugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.g */
/* loaded from: classes4.dex */
public class C5312g extends Plugin {
    public C5312g() {
        super("params");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        HashMap hashMap = new HashMap();
        if (map != null) {
            HashMap initParams = getWebViewFragment().getInitParams();
            Logger.m51442e("params", initParams.toString());
            hashMap.put(C16398a.f51290X, true);
            hashMap.put("data", initParams);
            bVar.response(hashMap);
            return;
        }
        hashMap.put(C16398a.f51290X, false);
        bVar.response(hashMap);
    }
}
