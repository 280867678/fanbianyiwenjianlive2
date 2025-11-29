package com.hex.wanshiwu.v2.nidongde.zyd.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ZYDHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.util.ZYDHandler */
/* loaded from: classes2.dex */
public final class ZYDHandler {
    @NotNull

    /* renamed from: a */
    public static final ZYDHandler f32206a = new ZYDHandler();
    @NotNull

    /* renamed from: b */
    public static Platform f32207b = Platform.LuTubeAv;
    @NotNull

    /* renamed from: c */
    public static String f32208c;

    static {
        String str = AppConst.LutubeConfig.f28833b;
        Intrinsics.m3934a((Object) str);
        f32208c = str;
    }
}
