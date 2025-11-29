package com.hex.wanshiwu.v2.nidongde.qiyou.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSRequestUtil;
import com.hex.wanshiwu.v2.nidongde.qiyou.api.model.request.QiYouRequest;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: QiYouHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouHandler */
/* loaded from: classes2.dex */
public final class QiYouHandler {
    @NotNull

    /* renamed from: a */
    public static final QiYouHandler f31159a = new QiYouHandler();

    @NotNull
    /* renamed from: a */
    public final QiYouRequest m11522a() {
        String jSONObject = m11520a(this, "system", "index", null, 4, null).toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    @NotNull
    /* renamed from: b */
    public final QiYouRequest m11515b(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        JSONObject a = m11520a(this, "av", "detail", null, 4, null);
        a.put(VUserManagerService.ATTR_ID, id);
        String jSONObject = a.toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    @NotNull
    /* renamed from: c */
    public final QiYouRequest m11513c(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        String DEVICE_ID = AppConst.QiYouConfig.f28889c;
        Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        JSONObject a = m11517a("av", "unlockMv", DEVICE_ID);
        a.put(VUserManagerService.ATTR_ID, id);
        String jSONObject = a.toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    /* renamed from: d */
    public final String m11512d(String str) {
        String a = KSRequestUtil.m12797a(str, AppConst.QiYouConfig.f28896j);
        Intrinsics.m3926b(a, "encryptData(originalData, AppConst.QiYouConfig.EncryptKey)");
        return a;
    }

    @NotNull
    /* renamed from: a */
    public final QiYouRequest m11519a(@NotNull String nav) {
        Intrinsics.m3923c(nav, "nav");
        JSONObject a = m11520a(this, "index", "index", null, 4, null);
        a.put("nav", nav);
        String jSONObject = a.toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    @NotNull
    /* renamed from: b */
    public final QiYouRequest m11516b() {
        JSONObject a = m11520a(this, "search", "hotList", null, 4, null);
        a.put("page", "1");
        String jSONObject = a.toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    @NotNull
    /* renamed from: c */
    public final String m11514c() {
        return Intrinsics.m3930a(AppConst.QiYouConfig.f28887a, (Object) "/api.php");
    }

    @NotNull
    /* renamed from: a */
    public final QiYouRequest m11518a(@NotNull String id, @NotNull String page) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(page, "page");
        JSONObject a = m11520a(this, "index", "moreStructData", null, 4, null);
        a.put(VUserManagerService.ATTR_ID, id);
        a.put("page", page);
        String jSONObject = a.toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    @NotNull
    /* renamed from: a */
    public final QiYouRequest m11521a(int i, @NotNull String keywords) {
        Intrinsics.m3923c(keywords, "keywords");
        JSONObject a = m11520a(this, "search", "index", null, 4, null);
        a.put("page", String.valueOf(i));
        a.put("keywords", keywords);
        String jSONObject = a.toString();
        Intrinsics.m3926b(jSONObject, "jsonObject.toString()");
        return new QiYouRequest(m11512d(jSONObject));
    }

    /* renamed from: a */
    public static /* synthetic */ JSONObject m11520a(QiYouHandler qiYouHandler, String str, String str2, String DEVICE_ID, int i, Object obj) {
        if ((i & 4) != 0) {
            DEVICE_ID = AppConst.QiYouConfig.f28889c;
            Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        }
        return qiYouHandler.m11517a(str, str2, DEVICE_ID);
    }

    /* renamed from: a */
    public final JSONObject m11517a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app_type", "local");
        jSONObject.put("mod", str);
        jSONObject.put("code", str2);
        jSONObject.put("build_id", AppConst.QiYouConfig.f28893g);
        jSONObject.put("bundle_id", AppConst.QiYouConfig.f28894h);
        jSONObject.put("oauth_type", AppConst.QiYouConfig.f28895i);
        jSONObject.put("oauth_id", str3);
        jSONObject.put(VUserManagerService.ATTR_USER_VERSION, AppConst.QiYouConfig.f28888b);
        jSONObject.put("apiV2", "v2");
        return jSONObject;
    }
}
