package com.hex.wanshiwu.v2.nidongde.youshou.util;

import android.os.Build;
import com.hex.wanshiwu.v2.config.AppConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: YouShouHeaderUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouHeaderUtil */
/* loaded from: classes2.dex */
public final class YouShouHeaderUtil {
    @NotNull

    /* renamed from: a */
    public static final YouShouHeaderUtil f32105a = new YouShouHeaderUtil();

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m9445a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("User-Agent", "okhttp/3.10.0");
        linkedHashMap.put("platform", "android");
        linkedHashMap.put("v", "vMH3KLaX");
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.m3926b(MANUFACTURER, "MANUFACTURER");
        linkedHashMap.put("phonemodel", MANUFACTURER);
        linkedHashMap.put("systemversion", Intrinsics.m3930a("android:", (Object) Build.VERSION.RELEASE));
        linkedHashMap.put("channelID", "10000");
        String DEVICE_ID = AppConst.YouShouConfig.f28992c;
        Intrinsics.m3926b(DEVICE_ID, "DEVICE_ID");
        linkedHashMap.put("mac", DEVICE_ID);
        return linkedHashMap;
    }
}
