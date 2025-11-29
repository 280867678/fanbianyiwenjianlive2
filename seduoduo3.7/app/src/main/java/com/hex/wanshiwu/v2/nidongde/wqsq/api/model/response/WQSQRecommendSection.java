package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQRecommendResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQRecommendSection */
/* loaded from: classes2.dex */
public final class WQSQRecommendSection {
    public final int category_id;
    @Nullable
    public final List<WQSQVideo> list;
    @NotNull
    public final String name;
    public final int type;

    public WQSQRecommendSection(@Nullable List<WQSQVideo> list, @NotNull String name, int i, int i2) {
        Intrinsics.m3923c(name, "name");
        this.list = list;
        this.name = name;
        this.type = i;
        this.category_id = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WQSQRecommendSection copy$default(WQSQRecommendSection wQSQRecommendSection, List list, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            list = wQSQRecommendSection.list;
        }
        if ((i3 & 2) != 0) {
            str = wQSQRecommendSection.name;
        }
        if ((i3 & 4) != 0) {
            i = wQSQRecommendSection.type;
        }
        if ((i3 & 8) != 0) {
            i2 = wQSQRecommendSection.category_id;
        }
        return wQSQRecommendSection.copy(list, str, i, i2);
    }

    @Nullable
    public final List<WQSQVideo> component1() {
        return this.list;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.type;
    }

    public final int component4() {
        return this.category_id;
    }

    @NotNull
    public final WQSQRecommendSection copy(@Nullable List<WQSQVideo> list, @NotNull String name, int i, int i2) {
        Intrinsics.m3923c(name, "name");
        return new WQSQRecommendSection(list, name, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQRecommendSection)) {
            return false;
        }
        WQSQRecommendSection wQSQRecommendSection = (WQSQRecommendSection) obj;
        return Intrinsics.m3933a(this.list, wQSQRecommendSection.list) && Intrinsics.m3933a((Object) this.name, (Object) wQSQRecommendSection.name) && this.type == wQSQRecommendSection.type && this.category_id == wQSQRecommendSection.category_id;
    }

    public final int getCategory_id() {
        return this.category_id;
    }

    @Nullable
    public final List<WQSQVideo> getList() {
        return this.list;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<WQSQVideo> list = this.list;
        int hashCode3 = list == null ? 0 : list.hashCode();
        hashCode = Integer.valueOf(this.type).hashCode();
        hashCode2 = Integer.valueOf(this.category_id).hashCode();
        return (((((hashCode3 * 31) + this.name.hashCode()) * 31) + hashCode) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "WQSQRecommendSection(list=" + this.list + ", name=" + this.name + ", type=" + this.type + ", category_id=" + this.category_id + ')';
    }
}
