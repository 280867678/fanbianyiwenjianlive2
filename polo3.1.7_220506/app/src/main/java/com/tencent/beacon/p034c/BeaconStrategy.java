package com.tencent.beacon.p034c;

import java.util.Calendar;
import java.util.Map;

/* renamed from: com.tencent.beacon.c.a */
/* loaded from: classes2.dex */
public class BeaconStrategy implements INetStrategyProvider {

    /* renamed from: a */
    public static volatile BeaconStrategy f9989a;

    /* renamed from: b */
    public boolean f9990b = false;

    /* renamed from: c */
    public String f9991c = "oth.str.mdt.qq.com";

    /* renamed from: d */
    public int f9992d = 360;

    /* renamed from: e */
    public int f9993e = 100;

    /* renamed from: f */
    public Map<String, String> f9994f = null;

    /* renamed from: g */
    public boolean f9995g = false;

    /* renamed from: h */
    public ModuleStrategyBean f9996h = new ModuleStrategyBean(1);

    /* renamed from: a */
    public static BeaconStrategy m12751a() {
        if (f9989a == null) {
            synchronized (BeaconStrategy.class) {
                if (f9989a == null) {
                    f9989a = new BeaconStrategy();
                }
            }
        }
        return f9989a;
    }

    /* renamed from: b */
    public int m12748b() {
        return this.f9992d;
    }

    /* renamed from: c */
    public synchronized int m12747c() {
        String str;
        int parseInt;
        Map<String, String> map = this.f9994f;
        if (map == null || (str = map.get("maxStrategyQueryOneDay")) == null || str.trim().equals("")) {
            return this.f9993e;
        }
        int i = this.f9993e;
        try {
            parseInt = Integer.parseInt(str);
        } catch (Exception unused) {
        }
        return parseInt;
    }

    /* renamed from: d */
    public ModuleStrategyBean m12746d() {
        return this.f9996h;
    }

    /* renamed from: e */
    public synchronized boolean m12745e() {
        Map<String, String> map = this.f9994f;
        boolean z = false;
        if (map == null || !"y".equalsIgnoreCase(map.get("zeroPeak"))) {
            return false;
        }
        if (Calendar.getInstance().get(11) == 0) {
            z = true;
        }
        return z;
    }

    /* renamed from: a */
    public void m12750a(int i) {
        this.f9992d = i;
    }

    @Override // com.tencent.beacon.p034c.INetStrategyProvider
    /* renamed from: a */
    public synchronized String mo12729a(String str) {
        Map<String, String> map = this.f9994f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public synchronized void m12749a(Map<String, String> map) {
        this.f9994f = map;
    }
}
