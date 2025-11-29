package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryItemModel */
/* loaded from: classes.dex */
public final class XJCategoryItemModel {
    private final String cateid;
    private final String catename;

    public XJCategoryItemModel(String str, String str2) {
        C5964j.m2153e(str, "cateid");
        C5964j.m2153e(str2, "catename");
        this.cateid = str;
        this.catename = str2;
    }

    public static /* synthetic */ XJCategoryItemModel copy$default(XJCategoryItemModel xJCategoryItemModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xJCategoryItemModel.cateid;
        }
        if ((i & 2) != 0) {
            str2 = xJCategoryItemModel.catename;
        }
        return xJCategoryItemModel.copy(str, str2);
    }

    public final String component1() {
        return this.cateid;
    }

    public final String component2() {
        return this.catename;
    }

    public final XJCategoryItemModel copy(String str, String str2) {
        C5964j.m2153e(str, "cateid");
        C5964j.m2153e(str2, "catename");
        return new XJCategoryItemModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryItemModel)) {
            return false;
        }
        XJCategoryItemModel xJCategoryItemModel = (XJCategoryItemModel) obj;
        return C5964j.m2157a(this.cateid, xJCategoryItemModel.cateid) && C5964j.m2157a(this.catename, xJCategoryItemModel.catename);
    }

    public final String getCateid() {
        return this.cateid;
    }

    public final String getCatename() {
        return this.catename;
    }

    public int hashCode() {
        return this.catename.hashCode() + (this.cateid.hashCode() * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJCategoryItemModel(cateid=");
        T.append(this.cateid);
        T.append(", catename=");
        return outline.m3654L(T, this.catename, ')');
    }
}
