package com.p396yw.game.floatmenu;

import android.graphics.Bitmap;

/* renamed from: com.yw.game.floatmenu.a */
/* loaded from: classes2.dex */
public class C7233a {

    /* renamed from: a */
    public String f29457a;

    /* renamed from: b */
    public int f29458b;

    /* renamed from: c */
    public int f29459c;

    /* renamed from: d */
    public Bitmap f29460d;

    /* renamed from: e */
    public String f29461e;

    public C7233a(String str, int i, int i2, Bitmap bitmap, String str2) {
        this.f29458b = -16777216;
        this.f29459c = -1;
        this.f29461e = null;
        this.f29457a = str;
        this.f29458b = i;
        this.f29459c = i2;
        this.f29460d = bitmap;
        this.f29461e = str2;
    }

    /* renamed from: a */
    public String m2665a() {
        return this.f29461e;
    }

    /* renamed from: b */
    public String m2664b() {
        return this.f29457a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7233a)) {
            return false;
        }
        return ((C7233a) obj).f29457a.equals(this.f29457a);
    }

    public int hashCode() {
        return this.f29457a.hashCode();
    }

    public String toString() {
        return "FloatItem{title='" + this.f29457a + "', titleColor=" + this.f29458b + ", bgColor=" + this.f29459c + ", icon=" + this.f29460d + ", dotNum='" + this.f29461e + "'}";
    }
}
