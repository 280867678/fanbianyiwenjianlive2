package com.kuaishou.weapon.p0;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.kuaishou.weapon.p0.jni.Engine;
import com.kwad.components.offline.api.core.api.INet;
import com.kwad.sdk.c.b;
import java.net.InetAddress;
import java.net.UnknownHostException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.kuaishou.weapon.p0.ʼٴ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0106 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public Context f117;

    public C0106(Context context) {
        this.f117 = context;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private JSONObject m1593() {
        try {
            System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            C0145 m1703 = C0145.m1703(this.f117);
            boolean m1722 = m1703.m1722("a1_p_s_p_s");
            boolean m17222 = m1703.m1722("a1_p_s_p_s_c_b");
            C0216 c0216 = new C0216(this.f117);
            jSONObject.put("0", c0216.m2283());
            jSONObject.put("1", c0216.m2273());
            jSONObject.put("2", c0216.m2279());
            jSONObject.put("3", c0216.m2281());
            jSONObject.put("24", c0216.m2282());
            jSONObject.put("35", C0201.m2144() ? 1 : 0);
            jSONObject.put("36", C0201.m2145(this.f117) ? 1 : 0);
            Object m2268 = C0214.m2268(this.f117);
            if (m2268 != null) {
                jSONObject.put("4", m2268);
            }
            if (C0145.m1703(this.f117).m1706(C0145.f224, 0) == 1 && (m1722 || m17222)) {
                jSONObject.put("25", C0225.m2329(this.f117) ? 1 : 0);
            }
            C0203 c0203 = new C0203();
            jSONObject.put("7", c0203.m2158() ? 1 : 0);
            boolean m2161 = c0203.m2161(this.f117);
            jSONObject.put("8", m2161 ? 1 : 0);
            if (m2161) {
                jSONObject.put("61", c0203.m2160(this.f117));
            }
            jSONObject.put("10", c0203.m2163(this.f117));
            jSONObject.put("11", c0203.m2159(this.f117));
            C0208 c0208 = new C0208();
            jSONObject.put("26", c0208.m2233("cpuinfo") ? 1 : 0);
            jSONObject.put("27", c0208.m2233("meminfo") ? 1 : 0);
            C0207 c0207 = new C0207();
            jSONObject.put("65", c0207.m2229() ? 1 : 0);
            boolean m2228 = c0207.m2228();
            jSONObject.put("66", m2228 ? 1 : 0);
            if (m2228) {
                jSONObject.put("67", c0207.m2230() ? 1 : 0);
            }
            jSONObject.put("68", c0207.m2226() ? 1 : 0);
            jSONObject.put("69", c0207.m2225());
            jSONObject.put("101", c0207.m2227() ? 1 : 0);
            jSONObject.put("102", c0207.m2224() ? 1 : 0);
            jSONObject.put("99", new C0210().m2251());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("03007", C0083.m1525(this.f117));
            jSONObject2.put("03014", C0204.m2189(this.f117));
            jSONObject2.put("03020", C0083.m1523(this.f117));
            jSONObject2.put("03030", C0222.m2318(this.f117));
            jSONObject.put("51", jSONObject2);
            jSONObject.put("107", new C0209().m2245());
            jSONObject.put("60", C0201.m2147(this.f117) ? 1 : 0);
            try {
                jSONObject.put("11028", WeaponHI.sKSSdkver);
                jSONObject.put("11301", C0204.m2181(b.t().q()));
                jSONObject.put("11302", C0204.m2181(b.t().r()));
                jSONObject.put("11303", C0204.m2181(b.t().s()));
                jSONObject.put("11002", Engine.soVersion);
            } catch (Throwable unused) {
            }
            return jSONObject;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1594(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String hostAddress = InetAddress.getByName(C0151.m1764(str)).getHostAddress();
            try {
                if (!TextUtils.isEmpty(hostAddress)) {
                    if (hostAddress.contains(Consts.DOT)) {
                        return hostAddress;
                    }
                }
                return "";
            } catch (UnknownHostException unused) {
                return hostAddress;
            }
        } catch (UnknownHostException unused2) {
            return "";
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public String m1595(String str) {
        JSONObject m1567;
        JSONObject m1593;
        try {
            C0104 c0104 = new C0104(str, C0102.f82);
            String m1764 = C0151.m1764(C0116.f138);
            String m1594 = m1594(m1764);
            if (TextUtils.isEmpty(m1594) || (m1567 = c0104.m1567(this.f117)) == null) {
                return null;
            }
            String str2 = C0116.f145 + "?" + C0126.m1677(this.f117);
            if (C0116.m1615() && C0116.f138.contains(INet.HostType.API)) {
                str2 = "/api" + str2;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, m1594);
            jSONObject.put("host", m1764);
            jSONObject.put("path", str2);
            String str3 = WeaponHI.cookieData;
            if (!TextUtils.isEmpty(str3) && str3.length() > 10) {
                jSONObject.put("cookie", str3);
            }
            jSONObject.put(TtmlNode.TAG_HEAD, m1567);
            StringBuilder sb = new StringBuilder();
            sb.append("sdk=" + Build.VERSION.SDK_INT);
            jSONObject.put("parame", sb.toString());
            if (str.equals(C0102.f80) && (m1593 = m1593()) != null) {
                jSONObject.put("sjd", m1593);
            }
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
