package com.umeng.socialize.net.dplus;

import android.content.Context;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.Config;
import com.umeng.socialize.ShareContent;
import com.umeng.socialize.bean.SHARE_MEDIA;
import com.umeng.socialize.media.C16382g;
import com.umeng.socialize.media.C16383h;
import com.umeng.socialize.media.C16384i;
import com.umeng.socialize.media.C16385j;
import com.umeng.socialize.media.C16386k;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16506e;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.b */
/* loaded from: classes5.dex */
public class C16402b {

    /* renamed from: a */
    private static final String f51354a = "true";

    /* renamed from: b */
    private static final String f51355b = "false";

    /* renamed from: c */
    private static ExecutorService f51356c = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public static void m22930a(final Context context) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50879A, C16402b.m22904c());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22926a(final Context context, final Map<String, String> map, final int i) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50885G, C16402b.m22908b(map, i));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22929a(final Context context, final ShareContent shareContent, final boolean z, final SHARE_MEDIA share_media, final String str, final boolean z2) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50880B, C16402b.m22912b(ShareContent.this, z, share_media, str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50883E, C16402b.m22911b(ShareContent.this, z, share_media, z2, str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22924a(final Context context, final Map<String, String> map, final boolean z, final SHARE_MEDIA share_media, final String str) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50881C, C16402b.m22906b(map, z, share_media, str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22923a(final Context context, final boolean z, final SHARE_MEDIA share_media, final String str) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.8
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50883E, C16402b.m22905b(z, share_media, str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22927a(final Context context, final SHARE_MEDIA share_media, final String str, final String str2, final String str3) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.9
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50883E, C16402b.m22898f(SHARE_MEDIA.this, str, str2, str3));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: b */
    public static void m22913b(final Context context, final SHARE_MEDIA share_media, final String str, final String str2, final String str3) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.10
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50883E, C16402b.m22899e(SHARE_MEDIA.this, str, str2, str3));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22928a(final Context context, final SHARE_MEDIA share_media, final String str) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.11
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50883E, C16402b.m22910b(SHARE_MEDIA.this, str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: c */
    public static void m22903c(final Context context, final SHARE_MEDIA share_media, final String str, final String str2, final String str3) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50883E, C16402b.m22900d(SHARE_MEDIA.this, str, str2, str3));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* renamed from: a */
    public static void m22925a(final Context context, final Map<String, String> map, final SHARE_MEDIA share_media, final String str) {
        f51356c.execute(new Runnable() { // from class: com.umeng.socialize.net.dplus.b.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C16414c.m22897a(context, C16310c.f50882D, C16402b.m22907b(map, share_media, str));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22908b(Map<String, String> map, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", C16398a.f51278L);
        jSONObject.put(C16398a.f51279M, i);
        if (map != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(map.get(C16398a.f51281O)) && !TextUtils.isEmpty(map.get(C16398a.f51282P))) {
                jSONObject2.put(C16398a.f51281O, map.get(C16398a.f51281O));
                jSONObject2.put(C16398a.f51282P, map.get(C16398a.f51282P));
                jSONObject.put(C16398a.f51280N, jSONObject2);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static JSONObject m22904c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", System.currentTimeMillis());
        jSONObject.put(C16398a.f51319n, Config.shareType);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22910b(SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        c.put("name", C16398a.f51295ab);
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static JSONObject m22900d(SHARE_MEDIA share_media, String str, String str2, String str3) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        c.put("name", C16398a.f51296ac);
        c.put("result", str2);
        if (!TextUtils.isEmpty(str3)) {
            c.put(C16398a.f51291Y, str3);
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static JSONObject m22899e(SHARE_MEDIA share_media, String str, String str2, String str3) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        c.put("name", C16398a.f51287U);
        c.put("result", str2);
        if (!TextUtils.isEmpty(str3)) {
            c.put(C16398a.f51291Y, str3);
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22905b(boolean z, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        c.put("name", C16398a.f51292Z);
        c.put(C16398a.f51322q, share_media.getsharestyle(z));
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static JSONObject m22898f(SHARE_MEDIA share_media, String str, String str2, String str3) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        c.put("name", C16398a.f51294aa);
        c.put("result", str2);
        if (!TextUtils.isEmpty(str3)) {
            c.put(C16398a.f51291Y, str3);
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22906b(Map<String, String> map, boolean z, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        if (map != null) {
            c.put(C16398a.f51322q, share_media.getsharestyle(z));
            if (share_media.toString().equals("WEIXIN")) {
                c.put("uid", map.get("openid"));
            } else {
                c.put("uid", map.get("uid"));
            }
            c.put(C16398a.f51324s, map.get(C16398a.f51324s));
            c.put("aid", map.get("aid"));
            c.put(C16398a.f51326u, map.get(C16398a.f51326u));
            if (TextUtils.isEmpty(map.get("access_token"))) {
                c.put("at", map.get("accessToken"));
            } else {
                c.put("at", map.get("access_token"));
            }
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22907b(Map<String, String> map, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        if (map != null) {
            c.put(C16398a.f51273G, map.get("name"));
            c.put(C16398a.f51274H, map.get("iconurl"));
            c.put(C16398a.f51275I, map.get("gender"));
            if (TextUtils.isEmpty(map.get(C16310c.f50908v))) {
                c.put(C16398a.f51276J, map.get(AopConstants.CITY));
            } else {
                c.put(C16398a.f51276J, map.get(C16310c.f50908v));
            }
            if (share_media.toString().equals("WEIXIN")) {
                c.put("uid", map.get("openid"));
            } else {
                c.put("uid", map.get("uid"));
            }
            c.put(C16398a.f51324s, map.get(C16398a.f51324s));
            c.put("ts", System.currentTimeMillis());
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22911b(ShareContent shareContent, boolean z, SHARE_MEDIA share_media, boolean z2, String str) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        c.put("name", C16398a.f51283Q);
        c.put(C16398a.f51284R, z2 + "");
        c.put(C16398a.f51328w, share_media.getsharestyle(z));
        c.put(C16398a.f51268B, shareContent.getShareType());
        return c;
    }

    /* renamed from: a */
    public static JSONObject m22931a() throws JSONException {
        JSONObject c = m22902c(SHARE_MEDIA.SINA, "test");
        c.put("name", "testetstttttttttttttttttttttttttttttttt");
        c.put(C16398a.f51284R, true);
        c.put(C16398a.f51328w, "sso");
        c.put(C16398a.f51268B, 0);
        return c;
    }

    /* renamed from: c */
    private static JSONObject m22902c(SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String share_media2 = share_media.toString();
        jSONObject.put(C16398a.f51320o, share_media.getName());
        if ((share_media2.equals(SHARE_MEDIA.QQ.toString()) || share_media2.equals(SHARE_MEDIA.QZONE.toString())) && Config.isUmengQQ.booleanValue()) {
            jSONObject.put(C16398a.f51321p, f51354a);
        } else if ((share_media2.equals(SHARE_MEDIA.WEIXIN.toString()) || share_media2.equals(SHARE_MEDIA.WEIXIN_CIRCLE.toString()) || share_media2.equals(SHARE_MEDIA.WEIXIN_FAVORITE.toString())) && Config.isUmengWx.booleanValue()) {
            jSONObject.put(C16398a.f51321p, f51354a);
        } else if (!share_media2.equals(SHARE_MEDIA.SINA.toString()) || !Config.isUmengSina.booleanValue()) {
            jSONObject.put(C16398a.f51321p, "false");
        } else {
            jSONObject.put(C16398a.f51321p, f51354a);
        }
        jSONObject.put("ts", System.currentTimeMillis());
        jSONObject.put(C16398a.f51285S, str);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static JSONObject m22912b(ShareContent shareContent, boolean z, SHARE_MEDIA share_media, String str) throws JSONException {
        JSONObject c = m22902c(share_media, str);
        String str2 = shareContent.mText;
        c.put(C16398a.f51268B, shareContent.getShareType());
        c.put(C16398a.f51328w, share_media.getsharestyle(z));
        if (!TextUtils.isEmpty(str2) && str2.length() > 10240) {
            str2 = str2.substring(0, 10240);
        }
        if (shareContent.getShareType() == 2 || shareContent.getShareType() == 3) {
            UMImage uMImage = (UMImage) shareContent.mMedia;
            if (uMImage != null) {
                if (uMImage.mo23073d()) {
                    c.put(C16398a.f51330y, uMImage.m23098k());
                } else {
                    c.put("pic", C16506e.m22525e(C16506e.m22529b(uMImage.mo23014f())));
                }
            }
            c.put("ct", str2);
        } else if (shareContent.getShareType() == 1) {
            c.put("ct", str2);
        } else if (shareContent.getShareType() == 8) {
            C16384i iVar = (C16384i) shareContent.mMedia;
            if (iVar.mo23018c() != null) {
                if (iVar.mo23018c().mo23073d()) {
                    c.put(C16398a.f51330y, iVar.mo23018c().m23098k());
                } else {
                    c.put("pic", C16506e.m22525e(C16506e.m22529b(iVar.mo23018c().mo23014f())));
                }
            }
            if (share_media == SHARE_MEDIA.SINA) {
                c.put("ct", str2);
            } else {
                c.put("ct", iVar.m23078a());
            }
            c.put("title", iVar.m23072e());
            c.put("url", iVar.mo23075b());
        } else if (shareContent.getShareType() == 4) {
            C16386k kVar = (C16386k) shareContent.mMedia;
            if (kVar.mo23018c() != null) {
                if (kVar.mo23018c().mo23073d()) {
                    c.put(C16398a.f51330y, kVar.mo23018c().m23098k());
                } else {
                    c.put("pic", C16506e.m22525e(C16506e.m22529b(kVar.mo23018c().mo23014f())));
                }
            }
            if (share_media == SHARE_MEDIA.SINA) {
                c.put("ct", str2);
            } else {
                c.put("ct", kVar.m23078a());
            }
            c.put("title", kVar.m23072e());
            c.put(C16398a.f51272F, kVar.mo23075b());
            c.put("url", kVar.m23009i());
        } else if (shareContent.getShareType() == 32) {
            c.put("ct", str2);
        } else if (shareContent.getShareType() == 64) {
            C16382g gVar = (C16382g) shareContent.mMedia;
            if (gVar != null) {
                if (gVar.mo23073d()) {
                    c.put(C16398a.f51330y, gVar.m23098k());
                } else {
                    c.put("pic", C16506e.m22529b(gVar.mo23014f()));
                }
            }
            c.put("ct", str2);
        } else if (shareContent.getShareType() == 128) {
            C16383h hVar = (C16383h) shareContent.mMedia;
            if (hVar.mo23018c() != null) {
                if (hVar.mo23018c().mo23073d()) {
                    c.put(C16398a.f51330y, hVar.mo23018c().m23098k());
                } else {
                    c.put("pic", C16506e.m22525e(C16506e.m22529b(hVar.mo23018c().mo23014f())));
                }
            }
            c.put("ct", hVar.m23078a());
            c.put("title", hVar.m23072e());
            c.put("url", hVar.mo23075b());
            c.put(C16398a.f51270D, hVar.m23030j());
            c.put(C16398a.f51271E, hVar.m23031i());
        } else if (shareContent.getShareType() == 16) {
            C16385j jVar = (C16385j) shareContent.mMedia;
            if (jVar.mo23018c() != null) {
                if (jVar.mo23018c().mo23073d()) {
                    c.put(C16398a.f51330y, jVar.mo23018c().m23098k());
                } else {
                    c.put("pic", C16506e.m22525e(C16506e.m22529b(jVar.mo23018c().mo23014f())));
                }
            }
            if (share_media == SHARE_MEDIA.SINA) {
                c.put("ct", str2);
            } else {
                c.put("ct", jVar.m23078a());
            }
            c.put("title", jVar.m23072e());
            c.put("url", jVar.mo23075b());
        }
        return c;
    }
}
