package com.hex.wanshiwu.v2.nidongde.tom.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TomCategoryAndTag.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.model.response.TomCategoryAndTag */
/* loaded from: classes2.dex */
public final class TomCategoryAndTag {

    /* renamed from: id */
    public final int f31457id;
    @NotNull
    public final String title;

    public TomCategoryAndTag(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.f31457id = i;
        this.title = title;
    }

    public static /* synthetic */ TomCategoryAndTag copy$default(TomCategoryAndTag tomCategoryAndTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = tomCategoryAndTag.f31457id;
        }
        if ((i2 & 2) != 0) {
            str = tomCategoryAndTag.title;
        }
        return tomCategoryAndTag.copy(i, str);
    }

    public final int component1() {
        return this.f31457id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final TomCategoryAndTag copy(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new TomCategoryAndTag(i, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TomCategoryAndTag)) {
            return false;
        }
        TomCategoryAndTag tomCategoryAndTag = (TomCategoryAndTag) obj;
        return this.f31457id == tomCategoryAndTag.f31457id && Intrinsics.m3933a((Object) this.title, (Object) tomCategoryAndTag.title);
    }

    public final int getId() {
        return this.f31457id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31457id).hashCode();
        return (hashCode * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "TomCategoryAndTag(id=" + this.f31457id + ", title=" + this.title + ')';
    }
}
