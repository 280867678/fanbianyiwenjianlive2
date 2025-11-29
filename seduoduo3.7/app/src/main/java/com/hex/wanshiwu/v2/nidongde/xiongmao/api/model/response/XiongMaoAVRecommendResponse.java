package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoAVRecommendResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendResponse */
/* loaded from: classes2.dex */
public final class XiongMaoAVRecommendResponse {
    @NotNull
    public final List<XiongMaoAVRecommendItem> special;
    @NotNull
    public final List<XiongMaoAVRecommendItem> video_class;
    @NotNull
    public final List<XiongMaoAVRecommendItem> video_default;

    public XiongMaoAVRecommendResponse(@NotNull List<XiongMaoAVRecommendItem> video_default, @NotNull List<XiongMaoAVRecommendItem> special, @NotNull List<XiongMaoAVRecommendItem> video_class) {
        Intrinsics.m3923c(video_default, "video_default");
        Intrinsics.m3923c(special, "special");
        Intrinsics.m3923c(video_class, "video_class");
        this.video_default = video_default;
        this.special = special;
        this.video_class = video_class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoAVRecommendResponse copy$default(XiongMaoAVRecommendResponse xiongMaoAVRecommendResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xiongMaoAVRecommendResponse.video_default;
        }
        if ((i & 2) != 0) {
            list2 = xiongMaoAVRecommendResponse.special;
        }
        if ((i & 4) != 0) {
            list3 = xiongMaoAVRecommendResponse.video_class;
        }
        return xiongMaoAVRecommendResponse.copy(list, list2, list3);
    }

    @NotNull
    public final List<XiongMaoAVRecommendItem> component1() {
        return this.video_default;
    }

    @NotNull
    public final List<XiongMaoAVRecommendItem> component2() {
        return this.special;
    }

    @NotNull
    public final List<XiongMaoAVRecommendItem> component3() {
        return this.video_class;
    }

    @NotNull
    public final XiongMaoAVRecommendResponse copy(@NotNull List<XiongMaoAVRecommendItem> video_default, @NotNull List<XiongMaoAVRecommendItem> special, @NotNull List<XiongMaoAVRecommendItem> video_class) {
        Intrinsics.m3923c(video_default, "video_default");
        Intrinsics.m3923c(special, "special");
        Intrinsics.m3923c(video_class, "video_class");
        return new XiongMaoAVRecommendResponse(video_default, special, video_class);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoAVRecommendResponse)) {
            return false;
        }
        XiongMaoAVRecommendResponse xiongMaoAVRecommendResponse = (XiongMaoAVRecommendResponse) obj;
        return Intrinsics.m3933a(this.video_default, xiongMaoAVRecommendResponse.video_default) && Intrinsics.m3933a(this.special, xiongMaoAVRecommendResponse.special) && Intrinsics.m3933a(this.video_class, xiongMaoAVRecommendResponse.video_class);
    }

    @NotNull
    public final List<XiongMaoAVRecommendItem> getSpecial() {
        return this.special;
    }

    @NotNull
    public final List<XiongMaoAVRecommendItem> getVideo_class() {
        return this.video_class;
    }

    @NotNull
    public final List<XiongMaoAVRecommendItem> getVideo_default() {
        return this.video_default;
    }

    public int hashCode() {
        return (((this.video_default.hashCode() * 31) + this.special.hashCode()) * 31) + this.video_class.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoAVRecommendResponse(video_default=" + this.video_default + ", special=" + this.special + ", video_class=" + this.video_class + ')';
    }
}
