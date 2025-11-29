package com.gen.p172mh.webapp_extensions.plugins;

import com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c;
import com.gen.p172mh.webapp_extensions.views.p178a.DialogC5519b;
import com.gen.p172mh.webapps.Plugin;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.k */
/* loaded from: classes4.dex */
public class C5327k extends Plugin {

    /* renamed from: a */
    DialogC5519b f15725a;

    public C5327k() {
        super("actionsheet");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, final Plugin.AbstractC5681b bVar) {
        List<String> list = (List) ((Map) new Gson().fromJson(str, (Class<Object>) Map.class)).get("itemList");
        if (list != null) {
            if (this.f15725a == null) {
                this.f15725a = new DialogC5519b(getWebViewFragment().getContext());
                this.f15725a.m51989a(new AbstractC5522c() { // from class: com.gen.mh.webapp_extensions.plugins.k.1
                    @Override // com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c
                    /* renamed from: a */
                    public void mo51985a(int i, String str2) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(C16398a.f51290X, true);
                        hashMap.put("tapIndex", Integer.valueOf(i));
                        bVar.response(hashMap);
                    }

                    @Override // com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c
                    /* renamed from: a */
                    public void mo51986a() {
                        HashMap hashMap = new HashMap();
                        hashMap.put(C16398a.f51290X, true);
                        hashMap.put(C16398a.f51289W, true);
                        bVar.response(hashMap);
                    }
                });
            }
            this.f15725a.show();
            this.f15725a.m51988a(list);
            return;
        }
        bVar.response(null);
    }
}
