package com.limit.shortvideo.p347dc;

import java.util.List;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.shortvideo.dc.HotShortVideoData */
/* loaded from: classes.dex */
public final class HotShortVideoData {
    private final List<HotShortVideoItem> data;

    public HotShortVideoData(List<HotShortVideoItem> list) {
        C7261l.m1863e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HotShortVideoData copy$default(HotShortVideoData hotShortVideoData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hotShortVideoData.data;
        }
        return hotShortVideoData.copy(list);
    }

    public final List<HotShortVideoItem> component1() {
        return this.data;
    }

    public final HotShortVideoData copy(List<HotShortVideoItem> list) {
        C7261l.m1863e(list, "data");
        return new HotShortVideoData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HotShortVideoData) && C7261l.m1867a(this.data, ((HotShortVideoData) obj).data);
    }

    public final List<HotShortVideoItem> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "HotShortVideoData(data=" + this.data + ')';
    }
}
