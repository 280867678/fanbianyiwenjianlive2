package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuVideoModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuVideoModel */
/* loaded from: classes2.dex */
public final class AiQuVideoModel {
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f29278id;
    @NotNull
    public final String name;
    @Nullable
    public final String video_url;

    public AiQuVideoModel(int i, @NotNull String name, @NotNull String cover, @Nullable String str) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(cover, "cover");
        this.f29278id = i;
        this.name = name;
        this.cover = cover;
        this.video_url = str;
    }

    public static /* synthetic */ AiQuVideoModel copy$default(AiQuVideoModel aiQuVideoModel, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = aiQuVideoModel.f29278id;
        }
        if ((i2 & 2) != 0) {
            str = aiQuVideoModel.name;
        }
        if ((i2 & 4) != 0) {
            str2 = aiQuVideoModel.cover;
        }
        if ((i2 & 8) != 0) {
            str3 = aiQuVideoModel.video_url;
        }
        return aiQuVideoModel.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f29278id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.cover;
    }

    @Nullable
    public final String component4() {
        return this.video_url;
    }

    @NotNull
    public final AiQuVideoModel copy(int i, @NotNull String name, @NotNull String cover, @Nullable String str) {
        Intrinsics.m3923c(name, "name");
        Intrinsics.m3923c(cover, "cover");
        return new AiQuVideoModel(i, name, cover, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuVideoModel)) {
            return false;
        }
        AiQuVideoModel aiQuVideoModel = (AiQuVideoModel) obj;
        return this.f29278id == aiQuVideoModel.f29278id && Intrinsics.m3933a((Object) this.name, (Object) aiQuVideoModel.name) && Intrinsics.m3933a((Object) this.cover, (Object) aiQuVideoModel.cover) && Intrinsics.m3933a((Object) this.video_url, (Object) aiQuVideoModel.video_url);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f29278id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getVideo_url() {
        return this.video_url;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29278id).hashCode();
        int hashCode2 = ((((hashCode * 31) + this.name.hashCode()) * 31) + this.cover.hashCode()) * 31;
        String str = this.video_url;
        return hashCode2 + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AiQuVideoModel(id=" + this.f29278id + ", name=" + this.name + ", cover=" + this.cover + ", video_url=" + ((Object) this.video_url) + ')';
    }

    public /* synthetic */ AiQuVideoModel(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, str3);
    }
}
