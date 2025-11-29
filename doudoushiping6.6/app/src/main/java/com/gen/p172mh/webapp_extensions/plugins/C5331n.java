package com.gen.p172mh.webapp_extensions.plugins;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.gen.mh.webapp_extensions.plugins.n */
/* loaded from: classes4.dex */
public class C5331n extends Plugin {

    /* renamed from: a */
    public static int f15728a = 100001;

    /* renamed from: b */
    public static Map<Integer, Map> f15729b = new HashMap();

    public C5331n() {
        super("timeout");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51441i("input" + str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        if (map != null && map.get("action") != null) {
            String str2 = (String) map.get("action");
            char c = 65535;
            int hashCode = str2.hashCode();
            if (hashCode != -1367724422) {
                if (hashCode == 3641717 && str2.equals("wait")) {
                    c = 0;
                }
            } else if (str2.equals(C16398a.f51289W)) {
                c = 1;
            }
            if (c == 0) {
                m52157a(map, bVar);
            } else if (c != 1) {
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, false);
                bVar.response(hashMap);
            } else {
                m52156b(map, bVar);
            }
        }
    }

    /* renamed from: a */
    private void m52157a(Map map, Plugin.AbstractC5681b bVar) {
        Timer timer = new Timer();
        long longValue = ((Number) (map.get(AopConstants.TIME_KEY) == null ? 0 : map.get(AopConstants.TIME_KEY))).longValue();
        String valueOf = String.valueOf(map.get("handler_key"));
        if (((Boolean) map.get("repeat")).booleanValue()) {
            timer.schedule(new C5332a(valueOf, true), longValue, longValue);
        } else {
            timer.schedule(new C5332a(valueOf, false), longValue);
        }
        int i = f15728a;
        f15728a = i + 1;
        HashMap hashMap = new HashMap();
        hashMap.put("handler_key", valueOf);
        hashMap.put("timer", timer);
        f15729b.put(Integer.valueOf(i), hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put("id", Integer.valueOf(i));
        hashMap2.put(C16398a.f51290X, true);
        bVar.response(hashMap2);
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        super.unload();
        for (Integer num : f15729b.keySet()) {
            ((Timer) f15729b.get(num).get("timer")).cancel();
        }
        f15729b.clear();
    }

    /* renamed from: com.gen.mh.webapp_extensions.plugins.n$a */
    /* loaded from: classes4.dex */
    public class C5332a extends TimerTask {

        /* renamed from: a */
        String f15730a;

        /* renamed from: b */
        boolean f15731b;

        public C5332a(String str, boolean z) {
            this.f15730a = str;
            this.f15731b = z;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Logger.m51441i(this.f15730a + C16737c.f52579I + new Date().getTime());
            HashMap hashMap = new HashMap();
            hashMap.put("type", AopConstants.TIME_KEY);
            C5331n.this.executor.executeEvent(this.f15730a, hashMap, null);
            if (!this.f15731b) {
                HashMap hashMap2 = new HashMap();
                hashMap.put("type", "invalidate");
                C5331n.this.executor.executeEvent(this.f15730a, hashMap2, null);
            }
        }
    }

    /* renamed from: b */
    private void m52156b(Map map, Plugin.AbstractC5681b bVar) {
        int intValue = ((Number) map.get("id")).intValue();
        if (f15729b.containsKey(Integer.valueOf(intValue))) {
            ((Timer) f15729b.get(Integer.valueOf(intValue)).get("timer")).cancel();
            HashMap hashMap = new HashMap();
            map.put("type", "invalidate");
            this.executor.executeEvent((String) f15729b.get(Integer.valueOf(intValue)).get("handler_key"), hashMap, null);
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(C16398a.f51290X, true);
        bVar.response(hashMap2);
    }
}
