package com.gen.p172mh.webapp_extensions.plugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.one.cucumber.p292ui.main.ChannelActivity;
import com.p262mh.webappStart.util.C8248g;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.m */
/* loaded from: classes4.dex */
public class C5330m extends Plugin {
    public C5330m() {
        super("system.menu");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51441i(str);
        Map map = (Map) C8248g.m43343a().fromJson(str, (Class<Object>) Map.class);
        HashMap hashMap = new HashMap();
        if (map == null || map.get("action") == null) {
            hashMap.put(C16398a.f51290X, false);
            bVar.response(hashMap);
            return;
        }
        if (map.get(ChannelActivity.f32218b) != null) {
            getWebViewFragment().setScriptMenuIcons((List) map.get(ChannelActivity.f32218b));
        }
        hashMap.put(C16398a.f51290X, true);
        bVar.response(hashMap);
    }
}
