package com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: WQSQCategory.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.wqsq.api.model.response.WQSQCategory */
/* loaded from: classes2.dex */
public final class WQSQCategory {

    /* renamed from: id */
    public final int f31653id;
    @NotNull
    public final String pic_url;
    @NotNull
    public final String title;

    public WQSQCategory(int i, @NotNull String title, @NotNull String pic_url) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic_url, "pic_url");
        this.f31653id = i;
        this.title = title;
        this.pic_url = pic_url;
    }

    public static /* synthetic */ WQSQCategory copy$default(WQSQCategory wQSQCategory, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = wQSQCategory.f31653id;
        }
        if ((i2 & 2) != 0) {
            str = wQSQCategory.title;
        }
        if ((i2 & 4) != 0) {
            str2 = wQSQCategory.pic_url;
        }
        return wQSQCategory.copy(i, str, str2);
    }

    public final int component1() {
        return this.f31653id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.pic_url;
    }

    @NotNull
    public final WQSQCategory copy(int i, @NotNull String title, @NotNull String pic_url) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic_url, "pic_url");
        return new WQSQCategory(i, title, pic_url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQCategory)) {
            return false;
        }
        WQSQCategory wQSQCategory = (WQSQCategory) obj;
        return this.f31653id == wQSQCategory.f31653id && Intrinsics.m3933a((Object) this.title, (Object) wQSQCategory.title) && Intrinsics.m3933a((Object) this.pic_url, (Object) wQSQCategory.pic_url);
    }

    public final int getId() {
        return this.f31653id;
    }

    @NotNull
    public final String getPic_url() {
        return this.pic_url;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31653id).hashCode();
        return (((hashCode * 31) + this.title.hashCode()) * 31) + this.pic_url.hashCode();
    }

    @NotNull
    public String toString() {
        return "WQSQCategory(id=" + this.f31653id + ", title=" + this.title + ", pic_url=" + this.pic_url + ')';
    }
}
