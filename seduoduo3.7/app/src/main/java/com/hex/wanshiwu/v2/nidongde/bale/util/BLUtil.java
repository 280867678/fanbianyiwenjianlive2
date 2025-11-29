package com.hex.wanshiwu.v2.nidongde.bale.util;

import com.hex.wanshiwu.v2.core.glide.p346bl.BLImageUtil;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BLUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.util.BLUtil */
/* loaded from: classes2.dex */
public final class BLUtil {
    @NotNull

    /* renamed from: a */
    public static final BLUtil f29521a = new BLUtil();

    @NotNull
    /* renamed from: a */
    public final String m13963a(@NotNull String imageUrl) {
        Intrinsics.m3923c(imageUrl, "imageUrl");
        String a = BLImageUtil.m14592a(imageUrl);
        Intrinsics.m3926b(a, "pack(imageUrl)");
        return a;
    }
}
