package com.google.android.exoplayer2.util;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationCompatJellybean;
import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.t50;
import java.nio.charset.Charset;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: com.google.android.exoplayer2.util.e0 */
/* loaded from: classes3.dex */
public final class C1342e0 implements t50 {
    @Override // com.google.android.exoplayer2.util.t50
    public b60 OooO00o(t50.OooO00o oooO00o) throws Exception {
        String str;
        String str2;
        c60 OooO00o;
        C1907tw.OooO0o0(oooO00o, "chain");
        z50 OooO00o2 = oooO00o.OooO00o();
        s50 OooOO0 = OooO00o2.OooOO0();
        String s50Var = OooOO0.toString();
        C1907tw.OooO0Oo(s50Var, "httpUrl.toString()");
        b60 OooO0o0 = oooO00o.OooO0o0(OooO00o2);
        boolean OooOo00 = C1801qy.OooOo00(s50Var, C1450h1.OooO0O0.OooO0OO("MhSpUrl", "http://api1111.gugelong.com/"), false, 2, null);
        String str3 = NotificationCompat.CATEGORY_STATUS;
        if (OooOo00 || C1801qy.OooOo00(s50Var, "http://api1111.gugelong.com/", false, 2, null)) {
            str = "response";
            c60 OooO00o3 = OooO0o0.OooO00o();
            if (OooO00o3 != null) {
                byte[] OooO0OO = OooO00o3.OooO0OO();
                C1907tw.OooO0Oo(OooO0OO, "responseBody.bytes()");
                JSONObject jSONObject = new JSONObject(C1660n0.OooO00o(new String(OooO0OO, C1411fy.OooO00o)));
                if (jSONObject.getInt(str3) == 0 || jSONObject.getInt(str3) == 1) {
                    jSONObject.remove(str3);
                    jSONObject.put("code", 0);
                }
                b60.OooO00o OooOOO = OooO0o0.OooOOO();
                OooOOO.OooO0O0(c60.OooOOO0(OooO00o3.OooOO0(), jSONObject.toString()));
                b60 OooO0OO2 = OooOOO.OooO0OO();
                C1907tw.OooO0Oo(OooO0OO2, "response.newBuilder()\n  …                 .build()");
                return OooO0OO2;
            }
        } else {
            if (C1801qy.OooOo00(s50Var, "https://api-al.youliangjiazuo.com/", false, 2, null)) {
                str2 = "response";
            } else if (C1801qy.OooOo00(s50Var, "media/480", false, 2, null)) {
                str2 = "response";
                str3 = str3;
            } else {
                if (C1801qy.OooOo00(s50Var, "https://jk.b788da.com/", false, 2, null)) {
                    c60 OooO00o4 = OooO0o0.OooO00o();
                    if (OooO00o4 != null) {
                        byte[] OooO0OO3 = OooO00o4.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO3, "body.bytes()");
                        JSONObject jSONObject2 = new JSONObject(new String(OooO0OO3, C1411fy.OooO00o));
                        if (!jSONObject2.has("encrypt_key") || !jSONObject2.has("encrypt_data")) {
                            C2122zs zsVar = C2122zs.OooO00o;
                        } else {
                            JSONObject jSONObject3 = new JSONObject(C1912u0.OooO0O0(jSONObject2.getString("encrypt_key")));
                            String OooO00o5 = C1912u0.OooO00o(jSONObject2.getString("encrypt_data"), jSONObject3.getString("key"), jSONObject3.getString("iv"));
                            b60.OooO00o OooOOO2 = OooO0o0.OooOOO();
                            OooOOO2.OooO0O0(c60.OooOOO0(OooO00o4.OooOO0(), OooO00o5.toString()));
                            b60 OooO0OO4 = OooOOO2.OooO0OO();
                            C1907tw.OooO0Oo(OooO0OO4, "response.newBuilder()\n  …                 .build()");
                            return OooO0OO4;
                        }
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api4.kuaihuoapi.com/", false, 2, null)) {
                    c60 OooO00o6 = OooO0o0.OooO00o();
                    if (OooO00o6 != null) {
                        b60.OooO00o OooOOO3 = OooO0o0.OooOOO();
                        u50 OooOO02 = OooO00o6.OooOO0();
                        byte[] OooO0OO5 = OooO00o6.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO5, "body.bytes()");
                        OooOOO3.OooO0O0(c60.OooOOO0(OooOO02, C1840s0.OooO00o(new String(OooO0OO5, C1411fy.OooO00o))));
                        b60 OooO0OO6 = OooOOO3.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO6, "response.newBuilder()\n  …                 .build()");
                        return OooO0OO6;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://a.njsfcw.cn/", false, 2, null)) {
                    c60 OooO00o7 = OooO0o0.OooO00o();
                    if (OooO00o7 != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        if (C1907tw.OooO00o(OooO0o0.OooO0o0("X-App-Name"), "app")) {
                            jSONObject4.put("code", 0);
                            String OooO0O0 = C1233b1.OooO0O0(C1519j1.OooO0Oo("ᎣᏰᎠᎣᎤ\u13f6\u13f6ᏱᎡᏴᏴᏱᏰᎧᏳᏰᏱᎡᎠᎭᏱᎡᏱᏴᎣᎤᏰᎢᎣᎢᎢᎥ"));
                            C1907tw.OooO0Oo(OooO0O0, "MD5Util.getMD5(StringUti…ᏴᏱᏰᎧᏳᏰᏱᎡᎠᎭᏱᎡᏱᏴᎣᎤᏰᎢᎣᎢᎢᎥ\"))");
                            Charset charset = C1411fy.OooO00o;
                            if (OooO0O0 != null) {
                                byte[] bytes = OooO0O0.getBytes(charset);
                                C1907tw.OooO0Oo(bytes, "(this as java.lang.String).getBytes(charset)");
                                String OooO0O02 = C1233b1.OooO0O0(OooO0o0.OooO0o0(C1519j1.OooO0Oo("ᏍᎸᏇᏰᏦᏥ\u13fa\u13fbᏦᏰᎸᏙᏰ\u13fbᏲᏡ\u13fd")));
                                C1907tw.OooO0Oo(OooO0O02, "MD5Util.getMD5(response.…FBᏦᏰᎸᏙᏰ\\u13FBᏲᏡ\\u13FD\")))");
                                if (OooO0O02 != null) {
                                    String substring = OooO0O02.substring(8, 24);
                                    C1907tw.OooO0Oo(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    Charset charset2 = C1411fy.OooO00o;
                                    if (substring != null) {
                                        byte[] bytes2 = substring.getBytes(charset2);
                                        C1907tw.OooO0Oo(bytes2, "(this as java.lang.String).getBytes(charset)");
                                        byte[] OooO0OO7 = OooO00o7.OooO0OO();
                                        C1907tw.OooO0Oo(OooO0OO7, "body.bytes()");
                                        String OooO0O03 = C1733p0.OooO0O0(bytes, bytes2, new String(OooO0OO7, C1411fy.OooO00o));
                                        Object nextValue = new JSONTokener(OooO0O03).nextValue();
                                        if (nextValue instanceof JSONObject) {
                                            jSONObject4.put("data", new JSONObject(OooO0O03));
                                        } else if (nextValue instanceof JSONArray) {
                                            jSONObject4.put("data", new JSONArray(OooO0O03));
                                        } else {
                                            jSONObject4.put("data", OooO0O03);
                                        }
                                        b60.OooO00o OooOOO4 = OooO0o0.OooOOO();
                                        OooOOO4.OooO0O0(c60.OooOOO0(OooO00o7.OooOO0(), jSONObject4.toString()));
                                        b60 OooO0OO8 = OooOOO4.OooO0OO();
                                        C1907tw.OooO0Oo(OooO0OO8, "response.newBuilder()\n  …                 .build()");
                                        return OooO0OO8;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        C2122zs zsVar2 = C2122zs.OooO00o;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://mtapp.mtaoi.me/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://avapp.clapia.me/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://app.clapid.me/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://api.moapi1.club/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://lfapp.jwkcgd.xyz", false, 2, null)) {
                    c60 OooO00o8 = OooO0o0.OooO00o();
                    if (OooO00o8 != null) {
                        byte[] OooO0OO9 = OooO00o8.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO9, "body.bytes()");
                        String str4 = new String(OooO0OO9, C1411fy.OooO00o);
                        if (!C1519j1.OooO00o.OooO0O0(str4)) {
                            C1907tw.OooO0Oo(OooO0o0, "response");
                            return OooO0o0;
                        }
                        JSONObject jSONObject5 = new JSONObject(str4);
                        if (jSONObject5.getInt("code") == 200 && !jSONObject5.has("data")) {
                            String OooO0oo = OooOO0.OooO0oo();
                            C1907tw.OooO0Oo(OooO0oo, "httpUrl.encodedPath()");
                            if (!C1801qy.OooOo00(OooO0oo, "traveler", false, 2, null)) {
                                String OooO00o9 = C1769q0.OooO00o(jSONObject5.getString("encData"), C1519j1.OooO0Oo("Ꮯ\u13fd\u13f7Ꮢ\u13f6\u13fcᏚ\u13fcᏟᏜᏀᏯᏜᎤᏛ\u13fc"), C1519j1.OooO0Oo("Ꮯ\u13fd\u13f7Ꮢ\u13f6\u13fcᏚ\u13fcᏟᏜᏀᏯᏜᎤᏛ\u13fc"), "AES/CBC/PKCS7PADDING");
                                Object nextValue2 = new JSONTokener(OooO00o9).nextValue();
                                if (nextValue2 instanceof JSONObject) {
                                    jSONObject5.put("data", new JSONObject(OooO00o9));
                                } else if (nextValue2 instanceof JSONArray) {
                                    jSONObject5.put("data", new JSONArray(OooO00o9));
                                }
                                jSONObject5.remove("encData");
                            }
                        }
                        b60.OooO00o OooOOO5 = OooO0o0.OooOOO();
                        OooOOO5.OooO0O0(c60.OooOOO0(OooO00o8.OooOO0(), jSONObject5.toString()));
                        b60 OooO0OO10 = OooOOO5.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO10, "response.newBuilder()\n  …                 .build()");
                        return OooO0OO10;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api.18beaa.com/", false, 2, null)) {
                    c60 OooO00o10 = OooO0o0.OooO00o();
                    if (OooO00o10 != null) {
                        byte[] OooO0OO11 = OooO00o10.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO11, "body.bytes()");
                        JSONObject jSONObject6 = new JSONObject(new String(OooO0OO11, C1411fy.OooO00o));
                        if (jSONObject6.getInt("code") != 0 || !jSONObject6.has("data")) {
                            C2122zs zsVar3 = C2122zs.OooO00o;
                        } else {
                            String OooO00o11 = C1518j0.OooO00o(jSONObject6.getString("data"));
                            Object nextValue3 = new JSONTokener(OooO00o11).nextValue();
                            if (nextValue3 instanceof JSONObject) {
                                JSONObject jSONObject7 = new JSONObject(OooO00o11);
                                if ((C1907tw.OooO00o(OooOO0.OooO0oo(), "/book/store") || C1907tw.OooO00o(OooOO0.OooO0oo(), "/comic/home-stock")) && OooO00o11.length() > 500) {
                                    JSONArray jSONArray = jSONObject7.getJSONArray(NotificationCompatJellybean.KEY_LABEL);
                                    int length = jSONArray.length();
                                    int i = 0;
                                    do {
                                        if (!new JSONObject(jSONArray.get(i).toString()).has("recommend_id")) {
                                            jSONArray.remove(i);
                                            length--;
                                        }
                                        i++;
                                    } while (i < length);
                                    jSONObject7.put(NotificationCompatJellybean.KEY_LABEL, jSONArray);
                                }
                                jSONObject6.put("data", jSONObject7);
                            } else if (nextValue3 instanceof JSONArray) {
                                jSONObject6.put("data", new JSONArray(OooO00o11));
                            }
                            b60.OooO00o OooOOO6 = OooO0o0.OooOOO();
                            OooOOO6.OooO0O0(c60.OooOOO0(OooO00o10.OooOO0(), jSONObject6.toString()));
                            b60 OooO0OO12 = OooOOO6.OooO0OO();
                            C1907tw.OooO0Oo(OooO0OO12, "response.newBuilder()\n  …                 .build()");
                            return OooO0OO12;
                        }
                    }
                } else if (C1801qy.OooOo00(s50Var, "http://45.76.149.80:8986/", false, 2, null)) {
                    c60 OooO00o12 = OooO0o0.OooO00o();
                    if (OooO00o12 != null) {
                        byte[] OooO0OO13 = OooO00o12.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO13, "responseBody.bytes()");
                        JSONObject jSONObject8 = new JSONObject(C1589l0.OooO00o(C1589l0.OooO0O0(new String(OooO0OO13, C1411fy.OooO00o)), C1519j1.OooO0Oo("ᎧᎥᎤᎭᎧᎥᎤᎭᎧᎥᎤᎭᎧᎥᎤᎭ"), C1519j1.OooO0Oo("ᎤᎧᎦᎡᎠᎣᎢᎭᎬᎥᏔᏗᏖᏑᏐᏓ")));
                        jSONObject8.put("code", !jSONObject8.has("data"));
                        b60.OooO00o OooOOO7 = OooO0o0.OooOOO();
                        OooOOO7.OooO0O0(c60.OooOOO0(OooO00o12.OooOO0(), jSONObject8.toString()));
                        b60 OooO0OO14 = OooOOO7.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO14, "response.newBuilder()\n  …                 .build()");
                        return OooO0OO14;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api.0954auto.com/", false, 2, null)) {
                    c60 OooO00o13 = OooO0o0.OooO00o();
                    if (OooO00o13 != null) {
                        byte[] OooO0OO15 = OooO00o13.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO15, "responseBody.bytes()");
                        byte[] bytes3 = new String(OooO0OO15, C1411fy.OooO00o).getBytes(C1411fy.OooO00o);
                        C1907tw.OooO0Oo(bytes3, "(this as java.lang.String).getBytes(charset)");
                        JSONObject jSONObject9 = new JSONObject(C1624m0.OooO00o(bytes3, C1519j1.OooO0Oo("ᏔᏥᎴᎶᏆ\u13fbᏌ\u13faᏅ\u13fdᏢᏤᏕᏟᏋᏰ"), C1519j1.OooO0Oo("ᎡᏛᏀᏃᏤᎱᏔᏌᏢᏒᎣᏣᏔᎽᏑᎿ")));
                        if (jSONObject9.has(str3) && jSONObject9.getInt(str3) == 0 && jSONObject9.has("data")) {
                            jSONObject9.remove(str3);
                            jSONObject9.put("code", 0);
                        }
                        b60.OooO00o OooOOO8 = OooO0o0.OooOOO();
                        OooOOO8.OooO0O0(c60.OooOOO0(OooO00o13.OooOO0(), jSONObject9.toString()));
                        b60 OooO0OO16 = OooOOO8.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO16, "response.newBuilder()\n  …                 .build()");
                        return OooO0OO16;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://m3u8zbsp.com/", false, 2, null)) {
                    c60 OooO00o14 = OooO0o0.OooO00o();
                    if (OooO00o14 != null) {
                        byte[] OooO0OO17 = OooO00o14.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO17, "responseBody.bytes()");
                        JSONObject jSONObject10 = new JSONObject(new String(OooO0OO17, C1411fy.OooO00o));
                        if (jSONObject10.has("videos")) {
                            String string = jSONObject10.getString("videos");
                            Object nextValue4 = new JSONTokener(string).nextValue();
                            if (nextValue4 instanceof JSONObject) {
                                jSONObject10.put("data", new JSONObject(string));
                            } else if (nextValue4 instanceof JSONArray) {
                                jSONObject10.put("data", new JSONArray(string));
                            }
                            jSONObject10.remove("videos");
                        }
                        jSONObject10.put("code", 0);
                        jSONObject10.remove(str3);
                        b60.OooO00o OooOOO9 = OooO0o0.OooOOO();
                        OooOOO9.OooO0O0(c60.OooOOO0(OooO00o14.OooOO0(), jSONObject10.toString()));
                        b60 OooO0OO18 = OooOOO9.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO18, "response.newBuilder()\n  …                 .build()");
                        return OooO0OO18;
                    }
                } else if (C1801qy.OooOo00(s50Var, "http://193.134.210.168:9682/", false, 2, null)) {
                    c60 OooO00o15 = OooO0o0.OooO00o();
                    if (OooO00o15 != null) {
                        byte[] OooO0OO19 = OooO00o15.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO19, "responseBody.bytes()");
                        JSONObject jSONObject11 = new JSONObject(new String(OooO0OO19, C1411fy.OooO00o));
                        if (jSONObject11.getInt("code") == 200) {
                            String string2 = jSONObject11.getString("data");
                            String OooO0Oo = C1519j1.OooO0Oo("\u13f6\u13fdᏰ\u13fbᏭ\u13fc\u13fbᏲᏢᏴ\u13fbᏲᎬᎣᎭᎤ");
                            Charset charset3 = C1411fy.OooO00o;
                            if (OooO0Oo != null) {
                                byte[] bytes4 = OooO0Oo.getBytes(charset3);
                                C1907tw.OooO0Oo(bytes4, "(this as java.lang.String).getBytes(charset)");
                                String OooO0Oo2 = C1519j1.OooO0Oo("ᎤᎭᎣᎭᎥᎭᎠᎧᎦᎢᎡᎤᎧᎦᎡᎠ");
                                Charset charset4 = C1411fy.OooO00o;
                                if (OooO0Oo2 != null) {
                                    byte[] bytes5 = OooO0Oo2.getBytes(charset4);
                                    C1907tw.OooO0Oo(bytes5, "(this as java.lang.String).getBytes(charset)");
                                    String OooO0O04 = C1483i0.OooO0O0(bytes4, bytes5, string2);
                                    jSONObject11.remove("data");
                                    jSONObject11.put("data", new JSONObject(OooO0O04));
                                    b60.OooO00o OooOOO10 = OooO0o0.OooOOO();
                                    OooOOO10.OooO0O0(c60.OooOOO0(OooO00o15.OooOO0(), jSONObject11.toString()));
                                    b60 OooO0OO20 = OooOOO10.OooO0OO();
                                    C1907tw.OooO0Oo(OooO0OO20, "response.newBuilder()\n  …                 .build()");
                                    return OooO0OO20;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                        C2122zs zsVar4 = C2122zs.OooO00o;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api.butavdo.com/", false, 2, null) || C1801qy.OooOo00(s50Var, "settings/info", false, 2, null)) {
                    c60 OooO00o16 = OooO0o0.OooO00o();
                    if (OooO00o16 != null) {
                        byte[] OooO0OO21 = OooO00o16.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO21, "responseBody.bytes()");
                        String str5 = new String(OooO0OO21, C1411fy.OooO00o);
                        JSONObject jSONObject12 = new JSONObject();
                        jSONObject12.put("code", 0);
                        Object nextValue5 = new JSONTokener(str5).nextValue();
                        if (nextValue5 instanceof JSONObject) {
                            jSONObject12.put("data", new JSONObject(str5));
                        } else if (nextValue5 instanceof JSONArray) {
                            jSONObject12.put("data", new JSONArray(str5));
                        }
                        b60.OooO00o OooOOO11 = OooO0o0.OooOOO();
                        OooOOO11.OooO0O0(c60.OooOOO0(OooO00o16.OooOO0(), jSONObject12.toString()));
                        b60 OooO0OO22 = OooOOO11.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO22, "response.newBuilder()\n  …                 .build()");
                        return OooO0OO22;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api.sgdd4.xyz/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://api.xrkdd4.xyz/", false, 2, null) || C1801qy.OooOo00(s50Var, "https://api.cmdd4.xyz/", false, 2, null)) {
                    c60 OooO00o17 = OooO0o0.OooO00o();
                    if (OooO00o17 != null) {
                        byte[] OooO0OO23 = OooO00o17.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO23, "responseBody.bytes()");
                        JSONObject jSONObject13 = new JSONObject(new String(OooO0OO23, C1411fy.OooO00o));
                        if (jSONObject13.has("rescont")) {
                            String string3 = jSONObject13.getString("rescont");
                            Object nextValue6 = new JSONTokener(string3).nextValue();
                            if (nextValue6 instanceof JSONObject) {
                                jSONObject13.put("data", new JSONObject(string3));
                            } else if (nextValue6 instanceof JSONArray) {
                                jSONObject13.put("data", new JSONArray(string3));
                            }
                            jSONObject13.remove("rescont");
                            b60.OooO00o OooOOO12 = OooO0o0.OooOOO();
                            OooOOO12.OooO0O0(c60.OooOOO0(OooO00o17.OooOO0(), jSONObject13.toString()));
                            b60 OooO0OO24 = OooOOO12.OooO0OO();
                            C1907tw.OooO0Oo(OooO0OO24, "response.newBuilder()\n  …                 .build()");
                            return OooO0OO24;
                        }
                        C2122zs zsVar5 = C2122zs.OooO00o;
                    }
                } else if (C1801qy.OooOo00(s50Var, "https://api.bldd4.xyz/", false, 2, null)) {
                    c60 OooO00o18 = OooO0o0.OooO00o();
                    if (OooO00o18 != null) {
                        byte[] OooO0OO25 = OooO00o18.OooO0OO();
                        C1907tw.OooO0Oo(OooO0OO25, "responseBody.bytes()");
                        JSONObject jSONObject14 = new JSONObject(new String(OooO0OO25, C1411fy.OooO00o));
                        if (jSONObject14.getInt(str3) != 200 || !jSONObject14.has("result")) {
                            C2122zs zsVar6 = C2122zs.OooO00o;
                        } else {
                            String string4 = jSONObject14.getString("result");
                            Object nextValue7 = new JSONTokener(string4).nextValue();
                            if (nextValue7 instanceof JSONObject) {
                                jSONObject14.put("data", new JSONObject(string4));
                            } else if (nextValue7 instanceof JSONArray) {
                                jSONObject14.put("data", new JSONArray(string4));
                            }
                            jSONObject14.put("code", 0);
                            jSONObject14.remove(str3);
                            jSONObject14.remove("result");
                            b60.OooO00o OooOOO13 = OooO0o0.OooOOO();
                            OooOOO13.OooO0O0(c60.OooOOO0(OooO00o18.OooOO0(), jSONObject14.toString()));
                            b60 OooO0OO26 = OooOOO13.OooO0OO();
                            C1907tw.OooO0Oo(OooO0OO26, "response.newBuilder()\n  …                 .build()");
                            return OooO0OO26;
                        }
                    }
                } else if (C1801qy.OooOo00(s50Var, "http://150.109.70.237:8099/", false, 2, null) && (OooO00o = OooO0o0.OooO00o()) != null) {
                    byte[] OooO0OO27 = OooO00o.OooO0OO();
                    C1907tw.OooO0Oo(OooO0OO27, "responseBody.bytes()");
                    String str6 = new String(OooO0OO27, C1411fy.OooO00o);
                    b60.OooO00o OooOOO14 = OooO0o0.OooOOO();
                    OooOOO14.OooO0O0(c60.OooOOO0(OooO00o.OooOO0(), C1554k0.OooO0OO(str6)));
                    b60 OooO0OO28 = OooOOO14.OooO0OO();
                    C1907tw.OooO0Oo(OooO0OO28, "response.newBuilder()\n  …                 .build()");
                    return OooO0OO28;
                }
                str = "response";
            }
            c60 OooO00o19 = OooO0o0.OooO00o();
            if (OooO00o19 != null) {
                if (C1907tw.OooO00o(OooO0o0.OooO0o0("X-App-Name"), "app")) {
                    String OooO0O05 = C1233b1.OooO0O0(C1519j1.OooO0Oo("ᏳᏰᎦᎡᏱᏱᎣ\u13f7\u13f7ᏱᎦᎥᎧᎥ\u13f6ᎧᏳ\u13f7ᎣᎬᏴ\u13f7ᏰᎢᎦ\u13f7Ꭰ\u13f7ᎬᎢᎦ\u13f6"));
                    C1907tw.OooO0Oo(OooO0O05, "MD5Util.getMD5(StringUti…\\u13F7Ꭰ\\u13F7ᎬᎢᎦ\\u13F6\"))");
                    Charset charset5 = C1411fy.OooO00o;
                    if (OooO0O05 != null) {
                        byte[] bytes6 = OooO0O05.getBytes(charset5);
                        C1907tw.OooO0Oo(bytes6, "(this as java.lang.String).getBytes(charset)");
                        String OooO0O06 = C1233b1.OooO0O0(OooO0o0.OooO0o0("X-VTag"));
                        C1907tw.OooO0Oo(OooO0O06, "MD5Util.getMD5(response.header(\"X-VTag\"))");
                        if (OooO0O06 != null) {
                            String substring2 = OooO0O06.substring(8, 24);
                            C1907tw.OooO0Oo(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            Charset charset6 = C1411fy.OooO00o;
                            if (substring2 != null) {
                                byte[] bytes7 = substring2.getBytes(charset6);
                                C1907tw.OooO0Oo(bytes7, "(this as java.lang.String).getBytes(charset)");
                                byte[] OooO0OO29 = OooO00o19.OooO0OO();
                                C1907tw.OooO0Oo(OooO0OO29, "body.bytes()");
                                String OooO0O07 = C1483i0.OooO0O0(bytes6, bytes7, new String(OooO0OO29, C1411fy.OooO00o));
                                if (C1801qy.OooOo00(s50Var, "media/480", false, 2, null)) {
                                    b60.OooO00o OooOOO15 = OooO0o0.OooOOO();
                                    OooOOO15.OooO0O0(c60.OooOOO0(OooO00o19.OooOO0(), OooO0O07));
                                    b60 OooO0OO30 = OooOOO15.OooO0OO();
                                    C1907tw.OooO0Oo(OooO0OO30, "response.newBuilder()\n  …                 .build()");
                                    return OooO0OO30;
                                }
                                JSONObject jSONObject15 = new JSONObject(OooO0O07);
                                if (jSONObject15.has(str2)) {
                                    String string5 = jSONObject15.getString(str2);
                                    Object nextValue8 = new JSONTokener(string5).nextValue();
                                    if (nextValue8 instanceof JSONObject) {
                                        jSONObject15.put("data", new JSONObject(string5));
                                    } else if (nextValue8 instanceof JSONArray) {
                                        jSONObject15.put("data", new JSONArray(string5));
                                    } else {
                                        jSONObject15.put("data", string5);
                                    }
                                    jSONObject15.remove(str2);
                                    jSONObject15.remove(str3);
                                    jSONObject15.put("code", 0);
                                    b60.OooO00o OooOOO16 = OooO0o0.OooOOO();
                                    OooOOO16.OooO0O0(c60.OooOOO0(OooO00o19.OooOO0(), jSONObject15.toString()));
                                    b60 OooO0OO31 = OooOOO16.OooO0OO();
                                    C1907tw.OooO0Oo(OooO0OO31, "response.newBuilder()\n  …                 .build()");
                                    return OooO0OO31;
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                }
                C2122zs zsVar7 = C2122zs.OooO00o;
            }
            str = str2;
        }
        C1907tw.OooO0Oo(OooO0o0, str);
        return OooO0o0;
    }
}
