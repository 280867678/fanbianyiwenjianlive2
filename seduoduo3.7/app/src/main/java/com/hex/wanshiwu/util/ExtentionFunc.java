package com.hex.wanshiwu.util;

import com.hex.wanshiwu.v2.nidongde.madou.util.MaDouUtil;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.util.ExtentionFuncKt */
/* loaded from: classes2.dex */
public final class ExtentionFunc {
    @NotNull
    /* renamed from: a */
    public static final RequestBody m14710a(@NotNull Object obj) {
        Intrinsics.m3923c(obj, "<this>");
        RequestBody a = RequestBody.m3144a(MediaType.m3229b("Content-Type, application/json"), MaDouUtil.m12084b(GsonUtil.m14693b(obj)));
        Intrinsics.m3926b(a, "create(\n        MediaType.parse(\"Content-Type, application/json\"),\n        MaDouUtil.encryptRequest(GsonUtil.toJsonByForceSerializeNull(this))\n    )");
        return a;
    }
}
