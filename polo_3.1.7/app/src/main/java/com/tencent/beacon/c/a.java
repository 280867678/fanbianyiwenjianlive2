package com.tencent.beacon.c;

import java.util.Calendar;
import java.util.Map;

/* compiled from: BeaconStrategy.java */
/* loaded from: classes2.dex */
public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    public static volatile a f6078a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6079b = false;

    /* renamed from: c  reason: collision with root package name */
    public String f6080c = "oth.str.mdt.qq.com";

    /* renamed from: d  reason: collision with root package name */
    public int f6081d = 360;

    /* renamed from: e  reason: collision with root package name */
    public int f6082e = 100;

    /* renamed from: f  reason: collision with root package name */
    public Map<String, String> f6083f = null;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6084g = false;

    /* renamed from: h  reason: collision with root package name */
    public d f6085h = new d(1);

    public static a a() {
        if (f6078a == null) {
            synchronized (a.class) {
                if (f6078a == null) {
                    f6078a = new a();
                }
            }
        }
        return f6078a;
    }

    public int b() {
        return this.f6081d;
    }

    public synchronized int c() {
        String str;
        int parseInt;
        Map<String, String> map = this.f6083f;
        if (map == null || (str = map.get("maxStrategyQueryOneDay")) == null || str.trim().equals("")) {
            return this.f6082e;
        }
        int i2 = this.f6082e;
        try {
            parseInt = Integer.parseInt(str);
        } catch (Exception unused) {
        }
        return parseInt;
    }

    public d d() {
        return this.f6085h;
    }

    public synchronized boolean e() {
        Map<String, String> map = this.f6083f;
        boolean z = false;
        if (map == null || !"y".equalsIgnoreCase(map.get("zeroPeak"))) {
            return false;
        }
        if (Calendar.getInstance().get(11) == 0) {
            z = true;
        }
        return z;
    }

    public void a(int i2) {
        this.f6081d = i2;
    }

    @Override // com.tencent.beacon.c.c
    public synchronized String a(String str) {
        Map<String, String> map = this.f6083f;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public synchronized void a(Map<String, String> map) {
        this.f6083f = map;
    }
}
