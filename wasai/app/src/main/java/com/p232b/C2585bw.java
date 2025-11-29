package com.p232b;

import java.util.Locale;
import org.json.JSONObject;

/* compiled from: Cgi.java */
/* renamed from: com.b.bw */
/* loaded from: classes.dex */
public final class C2585bw {

    /* renamed from: k */
    public int f12689k;

    /* renamed from: n */
    public boolean f12692n;

    /* renamed from: a */
    public int f12679a = 0;

    /* renamed from: b */
    public int f12680b = 0;

    /* renamed from: c */
    public int f12681c = 0;

    /* renamed from: d */
    public int f12682d = 0;

    /* renamed from: e */
    public int f12683e = 0;

    /* renamed from: f */
    public int f12684f = 0;

    /* renamed from: g */
    public int f12685g = 0;

    /* renamed from: h */
    public int f12686h = 0;

    /* renamed from: i */
    public int f12687i = 0;

    /* renamed from: j */
    public int f12688j = -113;

    /* renamed from: l */
    public short f12690l = 0;

    /* renamed from: m */
    public long f12691m = 0;

    /* renamed from: o */
    public boolean f12693o = true;

    public C2585bw(int i, boolean z) {
        this.f12689k = 0;
        this.f12692n = false;
        this.f12689k = i;
        this.f12692n = z;
    }

    /* renamed from: a */
    public final JSONObject m12348a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.f12689k);
            jSONObject.put("registered", this.f12692n);
            jSONObject.put("mcc", this.f12679a);
            jSONObject.put("mnc", this.f12680b);
            jSONObject.put("lac", this.f12681c);
            jSONObject.put("cid", this.f12682d);
            jSONObject.put("sid", this.f12685g);
            jSONObject.put("nid", this.f12686h);
            jSONObject.put("bid", this.f12687i);
            jSONObject.put("sig", this.f12688j);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "cgi", "toJson");
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C2585bw)) {
            C2585bw bwVar = (C2585bw) obj;
            switch (bwVar.f12689k) {
                case 1:
                    if (this.f12689k == 1 && bwVar.f12681c == this.f12681c && bwVar.f12682d == this.f12682d && bwVar.f12680b == this.f12680b) {
                        return true;
                    }
                    break;
                case 2:
                    return this.f12689k == 2 && bwVar.f12687i == this.f12687i && bwVar.f12686h == this.f12686h && bwVar.f12685g == this.f12685g;
                case 3:
                    return this.f12689k == 3 && bwVar.f12681c == this.f12681c && bwVar.f12682d == this.f12682d && bwVar.f12680b == this.f12680b;
                case 4:
                    return this.f12689k == 4 && bwVar.f12681c == this.f12681c && bwVar.f12682d == this.f12682d && bwVar.f12680b == this.f12680b;
                default:
                    return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = String.valueOf(this.f12689k).hashCode();
        if (this.f12689k == 2) {
            i2 = String.valueOf(this.f12687i).hashCode() + String.valueOf(this.f12686h).hashCode();
            i = this.f12685g;
        } else {
            i2 = String.valueOf(this.f12681c).hashCode() + String.valueOf(this.f12682d).hashCode();
            i = this.f12680b;
        }
        return hashCode + i2 + String.valueOf(i).hashCode();
    }

    public final String toString() {
        Object[] objArr;
        String str;
        Locale locale;
        switch (this.f12689k) {
            case 1:
                locale = Locale.CHINA;
                str = "GSM lac=%d, cid=%d, mnc=%s, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f12681c), Integer.valueOf(this.f12682d), Integer.valueOf(this.f12680b), Boolean.valueOf(this.f12693o), Integer.valueOf(this.f12688j), Short.valueOf(this.f12690l), Boolean.valueOf(this.f12692n)};
                break;
            case 2:
                locale = Locale.CHINA;
                str = "CDMA bid=%d, nid=%d, sid=%d, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f12687i), Integer.valueOf(this.f12686h), Integer.valueOf(this.f12685g), Boolean.valueOf(this.f12693o), Integer.valueOf(this.f12688j), Short.valueOf(this.f12690l), Boolean.valueOf(this.f12692n)};
                break;
            case 3:
                locale = Locale.CHINA;
                str = "LTE lac=%d, cid=%d, mnc=%s, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f12681c), Integer.valueOf(this.f12682d), Integer.valueOf(this.f12680b), Boolean.valueOf(this.f12693o), Integer.valueOf(this.f12688j), Short.valueOf(this.f12690l), Boolean.valueOf(this.f12692n)};
                break;
            case 4:
                locale = Locale.CHINA;
                str = "WCDMA lac=%d, cid=%d, mnc=%s, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f12681c), Integer.valueOf(this.f12682d), Integer.valueOf(this.f12680b), Boolean.valueOf(this.f12693o), Integer.valueOf(this.f12688j), Short.valueOf(this.f12690l), Boolean.valueOf(this.f12692n)};
                break;
            default:
                return "unknown";
        }
        return String.format(locale, str, objArr);
    }
}
