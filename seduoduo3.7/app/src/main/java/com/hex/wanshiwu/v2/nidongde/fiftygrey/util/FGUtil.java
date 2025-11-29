package com.hex.wanshiwu.v2.nidongde.fiftygrey.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FGUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGUtil */
/* loaded from: classes2.dex */
public final class FGUtil {
    @NotNull

    /* renamed from: a */
    public static final FGUtil f29855a = new FGUtil();

    @NotNull
    /* renamed from: a */
    public final String m13555a(int i) {
        return Intrinsics.m3930a("FGStyle716", (Object) Integer.valueOf(i));
    }

    /* renamed from: b */
    public final boolean m13553b(@NotNull String path) {
        Intrinsics.m3923c(path, "path");
        return StringsKt__StringsKt.m3696a((CharSequence) path, (CharSequence) "FGStyle716", false, 2, (Object) null);
    }

    @NotNull
    /* renamed from: a */
    public final String m13554a(@NotNull String path) {
        Intrinsics.m3923c(path, "path");
        String substring = path.substring(10);
        Intrinsics.m3926b(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }
}
