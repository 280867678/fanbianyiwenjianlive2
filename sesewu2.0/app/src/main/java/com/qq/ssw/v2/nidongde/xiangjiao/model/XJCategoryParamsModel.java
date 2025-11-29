package com.qq.ssw.v2.nidongde.xiangjiao.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryParamsModel */
/* loaded from: classes.dex */
public final class XJCategoryParamsModel {
    private final String areaid;
    private final String cateid;
    private final String definition;
    private final String duration;
    private final String freetype;
    private final String langvoice;
    private final String mosaic;
    private final String orderby;
    private final String yearid;

    public XJCategoryParamsModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        C5964j.m2153e(str, "cateid");
        C5964j.m2153e(str2, "areaid");
        C5964j.m2153e(str3, "yearid");
        C5964j.m2153e(str4, "definition");
        C5964j.m2153e(str5, "duration");
        C5964j.m2153e(str6, "freetype");
        C5964j.m2153e(str7, "mosaic");
        C5964j.m2153e(str8, "langvoice");
        C5964j.m2153e(str9, "orderby");
        this.cateid = str;
        this.areaid = str2;
        this.yearid = str3;
        this.definition = str4;
        this.duration = str5;
        this.freetype = str6;
        this.mosaic = str7;
        this.langvoice = str8;
        this.orderby = str9;
    }

    public final String component1() {
        return this.cateid;
    }

    public final String component2() {
        return this.areaid;
    }

    public final String component3() {
        return this.yearid;
    }

    public final String component4() {
        return this.definition;
    }

    public final String component5() {
        return this.duration;
    }

    public final String component6() {
        return this.freetype;
    }

    public final String component7() {
        return this.mosaic;
    }

    public final String component8() {
        return this.langvoice;
    }

    public final String component9() {
        return this.orderby;
    }

    public final XJCategoryParamsModel copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        C5964j.m2153e(str, "cateid");
        C5964j.m2153e(str2, "areaid");
        C5964j.m2153e(str3, "yearid");
        C5964j.m2153e(str4, "definition");
        C5964j.m2153e(str5, "duration");
        C5964j.m2153e(str6, "freetype");
        C5964j.m2153e(str7, "mosaic");
        C5964j.m2153e(str8, "langvoice");
        C5964j.m2153e(str9, "orderby");
        return new XJCategoryParamsModel(str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryParamsModel)) {
            return false;
        }
        XJCategoryParamsModel xJCategoryParamsModel = (XJCategoryParamsModel) obj;
        return C5964j.m2157a(this.cateid, xJCategoryParamsModel.cateid) && C5964j.m2157a(this.areaid, xJCategoryParamsModel.areaid) && C5964j.m2157a(this.yearid, xJCategoryParamsModel.yearid) && C5964j.m2157a(this.definition, xJCategoryParamsModel.definition) && C5964j.m2157a(this.duration, xJCategoryParamsModel.duration) && C5964j.m2157a(this.freetype, xJCategoryParamsModel.freetype) && C5964j.m2157a(this.mosaic, xJCategoryParamsModel.mosaic) && C5964j.m2157a(this.langvoice, xJCategoryParamsModel.langvoice) && C5964j.m2157a(this.orderby, xJCategoryParamsModel.orderby);
    }

    public final String getAreaid() {
        return this.areaid;
    }

    public final String getCateid() {
        return this.cateid;
    }

    public final String getDefinition() {
        return this.definition;
    }

    public final String getDuration() {
        return this.duration;
    }

    public final String getFreetype() {
        return this.freetype;
    }

    public final String getLangvoice() {
        return this.langvoice;
    }

    public final String getMosaic() {
        return this.mosaic;
    }

    public final String getOrderby() {
        return this.orderby;
    }

    public final String getYearid() {
        return this.yearid;
    }

    public int hashCode() {
        return this.orderby.hashCode() + outline.m3647S(this.langvoice, outline.m3647S(this.mosaic, outline.m3647S(this.freetype, outline.m3647S(this.duration, outline.m3647S(this.definition, outline.m3647S(this.yearid, outline.m3647S(this.areaid, this.cateid.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJCategoryParamsModel(cateid=");
        T.append(this.cateid);
        T.append(", areaid=");
        T.append(this.areaid);
        T.append(", yearid=");
        T.append(this.yearid);
        T.append(", definition=");
        T.append(this.definition);
        T.append(", duration=");
        T.append(this.duration);
        T.append(", freetype=");
        T.append(this.freetype);
        T.append(", mosaic=");
        T.append(this.mosaic);
        T.append(", langvoice=");
        T.append(this.langvoice);
        T.append(", orderby=");
        return outline.m3654L(T, this.orderby, ')');
    }
}
