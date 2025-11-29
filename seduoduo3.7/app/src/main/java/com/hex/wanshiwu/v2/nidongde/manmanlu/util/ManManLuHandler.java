package com.hex.wanshiwu.v2.nidongde.manmanlu.util;

import android.util.Log;
import android.util.Pair;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ManManLuHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuHandler */
/* loaded from: classes2.dex */
public final class ManManLuHandler {
    @NotNull

    /* renamed from: b */
    public static final String f30968b;
    @NotNull

    /* renamed from: a */
    public static final ManManLuHandler f30967a = new ManManLuHandler();
    @NotNull

    /* renamed from: c */
    public static Platform f30969c = Platform.ManManLu;

    static {
        String simpleName = ManManLuHandler.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "ManManLuHandler::class.java.simpleName");
        f30968b = simpleName;
    }

    /* renamed from: a */
    public final void m11973a(@NotNull Platform platform) {
        Intrinsics.m3923c(platform, "<set-?>");
        f30969c = platform;
    }

    @NotNull
    /* renamed from: b */
    public final List<Pair<String, Integer>> m11971b() {
        if (!ManManLuPlatformUtil.m11968a(f30969c.f31561ua)) {
            return new ArrayList();
        }
        List<Pair<String, Integer>> COMMMIT_TABS = AppConst.ManManLuConfig.f28860j;
        Intrinsics.m3926b(COMMMIT_TABS, "COMMMIT_TABS");
        return COMMMIT_TABS;
    }

    @NotNull
    /* renamed from: c */
    public final String m11970c() {
        String str;
        String str2;
        if (ManManLuPlatformUtil.m11968a(f30969c.f31561ua)) {
            str2 = AppConst.ManManLuConfig.f28857g;
            str = "TOKEN";
        } else {
            str2 = AppConst.NaNaConfig.f28870a;
            str = "HOST_URL";
        }
        Intrinsics.m3926b(str2, str);
        return str2;
    }

    @NotNull
    /* renamed from: a */
    public final String m11974a() {
        String str;
        String str2;
        if (ManManLuPlatformUtil.m11968a(f30969c.f31561ua)) {
            str2 = AppConst.ManManLuConfig.f28851a;
            str = "FETCH_HOST_URL";
        } else {
            str2 = AppConst.NaNaConfig.f28870a;
            str = "HOST_URL";
        }
        Intrinsics.m3926b(str2, str);
        return str2;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m11972a(@NotNull String path) {
        Intrinsics.m3923c(path, "path");
        Log.d(f30968b, Intrinsics.m3930a("generate header path", (Object) path));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            HashMap<String, String> COMMON_HEADERS = AppConst.ManManLuConfig.f28861k;
            Intrinsics.m3926b(COMMON_HEADERS, "COMMON_HEADERS");
            linkedHashMap.putAll(COMMON_HEADERS);
            String payload = ManManLuPayloadUtil.m11969a();
            Intrinsics.m3926b(payload, "payload");
            linkedHashMap.put("payload", payload);
            String a = ManManLuEncryptUtil.m11975a(payload, path);
            Intrinsics.m3926b(a, "generateEbody(payload, path)");
            linkedHashMap.put("ebody", a);
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }
}
