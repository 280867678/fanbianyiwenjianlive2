package com.hex.wanshiwu.v2.nidongde.riye.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: RiYeImgUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.util.RiYeImgUtil */
/* loaded from: classes2.dex */
public final class RiYeImgUtil {
    @NotNull

    /* renamed from: a */
    public static final RiYeImgUtil f31203a = new RiYeImgUtil();

    /* renamed from: a */
    public final boolean m11401a(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return StringsKt__StringsKt.m3696a((CharSequence) url, (CharSequence) "RIYE211114:", false, 2, (Object) null);
    }

    @NotNull
    /* renamed from: b */
    public final String m11400b(@NotNull String originalImgPath) {
        Intrinsics.m3923c(originalImgPath, "originalImgPath");
        return Intrinsics.m3930a("RIYE211114:", (Object) originalImgPath);
    }

    @NotNull
    /* renamed from: c */
    public final String m11399c(@NotNull String packedUrl) {
        Intrinsics.m3923c(packedUrl, "packedUrl");
        String substring = packedUrl.substring(11);
        Intrinsics.m3926b(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }
}
