package com.hex.wanshiwu.v2.nidongde.xiongmao.util;

import com.hex.wanshiwu.v2.config.AppConst;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoRequestHelper.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoRequestHelper */
/* loaded from: classes2.dex */
public final class XiongMaoRequestHelper {
    @NotNull

    /* renamed from: a */
    public static final XiongMaoRequestHelper f31976a = new XiongMaoRequestHelper();

    @NotNull
    /* renamed from: a */
    public final String m9745a(@NotNull String requestParam, @NotNull String oldRequestUrl) {
        Intrinsics.m3923c(requestParam, "requestParam");
        Intrinsics.m3923c(oldRequestUrl, "oldRequestUrl");
        String valueOf = String.valueOf(System.currentTimeMillis() / 1000);
        TreeMap treeMap = new TreeMap();
        String VERSION_CODE = AppConst.XiongMaoConfig.f28955d;
        Intrinsics.m3926b(VERSION_CODE, "VERSION_CODE");
        treeMap.put("appVersionCode", VERSION_CODE);
        String VERSION_NAME = AppConst.XiongMaoConfig.f28954c;
        Intrinsics.m3926b(VERSION_NAME, "VERSION_NAME");
        treeMap.put("appVersionName", VERSION_NAME);
        treeMap.put("os", "android");
        treeMap.put("time", valueOf);
        String TOKEN = AppConst.XiongMaoConfig.f28965n;
        Intrinsics.m3926b(TOKEN, "TOKEN");
        treeMap.put("token", TOKEN);
        String sign = XiongMaoRequestEncryptUtil.m9753a(requestParam, treeMap);
        Intrinsics.m3926b(sign, "sign");
        treeMap.put("sign", sign);
        StringBuilder sb = new StringBuilder(Intrinsics.m3930a(oldRequestUrl, (Object) "?"));
        sb.append(Intrinsics.m3930a("time=", treeMap.get("time")));
        sb.append(Intrinsics.m3930a("&sign=", treeMap.get("sign")));
        sb.append(Intrinsics.m3930a("&os=", treeMap.get("os")));
        sb.append(Intrinsics.m3930a("&appVersionName=", treeMap.get("appVersionName")));
        sb.append(Intrinsics.m3930a("&appVersionCode=", treeMap.get("appVersionCode")));
        sb.append("&token");
        String TOKEN2 = AppConst.XiongMaoConfig.f28965n;
        Intrinsics.m3926b(TOKEN2, "TOKEN");
        sb.append(TOKEN2.length() == 0 ? "" : Intrinsics.m3930a("=", (Object) AppConst.XiongMaoConfig.f28965n));
        String sb2 = sb.toString();
        Intrinsics.m3926b(sb2, "newRequestUrlBuilder.toString()");
        return sb2;
    }
}
