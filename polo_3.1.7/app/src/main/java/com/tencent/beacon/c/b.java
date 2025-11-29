package com.tencent.beacon.c;

import android.support.v4.util.TimeUtils;
import com.tencent.beacon.a.a.c;
import com.tencent.beacon.a.a.d;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* compiled from: DefaultStrategy.java */
/* loaded from: classes2.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    public static volatile b f6086a;

    /* renamed from: b  reason: collision with root package name */
    public int f6087b = 48;

    /* renamed from: c  reason: collision with root package name */
    public int f6088c = 2000;

    /* renamed from: d  reason: collision with root package name */
    public int f6089d = 48;

    /* renamed from: e  reason: collision with root package name */
    public int f6090e = 3000;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6091f = true;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6092g = true;

    /* renamed from: h  reason: collision with root package name */
    public Set<String> f6093h = null;

    /* renamed from: i  reason: collision with root package name */
    public Map<String, Float> f6094i = null;
    public boolean j = false;
    public boolean k = false;
    public boolean l = false;
    public float m = 1.0f;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public int q = 1;
    public long r = 6400;
    public int s = 20;
    public int t = 300;
    public boolean u = true;
    public boolean v = true;
    public boolean w = true;
    public boolean x = true;
    public boolean y = true;
    public boolean z = true;
    public int A = 10000;
    public boolean B = false;
    public int C = 1;

    public b() {
        com.tencent.beacon.a.a.b.a().a(8, this);
    }

    public static b a() {
        if (f6086a == null) {
            synchronized (b.class) {
                if (f6086a == null) {
                    f6086a = new b();
                }
            }
        }
        return f6086a;
    }

    private void b(Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("d_m", new HashMap(map));
        com.tencent.beacon.a.a.b.a().b(new c(2, hashMap));
    }

    public synchronized int c() {
        return this.C;
    }

    public boolean d() {
        return this.y;
    }

    public boolean e() {
        return this.u;
    }

    public boolean f() {
        return this.x;
    }

    public boolean g() {
        return this.w;
    }

    public boolean h() {
        return this.z;
    }

    public synchronized boolean i() {
        return this.B;
    }

    @Override // com.tencent.beacon.a.a.d
    public void onEvent(c cVar) {
        if (cVar.f5902a == 8) {
            this.v = cVar.f5903b.containsKey("u_c_a_e") ? ((Boolean) cVar.f5903b.get("u_c_a_e")).booleanValue() : this.v;
            this.u = cVar.f5903b.containsKey("u_c_b_e") ? ((Boolean) cVar.f5903b.get("u_c_b_e")).booleanValue() : this.u;
            this.w = cVar.f5903b.containsKey("u_c_m_e") ? ((Boolean) cVar.f5903b.get("u_c_m_e")).booleanValue() : this.w;
            this.x = cVar.f5903b.containsKey("u_c_i_e") ? ((Boolean) cVar.f5903b.get("u_c_i_e")).booleanValue() : this.x;
            this.A = cVar.f5903b.containsKey("u_c_d_s") ? ((Integer) cVar.f5903b.get("u_c_d_s")).intValue() : this.A;
            this.f6091f = cVar.f5903b.containsKey("u_c_p_s") ? ((Boolean) cVar.f5903b.get("u_c_p_s")).booleanValue() : this.f6091f;
            this.y = cVar.f5903b.containsKey("u_c_a_i_e") ? ((Boolean) cVar.f5903b.get("u_c_a_i_e")).booleanValue() : this.y;
            this.z = cVar.f5903b.containsKey("u_c_p_i_e") ? ((Boolean) cVar.f5903b.get("u_c_p_i_e")).booleanValue() : this.z;
        }
    }

    public synchronized void b(Set<String> set) {
        if (this.f6094i == null) {
            this.f6094i = new HashMap();
        }
        if (set != null) {
            for (String str : set) {
                String[] split = str.split(",");
                if (split.length == 3) {
                    try {
                        this.f6094i.put(split[0].toLowerCase(), Float.valueOf(Float.valueOf(split[1]).floatValue() / Float.valueOf(split[2]).floatValue()));
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public synchronized void a(Map<String, String> map) {
        if (map != null) {
            b(map);
            try {
                this.f6087b = com.tencent.beacon.a.e.b.a(map.get("realtimeUploadNum"), this.f6087b, 5, 15);
                this.f6088c = com.tencent.beacon.a.e.b.a(map.get("realtimePollingTime"), this.f6088c, 1000, 10000);
                this.f6090e = com.tencent.beacon.a.e.b.a(map.get("normalPollingTime"), this.f6090e, 2000, 15000);
                this.f6089d = com.tencent.beacon.a.e.b.a(map.get("normalUploadNum"), this.f6089d, 1, 15);
                this.f6092g = com.tencent.beacon.a.e.b.a(map.get("heartOnOff"), this.f6092g);
                this.j = com.tencent.beacon.a.e.b.a(map.get("tidyEF"), this.j);
                this.k = com.tencent.beacon.a.e.b.a(map.get("lauEveSim"), this.k);
                this.l = com.tencent.beacon.a.e.b.a(map.get("zeroPeakOnOff"), this.l);
                String str = map.get("zeroPeakRate");
                if (str != null) {
                    String trim = str.trim();
                    if (trim.length() > 0) {
                        String[] split = trim.split(",");
                        if (split.length == 2) {
                            try {
                                this.m = Float.valueOf(split[0]).floatValue() / Float.valueOf(split[1]).floatValue();
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                this.B = com.tencent.beacon.a.e.b.a(map.get("straOnOff"), this.B);
                this.C = com.tencent.beacon.a.e.b.a(map.get("straDayMaxCount"), this.C, 1, Integer.MAX_VALUE);
                this.n = com.tencent.beacon.a.e.b.a(map.get("acceleEnable"), this.n);
                this.o = com.tencent.beacon.a.e.b.a(map.get("gyroEnable"), this.o);
                this.p = com.tencent.beacon.a.e.b.a(map.get("magneticEnable"), this.p);
                this.q = com.tencent.beacon.a.e.b.a(map.get("gatherCount"), this.q, 1, 50);
                this.r = com.tencent.beacon.a.e.b.a(map.get("gatherDur"), this.r, 1000L, 20000L);
                this.s = com.tencent.beacon.a.e.b.a(map.get("hertzCount"), this.s, 20, 100);
                this.t = com.tencent.beacon.a.e.b.a(map.get("consuming"), this.t, 60, (int) TimeUtils.SECONDS_PER_DAY);
                this.u = com.tencent.beacon.a.e.b.a(map.get("bidEnable"), this.u);
                this.v = com.tencent.beacon.a.e.b.a(map.get("auditEnable"), this.v);
                this.A = com.tencent.beacon.a.e.b.a(map.get("maxDBCount"), this.A, 10000, 100000);
                com.tencent.beacon.base.net.c.b.c(map.get("eventUrl"));
                com.tencent.beacon.base.net.c.b.e(map.get("strategyUrl"));
            } catch (Exception e2) {
                com.tencent.beacon.a.e.c.a(e2);
            }
        }
    }

    public synchronized boolean b(String str) {
        Map<String, Float> map = this.f6094i;
        boolean z = true;
        if (!(map == null || map.get(str.toLowerCase()) == null)) {
            if (new Random().nextInt(1000) + 1 > ((int) (this.f6094i.get(str.toLowerCase()).floatValue() * 1000.0f))) {
                z = false;
            }
            return z;
        }
        return true;
    }

    public int b() {
        return this.A;
    }

    public synchronized void a(Set<String> set) {
        this.f6093h = set;
    }

    public synchronized boolean a(String str) {
        boolean z;
        z = false;
        Set<String> set = this.f6093h;
        if (set != null && set.size() > 0) {
            z = this.f6093h.contains(str);
        }
        return z;
    }
}
