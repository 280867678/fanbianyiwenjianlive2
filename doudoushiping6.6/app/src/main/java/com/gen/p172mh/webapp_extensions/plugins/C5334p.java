package com.gen.p172mh.webapp_extensions.plugins;

import android.annotation.SuppressLint;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.gyf.immersionbar.C7532h;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.plugins.p */
/* loaded from: classes4.dex */
public class C5334p extends Plugin {
    public C5334p() {
        super("window.feature");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51441i("feature input:" + str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        if (map.get("fullscreen") != null) {
            m52150a(((Boolean) map.get("fullscreen")).booleanValue());
        }
        if (map.get("orientation") != null) {
            m52151a((String) map.get("orientation"));
        }
        if (map.get("statusBarStyle") != null) {
            m52148b((String) map.get("statusBarStyle"));
        }
        HashMap hashMap = new HashMap();
        map.put(C16398a.f51290X, true);
        bVar.response(hashMap);
    }

    /* renamed from: a */
    private void m52150a(final boolean z) {
        if (getWebViewFragment().getWindowConfig() != null) {
            getWebViewFragment().getWindowConfig().put("statusBarHidden", Boolean.valueOf(z));
        }
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.plugins.p.1
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    C5334p.this.getWebViewFragment().getActivity().getWindow().addFlags(1024);
                } else {
                    C5334p.this.getWebViewFragment().getActivity().getWindow().clearFlags(1024);
                }
            }
        });
    }

    /* renamed from: a */
    private void m52151a(String str) {
        if (getWebViewFragment().getWindowConfig() != null) {
            getWebViewFragment().getWindowConfig().put("pageOrientation", str);
        }
        if ("portrait".equals(str)) {
            getWebViewFragment().setRequestedOrientation(1);
        } else if ("auto".equals(str)) {
            getWebViewFragment().setRequestedOrientation(4);
        } else if ("landscape".equals(str)) {
            getWebViewFragment().setRequestedOrientation(0);
        }
    }

    @SuppressLint({"ResourceType"})
    /* renamed from: b */
    private void m52148b(final String str) {
        if (getWebViewFragment().getWindowConfig() != null) {
            getWebViewFragment().getWindowConfig().put("navigationBarTextStyle", str);
        }
        getWebViewFragment().getActivity().runOnUiThread(new Runnable() { // from class: com.gen.mh.webapp_extensions.plugins.p.2
            @Override // java.lang.Runnable
            public void run() {
                if ("white".equals(str)) {
                    C7532h.m44793a(C5334p.this.getWebViewFragment().getActivity()).m44711e(false).m44709f();
                } else {
                    C7532h.m44793a(C5334p.this.getWebViewFragment().getActivity()).m44719d(true, 0.2f).m44709f();
                }
            }
        });
    }
}
