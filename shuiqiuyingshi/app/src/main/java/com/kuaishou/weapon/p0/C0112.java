package com.kuaishou.weapon.p0;

import android.location.Location;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼᵔ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0112 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public C0113 f131 = new C0113();

    /* renamed from: ʻ  reason: contains not printable characters */
    public JSONObject m1605() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0113 c0113 = new C0113();
            int m1612 = c0113.m1612(TelephonyManager.class, "getDeviceId", new Object[0]);
            if (m1612 > 0) {
                jSONObject.put("0", m1612);
            }
            int m16122 = c0113.m1612(TelephonyManager.class, "getSubscriberId", new Object[0]);
            if (m16122 > 0) {
                jSONObject.put("1", m16122);
            }
            int m16123 = c0113.m1612(TelephonyManager.class, "getSimSerialNumber", new Object[0]);
            if (m16123 > 0) {
                jSONObject.put("2", m16123);
            }
            int m16124 = c0113.m1612(Location.class, "getLatitude", new Object[0]);
            if (m16124 > 0) {
                jSONObject.put("3", m16124);
            }
            int m16125 = c0113.m1612(Location.class, "getLongitude", new Object[0]);
            if (m16125 > 0) {
                jSONObject.put("4", m16125);
            }
            int m16126 = c0113.m1612(WifiInfo.class, "getMacAddress", new Object[0]);
            if (m16126 > 0) {
                jSONObject.put("6", m16126);
            }
            int m16127 = c0113.m1612(WifiInfo.class, "getBSSID", new Object[0]);
            if (m16127 > 0) {
                jSONObject.put("7", m16127);
            }
            int m16128 = c0113.m1612(WifiInfo.class, "getRssi", new Object[0]);
            if (m16128 > 0) {
                jSONObject.put("8", m16128);
            }
            int m16129 = c0113.m1612(JSONObject.class, "toString", new Object[0]);
            if (m16129 > 0) {
                jSONObject.put("9", m16129);
            }
            if (jSONObject.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public JSONObject m1606() {
        try {
            JSONObject jSONObject = new JSONObject();
            int m1610 = this.f131.m1610();
            if (m1610 <= 0) {
                return null;
            }
            int m1611 = this.f131.m1611(m1610, TelephonyManager.class, "getDeviceId", new Object[0]);
            if (m1611 > 0) {
                jSONObject.put("0", m1611);
            }
            int m16112 = this.f131.m1611(m1610, TelephonyManager.class, "getSubscriberId", new Object[0]);
            if (m16112 > 0) {
                jSONObject.put("1", m16112);
            }
            int m16113 = this.f131.m1611(m1610, TelephonyManager.class, "getSimSerialNumber", new Object[0]);
            if (m16113 > 0) {
                jSONObject.put("2", m16113);
            }
            int m16114 = this.f131.m1611(m1610, Location.class, "getLatitude", new Object[0]);
            if (m16114 > 0) {
                jSONObject.put("3", m16114);
            }
            int m16115 = this.f131.m1611(m1610, Location.class, "getLongitude", new Object[0]);
            if (m16115 > 0) {
                jSONObject.put("4", m16115);
            }
            int m16116 = this.f131.m1611(m1610, WifiInfo.class, "getMacAddress", new Object[0]);
            if (m16116 > 0) {
                jSONObject.put("6", m16116);
            }
            int m16117 = this.f131.m1611(m1610, WifiInfo.class, "getBSSID", new Object[0]);
            if (m16117 > 0) {
                jSONObject.put("7", m16117);
            }
            int m16118 = this.f131.m1611(m1610, WifiInfo.class, "getRssi", new Object[0]);
            if (m16118 > 0) {
                jSONObject.put("8", m16118);
            }
            int m16119 = this.f131.m1611(m1610, JSONObject.class, "toString", new Object[0]);
            if (m16119 > 0) {
                jSONObject.put("9", m16119);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
