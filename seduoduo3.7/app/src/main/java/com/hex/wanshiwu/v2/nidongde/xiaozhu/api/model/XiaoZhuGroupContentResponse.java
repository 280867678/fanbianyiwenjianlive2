package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuGroupContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupContentResponse */
/* loaded from: classes2.dex */
public final class XiaoZhuGroupContentResponse {
    public final int lower;
    public final int total;
    public final int upper;
    @NotNull
    public final List<XiaoZhuVideo> videos;

    public XiaoZhuGroupContentResponse(@NotNull List<XiaoZhuVideo> videos, int i, int i2, int i3) {
        Intrinsics.m3923c(videos, "videos");
        this.videos = videos;
        this.lower = i;
        this.upper = i2;
        this.total = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiaoZhuGroupContentResponse copy$default(XiaoZhuGroupContentResponse xiaoZhuGroupContentResponse, List list, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            list = xiaoZhuGroupContentResponse.videos;
        }
        if ((i4 & 2) != 0) {
            i = xiaoZhuGroupContentResponse.lower;
        }
        if ((i4 & 4) != 0) {
            i2 = xiaoZhuGroupContentResponse.upper;
        }
        if ((i4 & 8) != 0) {
            i3 = xiaoZhuGroupContentResponse.total;
        }
        return xiaoZhuGroupContentResponse.copy(list, i, i2, i3);
    }

    @NotNull
    public final List<XiaoZhuVideo> component1() {
        return this.videos;
    }

    public final int component2() {
        return this.lower;
    }

    public final int component3() {
        return this.upper;
    }

    public final int component4() {
        return this.total;
    }

    @NotNull
    public final XiaoZhuGroupContentResponse copy(@NotNull List<XiaoZhuVideo> videos, int i, int i2, int i3) {
        Intrinsics.m3923c(videos, "videos");
        return new XiaoZhuGroupContentResponse(videos, i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiaoZhuGroupContentResponse)) {
            return false;
        }
        XiaoZhuGroupContentResponse xiaoZhuGroupContentResponse = (XiaoZhuGroupContentResponse) obj;
        return Intrinsics.m3933a(this.videos, xiaoZhuGroupContentResponse.videos) && this.lower == xiaoZhuGroupContentResponse.lower && this.upper == xiaoZhuGroupContentResponse.upper && this.total == xiaoZhuGroupContentResponse.total;
    }

    public final int getLower() {
        return this.lower;
    }

    public final int getTotal() {
        return this.total;
    }

    public final int getUpper() {
        return this.upper;
    }

    @NotNull
    public final List<XiaoZhuVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.lower).hashCode();
        hashCode2 = Integer.valueOf(this.upper).hashCode();
        hashCode3 = Integer.valueOf(this.total).hashCode();
        return (((((this.videos.hashCode() * 31) + hashCode) * 31) + hashCode2) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "XiaoZhuGroupContentResponse(videos=" + this.videos + ", lower=" + this.lower + ", upper=" + this.upper + ", total=" + this.total + ')';
    }
}
