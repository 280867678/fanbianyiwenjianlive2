package com.hex.wanshiwu.v2.nidongde.xiongmao.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoImgUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoImgUtil */
/* loaded from: classes2.dex */
public final class XiongMaoImgUtil {
    @NotNull

    /* renamed from: a */
    public static final XiongMaoImgUtil f31973a = new XiongMaoImgUtil();

    /* renamed from: a */
    public final boolean m9757a(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return StringsKt__StringsKt.m3696a((CharSequence) url, (CharSequence) "XIONGMAO211120:", false, 2, (Object) null);
    }

    @NotNull
    /* renamed from: b */
    public final String m9756b(@NotNull String originalImgPath) {
        Intrinsics.m3923c(originalImgPath, "originalImgPath");
        return Intrinsics.m3930a("XIONGMAO211120:", (Object) originalImgPath);
    }

    @NotNull
    /* renamed from: c */
    public final String m9755c(@NotNull String packedUrl) {
        Intrinsics.m3923c(packedUrl, "packedUrl");
        String substring = packedUrl.substring(15);
        Intrinsics.m3926b(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }
}
