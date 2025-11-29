package com.hex.wanshiwu.v2.nidongde.maomi.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MMNovelModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.maomi.model.MMNovelModel */
/* loaded from: classes2.dex */
public final class MMNovelModel {
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    @NotNull
    public final String url;

    public MMNovelModel(@NotNull String title, @NotNull String url, @NotNull String thumb) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(thumb, "thumb");
        this.title = title;
        this.url = url;
        this.thumb = thumb;
    }

    public static /* synthetic */ MMNovelModel copy$default(MMNovelModel mMNovelModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mMNovelModel.title;
        }
        if ((i & 2) != 0) {
            str2 = mMNovelModel.url;
        }
        if ((i & 4) != 0) {
            str3 = mMNovelModel.thumb;
        }
        return mMNovelModel.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    @NotNull
    public final String component3() {
        return this.thumb;
    }

    @NotNull
    public final MMNovelModel copy(@NotNull String title, @NotNull String url, @NotNull String thumb) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        Intrinsics.m3923c(thumb, "thumb");
        return new MMNovelModel(title, url, thumb);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MMNovelModel)) {
            return false;
        }
        MMNovelModel mMNovelModel = (MMNovelModel) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) mMNovelModel.title) && Intrinsics.m3933a((Object) this.url, (Object) mMNovelModel.url) && Intrinsics.m3933a((Object) this.thumb, (Object) mMNovelModel.thumb);
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.url.hashCode()) * 31) + this.thumb.hashCode();
    }

    @NotNull
    public String toString() {
        return "MMNovelModel(title=" + this.title + ", url=" + this.url + ", thumb=" + this.thumb + ')';
    }
}
