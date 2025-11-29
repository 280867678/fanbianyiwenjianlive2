package com.hex.wanshiwu.v2.nidongde.youshou.util;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: YouShouImgUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouImgUtil */
/* loaded from: classes2.dex */
public final class YouShouImgUtil {
    @NotNull

    /* renamed from: a */
    public static final YouShouImgUtil f32106a = new YouShouImgUtil();

    /* renamed from: a */
    public final boolean m9444a(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return StringsKt__StringsKt.m3696a((CharSequence) url, (CharSequence) "YOUSHOU211110:", false, 2, (Object) null);
    }

    @NotNull
    /* renamed from: b */
    public final String m9443b(@NotNull String originalImgPath) {
        Intrinsics.m3923c(originalImgPath, "originalImgPath");
        return "YOUSHOU211110:" + ((Object) AppConst.YouShouConfig.f28991b) + '/' + originalImgPath;
    }

    @NotNull
    /* renamed from: c */
    public final String m9442c(@NotNull String packedUrl) {
        Intrinsics.m3923c(packedUrl, "packedUrl");
        String substring = packedUrl.substring(14);
        Intrinsics.m3926b(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }
}
