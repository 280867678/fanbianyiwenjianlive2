package com.hex.wanshiwu.v2.nidongde.yabo.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YaBoTag.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yabo.api.model.YaBoTag */
/* loaded from: classes2.dex */
public final class YaBoTag {

    /* renamed from: id */
    public final int f32000id;
    @NotNull
    public final String title;

    public YaBoTag(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        this.f32000id = i;
        this.title = title;
    }

    public static /* synthetic */ YaBoTag copy$default(YaBoTag yaBoTag, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = yaBoTag.f32000id;
        }
        if ((i2 & 2) != 0) {
            str = yaBoTag.title;
        }
        return yaBoTag.copy(i, str);
    }

    public final int component1() {
        return this.f32000id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final YaBoTag copy(int i, @NotNull String title) {
        Intrinsics.m3923c(title, "title");
        return new YaBoTag(i, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YaBoTag)) {
            return false;
        }
        YaBoTag yaBoTag = (YaBoTag) obj;
        return this.f32000id == yaBoTag.f32000id && Intrinsics.m3933a((Object) this.title, (Object) yaBoTag.title);
    }

    public final int getId() {
        return this.f32000id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f32000id).hashCode();
        return (hashCode * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "YaBoTag(id=" + this.f32000id + ", title=" + this.title + ')';
    }
}
