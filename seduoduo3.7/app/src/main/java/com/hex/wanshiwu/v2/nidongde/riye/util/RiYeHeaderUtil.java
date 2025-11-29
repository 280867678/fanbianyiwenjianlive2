package com.hex.wanshiwu.v2.nidongde.riye.util;

import com.hex.wanshiwu.v2.config.AppConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RiYeHeaderUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.util.RiYeHeaderUtil */
/* loaded from: classes2.dex */
public final class RiYeHeaderUtil {
    @NotNull

    /* renamed from: a */
    public static final RiYeHeaderUtil f31202a = new RiYeHeaderUtil();

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m11403a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String USER_ID = AppConst.RiYeConfig.f28902d;
        Intrinsics.m3926b(USER_ID, "USER_ID");
        boolean z = true;
        if (USER_ID.length() > 0) {
            String USER_ID2 = AppConst.RiYeConfig.f28902d;
            Intrinsics.m3926b(USER_ID2, "USER_ID");
            linkedHashMap.put("user_id", USER_ID2);
        }
        String TOKEN = AppConst.RiYeConfig.f28903e;
        Intrinsics.m3926b(TOKEN, "TOKEN");
        if (TOKEN.length() <= 0) {
            z = false;
        }
        if (z) {
            String TOKEN2 = AppConst.RiYeConfig.f28903e;
            Intrinsics.m3926b(TOKEN2, "TOKEN");
            linkedHashMap.put("token", TOKEN2);
        }
        String DEVICE_ID = AppConst.RiYeConfig.f28901c;
        Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        linkedHashMap.put("device_id", DEVICE_ID);
        linkedHashMap.put("channel_id", "default_channel");
        linkedHashMap.put("loadimgtype", "1");
        linkedHashMap.put("User-Agent", "okhttp/3.14.1");
        return linkedHashMap;
    }
}
