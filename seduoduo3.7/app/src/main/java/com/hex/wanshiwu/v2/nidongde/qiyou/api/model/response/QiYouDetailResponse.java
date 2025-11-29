package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouDetailResponse */
/* loaded from: classes2.dex */
public final class QiYouDetailResponse {
    @NotNull
    public final List<QiYouVideo> av_list;

    public QiYouDetailResponse(@NotNull List<QiYouVideo> av_list) {
        Intrinsics.m3923c(av_list, "av_list");
        this.av_list = av_list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiYouDetailResponse copy$default(QiYouDetailResponse qiYouDetailResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qiYouDetailResponse.av_list;
        }
        return qiYouDetailResponse.copy(list);
    }

    @NotNull
    public final List<QiYouVideo> component1() {
        return this.av_list;
    }

    @NotNull
    public final QiYouDetailResponse copy(@NotNull List<QiYouVideo> av_list) {
        Intrinsics.m3923c(av_list, "av_list");
        return new QiYouDetailResponse(av_list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouDetailResponse) && Intrinsics.m3933a(this.av_list, ((QiYouDetailResponse) obj).av_list);
    }

    @NotNull
    public final List<QiYouVideo> getAv_list() {
        return this.av_list;
    }

    public int hashCode() {
        return this.av_list.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiYouDetailResponse(av_list=" + this.av_list + ')';
    }
}
