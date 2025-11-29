package com.qq.ssw.v2.nidongde.madou.api.model.response;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: MDVideoWithCategoryResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoWithCategory */
/* loaded from: classes.dex */
public final class MDVideoWithCategory {
    private final List<MDVideo> fvod;
    private final int nav_amount;
    private final int nav_cid;
    private final String nav_title;

    public MDVideoWithCategory(int i, String str, int i2, List<MDVideo> list) {
        C5964j.m2153e(str, "nav_title");
        C5964j.m2153e(list, "fvod");
        this.nav_cid = i;
        this.nav_title = str;
        this.nav_amount = i2;
        this.fvod = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDVideoWithCategory copy$default(MDVideoWithCategory mDVideoWithCategory, int i, String str, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mDVideoWithCategory.nav_cid;
        }
        if ((i3 & 2) != 0) {
            str = mDVideoWithCategory.nav_title;
        }
        if ((i3 & 4) != 0) {
            i2 = mDVideoWithCategory.nav_amount;
        }
        if ((i3 & 8) != 0) {
            list = mDVideoWithCategory.fvod;
        }
        return mDVideoWithCategory.copy(i, str, i2, list);
    }

    public final int component1() {
        return this.nav_cid;
    }

    public final String component2() {
        return this.nav_title;
    }

    public final int component3() {
        return this.nav_amount;
    }

    public final List<MDVideo> component4() {
        return this.fvod;
    }

    public final MDVideoWithCategory copy(int i, String str, int i2, List<MDVideo> list) {
        C5964j.m2153e(str, "nav_title");
        C5964j.m2153e(list, "fvod");
        return new MDVideoWithCategory(i, str, i2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDVideoWithCategory)) {
            return false;
        }
        MDVideoWithCategory mDVideoWithCategory = (MDVideoWithCategory) obj;
        return this.nav_cid == mDVideoWithCategory.nav_cid && C5964j.m2157a(this.nav_title, mDVideoWithCategory.nav_title) && this.nav_amount == mDVideoWithCategory.nav_amount && C5964j.m2157a(this.fvod, mDVideoWithCategory.fvod);
    }

    public final List<MDVideo> getFvod() {
        return this.fvod;
    }

    public final int getNav_amount() {
        return this.nav_amount;
    }

    public final int getNav_cid() {
        return this.nav_cid;
    }

    public final String getNav_title() {
        return this.nav_title;
    }

    public int hashCode() {
        return this.fvod.hashCode() + outline.m3637b(this.nav_amount, outline.m3647S(this.nav_title, Integer.hashCode(this.nav_cid) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("MDVideoWithCategory(nav_cid=");
        T.append(this.nav_cid);
        T.append(", nav_title=");
        T.append(this.nav_title);
        T.append(", nav_amount=");
        T.append(this.nav_amount);
        T.append(", fvod=");
        return outline.m3651O(T, this.fvod, ')');
    }
}
