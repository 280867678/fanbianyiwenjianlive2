package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DataX.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home.DataX */
/* loaded from: classes2.dex */
public final class DataX {
    @NotNull
    public final String descriptions;

    /* renamed from: id */
    public final int f29634id;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;

    public DataX(@NotNull String descriptions, int i, @NotNull String thumb, @NotNull String title) {
        Intrinsics.m3923c(descriptions, "descriptions");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        this.descriptions = descriptions;
        this.f29634id = i;
        this.thumb = thumb;
        this.title = title;
    }

    public static /* synthetic */ DataX copy$default(DataX dataX, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dataX.descriptions;
        }
        if ((i2 & 2) != 0) {
            i = dataX.f29634id;
        }
        if ((i2 & 4) != 0) {
            str2 = dataX.thumb;
        }
        if ((i2 & 8) != 0) {
            str3 = dataX.title;
        }
        return dataX.copy(str, i, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.descriptions;
    }

    public final int component2() {
        return this.f29634id;
    }

    @NotNull
    public final String component3() {
        return this.thumb;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    @NotNull
    public final DataX copy(@NotNull String descriptions, int i, @NotNull String thumb, @NotNull String title) {
        Intrinsics.m3923c(descriptions, "descriptions");
        Intrinsics.m3923c(thumb, "thumb");
        Intrinsics.m3923c(title, "title");
        return new DataX(descriptions, i, thumb, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataX)) {
            return false;
        }
        DataX dataX = (DataX) obj;
        return Intrinsics.m3933a((Object) this.descriptions, (Object) dataX.descriptions) && this.f29634id == dataX.f29634id && Intrinsics.m3933a((Object) this.thumb, (Object) dataX.thumb) && Intrinsics.m3933a((Object) this.title, (Object) dataX.title);
    }

    @NotNull
    public final String getDescriptions() {
        return this.descriptions;
    }

    public final int getId() {
        return this.f29634id;
    }

    @NotNull
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29634id).hashCode();
        return (((((this.descriptions.hashCode() * 31) + hashCode) * 31) + this.thumb.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "DataX(descriptions=" + this.descriptions + ", id=" + this.f29634id + ", thumb=" + this.thumb + ", title=" + this.title + ')';
    }
}
