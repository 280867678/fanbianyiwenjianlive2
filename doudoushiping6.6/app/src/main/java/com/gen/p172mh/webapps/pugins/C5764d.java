package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import com.google.gson.Gson;
import com.umeng.socialize.p421e.p425d.C16323b;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import java.net.URI;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapps.pugins.d */
/* loaded from: classes4.dex */
public class C5764d extends Plugin {
    public C5764d() {
        super("href");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        HashMap hashMap;
        String str2 = (String) new Gson().fromJson(str, (Class<Object>) String.class);
        try {
            try {
                URI create = URI.create(str2);
                if ("tmp".equals(create.getScheme())) {
                    if (new File(getWebViewFragment().getTempDir().toString() + "/" + create.getPath()).exists()) {
                        str2 = "http://" + ResourcesLoader.WORK_HOST + "/_tmp_/" + create.getPath();
                    }
                } else if (C17720u.f56329b.equals(create.getScheme())) {
                    if (new File(getWebViewFragment().getAppFilesDir().toString() + "/" + create.getPath()).exists()) {
                        str2 = "http://" + ResourcesLoader.WORK_HOST + "/_res_/" + create.getPath();
                    }
                }
                hashMap = new HashMap();
            } catch (Exception e) {
                e.printStackTrace();
                hashMap = new HashMap();
            }
            hashMap.put(C16323b.f50960t, 0);
            hashMap.put("href", str2);
            bVar.response(hashMap);
        } catch (Throwable th) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16323b.f50960t, 0);
            hashMap2.put("href", str2);
            bVar.response(hashMap2);
            throw th;
        }
    }
}
