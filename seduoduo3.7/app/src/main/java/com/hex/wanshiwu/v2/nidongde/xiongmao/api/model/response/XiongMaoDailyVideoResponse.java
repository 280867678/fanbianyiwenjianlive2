package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoDailyVideoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse */
/* loaded from: classes2.dex */
public final class XiongMaoDailyVideoResponse {
    @NotNull
    public final List<XiongMaoVideo> video_list;

    public XiongMaoDailyVideoResponse(@NotNull List<XiongMaoVideo> video_list) {
        Intrinsics.m3923c(video_list, "video_list");
        this.video_list = video_list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoDailyVideoResponse copy$default(XiongMaoDailyVideoResponse xiongMaoDailyVideoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoDailyVideoResponse.video_list;
        }
        return xiongMaoDailyVideoResponse.copy(list);
    }

    @NotNull
    public final List<XiongMaoVideo> component1() {
        return this.video_list;
    }

    @NotNull
    public final XiongMaoDailyVideoResponse copy(@NotNull List<XiongMaoVideo> video_list) {
        Intrinsics.m3923c(video_list, "video_list");
        return new XiongMaoDailyVideoResponse(video_list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiongMaoDailyVideoResponse) && Intrinsics.m3933a(this.video_list, ((XiongMaoDailyVideoResponse) obj).video_list);
    }

    @NotNull
    public final List<XiongMaoVideo> getVideo_list() {
        return this.video_list;
    }

    public int hashCode() {
        return this.video_list.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoDailyVideoResponse(video_list=" + this.video_list + ')';
    }
}
