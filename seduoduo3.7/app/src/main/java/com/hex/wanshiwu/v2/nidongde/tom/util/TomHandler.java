package com.hex.wanshiwu.v2.nidongde.tom.util;

import com.hex.wanshiwu.v2.config.AppConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TomHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.util.TomHandler */
/* loaded from: classes2.dex */
public final class TomHandler {
    @NotNull

    /* renamed from: a */
    public static final TomHandler f31472a = new TomHandler();

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m10810a() {
        return MapsKt__MapsKt.m4152a(TuplesKt.m4405a("deviceId", AppConst.TomConfig.f28929b), TuplesKt.m4405a("plat", "1"));
    }

    @NotNull
    /* renamed from: b */
    public final String m10807b() {
        return Intrinsics.m3930a(AppConst.TomConfig.f28928a, (Object) "/api/movie/getMovieDetail");
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m10809a(@NotNull String movieId) {
        Intrinsics.m3923c(movieId, "movieId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(m10810a());
        linkedHashMap.put("movieId", movieId);
        return linkedHashMap;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, String> m10808a(@NotNull String kw, int i) {
        Intrinsics.m3923c(kw, "kw");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(m10810a());
        linkedHashMap.put("page", String.valueOf(i));
        linkedHashMap.put("keyword", kw);
        return linkedHashMap;
    }
}
