package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DataX.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.response.DataX */
/* loaded from: classes2.dex */
public final class DataX {
    @NotNull
    public final String create_at;
    @NotNull
    public final String describe;

    /* renamed from: id */
    public final int f29639id;
    @NotNull
    public final String image;
    public final double rate;
    public final int special_id;
    @NotNull
    public final String update_at;
    public final int video_id;
    @NotNull
    public final String video_name;

    public DataX(@NotNull String create_at, @NotNull String describe, int i, @NotNull String image, double d, int i2, @NotNull String update_at, int i3, @NotNull String video_name) {
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(describe, "describe");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(update_at, "update_at");
        Intrinsics.m3923c(video_name, "video_name");
        this.create_at = create_at;
        this.describe = describe;
        this.f29639id = i;
        this.image = image;
        this.rate = d;
        this.special_id = i2;
        this.update_at = update_at;
        this.video_id = i3;
        this.video_name = video_name;
    }

    @NotNull
    public final String component1() {
        return this.create_at;
    }

    @NotNull
    public final String component2() {
        return this.describe;
    }

    public final int component3() {
        return this.f29639id;
    }

    @NotNull
    public final String component4() {
        return this.image;
    }

    public final double component5() {
        return this.rate;
    }

    public final int component6() {
        return this.special_id;
    }

    @NotNull
    public final String component7() {
        return this.update_at;
    }

    public final int component8() {
        return this.video_id;
    }

    @NotNull
    public final String component9() {
        return this.video_name;
    }

    @NotNull
    public final DataX copy(@NotNull String create_at, @NotNull String describe, int i, @NotNull String image, double d, int i2, @NotNull String update_at, int i3, @NotNull String video_name) {
        Intrinsics.m3923c(create_at, "create_at");
        Intrinsics.m3923c(describe, "describe");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(update_at, "update_at");
        Intrinsics.m3923c(video_name, "video_name");
        return new DataX(create_at, describe, i, image, d, i2, update_at, i3, video_name);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataX)) {
            return false;
        }
        DataX dataX = (DataX) obj;
        return Intrinsics.m3933a((Object) this.create_at, (Object) dataX.create_at) && Intrinsics.m3933a((Object) this.describe, (Object) dataX.describe) && this.f29639id == dataX.f29639id && Intrinsics.m3933a((Object) this.image, (Object) dataX.image) && Intrinsics.m3933a(Double.valueOf(this.rate), Double.valueOf(dataX.rate)) && this.special_id == dataX.special_id && Intrinsics.m3933a((Object) this.update_at, (Object) dataX.update_at) && this.video_id == dataX.video_id && Intrinsics.m3933a((Object) this.video_name, (Object) dataX.video_name);
    }

    @NotNull
    public final String getCreate_at() {
        return this.create_at;
    }

    @NotNull
    public final String getDescribe() {
        return this.describe;
    }

    public final int getId() {
        return this.f29639id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final double getRate() {
        return this.rate;
    }

    public final int getSpecial_id() {
        return this.special_id;
    }

    @NotNull
    public final String getUpdate_at() {
        return this.update_at;
    }

    public final int getVideo_id() {
        return this.video_id;
    }

    @NotNull
    public final String getVideo_name() {
        return this.video_name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.f29639id).hashCode();
        hashCode2 = Double.valueOf(this.rate).hashCode();
        hashCode3 = Integer.valueOf(this.special_id).hashCode();
        hashCode4 = Integer.valueOf(this.video_id).hashCode();
        return (((((((((((((((this.create_at.hashCode() * 31) + this.describe.hashCode()) * 31) + hashCode) * 31) + this.image.hashCode()) * 31) + hashCode2) * 31) + hashCode3) * 31) + this.update_at.hashCode()) * 31) + hashCode4) * 31) + this.video_name.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataX(create_at=" + this.create_at + ", describe=" + this.describe + ", id=" + this.f29639id + ", image=" + this.image + ", rate=" + this.rate + ", special_id=" + this.special_id + ", update_at=" + this.update_at + ", video_id=" + this.video_id + ", video_name=" + this.video_name + ')';
    }
}
