package com.huawei.hms.update.p347a;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.huawei.hms.update.a.a */
/* loaded from: classes.dex */
public class DownloadRecord {

    /* renamed from: a */
    private String f16299a;

    /* renamed from: b */
    private int f16300b;

    /* renamed from: c */
    private String f16301c;

    /* renamed from: d */
    private int f16302d;

    /* renamed from: a */
    public void m7955a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD" + str, 0);
        this.f16299a = sharedPreferences.getString("mUri", "");
        this.f16300b = sharedPreferences.getInt("mSize", 0);
        this.f16301c = sharedPreferences.getString("mHash", "");
        this.f16302d = sharedPreferences.getInt("mReceived", 0);
    }

    /* renamed from: a */
    public void m7954a(String str, int i, String str2) {
        this.f16299a = str;
        this.f16300b = i;
        this.f16301c = str2;
        this.f16302d = 0;
    }

    /* renamed from: a */
    public void m7956a(Context context, int i, String str) {
        this.f16302d = i;
        m7952b(context, str);
    }

    /* renamed from: b */
    private void m7952b(Context context, String str) {
        SharedPreferences.Editor edit = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD" + str, 0).edit();
        edit.putString("mUri", this.f16299a);
        edit.putInt("mSize", this.f16300b);
        edit.putString("mHash", this.f16301c);
        edit.putInt("mReceived", this.f16302d);
        edit.commit();
    }

    /* renamed from: a */
    public int m7957a() {
        return this.f16300b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m7953b() {
        return this.f16302d;
    }

    /* renamed from: b */
    public boolean m7951b(String str, int i, String str2) {
        String str3;
        String str4;
        return str != null && str2 != null && (str3 = this.f16299a) != null && str3.equals(str) && this.f16300b == i && (str4 = this.f16301c) != null && str4.equals(str2) && this.f16302d <= this.f16300b;
    }
}
