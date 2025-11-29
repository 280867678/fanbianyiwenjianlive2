package com.kuaishou.weapon.p0;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼי  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0104 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public String f103;

    /* renamed from: ʼ  reason: contains not printable characters */
    public String f104;

    /* renamed from: ʽ  reason: contains not printable characters */
    public String f105;

    /* renamed from: ʾ  reason: contains not printable characters */
    public String f106;

    /* renamed from: ʿ  reason: contains not printable characters */
    public String f107;

    /* renamed from: ˆ  reason: contains not printable characters */
    public String f108;

    /* renamed from: ˈ  reason: contains not printable characters */
    public String f109;

    /* renamed from: ˉ  reason: contains not printable characters */
    public String f110;

    /* renamed from: ˊ  reason: contains not printable characters */
    public String f111;

    /* renamed from: ˋ  reason: contains not printable characters */
    public String f112;

    /* renamed from: ˎ  reason: contains not printable characters */
    public String f113;

    /* renamed from: ˏ  reason: contains not printable characters */
    public String f114;

    public C0104(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        this.f111 = sb.toString();
        this.f105 = str;
        this.f109 = str2;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String m1563(Context context) {
        try {
            String str = WeaponHI.sKDeviceId;
            if (!TextUtils.isEmpty(str)) {
                C0224.f717 = 1;
                return str;
            }
        } catch (Exception unused) {
        }
        try {
            C0145 m1703 = C0145.m1703(context);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            if (m1722 || m17222) {
                String str2 = "ANDROID_" + Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (!TextUtils.isEmpty(str2)) {
                    C0224.f717 = 3;
                    return str2;
                }
            }
        } catch (Exception unused2) {
        }
        C0224.f717 = 4;
        return "";
    }

    /* renamed from: ˑ  reason: contains not printable characters */
    private JSONObject m1564() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("1", this.f103);
            jSONObject.put("2", this.f104);
            jSONObject.put("3", this.f105);
            jSONObject.put("4", this.f106);
            jSONObject.put("5", this.f107);
            jSONObject.put("6", this.f108);
            jSONObject.put("7", this.f109);
            jSONObject.put("8", this.f110);
            jSONObject.put("9", this.f111);
            jSONObject.put("11", this.f112);
            jSONObject.put("12", this.f114);
            jSONObject.put("13", "com.kuaishou.weapon");
            jSONObject.put("14", WeaponHI.sKSSdkver);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: י  reason: contains not printable characters */
    public static String m1565() {
        try {
            return !TextUtils.isEmpty(WeaponHI.skProductName) ? WeaponHI.skProductName : "UNKNOWN_PRODUCT";
        } catch (Exception unused) {
            return "UNKNOWN_PRODUCT";
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1566() {
        return this.f114;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1567(Context context) {
        try {
            m1576(m1563(context));
            m1588(m1565());
            m1572(C0204.m2205(context));
            m1570(C0204.m2204(context));
            m1582(C0204.m2206(context));
            m1586("5.0.0");
            m1578(C0081.m1519(context));
            m1568(WeaponHI.sKSAppkey);
            return m1564();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public void m1568(String str) {
        this.f114 = str;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1569() {
        return this.f107;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public void m1570(String str) {
        this.f107 = str;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public String m1571() {
        return this.f106;
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public void m1572(String str) {
        this.f106 = str;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public String m1573() {
        return this.f113;
    }

    /* renamed from: ʾ  reason: contains not printable characters */
    public void m1574(String str) {
        this.f113 = str;
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public String m1575() {
        return this.f103;
    }

    /* renamed from: ʿ  reason: contains not printable characters */
    public void m1576(String str) {
        this.f103 = str;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public String m1577() {
        return this.f112;
    }

    /* renamed from: ˆ  reason: contains not printable characters */
    public void m1578(String str) {
        this.f112 = str;
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public String m1579() {
        return this.f105;
    }

    /* renamed from: ˈ  reason: contains not printable characters */
    public void m1580(String str) {
        this.f105 = str;
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    public String m1581() {
        return this.f108;
    }

    /* renamed from: ˉ  reason: contains not printable characters */
    public void m1582(String str) {
        this.f108 = str;
    }

    /* renamed from: ˊ  reason: contains not printable characters */
    public String m1583() {
        return this.f109;
    }

    /* renamed from: ˊ  reason: contains not printable characters */
    public void m1584(String str) {
        this.f109 = str;
    }

    /* renamed from: ˋ  reason: contains not printable characters */
    public String m1585() {
        return this.f110;
    }

    /* renamed from: ˋ  reason: contains not printable characters */
    public void m1586(String str) {
        this.f110 = str;
    }

    /* renamed from: ˎ  reason: contains not printable characters */
    public String m1587() {
        return this.f104;
    }

    /* renamed from: ˎ  reason: contains not printable characters */
    public void m1588(String str) {
        this.f104 = str;
    }

    /* renamed from: ˏ  reason: contains not printable characters */
    public String m1589() {
        return this.f111;
    }

    /* renamed from: ˏ  reason: contains not printable characters */
    public void m1590(String str) {
        this.f111 = str;
    }
}
