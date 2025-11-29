package com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTActress.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTActress */
/* loaded from: classes2.dex */
public final class YTActress {

    /* renamed from: id */
    public final int f32049id;
    @NotNull
    public final String title;

    public YTActress(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.f32049id = i;
        this.title = title;
    }

    public static /* synthetic */ YTActress copy$default(YTActress yTActress, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yTActress.f32049id;
        }
        if ((i2 & 2) != 0) {
            str = yTActress.title;
        }
        return yTActress.copy(i, str);
    }

    public final int component1() {
        return this.f32049id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final YTActress copy(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new YTActress(i, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTActress)) {
            return false;
        }
        YTActress yTActress = (YTActress) obj;
        return this.f32049id == yTActress.f32049id && Intrinsics.m3933a((Object) this.title, (Object) yTActress.title);
    }

    public final int getId() {
        return this.f32049id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32049id).hashCode();
        return (hashCode * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "YTActress(id=" + this.f32049id + ", title=" + this.title + ')';
    }
}
