package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoSearchResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoSearchResponse */
/* loaded from: classes2.dex */
public final class YaBoSearchResponse {
    @NotNull
    public final List<YaBoVideo> data;

    public YaBoSearchResponse(@NotNull List<YaBoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoSearchResponse copy$default(YaBoSearchResponse yaBoSearchResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = yaBoSearchResponse.data;
        }
        return yaBoSearchResponse.copy(list);
    }

    @NotNull
    public final List<YaBoVideo> component1() {
        return this.data;
    }

    @NotNull
    public final YaBoSearchResponse copy(@NotNull List<YaBoVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new YaBoSearchResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YaBoSearchResponse) && Intrinsics.m3933a(this.data, ((YaBoSearchResponse) obj).data);
    }

    @NotNull
    public final List<YaBoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoSearchResponse(data=" + this.data + ')';
    }
}
