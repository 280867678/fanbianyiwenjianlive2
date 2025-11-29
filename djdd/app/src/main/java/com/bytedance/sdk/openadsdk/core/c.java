package com.bytedance.sdk.openadsdk.core;

import a.b.a.h0;
import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.ali.auth.third.login.LoginConstants;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.a;
import com.bytedance.sdk.openadsdk.core.e.b;
import com.bytedance.sdk.openadsdk.core.e.d;
import com.bytedance.sdk.openadsdk.core.e.f;
import com.bytedance.sdk.openadsdk.core.e.g;
import com.bytedance.sdk.openadsdk.core.e.j;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.r;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdInfoFactory.java */
/* loaded from: classes.dex */
public class c {
    @h0
    public static a a(JSONObject jSONObject, AdSlot adSlot) {
        if (jSONObject == null) {
            return null;
        }
        try {
            a aVar = new a();
            aVar.a(jSONObject.optString("request_id"));
            aVar.a(jSONObject.optInt("ret"));
            aVar.b(jSONObject.optString("message"));
            if (aVar.b() != 0) {
                return null;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    k b2 = b(optJSONArray.optJSONObject(i2), adSlot);
                    if (b2 != null && a(b2)) {
                        aVar.a(b2);
                    }
                }
            }
            return aVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @h0
    public static k b(JSONObject jSONObject, AdSlot adSlot) {
        if (jSONObject == null) {
            return null;
        }
        k kVar = new k();
        kVar.g(jSONObject.optInt("interaction_type"));
        kVar.b(jSONObject.optString("target_url"));
        kVar.g(jSONObject.optString("ad_id"));
        kVar.a(jSONObject.optString("source"));
        kVar.j(jSONObject.optInt("dislike_control", 0));
        kVar.f(jSONObject.optInt("play_bar_show_time", -200));
        kVar.a(jSONObject.optBoolean("is_playable"));
        kVar.b(jSONObject.optInt("playable_type", 0));
        JSONObject optJSONObject = jSONObject.optJSONObject("icon");
        kVar.b(jSONObject.optBoolean("screenshot", false));
        kVar.d(jSONObject.optInt("play_bar_style", 0));
        kVar.i(jSONObject.optString("market_url", ""));
        if (optJSONObject != null) {
            j jVar = new j();
            jVar.a(optJSONObject.optString(Constants.URL));
            jVar.b(optJSONObject.optInt("height"));
            jVar.a(optJSONObject.optInt("width"));
            kVar.a(jVar);
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("cover_image");
        if (optJSONObject2 != null) {
            j jVar2 = new j();
            jVar2.a(optJSONObject2.optString(Constants.URL));
            jVar2.b(optJSONObject2.optInt("height"));
            jVar2.a(optJSONObject2.optInt("width"));
            kVar.b(jVar2);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("image");
        if (optJSONArray != null) {
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                j jVar3 = new j();
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i2);
                jVar3.a(optJSONObject3.optString(Constants.URL));
                jVar3.b(optJSONObject3.optInt("height"));
                jVar3.a(optJSONObject3.optInt("width"));
                kVar.c(jVar3);
            }
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("show_url");
        if (optJSONArray2 != null) {
            for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                kVar.B().add(optJSONArray2.optString(i3));
            }
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("click_url");
        if (optJSONArray3 != null) {
            for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                kVar.C().add(optJSONArray3.optString(i4));
            }
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject("click_area");
        if (optJSONObject4 != null) {
            d dVar = new d();
            dVar.f2008a = optJSONObject4.optBoolean("click_upper_content_area", true);
            dVar.f2009b = optJSONObject4.optBoolean("click_upper_non_content_area", true);
            dVar.f2010c = optJSONObject4.optBoolean("click_lower_content_area", true);
            dVar.f2011d = optJSONObject4.optBoolean("click_lower_non_content_area", true);
            dVar.f2012e = optJSONObject4.optBoolean("click_button_area", true);
            dVar.f2013f = optJSONObject4.optBoolean("click_video_area", true);
            kVar.a(dVar);
        }
        JSONObject optJSONObject5 = jSONObject.optJSONObject("adslot");
        if (optJSONObject5 != null) {
            kVar.a(b(optJSONObject5));
        } else {
            kVar.a(adSlot);
        }
        kVar.e(jSONObject.optInt("intercept_flag", 0));
        kVar.c(jSONObject.optString("phone_num"));
        kVar.d(jSONObject.optString("title"));
        kVar.e(jSONObject.optString(com.heytap.mcssdk.n.d.DESCRIPTION));
        kVar.f(jSONObject.optString("button_text"));
        kVar.c(jSONObject.optInt("ad_logo", 1));
        kVar.h(jSONObject.optString(LoginConstants.EXT));
        kVar.h(jSONObject.optInt("image_mode"));
        JSONObject optJSONObject6 = jSONObject.optJSONObject("app");
        JSONObject optJSONObject7 = jSONObject.optJSONObject("deep_link");
        kVar.a(d(optJSONObject6));
        kVar.a(f(optJSONObject7));
        JSONArray optJSONArray4 = jSONObject.optJSONArray("filter_words");
        if (optJSONArray4 != null) {
            for (int i5 = 0; i5 < optJSONArray4.length(); i5++) {
                FilterWord c2 = c(optJSONArray4.optJSONObject(i5));
                if (c2 != null && c2.isValid()) {
                    kVar.a(c2);
                }
            }
        }
        kVar.i(jSONObject.optInt("count_down"));
        kVar.a(jSONObject.optLong("expiration_time"));
        JSONObject optJSONObject8 = jSONObject.optJSONObject("video");
        if (optJSONObject8 != null) {
            kVar.a(g(optJSONObject8));
        }
        JSONObject optJSONObject9 = jSONObject.optJSONObject("download_conf");
        if (optJSONObject9 != null) {
            kVar.a(e(optJSONObject9));
        }
        kVar.a(h(jSONObject.optJSONObject("media_ext")));
        JSONObject optJSONObject10 = jSONObject.optJSONObject("tpl_info");
        if (optJSONObject10 != null) {
            k.a aVar = new k.a();
            aVar.b(optJSONObject10.optString("id"));
            aVar.c(optJSONObject10.optString("md5"));
            aVar.d(optJSONObject10.optString(Constants.URL));
            aVar.e(optJSONObject10.optString("data"));
            aVar.f(optJSONObject10.optString("diff_data"));
            aVar.g(optJSONObject10.optString("dynamic_creative"));
            aVar.a(optJSONObject10.optString("version"));
            kVar.a(aVar);
        }
        kVar.a(jSONObject.optInt("if_block_lp", 0));
        return kVar;
    }

    private static FilterWord c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray("options");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    FilterWord c2 = c(optJSONArray.optJSONObject(i2));
                    if (c2 != null && c2.isValid()) {
                        filterWord.addOption(c2);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    @h0
    private static b d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        b bVar = new b();
        bVar.c(jSONObject.optString("app_name"));
        bVar.d(jSONObject.optString("package_name"));
        bVar.b(jSONObject.optString("download_url"));
        bVar.a(jSONObject.optInt("score", 4));
        bVar.b(jSONObject.optInt("comment_num", 6870));
        bVar.c(jSONObject.optInt("app_size", 0));
        bVar.a(jSONObject.optString("quick_app_url", ""));
        return bVar;
    }

    @h0
    private static g e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        g gVar = new g();
        gVar.d(jSONObject.optInt("auto_open", 1));
        gVar.e(jSONObject.optInt("download_mode", 0));
        gVar.c(jSONObject.optInt("support_multiple", 0));
        gVar.f(jSONObject.optInt("auto_control", 0));
        gVar.b(jSONObject.optInt("download_type", -1));
        gVar.a(jSONObject.optInt("if_suspend_download", 1));
        return gVar;
    }

    @h0
    private static f f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        f fVar = new f();
        fVar.a(jSONObject.optString("deeplink_url"));
        fVar.b(jSONObject.optString("fallback_url"));
        fVar.a(jSONObject.optInt("fallback_type"));
        return fVar;
    }

    @h0
    private static r g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        r rVar = new r();
        rVar.a(jSONObject.optInt("cover_height"));
        rVar.b(jSONObject.optInt("cover_width"));
        rVar.a(jSONObject.optString("resolution"));
        rVar.a(jSONObject.optLong("size"));
        rVar.a(jSONObject.optDouble("video_duration"));
        rVar.b(jSONObject.optString("cover_url"));
        rVar.c(jSONObject.optString("video_url"));
        rVar.d(jSONObject.optString("endcard"));
        rVar.e(jSONObject.optString("playable_download_url"));
        rVar.f(jSONObject.optString("file_hash"));
        return rVar;
    }

    private static Map<String, Object> h(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, jSONObject.opt(next));
            }
        }
        return hashMap;
    }

    @h0
    public static k a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return b(jSONObject, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006f, code lost:
        if (r0 != 16) goto L_0x0088;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(com.bytedance.sdk.openadsdk.core.e.k r7) {
        /*
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L_0x0006
            r2 = 0
            goto L_0x0007
        L_0x0006:
            r2 = 1
        L_0x0007:
            java.lang.String r3 = r7.G()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x0089
            java.lang.String r3 = r7.G()
            int r3 = r3.length()
            if (r3 > r0) goto L_0x001d
            goto L_0x0089
        L_0x001d:
            com.bytedance.sdk.openadsdk.core.e.f r0 = r7.I()
            boolean r0 = a(r0)
            if (r0 != 0) goto L_0x0028
            return r1
        L_0x0028:
            int r0 = r7.v()
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            if (r0 == r6) goto L_0x004f
            if (r0 == r5) goto L_0x004f
            if (r0 == r4) goto L_0x0044
            if (r0 == r3) goto L_0x0039
            goto L_0x005a
        L_0x0039:
            java.lang.String r0 = r7.A()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x005a
            goto L_0x0059
        L_0x0044:
            com.bytedance.sdk.openadsdk.core.e.b r0 = r7.H()
            boolean r0 = a(r0)
            if (r0 != 0) goto L_0x005a
            goto L_0x0059
        L_0x004f:
            java.lang.String r0 = r7.y()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x005a
        L_0x0059:
            r2 = 0
        L_0x005a:
            if (r2 != 0) goto L_0x005d
            return r2
        L_0x005d:
            int r0 = r7.K()
            if (r0 == r6) goto L_0x007d
            if (r0 == r5) goto L_0x007d
            if (r0 == r4) goto L_0x007d
            if (r0 == r3) goto L_0x0072
            r3 = 15
            if (r0 == r3) goto L_0x0072
            r3 = 16
            if (r0 == r3) goto L_0x007d
            goto L_0x0088
        L_0x0072:
            com.bytedance.sdk.openadsdk.core.e.r r7 = r7.t()
            boolean r7 = a(r7)
            if (r7 != 0) goto L_0x0088
            goto L_0x0089
        L_0x007d:
            java.util.List r7 = r7.z()
            boolean r7 = a(r7)
            if (r7 != 0) goto L_0x0088
            goto L_0x0089
        L_0x0088:
            r1 = r2
        L_0x0089:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.c.a(com.bytedance.sdk.openadsdk.core.e.k):boolean");
    }

    private static boolean a(f fVar) {
        if (fVar == null) {
            return true;
        }
        if (TextUtils.isEmpty(fVar.a()) || TextUtils.isEmpty(fVar.b())) {
            return false;
        }
        return fVar.c() == 1 || fVar.c() == 2;
    }

    private static boolean a(r rVar) {
        return rVar != null && !TextUtils.isEmpty(rVar.g()) && !TextUtils.isEmpty(rVar.f());
    }

    private static boolean a(b bVar) {
        return bVar != null && !TextUtils.isEmpty(bVar.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(java.util.List<com.bytedance.sdk.openadsdk.core.e.j> r2) {
        /*
            r0 = 0
            if (r2 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r2.size()
            if (r1 > 0) goto L_0x000b
            return r0
        L_0x000b:
            java.util.Iterator r2 = r2.iterator()
        L_0x000f:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L_0x0029
            java.lang.Object r1 = r2.next()
            com.bytedance.sdk.openadsdk.core.e.j r1 = (com.bytedance.sdk.openadsdk.core.e.j) r1
            if (r1 != 0) goto L_0x001e
            return r0
        L_0x001e:
            java.lang.String r1 = r1.a()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x000f
            return r0
        L_0x0029:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.c.a(java.util.List):boolean");
    }

    private static AdSlot b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("mCodeId", "");
        int optInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int optInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        int optInt3 = jSONObject.optInt("mAdCount", 6);
        boolean optBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String optString2 = jSONObject.optString("mRewardName", "");
        int optInt4 = jSONObject.optInt("mRewardAmount", 0);
        String optString3 = jSONObject.optString("mMediaExtra", "");
        String optString4 = jSONObject.optString("mUserID", "");
        int optInt5 = jSONObject.optInt("mOrientation", 2);
        int optInt6 = jSONObject.optInt("mNativeAdType", 0);
        return new AdSlot.Builder().setCodeId(optString).setImageAcceptedSize(optInt, optInt2).setExpressViewAcceptedSize((float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d), (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d)).setAdCount(optInt3).setSupportDeepLink(optBoolean).setRewardName(optString2).setRewardAmount(optInt4).setMediaExtra(optString3).setUserID(optString4).setOrientation(optInt5).setNativeAdType(optInt6).setIsAutoPlay(jSONObject.optBoolean("mIsAutoPlay", false)).build();
    }
}
