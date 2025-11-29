package com.gen.p172mh.webapps.pugins;

import com.gen.p172mh.webapps.Plugin;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapps.pugins.h */
/* loaded from: classes4.dex */
public class C5769h extends Plugin {
    public C5769h() {
        super("getSetting");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("scope.userInfo", true);
        hashMap.put("scope.invoice", false);
        hashMap.put("scope.invoiceTitle", false);
        hashMap.put("scope.werun", false);
        hashMap.put("scope.userLocation", true);
        hashMap.put("scope.address", true);
        hashMap.put("scope.record", true);
        hashMap.put("scope.writePhotosAlbum", true);
        hashMap.put("scope.camera", true);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("authSetting", hashMap);
        bVar.response(hashMap2);
    }
}
