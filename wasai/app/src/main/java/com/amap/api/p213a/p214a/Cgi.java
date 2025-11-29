package com.amap.api.p213a.p214a;

import java.util.Locale;

/* renamed from: com.amap.api.a.a.kt */
/* loaded from: classes.dex */
public final class Cgi {

    /* renamed from: k */
    public int f10492k;

    /* renamed from: n */
    public boolean f10495n;

    /* renamed from: a */
    public int f10482a = 0;

    /* renamed from: b */
    public int f10483b = 0;

    /* renamed from: c */
    public int f10484c = 0;

    /* renamed from: d */
    public int f10485d = 0;

    /* renamed from: e */
    public int f10486e = 0;

    /* renamed from: f */
    public int f10487f = 0;

    /* renamed from: g */
    public int f10488g = 0;

    /* renamed from: h */
    public int f10489h = 0;

    /* renamed from: i */
    public int f10490i = 0;

    /* renamed from: j */
    public int f10491j = -113;

    /* renamed from: l */
    public short f10493l = 0;

    /* renamed from: m */
    public long f10494m = 0;

    /* renamed from: o */
    public boolean f10496o = true;

    public Cgi(int i, boolean z) {
        this.f10492k = 0;
        this.f10495n = false;
        this.f10492k = i;
        this.f10495n = z;
    }

    /* renamed from: a */
    public final int m14237a() {
        return this.f10484c;
    }

    /* renamed from: b */
    public final int m14236b() {
        return this.f10485d;
    }

    /* renamed from: c */
    public final int m14235c() {
        return this.f10489h;
    }

    /* renamed from: d */
    public final int m14234d() {
        return this.f10490i;
    }

    /* renamed from: e */
    public final int m14233e() {
        return this.f10491j;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof Cgi)) {
            Cgi ktVar = (Cgi) obj;
            switch (ktVar.f10492k) {
                case 1:
                    if (this.f10492k == 1 && ktVar.f10484c == this.f10484c && ktVar.f10485d == this.f10485d && ktVar.f10483b == this.f10483b) {
                        return true;
                    }
                    break;
                case 2:
                    return this.f10492k == 2 && ktVar.f10490i == this.f10490i && ktVar.f10489h == this.f10489h && ktVar.f10488g == this.f10488g;
                case 3:
                    return this.f10492k == 3 && ktVar.f10484c == this.f10484c && ktVar.f10485d == this.f10485d && ktVar.f10483b == this.f10483b;
                case 4:
                    return this.f10492k == 4 && ktVar.f10484c == this.f10484c && ktVar.f10485d == this.f10485d && ktVar.f10483b == this.f10483b;
                default:
                    return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = String.valueOf(this.f10492k).hashCode();
        if (this.f10492k == 2) {
            i2 = String.valueOf(this.f10490i).hashCode() + String.valueOf(this.f10489h).hashCode();
            i = this.f10488g;
        } else {
            i2 = String.valueOf(this.f10484c).hashCode() + String.valueOf(this.f10485d).hashCode();
            i = this.f10483b;
        }
        return hashCode + i2 + String.valueOf(i).hashCode();
    }

    public final String toString() {
        Object[] objArr;
        String str;
        Locale locale;
        switch (this.f10492k) {
            case 1:
                locale = Locale.CHINA;
                str = "GSM lac=%d, cid=%d, mnc=%s, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f10484c), Integer.valueOf(this.f10485d), Integer.valueOf(this.f10483b), Boolean.valueOf(this.f10496o), Integer.valueOf(this.f10491j), Short.valueOf(this.f10493l), Boolean.valueOf(this.f10495n)};
                break;
            case 2:
                locale = Locale.CHINA;
                str = "CDMA bid=%d, nid=%d, sid=%d, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f10490i), Integer.valueOf(this.f10489h), Integer.valueOf(this.f10488g), Boolean.valueOf(this.f10496o), Integer.valueOf(this.f10491j), Short.valueOf(this.f10493l), Boolean.valueOf(this.f10495n)};
                break;
            case 3:
                locale = Locale.CHINA;
                str = "LTE lac=%d, cid=%d, mnc=%s, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f10484c), Integer.valueOf(this.f10485d), Integer.valueOf(this.f10483b), Boolean.valueOf(this.f10496o), Integer.valueOf(this.f10491j), Short.valueOf(this.f10493l), Boolean.valueOf(this.f10495n)};
                break;
            case 4:
                locale = Locale.CHINA;
                str = "WCDMA lac=%d, cid=%d, mnc=%s, valid=%b, sig=%d, age=%d, reg=%b";
                objArr = new Object[]{Integer.valueOf(this.f10484c), Integer.valueOf(this.f10485d), Integer.valueOf(this.f10483b), Boolean.valueOf(this.f10496o), Integer.valueOf(this.f10491j), Short.valueOf(this.f10493l), Boolean.valueOf(this.f10495n)};
                break;
            default:
                return "unknown";
        }
        return String.format(locale, str, objArr);
    }
}
