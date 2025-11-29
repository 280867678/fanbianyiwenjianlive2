package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.Data */
/* loaded from: classes2.dex */
public final class Data {
    public final int cate_id;
    @NotNull
    public final String create_at;

    /* renamed from: id */
    public final int f29640id;
    public final boolean is_collect;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;
    @NotNull
    public final String update_at;
    @NotNull
    public final String url;

    public Data(int i, @NotNull String create_at, int i2, boolean z, @NotNull String thumb, @NotNull String title, @NotNull String update_at, @NotNull String url) {
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(update_at, "update_at");
        Intrinsics.m3923c(url, "url");
        this.cate_id = i;
        this.create_at = create_at;
        this.f29640id = i2;
        this.is_collect = z;
        this.thumb = thumb;
        this.title = title;
        this.update_at = update_at;
        this.url = url;
    }

    public final int component1() {
        return this.cate_id;
    }

    @NotNull
    public final String component2() {
        return this.create_at;
    }

    public final int component3() {
        return this.f29640id;
    }

    public final boolean component4() {
        return this.is_collect;
    }

    @NotNull
    public final String component5() {
        return this.thumb;
    }

    @NotNull
    public final String component6() {
        return this.title;
    }

    @NotNull
    public final String component7() {
        return this.update_at;
    }

    @NotNull
    public final String component8() {
        return this.url;
    }

    @NotNull
    public final Data copy(int i, @NotNull String create_at, int i2, boolean z, @NotNull String thumb, @NotNull String title, @NotNull String update_at, @NotNull String url) {
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(update_at, "update_at");
        Intrinsics.m3923c(url, "url");
        return new Data(i, create_at, i2, z, thumb, title, update_at, url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.cate_id == data.cate_id && Intrinsics.m3933a((Object) this.create_at, (Object) data.create_at) && this.f29640id == data.f29640id && this.is_collect == data.is_collect && Intrinsics.m3933a((Object) this.thumb, (Object) data.thumb) && Intrinsics.m3933a((Object) this.title, (Object) data.title) && Intrinsics.m3933a((Object) this.update_at, (Object) data.update_at) && Intrinsics.m3933a((Object) this.url, (Object) data.url);
    }

    public final int getCate_id() {
        return this.cate_id;
    }

    @NotNull
    public final String getCreate_at() {
        return this.create_at;
    }

    public final int getId() {
        return this.f29640id;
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
    public final String getUpdate_at() {
        return this.update_at;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.cate_id).hashCode();
        hashCode2 = Integer.valueOf(this.f29640id).hashCode();
        int hashCode3 = ((((hashCode * 31) + this.create_at.hashCode()) * 31) + hashCode2) * 31;
        boolean z = this.is_collect;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return ((((((((hashCode3 + i) * 31) + this.thumb.hashCode()) * 31) + this.title.hashCode()) * 31) + this.update_at.hashCode()) * 31) + this.url.hashCode();
    }

    public final boolean is_collect() {
        return this.is_collect;
    }

    @NotNull
    public String toString() {
        return "Data(cate_id=" + this.cate_id + ", create_at=" + this.create_at + ", id=" + this.f29640id + ", is_collect=" + this.is_collect + ", thumb=" + this.thumb + ", title=" + this.title + ", update_at=" + this.update_at + ", url=" + this.url + ')';
    }
}
