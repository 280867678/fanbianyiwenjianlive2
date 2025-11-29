package com.p392yw.game.floatmenu;

import android.graphics.Bitmap;

/* renamed from: com.yw.game.floatmenu.a */
/* loaded from: classes2.dex */
public class C6864a {

    /* renamed from: a */
    public String f25850a;

    /* renamed from: b */
    public int f25851b;

    /* renamed from: c */
    public int f25852c;

    /* renamed from: d */
    public Bitmap f25853d;

    /* renamed from: e */
    public String f25854e;

    public C6864a(String str, int i, int i2, Bitmap bitmap, String str2) {
        this.f25851b = -16777216;
        this.f25852c = -1;
        this.f25854e = null;
        this.f25850a = str;
        this.f25851b = i;
        this.f25852c = i2;
        this.f25853d = bitmap;
        this.f25854e = str2;
    }

    /* renamed from: a */
    public String mo24550a() {
        return this.f25854e;
    }

    /* renamed from: b */
    public String mo24551b() {
        return this.f25850a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6864a)) {
            return false;
        }
        return ((C6864a) obj).f25850a.equals(this.f25850a);
    }

    public int hashCode() {
        return this.f25850a.hashCode();
    }

    public String toString() {
        return "FloatItem{title='" + this.f25850a + "', titleColor=" + this.f25851b + ", bgColor=" + this.f25852c + ", icon=" + this.f25853d + ", dotNum='" + this.f25854e + "'}";
    }
}
