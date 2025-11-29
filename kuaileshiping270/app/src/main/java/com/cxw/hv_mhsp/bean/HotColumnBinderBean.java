package com.cxw.hv_mhsp.bean;

import com.cxw.hv_mhsp.bean.ColumnBean;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class HotColumnBinderBean {
    public final List<ColumnBean.Column> hotColumn;

    public HotColumnBinderBean(List<ColumnBean.Column> list) {
        C1907tw.OooO0o0(list, "hotColumn");
        this.hotColumn = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HotColumnBinderBean copy$default(HotColumnBinderBean hotColumnBinderBean, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hotColumnBinderBean.hotColumn;
        }
        return hotColumnBinderBean.copy(list);
    }

    public final List<ColumnBean.Column> component1() {
        return this.hotColumn;
    }

    public final HotColumnBinderBean copy(List<ColumnBean.Column> list) {
        C1907tw.OooO0o0(list, "hotColumn");
        return new HotColumnBinderBean(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof HotColumnBinderBean) && C1907tw.OooO00o(this.hotColumn, ((HotColumnBinderBean) obj).hotColumn);
        }
        return true;
    }

    public final List<ColumnBean.Column> getHotColumn() {
        return this.hotColumn;
    }

    public int hashCode() {
        List<ColumnBean.Column> list = this.hotColumn;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "HotColumnBinderBean(hotColumn=" + this.hotColumn + ")";
    }
}
