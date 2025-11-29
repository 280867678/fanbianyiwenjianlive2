package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.WebAppCallBack;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.pugins.j */
/* loaded from: classes4.dex */
public class C5771j extends Plugin {

    /* renamed from: a */
    WebAppCallBack f16797a;

    public C5771j(WebAppCallBack webAppCallBack) {
        super("web.app");
        this.f16797a = webAppCallBack;
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51442e("process", str);
        try {
            Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
            if (map != null && map.get("action") != null) {
                C5771j.class.getDeclaredMethod(map.get("action").toString(), Map.class, Plugin.AbstractC5681b.class).invoke(this, map, bVar);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
