package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class TitleItemBinderBean {
    public final boolean showMore;
    public final String title;

    public TitleItemBinderBean(String str, boolean z) {
        C1907tw.OooO0o0(str, "title");
        this.title = str;
        this.showMore = z;
    }

    public static /* synthetic */ TitleItemBinderBean copy$default(TitleItemBinderBean titleItemBinderBean, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titleItemBinderBean.title;
        }
        if ((i & 2) != 0) {
            z = titleItemBinderBean.showMore;
        }
        return titleItemBinderBean.copy(str, z);
    }

    public final String component1() {
        return this.title;
    }

    public final boolean component2() {
        return this.showMore;
    }

    public final TitleItemBinderBean copy(String str, boolean z) {
        C1907tw.OooO0o0(str, "title");
        return new TitleItemBinderBean(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TitleItemBinderBean)) {
            return false;
        }
        TitleItemBinderBean titleItemBinderBean = (TitleItemBinderBean) obj;
        return C1907tw.OooO00o(this.title, titleItemBinderBean.title) && this.showMore == titleItemBinderBean.showMore;
    }

    public final boolean getShowMore() {
        return this.showMore;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.showMore;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode + i;
    }

    public String toString() {
        return "TitleItemBinderBean(title=" + this.title + ", showMore=" + this.showMore + ")";
    }

    public /* synthetic */ TitleItemBinderBean(String str, boolean z, int i, C1728ow owVar) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
