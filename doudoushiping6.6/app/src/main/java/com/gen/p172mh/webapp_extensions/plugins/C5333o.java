package com.gen.p172mh.webapp_extensions.plugins;

import android.media.AudioManager;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.util.C8248g;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.o */
/* loaded from: classes4.dex */
public class C5333o extends Plugin {

    /* renamed from: a */
    AudioManager f15733a;

    public C5333o() {
        super("volume");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51441i(str);
        Map map = (Map) C8248g.m43343a().fromJson(str, (Class<Object>) Map.class);
        if (map.get("action") != null) {
            String valueOf = String.valueOf(map.get("action"));
            char c = 65535;
            int hashCode = valueOf.hashCode();
            if (hashCode != 102230) {
                if (hashCode == 113762 && valueOf.equals("set")) {
                    c = 1;
                }
            } else if (valueOf.equals("get")) {
                c = 0;
            }
            if (c == 0) {
                m52154a(bVar);
            } else if (c != 1) {
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, false);
                bVar.response(hashMap);
            } else {
                m52153a(map, bVar);
            }
        } else {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(C16398a.f51290X, false);
            bVar.response(hashMap2);
        }
    }

    /* renamed from: a */
    private void m52155a() {
        if (this.f15733a == null) {
            this.f15733a = (AudioManager) getWebViewFragment().getContext().getSystemService("audio");
        }
    }

    /* renamed from: a */
    private void m52154a(Plugin.AbstractC5681b bVar) {
        m52155a();
        float streamVolume = this.f15733a.getStreamVolume(3) / this.f15733a.getStreamMaxVolume(3);
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("volume", Float.valueOf(streamVolume));
        bVar.response(hashMap);
    }

    /* renamed from: a */
    private void m52153a(Map map, Plugin.AbstractC5681b bVar) {
        m52155a();
        if (map.get("volume") != null) {
            float floatValue = ((Number) map.get("volume")).floatValue();
            Logger.m51441i(Float.valueOf(floatValue));
            int streamMaxVolume = (int) (this.f15733a.getStreamMaxVolume(3) * floatValue);
            Logger.m51441i(Integer.valueOf(streamMaxVolume));
            this.f15733a.setStreamVolume(3, streamMaxVolume, 1);
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, true);
            bVar.response(hashMap);
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, false);
        hashMap2.put("msg", "volume data error");
        bVar.response(hashMap2);
    }
}
