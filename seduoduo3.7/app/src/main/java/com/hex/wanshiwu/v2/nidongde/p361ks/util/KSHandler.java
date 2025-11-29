package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.request.KSRequest;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: KSHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSHandler */
/* loaded from: classes2.dex */
public final class KSHandler {
    @NotNull

    /* renamed from: a */
    public static final KSHandler f30347a = new KSHandler();

    @NotNull
    /* renamed from: a */
    public final KSRequest m12824a() {
        String data = KSRequestUtil.m12798a(m12811f().toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: b */
    public final String m12817b() {
        return Intrinsics.m3930a(AppConst.KSConfig.m14672a(), (Object) "/api.php/api/mv/long");
    }

    @NotNull
    /* renamed from: c */
    public final String m12814c() {
        return Intrinsics.m3930a(AppConst.KSConfig.m14672a(), (Object) "/api.php/v2/search/mv");
    }

    @NotNull
    /* renamed from: d */
    public final String m12813d() {
        return Intrinsics.m3930a(AppConst.KSConfig.m14672a(), (Object) "/api.php/v2/ChargeVideo/upIndex");
    }

    @NotNull
    /* renamed from: e */
    public final String m12812e() {
        return Intrinsics.m3930a(AppConst.KSConfig.m14672a(), (Object) "/api.php/v2/ChargeVideo/vipIndex");
    }

    /* renamed from: f */
    public final JSONObject m12811f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("new_player", "fx");
        jSONObject.put("oauth_type", "android");
        jSONObject.put("oauth_id", AppConst.KSConfig.f28810b);
        jSONObject.put("theme", "kslive");
        jSONObject.put(VUserManagerService.ATTR_USER_VERSION, AppConst.KSConfig.f28811c);
        jSONObject.put("token", "");
        return jSONObject;
    }

    @NotNull
    /* renamed from: b */
    public final KSRequest m12816b(int i) {
        JSONObject f = m12811f();
        f.put("limit", "24");
        f.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m12822a(int i, int i2) {
        JSONObject f = m12811f();
        f.put("limit", "24");
        f.put("official", i2 == Platform.KS.f31561ua ? "0" : "1");
        f.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: b */
    public final KSRequest m12815b(int i, @NotNull String userId) {
        Intrinsics.m3923c(userId, "userId");
        JSONObject f = m12811f();
        f.put("limit", "24");
        f.put("page", String.valueOf(i));
        f.put("uid", userId);
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m12820a(int i, @NotNull String tag, int i2) {
        Intrinsics.m3923c(tag, "tag");
        JSONObject f = m12811f();
        f.put("limit", "24");
        f.put("official", i2 == Platform.KS.f31561ua ? "0" : "1");
        f.put("page", String.valueOf(i));
        f.put("tag", tag);
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m12819a(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        JSONObject f = m12811f();
        f.put(VUserManagerService.ATTR_ID, id);
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m12818a(@NotNull String keyword, int i) {
        Intrinsics.m3923c(keyword, "keyword");
        JSONObject f = m12811f();
        f.put("limit", "24");
        f.put("page", String.valueOf(i));
        f.put("kwy", keyword);
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m12821a(int i, @NotNull String tag) {
        Intrinsics.m3923c(tag, "tag");
        JSONObject f = m12811f();
        f.put("limit", "24");
        f.put("page", String.valueOf(i));
        f.put("tag", tag);
        f.put("type", "newest");
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }

    @NotNull
    /* renamed from: a */
    public final KSRequest m12823a(int i) {
        JSONObject f = m12811f();
        f.put("date", "");
        f.put("page", String.valueOf(i));
        String data = KSRequestUtil.m12798a(f.toString());
        Intrinsics.m3926b(data, "data");
        return new KSRequest(data, 0L, 2, null);
    }
}
