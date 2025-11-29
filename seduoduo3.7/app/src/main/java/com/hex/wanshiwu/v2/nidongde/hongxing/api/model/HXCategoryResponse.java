package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXCategoryResponse */
/* loaded from: classes2.dex */
public final class HXCategoryResponse {
    @NotNull
    public final List<HXCategory> children;

    /* renamed from: id */
    public final int f29919id;
    @NotNull
    public final String title;

    public HXCategoryResponse(int i, @NotNull String title, @NotNull List<HXCategory> children) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(children, "children");
        this.f29919id = i;
        this.title = title;
        this.children = children;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HXCategoryResponse copy$default(HXCategoryResponse hXCategoryResponse, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hXCategoryResponse.f29919id;
        }
        if ((i2 & 2) != 0) {
            str = hXCategoryResponse.title;
        }
        if ((i2 & 4) != 0) {
            list = hXCategoryResponse.children;
        }
        return hXCategoryResponse.copy(i, str, list);
    }

    public final int component1() {
        return this.f29919id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final List<HXCategory> component3() {
        return this.children;
    }

    @NotNull
    public final HXCategoryResponse copy(int i, @NotNull String title, @NotNull List<HXCategory> children) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(children, "children");
        return new HXCategoryResponse(i, title, children);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXCategoryResponse)) {
            return false;
        }
        HXCategoryResponse hXCategoryResponse = (HXCategoryResponse) obj;
        return this.f29919id == hXCategoryResponse.f29919id && Intrinsics.m3933a((Object) this.title, (Object) hXCategoryResponse.title) && Intrinsics.m3933a(this.children, hXCategoryResponse.children);
    }

    @NotNull
    public final List<HXCategory> getChildren() {
        return this.children;
    }

    public final int getId() {
        return this.f29919id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29919id).hashCode();
        return (((hashCode * 31) + this.title.hashCode()) * 31) + this.children.hashCode();
    }

    @NotNull
    public String toString() {
        return "HXCategoryResponse(id=" + this.f29919id + ", title=" + this.title + ", children=" + this.children + ')';
    }
}
