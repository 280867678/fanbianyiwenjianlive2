package com.cxw.hv_mhsp.bean;

import com.cxw.hv_mhsp.bean.ColumnBean;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class SpecialBinderBean {
    public final List<ColumnBean.Special> special;

    public SpecialBinderBean(List<ColumnBean.Special> list) {
        C1907tw.OooO0o0(list, "special");
        this.special = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SpecialBinderBean copy$default(SpecialBinderBean specialBinderBean, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = specialBinderBean.special;
        }
        return specialBinderBean.copy(list);
    }

    public final List<ColumnBean.Special> component1() {
        return this.special;
    }

    public final SpecialBinderBean copy(List<ColumnBean.Special> list) {
        C1907tw.OooO0o0(list, "special");
        return new SpecialBinderBean(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof SpecialBinderBean) && C1907tw.OooO00o(this.special, ((SpecialBinderBean) obj).special);
        }
        return true;
    }

    public final List<ColumnBean.Special> getSpecial() {
        return this.special;
    }

    public int hashCode() {
        List<ColumnBean.Special> list = this.special;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "SpecialBinderBean(special=" + this.special + ")";
    }
}
