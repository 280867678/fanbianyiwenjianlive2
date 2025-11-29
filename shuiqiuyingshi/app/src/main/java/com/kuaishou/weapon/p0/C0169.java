package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;

/* renamed from: com.kuaishou.weapon.p0.ˆ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0169 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public int f374;

    /* renamed from: ʼ  reason: contains not printable characters */
    public int f375;

    /* renamed from: ʽ  reason: contains not printable characters */
    public String f376;

    /* renamed from: ʾ  reason: contains not printable characters */
    public String f377;

    /* renamed from: ʿ  reason: contains not printable characters */
    public String f378;

    /* renamed from: ˆ  reason: contains not printable characters */
    public Context f379;

    /* renamed from: ˈ  reason: contains not printable characters */
    public ClassLoader f380;

    /* renamed from: ˉ  reason: contains not printable characters */
    public String f381;

    /* renamed from: ˊ  reason: contains not printable characters */
    public String f382;

    /* renamed from: ˋ  reason: contains not printable characters */
    public String f383;

    /* renamed from: ˎ  reason: contains not printable characters */
    public String f384;

    /* renamed from: ˏ  reason: contains not printable characters */
    public ActivityInfo[] f385;

    /* renamed from: ˑ  reason: contains not printable characters */
    public String f386;

    /* renamed from: י  reason: contains not printable characters */
    public String f387;

    /* renamed from: ـ  reason: contains not printable characters */
    public String f388;

    /* renamed from: ٴ  reason: contains not printable characters */
    public int f389;

    /* renamed from: ᐧ  reason: contains not printable characters */
    public int f390;

    /* renamed from: ᴵ  reason: contains not printable characters */
    public PackageInfo f391;

    /* renamed from: ᵎ  reason: contains not printable characters */
    public long f392;

    /* renamed from: ᵔ  reason: contains not printable characters */
    public int f393;

    /* renamed from: ᵢ  reason: contains not printable characters */
    public int f394;

    /* renamed from: ⁱ  reason: contains not printable characters */
    public boolean f395;

    /* renamed from: ﹳ  reason: contains not printable characters */
    public int f396;

    /* renamed from: ﹶ  reason: contains not printable characters */
    public int f397 = -1;

    /* renamed from: ﾞ  reason: contains not printable characters */
    public boolean f398;

    public C0169() {
    }

    public C0169(PackageInfo packageInfo, int i, String str, String str2, String str3, String str4) {
        this.f391 = packageInfo;
        this.f374 = i;
        this.f376 = str;
        this.f377 = str2;
        this.f382 = str3;
        this.f383 = str4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0169.class != obj.getClass()) {
            return false;
        }
        String str = this.f376;
        String str2 = ((C0169) obj).f376;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f376;
        return (str == null ? 0 : str.hashCode()) + 31;
    }
}
