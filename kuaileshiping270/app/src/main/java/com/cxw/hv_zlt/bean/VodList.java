package com.cxw.hv_zlt.bean;

import com.cxw.hv_zlt.bean.HotRankEntity;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class VodList {
    public final List<HotRankEntity.VodList> vod;

    public VodList(List<HotRankEntity.VodList> list) {
        C1907tw.OooO0o0(list, "vod");
        this.vod = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VodList copy$default(VodList vodList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = vodList.vod;
        }
        return vodList.copy(list);
    }

    public final List<HotRankEntity.VodList> component1() {
        return this.vod;
    }

    public final VodList copy(List<HotRankEntity.VodList> list) {
        C1907tw.OooO0o0(list, "vod");
        return new VodList(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof VodList) && C1907tw.OooO00o(this.vod, ((VodList) obj).vod);
        }
        return true;
    }

    public final List<HotRankEntity.VodList> getVod() {
        return this.vod;
    }

    public int hashCode() {
        List<HotRankEntity.VodList> list = this.vod;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "VodList(vod=" + this.vod + ")";
    }
}
