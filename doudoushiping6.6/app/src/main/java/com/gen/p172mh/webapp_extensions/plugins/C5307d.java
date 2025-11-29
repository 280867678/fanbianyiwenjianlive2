package com.gen.p172mh.webapp_extensions.plugins;

import android.util.Log;
import com.gen.p172mh.webapp_extensions.p175c.C5239a;
import com.gen.p172mh.webapp_extensions.utils.C5452e;
import com.gen.p172mh.webapps.Plugin;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.p421e.p425d.C16323b;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.AbstractC19983ag;
import okhttp3.AbstractC19985ah;
import okhttp3.C19977ad;
import okhttp3.C20164z;
import okio.ByteString;
import p477jc.chatinput.menu.Menu;

/* renamed from: com.gen.mh.webapp_extensions.plugins.d */
/* loaded from: classes4.dex */
public class C5307d extends Plugin {

    /* renamed from: a */
    public static int f15686a = 100001;

    /* renamed from: b */
    public static Map<Integer, C5239a> f15687b = new HashMap();

    public C5307d() {
        super("websocket");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        char c;
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        String valueOf = String.valueOf(map.get("action"));
        int hashCode = valueOf.hashCode();
        if (hashCode == -1352294148) {
            if (valueOf.equals("create")) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode != 3526536) {
            if (hashCode == 94756344 && valueOf.equals("close")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (valueOf.equals(Menu.TAG_SEND)) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            try {
                m52182c(map, bVar);
            } catch (Exception e) {
                e.printStackTrace();
                new HashMap().put(C16398a.f51290X, false);
                bVar.response(null);
            }
        } else if (c == 1) {
            m52183b(map, bVar);
        } else if (c == 2) {
            m52184a(map, bVar);
        }
    }

    /* renamed from: a */
    private void m52184a(Map map, Plugin.AbstractC5681b bVar) {
        if (map.get("id") != null && !"".equals(map.get("id"))) {
            int intValue = ((Number) map.get("id")).intValue();
            if (f15687b.containsKey(Integer.valueOf(intValue))) {
                f15687b.get(Integer.valueOf(intValue)).m52282a(((Number) map.get(C16323b.f50960t)).intValue(), map.get("reason") != null ? String.valueOf(map.get("reason")) : null);
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        bVar.response(hashMap);
    }

    /* renamed from: b */
    private void m52183b(Map map, Plugin.AbstractC5681b bVar) {
        if (map.get("id") != null && !"".equals(map.get("id"))) {
            int intValue = ((Number) map.get("id")).intValue();
            if (f15687b.containsKey(Integer.valueOf(intValue))) {
                C5239a aVar = f15687b.get(Integer.valueOf(intValue));
                if (map.get("dataType").equals("buffer")) {
                    aVar.m52275a(ByteString.m7513of(C5452e.m52097b(String.valueOf(map.get("data")).getBytes())));
                } else {
                    aVar.m52278a(String.valueOf(map.get("data")));
                }
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        bVar.response(hashMap);
    }

    /* renamed from: c */
    private void m52182c(final Map map, Plugin.AbstractC5681b bVar) {
        int i = f15686a;
        f15686a = i + 1;
        final C5239a a = new C5239a.C5241a(getWebViewFragment().getContext()).m52264a(new C20164z().m7599B().m7519e(15L, TimeUnit.SECONDS).m7522c(true).m7525c()).m52263a(true).m52265a(String.valueOf(map.get("url"))).m52267a();
        a.m52276a(new AbstractC19985ah() { // from class: com.gen.mh.webapp_extensions.plugins.d.1
            @Override // okhttp3.AbstractC19985ah
            /* renamed from: a */
            public void mo8487a(AbstractC19983ag agVar, C19977ad adVar) {
                super.mo8487a(agVar, adVar);
                a.m52277a(agVar);
                a.m52283a(1);
                a.m52271d();
                HashMap hashMap = new HashMap();
                hashMap.put("type", "open");
                C5307d.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.AbstractC19985ah
            /* renamed from: a */
            public void mo8489a(AbstractC19983ag agVar, String str) {
                super.mo8489a(agVar, str);
                HashMap hashMap = new HashMap();
                hashMap.put("type", C17720u.f56325aw);
                hashMap.put("dataType", "string");
                hashMap.put("data", str);
                C5307d.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.AbstractC19985ah
            /* renamed from: a */
            public void mo8486a(AbstractC19983ag agVar, ByteString byteString) {
                super.mo8486a(agVar, byteString);
                HashMap hashMap = new HashMap();
                hashMap.put("type", C17720u.f56325aw);
                hashMap.put("dataType", "buffer");
                hashMap.put("data", new String(C5452e.m52100a(byteString.toByteArray())));
                C5307d.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.AbstractC19985ah
            /* renamed from: a */
            public void mo8490a(AbstractC19983ag agVar, int i2, String str) {
                super.mo8490a(agVar, i2, str);
                Log.i("socketClient", "onClosing: --" + i2 + " 数据json--" + str);
            }

            @Override // okhttp3.AbstractC19985ah
            /* renamed from: b */
            public void mo8485b(AbstractC19983ag agVar, int i2, String str) {
                super.mo8485b(agVar, i2, str);
                HashMap hashMap = new HashMap();
                hashMap.put("type", "close");
                hashMap.put(C16323b.f50960t, Integer.valueOf(i2));
                C5307d.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }

            @Override // okhttp3.AbstractC19985ah
            /* renamed from: a */
            public void mo8488a(AbstractC19983ag agVar, Throwable th, C19977ad adVar) {
                super.mo8488a(agVar, th, adVar);
                HashMap hashMap = new HashMap();
                hashMap.put("type", "error");
                hashMap.put("msg", th.getLocalizedMessage());
                C5307d.this.executor.executeEvent(String.valueOf(map.get("handler_key")), hashMap, null);
            }
        });
        a.m52272c();
        f15687b.put(Integer.valueOf(i), a);
        if (map.get("protocols") != null) {
            List list = (List) map.get("protocols");
        }
        if (map.get("headers") != null) {
            List list2 = (List) map.get("headers");
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("id", Integer.valueOf(i));
        bVar.response(hashMap);
    }
}
