package com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiongMaoAVRecommendResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendItem */
/* loaded from: classes2.dex */
public final class XiongMaoAVRecommendItem {
    @NotNull

    /* renamed from: id */
    public final String f31887id;
    @NotNull
    public final String name;
    @NotNull
    public final List<XiongMaoVideo> video_list;

    public XiongMaoAVRecommendItem(@NotNull String id, @NotNull String name, @NotNull List<XiongMaoVideo> video_list) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(video_list, "video_list");
        this.f31887id = id;
        this.name = name;
        this.video_list = video_list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XiongMaoAVRecommendItem copy$default(XiongMaoAVRecommendItem xiongMaoAVRecommendItem, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiongMaoAVRecommendItem.f31887id;
        }
        if ((i & 2) != 0) {
            str2 = xiongMaoAVRecommendItem.name;
        }
        if ((i & 4) != 0) {
            list = xiongMaoAVRecommendItem.video_list;
        }
        return xiongMaoAVRecommendItem.copy(str, str2, list);
    }

    @NotNull
    public final String component1() {
        return this.f31887id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final List<XiongMaoVideo> component3() {
        return this.video_list;
    }

    @NotNull
    public final XiongMaoAVRecommendItem copy(@NotNull String id, @NotNull String name, @NotNull List<XiongMaoVideo> video_list) {
        Intrinsics.m3923c(id, "id");
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(video_list, "video_list");
        return new XiongMaoAVRecommendItem(id, name, video_list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XiongMaoAVRecommendItem)) {
            return false;
        }
        XiongMaoAVRecommendItem xiongMaoAVRecommendItem = (XiongMaoAVRecommendItem) obj;
        return Intrinsics.m3933a((Object) this.f31887id, (Object) xiongMaoAVRecommendItem.f31887id) && Intrinsics.m3933a((Object) this.name, (Object) xiongMaoAVRecommendItem.name) && Intrinsics.m3933a(this.video_list, xiongMaoAVRecommendItem.video_list);
    }

    @NotNull
    public final String getId() {
        return this.f31887id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<XiongMaoVideo> getVideo_list() {
        return this.video_list;
    }

    public int hashCode() {
        return (((this.f31887id.hashCode() * 31) + this.name.hashCode()) * 31) + this.video_list.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiongMaoAVRecommendItem(id=" + this.f31887id + ", name=" + this.name + ", video_list=" + this.video_list + ')';
    }
}
