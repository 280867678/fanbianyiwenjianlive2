package com.google.android.exoplayer2.util;

import android.util.Base64;
import androidx.core.graphics.PaintCompat;
import androidx.exifinterface.media.ExifInterface;
import com.apk.secury.EncryUtils;
import com.apple.video.common.utils.java.JniUtil;
import com.bumptech.glide.load.model.LazyHeaders;
import com.cxw.comment.base.Ktx;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.p50;
import com.google.android.exoplayer2.util.t50;
import com.google.android.exoplayer2.util.z50;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.d0 */
/* loaded from: classes3.dex */
public final class C1306d0 implements t50 {
    public final Map<String, String> OooO00o = new LinkedHashMap();

    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws IOException {
        z50 z50Var;
        t50.OooO00o oooO00o2;
        C1907tw.OooO0o0(oooO00o, "chain");
        this.OooO00o.clear();
        z50 OooO00o = oooO00o.OooO00o();
        s50 OooOO0 = OooO00o.OooOO0();
        String s50Var = OooOO0.toString();
        C1907tw.OooO0Oo(s50Var, "httpUrl.toString()");
        String str = "formBody.name(i)";
        if (!C1801qy.OooOo00(s50Var, "http://api.3e5dbb.com/", false, 2, null)) {
            z50Var = OooO00o;
            oooO00o2 = oooO00o;
            if (C1801qy.OooOo00(s50Var, "http://lu_new.hitik.org/", false, 2, null)) {
                if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                    String OooO0o0 = C1804r0.OooO0o0();
                    p50.OooO00o oooO00o3 = new p50.OooO00o();
                    if (z50Var.OooO00o() instanceof p50) {
                        a60 OooO00o2 = z50Var.OooO00o();
                        if (OooO00o2 != null) {
                            p50 p50Var = (p50) OooO00o2;
                            int OooOOO0 = p50Var.OooOOO0();
                            for (int i = 0; i < OooOOO0; i++) {
                                Map<String, String> map = this.OooO00o;
                                String OooOO0o = p50Var.OooOO0o(i);
                                C1907tw.OooO0Oo(OooOO0o, str);
                                String OooOOO = p50Var.OooOOO(i);
                                C1907tw.OooO0Oo(OooOOO, "formBody.value(i)");
                                map.put(OooOO0o, OooOOO);
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                        }
                    }
                    this.OooO00o.put("channel", "self");
                    this.OooO00o.put("via", "agent");
                    this.OooO00o.put("bundleId", "com.sunrise");
                    this.OooO00o.put("app_type", "rn");
                    this.OooO00o.put("os_version", "5.1.1");
                    this.OooO00o.put(VersionTable.COLUMN_VERSION, "3.1.8");
                    this.OooO00o.put("oauth_type", "android_rn");
                    this.OooO00o.put("oauth_id", "f894c2ad64702275");
                    String OooO0OO = C1804r0.OooO0Oo().OooO0OO(C1623m.OooO00o(this.OooO00o), C1519j1.OooO0Oo("ᎢᎡᎥᎧᎬᎢᎣᎠ\u13f6ᏳᏰᏴᏳᎭᏱᏱᎢᎬᎤᎦᎧᎧᏱᏳᏱᎧᎡᎣᎬᎤ\u13f7Ꭱ"));
                    oooO00o3.OooO0O0("timestamp", OooO0o0);
                    oooO00o3.OooO0O0("data", OooO0OO);
                    oooO00o3.OooO0O0("sign", C1233b1.OooO0O0(C1449h0.OooO0o0("data=" + OooO0OO + "&timestamp=" + OooO0o0 + C1519j1.OooO0Oo("ᎥᏱᎧᎢᏱᏳᏴ\u13f6ᏰᏳᎤᎦᎦᎭᎡᎭᎦᎠᎣᎤᏴᎡᎣ\u13f7ᎧᎡᎣ\u13f7ᏳᎦᎣᏱ"))));
                    C2122zs zsVar = C2122zs.OooO00o;
                    p50 OooO0OO2 = oooO00o3.OooO0OO();
                    z50.OooO00o OooO0oo = z50Var.OooO0oo();
                    OooO0oo.OooO0o(OooO0OO2);
                    b60 OooO0o02 = oooO00o2.OooO0o0(OooO0oo.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o02, "chain.proceed(request.ne…().post(newBody).build())");
                    return OooO0o02;
                }
            } else if (!C1801qy.OooOo00(s50Var, "https://radioluntan.space/", false, 2, null)) {
                String str2 = "Authorization";
                if (C1801qy.OooOo00(s50Var, "https://a.njsfcw.cn/", false, 2, null)) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("path", "377ab09031863c38");
                    String OooO0oo2 = OooOO0.OooO0oo();
                    C1907tw.OooO0Oo(OooO0oo2, "httpUrl.encodedPath()");
                    hashMap.put("payload", OooO0oo2);
                    z50.OooO00o OooO0oo3 = z50Var.OooO0oo();
                    OooO0oo3.OooO00o(str2, "Bearer eyJ1c2VyX2lkIjozODI3OTg4MCwibGFzdGxvZ2luIjoxNjQ2NzAxMDMyfQ.67b46e3d9c60dc660b84746182087cf4.167d5296a9c4ad6fffa26c544a2cdbf73683b7978c1160f9fd6e019a");
                    OooO0oo3.OooO00o("platform", "Android");
                    OooO0oo3.OooO00o(VersionTable.COLUMN_VERSION, "1.2.6");
                    OooO0oo3.OooO00o("payload", "3706668785");
                    OooO0oo3.OooO00o("ebody", C1733p0.OooO0OO(C1623m.OooO00o(hashMap)));
                    b60 OooO0o03 = oooO00o2.OooO0o0(OooO0oo3.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o03, "chain.proceed(r.build())");
                    return OooO0o03;
                } else if (C1801qy.OooOo00(s50Var, "https://api-al.youliangjiazuo.com/", false, 2, null)) {
                    if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.clear();
                        String OooO0oo4 = OooOO0.OooO0oo();
                        C1907tw.OooO0Oo(OooO0oo4, "httpUrl.encodedPath()");
                        if (OooO0oo4 != null) {
                            String substring = OooO0oo4.substring(1);
                            C1907tw.OooO0Oo(substring, "(this as java.lang.String).substring(startIndex)");
                            hashMap2.put("path", substring);
                            hashMap2.put("timestamp", Long.valueOf(System.currentTimeMillis()));
                            hashMap2.put("platform", "Android");
                            hashMap2.put("device_id", "3d2ab5af-8123-4ef6-879d-8431844a3946");
                            String OooO00o3 = C1483i0.OooO00o("3d2ab5af-8123-4ef6-879d-8431844a3946");
                            C1907tw.OooO0Oo(OooO00o3, "FuLao2Secret.Key(\"3d2ab5…-4ef6-879d-8431844a3946\")");
                            hashMap2.put("key", OooO00o3);
                            hashMap2.put("model", "XiaomiMI 8");
                            byte[] bytes = "3d2ab5af-8123-4ef6-879d-8431844a3946".getBytes(C1411fy.OooO00o);
                            C1907tw.OooO0Oo(bytes, "(this as java.lang.String).getBytes(charset)");
                            String encodeToString = Base64.encodeToString(bytes, 0);
                            C1907tw.OooO0Oo(encodeToString, "Base64.encodeToString(\n …                        )");
                            hashMap2.put("universal_id", encodeToString);
                            byte[] decode = Base64.decode(C1519j1.OooO0Oo("ᏰᏠᏏᏛᎤᏒᏲᎦᏟᏜᏢᏂᏚᏐᏂ\u13fd\u13f8ᏐᎢᏖᎡ\u13f9ᎠᏱᏆᏆᏇᏀᎦᎡᏳᏬᏠᏅᏘᏍ\u13ffᏡᏠ\u13faᏤᏃᏦᎨ"), 0);
                            byte[] bytes2 = "123456789456fdvc".getBytes(C1411fy.OooO00o);
                            C1907tw.OooO0Oo(bytes2, "(this as java.lang.String).getBytes(charset)");
                            String OooO0OO3 = C1483i0.OooO0OO(decode, bytes2, C1623m.OooO00o(hashMap2));
                            p50.OooO00o oooO00o4 = new p50.OooO00o();
                            StringBuilder sb = new StringBuilder();
                            byte[] bytes3 = "123456789456fdvc".getBytes(C1411fy.OooO00o);
                            C1907tw.OooO0Oo(bytes3, "(this as java.lang.String).getBytes(charset)");
                            sb.append(Base64.encodeToString(bytes3, 0));
                            sb.append('.');
                            sb.append(OooO0OO3);
                            oooO00o4.OooO00o("payload", sb.toString());
                            C2122zs zsVar2 = C2122zs.OooO00o;
                            p50 OooO0OO4 = oooO00o4.OooO0OO();
                            z50.OooO00o OooO0oo5 = z50Var.OooO0oo();
                            OooO0oo5.OooO0o(OooO0OO4);
                            b60 OooO0o04 = oooO00o2.OooO0o0(OooO0oo5.OooO0O0());
                            C1907tw.OooO0Oo(OooO0o04, "chain.proceed(request.ne…().post(newBody).build())");
                            return OooO0o04;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://app.clapid.me/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://avapp.clapia.me/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://mtapp.mtaoi.me/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://api.moapi1.club/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://lfapp.jwkcgd.xyz", false, 2, null)) {
                    String valueOf = String.valueOf(System.currentTimeMillis());
                    z50.OooO00o OooO0oo6 = z50Var.OooO0oo();
                    OooO0oo6.OooO00o("deviceId", C1450h1.OooO0Oo(C1450h1.OooO0O0, "OAID", null, 2, null));
                    OooO0oo6.OooO00o(SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, valueOf);
                    if (valueOf != null) {
                        String substring2 = valueOf.substring(3, 8);
                        C1907tw.OooO0Oo(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        OooO0oo6.OooO00o("s", C1233b1.OooO0OO(substring2));
                        String OooO0oo7 = OooOO0.OooO0oo();
                        C1907tw.OooO0Oo(OooO0oo7, "httpUrl.encodedPath()");
                        if (!C1801qy.OooOo00(OooO0oo7, "traveler", false, 2, null)) {
                            if (C1801qy.OooOo00(s50Var, "https://lfapp.jwkcgd.xyz", false, 2, null)) {
                                str2 = "aut";
                            }
                            OooO0oo6.OooO00o(str2, C1450h1.OooO0Oo(C1450h1.OooO0O0, "LLMToken", null, 2, null));
                        }
                        b60 OooO0o05 = oooO00o2.OooO0o0(OooO0oo6.OooO0O0());
                        C1907tw.OooO0Oo(OooO0o05, "chain.proceed(r.build())");
                        return OooO0o05;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                } else if (C1801qy.OooOo00(s50Var, "https://api.sgdd4.xyz/", false, 2, null)) {
                    z50.OooO00o OooO0oo8 = z50Var.OooO0oo();
                    OooO0oo8.OooO00o(str2, C1450h1.OooO0Oo(C1450h1.OooO0O0, "SgToken", null, 2, null));
                    b60 OooO0o06 = oooO00o2.OooO0o0(OooO0oo8.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o06, "chain.proceed(r.build())");
                    return OooO0o06;
                } else if (C1801qy.OooOo00(s50Var, "https://api.0954auto.com/", false, 2, null)) {
                    String valueOf2 = String.valueOf(System.currentTimeMillis());
                    z50.OooO00o OooO0oo9 = z50Var.OooO0oo();
                    OooO0oo9.OooO00o("X-Device-Info", "OPPO/OPPOR17/10.1.1");
                    OooO0oo9.OooO00o("X-Device-ID", "77109957-e88c-4c1f-ab8c-499d9cc2a3c6");
                    OooO0oo9.OooO00o("X-Channel-ID", "share");
                    OooO0oo9.OooO00o("X-TIMESTAMP", valueOf2);
                    OooO0oo9.OooO00o("Connection", "close");
                    OooO0oo9.OooO00o("X-App-Code", "apple");
                    OooO0oo9.OooO00o("X-Api-Version", "v41");
                    OooO0oo9.OooO00o("X-App-Version", "Android/6.2.0");
                    OooO0oo9.OooO00o("X-AUTH-TOKEN", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᏘᎬᎤᏆᏅ", null, 2, null)));
                    OooO0oo9.OooO00o("X-IM-VERSION-V2", "1.0");
                    if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.setLength(0);
                        if (z50Var.OooO00o() instanceof p50) {
                            a60 OooO00o4 = z50Var.OooO00o();
                            if (OooO00o4 != null) {
                                p50 p50Var2 = (p50) OooO00o4;
                                int OooOOO02 = p50Var2.OooOOO0();
                                for (int i2 = 0; i2 < OooOOO02; i2++) {
                                    sb2.append(p50Var2.OooOO0o(i2));
                                    sb2.append(FlacStreamMetadata.SEPARATOR);
                                    sb2.append(p50Var2.OooOO0O(i2));
                                    sb2.append("&");
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                            }
                        }
                        String str3 = ((Object) sb2) + "timestamp=" + valueOf2;
                        Charset charset = C1411fy.OooO00o;
                        if (str3 != null) {
                            byte[] bytes4 = str3.getBytes(charset);
                            C1907tw.OooO0Oo(bytes4, "(this as java.lang.String).getBytes(charset)");
                            byte[] signature = JniUtil.getSignature(bytes4);
                            C1907tw.OooO0Oo(signature, "JniUtil.getSignature(\"${…amp=$time\".toByteArray())");
                            OooO0oo9.OooO00o("X-CODESIGN", new String(signature, C1411fy.OooO00o));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    } else if (C1907tw.OooO00o("GET", z50Var.OooO0oO())) {
                        String str4 = OooOO0.OooOO0() + "&timestamp=" + valueOf2;
                        Charset charset2 = C1411fy.OooO00o;
                        if (str4 != null) {
                            byte[] bytes5 = str4.getBytes(charset2);
                            C1907tw.OooO0Oo(bytes5, "(this as java.lang.String).getBytes(charset)");
                            byte[] signature2 = JniUtil.getSignature(bytes5);
                            C1907tw.OooO0Oo(signature2, "JniUtil.getSignature(\"${…amp=$time\".toByteArray())");
                            OooO0oo9.OooO00o("X-CODESIGN", new String(signature2, C1411fy.OooO00o));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    b60 OooO0o07 = oooO00o2.OooO0o0(OooO0oo9.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o07, "chain.proceed(r.build())");
                    return OooO0o07;
                } else if (C1801qy.OooOo00(s50Var, "https://its.better2021app.com/", false, 2, null)) {
                    z50.OooO00o OooO0oo10 = z50Var.OooO0oo();
                    OooO0oo10.OooO00o(LazyHeaders.Builder.USER_AGENT_HEADER, "91appnew");
                    OooO0oo10.OooO00o("Upgrade-Insecure-Requests", "1");
                    OooO0oo10.OooO00o("Accept-Language", "zh-CN,zh;q=0.9,zh-TW;q=0.8");
                    String OooO0oo11 = OooOO0.OooO0oo();
                    C1907tw.OooO0Oo(OooO0oo11, "httpUrl.encodedPath()");
                    if (C1801qy.OooOo00(OooO0oo11, "view_video.php", false, 2, null)) {
                        OooO0oo10.OooO00o("X-Forwarded-For", C1380f1.OooO0O0.OooO0O0());
                        OooO0oo10.OooO00o("Referer", "https://its.better2021app.com/");
                    }
                    b60 OooO0o08 = oooO00o2.OooO0o0(OooO0oo10.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o08, "chain.proceed(r.build())");
                    return OooO0o08;
                } else if (C1801qy.OooOo00(s50Var, "https://51h40p1q06om979vz9x0.lagoapps.com/", false, 2, null)) {
                    z50.OooO00o OooO0oo12 = z50Var.OooO0oo();
                    String OooO0oo13 = OooOO0.OooO0oo();
                    C1907tw.OooO0Oo(OooO0oo13, "httpUrl.encodedPath()");
                    if (C1801qy.OooOo00(OooO0oo13, "reqplay", false, 2, null)) {
                        OooO0oo12.OooO00o("Cookie", C1519j1.OooO0Oo(C1450h1.OooO0Oo(C1450h1.OooO0O0, "ᎵᏗᏴ\u13fbᏴ\u13fbᏴᏃ\u13fcᏱᏰ\u13fa", null, 2, null)));
                    }
                    b60 OooO0o09 = oooO00o2.OooO0o0(OooO0oo12.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o09, "chain.proceed(r.build())");
                    return OooO0o09;
                } else if (C1801qy.OooOo00(s50Var, "https://api.18beaa.com/", false, 2, null)) {
                    if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                        if (z50Var.OooO00o() instanceof p50) {
                            a60 OooO00o5 = z50Var.OooO00o();
                            if (OooO00o5 != null) {
                                p50 p50Var3 = (p50) OooO00o5;
                                int OooOOO03 = p50Var3.OooOOO0();
                                for (int i3 = 0; i3 < OooOOO03; i3++) {
                                    Map<String, String> map2 = this.OooO00o;
                                    String OooOO0o2 = p50Var3.OooOO0o(i3);
                                    C1907tw.OooO0Oo(OooOO0o2, str);
                                    String OooOOO2 = p50Var3.OooOOO(i3);
                                    C1907tw.OooO0Oo(OooOOO2, "formBody.value(i)");
                                    map2.put(OooOO0o2, OooOOO2);
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                            }
                        }
                        this.OooO00o.put("appId", "1");
                        this.OooO00o.put("osType", ExifInterface.GPS_MEASUREMENT_2D);
                        this.OooO00o.put("product", "1");
                        this.OooO00o.put("sysVer", "5.1.1");
                        Map<String, String> map3 = this.OooO00o;
                        String OooO0o010 = C1804r0.OooO0o0();
                        C1907tw.OooO0Oo(OooO0o010, "SecretManager.getSecondTime()");
                        map3.put("time", OooO0o010);
                        this.OooO00o.put("marketChannel", "com.hhhhlianzai.app");
                        this.OooO00o.put("udid", "f91ad2b2-0886-3a03-a27e-00d6e5ab7cf0");
                        this.OooO00o.put("token", "3cfe8d3d7b87695046e1cac784d528d6");
                        this.OooO00o.put("ver", "3.0.5");
                        this.OooO00o.put("packageName", "com.hhhhlianzai.app");
                        this.OooO00o.put("sign", "155770E74AAD3D663BD916F26D915AF5");
                        HashMap hashMap3 = new HashMap();
                        String OooO0O0 = C1518j0.OooO0O0(C1623m.OooO00o(this.OooO00o));
                        C1907tw.OooO0Oo(OooO0O0, "HhLzSecret.encrypt(paramsMap.toJson())");
                        hashMap3.put("c", OooO0O0);
                        z50.OooO00o OooO0oo14 = z50Var.OooO0oo();
                        OooO0oo14.OooO0o(a60.OooO0OO(u50.OooO0Oo("application/json; charset=utf-8"), C1623m.OooO00o(hashMap3)));
                        b60 OooO0o011 = oooO00o2.OooO0o0(OooO0oo14.OooO0O0());
                        C1907tw.OooO0Oo(OooO0o011, "chain.proceed(r.build())");
                        return OooO0o011;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api4.kuaihuoapi.com/", false, 2, null)) {
                    z50.OooO00o OooO0oo15 = z50Var.OooO0oo();
                    OooO0oo15.OooO00o("appVersion", "9.0");
                    OooO0oo15.OooO00o("client", "1");
                    OooO0oo15.OooO00o("tenant", "05");
                    OooO0oo15.OooO00o("matchid", "7b4b521b42f2f82721eedb3273636245");
                    OooO0oo15.OooO00o(PaintCompat.EM_STRING, "1");
                    OooO0oo15.OooO00o("phoneIp", "172.17.100.98");
                    OooO0oo15.OooO00o("m2", "mmp777");
                    if (!C1907tw.OooO00o(OooOO0.OooO0oo(), "sysOther/addMemberLabel")) {
                        OooO0oo15.OooO00o(str2, "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiIyMDIyMDYxMzIxNjQzMjEiLCJleHAiOjIyNTk5MTY1OTEsImlhdCI6MTY1NTExNjU5MSwibWF0Y2hJZCI6IjdiNGI1MjFiNDJmMmY4MjcyMWVlZGIzMjczNjM2MjQ1In0.OXHJWDDL5ukCYa2l37qt71ffAc-iG2bTM-E8LFzv-sdsgn-SkhUggvYGIyg1cs3gRaG-CFBQwc24BVDOADt3nQ");
                        OooO0oo15.OooO00o("token", "Bearer_eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiIyMDIyMDYxMzIxNjQzMjEiLCJleHAiOjIyNTk5MTY1OTEsImlhdCI6MTY1NTExNjU5MSwibWF0Y2hJZCI6IjdiNGI1MjFiNDJmMmY4MjcyMWVlZGIzMjczNjM2MjQ1In0.OXHJWDDL5ukCYa2l37qt71ffAc-iG2bTM-E8LFzv-sdsgn-SkhUggvYGIyg1cs3gRaG-CFBQwc24BVDOADt3nQ");
                    }
                    if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                        if (z50Var.OooO00o() instanceof p50) {
                            a60 OooO00o6 = z50Var.OooO00o();
                            if (OooO00o6 != null) {
                                p50 p50Var4 = (p50) OooO00o6;
                                int OooOOO04 = p50Var4.OooOOO0();
                                for (int i4 = 0; i4 < OooOOO04; i4++) {
                                    Map<String, String> map4 = this.OooO00o;
                                    String OooOO0o3 = p50Var4.OooOO0o(i4);
                                    C1907tw.OooO0Oo(OooOO0o3, str);
                                    String OooOOO3 = p50Var4.OooOOO(i4);
                                    C1907tw.OooO0Oo(OooOOO3, "formBody.value(i)");
                                    map4.put(OooOO0o3, OooOOO3);
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                            }
                        }
                        HashMap hashMap4 = new HashMap();
                        hashMap4.clear();
                        String mediaCode = EncryUtils.getMediaCode(Ktx.OooO0o0.OooO00o(), C1623m.OooO00o(C1840s0.OooO0Oo(Ktx.OooO0o0.OooO00o(), this.OooO00o)));
                        C1907tw.OooO0Oo(mediaCode, "EncryUtils.getMediaCode(…n()\n                    )");
                        hashMap4.put("ct", mediaCode);
                        OooO0oo15.OooO0o(a60.OooO0OO(u50.OooO0Oo("application/json; charset=utf-8"), C1623m.OooO00o(hashMap4)));
                        b60 OooO0o012 = oooO00o2.OooO0o0(OooO0oo15.OooO0O0());
                        C1907tw.OooO0Oo(OooO0o012, "chain.proceed(r.build())");
                        return OooO0o012;
                    }
                    b60 OooO0o013 = oooO00o2.OooO0o0(OooO0oo15.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o013, "chain.proceed(r.build())");
                    return OooO0o013;
                } else if (C1801qy.OooOo00(s50Var, "http://150.109.70.237:8099/", false, 2, null)) {
                    if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                        p50.OooO00o oooO00o5 = new p50.OooO00o();
                        if (z50Var.OooO00o() instanceof p50) {
                            a60 OooO00o7 = z50Var.OooO00o();
                            if (OooO00o7 != null) {
                                p50 p50Var5 = (p50) OooO00o7;
                                int OooOOO05 = p50Var5.OooOOO0();
                                for (int i5 = 0; i5 < OooOOO05; i5++) {
                                    Map<String, String> map5 = this.OooO00o;
                                    String OooOO0o4 = p50Var5.OooOO0o(i5);
                                    C1907tw.OooO0Oo(OooOO0o4, str);
                                    String OooOOO4 = p50Var5.OooOOO(i5);
                                    C1907tw.OooO0Oo(OooOOO4, "formBody.value(i)");
                                    map5.put(OooOO0o4, OooOOO4);
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                            }
                        }
                        String OooO0o014 = C1554k0.OooO0o0(C1623m.OooO00o(this.OooO00o));
                        oooO00o5.OooO0O0("_app_version", "9.9.9");
                        oooO00o5.OooO0O0("_device_type", "OPPOR17");
                        oooO00o5.OooO0O0("_device_version", "10");
                        oooO00o5.OooO0O0("_sdk_version", "30");
                        oooO00o5.OooO0O0("data", OooO0o014);
                        String str5 = ("_app_version=9.9.9&_device_type=OPPOR17&_device_version=10&_sdk_version=30&data=" + OooO0o014) + "maomi_pass_xyz";
                        Charset charset3 = C1411fy.OooO00o;
                        if (str5 != null) {
                            byte[] bytes6 = str5.getBytes(charset3);
                            C1907tw.OooO0Oo(bytes6, "(this as java.lang.String).getBytes(charset)");
                            oooO00o5.OooO0O0("sig", C1554k0.OooO0O0(C1554k0.OooO0oO(bytes6)));
                            C2122zs zsVar3 = C2122zs.OooO00o;
                            p50 OooO0OO5 = oooO00o5.OooO0OO();
                            z50.OooO00o OooO0oo16 = z50Var.OooO0oo();
                            OooO0oo16.OooO0o(OooO0OO5);
                            b60 OooO0o015 = oooO00o2.OooO0o0(OooO0oo16.OooO0O0());
                            C1907tw.OooO0Oo(OooO0o015, "chain.proceed(request.ne…().post(newBody).build())");
                            return OooO0o015;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://jk.b788da.com/", false, 2, null) && C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                    p50.OooO00o oooO00o6 = new p50.OooO00o();
                    if (z50Var.OooO00o() instanceof p50) {
                        a60 OooO00o8 = z50Var.OooO00o();
                        if (OooO00o8 != null) {
                            p50 p50Var6 = (p50) OooO00o8;
                            int OooOOO06 = p50Var6.OooOOO0();
                            for (int i6 = 0; i6 < OooOOO06; i6++) {
                                Map<String, String> map6 = this.OooO00o;
                                String OooOO0o5 = p50Var6.OooOO0o(i6);
                                C1907tw.OooO0Oo(OooOO0o5, str);
                                String OooOOO5 = p50Var6.OooOOO(i6);
                                C1907tw.OooO0Oo(OooOOO5, "formBody.value(i)");
                                map6.put(OooOO0o5, OooOOO5);
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                        }
                    }
                    if (C1907tw.OooO00o(OooOO0.OooO0oo(), "/v1_2_1/videoInfo") || C1907tw.OooO00o(OooOO0.OooO0oo(), "v1_2_1/shortVideoDetail")) {
                        this.OooO00o.put("device_number", C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZltDeviceNumber", null, 2, null));
                        this.OooO00o.put("userToken", C1450h1.OooO0Oo(C1450h1.OooO0O0, "ZltToken", null, 2, null));
                    } else if (C1907tw.OooO00o(OooOO0.OooO0oo(), "/v1_2_1/authorization")) {
                        String OooO00o9 = C1380f1.OooO0O0.OooO00o(16);
                        this.OooO00o.put("device_number", OooO00o9);
                        C1450h1.OooO0O0.OooO0o0("ZltDeviceNumber", OooO00o9);
                    } else {
                        this.OooO00o.put("device_number", "f894c2ad64701411");
                        this.OooO00o.put("userToken", C1450h1.OooO0O0.OooO0OO("ZltToken", "eyJ1c2VyX3V1aWQiOiJjNjI5YmZlMzZiMWM0MDY3ODMzMjQxZGRkNWZkYTE2NiJ9"));
                    }
                    this.OooO00o.put("app_version", "1.3.7");
                    this.OooO00o.put("model", "Android@MI 9");
                    this.OooO00o.put(VersionTable.COLUMN_VERSION, "5.1.1");
                    this.OooO00o.put("channel", "channel");
                    this.OooO00o.put("umeng_channel", "IP001");
                    this.OooO00o.put("platform", "1");
                    HashMap hashMap5 = new HashMap();
                    hashMap5.clear();
                    hashMap5.put("key", C1519j1.OooO00o.OooO0OO(24));
                    hashMap5.put("iv", C1519j1.OooO00o.OooO0OO(8));
                    oooO00o6.OooO00o("encrypt_key", C1912u0.OooO0Oo(C1623m.OooO00o(hashMap5)));
                    oooO00o6.OooO00o("encrypt_data", C1912u0.OooO0OO(C1623m.OooO00o(this.OooO00o), (String) hashMap5.get("key"), (String) hashMap5.get("iv")));
                    C2122zs zsVar4 = C2122zs.OooO00o;
                    p50 OooO0OO6 = oooO00o6.OooO0OO();
                    z50.OooO00o OooO0oo17 = z50Var.OooO0oo();
                    OooO0oo17.OooO00o("aaaaa", "aaaaa");
                    OooO0oo17.OooO00o("platform", "1");
                    OooO0oo17.OooO00o("la", "8");
                    OooO0oo17.OooO00o("app_version", "1.3.7");
                    OooO0oo17.OooO00o("path", OooOO0.OooO0oo());
                    OooO0oo17.OooO00o("packageName", "com.ujhxcqgg.ccsfpf");
                    OooO0oo17.OooO00o("timestamp", String.valueOf(System.currentTimeMillis()));
                    OooO0oo17.OooO0o(OooO0OO6);
                    b60 OooO0o016 = oooO00o2.OooO0o0(OooO0oo17.OooO0O0());
                    C1907tw.OooO0Oo(OooO0o016, "chain.proceed(r.build())");
                    return OooO0o016;
                }
            } else if (C1907tw.OooO00o("POST", z50Var.OooO0oO())) {
                p50.OooO00o oooO00o7 = new p50.OooO00o();
                if (z50Var.OooO00o() instanceof p50) {
                    a60 OooO00o10 = z50Var.OooO00o();
                    if (OooO00o10 != null) {
                        p50 p50Var7 = (p50) OooO00o10;
                        int OooOOO07 = p50Var7.OooOOO0();
                        for (int i7 = 0; i7 < OooOOO07; i7++) {
                            Map<String, String> map7 = this.OooO00o;
                            String OooOO0o6 = p50Var7.OooOO0o(i7);
                            C1907tw.OooO0Oo(OooOO0o6, str);
                            String OooOOO6 = p50Var7.OooOOO(i7);
                            C1907tw.OooO0Oo(OooOOO6, "formBody.value(i)");
                            map7.put(OooOO0o6, OooOOO6);
                        }
                        oooO00o7.OooO00o("request", C1877t0.OooO0O0(C1623m.OooO00o(this.OooO00o)));
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                    }
                }
                C2122zs zsVar5 = C2122zs.OooO00o;
                p50 OooO0OO7 = oooO00o7.OooO0OO();
                z50.OooO00o OooO0oo18 = z50Var.OooO0oo();
                OooO0oo18.OooO00o("APPIMAGE", "100");
                OooO0oo18.OooO00o("APP-PAYMENT-CHECK", "1");
                OooO0oo18.OooO00o("Origin", "https://yuepmaa.space");
                OooO0oo18.OooO00o("DOMAIN", "");
                OooO0oo18.OooO00o("VERSIONCODE", "19X2");
                OooO0oo18.OooO00o("PACKAGENAME", "com.bbs.radio");
                OooO0oo18.OooO00o("VERSIONNAME", "1.0.0");
                OooO0oo18.OooO00o("APPTOKEN", "");
                OooO0oo18.OooO00o("APPUID", "");
                OooO0oo18.OooO0o(OooO0OO7);
                b60 OooO0o017 = oooO00o2.OooO0o0(OooO0oo18.OooO0O0());
                C1907tw.OooO0Oo(OooO0o017, "chain.proceed(r.build())");
                return OooO0o017;
            }
        } else if (C1907tw.OooO00o("POST", OooO00o.OooO0oO())) {
            String OooO0Oo = C1450h1.OooO0Oo(C1450h1.OooO0O0, C1519j1.OooO0Oo("ᏆᏲᏥᏁ\u13fa\u13feᏰ\u13fb"), null, 2, null);
            p50.OooO00o oooO00o8 = new p50.OooO00o();
            if (OooO00o.OooO00o() instanceof p50) {
                a60 OooO00o11 = OooO00o.OooO00o();
                if (OooO00o11 != null) {
                    p50 p50Var8 = (p50) OooO00o11;
                    int OooOOO08 = p50Var8.OooOOO0();
                    for (int i8 = 0; i8 < OooOOO08; i8++) {
                        OooOOO08 = OooOOO08;
                        OooO00o = OooO00o;
                        oooO00o8.OooO00o(p50Var8.OooOO0o(i8), p50Var8.OooOOO(i8));
                        Map<String, String> map8 = this.OooO00o;
                        String OooOO0o7 = p50Var8.OooOO0o(i8);
                        C1907tw.OooO0Oo(OooOO0o7, str);
                        str = str;
                        String OooOOO7 = p50Var8.OooOOO(i8);
                        C1907tw.OooO0Oo(OooOOO7, "formBody.value(i)");
                        map8.put(OooOO0o7, OooOOO7);
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type okhttp3.FormBody");
                }
            }
            z50 z50Var2 = OooO00o;
            this.OooO00o.put("sys_version", "9");
            this.OooO00o.put("device_number", "20c6398d3cb2dd81");
            this.OooO00o.put("screen_size", "1080x2280");
            this.OooO00o.put("hm", "008-api");
            this.OooO00o.put("model", "Android@MI 9");
            this.OooO00o.put(VersionTable.COLUMN_VERSION, "5.1.1");
            this.OooO00o.put("platform", "1");
            if (OooO0Oo.length() > 0) {
                this.OooO00o.put("userToken", OooO0Oo);
            }
            HashMap hashMap6 = new HashMap();
            hashMap6.clear();
            hashMap6.put("key", C1519j1.OooO00o.OooO0OO(24));
            hashMap6.put("iv", C1519j1.OooO00o.OooO0OO(8));
            oooO00o8.OooO00o("encrypt_key", C1912u0.OooO0Oo(C1623m.OooO00o(hashMap6)));
            oooO00o8.OooO00o("encrypt_data", C1912u0.OooO0OO(C1623m.OooO00o(this.OooO00o), (String) hashMap6.get("key"), (String) hashMap6.get("iv")));
            oooO00o8.OooO00o("sys_version", "9");
            oooO00o8.OooO00o("device_number", "20c6398d3cb2dd81");
            oooO00o8.OooO00o("screen_size", "1080x2280");
            oooO00o8.OooO00o("hm", "008-api");
            oooO00o8.OooO00o("model", "Xiaomi@MI 8 Lite");
            oooO00o8.OooO00o(VersionTable.COLUMN_VERSION, "1.2.7");
            oooO00o8.OooO00o("platform", "1");
            oooO00o8.OooO00o("userToken", "eyJ1c2VyX3V1aWQiOiI1Njg5M2Q5Ni00YmZiLTRjZjMtOTNkNS0yNGNkMDlhYjcwZGYifQ==");
            C2122zs zsVar6 = C2122zs.OooO00o;
            p50 OooO0OO8 = oooO00o8.OooO0OO();
            z50.OooO00o OooO0oo19 = z50Var2.OooO0oo();
            OooO0oo19.OooO0o(OooO0OO8);
            b60 OooO0o018 = oooO00o.OooO0o0(OooO0oo19.OooO0O0());
            C1907tw.OooO0Oo(OooO0o018, "chain.proceed(request.ne…().post(newBody).build())");
            return OooO0o018;
        } else {
            z50Var = OooO00o;
            oooO00o2 = oooO00o;
        }
        b60 OooO0o019 = oooO00o2.OooO0o0(z50Var);
        C1907tw.OooO0Oo(OooO0o019, "chain.proceed(request)");
        return OooO0o019;
    }
}
