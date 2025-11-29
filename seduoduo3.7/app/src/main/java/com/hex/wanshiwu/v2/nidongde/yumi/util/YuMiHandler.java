package com.hex.wanshiwu.v2.nidongde.yumi.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJVideoModel;
import com.hex.wanshiwu.v2.nidongde.yumi.api.model.YuMiVideoModel;
import java.util.List;
import kotlin.collections._Collections;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: YuMiHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yumi.util.YuMiHandler */
/* loaded from: classes2.dex */
public final class YuMiHandler {
    @NotNull

    /* renamed from: a */
    public static final YuMiHandler f32141a = new YuMiHandler();

    @NotNull
    /* renamed from: a */
    public final String m9329a(@NotNull String path) {
        Intrinsics.m3923c(path, "path");
        return AppConst.YuMiConfig.f28997a + path + "serial=40b90322&s_device_id=c9f7717eee8c7869";
    }

    @NotNull
    /* renamed from: a */
    public final String m9330a(@NotNull YuMiVideoModel video) {
        Intrinsics.m3923c(video, "video");
        return (String) _Collections.m4183f((List<? extends Object>) StringsKt__StringsKt.m3686a((CharSequence) video.getPlay_url(), new String[]{"/"}, false, 0, 6, (Object) null));
    }

    @NotNull
    /* renamed from: a */
    public final String m9331a(@NotNull XJVideoModel video) {
        Intrinsics.m3923c(video, "video");
        return (String) _Collections.m4183f((List<? extends Object>) StringsKt__StringsKt.m3686a((CharSequence) video.getPlay_url(), new String[]{"/"}, false, 0, 6, (Object) null));
    }
}
