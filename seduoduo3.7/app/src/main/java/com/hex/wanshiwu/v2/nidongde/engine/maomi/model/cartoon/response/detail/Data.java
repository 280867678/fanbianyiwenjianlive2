package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Data.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.Data */
/* loaded from: classes2.dex */
public final class Data {
    public final int comic_id;
    @NotNull
    public final String create_at;

    /* renamed from: id */
    public final int f29633id;
    @NotNull
    public final String image;
    public final int list_id;
    public final int sort;
    @NotNull
    public final String update_at;

    public Data(int i, @NotNull String create_at, int i2, @NotNull String image, int i3, int i4, @NotNull String update_at) {
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(update_at, "update_at");
        this.comic_id = i;
        this.create_at = create_at;
        this.f29633id = i2;
        this.image = image;
        this.list_id = i3;
        this.sort = i4;
        this.update_at = update_at;
    }

    public static /* synthetic */ Data copy$default(Data data, int i, String str, int i2, String str2, int i3, int i4, String str3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = data.comic_id;
        }
        if ((i5 & 2) != 0) {
            str = data.create_at;
        }
        String str4 = str;
        if ((i5 & 4) != 0) {
            i2 = data.f29633id;
        }
        int i6 = i2;
        if ((i5 & 8) != 0) {
            str2 = data.image;
        }
        String str5 = str2;
        if ((i5 & 16) != 0) {
            i3 = data.list_id;
        }
        int i7 = i3;
        if ((i5 & 32) != 0) {
            i4 = data.sort;
        }
        int i8 = i4;
        if ((i5 & 64) != 0) {
            str3 = data.update_at;
        }
        return data.copy(i, str4, i6, str5, i7, i8, str3);
    }

    public final int component1() {
        return this.comic_id;
    }

    @NotNull
    public final String component2() {
        return this.create_at;
    }

    public final int component3() {
        return this.f29633id;
    }

    @NotNull
    public final String component4() {
        return this.image;
    }

    public final int component5() {
        return this.list_id;
    }

    public final int component6() {
        return this.sort;
    }

    @NotNull
    public final String component7() {
        return this.update_at;
    }

    @NotNull
    public final Data copy(int i, @NotNull String create_at, int i2, @NotNull String image, int i3, int i4, @NotNull String update_at) {
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(update_at, "update_at");
        return new Data(i, create_at, i2, image, i3, i4, update_at);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return this.comic_id == data.comic_id && Intrinsics.m3933a((Object) this.create_at, (Object) data.create_at) && this.f29633id == data.f29633id && Intrinsics.m3933a((Object) this.image, (Object) data.image) && this.list_id == data.list_id && this.sort == data.sort && Intrinsics.m3933a((Object) this.update_at, (Object) data.update_at);
    }

    public final int getComic_id() {
        return this.comic_id;
    }

    @NotNull
    public final String getCreate_at() {
        return this.create_at;
    }

    public final int getId() {
        return this.f29633id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final int getList_id() {
        return this.list_id;
    }

    public final int getSort() {
        return this.sort;
    }

    @NotNull
    public final String getUpdate_at() {
        return this.update_at;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.comic_id).hashCode();
        hashCode2 = Integer.valueOf(this.f29633id).hashCode();
        hashCode3 = Integer.valueOf(this.list_id).hashCode();
        hashCode4 = Integer.valueOf(this.sort).hashCode();
        return (((((((((((hashCode * 31) + this.create_at.hashCode()) * 31) + hashCode2) * 31) + this.image.hashCode()) * 31) + hashCode3) * 31) + hashCode4) * 31) + this.update_at.hashCode();
    }

    @NotNull
    public String toString() {
        return "Data(comic_id=" + this.comic_id + ", create_at=" + this.create_at + ", id=" + this.f29633id + ", image=" + this.image + ", list_id=" + this.list_id + ", sort=" + this.sort + ", update_at=" + this.update_at + ')';
    }
}
