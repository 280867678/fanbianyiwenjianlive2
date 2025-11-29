package com.hex.wanshiwu.v2.nidongde.hongxing.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HXLiveResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.api.model.HXLiveModel */
/* loaded from: classes2.dex */
public final class HXLiveModel {

    /* renamed from: id */
    public final int f29921id;
    public final int online_num;
    @NotNull
    public final String thumb;
    @NotNull
    public final String title;

    public HXLiveModel(int i, @NotNull String title, @NotNull String thumb, int i2) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        this.f29921id = i;
        this.title = title;
        this.thumb = thumb;
        this.online_num = i2;
    }

    public static /* synthetic */ HXLiveModel copy$default(HXLiveModel hXLiveModel, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = hXLiveModel.f29921id;
        }
        if ((i3 & 2) != 0) {
            str = hXLiveModel.title;
        }
        if ((i3 & 4) != 0) {
            str2 = hXLiveModel.thumb;
        }
        if ((i3 & 8) != 0) {
            i2 = hXLiveModel.online_num;
        }
        return hXLiveModel.copy(i, str, str2, i2);
    }

    public final int component1() {
        return this.f29921id;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.thumb;
    }

    public final int component4() {
        return this.online_num;
    }

    @NotNull
    public final HXLiveModel copy(int i, @NotNull String title, @NotNull String thumb, int i2) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(thumb, "thumb");
        return new HXLiveModel(i, title, thumb, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HXLiveModel)) {
            return false;
        }
        HXLiveModel hXLiveModel = (HXLiveModel) obj;
        return this.f29921id == hXLiveModel.f29921id && Intrinsics.m3933a((Object) this.title, (Object) hXLiveModel.title) && Intrinsics.m3933a((Object) this.thumb, (Object) hXLiveModel.thumb) && this.online_num == hXLiveModel.online_num;
    }

    public final int getId() {
        return this.f29921id;
    }

    public final int getOnline_num() {
        return this.online_num;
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
        int hashCode2;
        hashCode = Integer.valueOf(this.f29921id).hashCode();
        hashCode2 = Integer.valueOf(this.online_num).hashCode();
        return (((((hashCode * 31) + this.title.hashCode()) * 31) + this.thumb.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "HXLiveModel(id=" + this.f29921id + ", title=" + this.title + ", thumb=" + this.thumb + ", online_num=" + this.online_num + ')';
    }
}
