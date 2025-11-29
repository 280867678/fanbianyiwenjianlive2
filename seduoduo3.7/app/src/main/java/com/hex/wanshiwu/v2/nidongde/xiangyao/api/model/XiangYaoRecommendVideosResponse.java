package com.hex.wanshiwu.v2.nidongde.xiangyao.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiangYaoRecommendVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse */
/* loaded from: classes2.dex */
public final class XiangYaoRecommendVideosResponse {
    @NotNull
    public final List<XiangYaoVideo> data;

    public XiangYaoRecommendVideosResponse(@NotNull List<XiangYaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiangYaoRecommendVideosResponse copy$default(XiangYaoRecommendVideosResponse xiangYaoRecommendVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiangYaoRecommendVideosResponse.data;
        }
        return xiangYaoRecommendVideosResponse.copy(list);
    }

    @NotNull
    public final List<XiangYaoVideo> component1() {
        return this.data;
    }

    @NotNull
    public final XiangYaoRecommendVideosResponse copy(@NotNull List<XiangYaoVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new XiangYaoRecommendVideosResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiangYaoRecommendVideosResponse) && Intrinsics.m3933a(this.data, ((XiangYaoRecommendVideosResponse) obj).data);
    }

    @NotNull
    public final List<XiangYaoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiangYaoRecommendVideosResponse(data=" + this.data + ')';
    }
}
