package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDConfig.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDConfig */
/* loaded from: classes2.dex */
public final class MDConfig {
    @NotNull
    public final String api;
    @NotNull
    public final String image;
    @NotNull
    public final String key;
    @NotNull
    public final String video;

    public MDConfig(@NotNull String api, @NotNull String image, @NotNull String key, @NotNull String video) {
        Intrinsics.m3923c(api, "api");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(key, "key");
        Intrinsics.m3923c(video, "video");
        this.api = api;
        this.image = image;
        this.key = key;
        this.video = video;
    }

    public static /* synthetic */ MDConfig copy$default(MDConfig mDConfig, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDConfig.api;
        }
        if ((i & 2) != 0) {
            str2 = mDConfig.image;
        }
        if ((i & 4) != 0) {
            str3 = mDConfig.key;
        }
        if ((i & 8) != 0) {
            str4 = mDConfig.video;
        }
        return mDConfig.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.api;
    }

    @NotNull
    public final String component2() {
        return this.image;
    }

    @NotNull
    public final String component3() {
        return this.key;
    }

    @NotNull
    public final String component4() {
        return this.video;
    }

    @NotNull
    public final MDConfig copy(@NotNull String api, @NotNull String image, @NotNull String key, @NotNull String video) {
        Intrinsics.m3923c(api, "api");
        Intrinsics.m3923c(image, "image");
        Intrinsics.m3923c(key, "key");
        Intrinsics.m3923c(video, "video");
        return new MDConfig(api, image, key, video);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDConfig)) {
            return false;
        }
        MDConfig mDConfig = (MDConfig) obj;
        return Intrinsics.m3933a((Object) this.api, (Object) mDConfig.api) && Intrinsics.m3933a((Object) this.image, (Object) mDConfig.image) && Intrinsics.m3933a((Object) this.key, (Object) mDConfig.key) && Intrinsics.m3933a((Object) this.video, (Object) mDConfig.video);
    }

    @NotNull
    public final String getApi() {
        return this.api;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getVideo() {
        return this.video;
    }

    public int hashCode() {
        return (((((this.api.hashCode() * 31) + this.image.hashCode()) * 31) + this.key.hashCode()) * 31) + this.video.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDConfig(api=" + this.api + ", image=" + this.image + ", key=" + this.key + ", video=" + this.video + ')';
    }
}
