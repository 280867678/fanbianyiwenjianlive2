package com.qq.ssw.v2.nidongde.maomi.model;

import java.util.List;
import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MMCollectionContentModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.maomi.model.MMCollectionContentModel */
/* loaded from: classes.dex */
public final class MMCollectionContentModel {
    @SerializedName("data")
    private final List<MMVideoCollectionItem> videos;

    public MMCollectionContentModel(List<MMVideoCollectionItem> list) {
        C5964j.m2153e(list, "videos");
        this.videos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MMCollectionContentModel copy$default(MMCollectionContentModel mMCollectionContentModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mMCollectionContentModel.videos;
        }
        return mMCollectionContentModel.copy(list);
    }

    public final List<MMVideoCollectionItem> component1() {
        return this.videos;
    }

    public final MMCollectionContentModel copy(List<MMVideoCollectionItem> list) {
        C5964j.m2153e(list, "videos");
        return new MMCollectionContentModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MMCollectionContentModel) && C5964j.m2157a(this.videos, ((MMCollectionContentModel) obj).videos);
    }

    public final List<MMVideoCollectionItem> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        return this.videos.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("MMCollectionContentModel(videos="), this.videos, ')');
    }
}
