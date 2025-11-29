package com.qq.ssw.v2.nidongde.xiangjiao.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryModel */
/* loaded from: classes.dex */
public final class XJCategoryModel {
    private final List<XJAreaModel> areas;
    private final List<XJCategoryItemModel> categories;
    private final List<XJCategoryDefinitionModel> definitions;
    private final List<XJDurationModel> durations;
    private final List<XJLangVoiceModel> langvoices;
    private final List<XJCategoryMosaicsModel> mosaics;
    private final List<XJCategoryOrderModel> orders;
    private final XJCategoryParamsModel params;
    private final List<XJVideoModel> vodrows;
    private final List<XJYearModel> years;

    public XJCategoryModel(XJCategoryParamsModel xJCategoryParamsModel, List<XJVideoModel> list, List<XJCategoryOrderModel> list2, List<XJCategoryItemModel> list3, List<XJAreaModel> list4, List<XJYearModel> list5, List<XJCategoryDefinitionModel> list6, List<XJDurationModel> list7, List<XJCategoryMosaicsModel> list8, List<XJLangVoiceModel> list9) {
        C5964j.m2153e(xJCategoryParamsModel, "params");
        C5964j.m2153e(list, "vodrows");
        C5964j.m2153e(list2, "orders");
        C5964j.m2153e(list3, "categories");
        C5964j.m2153e(list4, "areas");
        C5964j.m2153e(list5, "years");
        C5964j.m2153e(list6, "definitions");
        C5964j.m2153e(list7, "durations");
        C5964j.m2153e(list8, "mosaics");
        C5964j.m2153e(list9, "langvoices");
        this.params = xJCategoryParamsModel;
        this.vodrows = list;
        this.orders = list2;
        this.categories = list3;
        this.areas = list4;
        this.years = list5;
        this.definitions = list6;
        this.durations = list7;
        this.mosaics = list8;
        this.langvoices = list9;
    }

    public final XJCategoryParamsModel component1() {
        return this.params;
    }

    public final List<XJLangVoiceModel> component10() {
        return this.langvoices;
    }

    public final List<XJVideoModel> component2() {
        return this.vodrows;
    }

    public final List<XJCategoryOrderModel> component3() {
        return this.orders;
    }

    public final List<XJCategoryItemModel> component4() {
        return this.categories;
    }

    public final List<XJAreaModel> component5() {
        return this.areas;
    }

    public final List<XJYearModel> component6() {
        return this.years;
    }

    public final List<XJCategoryDefinitionModel> component7() {
        return this.definitions;
    }

    public final List<XJDurationModel> component8() {
        return this.durations;
    }

    public final List<XJCategoryMosaicsModel> component9() {
        return this.mosaics;
    }

    public final XJCategoryModel copy(XJCategoryParamsModel xJCategoryParamsModel, List<XJVideoModel> list, List<XJCategoryOrderModel> list2, List<XJCategoryItemModel> list3, List<XJAreaModel> list4, List<XJYearModel> list5, List<XJCategoryDefinitionModel> list6, List<XJDurationModel> list7, List<XJCategoryMosaicsModel> list8, List<XJLangVoiceModel> list9) {
        C5964j.m2153e(xJCategoryParamsModel, "params");
        C5964j.m2153e(list, "vodrows");
        C5964j.m2153e(list2, "orders");
        C5964j.m2153e(list3, "categories");
        C5964j.m2153e(list4, "areas");
        C5964j.m2153e(list5, "years");
        C5964j.m2153e(list6, "definitions");
        C5964j.m2153e(list7, "durations");
        C5964j.m2153e(list8, "mosaics");
        C5964j.m2153e(list9, "langvoices");
        return new XJCategoryModel(xJCategoryParamsModel, list, list2, list3, list4, list5, list6, list7, list8, list9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryModel)) {
            return false;
        }
        XJCategoryModel xJCategoryModel = (XJCategoryModel) obj;
        return C5964j.m2157a(this.params, xJCategoryModel.params) && C5964j.m2157a(this.vodrows, xJCategoryModel.vodrows) && C5964j.m2157a(this.orders, xJCategoryModel.orders) && C5964j.m2157a(this.categories, xJCategoryModel.categories) && C5964j.m2157a(this.areas, xJCategoryModel.areas) && C5964j.m2157a(this.years, xJCategoryModel.years) && C5964j.m2157a(this.definitions, xJCategoryModel.definitions) && C5964j.m2157a(this.durations, xJCategoryModel.durations) && C5964j.m2157a(this.mosaics, xJCategoryModel.mosaics) && C5964j.m2157a(this.langvoices, xJCategoryModel.langvoices);
    }

    public final List<XJAreaModel> getAreas() {
        return this.areas;
    }

    public final List<XJCategoryItemModel> getCategories() {
        return this.categories;
    }

    public final List<XJCategoryDefinitionModel> getDefinitions() {
        return this.definitions;
    }

    public final List<XJDurationModel> getDurations() {
        return this.durations;
    }

    public final List<XJLangVoiceModel> getLangvoices() {
        return this.langvoices;
    }

    public final List<XJCategoryMosaicsModel> getMosaics() {
        return this.mosaics;
    }

    public final List<XJCategoryOrderModel> getOrders() {
        return this.orders;
    }

    public final XJCategoryParamsModel getParams() {
        return this.params;
    }

    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    public final List<XJYearModel> getYears() {
        return this.years;
    }

    public int hashCode() {
        return this.langvoices.hashCode() + outline.m3632d0(this.mosaics, outline.m3632d0(this.durations, outline.m3632d0(this.definitions, outline.m3632d0(this.years, outline.m3632d0(this.areas, outline.m3632d0(this.categories, outline.m3632d0(this.orders, outline.m3632d0(this.vodrows, this.params.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("XJCategoryModel(params=");
        T.append(this.params);
        T.append(", vodrows=");
        T.append(this.vodrows);
        T.append(", orders=");
        T.append(this.orders);
        T.append(", categories=");
        T.append(this.categories);
        T.append(", areas=");
        T.append(this.areas);
        T.append(", years=");
        T.append(this.years);
        T.append(", definitions=");
        T.append(this.definitions);
        T.append(", durations=");
        T.append(this.durations);
        T.append(", mosaics=");
        T.append(this.mosaics);
        T.append(", langvoices=");
        return outline.m3651O(T, this.langvoices, ')');
    }
}
