package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoVideosResponse */
/* loaded from: classes2.dex */
public final class YaBoVideosResponse {
    public final int current_page;
    @NotNull
    public final List<YaBoVideo> data;

    public YaBoVideosResponse(int i, @NotNull List<YaBoVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.current_page = i;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YaBoVideosResponse copy$default(YaBoVideosResponse yaBoVideosResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yaBoVideosResponse.current_page;
        }
        if ((i2 & 2) != 0) {
            list = yaBoVideosResponse.data;
        }
        return yaBoVideosResponse.copy(i, list);
    }

    public final int component1() {
        return this.current_page;
    }

    @NotNull
    public final List<YaBoVideo> component2() {
        return this.data;
    }

    @NotNull
    public final YaBoVideosResponse copy(int i, @NotNull List<YaBoVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new YaBoVideosResponse(i, data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoVideosResponse)) {
            return false;
        }
        YaBoVideosResponse yaBoVideosResponse = (YaBoVideosResponse) obj;
        return this.current_page == yaBoVideosResponse.current_page && Intrinsics.m3933a(this.data, yaBoVideosResponse.data);
    }

    public final int getCurrent_page() {
        return this.current_page;
    }

    @NotNull
    public final List<YaBoVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.current_page).hashCode();
        return (hashCode * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoVideosResponse(current_page=" + this.current_page + ", data=" + this.data + ')';
    }
}
