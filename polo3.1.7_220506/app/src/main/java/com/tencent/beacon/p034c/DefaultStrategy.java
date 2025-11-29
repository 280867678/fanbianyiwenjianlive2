package com.tencent.beacon.p034c;

import android.support.p001v4.util.TimeUtils;
import com.tencent.beacon.base.net.p033c.Constant;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p024a.EventObserver;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* renamed from: com.tencent.beacon.c.b */
/* loaded from: classes2.dex */
public class DefaultStrategy implements EventObserver {

    /* renamed from: a */
    public static volatile DefaultStrategy f9997a;

    /* renamed from: b */
    public int f10001b = 48;

    /* renamed from: c */
    public int f10002c = 2000;

    /* renamed from: d */
    public int f10003d = 48;

    /* renamed from: e */
    public int f10004e = 3000;

    /* renamed from: f */
    public boolean f10005f = true;

    /* renamed from: g */
    public boolean f10006g = true;

    /* renamed from: h */
    public Set<String> f10007h = null;

    /* renamed from: i */
    public Map<String, Float> f10008i = null;

    /* renamed from: j */
    public boolean f10009j = false;

    /* renamed from: k */
    public boolean f10010k = false;

    /* renamed from: l */
    public boolean f10011l = false;

    /* renamed from: m */
    public float f10012m = 1.0f;

    /* renamed from: n */
    public boolean f10013n = false;

    /* renamed from: o */
    public boolean f10014o = false;

    /* renamed from: p */
    public boolean f10015p = false;

    /* renamed from: q */
    public int f10016q = 1;

    /* renamed from: r */
    public long f10017r = 6400;

    /* renamed from: s */
    public int f10018s = 20;

    /* renamed from: t */
    public int f10019t = 300;

    /* renamed from: u */
    public boolean f10020u = true;

    /* renamed from: v */
    public boolean f10021v = true;

    /* renamed from: w */
    public boolean f10022w = true;

    /* renamed from: x */
    public boolean f10023x = true;

    /* renamed from: y */
    public boolean f10024y = true;

    /* renamed from: z */
    public boolean f10025z = true;

    /* renamed from: A */
    public int f9998A = 10000;

    /* renamed from: B */
    public boolean f9999B = false;

    /* renamed from: C */
    public int f10000C = 1;

    public DefaultStrategy() {
        BeaconBus.m13071a().m13069a(8, this);
    }

    /* renamed from: a */
    public static DefaultStrategy m12744a() {
        if (f9997a == null) {
            synchronized (DefaultStrategy.class) {
                if (f9997a == null) {
                    f9997a = new DefaultStrategy();
                }
            }
        }
        return f9997a;
    }

    /* renamed from: b */
    private void m12738b(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("d_m", new HashMap(map));
        BeaconBus.m13071a().m13066b(new BusEvent(2, hashMap));
    }

    /* renamed from: c */
    public synchronized int m12736c() {
        return this.f10000C;
    }

    /* renamed from: d */
    public boolean m12735d() {
        return this.f10024y;
    }

    /* renamed from: e */
    public boolean m12734e() {
        return this.f10020u;
    }

    /* renamed from: f */
    public boolean m12733f() {
        return this.f10023x;
    }

    /* renamed from: g */
    public boolean m12732g() {
        return this.f10022w;
    }

    /* renamed from: h */
    public boolean m12731h() {
        return this.f10025z;
    }

    /* renamed from: i */
    public synchronized boolean m12730i() {
        return this.f9999B;
    }

    @Override // com.tencent.beacon.p023a.p024a.EventObserver
    public void onEvent(BusEvent cVar) {
        if (cVar.f9803a == 8) {
            this.f10021v = cVar.f9804b.containsKey("u_c_a_e") ? ((Boolean) cVar.f9804b.get("u_c_a_e")).booleanValue() : this.f10021v;
            this.f10020u = cVar.f9804b.containsKey("u_c_b_e") ? ((Boolean) cVar.f9804b.get("u_c_b_e")).booleanValue() : this.f10020u;
            this.f10022w = cVar.f9804b.containsKey("u_c_m_e") ? ((Boolean) cVar.f9804b.get("u_c_m_e")).booleanValue() : this.f10022w;
            this.f10023x = cVar.f9804b.containsKey("u_c_i_e") ? ((Boolean) cVar.f9804b.get("u_c_i_e")).booleanValue() : this.f10023x;
            this.f9998A = cVar.f9804b.containsKey("u_c_d_s") ? ((Integer) cVar.f9804b.get("u_c_d_s")).intValue() : this.f9998A;
            this.f10005f = cVar.f9804b.containsKey("u_c_p_s") ? ((Boolean) cVar.f9804b.get("u_c_p_s")).booleanValue() : this.f10005f;
            this.f10024y = cVar.f9804b.containsKey("u_c_a_i_e") ? ((Boolean) cVar.f9804b.get("u_c_a_i_e")).booleanValue() : this.f10024y;
            this.f10025z = cVar.f9804b.containsKey("u_c_p_i_e") ? ((Boolean) cVar.f9804b.get("u_c_p_i_e")).booleanValue() : this.f10025z;
        }
    }

    /* renamed from: b */
    public synchronized void m12737b(Set<String> set) {
        if (this.f10008i == null) {
            this.f10008i = new HashMap();
        }
        if (set != null) {
            for (String str : set) {
                String[] split = str.split(",");
                if (split.length == 3) {
                    try {
                        this.f10008i.put(split[0].toLowerCase(), Float.valueOf(Float.valueOf(split[1]).floatValue() / Float.valueOf(split[2]).floatValue()));
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public synchronized void m12742a(Map<String, String> map) {
        if (map != null) {
            m12738b(map);
            try {
                this.f10001b = CoreUtils.m12932a(map.get("realtimeUploadNum"), this.f10001b, 5, 15);
                this.f10002c = CoreUtils.m12932a(map.get("realtimePollingTime"), this.f10002c, 1000, 10000);
                this.f10004e = CoreUtils.m12932a(map.get("normalPollingTime"), this.f10004e, 2000, 15000);
                this.f10003d = CoreUtils.m12932a(map.get("normalUploadNum"), this.f10003d, 1, 15);
                this.f10006g = CoreUtils.m12930a(map.get("heartOnOff"), this.f10006g);
                this.f10009j = CoreUtils.m12930a(map.get("tidyEF"), this.f10009j);
                this.f10010k = CoreUtils.m12930a(map.get("lauEveSim"), this.f10010k);
                this.f10011l = CoreUtils.m12930a(map.get("zeroPeakOnOff"), this.f10011l);
                String str = map.get("zeroPeakRate");
                if (str != null) {
                    String trim = str.trim();
                    if (trim.length() > 0) {
                        String[] split = trim.split(",");
                        if (split.length == 2) {
                            try {
                                this.f10012m = Float.valueOf(split[0]).floatValue() / Float.valueOf(split[1]).floatValue();
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                this.f9999B = CoreUtils.m12930a(map.get("straOnOff"), this.f9999B);
                this.f10000C = CoreUtils.m12932a(map.get("straDayMaxCount"), this.f10000C, 1, Integer.MAX_VALUE);
                this.f10013n = CoreUtils.m12930a(map.get("acceleEnable"), this.f10013n);
                this.f10014o = CoreUtils.m12930a(map.get("gyroEnable"), this.f10014o);
                this.f10015p = CoreUtils.m12930a(map.get("magneticEnable"), this.f10015p);
                this.f10016q = CoreUtils.m12932a(map.get("gatherCount"), this.f10016q, 1, 50);
                this.f10017r = CoreUtils.m12931a(map.get("gatherDur"), this.f10017r, 1000L, 20000L);
                this.f10018s = CoreUtils.m12932a(map.get("hertzCount"), this.f10018s, 20, 100);
                this.f10019t = CoreUtils.m12932a(map.get("consuming"), this.f10019t, 60, (int) TimeUtils.SECONDS_PER_DAY);
                this.f10020u = CoreUtils.m12930a(map.get("bidEnable"), this.f10020u);
                this.f10021v = CoreUtils.m12930a(map.get("auditEnable"), this.f10021v);
                this.f9998A = CoreUtils.m12932a(map.get("maxDBCount"), this.f9998A, 10000, 100000);
                Constant.m12791c(map.get("eventUrl"));
                Constant.m12789e(map.get("strategyUrl"));
            } catch (Exception e) {
                ELog.m12908a(e);
            }
        }
    }

    /* renamed from: b */
    public synchronized boolean m12739b(String str) {
        Map<String, Float> map = this.f10008i;
        boolean z = true;
        if (!(map == null || map.get(str.toLowerCase()) == null)) {
            if (new Random().nextInt(1000) + 1 > ((int) (this.f10008i.get(str.toLowerCase()).floatValue() * 1000.0f))) {
                z = false;
            }
            return z;
        }
        return true;
    }

    /* renamed from: b */
    public int m12740b() {
        return this.f9998A;
    }

    /* renamed from: a */
    public synchronized void m12741a(Set<String> set) {
        this.f10007h = set;
    }

    /* renamed from: a */
    public synchronized boolean m12743a(String str) {
        boolean z;
        z = false;
        Set<String> set = this.f10007h;
        if (set != null && set.size() > 0) {
            z = this.f10007h.contains(str);
        }
        return z;
    }
}
