package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiTuiJianResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse */
/* loaded from: classes2.dex */
public final class QiuKuiTuiJianResponse {
    @NotNull
    public final List<QiuKuiVideo> data;

    public QiuKuiTuiJianResponse(@NotNull List<QiuKuiVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QiuKuiTuiJianResponse copy$default(QiuKuiTuiJianResponse qiuKuiTuiJianResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qiuKuiTuiJianResponse.data;
        }
        return qiuKuiTuiJianResponse.copy(list);
    }

    @NotNull
    public final List<QiuKuiVideo> component1() {
        return this.data;
    }

    @NotNull
    public final QiuKuiTuiJianResponse copy(@NotNull List<QiuKuiVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new QiuKuiTuiJianResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiuKuiTuiJianResponse) && Intrinsics.m3933a(this.data, ((QiuKuiTuiJianResponse) obj).data);
    }

    @NotNull
    public final List<QiuKuiVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiuKuiTuiJianResponse(data=" + this.data + ')';
    }
}
