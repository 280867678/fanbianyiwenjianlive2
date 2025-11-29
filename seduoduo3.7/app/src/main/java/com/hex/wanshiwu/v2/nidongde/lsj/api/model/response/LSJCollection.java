package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJFangYingTingResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCollection */
/* loaded from: classes2.dex */
public final class LSJCollection {
    public final int stationId;
    @NotNull
    public final String stationName;
    @NotNull
    public final List<LSJVideo> videoList;

    public LSJCollection(int i, @NotNull String stationName, @NotNull List<LSJVideo> videoList) {
        Intrinsics.m3923c(stationName, "stationName");
        Intrinsics.m3923c(videoList, "videoList");
        this.stationId = i;
        this.stationName = stationName;
        this.videoList = videoList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJCollection copy$default(LSJCollection lSJCollection, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lSJCollection.stationId;
        }
        if ((i2 & 2) != 0) {
            str = lSJCollection.stationName;
        }
        if ((i2 & 4) != 0) {
            list = lSJCollection.videoList;
        }
        return lSJCollection.copy(i, str, list);
    }

    public final int component1() {
        return this.stationId;
    }

    @NotNull
    public final String component2() {
        return this.stationName;
    }

    @NotNull
    public final List<LSJVideo> component3() {
        return this.videoList;
    }

    @NotNull
    public final LSJCollection copy(int i, @NotNull String stationName, @NotNull List<LSJVideo> videoList) {
        Intrinsics.m3923c(stationName, "stationName");
        Intrinsics.m3923c(videoList, "videoList");
        return new LSJCollection(i, stationName, videoList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCollection)) {
            return false;
        }
        LSJCollection lSJCollection = (LSJCollection) obj;
        return this.stationId == lSJCollection.stationId && Intrinsics.m3933a((Object) this.stationName, (Object) lSJCollection.stationName) && Intrinsics.m3933a(this.videoList, lSJCollection.videoList);
    }

    public final int getStationId() {
        return this.stationId;
    }

    @NotNull
    public final String getStationName() {
        return this.stationName;
    }

    @NotNull
    public final List<LSJVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.stationId).hashCode();
        return (((hashCode * 31) + this.stationName.hashCode()) * 31) + this.videoList.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJCollection(stationId=" + this.stationId + ", stationName=" + this.stationName + ", videoList=" + this.videoList + ')';
    }
}
