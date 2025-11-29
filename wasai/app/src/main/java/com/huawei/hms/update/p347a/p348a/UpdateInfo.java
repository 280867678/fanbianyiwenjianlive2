package com.huawei.hms.update.p347a.p348a;

/* renamed from: com.huawei.hms.update.a.a.c */
/* loaded from: classes.dex */
public class UpdateInfo {

    /* renamed from: a */
    public int f16303a;

    /* renamed from: b */
    public String f16304b;

    /* renamed from: c */
    public String f16305c;

    /* renamed from: d */
    public int f16306d;

    /* renamed from: e */
    public String f16307e;

    public UpdateInfo() {
        this.f16303a = 0;
        this.f16304b = "";
        this.f16305c = "";
        this.f16306d = 0;
        this.f16307e = "";
    }

    public UpdateInfo(String str, int i, String str2, int i2, String str3) {
        this.f16303a = 0;
        this.f16304b = "";
        this.f16305c = "";
        this.f16306d = 0;
        this.f16307e = "";
        this.f16304b = str;
        this.f16303a = i;
        this.f16305c = str2;
        this.f16306d = i2;
        this.f16307e = str3;
    }

    /* renamed from: a */
    public boolean m7950a() {
        String str;
        return this.f16303a > 0 && this.f16306d > 0 && (str = this.f16305c) != null && !str.isEmpty();
    }
}
