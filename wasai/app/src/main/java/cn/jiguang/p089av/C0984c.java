package cn.jiguang.p089av;

import android.content.Intent;

/* renamed from: cn.jiguang.av.c */
/* loaded from: classes.dex */
public class C0984c {

    /* renamed from: a */
    public String f5419a;

    /* renamed from: b */
    public String f5420b;

    /* renamed from: c */
    public int f5421c;

    /* renamed from: d */
    public String f5422d;

    /* renamed from: e */
    public Intent f5423e;

    /* renamed from: f */
    public Intent f5424f;

    /* renamed from: g */
    public int f5425g = 0;

    /* renamed from: h */
    public String f5426h;

    /* renamed from: i */
    public int f5427i;

    public C0984c() {
    }

    public C0984c(String str, String str2, int i) {
        this.f5419a = str;
        this.f5420b = str2;
        this.f5421c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C0984c cVar = (C0984c) obj;
        String str = this.f5419a;
        return str != null ? str.equals(cVar.f5419a) : cVar.f5419a == null;
    }

    public String toString() {
        return "JWakeTargetInfo{packageName='" + this.f5419a + "', serviceName='" + this.f5420b + "', targetVersion=" + this.f5421c + ", providerAuthority='" + this.f5422d + "', activityIntent=" + this.f5423e + ", activityIntentBackup=" + this.f5424f + ", wakeType=" + this.f5425g + ", authenType=" + this.f5426h + ", cmd=" + this.f5427i + '}';
    }
}
