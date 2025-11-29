package com.cxw.hv_zlt.bean;

import com.cxw.hv_zlt.bean.FindEntity;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class OriGod {
    public final List<FindEntity.OriGod> oriGod;

    public OriGod(List<FindEntity.OriGod> list) {
        C1907tw.OooO0o0(list, "oriGod");
        this.oriGod = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OriGod copy$default(OriGod oriGod, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = oriGod.oriGod;
        }
        return oriGod.copy(list);
    }

    public final List<FindEntity.OriGod> component1() {
        return this.oriGod;
    }

    public final OriGod copy(List<FindEntity.OriGod> list) {
        C1907tw.OooO0o0(list, "oriGod");
        return new OriGod(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof OriGod) && C1907tw.OooO00o(this.oriGod, ((OriGod) obj).oriGod);
        }
        return true;
    }

    public final List<FindEntity.OriGod> getOriGod() {
        return this.oriGod;
    }

    public int hashCode() {
        List<FindEntity.OriGod> list = this.oriGod;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "OriGod(oriGod=" + this.oriGod + ")";
    }
}
