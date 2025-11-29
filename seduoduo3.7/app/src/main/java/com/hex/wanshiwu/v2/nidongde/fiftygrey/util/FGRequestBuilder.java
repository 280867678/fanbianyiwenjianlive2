package com.hex.wanshiwu.v2.nidongde.fiftygrey.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.request.FGRequest;
import com.lody.virtual.server.p371pm.VUserManagerService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: FGRequestBuilder.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGRequestBuilder */
/* loaded from: classes2.dex */
public final class FGRequestBuilder {
    @NotNull

    /* renamed from: a */
    public static final FGRequestBuilder f29854a = new FGRequestBuilder();

    @NotNull
    /* renamed from: a */
    public final FGRequest m13577a() {
        return m13574a(m13563i());
    }

    @NotNull
    /* renamed from: b */
    public final FGRequest m13571b(int i, @NotNull String kw) {
        Intrinsics.m3923c(kw, "kw");
        JSONObject i2 = m13563i();
        i2.put("size", "50");
        i2.put("page", String.valueOf(i));
        i2.put("keyword", kw);
        return m13574a(i2);
    }

    @NotNull
    /* renamed from: c */
    public final FGRequest m13569c(int i, @NotNull String id) {
        Intrinsics.m3923c(id, "id");
        JSONObject i2 = m13563i();
        i2.put("size", "50");
        i2.put("orderBy", VUserManagerService.ATTR_ID);
        i2.put(VUserManagerService.ATTR_ID, id);
        i2.put("page", String.valueOf(i));
        return m13574a(i2);
    }

    @NotNull
    /* renamed from: d */
    public final String m13568d() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvList/featuredAv");
    }

    @NotNull
    /* renamed from: e */
    public final String m13567e() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvList/recommend");
    }

    @NotNull
    /* renamed from: f */
    public final String m13566f() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvSearch/video");
    }

    @NotNull
    /* renamed from: g */
    public final String m13565g() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvList/style");
    }

    @NotNull
    /* renamed from: h */
    public final String m13564h() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvSearch/getStyle");
    }

    /* renamed from: i */
    public final JSONObject m13563i() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("system_build_id", AppConst.FGConfig.f28777d);
        jSONObject.put("app_status", AppConst.FGConfig.f28776c);
        jSONObject.put("system_version", AppConst.FGConfig.f28778e);
        jSONObject.put("system_build_aff", "");
        jSONObject.put("system_app_type", "local");
        jSONObject.put("new_player", "fx");
        jSONObject.put("system_oauth_id", AppConst.FGConfig.f28775b);
        jSONObject.put("system_oauth_type", "android");
        String TOKEN = AppConst.FGConfig.f28774a;
        Intrinsics.m3926b(TOKEN, "TOKEN");
        if (TOKEN.length() > 0) {
            jSONObject.put("system_token", AppConst.FGConfig.f28774a);
        }
        return jSONObject;
    }

    @NotNull
    /* renamed from: a */
    public final FGRequest m13576a(int i) {
        JSONObject i2 = m13563i();
        i2.put("limit", "20");
        i2.put("lastId", "0");
        i2.put("page", String.valueOf(i));
        return m13574a(i2);
    }

    @NotNull
    /* renamed from: b */
    public final FGRequest m13572b(int i) {
        JSONObject i2 = m13563i();
        i2.put("banner", i == 1 ? "true" : "false");
        i2.put("page", String.valueOf(i));
        return m13574a(i2);
    }

    @NotNull
    /* renamed from: c */
    public final String m13570c() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvSearch/singleStyle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @NotNull
    /* renamed from: a */
    public final FGRequest m13575a(int i, @NotNull String path) {
        String str;
        Intrinsics.m3923c(path, "path");
        JSONObject i2 = m13563i();
        switch (path.hashCode()) {
            case -1006319389:
                if (path.equals("%E6%9C%80%E6%96%B0")) {
                    str = "16";
                    break;
                }
                str = "19";
                break;
            case -377369018:
                if (path.equals("%E4%BA%BA%E5%85%BD")) {
                    str = "13";
                    break;
                }
                str = "19";
                break;
            case -369027831:
                if (path.equals("%E4%BA%BA%E5%A6%96")) {
                    str = "18";
                    break;
                }
                str = "19";
                break;
            case -273959174:
                if (path.equals("%E5%81%B7%E7%AA%A5")) {
                    str = "17";
                    break;
                }
                str = "19";
                break;
            case 2650:
                if (path.equals("SM")) {
                    str = "12";
                    break;
                }
                str = "19";
                break;
            case 1950201427:
                if (path.equals("%E5%B0%91%E5%A5%B3")) {
                    str = "14";
                    break;
                }
                str = "19";
                break;
            case 2129919783:
                if (path.equals("%E6%81%8B%E7%89%A9")) {
                    str = "15";
                    break;
                }
                str = "19";
                break;
            default:
                str = "19";
                break;
        }
        i2.put("tabId", str);
        i2.put("banner", "false");
        i2.put("page", String.valueOf(i));
        return m13574a(i2);
    }

    @NotNull
    /* renamed from: b */
    public final String m13573b() {
        return Intrinsics.m3930a(AppConst.FGConfig.m14674a(), (Object) "/api.php/api/MvList/featured");
    }

    /* renamed from: a */
    public final FGRequest m13574a(JSONObject jSONObject) {
        String data = FGEncrypt.m13582a(jSONObject.toString());
        String timestamp = FGEncrypt.m13583a();
        String sign = FGSign.m13558c("data=" + ((Object) data) + "&timestamp=" + ((Object) timestamp) + "81d7beac44a86f4337f534ec93328370");
        Intrinsics.m3926b(data, "data");
        Intrinsics.m3926b(sign, "sign");
        Intrinsics.m3926b(timestamp, "timestamp");
        return new FGRequest(data, sign, timestamp);
    }
}
