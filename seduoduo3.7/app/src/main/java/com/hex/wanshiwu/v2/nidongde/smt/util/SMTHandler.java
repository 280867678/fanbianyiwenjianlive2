package com.hex.wanshiwu.v2.nidongde.smt.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSRequestUtil;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: SMTHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.util.SMTHandler */
/* loaded from: classes2.dex */
public final class SMTHandler {
    @NotNull

    /* renamed from: a */
    public static final SMTHandler f31349a = new SMTHandler();

    @NotNull
    /* renamed from: a */
    public final KSRequest m11075a() {
        String data = KSRequestUtil.m12798a(m11065d().toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: b */
    public final KSRequest m11067b(int i, @NotNull String id) {
        Intrinsics.m3923c(id, "id");
        JSONObject d = m11065d();
        d.put("page", String.valueOf(i));
        d.put(VUserManagerService.ATTR_ID, id);
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: c */
    public final String m11066c() {
        return Intrinsics.m3930a(AppConst.SMTConfig.f28909a, (Object) "/api.php/api/av/detail");
    }

    /* renamed from: d */
    public final JSONObject m11065d() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("new_player", "fx");
        jSONObject.put("oauth_type", "android");
        jSONObject.put("oauth_id", AppConst.SMTConfig.f28911c);
        jSONObject.put(VUserManagerService.ATTR_USER_VERSION, AppConst.SMTConfig.f28910b);
        jSONObject.put("token", AppConst.SMTConfig.f28912d);
        jSONObject.put("app_flag", "av");
        return jSONObject;
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m11071a(int i, @NotNull String category, @NotNull String order, @NotNull String tags) {
        Intrinsics.m3923c(category, "category");
        Intrinsics.m3923c(order, "order");
        Intrinsics.m3923c(tags, "tags");
        JSONObject d = m11065d();
        d.put("page", String.valueOf(i));
        boolean z = true;
        if (category.length() > 0) {
            d.put("category", category);
        }
        if (order.length() > 0) {
            d.put("order", order);
        }
        if (tags.length() <= 0) {
            z = false;
        }
        if (z) {
            d.put("tags", tags);
        }
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: b */
    public final String m11068b() {
        return Intrinsics.m3930a(AppConst.SMTConfig.f28909a, (Object) "/api.php/api/av/detailRecommend");
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m11073a(int i, @NotNull KSTab navInfo) {
        Intrinsics.m3923c(navInfo, "navInfo");
        JSONObject d = m11065d();
        d.put("cat", navInfo.getParams());
        d.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m11074a(int i) {
        JSONObject d = m11065d();
        d.put("date", "");
        d.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m11072a(int i, @NotNull String category) {
        Intrinsics.m3923c(category, "category");
        JSONObject d = m11065d();
        d.put("cat", category);
        d.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m11069a(@NotNull String kw, int i) {
        Intrinsics.m3923c(kw, "kw");
        JSONObject d = m11065d();
        d.put("word", kw);
        d.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m11070a(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        JSONObject d = m11065d();
        d.put(VUserManagerService.ATTR_ID, id);
        String data = KSRequestUtil.m12798a(d.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, System.currentTimeMillis());
    }
}
