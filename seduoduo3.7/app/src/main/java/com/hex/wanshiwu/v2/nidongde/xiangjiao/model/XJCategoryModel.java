package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryModel */
/* loaded from: classes2.dex */
public final class XJCategoryModel {
    @NotNull
    public final List<XJAreaModel> areas;
    @NotNull
    public final List<XJCategoryItemModel> categories;
    @NotNull
    public final List<XJCategoryDefinitionModel> definitions;
    @NotNull
    public final List<XJDurationModel> durations;
    @NotNull
    public final List<XJLangVoiceModel> langvoices;
    @NotNull
    public final List<XJCategoryMosaicsModel> mosaics;
    @NotNull
    public final List<XJCategoryOrderModel> orders;
    @NotNull
    public final XJCategoryParamsModel params;
    @NotNull
    public final List<XJVideoModel> vodrows;
    @NotNull
    public final List<XJYearModel> years;

    public XJCategoryModel(@NotNull XJCategoryParamsModel params, @NotNull List<XJVideoModel> vodrows, @NotNull List<XJCategoryOrderModel> orders, @NotNull List<XJCategoryItemModel> categories, @NotNull List<XJAreaModel> areas, @NotNull List<XJYearModel> years, @NotNull List<XJCategoryDefinitionModel> definitions, @NotNull List<XJDurationModel> durations, @NotNull List<XJCategoryMosaicsModel> mosaics, @NotNull List<XJLangVoiceModel> langvoices) {
        Intrinsics.m3923c(params, "params");
        Intrinsics.m3923c(vodrows, "vodrows");
        Intrinsics.m3923c(orders, "orders");
        Intrinsics.m3923c(categories, "categories");
        Intrinsics.m3923c(areas, "areas");
        Intrinsics.m3923c(years, "years");
        Intrinsics.m3923c(definitions, "definitions");
        Intrinsics.m3923c(durations, "durations");
        Intrinsics.m3923c(mosaics, "mosaics");
        Intrinsics.m3923c(langvoices, "langvoices");
        this.params = params;
        this.vodrows = vodrows;
        this.orders = orders;
        this.categories = categories;
        this.areas = areas;
        this.years = years;
        this.definitions = definitions;
        this.durations = durations;
        this.mosaics = mosaics;
        this.langvoices = langvoices;
    }

    @NotNull
    public final XJCategoryParamsModel component1() {
        return this.params;
    }

    @NotNull
    public final List<XJLangVoiceModel> component10() {
        return this.langvoices;
    }

    @NotNull
    public final List<XJVideoModel> component2() {
        return this.vodrows;
    }

    @NotNull
    public final List<XJCategoryOrderModel> component3() {
        return this.orders;
    }

    @NotNull
    public final List<XJCategoryItemModel> component4() {
        return this.categories;
    }

    @NotNull
    public final List<XJAreaModel> component5() {
        return this.areas;
    }

    @NotNull
    public final List<XJYearModel> component6() {
        return this.years;
    }

    @NotNull
    public final List<XJCategoryDefinitionModel> component7() {
        return this.definitions;
    }

    @NotNull
    public final List<XJDurationModel> component8() {
        return this.durations;
    }

    @NotNull
    public final List<XJCategoryMosaicsModel> component9() {
        return this.mosaics;
    }

    @NotNull
    public final XJCategoryModel copy(@NotNull XJCategoryParamsModel params, @NotNull List<XJVideoModel> vodrows, @NotNull List<XJCategoryOrderModel> orders, @NotNull List<XJCategoryItemModel> categories, @NotNull List<XJAreaModel> areas, @NotNull List<XJYearModel> years, @NotNull List<XJCategoryDefinitionModel> definitions, @NotNull List<XJDurationModel> durations, @NotNull List<XJCategoryMosaicsModel> mosaics, @NotNull List<XJLangVoiceModel> langvoices) {
        Intrinsics.m3923c(params, "params");
        Intrinsics.m3923c(vodrows, "vodrows");
        Intrinsics.m3923c(orders, "orders");
        Intrinsics.m3923c(categories, "categories");
        Intrinsics.m3923c(areas, "areas");
        Intrinsics.m3923c(years, "years");
        Intrinsics.m3923c(definitions, "definitions");
        Intrinsics.m3923c(durations, "durations");
        Intrinsics.m3923c(mosaics, "mosaics");
        Intrinsics.m3923c(langvoices, "langvoices");
        return new XJCategoryModel(params, vodrows, orders, categories, areas, years, definitions, durations, mosaics, langvoices);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryModel)) {
            return false;
        }
        XJCategoryModel xJCategoryModel = (XJCategoryModel) obj;
        return Intrinsics.m3933a(this.params, xJCategoryModel.params) && Intrinsics.m3933a(this.vodrows, xJCategoryModel.vodrows) && Intrinsics.m3933a(this.orders, xJCategoryModel.orders) && Intrinsics.m3933a(this.categories, xJCategoryModel.categories) && Intrinsics.m3933a(this.areas, xJCategoryModel.areas) && Intrinsics.m3933a(this.years, xJCategoryModel.years) && Intrinsics.m3933a(this.definitions, xJCategoryModel.definitions) && Intrinsics.m3933a(this.durations, xJCategoryModel.durations) && Intrinsics.m3933a(this.mosaics, xJCategoryModel.mosaics) && Intrinsics.m3933a(this.langvoices, xJCategoryModel.langvoices);
    }

    @NotNull
    public final List<XJAreaModel> getAreas() {
        return this.areas;
    }

    @NotNull
    public final List<XJCategoryItemModel> getCategories() {
        return this.categories;
    }

    @NotNull
    public final List<XJCategoryDefinitionModel> getDefinitions() {
        return this.definitions;
    }

    @NotNull
    public final List<XJDurationModel> getDurations() {
        return this.durations;
    }

    @NotNull
    public final List<XJLangVoiceModel> getLangvoices() {
        return this.langvoices;
    }

    @NotNull
    public final List<XJCategoryMosaicsModel> getMosaics() {
        return this.mosaics;
    }

    @NotNull
    public final List<XJCategoryOrderModel> getOrders() {
        return this.orders;
    }

    @NotNull
    public final XJCategoryParamsModel getParams() {
        return this.params;
    }

    @NotNull
    public final List<XJVideoModel> getVodrows() {
        return this.vodrows;
    }

    @NotNull
    public final List<XJYearModel> getYears() {
        return this.years;
    }

    public int hashCode() {
        return (((((((((((((((((this.params.hashCode() * 31) + this.vodrows.hashCode()) * 31) + this.orders.hashCode()) * 31) + this.categories.hashCode()) * 31) + this.areas.hashCode()) * 31) + this.years.hashCode()) * 31) + this.definitions.hashCode()) * 31) + this.durations.hashCode()) * 31) + this.mosaics.hashCode()) * 31) + this.langvoices.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJCategoryModel(params=" + this.params + ", vodrows=" + this.vodrows + ", orders=" + this.orders + ", categories=" + this.categories + ", areas=" + this.areas + ", years=" + this.years + ", definitions=" + this.definitions + ", durations=" + this.durations + ", mosaics=" + this.mosaics + ", langvoices=" + this.langvoices + ')';
    }
}
