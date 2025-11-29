package com.cxw.hv_xj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class HotSpotEntity {
    public final List<Vod> vodrows;

    public HotSpotEntity(List<Vod> list) {
        C1907tw.OooO0o0(list, "vodrows");
        this.vodrows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HotSpotEntity copy$default(HotSpotEntity hotSpotEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hotSpotEntity.vodrows;
        }
        return hotSpotEntity.copy(list);
    }

    public final List<Vod> component1() {
        return this.vodrows;
    }

    public final HotSpotEntity copy(List<Vod> list) {
        C1907tw.OooO0o0(list, "vodrows");
        return new HotSpotEntity(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof HotSpotEntity) && C1907tw.OooO00o(this.vodrows, ((HotSpotEntity) obj).vodrows);
        }
        return true;
    }

    public final List<Vod> getVodrows() {
        return this.vodrows;
    }

    public int hashCode() {
        List<Vod> list = this.vodrows;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "HotSpotEntity(vodrows=" + this.vodrows + ")";
    }
}
