package com.hex.wanshiwu.v2.nidongde.xiangjiao.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XJCategoryModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangjiao.model.XJCategoryParamsModel */
/* loaded from: classes2.dex */
public final class XJCategoryParamsModel {
    @NotNull
    public final String areaid;
    @NotNull
    public final String cateid;
    @NotNull
    public final String definition;
    @NotNull
    public final String duration;
    @NotNull
    public final String freetype;
    @NotNull
    public final String langvoice;
    @NotNull
    public final String mosaic;
    @NotNull
    public final String orderby;
    @NotNull
    public final String yearid;

    public XJCategoryParamsModel(@NotNull String cateid, @NotNull String areaid, @NotNull String yearid, @NotNull String definition, @NotNull String duration, @NotNull String freetype, @NotNull String mosaic, @NotNull String langvoice, @NotNull String orderby) {
        Intrinsics.m3923c(cateid, "cateid");
        Intrinsics.m3923c(areaid, "areaid");
        Intrinsics.m3923c(yearid, "yearid");
        Intrinsics.m3923c(definition, "definition");
        Intrinsics.m3923c(duration, "duration");
        Intrinsics.m3923c(freetype, "freetype");
        Intrinsics.m3923c(mosaic, "mosaic");
        Intrinsics.m3923c(langvoice, "langvoice");
        Intrinsics.m3923c(orderby, "orderby");
        this.cateid = cateid;
        this.areaid = areaid;
        this.yearid = yearid;
        this.definition = definition;
        this.duration = duration;
        this.freetype = freetype;
        this.mosaic = mosaic;
        this.langvoice = langvoice;
        this.orderby = orderby;
    }

    @NotNull
    public final String component1() {
        return this.cateid;
    }

    @NotNull
    public final String component2() {
        return this.areaid;
    }

    @NotNull
    public final String component3() {
        return this.yearid;
    }

    @NotNull
    public final String component4() {
        return this.definition;
    }

    @NotNull
    public final String component5() {
        return this.duration;
    }

    @NotNull
    public final String component6() {
        return this.freetype;
    }

    @NotNull
    public final String component7() {
        return this.mosaic;
    }

    @NotNull
    public final String component8() {
        return this.langvoice;
    }

    @NotNull
    public final String component9() {
        return this.orderby;
    }

    @NotNull
    public final XJCategoryParamsModel copy(@NotNull String cateid, @NotNull String areaid, @NotNull String yearid, @NotNull String definition, @NotNull String duration, @NotNull String freetype, @NotNull String mosaic, @NotNull String langvoice, @NotNull String orderby) {
        Intrinsics.m3923c(cateid, "cateid");
        Intrinsics.m3923c(areaid, "areaid");
        Intrinsics.m3923c(yearid, "yearid");
        Intrinsics.m3923c(definition, "definition");
        Intrinsics.m3923c(duration, "duration");
        Intrinsics.m3923c(freetype, "freetype");
        Intrinsics.m3923c(mosaic, "mosaic");
        Intrinsics.m3923c(langvoice, "langvoice");
        Intrinsics.m3923c(orderby, "orderby");
        return new XJCategoryParamsModel(cateid, areaid, yearid, definition, duration, freetype, mosaic, langvoice, orderby);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XJCategoryParamsModel)) {
            return false;
        }
        XJCategoryParamsModel xJCategoryParamsModel = (XJCategoryParamsModel) obj;
        return Intrinsics.m3933a((Object) this.cateid, (Object) xJCategoryParamsModel.cateid) && Intrinsics.m3933a((Object) this.areaid, (Object) xJCategoryParamsModel.areaid) && Intrinsics.m3933a((Object) this.yearid, (Object) xJCategoryParamsModel.yearid) && Intrinsics.m3933a((Object) this.definition, (Object) xJCategoryParamsModel.definition) && Intrinsics.m3933a((Object) this.duration, (Object) xJCategoryParamsModel.duration) && Intrinsics.m3933a((Object) this.freetype, (Object) xJCategoryParamsModel.freetype) && Intrinsics.m3933a((Object) this.mosaic, (Object) xJCategoryParamsModel.mosaic) && Intrinsics.m3933a((Object) this.langvoice, (Object) xJCategoryParamsModel.langvoice) && Intrinsics.m3933a((Object) this.orderby, (Object) xJCategoryParamsModel.orderby);
    }

    @NotNull
    public final String getAreaid() {
        return this.areaid;
    }

    @NotNull
    public final String getCateid() {
        return this.cateid;
    }

    @NotNull
    public final String getDefinition() {
        return this.definition;
    }

    @NotNull
    public final String getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getFreetype() {
        return this.freetype;
    }

    @NotNull
    public final String getLangvoice() {
        return this.langvoice;
    }

    @NotNull
    public final String getMosaic() {
        return this.mosaic;
    }

    @NotNull
    public final String getOrderby() {
        return this.orderby;
    }

    @NotNull
    public final String getYearid() {
        return this.yearid;
    }

    public int hashCode() {
        return (((((((((((((((this.cateid.hashCode() * 31) + this.areaid.hashCode()) * 31) + this.yearid.hashCode()) * 31) + this.definition.hashCode()) * 31) + this.duration.hashCode()) * 31) + this.freetype.hashCode()) * 31) + this.mosaic.hashCode()) * 31) + this.langvoice.hashCode()) * 31) + this.orderby.hashCode();
    }

    @NotNull
    public String toString() {
        return "XJCategoryParamsModel(cateid=" + this.cateid + ", areaid=" + this.areaid + ", yearid=" + this.yearid + ", definition=" + this.definition + ", duration=" + this.duration + ", freetype=" + this.freetype + ", mosaic=" + this.mosaic + ", langvoice=" + this.langvoice + ", orderby=" + this.orderby + ')';
    }
}
