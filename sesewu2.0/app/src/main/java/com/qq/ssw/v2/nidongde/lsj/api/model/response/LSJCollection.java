package com.qq.ssw.v2.nidongde.lsj.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LSJFangYingTingResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJCollection */
/* loaded from: classes.dex */
public final class LSJCollection {
    private final int stationId;
    private final String stationName;
    private final List<LSJVideo> videoList;

    public LSJCollection(int i, String str, List<LSJVideo> list) {
        C5964j.m2153e(str, "stationName");
        C5964j.m2153e(list, "videoList");
        this.stationId = i;
        this.stationName = str;
        this.videoList = list;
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

    public final String component2() {
        return this.stationName;
    }

    public final List<LSJVideo> component3() {
        return this.videoList;
    }

    public final LSJCollection copy(int i, String str, List<LSJVideo> list) {
        C5964j.m2153e(str, "stationName");
        C5964j.m2153e(list, "videoList");
        return new LSJCollection(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCollection)) {
            return false;
        }
        LSJCollection lSJCollection = (LSJCollection) obj;
        return this.stationId == lSJCollection.stationId && C5964j.m2157a(this.stationName, lSJCollection.stationName) && C5964j.m2157a(this.videoList, lSJCollection.videoList);
    }

    public final int getStationId() {
        return this.stationId;
    }

    public final String getStationName() {
        return this.stationName;
    }

    public final List<LSJVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        return this.videoList.hashCode() + outline.m3647S(this.stationName, Integer.hashCode(this.stationId) * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LSJCollection(stationId=");
        T.append(this.stationId);
        T.append(", stationName=");
        T.append(this.stationName);
        T.append(", videoList=");
        return outline.m3651O(T, this.videoList, ')');
    }
}
