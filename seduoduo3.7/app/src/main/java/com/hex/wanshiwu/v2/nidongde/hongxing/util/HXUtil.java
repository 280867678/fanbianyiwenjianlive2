package com.hex.wanshiwu.v2.nidongde.hongxing.util;

import com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: HXUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.util.HXUtil */
/* loaded from: classes2.dex */
public final class HXUtil {
    @NotNull

    /* renamed from: a */
    public static final HXUtil f29978a = new HXUtil();

    @NotNull
    /* renamed from: a */
    public final String m13294a(@NotNull HXLiveModel liveVideo) {
        Intrinsics.m3923c(liveVideo, "liveVideo");
        return Intrinsics.m3930a("LIVE_VIDEO_FLAG", (Object) Integer.valueOf(liveVideo.getId()));
    }

    /* renamed from: b */
    public final boolean m13292b(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        return StringsKt__StringsKt.m3696a((CharSequence) id, (CharSequence) "LIVE_VIDEO_FLAG", false, 2, (Object) null);
    }

    @NotNull
    /* renamed from: a */
    public final String m13293a(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        return StringsKt__StringsKt.m3682a(id, "LIVE_VIDEO_FLAG", (String) null, 2, (Object) null);
    }
}
